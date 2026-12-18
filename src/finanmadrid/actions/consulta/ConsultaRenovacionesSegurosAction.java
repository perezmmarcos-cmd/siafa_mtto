package finanmadrid.actions.consulta;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.consultas.ConsultaRenovacionesSegurosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.consulta.ConsultaRenovacionesSegurosForm;
import finanmadrid.persistencia.pojo.SqlConsultaRenovaciones;

public class ConsultaRenovacionesSegurosAction extends SiafaBaseAction{
	private ConsultaRenovacionesSegurosService consultaRenovacionesSegurosManejador;
	
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		ConsultaRenovacionesSegurosForm forma = (ConsultaRenovacionesSegurosForm) baseForm;
		List<SqlConsultaRenovaciones> sqlConsultaRenovaciones = new ArrayList<SqlConsultaRenovaciones>();
		
		if(forma.getOp() != null){
			if(!"".equals(forma.getOp())){
				if("consultar".equals(forma.getOp())){
					if(forma.getNombreArchivoEntrada() != null && forma.getNombreArchivoEntrada() != ""){
						sqlConsultaRenovaciones = (List<SqlConsultaRenovaciones>) consultaRenovacionesSegurosManejador.consultarRenovacionesSeguros(forma.getNombreArchivoEntrada());
					}else{
						sqlConsultaRenovaciones = (List<SqlConsultaRenovaciones>) consultaRenovacionesSegurosManejador.consultarRenovacionesSeguros();						
					}
					forma.setSqlResultado(sqlConsultaRenovaciones);
				}
				else if("xls".equals(forma.getOp())){
					
					if(forma.getNombreArchivoEntrada() != null && forma.getNombreArchivoEntrada() != ""){
						sqlConsultaRenovaciones = (List<SqlConsultaRenovaciones>) consultaRenovacionesSegurosManejador.consultarRenovacionesSeguros(forma.getNombreArchivoEntrada());
					}else{
						sqlConsultaRenovaciones = (List<SqlConsultaRenovaciones>) consultaRenovacionesSegurosManejador.consultarRenovacionesSeguros();						
					}
					
					if(sqlConsultaRenovaciones.size()!=0){
						generadorExcel.generarArchivo(Archivos.CONSULTA_RENOVACIONES, response, sqlConsultaRenovaciones);
						forma.setForward(null);
					}
					
				}
				else if("enviarAccion".equals(forma.getOp())){
					forma.getNombreArchivoEntrada();
				}
			}
		}
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
	}

	public void setConsultaRenovacionesSegurosManejador(ConsultaRenovacionesSegurosService consultaRenovacionesSegurosManejador) {
		this.consultaRenovacionesSegurosManejador = consultaRenovacionesSegurosManejador;
	}
	
}
