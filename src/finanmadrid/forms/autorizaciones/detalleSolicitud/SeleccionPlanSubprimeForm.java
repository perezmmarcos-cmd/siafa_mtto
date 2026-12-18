package finanmadrid.forms.autorizaciones.detalleSolicitud;

import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;


public class SeleccionPlanSubprimeForm extends BaseForm {
	private static final long serialVersionUID = -4968584143912936115L;
	
	private Long idProsOper;
	private String nombreCliente;

	private Long comboTipoCondicionSubprime;
	private Long comboTipoPlanSubprime;

	private List<ClaveDescripcion> listaTipoCondicionSubprime;
	private List<ClaveDescripcion> listaTipoPlanSubprime;

	private String mensajeEstudio;
	
	private Double montoMaximo;
	private Long   historicoMop;
	private Long   historicoMopPagosFijos;
	private Long plazoMinimo;
	private Long plazoMaximo;
	private Long mesesLaboral;
	private Long bcScore;
	private Double capacidadPago;
	private Long aniosMinimo;
	private Long aniosMaximo;
	private Long mesesDomi;
	private Double montoMaximoRule1;

	private Double montoEngancheMinimoAval;
	private Double montoEngancheMinimoRule5;
	private Long mesesLaboralSinBc;
	private Long cuantosClientesSubprime;
	
	private Double calc1AutomotrizHipotecaMopmayora3MontomaximoMayora;
	private Double calc1RevolvPagosfijosMop97MontomaximoMayora;
	private Double calc1RevolvPagosfijosMop97MontomaximoMenora;
	private Double calc1RevolvPagosfijosMop96MontomaximoMayora;
	private Double calc1RevolvPagosfijosMop96MontomaximoMenora;
	private Double calc1RevolvPagosfijosMopmayor3MontomaximoMayora;
	private Long calcSoportePagosFijosPorcentajeEnganche;
	private Long calcValidafinalMesesLaboradosConBcscorecero;
	private Double calcValidafinalMontofinanciadoMenor;
	
	public SeleccionPlanSubprimeForm() {
		super();
	}

	public SeleccionPlanSubprimeForm(Long idProsOper, String nombreCliente, Long comboTipoCondicionSubprime,
			Long comboTipoPlanSubprime, List<ClaveDescripcion> listaTipoCondicionSubprime,
			List<ClaveDescripcion> listaTipoPlanSubprime, String mensajeEstudio, Double montoMaximo, Long historicoMop,
			Long historicoMopPagosFijos, Long plazoMinimo, Long plazoMaximo, Long mesesLaboral, Long bcScore,
			Double capacidadPago, Long aniosMinimo, Long aniosMaximo, Long mesesDomi, Double montoMaximoRule1,
			Double montoEngancheMinimoAval, Double montoEngancheMinimoRule5, Long mesesLaboralSinBc,
			Long cuantosClientesSubprime, Double calc1AutomotrizHipotecaMopmayora3MontomaximoMayora,
			Double calc1RevolvPagosfijosMop97MontomaximoMayora, Double calc1RevolvPagosfijosMop97MontomaximoMenora,
			Double calc1RevolvPagosfijosMop96MontomaximoMayora, Double calc1RevolvPagosfijosMop96MontomaximoMenora,
			Double calc1RevolvPagosfijosMopmayor3MontomaximoMayora, Long calcSoportePagosFijosPorcentajeEnganche,
			Long calcValidafinalMesesLaboradosConBcscorecero, Double calcValidafinalMontofinanciadoMenor) {
		super();
		this.idProsOper = idProsOper;
		this.nombreCliente = nombreCliente;
		this.comboTipoCondicionSubprime = comboTipoCondicionSubprime;
		this.comboTipoPlanSubprime = comboTipoPlanSubprime;
		this.listaTipoCondicionSubprime = listaTipoCondicionSubprime;
		this.listaTipoPlanSubprime = listaTipoPlanSubprime;
		this.mensajeEstudio = mensajeEstudio;
		this.montoMaximo = montoMaximo;
		this.historicoMop = historicoMop;
		this.historicoMopPagosFijos = historicoMopPagosFijos;
		this.plazoMinimo = plazoMinimo;
		this.plazoMaximo = plazoMaximo;
		this.mesesLaboral = mesesLaboral;
		this.bcScore = bcScore;
		this.capacidadPago = capacidadPago;
		this.aniosMinimo = aniosMinimo;
		this.aniosMaximo = aniosMaximo;
		this.mesesDomi = mesesDomi;
		this.montoMaximoRule1 = montoMaximoRule1;
		this.montoEngancheMinimoAval = montoEngancheMinimoAval;
		this.montoEngancheMinimoRule5 = montoEngancheMinimoRule5;
		this.mesesLaboralSinBc = mesesLaboralSinBc;
		this.cuantosClientesSubprime = cuantosClientesSubprime;
		this.calc1AutomotrizHipotecaMopmayora3MontomaximoMayora = calc1AutomotrizHipotecaMopmayora3MontomaximoMayora;
		this.calc1RevolvPagosfijosMop97MontomaximoMayora = calc1RevolvPagosfijosMop97MontomaximoMayora;
		this.calc1RevolvPagosfijosMop97MontomaximoMenora = calc1RevolvPagosfijosMop97MontomaximoMenora;
		this.calc1RevolvPagosfijosMop96MontomaximoMayora = calc1RevolvPagosfijosMop96MontomaximoMayora;
		this.calc1RevolvPagosfijosMop96MontomaximoMenora = calc1RevolvPagosfijosMop96MontomaximoMenora;
		this.calc1RevolvPagosfijosMopmayor3MontomaximoMayora = calc1RevolvPagosfijosMopmayor3MontomaximoMayora;
		this.calcSoportePagosFijosPorcentajeEnganche = calcSoportePagosFijosPorcentajeEnganche;
		this.calcValidafinalMesesLaboradosConBcscorecero = calcValidafinalMesesLaboradosConBcscorecero;
		this.calcValidafinalMontofinanciadoMenor = calcValidafinalMontofinanciadoMenor;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public String getNombreCliente() {
		return nombreCliente;
	}

	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}

