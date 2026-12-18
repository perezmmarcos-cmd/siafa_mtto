package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ	29/08/2017
 * @version 1.0	Clase pojo encargada de relacionar columnas con propiedades java
 */

@SuppressWarnings("serial") 
public class SqlReporteIndicadoresPromesasContratos implements Serializable {

	private Long idProm;
	private String numContrato;
	private String cobrador;
	private Long promesasTomadas;   
	private Double promesasTomadasMonto;
	private Long promesasCumplidas;
	private Double promesasCumplidasMonto;
	private String porcentajePromesasCumplidasCtas;
	private String porcentajePromesasCumplidasMonto;
	private Long promesasPerdidas;
	
	public SqlReporteIndicadoresPromesasContratos(){
		super();
	}

	public SqlReporteIndicadoresPromesasContratos(Long idProm, String cobrador, String numContrato, Long promesasTomadas,
			Double promesasTomadasMonto, Long promesasCumplidas,
			Double promesasCumplidasMonto,
			String porcentajePromesasCumplidasCtas,
			String porcentajePromesasCumplidasMonto, Long promesasPerdidas) {
		super();
		this.idProm = idProm;
		this.cobrador = cobrador;
		this.numContrato = numContrato;
		this.promesasTomadas = promesasTomadas;
		this.promesasTomadasMonto = promesasTomadasMonto;
		this.promesasCumplidas = promesasCumplidas;
		this.promesasCumplidasMonto = promesasCumplidasMonto;
		this.porcentajePromesasCumplidasCtas = porcentajePromesasCumplidasCtas;
		this.porcentajePromesasCumplidasMonto = porcentajePromesasCumplidasMonto;
		this.promesasPerdidas = promesasPerdidas;
	}

	public Long getIdProm() {
		return idProm;
	}

	public void setIdProm(Long idProm) {
		this.idProm = idProm;
	}

	public String getNumContrato() {
		return numContrato;
	}

	public void setNumContrato(String numContrato) {
		this.numContrato = numContrato;
	}

	public String getCobrador() {
		return cobrador;
	}

	public void setCobrador(String cobrador) {
		this.cobrador = cobrador;
	}

	public Long getPromesasTomadas() {
		return promesasTomadas;
	}

	public void setPromesasTomadas(Long promesasTomadas) {
		this.promesasTomadas = promesasTomadas;
	}

	public Double getPromesasTomadasMonto() {
		return promesasTomadasMonto;
	}

	public void setPromesasTomadasMonto(Double promesasTomadasMonto) {
		this.promesasTomadasMonto = promesasTomadasMonto;
	}

	public Long getPromesasCumplidas() {
		return promesasCumplidas;
	}

	public void setPromesasCumplidas(Long promesasCumplidas) {
		this.promesasCumplidas = promesasCumplidas;
	}

	public Double getPromesasCumplidasMonto() {
		return promesasCumplidasMonto;
	}

	public void setPromesasCumplidasMonto(Double promesasCumplidasMonto) {
		this.promesasCumplidasMonto = promesasCumplidasMonto;
	}

	public String getPorcentajePromesasCumplidasCtas() {
		return porcentajePromesasCumplidasCtas;
	}

	public void setPorcentajePromesasCumplidasCtas(
			String porcentajePromesasCumplidasCtas) {
		this.porcentajePromesasCumplidasCtas = porcentajePromesasCumplidasCtas;
	}

	public String getPorcentajePromesasCumplidasMonto() {
		return porcentajePromesasCumplidasMonto;
	}

	public void setPorcentajePromesasCumplidasMonto(
			String porcentajePromesasCumplidasMonto) {
		this.porcentajePromesasCumplidasMonto = porcentajePromesasCumplidasMonto;
	}

	public Long getPromesasPerdidas() {
		return promesasPerdidas;
	}

	public void setPromesasPerdidas(Long promesasPerdidas) {
		this.promesasPerdidas = promesasPerdidas;
	}

}

