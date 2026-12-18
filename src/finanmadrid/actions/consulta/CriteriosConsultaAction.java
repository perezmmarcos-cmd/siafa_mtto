
package finanmadrid.actions.consulta;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.fmm.logger.RegistroTiempos;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.dominio.consultas.CriteriosConsultaService;
import finanmadrid.dominio.tarifas.FacultadesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.consulta.CriteriosConsultaForm;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatRoles;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.SqlUsuarioCriteriosConsulta;
import finanmadrid.persistencia.pojo.tarifas.CatVariantes;

public class CriteriosConsultaAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(CriteriosConsultaAction.class);

	private FacultadesService facultadesManejador;
	private static String facultad_cartera = "CRIT_CONS_SOLO_OFIC";
	private CriteriosConsultaService criteriosConsultaManejador;
	
	
	/**
	 * Consulta para visualizar la información de cliente en pantalla 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	public void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {
		CriteriosConsultaForm forma = (CriteriosConsultaForm) form;
		log.debug(forma.getUsr() + ": Consultando a Pantalla de Criterios Consulta..");
		RegistroTiempos tiempo = new RegistroTiempos("CRITERIOS_CONSULTA" + forma.imprimirParametrosEnConsulta(), "CONSULTAR");
		Rol rol = null;
		if (forma.getCboTipoCliente() != null){
			rol = Rol.getRolById(forma.getCboTipoCliente().toString());
		}
		
		Long cvePerfiles = null; 
		for (CatPerfiles catPerfiles: forma.getPerfilesUser()){
			cvePerfiles = catPerfiles.getCvePerfil();
		}
		
		forma.getPaginadorCriterios().setMaxRows( criteriosConsultaManejador.contarConsultaXusurio(forma.getPersonaBean(), rol, forma.getContrato(), forma
				.getCboStatus(), forma.getCboTipoPlan(), Parser.mkDate(forma.getFechaInicial()), Parser.mkDate(forma.getFechaFin()), forma.getIdNivel1(),cvePerfiles,forma.getUser().getIdUsuario()));
		forma.getPaginadorCriterios().updateCurrentPage(request);
		forma.setElementList((List<SqlUsuarioCriteriosConsulta>) 
				criteriosConsultaManejador.consultarXusurio(forma.getPersonaBean(), 
															rol, 
															forma.getContrato(), 
															forma.getCboStatus(), 
															forma.getCboTipoPlan(), 
															Parser.mkDate(forma.getFechaInicial()), 
															Parser.mkDate(forma.getFechaFin()), 
															forma.getIdNivel1(), 
															forma.getPaginadorCriterios(),
															cvePerfiles,
															forma.getUser().getIdUsuario()
															));
		tiempo.imprimir();
	}
	
	
	
	/**
	 * Genera Reporte XLS para la pantalla de criterios consulta
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @throws FinanMadridException
	 */
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		CriteriosConsultaForm forma = (CriteriosConsultaForm) form;
		log.debug(forma.getUsr() + ": Exportando Reporte XLS en Pantalla de Criterios Consulta..");

		Rol rol = null;
		if (forma.getCboTipoCliente() != null){
			rol = Rol.getRolById(forma.getCboTipoCliente().toString());
		}
		
		Long cvePerfiles = null; 
		for (CatPerfiles catPerfiles:forma.getPerfilesUser()){
			cvePerfiles = catPerfiles.getCvePerfil();
		}
		List<SqlUsuarioCriteriosConsulta> lista = (List<SqlUsuarioCriteriosConsulta>) 
		criteriosConsultaManejador.consultarXusurio(forma.getPersonaBean(), 
													rol, 
													forma.getContrato(), 
													forma.getCboStatus(), 
													forma.getCboTipoPlan(), 
													Parser.mkDate(forma.getFechaInicial()), 
													Parser.mkDate(forma.getFechaFin()), 
													forma.getIdNivel1(), 														
													cvePerfiles,
													forma.getUser().getIdUsuario()
													);
		
		if ( lista == null || lista.isEmpty()) {
			throw new ValidationException("msg.rpt.noRegistros");
		}
		
