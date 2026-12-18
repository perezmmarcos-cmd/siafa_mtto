package finanmadrid.dominio.consultas;

import java.util.List;

import finanmadrid.forms.consulta.ConsultaObservForm;
import finanmadrid.persistencia.ext.dao.ObservacionOperacionesExtDAO;
import finanmadrid.persistencia.pojo.SQLObserv;

@SuppressWarnings("unchecked")
public class ConsultaObservManejador //extends Manejador 
{	
//	private transient OperacionesExtDAO operDAO = new OperacionesExtDAO();	
	
//	public Long getIdOper(Long idProsOper)
//	{
//		try{
//			return operDAO.findByIdProsOper(idProsOper).getIdOper();	
//		}catch(Exception e){
//			catalogaError(e);
//		}
//		return null;
//	}
	
	public void cargarDatos(Object obj)
	{
		ConsultaObservForm forma = (ConsultaObservForm)obj; 
		Long idPros = new Long(forma.getIdProsOper());
		ObservacionOperacionesExtDAO observacionOperacionesExtDAO = new ObservacionOperacionesExtDAO(); 
		List<SQLObserv> listObserv = observacionOperacionesExtDAO.findObserv(idPros);
		forma.setLstTablaObserv(listObserv);
	}	
}


















