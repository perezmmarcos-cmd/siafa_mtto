package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * AccionesCobranza entity. @author MyEclipse Persistence Tools
 */

public class AccionesCobranza implements java.io.Serializable 
{
	private static final long serialVersionUID = 1L;
	private Long idAcccionCobranza;
	private RelDetalleCartera relDetalleCartera;
	private CatRespuestaCliente catRespuestaCliente;
	private CatActividadCobranza catActividadCobranza;
	private CatUsuarios catUsuarios;
	private CatSeguimientoCobranza catSeguimientoCobranza;
	private String comentario;
	private Date fecha;
	private Double montoCondonacion;
	private Long   reciboCondonacion;
	// Constructors

	/** default constructor */
	public AccionesCobranza() {
	}

	/** minimal constructor */
	public AccionesCobranza(Long idAcccionCobranza) {
		this.idAcccionCobranza = idAcccionCobranza;
	}

	/** full constructor */
	public AccionesCobranza(Long idAcccionCobranza,
			RelDetalleCartera relDetalleCartera,
			CatRespuestaCliente catRespuestaCliente,
			CatActividadCobranza catActividadCobranza, CatUsuarios catUsuarios,
			CatSeguimientoCobranza catSeguimientoCobranza, String comentario,
			Date fecha) {
		this.idAcccionCobranza = idAcccionCobranza;
		this.relDetalleCartera = relDetalleCartera;
		this.catRespuestaCliente = catRespuestaCliente;
		this.catActividadCobranza = catActividadCobranza;
		this.catUsuarios = catUsuarios;
		this.catSeguimientoCobranza = catSeguimientoCobranza;
		this.comentario = comentario;
		this.fecha = fecha;
	}

	public AccionesCobranza(RelDetalleCartera relDetalleCartera, CatActividadCobranza catActividadCobranza, 
		CatRespuestaCliente catRespuestaCliente, CatSeguimientoCobranza catSeguimientoCobranza, String comentario, Date fecha, 
		CatUsuarios catUsuarios) 
	{
		this.relDetalleCartera = relDetalleCartera;
		this.catRespuestaCliente = catRespuestaCliente;
		this.catActividadCobranza = catActividadCobranza;
		this.catUsuarios = catUsuarios;
		this.catSeguimientoCobranza = catSeguimientoCobranza;
		this.comentario = comentario;
		this.fecha = fecha;
	}

	// Property accessors

	public Long getIdAcccionCobranza() {
		return this.idAcccionCobranza;
	}

	public void setIdAcccionCobranza(Long idAcccionCobranza) {
		this.idAcccionCobranza = idAcccionCobranza;
	}

	public RelDetalleCartera getRelDetalleCartera() {
		return this.relDetalleCartera;
	}

	public void setRelDetalleCartera(RelDetalleCartera relDetalleCartera) {
		this.relDetalleCartera = relDetalleCartera;
	}

	public CatRespuestaCliente getCatRespuestaCliente() {
		return this.catRespuestaCliente;
	}

	public void setCatRespuestaCliente(CatRespuestaCliente catRespuestaCliente) {
		this.catRespuestaCliente = catRespuestaCliente;
	}

	public CatActividadCobranza getCatActividadCobranza() {
		return this.catActividadCobranza;
	}

	public void setCatActividadCobranza(
			CatActividadCobranza catActividadCobranza) {
		this.catActividadCobranza = catActividadCobranza;
	}

	public CatUsuarios getCatUsuarios() {
		return this.catUsuarios;
	}

	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}

	public CatSeguimientoCobranza getCatSeguimientoCobranza() {
		return this.catSeguimientoCobranza;
	}

	public void setCatSeguimientoCobranza(
			CatSeguimientoCobranza catSeguimientoCobranza) {
		this.catSeguimientoCobranza = catSeguimientoCobranza;
	}

	public String getComentario() {
		return this.comentario;
	}

	public void setComentario(String comentario) {
		this.comentario = comentario;
	}

	public Date getFecha() {
		return this.fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public Double getMontoCondonacion() {
		return montoCondonacion;
	}

	public void setMontoCondonacion(Double montoCondonacion) {
		this.montoCondonacion = montoCondonacion;
	}

	public Long getReciboCondonacion() {
		return reciboCondonacion;
	}

	public void setReciboCondonacion(Long reciboCondonacion) {
		this.reciboCondonacion = reciboCondonacion;
	}
	
}