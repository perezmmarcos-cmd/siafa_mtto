package finanmadrid.persistencia.pojo;

import java.util.HashSet;
import java.util.Set;

/**
 * FmatfTIndicadoresFinanci entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class FmatfTIndicadoresFinanci implements java.io.Serializable {

	// Fields

	private Long idIndicador;
	private FmatfTCatTipoIndicFinanci fmatfTCatTipoIndicFinanci;
	private String nombre;
	private String claveBanxico;
	private String claveBuro;
	private Set<FmatfTMercadoCambiVal> fmatfTMercadoCambiVals = new HashSet<FmatfTMercadoCambiVal>(0);

	// Constructors

	/** default constructor */
	public FmatfTIndicadoresFinanci() {
	}

	/** minimal constructor */
	public FmatfTIndicadoresFinanci(Long idIndicador) {
		this.idIndicador = idIndicador;
	}

	/** full constructor */
	public FmatfTIndicadoresFinanci(Long idIndicador, FmatfTCatTipoIndicFinanci fmatfTCatTipoIndicFinanci, String nombre, String claveBanxico, String claveBuro,
			Set<FmatfTMercadoCambiVal> fmatfTMercadoCambiVals) {
		super();
		this.idIndicador = idIndicador;
		this.fmatfTCatTipoIndicFinanci = fmatfTCatTipoIndicFinanci;
		this.nombre = nombre;
		this.claveBanxico = claveBanxico;
		this.claveBuro = claveBuro;
		this.fmatfTMercadoCambiVals = fmatfTMercadoCambiVals;
	}

	// Property accessors

	public Long getIdIndicador() {
		return this.idIndicador;
	}

	public void setIdIndicador(Long idIndicador) {
		this.idIndicador = idIndicador;
	}

	public FmatfTCatTipoIndicFinanci getFmatfTCatTipoIndicFinanci() {
		return this.fmatfTCatTipoIndicFinanci;
	}

	public void setFmatfTCatTipoIndicFinanci(FmatfTCatTipoIndicFinanci fmatfTCatTipoIndicFinanci) {
		this.fmatfTCatTipoIndicFinanci = fmatfTCatTipoIndicFinanci;
	}

	public String getNombre() {
		return this.nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getClaveBanxico() {
		return claveBanxico;
	}

	public void setClaveBanxico(String claveBanxico) {
		this.claveBanxico = claveBanxico;
	}

	public String getClaveBuro() {
		return claveBuro;
	}

	public void setClaveBuro(String claveBuro) {
		this.claveBuro = claveBuro;
	}

	public Set<FmatfTMercadoCambiVal> getFmatfTMercadoCambiVals() {
		return this.fmatfTMercadoCambiVals;
	}

	public void setFmatfTMercadoCambiVals(Set<FmatfTMercadoCambiVal> fmatfTMercadoCambiVals) {
		this.fmatfTMercadoCambiVals = fmatfTMercadoCambiVals;
	}

}