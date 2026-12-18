package finanmadrid.beans.apertura.solicitud.fisica;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.ext.pojo.DomiciliosExt;
import finanmadrid.persistencia.ext.pojo.EmpleosExt;
import finanmadrid.persistencia.ext.pojo.TelefonosExt;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Empleos;

public class EmpleoBean implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	private EmpleosExt emp = new EmpleosExt(new Empleos());
	private String status = "";
	private List<DomiciliosExt> doms = new ArrayList<DomiciliosExt>();
	private List<TelefonosExt> tels = new ArrayList<TelefonosExt>();
	public EmpleosExt getEmp() {
		return emp;
	}
	public void setEmp(EmpleosExt emp) {
		this.emp = emp;
	}
	public List<DomiciliosExt> getDoms() {
		return doms;
	}
	public void setDoms(List<DomiciliosExt> doms) {
		this.doms = doms;
	}
	public List<TelefonosExt> getTels() {
		return tels;
	}
	public void setTels(List<TelefonosExt> tels) {
		this.tels = tels;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public DomiciliosExt getDom()
	{
		for(DomiciliosExt dom : /*int i=0; i<*/doms/*.size();i++*/)
		{
			return dom;
		}
		return new DomiciliosExt(new Domicilios());
	}
	public String getTelInx(int inx, int tp)
	{
		for(int i=0; i<tels.size();i++)
		{
			TelefonosExt tel = tels.get(i);
			if(tel.getTel().getCatTipoTelefonos() == null)
				continue;
			if(tel.getTel().getCatTipoTelefonos().getCveTipoTelefono().intValue()==tp)
				return tel.getTele();
			if(tel.getTel().getCatTipoTelefonos().getCveTipoTelefono().intValue()==5)
			{
				inx++;
				continue;
			}
			if(i == inx)	
				return tel.getTele();
		}
		return "";
	}
}
