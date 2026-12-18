package finanmadrid.persistencia.pojo;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * FmatfTSbSolicitud entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class FmatfTSbSolicitud implements java.io.Serializable {

	// Fields

	private Integer idScBuroSolic;
	private ProspectoOperaciones prospectoOperaciones;
	private String cveProducto;
	private Byte pesoDictamen;
	private String dictamenBuro;
	private Date fechaEvaluacion;
	private Set<FmatfTSbSolicitante> fmatfTSbSolicitantes = new HashSet<FmatfTSbSolicitante>(0);

	// Constructors

	/** default constructor */
	public FmatfTSbSolicitud() {
	}

	/** minimal constructor */
	public FmatfTSbSolicitud(Integer idScBuroSolic, ProspectoOperaciones prospectoOperaciones, String cveProducto, Byte pesoDictamen, String dictamenBuro, Date fechaEvaluacion) {
		this.idScBuroSolic = idScBuroSolic;
		this.prospectoOperaciones = prospectoOperaciones;
		this.cveProducto = cveProducto;
		this.pesoDictamen = pesoDictamen;
		this.dictamenBuro = dictamenBuro;
		this.fechaEvaluacion = fechaEvaluacion;
	}

	/** full constructor */
	public FmatfTSbSolicitud(Integer idScBuroSolic, ProspectoOperaciones prospectoOperaciones, String cveProducto, Byte pesoDictamen, String dictamenBuro, Date fechaEvaluacion, Set<FmatfTSbSolicitante> fmatfTSbSolicitantes) {
		this.idScBuroSolic = idScBuroSolic;
		this.prospectoOperaciones = prospectoOperaciones;
		this.cveProducto = cveProducto;
		this.pesoDictamen = pesoDictamen;
		this.dictamenBuro = dictamenBuro;
		this.fechaEvaluacion = fechaEvaluacion;
		this.fmatfTSbSolicitantes = fmatfTSbSolicitantes;
	}

	// Property accessors

	public Integer getIdScBuroSolic() {
		return this.idScBuroSolic;
	}

	public void setIdScBuroSolic(Integer idScBuroSolic) {
		this.idScBuroSolic = idScBuroSolic;
	}

	public ProspectoOperaciones getProspectoOperaciones() {
		return this.prospectoOperaciones;
	}

	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}

	public String getCveProducto() {
		return this.cveProducto;
	}

	public void setCveProducto(String cveProducto) {
		this.cveProducto = cveProducto;
	}

	public Byte getPesoDictamen() {
		return this.pesoDictamen;
	}

	public void setPesoDictamen(Byte pesoDictamen) {
		this.pesoDictamen = pesoDictamen;
	}

	public String getDictamenBuro() {
		return this.dictamenBuro;
	}

	public void setDictamenBuro(String dictamenBuro) {
		this.dictamenBuro = dictamenBuro;
	}

	public Date getFechaEvaluacion() {
		return this.fechaEvaluacion;
	}

	public void setFechaEvaluacion(Date fechaEvaluacion) {
		this.fechaEvaluacion = fechaEvaluacion;
	}

	public Set<FmatfTSbSolicitante> getFmatfTSbSolicitantes() {
		return this.fmatfTSbSolicitantes;
	}

	public void setFmatfTSbSolicitantes(Set<FmatfTSbSolicitante> fmatfTSbSolicitantes) {
		this.fmatfTSbSolicitantes = fmatfTSbSolicitantes;
	}

}