package finanmadrid.persistencia.pojo.reportes.eprc;

/**
 * EeffAuditados entity. @author MyEclipse Persistence Tools
 */

public class EeffAuditados implements java.io.Serializable {

	private static final long serialVersionUID = 5442818904992438126L;

	private Long clave;
	private String valor;
	private String descripcion;
	private Integer claveBajaware;
	private Integer valorEprcComercial;
	
	// Constructors

	/** default constructor */
	public EeffAuditados() {
	}

	/** minimal constructor */
	public EeffAuditados(Long clave) {
		this.clave = clave;
	}
	
	public EeffAuditados(Long clave, String valor, String descripcion) {
		this.clave = clave;
		this.valor = valor;
		this.descripcion = descripcion;
	}

	/** full constructor */
	public EeffAuditados(Long clave, String valor, String descripcion, Integer claveBajaware) {
		this.clave = clave;
		this.valor = valor;
		this.descripcion = descripcion;
		this.claveBajaware = claveBajaware;
	}

	// Property accessors

	public Long getClave() {
		return this.clave;
	}

	public void setClave(Long clave) {
		this.clave = clave;
	}

	public String getValor() {
		return this.valor;
	}

	public void setValor(String valor) {
		this.valor = valor;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Integer getClaveBajaware() {
		return this.claveBajaware;
	}

	public void setClaveBajaware(Integer claveBajaware) {
		this.claveBajaware = claveBajaware;
	}

	public Integer getValorEprcComercial() {
		return valorEprcComercial;
	}

	public void setValorEprcComercial(Integer valorEprcComercial) {
		this.valorEprcComercial = valorEprcComercial;
	}

}