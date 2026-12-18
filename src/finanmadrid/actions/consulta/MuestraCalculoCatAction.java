package finanmadrid.actions.consulta;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaAction;
import finanmadrid.beans.amortizador.CatBean;
import finanmadrid.beans.consulta.ConsultaTasaActualBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.dominio.cat.CalculoCatService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.consulta.MuestraCalculoCatForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTControlCatPonderado;
import finanmadrid.persistencia.pojo.FmatfTTasaPromedio;
/**
 * 
 * @author mchavez
 *
 */

public class MuestraCalculoCatAction extends SiafaAction {

	private static final Log log = LogFactory.getLog(MuestraCalculoCatAction.class);

	private CalculoCatService calculoManejador;
	
	@SuppressWarnings("unchecked")
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		MuestraCalculoCatForm forma = (MuestraCalculoCatForm) form;
		try {
			log.info("Ingresando a Calculo CAT...");
			List<FmatfTTasaPromedio> lstTasas  = (List<FmatfTTasaPromedio>) calculoManejador.consultaTasas();
			forma.setLstTasas(lstTasas);
			
			List<FmatfTControlCatPonderado> fmatfTControlCatPonderadoList = (List<FmatfTControlCatPonderado>) siafaManejador.findByProperties(FmatfTControlCatPonderado.class, "idControlCatPonderado >= ?   order by idControlCatPonderado desc  ", 1L);
			forma.setFmatfTControlCatPonderadoList(fmatfTControlCatPonderadoList);
			
		} catch (Exception e) {
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}
		return mapping.findForward(forma.getForward()); 
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward calcular(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		log.info("Ingresando a Calculo CAT");
		MuestraCalculoCatForm forma = (MuestraCalculoCatForm) form;
		try {
			RegistroTiempos tiempo = new RegistroTiempos("CALCULO_CAT","CALCULAR");
			//TODO: Validar factor IVA
			CatBean cat = calculoManejador.calcularCat(0.16, Parser.mkDouble(forma.getTxtMonto()), Parser.mkDouble(forma.getTxtTasa()), Parser.mkInteger(forma.getTxtMeses()));
			
			forma.setTxtMensualidad(Double.toString(cat.getMensualidad()));
			forma.setTxtCat(Double.toString(cat.getCat()));			
			
			tiempo.imprimir();
			
			List<FmatfTTasaPromedio> lstTasas = (List<FmatfTTasaPromedio>) calculoManejador.consultaTasas();
			forma.setLstTasas(lstTasas);
			
			List<FmatfTControlCatPonderado> fmatfTControlCatPonderadoList = (List<FmatfTControlCatPonderado>) siafaManejador.findByProperties(FmatfTControlCatPonderado.class, "idControlCatPonderado >= ?   order by idControlCatPonderado desc  ", 1L);
			forma.setFmatfTControlCatPonderadoList(fmatfTControlCatPonderadoList);
			
		} catch (Exception e) {
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}
		return mapping.findForward(forma.getForward()); 
	}
	
	
	