	public Long getComboTipoCondicionSubprime() {
		return comboTipoCondicionSubprime;
	}

	public void setComboTipoCondicionSubprime(Long comboTipoCondicionSubprime) {
		this.comboTipoCondicionSubprime = comboTipoCondicionSubprime;
	}

	public Long getComboTipoPlanSubprime() {
		return comboTipoPlanSubprime;
	}

	public void setComboTipoPlanSubprime(Long comboTipoPlanSubprime) {
		this.comboTipoPlanSubprime = comboTipoPlanSubprime;
	}

	public List<ClaveDescripcion> getListaTipoCondicionSubprime() {
		return listaTipoCondicionSubprime;
	}

	public void setListaTipoCondicionSubprime(List<ClaveDescripcion> listaTipoCondicionSubprime) {
		this.listaTipoCondicionSubprime = listaTipoCondicionSubprime;
	}

	public List<ClaveDescripcion> getListaTipoPlanSubprime() {
		return listaTipoPlanSubprime;
	}

	public void setListaTipoPlanSubprime(List<ClaveDescripcion> listaTipoPlanSubprime) {
		this.listaTipoPlanSubprime = listaTipoPlanSubprime;
	}

	public String getMensajeEstudio() {
		return mensajeEstudio;
	}

	public void setMensajeEstudio(String mensajeEstudio) {
		this.mensajeEstudio = mensajeEstudio;
	}

	public Double getMontoMaximo() {
		return montoMaximo;
	}

	public void setMontoMaximo(Double montoMaximo) {
		this.montoMaximo = montoMaximo;
	}

	public Long getHistoricoMop() {
		return historicoMop;
	}

	public void setHistoricoMop(Long historicoMop) {
		this.historicoMop = historicoMop;
	}

	public Long getHistoricoMopPagosFijos() {
		return historicoMopPagosFijos;
	}

	public void setHistoricoMopPagosFijos(Long historicoMopPagosFijos) {
		this.historicoMopPagosFijos = historicoMopPagosFijos;
	}

	public Long getPlazoMinimo() {
		return plazoMinimo;
	}

	public void setPlazoMinimo(Long plazoMinimo) {
		this.plazoMinimo = plazoMinimo;
	}

	public Long getPlazoMaximo() {
		return plazoMaximo;
	}

	public void setPlazoMaximo(Long plazoMaximo) {
		this.plazoMaximo = plazoMaximo;
	}

	public Long getMesesLaboral() {
		return mesesLaboral;
	}

	public void setMesesLaboral(Long mesesLaboral) {
		this.mesesLaboral = mesesLaboral;
	}

	public Long getBcScore() {
		return bcScore;
	}

	public void setBcScore(Long bcScore) {
		this.bcScore = bcScore;
	}

	public Double getCapacidadPago() {
		return capacidadPago;
	}

	public void setCapacidadPago(Double capacidadPago) {
		this.capacidadPago = capacidadPago;
	}

	public Long getAniosMinimo() {
		return aniosMinimo;
	}

	public void setAniosMinimo(Long aniosMinimo) {
		this.aniosMinimo = aniosMinimo;
	}

	public Long getAniosMaximo() {
		return aniosMaximo;
	}

	public void setAniosMaximo(Long aniosMaximo) {
		this.aniosMaximo = aniosMaximo;
	}

	public Long getMesesDomi() {
		return mesesDomi;
	}

	public void setMesesDomi(Long mesesDomi) {
		this.mesesDomi = mesesDomi;
	}

	public Double getMontoMaximoRule1() {
		return montoMaximoRule1;
	}

	public void setMontoMaximoRule1(Double montoMaximoRule1) {
		this.montoMaximoRule1 = montoMaximoRule1;
	}

	public Double getMontoEngancheMinimoAval() {
		return montoEngancheMinimoAval;
	}

