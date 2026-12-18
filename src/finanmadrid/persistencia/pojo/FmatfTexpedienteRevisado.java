package finanmadrid.persistencia.pojo;

import java.util.Date;

@SuppressWarnings("serial")
public class FmatfTexpedienteRevisado implements java.io.Serializable {

	private Long idExpedienteRevisado;
	private Long idDoc;
	private ProspectoOperaciones prospectoOperaciones;
	private CatUsuarios catUsuarios;
	private String categoria;
	private String nombreArchivo;
	private String revisado;
	private Date fecha;
	

	public FmatfTexpedienteRevisado(Long idExpedienteRevisado, Long idDoc, ProspectoOperaciones prospectoOperaciones,
			CatUsuarios catUsuarios, String categoria, String nombreArchivo, String revisado, Date fecha) {
		super();
		this.idExpedienteRevisado = idExpedienteRevisado;
		this.idDoc = idDoc;
		this.prospectoOperaciones = prospectoOperaciones;
		this.catUsuarios = catUsuarios;
		this.categoria = categoria;
		this.nombreArchivo = nombreArchivo;
		this.revisado = revisado;
		this.fecha = fecha;
	}

	public FmatfTexpedienteRevisado() {
		super();
	}

	public Long getIdExpedienteRevisado() {
		return idExpedienteRevisado;
	}

	public void setIdExpedienteRevisado(Long idExpedienteRevisado) {
		this.idExpedienteRevisado = idExpedienteRevisado;
	}

	public Long getIdDoc() {
		return idDoc;
	}

	public void setIdDoc(Long idDoc) {
		this.idDoc = idDoc;
	}

	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}

	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}

	public CatUsuarios getCatUsuarios() {
		return catUsuarios;
	}

	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public String getNombreArchivo() {
		return nombreArchivo;
	}

	public void setNombreArchivo(String nombreArchivo) {
		this.nombreArchivo = nombreArchivo;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public String getRevisado() {
		return revisado;
	}

	public void setRevisado(String revisado) {
		this.revisado = revisado;
	}
		
		
}