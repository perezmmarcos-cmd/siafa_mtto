package finanmadrid.persistencia.ext.pojo;

import finanmadrid.persistencia.pojo.Empleos;

public class EmpleosExt  
{
	private Empleos emp = null;
	
	public EmpleosExt( Empleos emp)
	{
		this.emp = emp;
	}
	public Empleos getEmp() {
		return emp;
	}
	public void setEmp(Empleos emp) {
		this.emp = emp;
	}
	public String getActividad()
	{
		if(emp.getCatActividades() == null)
			return "";
		return emp.getCatActividades().getDescripcion();	
	}
	
	public String getTpContra()
	{
		if(emp.getCatTiposContrato() == null)
			return "";
		return emp.getCatTiposContrato().getDescripcion();
	}
	public String getEmail()
	{
		if(emp.getEmail() == null)
			return "";
		return emp.getEmail();
	}
	public String getPaginaWeb()
	{
		if(emp.getPaginaWeb() == null)
			return "";
		return emp.getPaginaWeb();
	}
	public String getGiro()
	{
		if(emp.getGiro() == null)
			return "";
		return emp.getGiro();
	}

	public String getNombre()
	{
		if(emp.getNombre() == null)
			return "";
		return emp.getNombre();
	}
	public String getPuesto()
	{
		if(emp.getPuesto() == null)
			return "";
		return emp.getPuesto();
	}
	
	
	public String getPuestoAniosMeses(){
		Long anios = 0L;
		Long meses = 0L;
		
		if(emp.getAniosLaborados()!=null ){
			anios =  emp.getAniosLaborados();
		}
		if(emp.getMesesLaborados()!=null ){
			meses = emp.getMesesLaborados(); 
		}
		
		return ""+anios+" AÑOS "+meses+" MESES"; 
	}
	
	
}
