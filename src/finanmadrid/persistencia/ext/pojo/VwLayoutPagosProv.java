package finanmadrid.persistencia.ext.pojo;

import java.util.Date;

import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.CatBancos;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.Morales;

/**
 * VwLayoutPagosProv entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class VwLayoutPagosProv implements java.io.Serializable {
	private static final long serialVersionUID = 1L;

	// Fields

	private VwLayoutPagosProvId id;
	private CatBancos catBancos; 
	private String numCuenta;
	private String proveedor;
	private Double monto;
	private String poliza;
	private Date fechaFirma;
	private Date fechaActivacion;
	private Long montoFinanciado;
	private String destino;
	private Long plazo;
	private Fisicas fisicas;
	private Morales morales;
	private int conteo;
	private Long idOper;
	private String rfc;

	/** default constructor */
	public VwLayoutPagosProv() {
	}

	public VwLayoutPagosProv(VwLayoutPagosProvId id) {
		this.id = id;
	}

	

	public VwLayoutPagosProv(VwLayoutPagosProvId id, CatBancos catBancos,
			String numCuenta, String proveedor, Double monto, String poliza,
			Date fechaFirma, Date fechaActivacion, Long montoFinanciado,
			String destino, Long plazo, Fisicas fisicas, Morales morales,
			int conteo, Long idOper) {
		super();
		this.id = id;
		this.catBancos = catBancos;
		this.numCuenta = numCuenta;
		this.proveedor = proveedor;
		this.monto = monto;
		this.poliza = poliza;
		this.fechaFirma = fechaFirma;
		this.fechaActivacion = fechaActivacion;
		this.montoFinanciado = montoFinanciado;
		this.destino = destino;
		this.plazo = plazo;
		this.fisicas = fisicas;
		this.morales = morales;
		this.conteo = conteo;
		this.idOper = idOper;
	}

	public String getNumCuenta() {
		return this.numCuenta;
	}

	public void setNumCuenta(String numCuenta) {
		this.numCuenta = numCuenta;
	}
	
	public Double getMonto() {
		return this.monto;
	}

	public void setMonto(Double monto) {
		this.monto = monto;
	}

	public String getCliente() {
		if(fisicas != null)
			return Decora.getFullName(fisicas);
		if(morales != null && morales.getRazonSocial() != null)
			return morales.getRazonSocial();
		return "";
	}

	public String getPoliza() {
		return this.poliza;
	}

	public void setPoliza(String poliza) {
		this.poliza = poliza;
	}
	
	public VwLayoutPagosProvId getId() {
		return this.id;
	}

	public void setId(VwLayoutPagosProvId id) {
		this.id = id;
	}

	public Date getFechaFirma() {
		return this.fechaFirma;
	}

	public void setFechaFirma(Date fechaFirma) {
		this.fechaFirma = fechaFirma;
	}

	public Date getFechaActivacion() {
		return this.fechaActivacion;
	}

	public void setFechaActivacion(Date fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}

	public Long getMontoFinanciado() {
		return this.montoFinanciado;
	}

	public void setMontoFinanciado(Long montoFinanciado) {
		this.montoFinanciado = montoFinanciado;
	}

	public String getDestino() {
		return this.destino;
	}

	public void setDestino(String destino) {
		this.destino = destino;
	}

	public String getClienteRfc() {
		if(fisicas != null && fisicas.getRfc() != null)
			return fisicas.getRfc();
		if(morales != null && morales.getRfc() != null)
			return morales.getRfc();
		return "";
	}

	public Long getPlazo() {
		return this.plazo;
	}

	public void setPlazo(Long plazo) {
		this.plazo = plazo;
	}

	public Long getEdad() 
	{
		if(fisicas != null)
		{
			return Parser.calcularEdad(fisicas.getFechaNacimiento());
		}
		return null;
	}
/*
	public void setFechaNacimiento(Date fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}
*/
	public String getProveedor() {
		return proveedor;
	}

	public void setProveedor(String proveedor) {
		this.proveedor = proveedor;
	}

	public CatBancos getCatBancos() {
		return catBancos;
	}

	public void setCatBancos(CatBancos catBancos) {
		this.catBancos = catBancos;
	}
	public Fisicas getFisicas() {
		return fisicas;
	}
	public void setFisicas(Fisicas fisicas) {
		this.fisicas = fisicas;
	}
	public Morales getMorales() {
		return morales;
	}
	public void setMorales(Morales morales) {
		this.morales = morales;
	}

	public int getConteo() {
		return conteo;
	}

	public void setConteo(int conteo) {
		this.conteo = conteo;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public String getRfc() {
		return rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	
}