package finanmadrid.persistencia.pojo;

import java.util.Date;

@SuppressWarnings("serial")
public class FmatfTEstudioSocioeconomico implements java.io.Serializable {
	private Long idEstudioSocioeconomico;
	private ProspectoOperaciones prospectoOperaciones;
	private FmatfCatClasificaSocioeconomico fmatfCatClasificaSocioeconomico;
	/*
	private FmatfCatTipoSocioeconomico fmatfCatTipoSocioeconomico;
	private String cargoAlProspecto;
	*/
	
	
	
	private Date fecha;
    private CatUsuarios catUsuarios;
    
    private Long casaOpcion;
    private Long casaFinanmadrid;
    private Long casaProspecto;
    private Long empleoOpcion;
    private Long empleoFinanmadrid;
    private Long empleoProspecto;
    private String observacionesAnalisis;

	public FmatfTEstudioSocioeconomico() {
		super();
	}
	
	public FmatfTEstudioSocioeconomico(Long idEstudioSocioeconomico,
			ProspectoOperaciones prospectoOperaciones,
			FmatfCatClasificaSocioeconomico fmatfCatClasificaSocioeconomico,
			Date fecha, CatUsuarios catUsuarios, Long casaOpcion,
			Long casaFinanmadrid, Long casaProspecto, Long empleoOpcion,
			Long empleoFinanmadrid, Long empleoProspecto,
			String observacionesAnalisis) {
		super();
		this.idEstudioSocioeconomico = idEstudioSocioeconomico;
		this.prospectoOperaciones = prospectoOperaciones;
		this.fmatfCatClasificaSocioeconomico = fmatfCatClasificaSocioeconomico;
		this.fecha = fecha;
		this.catUsuarios = catUsuarios;
		this.casaOpcion = casaOpcion;
		this.casaFinanmadrid = casaFinanmadrid;
		this.casaProspecto = casaProspecto;
		this.empleoOpcion = empleoOpcion;
		this.empleoFinanmadrid = empleoFinanmadrid;
		this.empleoProspecto = empleoProspecto;
		this.observacionesAnalisis = observacionesAnalisis;
	}



	public Long getCasaOpcion() {
		return casaOpcion;
	}



	public void setCasaOpcion(Long casaOpcion) {
		this.casaOpcion = casaOpcion;
	}



	public Long getCasaFinanmadrid() {
		return casaFinanmadrid;
	}



	public void setCasaFinanmadrid(Long casaFinanmadrid) {
		this.casaFinanmadrid = casaFinanmadrid;
	}



	public Long getCasaProspecto() {
		return casaProspecto;
	}



	public void setCasaProspecto(Long casaProspecto) {
		this.casaProspecto = casaProspecto;
	}



	public Long getEmpleoOpcion() {
		return empleoOpcion;
	}



	public void setEmpleoOpcion(Long empleoOpcion) {
		this.empleoOpcion = empleoOpcion;
	}



	public Long getEmpleoFinanmadrid() {
		return empleoFinanmadrid;
	}



	public void setEmpleoFinanmadrid(Long empleoFinanmadrid) {
		this.empleoFinanmadrid = empleoFinanmadrid;
	}



	public Long getEmpleoProspecto() {
		return empleoProspecto;
	}



	public void setEmpleoProspecto(Long empleoProspecto) {
		this.empleoProspecto = empleoProspecto;
	}



	public String getObservacionesAnalisis() {
		return observacionesAnalisis;
	}



	public void setObservacionesAnalisis(String observacionesAnalisis) {
		this.observacionesAnalisis = observacionesAnalisis;
	}



	public CatUsuarios getCatUsuarios() {
		return catUsuarios;
	}

	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}

	public Long getIdEstudioSocioeconomico() {
		return idEstudioSocioeconomico;
	}
	public void setIdEstudioSocioeconomico(Long idEstudioSocioeconomico) {
		this.idEstudioSocioeconomico = idEstudioSocioeconomico;
	}
	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}
	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}
	public FmatfCatClasificaSocioeconomico getFmatfCatClasificaSocioeconomico() {
		return fmatfCatClasificaSocioeconomico;
	}
	public void setFmatfCatClasificaSocioeconomico(
			FmatfCatClasificaSocioeconomico fmatfCatClasificaSocioeconomico) {
		this.fmatfCatClasificaSocioeconomico = fmatfCatClasificaSocioeconomico;
	}


	public Date getFecha() {
		return fecha;
	}
	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}







	
	
}