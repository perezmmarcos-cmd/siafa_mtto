package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

@SuppressWarnings("serial")
public class SqlConsultaIne implements Serializable {

	private Long idProsOper;
	private String estatus;
	private String cliente;
	private String tipo;
	private Date fecha;
	private Double montoFinanciado;
	private Double saldosImpagados;
	private Long recibos;
	private Long incidencias;
	private Double insoluto;
	
	
	public SqlConsultaIne() {
	}
	
	public SqlConsultaIne(Long idProsOper, String estatus, String cliente,
			String tipo, Date fecha, Double montoFinanciado,
			Double saldosImpagados, Long recibos, Long incidencias,
			Double insoluto) {
		super();
		this.idProsOper = idProsOper;
		this.estatus = estatus;
		this.cliente = cliente;
		this.tipo = tipo;
		this.fecha = fecha;
		this.montoFinanciado = montoFinanciado;
		this.saldosImpagados = saldosImpagados;
		this.recibos = recibos;
		this.incidencias = incidencias;
		this.insoluto = insoluto;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public String getCliente() {
		return cliente;
	}

	public void setCliente(String cliente) {
		this.cliente = cliente;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public Double getMontoFinanciado() {
		return montoFinanciado;
	}

	public void setMontoFinanciado(Double montoFinanciado) {
		this.montoFinanciado = montoFinanciado;
	}

	public Double getSaldosImpagados() {
		return saldosImpagados;
	}

	public void setSaldosImpagados(Double saldosImpagados) {
		this.saldosImpagados = saldosImpagados;
	}

	public Long getRecibos() {
		return recibos;
	}

	public void setRecibos(Long recibos) {
		this.recibos = recibos;
	}

	public Long getIncidencias() {
		return incidencias;
	}

	public void setIncidencias(Long incidencias) {
		this.incidencias = incidencias;
	}

	public Double getInsoluto() {
		return insoluto;
	}

	public void setInsoluto(Double insoluto) {
		this.insoluto = insoluto;
	}

}
