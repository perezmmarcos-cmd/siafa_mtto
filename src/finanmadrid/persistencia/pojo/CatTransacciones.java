package finanmadrid.persistencia.pojo;

import java.util.HashSet;
import java.util.Set;

/**
 * CatTransacciones entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class CatTransacciones implements java.io.Serializable {

	// Fields

	private Long idTransaccion;
	private CatProcesos catProcesos;
	private String descripcion;
	private String tabla;
	private String campo;
	private String condicion;
	private String nomArchivo;
	private Set<CatGuias> catGuiases = new HashSet<CatGuias>(0);
	private Set<AsientosContables> asientosContableses = new HashSet<AsientosContables>(0);
	private Set bitacoraProcesoses = new HashSet(0);

	// Constructors

	/** default constructor */
	public CatTransacciones() {
	}
	
	public CatTransacciones(Long idTransaccion) {
		super();
		this.idTransaccion = idTransaccion;
	}


	/** minimal constructor */
	public CatTransacciones(Long idTransaccion, String nomArchivo) {
		this.idTransaccion = idTransaccion;
		this.nomArchivo = nomArchivo;
	}

	/** full constructor */
	public CatTransacciones(Long idTransaccion, CatProcesos catProcesos,
			String descripcion, String tabla, String campo, String condicion,
			String nomArchivo, Set<CatGuias> catGuiases,
			Set bitProcesoses, Set<AsientosContables> asientosContableses) {
		this.idTransaccion = idTransaccion;
		this.catProcesos = catProcesos;
		this.descripcion = descripcion;
		this.tabla = tabla;
		this.campo = campo;
		this.condicion = condicion;
		this.nomArchivo = nomArchivo;
		this.catGuiases = catGuiases;
		this.bitacoraProcesoses = bitacoraProcesoses;
		this.asientosContableses = asientosContableses;
	}

	// Property accessors

	public String getNomArchivo() {
		return nomArchivo;
	}

	public void setNomArchivo(String nomArchivo) {
		this.nomArchivo = nomArchivo;
	}

	public Set getBitacoraProcesoses() {
		return bitacoraProcesoses;
	}

	public void setBitacoraProcesoses(Set bitacoraProcesoses) {
		this.bitacoraProcesoses = bitacoraProcesoses;
	}

	public Set<AsientosContables> getAsientosContableses() {
		return asientosContableses;
	}

	public void setAsientosContableses(Set<AsientosContables> asientosContableses) {
		this.asientosContableses = asientosContableses;
	}

	public Long getIdTransaccion() {
		return this.idTransaccion;
	}

	public void setIdTransaccion(Long idTransaccion) {
		this.idTransaccion = idTransaccion;
	}

	public CatProcesos getCatProcesos() {
		return this.catProcesos;
	}

	public void setCatProcesos(CatProcesos catProcesos) {
		this.catProcesos = catProcesos;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getTabla() {
		return this.tabla;
	}

	public void setTabla(String tabla) {
		this.tabla = tabla;
	}

	public String getCampo() {
		return this.campo;
	}

	public void setCampo(String campo) {
		this.campo = campo;
	}

	public String getCondicion() {
		return this.condicion;
	}

	public void setCondicion(String condicion) {
		this.condicion = condicion;
	}

	public Set<CatGuias> getCatGuiases() {
		return this.catGuiases;
	}

	public void setCatGuiases(Set<CatGuias> catGuiases) {
		this.catGuiases = catGuiases;
	}

}