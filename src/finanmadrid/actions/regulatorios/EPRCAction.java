 package finanmadrid.actions.regulatorios;


import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.regulatorios.eprc.ConsultasEPRCService;
import finanmadrid.dominio.regulatorios.eprc.comercial.BatchEPRCComercialService;
import finanmadrid.dominio.regulatorios.eprc.comercial.ConsultasEPRCComercialService;
import finanmadrid.dominio.regulatorios.eprc.consumo.BatchEPRCConsumoService;
import finanmadrid.dominio.regulatorios.eprc.consumo.ConsultasEPRCConsumoService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.regulatorios.EPRCForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.FmatfTCatTiposCartera;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCComercial;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCConsumo2017;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCConsumo2017Previo;
import finanmadrid.persistencia.servicios.CatalogosService;

/**
 * @author jeanvega
 * @author AMARROQUIN - Reingenieria
 * @author MCHAVEZ - Nueva Versión Enero 2022
 * @author MCHAVEZ - IPANEMA/STANDARD OIL
 *
 */
public class EPRCAction extends MenuSiafaAction {

	private ConsultasEPRCService consultasEPRCManejador;
	private ConsultasEPRCConsumoService consultasEPRCConsumoManejador;
	private ConsultasEPRCComercialService consultasEPRCComercialManejador;
	
	private BatchEPRCConsumoService batchEPRCConsumoManejador;
	private BatchEPRCComercialService batchEPRCComercialManejador;
	
