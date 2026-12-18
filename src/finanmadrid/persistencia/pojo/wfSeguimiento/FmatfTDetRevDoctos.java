package finanmadrid.persistencia.pojo.wfSeguimiento;

import java.util.Date;

/**
 * FmatfTDetRevDoctos entity. @author MyEclipse Persistence Tools
 */

public class FmatfTDetRevDoctos implements java.io.Serializable {

	// Fields

	private FmatfTDetRevDoctosId id;
	private Date fechaRevision;
	private String nombreDocumento;
	// Constructors

	/** default constructor */
	public FmatfTDetRevDoctos() {
	}

	/** minimal constructor */
	public FmatfTDetRevDoctos(FmatfTDetRevDoctosId id) {
		this.id = id;
	}

	/** full constructor */
	public FmatfTDetRevDoctos(FmatfTDetRevDoctosId id, Date fechaRevision) {
		this.id = id;
		this.fechaRevision = fechaRevision;
	}

	// Property accessors

	public FmatfTDetRevDoctosId getId() {
		return this.id;
	}

	public void setId(FmatfTDetRevDoctosId id) {
		this.id = id;
	}

	public Date getFechaRevision() {
		return this.fechaRevision;
	}

	public void setFechaRevision(Date fechaRevision) {
		this.fechaRevision = fechaRevision;
	}

	public String getNombreDocumento() {
		return nombreDocumento;
	}

	public void setNombreDocumento(String nombreDocumento) {
		this.nombreDocumento = nombreDocumento;
	}

}