package finanmadrid.persistencia.pojo;


/**
 * VwConsultaComisiones entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class VwConsultaComisiones implements java.io.Serializable {

	// Fields

	private Long idOper;
	private Operaciones operaciones;
	private VwClientesProspecto vwClientesProspecto;
	private VwMontoFinanciado vwMontoFinanciado;	
	private Double comisionInicial;
	private VwComisionActual vwComisionActual;
	private VwComisionPagado vwComisionPagado;
	private DatosPerNiveles datosPerNiveles1;
	private DatosPerNiveles datosPerNiveles2;
	private DatosPerNiveles datosPerNiveles3;
	private DatosPerNiveles datosPerNiveles4;
	private DatosPerNiveles datosPerNiveles5;

	//bussines
	public Double getComisionActual()
	{
		if(vwComisionActual == null)
			return operaciones.getComisionCedida();
		return vwComisionActual.getComisionActual();
	}
	// Constructors

	/** default constructor */
	public VwConsultaComisiones() {
	}	

	public VwConsultaComisiones(Long idOper, Operaciones operaciones,
			VwClientesProspecto vwClientesProspecto,
			VwMontoFinanciado vwMontoFinanciado, Double comisionInicial,
			Double comisionActual, Double importePagado,
			DatosPerNiveles datosPerNiveles1, DatosPerNiveles datosPerNiveles2,
			DatosPerNiveles datosPerNiveles3, DatosPerNiveles datosPerNiveles4,
			DatosPerNiveles datosPerNiveles5) {
		super();
		this.idOper = idOper;
		this.operaciones = operaciones;
		this.vwClientesProspecto = vwClientesProspecto;
		this.vwMontoFinanciado = vwMontoFinanciado;
		this.comisionInicial = comisionInicial;
		this.datosPerNiveles1 = datosPerNiveles1;
		this.datosPerNiveles2 = datosPerNiveles2;
		this.datosPerNiveles3 = datosPerNiveles3;
		this.datosPerNiveles4 = datosPerNiveles4;
		this.datosPerNiveles5 = datosPerNiveles5;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Operaciones getOperaciones() {
		return operaciones;
	}

	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}

	public VwClientesProspecto getVwClientesProspecto() {
		return vwClientesProspecto;
	}

	public void setVwClientesProspecto(VwClientesProspecto vwClientesProspecto) {
		this.vwClientesProspecto = vwClientesProspecto;
	}

	public VwMontoFinanciado getVwMontoFinanciado() {
		return vwMontoFinanciado;
	}

	public void setVwMontoFinanciado(VwMontoFinanciado vwMontoFinanciado) {
		this.vwMontoFinanciado = vwMontoFinanciado;
	}

	public Double getComisionInicial() {
		return comisionInicial;
	}

	public void setComisionInicial(Double comisionInicial) {
		this.comisionInicial = comisionInicial;
	}

	public DatosPerNiveles getDatosPerNiveles1() {
		return datosPerNiveles1;
	}

	public void setDatosPerNiveles1(DatosPerNiveles datosPerNiveles1) {
		this.datosPerNiveles1 = datosPerNiveles1;
	}

	public DatosPerNiveles getDatosPerNiveles2() {
		return datosPerNiveles2;
	}

	public void setDatosPerNiveles2(DatosPerNiveles datosPerNiveles2) {
		this.datosPerNiveles2 = datosPerNiveles2;
	}

	public DatosPerNiveles getDatosPerNiveles3() {
		return datosPerNiveles3;
	}

	public void setDatosPerNiveles3(DatosPerNiveles datosPerNiveles3) {
		this.datosPerNiveles3 = datosPerNiveles3;
	}

	public DatosPerNiveles getDatosPerNiveles4() {
		return datosPerNiveles4;
	}

	public void setDatosPerNiveles4(DatosPerNiveles datosPerNiveles4) {
		this.datosPerNiveles4 = datosPerNiveles4;
	}

	public DatosPerNiveles getDatosPerNiveles5() {
		return datosPerNiveles5;
	}

	public void setDatosPerNiveles5(DatosPerNiveles datosPerNiveles5) {
		this.datosPerNiveles5 = datosPerNiveles5;
	}

	public VwComisionActual getVwComisionActual() {
		return vwComisionActual;
	}

	public void setVwComisionActual(VwComisionActual vwComisionActual) {
		this.vwComisionActual = vwComisionActual;
	}

	public VwComisionPagado getVwComisionPagado() {
		return vwComisionPagado;
	}

	public void setVwComisionPagado(VwComisionPagado vwComisionPagado) {
		this.vwComisionPagado = vwComisionPagado;
	}	
}