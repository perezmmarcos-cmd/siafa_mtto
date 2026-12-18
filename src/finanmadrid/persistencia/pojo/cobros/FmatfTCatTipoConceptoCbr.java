package finanmadrid.persistencia.pojo.cobros;

import java.util.HashSet;
import java.util.Set;

/**
 * FmatfTCatTipoConceptoCbr entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCatTipoConceptoCbr implements java.io.Serializable {

	private static final long serialVersionUID = 1045067398182376334L;
			
	private Long idTipoConcepto;
	private String descripcion;
	private Set<FmatfTCatConceptoCobros> fmatfTCatConceptoCobroses = new HashSet<FmatfTCatConceptoCobros>(0);

	// Constructors

	/** default constructor */
	public FmatfTCatTipoConceptoCbr() {
	}

	/** minimal constructor */
	public FmatfTCatTipoConceptoCbr(Long idTipoConcepto, String descripcion) {
		this.idTipoConcepto = idTipoConcepto;
		this.descripcion = descripcion;
	}

	/** full constructor */
	public FmatfTCatTipoConceptoCbr(Long idTipoConcepto, String descripcion, Set<FmatfTCatConceptoCobros> fmatfTCatConceptoCobroses) {
		this.idTipoConcepto = idTipoConcepto;
		this.descripcion = descripcion;
		this.fmatfTCatConceptoCobroses = fmatfTCatConceptoCobroses;
	}

	// Property accessors

	public Long getIdTipoConcepto() {
		return this.idTipoConcepto;
	}

	public void setIdTipoConcepto(Long idTipoConcepto) {
		this.idTipoConcepto = idTipoConcepto;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Set<FmatfTCatConceptoCobros> getFmatfTCatConceptoCobroses() {
		return this.fmatfTCatConceptoCobroses;
	}

	public void setFmatfTCatConceptoCobroses(Set<FmatfTCatConceptoCobros> fmatfTCatConceptoCobroses) {
		this.fmatfTCatConceptoCobroses = fmatfTCatConceptoCobroses;
	}

}