	@SuppressWarnings("unchecked")
	public ActionForward calcularPromedio(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		MuestraCalculoCatForm forma = (MuestraCalculoCatForm) form;
		try{
			RegistroTiempos tiempo = new RegistroTiempos("CALCULO_CAT","CALCULAR_PROMEDIO");
			
//			log.info("CALCULO: consultaPromedioTasaActual...");
//			Double tasaPromedio = (Double) calculoManejador.consultaPromedioTasaActual();
//			forma.setTasaPromedio(tasaPromedio);
//			
//			log.info("CALCULO: consultaPromedioCat...");
//			Double catPromedio = (Double) calculoManejador.consultaPromedioCat();			
//			forma.setCatPromedio(catPromedio);
			
			log.info("CALCULO: consultaPromedioTasaActualConsumoComercial...");
			Double tasaPromedioConsumo = (Double) calculoManejador.consultaPromedioTasaActualConsumoComercial(ArchivosExcelHoja.TASA_PONDERADA_CONSUMO);
			forma.setTasaPromedioConsumo(tasaPromedioConsumo);
			
			log.info("CALCULO: consultaPromedioCatConsumoComercial...");
			Double catPromedioConsumo = (Double) calculoManejador.consultaPromedioCatConsumoComercial(ArchivosExcelHoja.TASA_PONDERADA_CONSUMO);	
			forma.setCatPromedioConsumo(catPromedioConsumo);
			
			
			
			
			log.info("CALCULO: consultaPromedioTasaActualConsumoComercial...");
			Double tasaPromedioComercial = (Double) calculoManejador.consultaPromedioTasaActualConsumoComercial(ArchivosExcelHoja.TASA_PONDERADA_COMERCIAL);
			forma.setTasaPromedioComercial(tasaPromedioComercial);
			
			log.info("CALCULO: consultaPromedioCatConsumoComercial...");
			Double catPromedioComercial = (Double) calculoManejador.consultaPromedioCatConsumoComercial(ArchivosExcelHoja.TASA_PONDERADA_COMERCIAL);	
			forma.setCatPromedioComercial(catPromedioComercial);
			
			
			
			
			List<ConsultaTasaActualBean> contenidoListConsumo = null;
			List<ConsultaTasaActualBean> contenidoListComercial = null;
			
			contenidoListConsumo = (List<ConsultaTasaActualBean>) calculoManejador.consultaPromedioCatOperadoForma(ArchivosExcelHoja.TASA_PONDERADA_CONSUMO_OPERADA);
			contenidoListComercial = (List<ConsultaTasaActualBean>) calculoManejador.consultaPromedioCatOperadoForma(ArchivosExcelHoja.TASA_PONDERADA_COMERCIAL_OPERADA);

			log.info("CALCULO: getNoContrato y getCat Consumo...");
			if(!contenidoListConsumo.isEmpty()){
				for (ConsultaTasaActualBean consultaTasaActualBean : contenidoListConsumo) {
					forma.setNumeroContratosConsumo(new Long(consultaTasaActualBean.getNoContrato()));
					forma.setCatPonderadoConsumo(consultaTasaActualBean.getCat());
				}				
			}
			log.info("CALCULO: getNoContrato y getCat Comercial...");
			if(!contenidoListComercial.isEmpty()){
				for (ConsultaTasaActualBean consultaTasaActualBean : contenidoListComercial) {
					forma.setNumeroContratosComercial(new Long(consultaTasaActualBean.getNoContrato()));
					forma.setCatPonderadoComercial(consultaTasaActualBean.getCat());
				}				
			}
			
			tiempo.imprimir();
			
			List<FmatfTTasaPromedio> lstTasas = (List<FmatfTTasaPromedio>) calculoManejador.consultaTasas();
			forma.setLstTasas(lstTasas);
			
			List<FmatfTControlCatPonderado> fmatfTControlCatPonderadoList = (List<FmatfTControlCatPonderado>) siafaManejador.findByProperties(FmatfTControlCatPonderado.class, "idControlCatPonderado >= ?   order by idControlCatPonderado desc  ", 1L);
			forma.setFmatfTControlCatPonderadoList(fmatfTControlCatPonderadoList);

		}
		catch(Exception e) {
			SiafaHandlerException.handler(e, forma);
			saveErrors(request,forma.getErrores());
		}
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		MuestraCalculoCatForm forma = (MuestraCalculoCatForm) form;
		try {
			RegistroTiempos tiempo = new RegistroTiempos("CALCULO_CAT","GUARDAR");

			if(!determinarActivacionValidaXPeriodo()){
				//calculoManejador.guardarPromedioCat(forma.getCatPromedio(), forma.getTasaPromedio());
				//List<FmatfTTasaPromedio> lstTasas = (List<FmatfTTasaPromedio>) calculoManejador.consultaTasas();
				//forma.setLstTasas(lstTasas);
				
				calculoManejador.guardarPromedioCatConsumoComercial(
						forma.getCatPromedioConsumo(), forma.getTasaPromedioConsumo(),
						forma.getCatPromedioComercial(), forma.getTasaPromedioComercial(),
						forma.getNumeroContratosConsumo(),forma.getNumeroContratosComercial(),
						forma.getCatPonderadoConsumo(),forma.getCatPonderadoComercial());
			}else{
				forma.setMensajePeriodoNoValido("Se debe calcular el CAT en Diferente Periodo Contable..");
			}
			
			tiempo.imprimir();
			
			List<FmatfTControlCatPonderado> fmatfTControlCatPonderadoList = (List<FmatfTControlCatPonderado>) siafaManejador.findByProperties(FmatfTControlCatPonderado.class, "idControlCatPonderado >= ?  order by idControlCatPonderado desc  ", 1L);
			forma.setFmatfTControlCatPonderadoList(fmatfTControlCatPonderadoList);

			
		}
		catch(Exception e) {
			SiafaHandlerException.handler(e, forma);
			saveErrors(request,forma.getErrores());
		}
		return mapping.findForward(forma.getForward());
	}
	