	private CatalogosService catalogosService;

	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		EPRCForm forma = (EPRCForm) form; 
		forma.setCarterasList(catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatTiposCartera.class, "idTipoCartera", "descripcion", Order.asc("idTipoCartera")));
		forma.setPeriodosList(catalogosService.getCatalogoComoClaveDescripcion(CatPeriodosContables.class, "idPeriodo", "periodo", Order.desc("idPeriodo")));

		List<ClaveDescripcion> propietariosSiafa = catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatPropietario.class, "idPropietario", "descripcion", Order.desc("idPropietario"));
		propietariosSiafa.removeAll(propietariosSiafa);
		propietariosSiafa.add(new ClaveDescripcion(2L, "IPANEMA FINANMADRID")); //41
		propietariosSiafa.add(new ClaveDescripcion(1L, "IPANEMA CI BANCO")); //42
		//propietariosSiafa.add(new ClaveDescripcion(3L, "BANCOPPEL CI"));
		//propietariosSiafa.add(new ClaveDescripcion(4L, "BANCOPPEL FNM"));
		propietariosSiafa.add(new ClaveDescripcion(3L, "STANDARD OIL")); //43
		propietariosSiafa.add(new ClaveDescripcion(4L, "IPANEMA AUTO")); //44
		propietariosSiafa.add(new ClaveDescripcion(5L, "PRESTAMO PERSONAL")); //45
		forma.setPropietariosList(propietariosSiafa);
		
	}

	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {
		EPRCForm forma = (EPRCForm) form;
		if(forma.getSubOp().equals("ipafinan")){
			forma.setResumenReservasList(consultasEPRCManejador.consultarResumenEPRC(forma.getTipoCartera(), forma.getPeriodo()));			
		}else if(forma.getSubOp().equals("ipacibco")) {
			forma.setResumenReservasList(consultasEPRCManejador.consultarResumenEPRCCi(forma.getTipoCartera(), forma.getPeriodo()));
		}else if(forma.getSubOp().equals("finanb")) {
			forma.setResumenReservasList(consultasEPRCManejador.consultarResumenEPRCb(forma.getTipoCartera(), forma.getPeriodo()));
		}else if (forma.getSubOp().equals("cibcob")){
			forma.setResumenReservasList(consultasEPRCManejador.consultarResumenEPRCCib(forma.getTipoCartera(), forma.getPeriodo()));
		}else if (forma.getSubOp().equals("standard")){
			forma.setResumenReservasList(consultasEPRCManejador.consultarResumenEPRCCib(forma.getTipoCartera(), forma.getPeriodo()));
		}else if (forma.getSubOp().equals("ipanema24")){
			forma.setResumenReservasList(consultasEPRCManejador.consultarResumenEPRCb(forma.getTipoCartera(), forma.getPeriodo()));
		}else {
			//forma.setResumenReservasList(consultasEPRCManejador.consultarResumenEPRCCib(forma.getTipoCartera(), forma.getPeriodo()));
		}

	}
	
	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException {
		EPRCForm forma = (EPRCForm) form;
		Long idUsuario = forma.getIdUsr();
		
		CatPeriodosContables periodoActivo = (CatPeriodosContables) siafaManejador.findUniqueByProperty("abierto", SiafaConstantes.ACTIVO, CatPeriodosContables.class);
		
		if(!periodoActivo.getIdPeriodo().equals(forma.getPeriodo())) {
			throw new ValidationException("error.validacion", "Solo se puede calcular la reserva del periodo contable activo "+periodoActivo.getPeriodo());
		}
		
		/*if(Propietario.FINANMADRID.getId().equals(forma.getPropietario())){
			if (TipoCartera.CONSUMO.getId().equals(forma.getTipoCartera())) {
				batchEPRCConsumoManejador.generarCalculoEPRC(forma.getPropietario(), forma.getPeriodo(), idUsuario);
			} else if (TipoCartera.COMERCIAL.getId().equals(forma.getTipoCartera())) {
				batchEPRCComercialManejador.generarCalculoEPRC(forma.getPropietario(),forma.getPeriodo());
			}
		}
		else if(forma.getPropietario().equals(4L)) {
			if (TipoCartera.CONSUMO.getId().equals(forma.getTipoCartera())) {
				batchEPRCConsumoManejador.generarCalculoEPRC(forma.getPropietario(), forma.getPeriodo(), idUsuario);
			}
		}
		else if(forma.getPropietario().equals(3L)) {
			if (TipoCartera.CONSUMO.getId().equals(forma.getTipoCartera())) {
				batchEPRCConsumoManejador.generarCalculoEPRC(forma.getPropietario(), forma.getPeriodo(), idUsuario);
			}
		}
		else if(forma.getPropietario().equals(2L)){
			if (TipoCartera.CONSUMO.getId().equals(forma.getTipoCartera())) {
				batchEPRCConsumoManejador.generarCalculoEPRC(forma.getPropietario(), forma.getPeriodo(), idUsuario);
			} else if (TipoCartera.COMERCIAL.getId().equals(forma.getTipoCartera())) {
				batchEPRCComercialManejador.generarCalculoEPRC(forma.getPropietario(),forma.getPeriodo());
			}
		}
		else if(forma.getPropietario().equals(5L)){
			if (TipoCartera.CONSUMO.getId().equals(forma.getTipoCartera())) {
				batchEPRCConsumoManejador.generarCalculoEPRC(forma.getPropietario(), forma.getPeriodo(), idUsuario);
			} else if (TipoCartera.COMERCIAL.getId().equals(forma.getTipoCartera())) {
				batchEPRCComercialManejador.generarCalculoEPRC(forma.getPropietario(),forma.getPeriodo());
			}
		}
		else if(forma.getPropietario().equals(6L)){
			if (TipoCartera.CONSUMO.getId().equals(forma.getTipoCartera())) {
				batchEPRCConsumoManejador.generarCalculoEPRC(forma.getPropietario(), forma.getPeriodo(), idUsuario);
			} else if (TipoCartera.COMERCIAL.getId().equals(forma.getTipoCartera())) {
				batchEPRCComercialManejador.generarCalculoEPRC(forma.getPropietario(),forma.getPeriodo());
			}
		}*/		
		
		if (TipoCartera.CONSUMO.getId().equals(forma.getTipoCartera())) {
			batchEPRCConsumoManejador.generarCalculoEPRC(forma.getPropietario(), forma.getPeriodo(), idUsuario);
		} else if (TipoCartera.COMERCIAL.getId().equals(forma.getTipoCartera())) {
			batchEPRCComercialManejador.generarCalculoEPRC(forma.getPropietario(), forma.getPeriodo());
		}
		
	}
	
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException, ArchivoException {
		EPRCForm forma = (EPRCForm) form; 
		
		if("eprc".equals(forma.getSubOp())) {
			
			if (TipoCartera.CONSUMO.getId().equals(forma.getTipoCartera())) {
				
				if (forma.getPeriodo() <= 107) {

					List<SqlEPRCConsumo> eprcList = consultasEPRCConsumoManejador.consultaEPRCCm2012(forma.getPeriodo());
					
					if (eprcList.isEmpty()) {
						throw new ValidationException("msg.rpt.noRegistros");
					}
					
					generadorExcel.generarArchivo(Archivos.EPRC_CONSUMO, response, eprcList);
					
				} else {
					
					List<SqlEPRCConsumo2017> eprcList = new ArrayList<SqlEPRCConsumo2017>();

					eprcList = consultasEPRCConsumoManejador.consultaEPRCCm2017(forma.getPeriodo(), forma.getPropietario());
					
//					if(forma.getPropietario().equals(1L)) {
//						eprcList = consultasEPRCConsumoManejador.consultaEPRCCm2017(forma.getPeriodo(), forma.getPropietario());
//					}else if(forma.getPropietario().equals(2L)) {
//						eprcList = consultasEPRCConsumoManejador.consultaEPRCCm2017Bc(forma.getPeriodo());
//					}else if(forma.getPropietario().equals(3L)) {
//						eprcList = consultasEPRCConsumoManejador.consultaEPRCCm2017Bc(forma.getPeriodo());
//					}else {
//						eprcList = consultasEPRCConsumoManejador.consultaEPRCCm2017Bc(forma.getPeriodo());
//					}
					
					if (eprcList.isEmpty()) {
						throw new ValidationException("msg.rpt.noRegistros");
					}
					
//					eprcConsumo2017.generarArchivo(response, eprcList);
					generadorExcel.generarArchivo(Archivos.EPRC_CONSUMO_2017, response, eprcList);
				}
				
			} else  if (TipoCartera.COMERCIAL.getId().equals(forma.getTipoCartera())) {
				
				List<SqlEPRCComercial> eprcList = consultasEPRCComercialManejador.consultaEPRCCComercial(forma.getPeriodo());
				
				if (eprcList.isEmpty()) {
					throw new ValidationException("msg.rpt.noRegistros");
				}
				
				SqlEPRCComercial sqlEPRCComercial = eprcList.get(0);
//				eprcComercial.generarArchivo(response, eprcList,forma.getPeriodo(), sqlEPRCComercial.getUdi());
				generadorExcel.generarArchivo(Archivos.EPRC_COMERCIAL, response, eprcList,forma.getPeriodo(), sqlEPRCComercial.getUdi());
			}
			
		}else if("previo".equals(forma.getSubOp())) {
			
			if (TipoCartera.CONSUMO.getId().equals(forma.getTipoCartera())) {
				
				if (forma.getPeriodo() <= 107) {

//					List<SqlEPRCConsumo> eprcList = consultasEPRCConsumoManejador.consultaEPRCCm2012(forma.getPeriodo());
//					
//					if (eprcList.isEmpty()) {
//						throw new ValidationException("msg.rpt.noRegistros");
//					}
//					
//					generadorExcel.generarArchivo(Archivos.EPRC_CONSUMO, response, eprcList);
					
				} else {
					List<SqlEPRCConsumo2017Previo> eprcList = consultasEPRCConsumoManejador.consultaEPRCCm2017Previo(forma.getPeriodo());
					
					if (eprcList.isEmpty()) {
						throw new ValidationException("msg.rpt.noRegistros");
					}
					
					if(!eprcList.isEmpty()){
						try {
							response.setHeader("Content-Disposition", "attachment; filename=" + "eprc_previo.csv");
							response.setContentType("text/plain");//application/CSV
							PrintWriter out = response.getWriter();
							out.println("CODIGO_CLIENTE,MESES_SICS,ANTIGÜEDAD_SICS,MONTO_PAGAR_SICS,ALTO,MEDIO,BAJO,MESES,Z,PI");				
							for (SqlEPRCConsumo2017Previo element : eprcList) {
									out.println(mkRegisterEprcPrevio(element));
							}
							out.close();
						} catch (Exception e) {
							e.printStackTrace();
						}
					}
				}
				
			}
			
		}
	}

	
	public String mkRegisterEprcPrevio(SqlEPRCConsumo2017Previo element) throws FinanMadridException {
		System.out.println("Generar mkRegisterEprcPrevio...");
		try {
					
			StringBuilder elementbleTxt = new StringBuilder();
			
			if(element.getNumCte()!=null){
				elementbleTxt.append(element.getNumCte());
			}else{
				elementbleTxt.append("");
			}
			elementbleTxt.append(",");
			
			if(element.getMesesSics()!=null){
				elementbleTxt.append(element.getMesesSics());
			}else{
				elementbleTxt.append("");
			}
			elementbleTxt.append(",");
			
			if(element.getAntiguedadSics()!=null){
				elementbleTxt.append(element.getAntiguedadSics());
			}else{
				elementbleTxt.append("");
			}
			elementbleTxt.append(",");
			
			if(element.getMontoPagarSics()!=null){
				elementbleTxt.append(element.getMontoPagarSics());
			}else{
				elementbleTxt.append("");
			}
			elementbleTxt.append(",");
			
			if(element.getAlto()!=null){
				elementbleTxt.append(element.getAlto());
			}else{
				elementbleTxt.append("");
			}
			elementbleTxt.append(",");
			
			if(element.getMedio()!=null){
				elementbleTxt.append(element.getMedio());
			}else{
				elementbleTxt.append("");
			}
			elementbleTxt.append(",");
			
			if(element.getBajo()!=null){
				elementbleTxt.append(element.getBajo());
			}else{
				elementbleTxt.append("");
			}
			elementbleTxt.append(",");
			
			if(element.getMeses()!=null){
				elementbleTxt.append(element.getMeses());
			}else{
				elementbleTxt.append("");
			}
			elementbleTxt.append(",");
			
			if(element.getZ()!=null){
				elementbleTxt.append(element.getZ());
			}else{
				elementbleTxt.append("");
			}
			elementbleTxt.append(",");

			if(element.getPi()!=null){
				elementbleTxt.append(element.getPi());
			}else{
				elementbleTxt.append("");
			}
			elementbleTxt.append(",");
			
			return elementbleTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar mkRegisterEprcPrevio");
		}
	}

	public void setConsultasEPRCManejador(ConsultasEPRCService consultasEPRCManejador) {
		this.consultasEPRCManejador = consultasEPRCManejador;
	}

	public void setConsultasEPRCConsumoManejador(ConsultasEPRCConsumoService consultasEPRCConsumoManejador) {
		this.consultasEPRCConsumoManejador = consultasEPRCConsumoManejador;
	}

	public void setConsultasEPRCComercialManejador(ConsultasEPRCComercialService consultasEPRCComercialManejador) {
		this.consultasEPRCComercialManejador = consultasEPRCComercialManejador;
	}

	public void setBatchEPRCConsumoManejador(BatchEPRCConsumoService batchEPRCConsumoManejador) {
		this.batchEPRCConsumoManejador = batchEPRCConsumoManejador;
	}

	public void setBatchEPRCComercialManejador(BatchEPRCComercialService batchEPRCComercialManejador) {
		this.batchEPRCComercialManejador = batchEPRCComercialManejador;
	}

	public void setCatalogosService(CatalogosService catalogosService) {
		this.catalogosService = catalogosService;
	}


}