package finanmadrid.persistencia.pojo;

import java.util.Date;

public class FmatFtRegistroMensajesCobros implements java.io.Serializable {
	private static final long serialVersionUID = 6313717619791388620L;
	private Long     idMensajesCobros;
	private String   descripcionMensajes;
	private CatUsuarios catUsuarios;
	private FmatFtCatPantallaCobros fmatFtCatPantallaCobros;
	private Date fecha;
	
	public FmatFtRegistroMensajesCobros(Long idMensajesCobros, String descripcionMensajes, CatUsuarios catUsuarios,
			FmatFtCatPantallaCobros fmatFtCatPantallaCobros, Date fecha) {
		super();
		this.idMensajesCobros = idMensajesCobros;
		this.descripcionMensajes = descripcionMensajes;
		this.catUsuarios = catUsuarios;
		this.fmatFtCatPantallaCobros = fmatFtCatPantallaCobros;
		this.fecha = fecha;
	}

	public FmatFtRegistroMensajesCobros(Long idMensajesCobros) {
		this.idMensajesCobros = idMensajesCobros;
	}

	public FmatFtRegistroMensajesCobros() {
	
	}

	public Long getIdMensajesCobros() {
		return idMensajesCobros;
	}

	public void setIdMensajesCobros(Long idMensajesCobros) {
		this.idMensajesCobros = idMensajesCobros;
	}

	public String getDescripcionMensajes() {
		return descripcionMensajes;
	}

	public void setDescripcionMensajes(String descripcionMensajes) {
		this.descripcionMensajes = descripcionMensajes;
	}

	public CatUsuarios getCatUsuarios() {
		return catUsuarios;
	}

	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}

	public FmatFtCatPantallaCobros getFmatFtCatPantallaCobros() {
		return fmatFtCatPantallaCobros;
	}

	public void setFmatFtCatPantallaCobros(FmatFtCatPantallaCobros fmatFtCatPantallaCobros) {
		this.fmatFtCatPantallaCobros = fmatFtCatPantallaCobros;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	
}