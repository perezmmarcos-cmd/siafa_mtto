package finanmadrid.persistencia.pojo;

import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.ext.dao.VwSaldosDetalleExtDAO;

@SuppressWarnings("serial")
public class VwCriteriosConsulta implements java.io.Serializable {
	
	public String getCliente() {
		return Decora.getFullName(vwClientesProspecto);
	}

	public String getLnkFechaActivacion() {
		return "<a href=\"javaScript:jsSubmit('subir','" + vwClientesProspecto.getIdProsOper() + "')\">" + Parser.shDate(operaciones.getFechaActivacion()) + "</a>";
	}

	public String getAmortizacion() {
		return "mostrar";
	}

	public String getDetalle() {
		return "detalle";
	}

	public String getSimulador() {
		if (operaciones != null
				&& (operaciones.getProspectoOperaciones().getCatStatusOperacion().getCveStatus() == 19 || operaciones.getProspectoOperaciones().getCatStatusOperacion().getCveStatus() == 8 || operaciones.getProspectoOperaciones().getCatStatusOperacion().getCveStatus() == 20
						|| operaciones.getProspectoOperaciones().getCatStatusOperacion().getCveStatus() == 25 || operaciones.getProspectoOperaciones().getCatStatusOperacion().getCveStatus() == 7 || operaciones.getProspectoOperaciones().getCatStatusOperacion().getCveStatus() == 58))
			return "simulador";
		return "";
	}

	public String getCobros() {
		return "cobros";
	}

	private Long idOper;
	private Operaciones operaciones;
	private VwClientesProspecto vwClientesProspecto;
	private VwMontoFinanciado vwMontoFinanciado;
	private Long tpPlan;

	private Double insoluto;

	private Double montoFinanciado;

	private String tipoPersona;

	private String nombre;
	private Double impImpagado;

	// Constructors

	public Double getInsoluto() {
		return insoluto;
	}

	public void setInsoluto(Long id) {
		if (id != null) {
			VwSaldosDetalleExtDAO vwsde = new VwSaldosDetalleExtDAO();
			VwSaldosDetalle vwsd = vwsde.findByidOper(id);
			if (vwsd != null) {
				this.insoluto = vwsd.getInsoluto();
			} else {
				this.insoluto = new Double(0);
			}
		} else {
			this.insoluto = new Double(0);
		}

	}

	public VwCriteriosConsulta(Long idOper, Operaciones operaciones, ProspectoOperaciones prospectoOperaciones, VwClientesProspecto vwClientesProspecto, VwMontoFinanciado vwMontoFinanciado, VwProspectosDomicilio vwProspectosDomicilio, Long tpPlan) {
		super();
		this.idOper = idOper;
		this.operaciones = operaciones;
		this.vwClientesProspecto = vwClientesProspecto;
		this.vwMontoFinanciado = vwMontoFinanciado;
		this.tpPlan = tpPlan;
	}

	/** default constructor */
	public VwCriteriosConsulta() {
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

	public Long getTpPlan() {
		return tpPlan;
	}

	public void setTpPlan(Long tpPlan) {
		this.tpPlan = tpPlan;
	}

	public void setInsolutoCero(Double cero) {
		this.insoluto = cero;
	}

	public void setImpImpagadoCero(Double cero) {
		this.impImpagado = cero;
	}

	public void setImpImpagado(Double impImpagado) {
		this.impImpagado = impImpagado;
	}

	public Double getImpImpagado() {

		return this.impImpagado;
	}

	public String getTipoPersona() {
		return tipoPersona;
	}

	public void setTipoPersona(String tipoPersona) {
		this.tipoPersona = tipoPersona;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Double getMontoFinanciado() {
		return montoFinanciado;
	}

	public void setMontoFinanciado(Double montoFinanciado) {
		this.montoFinanciado = montoFinanciado;
	}

}
