package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlRptPagoAsimilados implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long idOper;
	private Long numEmpleado;
	private String nombreEmpleado;
	private String rfc;
	private String curp;
	private String email;
	private Double importeGravado;
	private Double cantidadDeDecuento;
	private Double cantidadApagar;
	private Long identificador;
	private String cp;
	
	
	public SqlRptPagoAsimilados() {

	}
	
	
	public SqlRptPagoAsimilados(Long idOper, Long numEmpleado,
			String nombreEmpleado, String rfc, String curp, String email,
			Double importeGravado, Double cantidadDeDecuento,
			Double cantidadApagar) {
		super();
		this.idOper = idOper;
		this.numEmpleado = numEmpleado;
		this.nombreEmpleado = nombreEmpleado;
		this.rfc = rfc;
		this.curp = curp;
		this.email = email;
		this.importeGravado = importeGravado;
		this.cantidadDeDecuento = cantidadDeDecuento;
		this.cantidadApagar = cantidadApagar;
	}


	public Long getIdentificador() {
		return identificador;
	}


	public void setIdentificador(Long identificador) {
		this.identificador = identificador;
	}


	public Long getNumEmpleado() {
		return numEmpleado;
	}

	public void setNumEmpleado(Long numEmpleado) {
		this.numEmpleado = numEmpleado;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public String getNombreEmpleado() {
		return nombreEmpleado;
	}

	public void setNombreEmpleado(String nombreEmpleado) {
		this.nombreEmpleado = nombreEmpleado;
	}

	public String getRfc() {
		return rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

	public String getCurp() {
		return curp;
	}

	public void setCurp(String curp) {
		this.curp = curp;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Double getImporteGravado() {
		return importeGravado;
	}

	public void setImporteGravado(Double importeGravado) {
		this.importeGravado = importeGravado;
	}

	public Double getCantidadDeDecuento() {
		return cantidadDeDecuento;
	}

	public void setCantidadDeDecuento(Double cantidadDeDecuento) {
		this.cantidadDeDecuento = cantidadDeDecuento;
	}

	public Double getCantidadApagar() {
		return cantidadApagar;
	}

	public void setCantidadApagar(Double cantidadApagar) {
		this.cantidadApagar = cantidadApagar;
	}


	public String getCp() {
		return cp;
	}


	public void setCp(String cp) {
		this.cp = cp;
	}
	
	
}
