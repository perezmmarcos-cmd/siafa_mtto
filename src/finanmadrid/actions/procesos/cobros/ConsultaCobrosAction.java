package finanmadrid.actions.procesos.cobros;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.criterion.Order;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.procesos.cobros.CobrosBean;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.CobrosConstantes.TipoPantallaCobros;
import finanmadrid.dominio.cobros.AplicacionCobrosBatchService;
import finanmadrid.dominio.cobros.ConsultaCobrosService;
import finanmadrid.dominio.procesos.cobros.Parametros;
import finanmadrid.dominio.seguros.ConstantesSeguros;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.procesos.cobros.ConsultaCobrosForm;
import finanmadrid.persistencia.pojo.CatBancos;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatTipoAplicacionCobro;
import finanmadrid.persistencia.pojo.CatTiposCobro;
import finanmadrid.persistencia.pojo.FmatFtRegistroMensajesCobros;
import finanmadrid.persistencia.servicios.CatalogosService;

/**
 * version 2.0 Reingenieria
 * @author AMARROQUIN
 *
 */
public class ConsultaCobrosAction extends SiafaBaseAction {	
	private static Log log = LogFactory.getLog(ConsultaCobrosAction.class);	
	
	private ConsultaCobrosService consultaManejador;
	private CatalogosService catalogosService; 
	private AplicacionCobrosBatchService aplicacionCobrosBatchManejador;
	

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {}
	
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		ConsultaCobrosForm forma = (ConsultaCobrosForm) baseForm;
		forma.setLeyendaCandado(  obtenerLeyedasCandados() );
		obtenerLeyedasCierreActivoParaRenovaciones(forma);
		
