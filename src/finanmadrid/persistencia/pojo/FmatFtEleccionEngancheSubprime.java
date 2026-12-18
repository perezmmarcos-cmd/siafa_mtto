package finanmadrid.persistencia.pojo;

import java.util.Date;

public class FmatFtEleccionEngancheSubprime implements java.io.Serializable {
	private static final long serialVersionUID = 5324078445186830649L;
	
	private Long   idEleccionEnganche;
	private String tipoCuenta;
	private String eleccionMop3a6Uno;
	private String eleccionMop3a6Dos;
	private String eleccionMop3a6Tres;
	private String eleccionMop3a6Cuatro;
	private String eleccionMop3a6Cinco;
	private String eleccionMop7y97Uno;
	private String eleccionMop7y97Dos;
	private String eleccionMop96Uno;
	private String eleccionMop96Dos;
	private Date fecha;


	public FmatFtEleccionEngancheSubprime() {
	
	}


	public FmatFtEleccionEngancheSubprime(Long idEleccionEnganche, String tipoCuenta, String eleccionMop3a6Uno,
			String eleccionMop3a6Dos, String eleccionMop3a6Tres, String eleccionMop3a6Cuatro,
			String eleccionMop3a6Cinco, String eleccionMop7y97Uno, String eleccionMop7y97Dos, String eleccionMop96Uno,
			String eleccionMop96Dos, Date fecha) {
		super();
		this.idEleccionEnganche = idEleccionEnganche;
		this.tipoCuenta = tipoCuenta;
		this.eleccionMop3a6Uno = eleccionMop3a6Uno;
		this.eleccionMop3a6Dos = eleccionMop3a6Dos;
		this.eleccionMop3a6Tres = eleccionMop3a6Tres;
		this.eleccionMop3a6Cuatro = eleccionMop3a6Cuatro;
		this.eleccionMop3a6Cinco = eleccionMop3a6Cinco;
		this.eleccionMop7y97Uno = eleccionMop7y97Uno;
		this.eleccionMop7y97Dos = eleccionMop7y97Dos;
		this.eleccionMop96Uno = eleccionMop96Uno;
		this.eleccionMop96Dos = eleccionMop96Dos;
		this.fecha = fecha;
	}


	public String getEleccionMop7y97Uno() {
		return eleccionMop7y97Uno;
	}


	public void setEleccionMop7y97Uno(String eleccionMop7y97Uno) {
		this.eleccionMop7y97Uno = eleccionMop7y97Uno;
	}


	public String getEleccionMop7y97Dos() {
		return eleccionMop7y97Dos;
	}


	public void setEleccionMop7y97Dos(String eleccionMop7y97Dos) {
		this.eleccionMop7y97Dos = eleccionMop7y97Dos;
	}


	public Long getIdEleccionEnganche() {
		return idEleccionEnganche;
	}


	public void setIdEleccionEnganche(Long idEleccionEnganche) {
		this.idEleccionEnganche = idEleccionEnganche;
	}


	public String getTipoCuenta() {
		return tipoCuenta;
	}


	public void setTipoCuenta(String tipoCuenta) {
		this.tipoCuenta = tipoCuenta;
	}


	public String getEleccionMop3a6Uno() {
		return eleccionMop3a6Uno;
	}


	public void setEleccionMop3a6Uno(String eleccionMop3a6Uno) {
		this.eleccionMop3a6Uno = eleccionMop3a6Uno;
	}


	public String getEleccionMop3a6Dos() {
		return eleccionMop3a6Dos;
	}


	public void setEleccionMop3a6Dos(String eleccionMop3a6Dos) {
		this.eleccionMop3a6Dos = eleccionMop3a6Dos;
	}


	public String getEleccionMop3a6Tres() {
		return eleccionMop3a6Tres;
	}


	public void setEleccionMop3a6Tres(String eleccionMop3a6Tres) {
		this.eleccionMop3a6Tres = eleccionMop3a6Tres;
	}


	public String getEleccionMop3a6Cuatro() {
		return eleccionMop3a6Cuatro;
	}


	public void setEleccionMop3a6Cuatro(String eleccionMop3a6Cuatro) {
		this.eleccionMop3a6Cuatro = eleccionMop3a6Cuatro;
	}


	public String getEleccionMop3a6Cinco() {
		return eleccionMop3a6Cinco;
	}


	public void setEleccionMop3a6Cinco(String eleccionMop3a6Cinco) {
		this.eleccionMop3a6Cinco = eleccionMop3a6Cinco;
	}


	public String getEleccionMop96Uno() {
		return eleccionMop96Uno;
	}


	public void setEleccionMop96Uno(String eleccionMop96Uno) {
		this.eleccionMop96Uno = eleccionMop96Uno;
	}


	public String getEleccionMop96Dos() {
		return eleccionMop96Dos;
	}


	public void setEleccionMop96Dos(String eleccionMop96Dos) {
		this.eleccionMop96Dos = eleccionMop96Dos;
	}


	public Date getFecha() {
		return fecha;
	}


	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	
	
}