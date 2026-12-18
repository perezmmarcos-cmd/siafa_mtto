package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

public class SqlConcentrado  implements Serializable{
	private static final long serialVersionUID = 1L;
	private String numeroContrato;
	private String titular;
	private Double importe;
	private Double cobrado;
	private Double demoras;
	private Double diferencia;
	private Date fechaGestion;
	private String empresaCobranza;
	private String cobrador;
	private String nombrePropietario;
	
	public String getNombrePropietario() {
		return nombrePropietario;
	}
	public void setNombrePropietario(String nombrePropietario) {
		this.nombrePropietario = nombrePropietario;
	}
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public String getTitular() {
		return titular;
	}
	public void setTitular(String titular) {
		this.titular = titular;
	}
	public Double getImporte() {
		return importe;
	}
	public void setImporte(Double importe) {
		this.importe = importe;
	}
	public Double getCobrado() {
		return cobrado;
	}
	public void setCobrado(Double cobrado) {
		this.cobrado = cobrado;
	}
	public Double getDemoras() {
		return demoras;
	}
	public void setDemoras(Double demoras) {
		this.demoras = demoras;
	}
	public Double getDiferencia() {
		return diferencia;
	}
	public void setDiferencia(Double diferencia) {
		this.diferencia = diferencia;
	}
	public Date getFechaGestion() {
		return fechaGestion;
	}
	public void setFechaGestion(Date fechaGestion) {
		this.fechaGestion = fechaGestion;
	}
	public String getEmpresaCobranza() {
		return empresaCobranza;
	}
	public void setEmpresaCobranza(String empresaCobranza) {
		this.empresaCobranza = empresaCobranza;
	}
	public String getCobrador() {
		return cobrador;
	}
	public void setCobrador(String cobrador) {
		this.cobrador = cobrador;
	}
	
	
}
