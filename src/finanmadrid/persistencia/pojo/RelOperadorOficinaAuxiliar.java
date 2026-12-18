package finanmadrid.persistencia.pojo;


/**
 * RelOperadorOficinaAuxiliar entity. @author MyEclipse Persistence Tools
 */

public class RelOperadorOficinaAuxiliar implements java.io.Serializable {

	private static final long serialVersionUID = 1L;
	
	// Fields
	private Long idDatosPerNivel;
	private CatNivel1 catNivel1;
	private Long idDatosPerNivelOficina;

	// Constructors

	/** default constructor */
	public RelOperadorOficinaAuxiliar() {
	}

	/** minimal constructor */
	public RelOperadorOficinaAuxiliar(Long idDatosPerNivel) {
		this.idDatosPerNivel = idDatosPerNivel;
	}

	/** full constructor */
	public RelOperadorOficinaAuxiliar(Long idDatosPerNivel, CatNivel1 catNivel1, Long idDatosPerNivelOficina) {
		this.idDatosPerNivel = idDatosPerNivel;
		this.catNivel1 = catNivel1;
		this.idDatosPerNivelOficina = idDatosPerNivelOficina;
	}

	// Property accessors

	public Long getIdDatosPerNivel() {
		return this.idDatosPerNivel;
	}

	public void setIdDatosPerNivel(Long idDatosPerNivel) {
		this.idDatosPerNivel = idDatosPerNivel;
	}

	public CatNivel1 getCatNivel1() {
		return this.catNivel1;
	}

	public void setCatNivel1(CatNivel1 catNivel1) {
		this.catNivel1 = catNivel1;
	}

	public Long getIdDatosPerNivelOficina() {
		return this.idDatosPerNivelOficina;
	}

	public void setIdDatosPerNivelOficina(Long idDatosPerNivelOficina) {
		this.idDatosPerNivelOficina = idDatosPerNivelOficina;
	}

}