package finanmadrid.persistencia.pojo;

import java.util.Date;


@SuppressWarnings("serial")
public class FmatFtEmpleoInegi implements java.io.Serializable, Comparable<FmatFtEmpleoInegi> {

	private Long idEmpleoInegi;
	private String descripcion;
	
	private String codigoInegi;
	private String subArea;
	private String cveUsuMod;
	private Date fchModifica;
	private FmatFtEmpleoInegi fmatFtEmpleoInegi;

	public FmatFtEmpleoInegi() {
	
	}

	public FmatFtEmpleoInegi(Long idEmpleoInegi) {
		this.idEmpleoInegi = idEmpleoInegi;
	}

	public FmatFtEmpleoInegi(Long idEmpleoInegi, String descripcion,
			String codigoInegi, String subArea, String cveUsuMod,
			Date fchModifica) {
		super();
		this.idEmpleoInegi = idEmpleoInegi;
		this.descripcion = descripcion;
		this.codigoInegi = codigoInegi;
		this.subArea = subArea;
		this.cveUsuMod = cveUsuMod;
		this.fchModifica = fchModifica;
	}

	public Long getIdEmpleoInegi() {
		return idEmpleoInegi;
	}

	public void setIdEmpleoInegi(Long idEmpleoInegi) {
		this.idEmpleoInegi = idEmpleoInegi;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getCodigoInegi() {
		return codigoInegi;
	}

	public void setCodigoInegi(String codigoInegi) {
		this.codigoInegi = codigoInegi;
	}

	public String getSubArea() {
		return subArea;
	}

	public void setSubArea(String subArea) {
		this.subArea = subArea;
	}

	public String getCveUsuMod() {
		return cveUsuMod;
	}

	public void setCveUsuMod(String cveUsuMod) {
		this.cveUsuMod = cveUsuMod;
	}

	public Date getFchModifica() {
		return fchModifica;
	}

	public void setFchModifica(Date fchModifica) {
		this.fchModifica = fchModifica;
	}

	public FmatFtEmpleoInegi getFmatFtEmpleoInegi() {
		return fmatFtEmpleoInegi;
	}

	public void setFmatFtEmpleoInegi(FmatFtEmpleoInegi fmatFtEmpleoInegi) {
		this.fmatFtEmpleoInegi = fmatFtEmpleoInegi;
	}

	@Override
	public int compareTo(FmatFtEmpleoInegi o) {
		return descripcion.compareToIgnoreCase(o.getDescripcion());	
	}
	
	
}