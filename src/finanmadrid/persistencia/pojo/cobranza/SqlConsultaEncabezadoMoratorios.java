package finanmadrid.persistencia.pojo.cobranza;

public class SqlConsultaEncabezadoMoratorios implements java.io.Serializable {
	private static final long serialVersionUID = 1L;

	private Long   idOper;
	private String numeroContrato;
	private String nombreCompleto;
	private String referenciaUnica;
	private String proveedor;
	private String marca;
	private String modelo;
	private Long anio;
	private Long plazo;
	private String estatus;
	private Double tasaBase;
	private String prescriptor;
	private Double insoluto;
	private Long numeroIncidencias;
	private Long peorCartera;
	private String fechaVencimiento;
	
	public SqlConsultaEncabezadoMoratorios() {
	
	}

	public SqlConsultaEncabezadoMoratorios(Long idOper, String numeroContrato,
			String nombreCompleto, String referenciaUnica, String proveedor,
			String marca, String modelo, Long anio, Long plazo, String estatus,
			Double tasaBase, String prescriptor, Double insoluto,
			Long numeroIncidencias, Long peorCartera, String fechaVencimiento) {
		super();
		this.idOper = idOper;
		this.numeroContrato = numeroContrato;
		this.nombreCompleto = nombreCompleto;
		this.referenciaUnica = referenciaUnica;
		this.proveedor = proveedor;
		this.marca = marca;
		this.modelo = modelo;
		this.anio = anio;
		this.plazo = plazo;
		this.estatus = estatus;
		this.tasaBase = tasaBase;
		this.prescriptor = prescriptor;
		this.insoluto = insoluto;
		this.numeroIncidencias = numeroIncidencias;
		this.peorCartera = peorCartera;
		this.fechaVencimiento = fechaVencimiento;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public String getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public String getNombreCompleto() {
		return nombreCompleto;
	}

	public void setNombreCompleto(String nombreCompleto) {
		this.nombreCompleto = nombreCompleto;
	}

	public String getReferenciaUnica() {
		return referenciaUnica;
	}

	public void setReferenciaUnica(String referenciaUnica) {
		this.referenciaUnica = referenciaUnica;
	}

	public String getProveedor() {
		return proveedor;
	}

	public void setProveedor(String proveedor) {
		this.proveedor = proveedor;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public Long getAnio() {
		return anio;
	}

	public void setAnio(Long anio) {
		this.anio = anio;
	}

	public Long getPlazo() {
		return plazo;
	}

	public void setPlazo(Long plazo) {
		this.plazo = plazo;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public Double getTasaBase() {
		return tasaBase;
	}

	public void setTasaBase(Double tasaBase) {
		this.tasaBase = tasaBase;
	}

	public String getPrescriptor() {
		return prescriptor;
	}

	public void setPrescriptor(String prescriptor) {
		this.prescriptor = prescriptor;
	}

	public Double getInsoluto() {
		return insoluto;
	}

	public void setInsoluto(Double insoluto) {
		this.insoluto = insoluto;
	}

	public Long getNumeroIncidencias() {
		return numeroIncidencias;
	}

	public void setNumeroIncidencias(Long numeroIncidencias) {
		this.numeroIncidencias = numeroIncidencias;
	}

	public Long getPeorCartera() {
		return peorCartera;
	}

	public void setPeorCartera(Long peorCartera) {
		this.peorCartera = peorCartera;
	}

	public String getFechaVencimiento() {
		return fechaVencimiento;
	}

	public void setFechaVencimiento(String fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}

		
	
}