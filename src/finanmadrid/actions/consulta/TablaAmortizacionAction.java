package finanmadrid.actions.consulta;

import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.CatalogoContingencias;
import finanmadrid.dominio.consultas.AmortizacionManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.consulta.TablaAmortizacionForm;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatfTBitComisionInteres;
import finanmadrid.persistencia.pojo.FmatfTContingenciaDetalle;
import finanmadrid.persistencia.pojo.FmatfTRelCarenciaTarifa;
import finanmadrid.persistencia.pojo.FmatfTSaldoComisionInteres;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;
import hildebrando.framework.util.FechaUtil;

public class TablaAmortizacionAction extends SiafaBaseAction{	
	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		
		TablaAmortizacionForm forma = (TablaAmortizacionForm) form;		
		
		if(request.getParameter("idOper") != null) {
			forma.setIdOper((String)request.getParameter("idOper"));
		} 
		
		if(request.getParameter("idProsOper") != null) {
			forma.setIdProsOper((String)request.getParameter("idProsOper"));
		}
		
		AmortizacionManejador tablaAmortizacionManejador = new AmortizacionManejador();
		tablaAmortizacionManejador.cargarDatos(forma,obtenerComisionInteres(new Long(forma.getIdOper())),obtenerComisionPagada(new Long(forma.getIdOper())));
		
		obtenerLeyendaComisionInteres(new Long(forma.getIdOper()),forma);
		
