package finanmadrid.beans.apertura.pfisicas.infLaboral;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.Empleos;
import finanmadrid.persistencia.pojo.Prospecto;

@SuppressWarnings("unchecked")
public class EmpleoBean implements ValueObject
{
	private static final long serialVersionUID = 1L;
	private boolean saved = false;
	private Empleos empleo = null;
	private Prospecto pEmp = null;
	private List doms = new ArrayList();
	private List tels = new ArrayList();
	
	public List getDoms() {
		return doms;
	}
	public void setDoms(List doms) {
		this.doms = doms;
	}
	public Empleos getEmpleo() {
		return empleo;
	}
	public void setEmpleo(Empleos empleo) {
		this.empleo = empleo;
	}
	public List getTels() {
		return tels;
	}
	public void setTels(List tels) {
		this.tels = tels;
	}
	public Prospecto getPEmp() {
		return pEmp;
	}
	public void setPEmp(Prospecto emp) {
		pEmp = emp;
	}
	public boolean isSaved() {
		return saved;
	}
	public void setSaved(boolean saved) {
		this.saved = saved;
	}
}
