package finanmadrid.beans.contabilidad;

import java.io.Serializable;

import finanmadrid.persistencia.pojo.CatBancos;
import finanmadrid.persistencia.pojo.DetCobros;

@SuppressWarnings("serial")
public class SqlPagoSaldosAfavor implements Serializable{

	private Long    idOper;
	private String  cuenta;
	private Double  importePago;
	private String  cveBanco;
	private String nombre;
	private String paterno;
	private String materno;
	private CatBancos catBancos;
	private DetCobros detCobros;
	
	public SqlPagoSaldosAfavor() {

	}

	public SqlPagoSaldosAfavor(Long idOper, String cuenta, Double importePago,
			String cveBanco, String nombre, String paterno, String materno,
			CatBancos catBancos, DetCobros detCobros) {
		super();
		this.idOper = idOper;
		this.cuenta = cuenta;
		this.importePago = importePago;
		this.cveBanco = cveBanco;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.catBancos = catBancos;
		this.detCobros = detCobros;
	}

	
	public CatBancos getCatBancos() {
		return catBancos;
	}

	public void setCatBancos(CatBancos catBancos) {
		this.catBancos = catBancos;
	}

	public DetCobros getDetCobros() {
		return detCobros;
	}

	public void setDetCobros(DetCobros detCobros) {
		this.detCobros = detCobros;
	}

	public Long getIdOper() {
		return idOper;
	}




	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}




	public String getCuenta() {
		return cuenta;
	}

	public void setCuenta(String cuenta) {
		this.cuenta = cuenta;
	}

	public Double getImportePago() {
		return importePago;
	}

	public void setImportePago(Double importePago) {
		this.importePago = importePago;
	}

	public String getCveBanco() {
		return cveBanco;
	}

	public void setCveBanco(String cveBanco) {
		this.cveBanco = cveBanco;
	}




	public String getNombre() {
		return nombre;
	}




	public void setNombre(String nombre) {
		this.nombre = nombre;
	}




	public String getPaterno() {
		return paterno;
	}




	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}




	public String getMaterno() {
		return materno;
	}




	public void setMaterno(String materno) {
		this.materno = materno;
	}

	
	
	
}
