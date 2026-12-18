
package finanmadrid.dominio.reportes.comercial;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.Manejador;
import finanmadrid.forms.procesos.reportes.ReportesBuroForm;
import finanmadrid.persistencia.ext.dao.SqlRptJatoExtDAO;
import finanmadrid.persistencia.pojo.SqlRptJato;

public class ReporteJatoManejador extends Manejador{

	public void limpiar(Object obj){
		ReportesBuroForm forma = (ReportesBuroForm)obj;		
		forma.setCboTipoPersona("");
	}
	
	public List<SqlRptJato> controlaFechasMarca(String dato1, String dato2){
		SqlRptJatoExtDAO dao =new SqlRptJatoExtDAO();
		return dao.rptJatoMarcas(dato1, dato2);
	}

	public List<SqlRptJato> controlaFechasPlazo(String dato1, String dato2){
		SqlRptJatoExtDAO dao =new SqlRptJatoExtDAO();
		return dao.rptJatoPlazo(dato1, dato2);
	}
	
	public List<SqlRptJato> controlaFechasEstado(String dato1, String dato2){
		SqlRptJatoExtDAO dao =new SqlRptJatoExtDAO();
		return dao.rptJatoEstado(dato1, dato2);
	}
	
	public List<SqlRptJato> controlaFechasUsado(String dato1, String dato2){
		SqlRptJatoExtDAO dao =new SqlRptJatoExtDAO();
		return dao.rptJatoUso(dato1, dato2);
	}	
	
	public List<String> getTitlesMarca()//DATA; DATA_ALL; SHORT; SHORT_ALL; 
	{
		List<String> titles = new ArrayList<String>();
		titles.add("MARCA");
		titles.add("CANTIDAD");
		return titles;
	}
	
}
