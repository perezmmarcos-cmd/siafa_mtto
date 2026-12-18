package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

public class RptBuroMenIpCiIntfPm implements Serializable{

	private static final long serialVersionUID = 1L;
	
	private Long idOper;
	private Long idPeriodo;
	private String segmentoInicial;
	private String segmentoAcc;
	private String segmentoCr;
	private String segmentoDe;
	private String diasVencimiento;
	private String estatus;
	
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public Long getIdPeriodo() {
		return idPeriodo;
	}
	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}
	public String getSegmentoInicial() {
		return segmentoInicial;
	}
	public void setSegmentoInicial(String segmentoInicial) {
		this.segmentoInicial = segmentoInicial;
	}
	public String getSegmentoAcc() {
		return segmentoAcc;
	}
	public void setSegmentoAcc(String segmentoAcc) {
		this.segmentoAcc = segmentoAcc;
	}
	public String getSegmentoCr() {
		return segmentoCr;
	}
	public void setSegmentoCr(String segmentoCr) {
		this.segmentoCr = segmentoCr;
	}
	public String getSegmentoDe() {
		return segmentoDe;
	}
	public void setSegmentoDe(String segmentoDe) {
		this.segmentoDe = segmentoDe;
	}
	public String getDiasVencimiento() {
		return diasVencimiento;
	}
	public void setDiasVencimiento(String diasVencimiento) {
		this.diasVencimiento = diasVencimiento;
	}
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}
	
}
