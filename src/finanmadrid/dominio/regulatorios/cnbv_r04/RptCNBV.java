package finanmadrid.dominio.regulatorios.cnbv_r04;

public class RptCNBV {

	private Long periodo;
	private Long claveInsitucion;
	private String concepto;
	private Long subReporte;
	private Long moneda = 14L;
	private Long tipoCartera;
	private Long tipoSaldo;
	private String dato;
	
	public Long getPeriodo() {
		return periodo;
	}
	public void setPeriodo(Long periodo) {
		this.periodo = periodo;
	}
	public Long getClaveInsitucion() {
		return claveInsitucion;
	}
	public void setClaveInsitucion(Long claveInsitucion) {
		this.claveInsitucion = claveInsitucion;
	}
	public String getConcepto() {
		return concepto;
	}
	public void setConcepto(String concepto) {
		this.concepto = concepto;
	}
	public Long getSubReporte() {
		return subReporte;
	}
	public void setSubReporte(Long subReporte) {
		this.subReporte = subReporte;
	}
	public Long getMoneda() {
		return moneda;
	}
	public void setMoneda(Long moneda) {
		this.moneda = moneda;
	}
	public Long getTipoCartera() {
		return tipoCartera;
	}
	public void setTipoCartera(Long tipoCartera) {
		this.tipoCartera = tipoCartera;
	}
	public Long getTipoSaldo() {
		return tipoSaldo;
	}
	public void setTipoSaldo(Long tipoSaldo) {
		this.tipoSaldo = tipoSaldo;
	}
	public String getDato() {
		return dato;
	}
	public void setDato(String dato) {
		this.dato = dato;
	}
	
}
