package finanmadrid.actions.procesos.cierre;

import java.io.PrintWriter;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.contabilidad.AsientosTxtService;
import finanmadrid.dominio.contabilidad.cierre.ProcesoCierreService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.procesos.cierre.ProcesoCierreForm;
import finanmadrid.persistencia.ext.pojo.VwCartera;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatProcesos;

/**
 * @author AMARROQUIN
 *
 */
public class ProcesoCierreAction extends SiafaBaseAction {
	private static Log log = LogFactory.getLog(ProcesoCierreAction.class);
	
	private ProcesoCierreService cierreManejador;
	private AsientosTxtService asientosTxtManejador;

	@SuppressWarnings("unchecked")
	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		ProcesoCierreForm forma = (ProcesoCierreForm) form;
		log.info( forma.getUsr()+": "+ forma.getOp());
		if ("Ejecutar".equals(forma.getOp())) {
			
			CatProcesos process = (CatProcesos) cierreManejador.findById(Parser.mkLong(forma.getIdProceso()), CatProcesos.class);
			RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_CIERRE",process.getDescripcion());
				cierreManejador.generarContabilidadPorProceso(process, forma.getUser());
			tiempo.imprimir();
			forma.setMsg(process.getDescripcion() + " EJECUTADO CORRECTAMENTE.");
			
		} else if ("Cierre".equals(forma.getOp())) {
			RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_CIERRE","CIERRE_PERIODO");
			cierreManejador.ejecutarCierre();
			tiempo.imprimir();
			
		} else if ("RptCobranza".equals(forma.getOp())) {
			RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_CIERRE","REPORTE COBRANZA");
			cierreManejador.guardarSaldosCartera(forma.getUser());
			tiempo.imprimir();
		} else if("actualizarCAT".equals(forma.getOp())) {
			
				RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_CIERRE","CALCULO CAT LOTE");
			cierreManejador.aplicarActualizacionLoteCAT(forma.getIdUsr());
			tiempo.imprimir();
		} else if ("extraerCartera".equals(forma.getOp())) {
			RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_CIERRE","EXTRACCION CARTERA");

			asientosTxtManejador.actualizarCarteraXX();
			List<VwCartera> contenidoList = (List<VwCartera>) siafaManejador.findAll(VwCartera.class, "fechaActivacion");
			
			CatParametros catParametrosA = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_CSV_EXTRAER_CARTERA);
			if("ACTIVO".equals(catParametrosA.getValor())){
				
				response.setHeader("Content-Disposition", "attachment; filename=" + "extraer_cartera.csv");
				response.setContentType("text/plain");//application/CSV
				PrintWriter out = response.getWriter();
				out.println("ID OPER,NUMERO CONTRATO,CIERRE,FECHA ACTIVACION,MES ACTIVACION,CRFC,TITULAR,FECHA NACIMIENTO,MONTO FINANCIADO,ENGANCHE,PORCENTAJE ENGANCHE,COMISION APERTURA,PORCENTAJE COM APERTURA,COMISION CEDIDA,PORCENTAJE COM CEDIDA,IMPORTE AUTO FINANCIADO,IMPORTE SEGURO AUTO,IMPORTE SEGURO VIDA,IMPORTE LOCALIZADOR,SERVICIO DE ASISTENCIA,GARANTIA ESTETICA,GARANTIA EXTENDIDA,PLUS KEY,CERO DEDUCIBLE,LLANTA RIN,ASIST FUNERARIA,CAR COVER,ACCESORIOS,OTROS GASTOS,MENSUALIDAD,CAPITAL NO EXIGIBLE,INTERES NO EXIGIBLE,IVA INTERES NO EXIGIBLE,CAPITAL EXIGIBLE,INTERES EXIGIBLE,IVA INTERES EXIGIBLE,CAPITAL VDO NO EXIGIBLE,CAPITAL VDO EXIGIBLE,INTERES VDO EXIGIBLE,IVA INTERES VDO EXIGIBLE,CUENTA ORDEN,CUENTA ORDEN 2,PROVISION ESPECIFICA,FONDO DE PROVISION,FECHA ULTIMO IMP,RECIBOS IMPAGADOS,SALDO IMPAGADOS,STATUS,PRESCRIPTOR,PRES RFC,PLAZO,TASA ANUAL,OFICINA,ASESOR,PRESCRIPTOR ,AGENTE,IMPORTE DUDOSO,PORC APLICABLE,FONDO ESPECIFICO MES ANTER,FONDO ESPECIFICO MES ACTUAL,FONDO DIFE,CODIGO INSOLVENCIA,PROVEEDOR,TIPO PERSONA,CARTERA,");				
				for (VwCartera conta : contenidoList) {
						out.println(mkRegister(conta));
				}
				out.close();
				
				
			}else{
				generadorExcel.generarArchivo(Archivos.CARTERA_TXT,  response, contenidoList);
			}
			
