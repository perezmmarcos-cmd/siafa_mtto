package finanmadrid.actions.consulta;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.seguros.CampaniasService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.consulta.ResultadosCampaniaTelefonicaForm;
import finanmadrid.persistencia.pojo.SqlResultadoCampaniaTelefonica;

public class ResultadosCampaniaTelefonicaAction extends SiafaBaseAction{
	private CampaniasService campaniasManejador;
	
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response)
		throws ValidationException, FinanMadridException, Exception {

		ResultadosCampaniaTelefonicaForm forma = (ResultadosCampaniaTelefonicaForm) baseForm;
		List<SqlResultadoCampaniaTelefonica> sqlResultado = new ArrayList<SqlResultadoCampaniaTelefonica>();
		
		if(forma.getOp() != null){
			if(!"".equals(forma.getOp())){
			
				if("consultar".equals(forma.getOp())){
					sqlResultado = (List<SqlResultadoCampaniaTelefonica>) campaniasManejador.consultarResultadoCampania(forma);
					if(!sqlResultado.isEmpty()){
						forma.setSqlResultado(sqlResultado);
					}
				}
				if("xls".equals(forma.getOp())){
					sqlResultado = (List<SqlResultadoCampaniaTelefonica>) campaniasManejador.consultarResultadoCampania(forma);
					if(!sqlResultado.isEmpty()){
						forma.setSqlResultado(sqlResultado);
					}

					if(sqlResultado.size()!=0){
						generadorExcel.generarArchivo(Archivos.RESULTADO_CAMPANIA, response, sqlResultado);
						forma.setForward(null);
						
					}else{
						//forma.setMensajes("No se encontraron registros para la fecha indicada");
						//return mapping.findForward(forma.getForward());
					}
					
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

	public void setCampaniasManejador(CampaniasService campaniasManejador) {
		this.campaniasManejador = campaniasManejador;
	}

}