//		CriteriosConsultaXLS xls = new CriteriosConsultaXLS(lista);
//		xls.generarExcel(request, response, "", "", "Criterios Consulta XLS");

		
		
		response.setHeader("Content-Disposition", "attachment; filename=" + "criterios_consulta.csv");
		response.setContentType("text/plain");//application/CSV
		PrintWriter out;
		try {
			out = response.getWriter();
			out.println("CONTRATO,TIPO,NOMBRE DE CLIENTE,FECHA ACTIVACION,ESTATUS,IMPORTE FINANCIADO,SALDO INSOLUTO,IMPORTE IMPAGADO,ASESOR,OFICINA,ASESOR_MULTIMARCA,SUCURSAL_BANCO,REGIONAL_BANCO,REESTRUCTURA");				
			for (SqlUsuarioCriteriosConsulta conta : lista) {
					out.println(mkRegister(conta));
			}
			out.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		
		forma.setForward(null);
	}
	
	
	
	public String mkRegister(SqlUsuarioCriteriosConsulta conta) throws FinanMadridException {
		log.debug("Generar Reporte de Criterios Consulta...");
		try {
					
			StringBuilder contableTxt = new StringBuilder();
			
			if(conta.getNumeroContrato()!=null){
				contableTxt.append(conta.getNumeroContrato());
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
		
			if(conta.getNombreCliente()!=null){
						contableTxt.append(conta.getNombreCliente());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getFechaActivacion()!=null){
				String fecha = Parser.shDate(conta.getFechaActivacion());
				contableTxt.append(fecha);
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getEstatus()!=null){
				contableTxt.append(conta.getEstatus());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getFinanciadoFormateado()!=null){
				contableTxt.append(conta.getFinanciadoFormateado().replace (",", ""));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getInsolutoFormateado()!=null){
				contableTxt.append(conta.getInsolutoFormateado().replace (",", ""));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getImpagadoFormateado()!=null){
				contableTxt.append(conta.getImpagadoFormateado().replace (",", ""));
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
			
			if(conta.getOficina()!=null){
				contableTxt.append(conta.getOficina());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getVendedor()!=null){
				contableTxt.append(conta.getVendedor());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getSucursalCi()!=null){
				contableTxt.append(conta.getSucursalCi());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getRegionalCi()!=null){
				contableTxt.append(conta.getRegionalCi());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getReestructurado()!=null){
				contableTxt.append(conta.getReestructurado());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			return contableTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar criterios consulta");
		}
	}
	
	
	private void obtenerCombos(CriteriosConsultaForm forma)throws FinanMadridException{
		try {
			
			forma.getTipoPlanLista().addAll(getCatalogosService().getCatalogoComoClaveDescripcion(CatVariantes.class, "idVariante", "descripcion"));
			
			forma.getTipoClienteLista().add(new ClaveDescripcion("  AMBOS  "));
			forma.getTipoClienteLista().addAll(getCatalogosService().getCatalogoComoClaveDescripcion(CatRoles.class,"idRol","descripcion", Order.asc("descripcion"), false, "idRol"
					, Long.parseLong(Rol.DEPOSITARIO.getId())
					, Long.parseLong(Rol.CONYUGE.getId())
					, Long.parseLong(Rol.REFERENCIA_COMERCIAL.getId())
					, Long.parseLong(Rol.EMPLEO.getId())
					, Long.parseLong(Rol.BENEFICIARIO.getId())
					, Long.parseLong(Rol.VEHICULO.getId())
					, Long.parseLong(Rol.REFERENCIA_PERSONAL.getId())
					, Long.parseLong(Rol.REF_COBRANZA.getId())
					, Long.parseLong(Rol.ACCIONISTA.getId())
					));
			
			
			forma.getTipoEstatusLista().addAll(getCatalogosService().getCatalogoComoClaveDescripcion(CatStatusOperacion.class,"cveStatus","descripcion", Order.asc("descripcion"), false, "cveStatus"
					, EstatusOperacion.APROBADO.getClave()
					, EstatusOperacion.CONDICIONADA.getClave()
					, EstatusOperacion.FRAUDE_DEL_CLIENTE.getClave()
					, EstatusOperacion.INGRESADA.getClave()
					, EstatusOperacion.PRE_APROBADA.getClave()
					, EstatusOperacion.PAGO_PARCIAL_SINIESTRO.getClave()
					, EstatusOperacion.PARCIAL.getClave()
					, EstatusOperacion.RECHAZADO.getClave()
					, EstatusOperacion.RECONCIDERAR.getClave()
					, EstatusOperacion.VERIFICADA.getClave()
					, EstatusOperacion.CANCELADO.getClave()
					));
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al obtener combos de criterios consulta.");
		}
	}
	
	public void setCriteriosConsultaManejador( CriteriosConsultaService criteriosConsultaManejador) {
		this.criteriosConsultaManejador = criteriosConsultaManejador;
	}

	public void setFacultadesManejador(FacultadesService facultadesManejador) {
		this.facultadesManejador = facultadesManejador;
	}





	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		CriteriosConsultaForm forma = (CriteriosConsultaForm) form;
		
		if(facultadesManejador.validaFacultades(forma.getUser(), facultad_cartera)){
			forma.setIdNivel1(  criteriosConsultaManejador.obtieneOficinaUsuario(forma.getUser()));
		}
		
		obtenerCombos(forma);
		
	}
	
}