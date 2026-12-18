package finanmadrid.persistencia.pojo;

import java.util.Date;

public class FmatfTPr implements java.io.Serializable {

	private static final long serialVersionUID = 3816961642075112784L;
	private Long idPr;
	private FmatfCatPr fmatfCatPr;
	private ProspectoOperaciones prospectoOperaciones;
	private Date fechaAuditoria;
	
	public FmatfTPr() {
	}

	public FmatfTPr(Long idPr) {
		this.idPr = idPr;
	}

	public FmatfTPr(Long idPr, FmatfCatPr fmatfCatPr,
			ProspectoOperaciones prospectoOperaciones, Date fechaAuditoria) {
		super();
		this.idPr = idPr;
		this.fmatfCatPr = fmatfCatPr;
		this.prospectoOperaciones = prospectoOperaciones;
		this.fechaAuditoria = fechaAuditoria;
	}

	public Long getIdPr() {
		return idPr;
	}

	public void setIdPr(Long idPr) {
		this.idPr = idPr;
	}

	public FmatfCatPr getFmatfCatPr() {
		return fmatfCatPr;
	}

	public void setFmatfCatPr(FmatfCatPr fmatfCatPr) {
		this.fmatfCatPr = fmatfCatPr;
	}

	public Date getFechaAuditoria() {
		return fechaAuditoria;
	}

	public void setFechaAuditoria(Date fechaAuditoria) {
		this.fechaAuditoria = fechaAuditoria;
	}

	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}

	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}
	
}