			forma.setForward(null);
			tiempo.imprimir();
			}
		


	}

	



	public String mkRegister(VwCartera conta) throws FinanMadridException {
		log.debug("Generar Reporte de Extrer Cartera...");
		try {
					
			StringBuilder contableTxt = new StringBuilder();
			
			if(conta.getIdOper()!=null){
				contableTxt.append(conta.getIdOper());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getNumeroContrato()!=null){
				System.out.println("numeroContrato: "+conta.getNumeroContrato());
				contableTxt.append(conta.getNumeroContrato());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
		
			if(conta.getCierre()!=null){
				String cadenaA = conta.getCierre().substring(8, 10);
				String cadenaB = conta.getCierre().substring(5, 7);
				String cadenaC = conta.getCierre().substring(0, 4);
				String cadenaFecha  = cadenaA+"/"+cadenaB+"/"+cadenaC;
				contableTxt.append(cadenaFecha);
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getFechaActivacion()!=null){
				String cadenaA = conta.getFechaActivacion().substring(8, 10);
				String cadenaB = conta.getFechaActivacion().substring(5, 7);
				String cadenaC = conta.getFechaActivacion().substring(0, 4);
				String cadenaFecha  = cadenaA+"/"+cadenaB+"/"+cadenaC;
				contableTxt.append(cadenaFecha);
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getMesActivacion()!=null){
				contableTxt.append(conta.getMesActivacion());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getCrfc()!=null){
				contableTxt.append(conta.getCrfc());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getTitular()!=null){
				contableTxt.append(conta.getTitular().replace (",", ""));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getFechaNacimiento()!=null){
				contableTxt.append(conta.getFechaNacimiento());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getMontoFinanciado()!=null){
				contableTxt.append(conta.getMontoFinanciado());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getEnganche()!=null){
				contableTxt.append(conta.getEnganche());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getPorcentajeEnganche()!=null){
				contableTxt.append(conta.getPorcentajeEnganche());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getComisionApertura()!=null){
				contableTxt.append(conta.getComisionApertura());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getPorcentajeComApertura()!=null){
				contableTxt.append(conta.getPorcentajeComApertura());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getComisionCedida()!=null){
				contableTxt.append(conta.getComisionCedida());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getPorcentajeComCedida()!=null){
				contableTxt.append(conta.getPorcentajeComCedida());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getImporteAutoFinanciado()!=null){
				contableTxt.append(conta.getImporteAutoFinanciado());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getImporteSeguroAuto()!=null){
				contableTxt.append(conta.getImporteSeguroAuto());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getImporteSeguroVida()!=null){
				contableTxt.append(conta.getImporteSeguroVida());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getImporteLocalizador()!=null){
				contableTxt.append(conta.getImporteLocalizador());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getImporteBeneficia()!=null){
				contableTxt.append(conta.getImporteBeneficia());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getGarantiaEstetica()!=null){
				contableTxt.append(conta.getGarantiaEstetica());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getGarantiaExtendida()!=null){
				contableTxt.append(conta.getGarantiaExtendida());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getPlusKey()!=null){
				contableTxt.append(conta.getPlusKey());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getCeroDeducible()!=null){
				contableTxt.append(conta.getCeroDeducible());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getLlantaRin()!=null){
				contableTxt.append(conta.getLlantaRin());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			if(conta.getAsistenciaFuneraria()!=null){
				contableTxt.append(conta.getAsistenciaFuneraria());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getCarCover()!=null){
				contableTxt.append(conta.getCarCover());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getAccesorios()!=null){
				contableTxt.append(conta.getAccesorios());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getOtrosGastos()!=null){
				contableTxt.append(conta.getOtrosGastos());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getMensualidad()!=null){
				contableTxt.append(conta.getMensualidad());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getCapitalNoExigible()!=null){
				contableTxt.append(conta.getCapitalNoExigible());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getInteresNoExigible()!=null){
				contableTxt.append(conta.getInteresNoExigible());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getIvaInteresNoExigible()!=null){
				contableTxt.append(conta.getIvaInteresNoExigible());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getCapitalExigible()!=null){
				contableTxt.append(conta.getCapitalExigible());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getInteresExigible()!=null){
				contableTxt.append(conta.getInteresExigible());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getIvaInteresExigible()!=null){
				contableTxt.append(conta.getIvaInteresExigible());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getCapitalVdoNoExigible()!=null){
				contableTxt.append(conta.getCapitalVdoNoExigible());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getCapitalVdoExigible()!=null){
				contableTxt.append(conta.getCapitalVdoExigible());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getInteresVdoExigible()!=null){
				contableTxt.append(conta.getInteresVdoExigible());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getIvaInteresVdoExigible()!=null){
				contableTxt.append(conta.getIvaInteresVdoExigible());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getCuentaOrden()!=null){
				contableTxt.append(conta.getCuentaOrden());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getCuentaOrden2()!=null){
				contableTxt.append(conta.getCuentaOrden2());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getProvisionEspecifica()!=null){
				contableTxt.append(conta.getProvisionEspecifica());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getFondoDeProvision()!=null){
				contableTxt.append(conta.getFondoDeProvision());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getFechaUltimoImp()!=null){
				String cadenaA = conta.getFechaUltimoImp().substring(8, 10);
				String cadenaB = conta.getFechaUltimoImp().substring(5, 7);
				String cadenaC = conta.getFechaUltimoImp().substring(0, 4);
				String cadenaFecha  = cadenaA+"/"+cadenaB+"/"+cadenaC;
				contableTxt.append(cadenaFecha);
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getRecibosImpagados()!=null){
				contableTxt.append(conta.getRecibosImpagados());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getSaldoImpagados()!=null){
				contableTxt.append(conta.getSaldoImpagados());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getStatus()!=null){
				contableTxt.append(conta.getStatus());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getPrescriptor()!=null){
				contableTxt.append(conta.getPrescriptor().replace (",", ""));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getPresRfc()!=null){
				contableTxt.append(conta.getPresRfc());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getPlazo()!=null){
				contableTxt.append(conta.getPlazo());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getTasaAnual()!=null){
				contableTxt.append(conta.getTasaAnual());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getOficina()!=null){
				contableTxt.append(conta.getOficina());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getAsesor()!=null){
				contableTxt.append(conta.getAsesor());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getPrescriptor()!=null){
				contableTxt.append(conta.getPrescriptor().replace (",", ""));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getAgente()!=null){
				contableTxt.append(conta.getAgente());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getImporteDudoso()!=null){
				contableTxt.append(conta.getImporteDudoso());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getPorcAplicable()!=null){
				contableTxt.append(conta.getPorcAplicable());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getFondoEspecificoMesAnter()!=null){
				contableTxt.append(conta.getFondoEspecificoMesAnter());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getFondoEspecificoMesActual()!=null){
				contableTxt.append(conta.getFondoEspecificoMesActual());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getFondoDife()!=null){
				contableTxt.append(conta.getFondoDife());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getCodigoInsolvencia()!=null){
				contableTxt.append(conta.getCodigoInsolvencia());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getProvedor()!=null){
				contableTxt.append(conta.getProvedor().replace (",", ""));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getTipoPersona()!=null){
				contableTxt.append(conta.getTipoPersona());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getCartera()!=null){
				contableTxt.append(conta.getCartera());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			

//			contableTxt.append(conta.getContableTxt());
			
			return contableTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar descripcion contable");
		}
	}
	

	
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		ProcesoCierreForm forma = (ProcesoCierreForm) baseForm;
		forma.setLblPerCont(cierreManejador.extraePeriodo());
		forma.setLstProcesos(cierreManejador.consultaProcesos());
		request.setAttribute("lstProcesosResul", forma.getLstProcesos());
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}


	public void setCierreManejador(ProcesoCierreService cierreManejador) {
		this.cierreManejador = cierreManejador;
	}

	public void setAsientosTxtManejador(AsientosTxtService asientosTxtManejador) {
		this.asientosTxtManejador = asientosTxtManejador;
	}

}