		if (Str.tieneValor(forma.getOp())) {
			if ("Banco".equals(forma.getOp())) {
				log.info(forma.getUsr()+": Verificando banco tipo de archivo...");
				if (forma.getCboBancos() != null && consultaManejador.verificaBancoTipoArchivo(forma.getCboBancos())) {
					forma.setMuestraTipo("S");
				} else {
					forma.setMuestraTipo("N");
				}
				forma.setMuestraGuardar("");
			} else if ("Limpiar".equals(forma.getOp())) {
				limpiar(forma);
				forma.setMensajeProcesoTerminado("");
				forma.setMensajesProcesosCobros("");
			} else if ("Consultar".equals(forma.getOp())) {
				log.info(forma.getUsr()+": Consultando cobros pendientes de aplicar...");
 				consultar(forma);
 				forma.setMensajeProcesoTerminado("");
 				forma.setMensajesProcesosCobros("");
			} else if ("Guardar".equals(forma.getOp())) {
				log.info(forma.getUsr()+": Guardando cobros pendientes de aplicar...");
				consultaManejador.guardarCobros(forma);
				forma.setIdDetCobro(null);
				consultar(forma);
				forma.setMensajeProcesoTerminado("");
				forma.setMensajesProcesosCobros("");
			} else if ("Aplicar".equals(forma.getOp())) {
				log.info(forma.getUsr()+": Aplicando cobros pendientes...");
				aplicacionCobrosBatchManejador.aplicarCobrosEnLote(forma.getUser(),request,response);
				consultar(forma);
				forma.setMensajesProcesosCobros(consultarMensajeProcesosCobros());
				forma.setMensajeProcesoTerminado("LA APLICACION DE COBROS CONCLUYO EJECUCION");
			} else if ("terminar".equals(forma.getOp())) {
				log.info(forma.getUsr()+": terminar proceso de cobros aplicados...");
				guardarIndicadorTerminoCobrosAplicados();
				forma.setMensajeProcesoTerminado("CONCLUYO LA APLICACION DE COBROS DEL DIA");
				forma.setMensajesProcesosCobros("");
			} else if ("cierreActivo".equals(forma.getOp())) {
				log.info(forma.getUsr()+": terminar proceso de cierre contable...");
				consultaManejador.guardarIndicadorCierreActivoParaRenovaciones();
				CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesSeguros.INDICADOR_CIERRE_ACTIVO_PARA_RENOVACIONES );
				forma.setLeyendaCierreActivoParaRenovaciones(catParametros.getValor());
				forma.setMensajesProcesosCobros("");
			}
		} else {
			limpiar(forma);
			forma.setMensajesProcesosCobros("");
		}
		
	}
	@SuppressWarnings("unchecked")
	private String obtenerLeyedasCandados(){
		String leyenda="";
		try {
			List<CatParametros> listLeyendas;
			listLeyendas = (List<CatParametros>) siafaManejador.findByWhere("idParametro in ('276', '277', '280', '278', '282', '283', '281','402')",CatParametros.class);
			for (CatParametros elemento : listLeyendas) {
				leyenda = leyenda +elemento.getDescripcion() + "|"+elemento.getValor().toString() +"\n";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return leyenda;
	}
	
	/**
	 * pinta si esta inactivo o activo el control que determina si el cierre contable esta operando
	 * @param forma
	 */
	private void obtenerLeyedasCierreActivoParaRenovaciones(ConsultaCobrosForm forma){
		try {
			CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesSeguros.INDICADOR_CIERRE_ACTIVO_PARA_RENOVACIONES);
			forma.setLeyendaCierreActivoParaRenovaciones(catParametros.getValor());
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void consultar(ConsultaCobrosForm forma) throws FinanMadridException {
		List<CobrosBean> lstDatos = consultaManejador.consultarCobrosNoAplicados(forma);
		int i = 0;
		for(CobrosBean cobro : lstDatos) {
			cobro.setLiquidaAplica("display:none;");
			if(cobro.getTipoA().equals("4") || cobro.getTipoA().equals("5") || cobro.getTipoA().equals("6")) {
				cobro.setLiquidaAplica("display:block;");
			} 
			cobro.setRegistroPar(i % 2 == 0 ? "2" : "1");
			i++;
		}
		forma.setOrderList(lstDatos);
		forma.setNumReg(String.valueOf(lstDatos.size()));
		forma.setCheckbox("S");			
		if (!forma.getOrderList().isEmpty()) {
			forma.setMuestraGuardar("S");
		}		
	}

	
	private void cargaCombos(ConsultaCobrosForm cobros) throws FinanMadridException {
		try{
			cobros.setLstBancos(catalogosService.getCatalogoComoClaveDescripcion(CatBancos.class, "idBanco", "descripcion", Order.asc("descripcion"), true, "idBanco", StringUtils.splitStringToLongList(Parametros.ID_BANCOS_COBROS, ",")));
			cobros.setLstTipoArchivo(catalogosService.getCatalogoComoClaveDescripcion(CatTiposCobro.class, "idTipoCobro", "descripcion", Order.asc("descripcion"), true, "idTipoCobro",1L,2L));			
			cobros.setLstTipoAplicacion(catalogosService.getCatalogoComoClaveDescripcion(CatTipoAplicacionCobro.class, "idTipoAplicacionCobro", "descripcion", Order.asc("descripcion")));
			cobros.setLstTipoAplicacionF(cobros.getLstTipoAplicacion());
			cobros.setLstAplicar(this.lstAplicar());
			
			CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.INDICADOR_TERMINO_COBROS_APLICADOS );
			cobros.setMensajeTerminoAplicacionDelDia(catParametros.getValor());
			
		} catch (Exception e) {
			throw new FinanMadridException(e.getMessage());
		}
	}

	private List<NombreValor> lstAplicar() {
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		listaDatos.add(new NombreValor("",""));
		listaDatos.add(new NombreValor("SI","S"));	
		listaDatos.add(new NombreValor("NO","N"));
		return listaDatos;		
	}
	

	private void limpiar(ConsultaCobrosForm cobros) {
			cobros.setTxtFechaPago("");
			cobros.setTxtFechaPagoFinal("");
			cobros.setCboBancos(null);
			cobros.setCboTipoAplicacion(null);
			cobros.setCboAplicar("");
			cobros.setCboTipoArchivo(null);
			cobros.setOp("");
			cobros.setMuestraTipo("");		
			cobros.setTxtReferencia("");
			cobros.setTxtArchivo("");
			cobros.setMuestraGuardar("");		
			cobros.setMsg("");	
			cobros.setOrderList(null);			
	}

	/**
	 * 
	 * @throws FinanMadridException
	 */
	private void guardarIndicadorTerminoCobrosAplicados() throws FinanMadridException {
		try{
			CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.INDICADOR_TERMINO_COBROS_APLICADOS );
			if(catParametros != null){
				
				if("INACTIVO".equals(catParametros.getValor())){
					catParametros.setValor("ACTIVO");
					siafaManejador.guardar(catParametros);
					
				}else if("ACTIVO".equals(catParametros.getValor())){
					catParametros.setValor("INACTIVO");
					siafaManejador.guardar(catParametros);
					
				}
				
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e.getMessage());
		}
	}
	
	
	private String consultarMensajeProcesosCobros() throws FinanMadridException {
		try{
			FmatFtRegistroMensajesCobros fmatFtRegistroMensajesCobros =(FmatFtRegistroMensajesCobros) siafaManejador.findUniqueByProperties(FmatFtRegistroMensajesCobros.class, "fmatFtCatPantallaCobros.idPantallaCobros = ?", TipoPantallaCobros.APLICACION_COBROS.getId());
			if(fmatFtRegistroMensajesCobros != null){
				if(fmatFtRegistroMensajesCobros.getDescripcionMensajes() != null){
					return fmatFtRegistroMensajesCobros.getDescripcionMensajes();
				}
			}
		} catch (Exception e) {
			throw new FinanMadridException(e.getMessage());
		}
		return "";
	}
	
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		ConsultaCobrosForm forma = (ConsultaCobrosForm) baseForm;
		cargaCombos(forma);
	}
	

	public void setConsultaManejador(ConsultaCobrosService consultaManejador) {
		this.consultaManejador = consultaManejador;
	}

	public void setCatalogosService(CatalogosService catalogosService) {
		this.catalogosService = catalogosService;
	}

	public void setAplicacionCobrosBatchManejador(AplicacionCobrosBatchService aplicacionCobrosBatchManejador) {
		this.aplicacionCobrosBatchManejador = aplicacionCobrosBatchManejador;
	}

}