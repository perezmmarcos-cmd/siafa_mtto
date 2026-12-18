package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;
import java.text.DecimalFormat;
import java.util.Date;

import finanmadrid.comun.dominio.parser.Parser;

/**
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("serial")
public class ReporteMultivaPagos implements Serializable {

	private SqlRptMultivaId id;
	private Long contrato;
	private Date fechaCobro;
	private String estatus;	
	private Double pagos;
	private Double adelantados;
	private Double anticipados;
	private Double liquidacionesTotales;
	private Double liquidacionesAdelantadas;
	private Double liquidacionesAnticipadas;
	private Double incrementos;
	private Double cuota;
	
	public ReporteMultivaPagos() {
		super();
	}
	
	
	public ReporteMultivaPagos(SqlRptMultivaId id, Long contrato, Date fechaCobro, String estatus, Double pagos, Double adelantados, Double anticipados, Double liquidacionesTotales,
			Double liquidacionesAdelantadas, Double liquidacionesAnticipadas, Double cuota) {
		super();
		this.id = id;
		this.contrato = contrato;
		this.fechaCobro = fechaCobro;
		this.estatus = estatus;
		this.pagos = pagos;
		this.adelantados = adelantados;
		this.anticipados = anticipados;
		this.liquidacionesTotales = liquidacionesTotales;
		this.liquidacionesAdelantadas = liquidacionesAdelantadas;
		this.liquidacionesAnticipadas = liquidacionesAnticipadas;
		this.cuota = cuota;
	}


	public SqlRptMultivaId getId() {
		return id;
	}

	public void setId(SqlRptMultivaId id) {
		this.id = id;
	}
	

	public Long getContrato() {
		return contrato;
	}

	public void setContrato(Long contrato) {
		this.contrato = contrato;
	}

	public Date getFechaCobro() {
		return fechaCobro;
	}

	public void setFechaCobro(Date fechaCobro) {
		this.fechaCobro = fechaCobro;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public Double getPagos() {
		return pagos;
	}

	public void setPagos(Double pagos) {
		this.pagos = pagos;
	}

	public Double getAdelantados() {
		return adelantados;
	}

	public void setAdelantados(Double adelantados) {
		this.adelantados = adelantados;
	}

	public Double getAnticipados() {
		return anticipados;
	}

	public void setAnticipados(Double anticipados) {
		this.anticipados = anticipados;
	}

	public Double getLiquidacionesTotales() {
		return liquidacionesTotales;
	}

	public void setLiquidacionesTotales(Double liquidacionesTotales) {
		this.liquidacionesTotales = liquidacionesTotales;
	}

	public Double getLiquidacionesAdelantadas() {
		return liquidacionesAdelantadas;
	}

	public void setLiquidacionesAdelantadas(Double liquidacionesAdelantadas) {
		this.liquidacionesAdelantadas = liquidacionesAdelantadas;
	}

	public Double getLiquidacionesAnticipadas() {
		return liquidacionesAnticipadas;
	}

	public void setLiquidacionesAnticipadas(Double liquidacionesAnticipadas) {
		this.liquidacionesAnticipadas = liquidacionesAnticipadas;
	}
	
	public Double getIncrementos() {
		return incrementos;
	}

	public void setIncrementos(Double incrementos) {
		this.incrementos = incrementos;
	}

	public Double getCuota() {
		return cuota;
	}

	public void setCuota(Double cuota) {
		this.cuota = cuota;
	}

	
	private String layoutTxt(Double monto){
		
		DecimalFormat formato = new DecimalFormat("#0.00");
		
		StringBuilder cadena = new StringBuilder();
		cadena.append("|");
		cadena.append(this.id.getContrato());
		cadena.append("|");
		cadena.append(formato.format(monto));
		cadena.append("|");
		cadena.append(Parser.shDateFormato(this.id.getFechaCobro(), "yyyyMMdd"));
		cadena.append("|");
		cadena.append("|");
		cadena.append(formato.format(this.cuota));
		cadena.append("\r\n");
		return cadena.toString();
	}
	
	public String layoutTxtPagos() {
		
		return layoutTxt(this.pagos);
	}
	
	public String layoutTxtAdelantados() {
		return layoutTxt(this.adelantados);
	}
	
	public String layoutTxtAnticipados() {
		return layoutTxt(this.anticipados);
	}
	
	public String layoutTxtLiquidacionesTotales() {
		return layoutTxt(this.liquidacionesTotales);
	}
	
	public String layoutTxtLiquidacionesAdeltantadas() {
		return layoutTxt(this.liquidacionesAdelantadas);
	}
	
	public String layoutTxtLiquidacionesAnticipadas() {
		return layoutTxt(this.liquidacionesAnticipadas);
	}

	public String layoutTxtIncrementos() {
		return layoutTxt(this.incrementos);
	}

	
}
