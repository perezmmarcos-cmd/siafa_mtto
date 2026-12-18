package finanmadrid.persistencia.pojo;

import java.util.Date;

import finanmadrid.persistencia.pojo.tarifas.CatTarifas;


public class FmatFtControlSubprime implements java.io.Serializable {
	private static final long serialVersionUID = -4676061196163370644L;
	
	private Long   idControlSubprime;
	private ProspectoOperaciones prospectoOperaciones;
	private String descripcionAuto;
	private String descripcionFaltantes;
	private Date   fecha;
	private String activo;
	private CatTarifas catTarifas;
	private String descripcionCotizacion;
	
	
	public FmatFtControlSubprime() {
		super();
	}
	
	public FmatFtControlSubprime(Long idControlSubprime) {
		this.idControlSubprime = idControlSubprime;

	}

	public FmatFtControlSubprime(Long idControlSubprime, ProspectoOperaciones prospectoOperaciones,
			String descripcionAuto, String descripcionFaltantes, Date fecha, String activo, CatTarifas catTarifas,
			String descripcionCotizacion) {
		super();
		this.idControlSubprime = idControlSubprime;
		this.prospectoOperaciones = prospectoOperaciones;
		this.descripcionAuto = descripcionAuto;
		this.descripcionFaltantes = descripcionFaltantes;
		this.fecha = fecha;
		this.activo = activo;
		this.catTarifas = catTarifas;
		this.descripcionCotizacion = descripcionCotizacion;
	}

	public Long getIdControlSubprime() {
		return idControlSubprime;
	}

	public void setIdControlSubprime(Long idControlSubprime) {
		this.idControlSubprime = idControlSubprime;
	}

	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}

	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}

	public String getDescripcionAuto() {
		return descripcionAuto;
	}

	public void setDescripcionAuto(String descripcionAuto) {
		this.descripcionAuto = descripcionAuto;
	}

	public String getDescripcionFaltantes() {
		return descripcionFaltantes;
	}

	public void setDescripcionFaltantes(String descripcionFaltantes) {
		this.descripcionFaltantes = descripcionFaltantes;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public String getActivo() {
		return activo;
	}

	public void setActivo(String activo) {
		this.activo = activo;
	}

	public CatTarifas getCatTarifas() {
		return catTarifas;
	}

	public void setCatTarifas(CatTarifas catTarifas) {
		this.catTarifas = catTarifas;
	}

	public String getDescripcionCotizacion() {
		return descripcionCotizacion;
	}

	public void setDescripcionCotizacion(String descripcionCotizacion) {
		this.descripcionCotizacion = descripcionCotizacion;
	}
		
	
}