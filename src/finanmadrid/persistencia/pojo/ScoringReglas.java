package finanmadrid.persistencia.pojo;



/**
 * ScoringReglas entity. @author MyEclipse Persistence Tools
 */

public class ScoringReglas implements java.io.Serializable {
	private static final long serialVersionUID = 1L;
	
	// Fields

	private Long idScoringRegla;
	private CatDictamen catDictamenByDictamenDespuesRegla;
	private ScoringPerfil scoringPerfil;
	private CatDictamen catDictamenByDictamenAntesRegla;
	private Long idRegla;
	private String nombre;
	private String valor;
	
	// Constructors

	/** default constructor */
	public ScoringReglas() {
	}

	/** minimal constructor */
	public ScoringReglas(Long idScoringRegla, ScoringPerfil scoringPerfil) {
		this.idScoringRegla = idScoringRegla;
		this.scoringPerfil = scoringPerfil;
	}

	/** full constructor */
	public ScoringReglas(Long idScoringRegla, CatDictamen catDictamenByDictamenDespuesRegla, ScoringPerfil scoringPerfil, CatDictamen catDictamenByDictamenAntesRegla, Long idRegla,
			String nombre, String valor) {
		this.idScoringRegla = idScoringRegla;
		this.catDictamenByDictamenDespuesRegla = catDictamenByDictamenDespuesRegla;
		this.scoringPerfil = scoringPerfil;
		this.catDictamenByDictamenAntesRegla = catDictamenByDictamenAntesRegla;
		this.idRegla = idRegla;
		this.nombre = nombre;
		this.valor = valor;
	}
	
	public ScoringReglas(CatDictamen catDictamenByDictamenDespuesRegla, ScoringPerfil scoringPerfil, CatDictamen catDictamenByDictamenAntesRegla, Long idRegla, String nombre, String valor) {
		super();
		this.catDictamenByDictamenDespuesRegla = catDictamenByDictamenDespuesRegla;
		this.scoringPerfil = scoringPerfil;
		this.catDictamenByDictamenAntesRegla = catDictamenByDictamenAntesRegla;
		this.idRegla = idRegla;
		this.nombre = nombre;
		this.valor = valor;
	}

	// Property accessors

	public Long getIdScoringRegla() {
		return this.idScoringRegla;
	}

	public void setIdScoringRegla(Long idScoringRegla) {
		this.idScoringRegla = idScoringRegla;
	}

	public CatDictamen getCatDictamenByDictamenDespuesRegla() {
		return this.catDictamenByDictamenDespuesRegla;
	}

	public void setCatDictamenByDictamenDespuesRegla(CatDictamen catDictamenByDictamenDespuesRegla) {
		this.catDictamenByDictamenDespuesRegla = catDictamenByDictamenDespuesRegla;
	}

	public ScoringPerfil getScoringPerfil() {
		return this.scoringPerfil;
	}

	public void setScoringPerfil(ScoringPerfil scoringPerfil) {
		this.scoringPerfil = scoringPerfil;
	}

	public CatDictamen getCatDictamenByDictamenAntesRegla() {
		return this.catDictamenByDictamenAntesRegla;
	}

	public void setCatDictamenByDictamenAntesRegla(CatDictamen catDictamenByDictamenAntesRegla) {
		this.catDictamenByDictamenAntesRegla = catDictamenByDictamenAntesRegla;
	}

	public Long getIdRegla() {
		return this.idRegla;
	}

	public void setIdRegla(Long idRegla) {
		this.idRegla = idRegla;
	}

	public String getNombre() {
		return this.nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getValor() {
		return this.valor;
	}

	public void setValor(String valor) {
		this.valor = valor;
	}

}