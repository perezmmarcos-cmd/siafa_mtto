package finanmadrid.forms.procesos.cobros;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.DetCobros;

public class CalculaLiquidacionForm extends BaseForm {
	
	private static final long serialVersionUID = 1L;
	
	private String txtSaldoInsoluto = null;
	private String txtImpagados = null;
	private String txtImporteDeposito = null;
	private String txtFechaLiquidacion = null;
	private String txtTotalLiquidar = null;
	private String muestraTotal = null;
	private String idProsOper = null;
	private String idOper = null;
	private String op = null;
	private String usr = null;
	private String idUsr = null;
	private String msg = null;
	private double tasa;
	private double iva;
	private double insoluto;
	private Long idDetCobro;
	private DetCobros detCobro;

	//Comision Interes COVID
	private Double pendienteComisionInteres;
	private Double pendienteComisionIva;
	private Double cobradoComisionInteres;
	private Double cobradoComisionIva;
	private Double origenComisionInteres;
	private Double origenComisionIva;

	public Double getPendienteComisionInteres() {
		return pendienteComisionInteres;
	}

	public void setPendienteComisionInteres(Double pendienteComisionInteres) {
		this.pendienteComisionInteres = pendienteComisionInteres;
	}

	public Double getPendienteComisionIva() {
		return pendienteComisionIva;
	}

	public void setPendienteComisionIva(Double pendienteComisionIva) {
		this.pendienteComisionIva = pendienteComisionIva;
	}

	public Double getCobradoComisionInteres() {
		return cobradoComisionInteres;
	}

	public void setCobradoComisionInteres(Double cobradoComisionInteres) {
		this.cobradoComisionInteres = cobradoComisionInteres;
	}

	public Double getCobradoComisionIva() {
		return cobradoComisionIva;
	}

	public void setCobradoComisionIva(Double cobradoComisionIva) {
		this.cobradoComisionIva = cobradoComisionIva;
	}

	public Double getOrigenComisionInteres() {
		return origenComisionInteres;
	}

	public void setOrigenComisionInteres(Double origenComisionInteres) {
		this.origenComisionInteres = origenComisionInteres;
	}

	public Double getOrigenComisionIva() {
		return origenComisionIva;
	}

	public void setOrigenComisionIva(Double origenComisionIva) {
		this.origenComisionIva = origenComisionIva;
	}

	public Long getIdDetCobro() {
		return idDetCobro;
	}

	public void setIdDetCobro(Long idDetCobro) {
		this.idDetCobro = idDetCobro;
	}

	public double getInsoluto() {
		return insoluto;
	}

	public void setInsoluto(double insoluto) {
		this.insoluto = insoluto;
	}

	public double getIva() {
		return iva;
	}

	public void setIva(double iva) {
		this.iva = iva;
	}

	public double getTasa() {
		return tasa;
	}

	public void setTasa(double tasa) {
		this.tasa = tasa;
	}

	public String getIdProsOper() {
		return idProsOper;
	}
	
	public String getTxtSaldoInsoluto() {
		return txtSaldoInsoluto;
	}

	public void setTxtSaldoInsoluto(String txtSaldoInsoluto) {
		this.txtSaldoInsoluto = txtSaldoInsoluto;
	}

	public String getTxtImpagados() {
		return txtImpagados;
	}

	public void setTxtImpagados(String txtImpagados) {
		this.txtImpagados = txtImpagados;
	}

	public String getTxtImporteDeposito() {
		return txtImporteDeposito;
	}

	public void setTxtImporteDeposito(String txtImporteDeposito) {
		this.txtImporteDeposito = txtImporteDeposito;
	}

	public String getTxtFechaLiquidacion() {
		return txtFechaLiquidacion;
	}

	public void setTxtFechaLiquidacion(String txtFechaLiquidacion) {
		this.txtFechaLiquidacion = txtFechaLiquidacion;
	}

	public String getTxtTotalLiquidar() {
		return txtTotalLiquidar;
	}

	public void setTxtTotalLiquidar(String txtTotalLiquidar) {
		this.txtTotalLiquidar = txtTotalLiquidar;
	}

	public String getMuestraTotal() {
		return muestraTotal;
	}

	public void setMuestraTotal(String muestraTotal) {
		this.muestraTotal = muestraTotal;
	}

	public String getOp() {
		return op;
	}

	public void setOp(String op) {
		this.op = op;
	}

	public void setIdProsOper(String idProsOper) {
		this.idProsOper = idProsOper;
	}

	public String getUsr() {
		return usr;
	}

	public void setUsr(String usr) {
		this.usr = usr;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public String getIdOper() {
		return idOper;
	}

	public void setIdOper(String idOper) {
		this.idOper = idOper;
	}


	public DetCobros getDetCobro() {
		return detCobro;
	}

	public void setDetCobro(DetCobros detCobro) {
		this.detCobro = detCobro;
	}

}
