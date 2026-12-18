package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * 
 * @author flagunas
 *
 */
public class SqlConsultaSolicitudesAnteriores implements java.io.Serializable {
	private static final long serialVersionUID = 1L;
	
	private Long idProsOper;
	private CatStatusOperacion catStatusOperacion;
	private CatRoles catRoles;
	private Operaciones operaciones;
	private Fisicas fisicas;
	private Morales morales;
	private Long tipoPersona;
	private Date fechaEntrada;
	private Double importeOperacion;
	private Double saldoInsoluto;
	private Long importeImpagados;
	private Long numeroImpagados;
	
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public CatStatusOperacion getCatStatusOperacion() {
		return catStatusOperacion;
	}
	public void setCatStatusOperacion(CatStatusOperacion catStatusOperacion) {
		this.catStatusOperacion = catStatusOperacion;
	}
	public CatRoles getCatRoles() {
		return catRoles;
	}
	public void setCatRoles(CatRoles catRoles) {
		this.catRoles = catRoles;
	}
	public Operaciones getOperaciones() {
		return operaciones;
	}
	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}
	public Date getFechaEntrada() {
		return fechaEntrada;
	}
	public void setFechaEntrada(Date fechaEntrada) {
		this.fechaEntrada = fechaEntrada;
	}
	public Double getImporteOperacion() {
		if (importeOperacion == null){
			importeOperacion = 0.0;
		}
		return importeOperacion;
	}
	public void setImporteOperacion(Double importeOperacion) {
		this.importeOperacion = importeOperacion;
	}
	public Double getSaldoInsoluto() {
		if (saldoInsoluto == null){
			saldoInsoluto = 0.0;
		}
		return saldoInsoluto;
	}
	public void setSaldoInsoluto(Double saldoInsoluto) {
		this.saldoInsoluto = saldoInsoluto;
	}
	public Long getImporteImpagados() {
		if (importeImpagados == null){
			importeImpagados = 0l;
		}
		return importeImpagados;
	}
	public void setImporteImpagados(Long importeImpagados) {
		this.importeImpagados = importeImpagados;
	}
	public Long getNumeroImpagados() {
		if (numeroImpagados == null){
			numeroImpagados = 0l;
		}
		return numeroImpagados;
	}
	public void setNumeroImpagados(Long numeroImpagados) {
		this.numeroImpagados = numeroImpagados;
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
	public Long getTipoPersona() {
		return tipoPersona;
	}
	public void setTipoPersona(Long tipoPersona) {
		this.tipoPersona = tipoPersona;
	}
}
