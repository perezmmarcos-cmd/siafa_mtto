package finanmadrid.beans.solicitud;

import java.util.List;

import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.ProspectosMorales;

public class ActualizaBean 
{
	private Domicilios dom;
	private List<AccTelefonable> teles;
	//private HashMap<Long, Telefonos>teles;
	private ProspectosFisicos pfisico;
	private ProspectosMorales pMorales;
	private TipoPersona tipoPersona;
	private Long idPersona;
	public Domicilios getDom() {
		return dom;
	}
	public void setDom(Domicilios dom) {
		this.dom = dom;
	}
	/*
	public HashMap<Long, Telefonos> getTeles() {
		return teles;
	}
	public void setTeles(HashMap<Long, Telefonos> teles) {
		this.teles = teles;
	}*/
	public ProspectosFisicos getPfisico() {
		return pfisico;
	}
	public void setPfisico(ProspectosFisicos pfisico) {
		this.pfisico = pfisico;
	}
	public ProspectosMorales getpMorales() {
		return pMorales;
	}
	public void setpMorales(ProspectosMorales pMorales) {
		this.pMorales = pMorales;
	}
	public List<AccTelefonable> getTeles() {
		return teles;
	}
	public void setTeles(List<AccTelefonable> teles) {
		this.teles = teles;
	}
	public TipoPersona getTipoPersona() {
		return tipoPersona;
	}
	public void setTipoPersona(TipoPersona tipoPersona) {
		this.tipoPersona = tipoPersona;
	}
	public Long getIdPersona() {
		return idPersona;
	}
	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}
		
}
