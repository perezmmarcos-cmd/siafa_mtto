package finanmadrid.actions.reportes.auditoria;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.reportes.auditoria.RptAccionistasService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.auditoria.RptAccionistasForm;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.reportes.SqlReporteAccionistas;

/** 
 * @author MCHAVEZ
 * @version 1.0 
 * Clase que implementa la funcionalidad para generar el Reporte de Accionistas del área de Auditoria
 */

public class ReporteAccionistasAction extends MenuSiafaAction {

	private RptAccionistasService rptAccionistasManejador;

	protected void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException{
		
		RptAccionistasForm forma = (RptAccionistasForm) form;
				
		CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PERFILES_VER_EXP_AUDITORIA);
		forma.setMostrarModoAuditoria(false);
		@SuppressWarnings("unchecked")
		List<RelUsuarioPerfiles> consultalist = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ",forma.getUser().getIdUsuario());
		if(!consultalist.isEmpty()){
			for (RelUsuarioPerfiles element : consultalist) {
				if(Parser.mkLong(catParametros.getValor()).equals(element.getId().getCatPerfiles().getCvePerfil())) {
					forma.setMostrarModoAuditoria(true);
				}
			}
		}
		
		if(forma.getMostrarModoAuditoria() == true) {
			
			if(forma.getContrato() != null) {
				if(!"".equals(forma.getContrato())) {
					@SuppressWarnings("unchecked")
					List<Operaciones> operacionesList = (List<Operaciones>) siafaManejador.findByProperties(Operaciones.class, "numeroContrato like ? ","%"+forma.getContrato().trim()+"%");
					if(!operacionesList.isEmpty()) {
						forma.setListaOperaciones(operacionesList);
					}
				}
			}
			
		}else {
			String fechaInicio = forma.getTxtFechaInicio() + " " + forma.getCboHoraIni() + ":" + forma.getCboMinIni() + ":00";
			String fechaFin = forma.getTxtFechaFin() + " " + forma.getCboHoraFin() + ":" + forma.getCboMinFin() + ":00";
			
			List<SqlReporteAccionistas> contenidoList = rptAccionistasManejador.listaAccionistas(fechaInicio, fechaFin);
			
			if (contenidoList == null || contenidoList.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
			
			generadorExcel.generarArchivo(Archivos.ACCIONISTAS, response, contenidoList, fechaInicio, fechaFin);
				
			forma.setForward(null);
		}
	}
	
	public void cargaCombos(Object obj){
		RptAccionistasForm forma = (RptAccionistasForm)obj;
		forma.setLstHoraIni(llenaHoraMinutos(24));
		forma.setLstHoraFin(llenaHoraMinutos(24));
		forma.setLstMinIni(llenaHoraMinutos(60));
		forma.setLstMinFin(llenaHoraMinutos(60));
	}

	private List<NombreValor> llenaHoraMinutos(int i) {
		List<NombreValor> datos = new ArrayList<NombreValor>();
		for (int j = 0; j < i; j++) {
			String.valueOf(j);
			datos.add(new NombreValor(Parser.lpad(String.valueOf(j), '0', 2),
					Parser.lpad(String.valueOf(j), '0', 2)));
		}
		return datos;
	}
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form,	HttpServletRequest request) throws FinanMadridException, ValidationException {
		cargaCombos(form);
		RptAccionistasForm forma = (RptAccionistasForm) form;

		CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PERFILES_VER_EXP_AUDITORIA);
		
		forma.setMostrarModoAuditoria(false);
		@SuppressWarnings("unchecked")
		List<RelUsuarioPerfiles> consultalist = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ",forma.getUser().getIdUsuario());
		if(!consultalist.isEmpty()){
			for (RelUsuarioPerfiles element : consultalist) {
				if(Parser.mkLong(catParametros.getValor()).equals(element.getId().getCatPerfiles().getCvePerfil())) {
					forma.setMostrarModoAuditoria(true);
				}
			}
		}
		
		
	}
	
	public void setRptAccionistasManejador(RptAccionistasService rptAccionistasManejador) {
		this.rptAccionistasManejador = rptAccionistasManejador;
	}


}