	public void setMontoEngancheMinimoAval(Double montoEngancheMinimoAval) {
		this.montoEngancheMinimoAval = montoEngancheMinimoAval;
	}

	public Double getMontoEngancheMinimoRule5() {
		return montoEngancheMinimoRule5;
	}

	public void setMontoEngancheMinimoRule5(Double montoEngancheMinimoRule5) {
		this.montoEngancheMinimoRule5 = montoEngancheMinimoRule5;
	}

	public Long getMesesLaboralSinBc() {
		return mesesLaboralSinBc;
	}

	public void setMesesLaboralSinBc(Long mesesLaboralSinBc) {
		this.mesesLaboralSinBc = mesesLaboralSinBc;
	}

	public Long getCuantosClientesSubprime() {
		return cuantosClientesSubprime;
	}

	public void setCuantosClientesSubprime(Long cuantosClientesSubprime) {
		this.cuantosClientesSubprime = cuantosClientesSubprime;
	}

	public Double getCalc1AutomotrizHipotecaMopmayora3MontomaximoMayora() {
		return calc1AutomotrizHipotecaMopmayora3MontomaximoMayora;
	}

	public void setCalc1AutomotrizHipotecaMopmayora3MontomaximoMayora(
			Double calc1AutomotrizHipotecaMopmayora3MontomaximoMayora) {
		this.calc1AutomotrizHipotecaMopmayora3MontomaximoMayora = calc1AutomotrizHipotecaMopmayora3MontomaximoMayora;
	}

	public Double getCalc1RevolvPagosfijosMop97MontomaximoMayora() {
		return calc1RevolvPagosfijosMop97MontomaximoMayora;
	}

	public void setCalc1RevolvPagosfijosMop97MontomaximoMayora(Double calc1RevolvPagosfijosMop97MontomaximoMayora) {
		this.calc1RevolvPagosfijosMop97MontomaximoMayora = calc1RevolvPagosfijosMop97MontomaximoMayora;
	}

	public Double getCalc1RevolvPagosfijosMop97MontomaximoMenora() {
		return calc1RevolvPagosfijosMop97MontomaximoMenora;
	}

	public void setCalc1RevolvPagosfijosMop97MontomaximoMenora(Double calc1RevolvPagosfijosMop97MontomaximoMenora) {
		this.calc1RevolvPagosfijosMop97MontomaximoMenora = calc1RevolvPagosfijosMop97MontomaximoMenora;
	}

	public Double getCalc1RevolvPagosfijosMop96MontomaximoMayora() {
		return calc1RevolvPagosfijosMop96MontomaximoMayora;
	}

	public void setCalc1RevolvPagosfijosMop96MontomaximoMayora(Double calc1RevolvPagosfijosMop96MontomaximoMayora) {
		this.calc1RevolvPagosfijosMop96MontomaximoMayora = calc1RevolvPagosfijosMop96MontomaximoMayora;
	}

	public Double getCalc1RevolvPagosfijosMop96MontomaximoMenora() {
		return calc1RevolvPagosfijosMop96MontomaximoMenora;
	}

	public void setCalc1RevolvPagosfijosMop96MontomaximoMenora(Double calc1RevolvPagosfijosMop96MontomaximoMenora) {
		this.calc1RevolvPagosfijosMop96MontomaximoMenora = calc1RevolvPagosfijosMop96MontomaximoMenora;
	}

	public Double getCalc1RevolvPagosfijosMopmayor3MontomaximoMayora() {
		return calc1RevolvPagosfijosMopmayor3MontomaximoMayora;
	}

	public void setCalc1RevolvPagosfijosMopmayor3MontomaximoMayora(Double calc1RevolvPagosfijosMopmayor3MontomaximoMayora) {
		this.calc1RevolvPagosfijosMopmayor3MontomaximoMayora = calc1RevolvPagosfijosMopmayor3MontomaximoMayora;
	}

	public Long getCalcSoportePagosFijosPorcentajeEnganche() {
		return calcSoportePagosFijosPorcentajeEnganche;
	}

	public void setCalcSoportePagosFijosPorcentajeEnganche(Long calcSoportePagosFijosPorcentajeEnganche) {
		this.calcSoportePagosFijosPorcentajeEnganche = calcSoportePagosFijosPorcentajeEnganche;
	}

	public Long getCalcValidafinalMesesLaboradosConBcscorecero() {
		return calcValidafinalMesesLaboradosConBcscorecero;
	}

	public void setCalcValidafinalMesesLaboradosConBcscorecero(Long calcValidafinalMesesLaboradosConBcscorecero) {
		this.calcValidafinalMesesLaboradosConBcscorecero = calcValidafinalMesesLaboradosConBcscorecero;
	}

	public Double getCalcValidafinalMontofinanciadoMenor() {
		return calcValidafinalMontofinanciadoMenor;
	}

	public void setCalcValidafinalMontofinanciadoMenor(Double calcValidafinalMontofinanciadoMenor) {
		this.calcValidafinalMontofinanciadoMenor = calcValidafinalMontofinanciadoMenor;
	}

	
}