		request.setAttribute("amortiza", forma);		
	}

	private String obtenerLeyendaComisionInteres(Long idOper,TablaAmortizacionForm forma){
		try {
			Operaciones operaciones = 
				(Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
				(VwProsVehiculoCotizacion)  siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
			Cotizaciones cotizaciones = 
				(Cotizaciones)  siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			CatTarifas catTarifas = 
				(CatTarifas)  siafaManejador.findUniqueByProperties(CatTarifas.class, "cveTarifa = ? ", cotizaciones.getCondicionesTarifa().getCatTarifas().getCveTarifa());
			FmatfTRelCarenciaTarifa fmatfTRelCarenciaTarifa = 
				(FmatfTRelCarenciaTarifa)  siafaManejador.findUniqueByProperties(FmatfTRelCarenciaTarifa.class, "id.catTarifas.cveTarifa = ? ", catTarifas.getCveTarifa());
			
			Long idContingencia =(Long) siafaManejador.getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+idOper);
			
			FmatfTContingenciaDetalle fmatfTContingenciaDetalle = 
				(FmatfTContingenciaDetalle) siafaManejador.findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ? and id.idContingencia = ? ", idOper, idContingencia.shortValue());
			
			FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados) siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());

			if(fmatFtRelReestructurados != null){
				forma.setTipoContratoComisionInteres("COVID");
				forma.setMensajeTiempoCarencia("PLAN REESTRUCTURA");
			}else if(fmatfTRelCarenciaTarifa != null){
				
				Date fechaFinCarencia = null;	 
				Date fechaInicioCarencia = null;
				
				fechaInicioCarencia = Parser.obtenerFechaSumandoMes(operaciones.getFechaFirma(),SiafaConstantes.CERO_LONG);
				fechaFinCarencia = Parser.obtenerFechaSumandoMes(fechaInicioCarencia,fmatfTRelCarenciaTarifa.getId().getFmatfTCatCarenciaPlazo().getIdCarenciaPlazo()+SiafaConstantes.UNO_LONG);
				fechaFinCarencia = Parser.obtenerFechaEntrada(fechaFinCarencia);
				fechaFinCarencia = FechaUtil.sumarDias(fechaFinCarencia,-1);

				String fechaInicioCarenciaCadena=Parser.shDate(fechaInicioCarencia);
				String fechaFinCarenciaCadena=Parser.shDate(fechaFinCarencia);

				forma.setTipoContratoComisionInteres("COVID");
				forma.setMensajeTiempoCarencia("PLAN CARENCIA: El rango de diferimiento es del "+fechaInicioCarenciaCadena+" al "+fechaFinCarenciaCadena);
			
			}else if(fmatfTContingenciaDetalle!= null){

				Date fechaFinCarencia = null;	 
				Date fechaInicioCarencia = null;
				
				fechaFinCarencia =    fmatfTContingenciaDetalle.getFechaFin();
				fechaInicioCarencia = fmatfTContingenciaDetalle.getFechaInicio();
				
				
				String fechaInicioCarenciaCadena=Parser.shDate(fechaInicioCarencia);
				String fechaFinCarenciaCadena=Parser.shDate(fechaFinCarencia);

				forma.setTipoContratoComisionInteres("COVID");
				
				if(CatalogoContingencias.COVID_19.getId().equals(fmatfTContingenciaDetalle.getId().getIdContingencia())) {
					forma.setMensajeTiempoCarencia("PLAN "+CatalogoContingencias.COVID_19.getDescripcion()+": El rango de diferimiento es del "+fechaInicioCarenciaCadena+" al "+fechaFinCarenciaCadena);
				}else if(CatalogoContingencias.ACAPULCO_OTIS.getId().equals(fmatfTContingenciaDetalle.getId().getIdContingencia())) {
					forma.setMensajeTiempoCarencia("PLAN "+CatalogoContingencias.ACAPULCO_OTIS.getDescripcion()+": El rango de diferimiento es del "+fechaInicioCarenciaCadena+" al "+fechaFinCarenciaCadena);
				}
				
				
				
			
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	
	
	@SuppressWarnings({"unchecked" })
	private List<FmatfTBitComisionInteres> obtenerComisionInteres(Long idOper){
		try {
			Operaciones operaciones = 
				(Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
				(VwProsVehiculoCotizacion)  siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
			Cotizaciones cotizaciones = 
				(Cotizaciones)  siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			CatTarifas catTarifas = 
				(CatTarifas)  siafaManejador.findUniqueByProperties(CatTarifas.class, "cveTarifa = ? ", cotizaciones.getCondicionesTarifa().getCatTarifas().getCveTarifa());
			FmatfTRelCarenciaTarifa fmatfTRelCarenciaTarifa = 
				(FmatfTRelCarenciaTarifa)  siafaManejador.findUniqueByProperties(FmatfTRelCarenciaTarifa.class, "id.catTarifas.cveTarifa = ? ", catTarifas.getCveTarifa());
			
			Long idContingencia =(Long) siafaManejador.getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+idOper);

			FmatfTContingenciaDetalle fmatfTContingenciaDetalle = 
				(FmatfTContingenciaDetalle) siafaManejador.findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ?  and id.idContingencia = ? ", idOper, idContingencia.shortValue());

			FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados) siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
			
			if(fmatfTRelCarenciaTarifa != null){
				List<FmatfTBitComisionInteres> fmatfTBitComisionInteresLista = (List<FmatfTBitComisionInteres>) siafaManejador.findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
				return fmatfTBitComisionInteresLista;
			}else if(fmatfTContingenciaDetalle!= null){
				List<FmatfTBitComisionInteres> fmatfTBitComisionInteresLista = (List<FmatfTBitComisionInteres>) siafaManejador.findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? order by recibo asc ",operaciones.getProspectoOperaciones().getIdProsOper());
				return fmatfTBitComisionInteresLista;
			}else if(fmatFtRelReestructurados!=null){
				List<FmatfTBitComisionInteres> fmatfTBitComisionInteresLista = (List<FmatfTBitComisionInteres>) siafaManejador.findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? order by recibo asc ",operaciones.getProspectoOperaciones().getIdProsOper());
				return fmatfTBitComisionInteresLista;
			}
			
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	
	@SuppressWarnings("unchecked")
	private List<FmatfTSaldoComisionInteres> obtenerComisionPagada(Long idOper){
		try {
			Operaciones operaciones = 
				(Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
				(VwProsVehiculoCotizacion)  siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
			Cotizaciones cotizaciones = 
				(Cotizaciones)  siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			CatTarifas catTarifas = 
				(CatTarifas)  siafaManejador.findUniqueByProperties(CatTarifas.class, "cveTarifa = ? ", cotizaciones.getCondicionesTarifa().getCatTarifas().getCveTarifa());
			FmatfTRelCarenciaTarifa fmatfTRelCarenciaTarifa = 
				(FmatfTRelCarenciaTarifa)  siafaManejador.findUniqueByProperties(FmatfTRelCarenciaTarifa.class, "id.catTarifas.cveTarifa = ? ", catTarifas.getCveTarifa());
			if(fmatfTRelCarenciaTarifa != null){
				List<FmatfTSaldoComisionInteres> fmatfTSaldoComisionInteresLista = (List<FmatfTSaldoComisionInteres>) 
				siafaManejador.findByProperties(FmatfTSaldoComisionInteres.class, 
						"prospectoOperaciones.idProsOper = ? order by recibo asc ",operaciones.getProspectoOperaciones().getIdProsOper());
				return fmatfTSaldoComisionInteresLista;
			}
			
			Long idContingencia =(Long) siafaManejador.getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+idOper);
			
			FmatfTContingenciaDetalle fmatfTContingenciaDetalle = 
				(FmatfTContingenciaDetalle) siafaManejador.findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ?  and id.idContingencia = ?  ", idOper, idContingencia.shortValue());

			if(fmatfTContingenciaDetalle!= null){
				List<FmatfTSaldoComisionInteres> fmatfTSaldoComisionInteresLista = (List<FmatfTSaldoComisionInteres>)
				siafaManejador.findByProperties(FmatfTSaldoComisionInteres.class, 
						"prospectoOperaciones.idProsOper = ? order by recibo asc ",operaciones.getProspectoOperaciones().getIdProsOper());
				return fmatfTSaldoComisionInteresLista;
			}
			
			FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados) siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
			if(fmatFtRelReestructurados!= null){
				List<FmatfTSaldoComisionInteres> fmatfTSaldoComisionInteresLista = (List<FmatfTSaldoComisionInteres>)
				siafaManejador.findByProperties(FmatfTSaldoComisionInteres.class, 
						"prospectoOperaciones.idProsOper = ? order by recibo asc ",operaciones.getProspectoOperaciones().getIdProsOper());
				return fmatfTSaldoComisionInteresLista;
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {}
}