	public ActionForward generaExcel(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		log.info("Ingresando a Muestra Calculo CAT: Generar Excel");
		MuestraCalculoCatForm forma = (MuestraCalculoCatForm) form;
		try {
			
			List<ConsultaTasaActualBean> contenidoList = null;
			Map<String,List<?>> contenidoMap = new HashMap<String, List<?>>();
			
			contenidoList = (List<ConsultaTasaActualBean>) calculoManejador.consultaUniversoCATs(ArchivosExcelHoja.TASA_PONDERADA_CONSUMO);
			contenidoMap.put(ArchivosExcelHoja.TASA_PONDERADA_CONSUMO.getTitulo(),contenidoList);
			
			contenidoList = (List<ConsultaTasaActualBean>) calculoManejador.consultaPromedioCatOperado(ArchivosExcelHoja.TASA_PONDERADA_CONSUMO_OPERADA);
			contenidoMap.put(ArchivosExcelHoja.TASA_PONDERADA_CONSUMO_OPERADA.getTitulo(),contenidoList);
			
			contenidoList = (List<ConsultaTasaActualBean>) calculoManejador.consultaUniversoCATs(ArchivosExcelHoja.TASA_PONDERADA_COMERCIAL);
			contenidoMap.put(ArchivosExcelHoja.TASA_PONDERADA_COMERCIAL.getTitulo(),contenidoList);
			
			contenidoList = (List<ConsultaTasaActualBean>) calculoManejador.consultaPromedioCatOperado(ArchivosExcelHoja.TASA_PONDERADA_COMERCIAL_OPERADA);
			contenidoMap.put(ArchivosExcelHoja.TASA_PONDERADA_COMERCIAL_OPERADA.getTitulo(),contenidoList);
			
			ConsultaTasaActualBean bean = new ConsultaTasaActualBean();
			
			contenidoList.add(bean);
			generadorExcel.generarArchivo(Archivos.TASA_PROMEDIO, response, contenidoMap);
			forma.setForward(null);
		}
		catch(Exception e){
			e.printStackTrace();
			SiafaHandlerException.handler(e, forma);
			saveErrors(request,forma.getErrores());
		}
		
		if (StringUtils.isNotBlank(forma.getForward())) {
			return mapping.findForward(forma.getForward());
		} else {
			return null;	
		}
	}
	
	
	@SuppressWarnings("unchecked")
	public boolean determinarActivacionValidaXPeriodo()throws FinanMadridException{
		try {
			CatPeriodosContables catPeriodosContables= (CatPeriodosContables) getSiafaManejador().findUniqueByProperties(CatPeriodosContables.class, "abierto = ? ", SiafaConstantes.ACTIVO);
			List<FmatfTControlCatPonderado> fmatfTControlCatPonderadoList = (List<FmatfTControlCatPonderado>) getSiafaManejador().findByProperties(FmatfTControlCatPonderado.class, "idControlCatPonderado > ? order by idControlCatPonderado desc ", 0L);
			String periodoActivoContable = "";
			if(!fmatfTControlCatPonderadoList.isEmpty()){
				for (FmatfTControlCatPonderado element : fmatfTControlCatPonderadoList) {
					periodoActivoContable = element.getPeriodo()==null?"":element.getPeriodo();
					break;
				}
			}
			
			if(catPeriodosContables.getPeriodo().equals(periodoActivoContable)){
				return true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	
	public void setCalculoManejador(CalculoCatService calculoManejador) {
		this.calculoManejador = calculoManejador;
	}

}
