package finanmadrid.actions.contabilidad;

import java.io.PrintWriter;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaAction;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.contabilidad.ExtraccionContableService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.UserException;
import finanmadrid.forms.contabilidad.ConsultaLayoutSciForm;
import finanmadrid.persistencia.pojo.CatCuentasContables;
import finanmadrid.persistencia.pojo.CatGuias;
import finanmadrid.persistencia.pojo.CatMinimo;
import finanmadrid.persistencia.pojo.CatTransacciones;
import finanmadrid.persistencia.pojo.FmatfTSCI;
import finanmadrid.persistencia.pojo.MapeoCuentasSci;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;

public class ConsultaLayoutSciAction extends SiafaAction {
	
	private ExtraccionContableService extraccionContableManejador;

	
	@SuppressWarnings("unchecked")
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, UserException{
		ConsultaLayoutSciForm forma=(ConsultaLayoutSciForm)form;
		log.info("Usuario:"+obtenerUsuario(request.getSession()).getUsuario()+" - Ingreso a Pantalla de ConsultaLayoutSciAction ...");		
		try {
			
			List<FmatfTSCI> fmatfTSCI = (List<FmatfTSCI>) siafaManejador.findByProperties(FmatfTSCI.class, "idBitacotaSci != ?  order by idBitacotaSci desc ", 0L);
			forma.setLstBitacoraSci(fmatfTSCI);
			return mapping.findForward("EXITO");
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en init.");
		}
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, UserException{
		ConsultaLayoutSciForm forma=(ConsultaLayoutSciForm)form;
		log.info("Usuario:"+obtenerUsuario(request.getSession()).getUsuario()+" - guardar ConsultaLayoutSciAction ...");		
		try {
			RelUsuarioPerfiles relUsuarioPerfiles = (RelUsuarioPerfiles) siafaManejador.findUniqueByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ", obtenerUsuario(request.getSession()).getIdUsuario());

			if(SiafaConstantes.GERENTE_CONTABILIDAD.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) || SiafaConstantes.PERFIL_ADMINISTRADOR.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())) {
				
				RegistroTiempos tiempo = new RegistroTiempos("ESTATUS_LAYOUT_SCI","ACTUALIZAR");
				tiempo.start();
				extraccionContableManejador.guardarBitacoraSci(forma.getIdBitacoraSciParametro());
				forma.setMensajeExito("Se cambio el estatus..");
				tiempo.detener();
				tiempo.imprimir();
				
			}else {
				forma.setMensajeExito("No es un perfil autorizado para realizar el cambio..");
			}
			
			List<FmatfTSCI> fmatfTSCI = (List<FmatfTSCI>) siafaManejador.findByProperties(FmatfTSCI.class, "idBitacotaSci != ?  order by idBitacotaSci desc ", 0L);
			forma.setLstBitacoraSci(fmatfTSCI);
			
			return mapping.findForward("EXITO");
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en init.");
		}
	}
	
	
	
	
	@SuppressWarnings("unchecked")
	public void exportarMapa(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, UserException{
		log.info("Usuario:"+obtenerUsuario(request.getSession()).getUsuario()+" -  exportarMapa...");		
		try {
			
			RegistroTiempos tiempo = new RegistroTiempos("REPORTE_CUENTAS_MAPEADAS","CONSULTAR");
			tiempo.start();

			List<MapeoCuentasSci> mapeoCuentasSci = (List<MapeoCuentasSci>) siafaManejador.findByProperties(MapeoCuentasSci.class, "idMapeoCuentasSci != ?  order by idMapeoCuentasSci asc ", 0L);
			response.setHeader("Content-Disposition", "attachment; filename=" + "cuentas_mapeadas_sci.csv");
			response.setContentType("text/plain");//application/CSV
			PrintWriter out = response.getWriter();
			out.println("CONCEPTO_CUENTA,CUENTA_FINANMADRID,TIPO_CARTERA,ESTATUS_CARTERA,CUENTA_SCI");				
			for (MapeoCuentasSci conta : mapeoCuentasSci) {
					out.println(mkRegister(conta));
			}
			out.close();
			
			tiempo.detener();
			tiempo.imprimir();
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en exportarMapa.");
		}
	}

	@SuppressWarnings("unchecked")
	public void exportarCuentasFinan(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, UserException{
		log.info("Usuario:"+obtenerUsuario(request.getSession()).getUsuario()+" -  exportarCuentasFinan...");		
		try {
			
			RegistroTiempos tiempo = new RegistroTiempos("REPORTE_CUENTAS_FINANMADRID","CONSULTAR");
			tiempo.start();

			List<CatCuentasContables> catCuentasContablesList = (List<CatCuentasContables>) siafaManejador.findByProperties(CatCuentasContables.class, "idCuenta != ?  order by idCuenta asc ", SiafaConstantes.CERO_LONG);
			response.setHeader("Content-Disposition", "attachment; filename=" + "cuentas_finanmadrid.csv");
			response.setContentType("text/plain");//application/CSV
			PrintWriter out = response.getWriter();
			out.println("CUENTA_FINANMADRID,DESCRIPCION");				
			for (CatCuentasContables conta : catCuentasContablesList) {
					out.println(mkRegisterCuentas(conta));
			}
			out.close();
			
			tiempo.detener();
			tiempo.imprimir();
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en exportarMapa.");
		}
	}
	
	@SuppressWarnings("unchecked")
	public void exportarTransacciones(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, UserException{
		log.info("Usuario:"+obtenerUsuario(request.getSession()).getUsuario()+" -  exportarTransacciones...");		
		try {
			
			RegistroTiempos tiempo = new RegistroTiempos("REPORTE_CSV_TRANSACCIONES","CONSULTAR");
			tiempo.start();

			List<CatTransacciones> catTransaccionesList = (List<CatTransacciones>) siafaManejador.findByProperties(CatTransacciones.class, "idTransaccion != ?  order by idTransaccion asc ", SiafaConstantes.CERO_LONG);
			response.setHeader("Content-Disposition", "attachment; filename=" + "transacciones_finanmadrid.csv");
			response.setContentType("text/plain");//application/CSV
			PrintWriter out = response.getWriter();
			out.println("ID_TRANSACCION,DESCRIPCION");				
			for (CatTransacciones conta : catTransaccionesList) {
					out.println(mkRegisterTransacciones(conta));
			}
			out.close();
			
			tiempo.detener();
			tiempo.imprimir();
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en exportarMapa.");
		}
	}
	
	@SuppressWarnings("unchecked")
	public void exportarGuia(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, UserException{
		log.info("Usuario:"+obtenerUsuario(request.getSession()).getUsuario()+" -  exportarTransacciones...");		
		try {
			
			RegistroTiempos tiempo = new RegistroTiempos("REPORTE_CSV_GUIA","CONSULTAR");
			tiempo.start();

			List<CatGuias> catGuiasList = (List<CatGuias>) siafaManejador.findByProperties(CatGuias.class, "idGuia != ?  order by idGuia asc ", SiafaConstantes.CERO_LONG);
			response.setHeader("Content-Disposition", "attachment; filename=" + "guia_finanmadrid.csv");
			response.setContentType("text/plain");//application/CSV
			PrintWriter out = response.getWriter();
			out.println("ID_GUIA,TABLA,CAMPO,ID_TRANSACCION,NATURALEZA,ID_CUENTA,CONDICION,ID_SUBIDENTIFICADOR");				
			for (CatGuias conta : catGuiasList) {
					out.println(mkRegisterGuia(conta));
			}
			out.close();
			
			tiempo.detener();
			tiempo.imprimir();
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en exportarGuia.");
		}
	}
	
	/**
	 * Reporte de guia
	 * @param conta
	 * @return
	 * @throws FinanMadridException
	 */
	public String mkRegisterGuia(CatGuias conta) throws FinanMadridException {
		System.out.println("Generar Reporte de guia...");
		try {
					
			StringBuilder contableTxt = new StringBuilder();
			
			if(conta.getIdGuia()!=null){
				contableTxt.append(conta.getIdGuia());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getTabla()!=null){
				contableTxt.append(conta.getTabla());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getCampo()!=null){
				contableTxt.append(conta.getCampo());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getCatTransacciones()!=null){
				contableTxt.append(conta.getCatTransacciones().getIdTransaccion());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getNaturaleza()!=null){
				contableTxt.append(conta.getNaturaleza());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getCatCuentasContables()!=null){
				contableTxt.append(conta.getCatCuentasContables().getIdCuenta());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getCondicion()!=null){
				contableTxt.append(conta.getCondicion());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getFmatfTCatSubidentificador()!=null){
				contableTxt.append(conta.getFmatfTCatSubidentificador().getIdSub());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			return contableTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar Reporte de guia");
		}
	}
	
	/**
	 * 
	 * @param conta
	 * @return
	 * @throws FinanMadridException
	 */
	public String mkRegister(MapeoCuentasSci conta) throws FinanMadridException {
		System.out.println("Generar Reporte de mapeo cuentas...");
		try {
					
			StringBuilder contableTxt = new StringBuilder();
			
			if(conta.getDescripcionConcepto()!=null){
				contableTxt.append(conta.getDescripcionConcepto());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getCatCuentasContables().getIdCuenta()!=null){
				contableTxt.append(conta.getCatCuentasContables().getIdCuenta().toString());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getFmatfTCatTiposCartera()!=null){
				contableTxt.append(conta.getFmatfTCatTiposCartera().getDescripcion().replace (",", ""));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getFmatfTCatEstatusCartera()!=null){
				contableTxt.append(conta.getFmatfTCatEstatusCartera().getDescripcion().replace (",", ""));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			CatMinimo catMinimo = (CatMinimo) siafaManejador.findUniqueByProperties(CatMinimo.class, "idMinimo = ? ", conta.getIdMapeoCuentasSci());
			
			if(catMinimo!=null){
				contableTxt.append(catMinimo.getClaveCiBanco()+".");
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			return contableTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar Reporte de mapeo cuentas");
		}
	}
	
	/**
	 * 
	 * @param conta
	 * @return
	 * @throws FinanMadridException
	 */
	public String mkRegisterCuentas(CatCuentasContables conta) throws FinanMadridException {
		System.out.println("Generar Reporte de cuentas finanmadrid...");
		try {
					
			StringBuilder contableTxt = new StringBuilder();
			
			if(conta.getIdCuenta()!=null){
				contableTxt.append(conta.getIdCuenta());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getDescripcion()!=null){
				contableTxt.append(conta.getDescripcion().toString());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			return contableTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar Reporte de cuentas finanmadrid");
		}
	}
	
	/**
	 * 
	 * @param conta
	 * @return
	 * @throws FinanMadridException
	 */
	public String mkRegisterTransacciones(CatTransacciones conta) throws FinanMadridException {
		System.out.println("Generar Reporte de transacciones...");
		try {
					
			StringBuilder contableTxt = new StringBuilder();
			
			if(conta.getIdTransaccion()!=null){
				contableTxt.append(conta.getIdTransaccion());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getDescripcion()!=null){
				contableTxt.append(conta.getDescripcion().toString());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			return contableTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar Reporte de transacciones");
		}
	}
	
	
	

	public void setExtraccionContableManejador(
			ExtraccionContableService extraccionContableManejador) {
		this.extraccionContableManejador = extraccionContableManejador;
	}


}
