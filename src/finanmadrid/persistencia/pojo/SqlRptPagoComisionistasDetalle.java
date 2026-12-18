package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class SqlRptPagoComisionistasDetalle implements Serializable {
	private static final long serialVersionUID = 3581420969220164968L;


	private SqlRptPagoComisionistasDetalleId id;
	private Long contrato;

	private String excentoIva;
	private Double  tasaIva;
	private String tipoCartera;

	private Double financiadoAuto;
	private Double localizador;
	private Double mttoFinanciado;
	private Double interes;
	private Long plazo;
	private Double tasa;
	private Double tasaApertura;
	private Double comisionPrescriptor;
	private Double comisionInicial;
//	private String comisionista;
	private String rfc;
	private String paterno;
	private String materno;
	private String nombre;
	private String tipoPersona;
	private Date fechaPago;	
//	private Double comisionPagada;
	private Double importePercibido;
	private Double ivaAcreditable;
	private Double ivaRetenido;
	private Double isrRetenido;
	private Double isrAsimilado;
	private Double isrSimplificado;
	private Double importeTotal;
	
	private String tipoComisionista;
	private String cp;
	private String curp;
	
	
	
	public SqlRptPagoComisionistasDetalle() {
		super();
	}
	
	public SqlRptPagoComisionistasDetalleId getId() {
		return id;
	}
	public void setId(SqlRptPagoComisionistasDetalleId id) {
		this.id = id;
	}

	public Long getContrato() {
		return contrato;
	}

	public void setContrato(Long contrato) {
		this.contrato = contrato;
	}

	public Double getFinanciadoAuto() {
		return financiadoAuto;
	}
	public void setFinanciadoAuto(Double financiadoAuto) {
		this.financiadoAuto = financiadoAuto;
	}
	public Double getLocalizador() {
		return localizador;
	}
	public void setLocalizador(Double localizador) {
		this.localizador = localizador;
	}
	public Double getMttoFinanciado() {
		return mttoFinanciado;
	}
	public void setMttoFinanciado(Double mttoFinanciado) {
		this.mttoFinanciado = mttoFinanciado;
	}
	public Double getInteres() {
		return interes;
	}
	public void setInteres(Double interes) {
		this.interes = interes;
	}
	public Long getPlazo() {
		return plazo;
	}
	public void setPlazo(Long plazo) {
		this.plazo = plazo;
	}
	public Double getTasa() {
		return tasa;
	}
	public void setTasa(Double tasa) {
		this.tasa = tasa;
	}
	public Double getTasaApertura() {
		return tasaApertura;
	}
	public void setTasaApertura(Double tasaApertura) {
		this.tasaApertura = tasaApertura;
	}
	public Double getComisionPrescriptor() {
		return comisionPrescriptor;
	}
	public void setComisionPrescriptor(Double comisionPrescriptor) {
		this.comisionPrescriptor = comisionPrescriptor;
	}
	public Double getComisionInicial() {
		return comisionInicial;
	}
	public void setComisionInicial(Double comisionInicial) {
		this.comisionInicial = comisionInicial;
	}
	
	public Date getFechaPago() {
		return fechaPago;
	}
	public void setFechaPago(Date fechaPago) {
		this.fechaPago = fechaPago;
	}

	public String getExcentoIva() {
		return excentoIva;
	}

	public void setExcentoIva(String excentoIva) {
		this.excentoIva = excentoIva;
	}

	public Double getTasaIva() {
		return tasaIva;
	}

	public void setTasaIva(Double tasaIva) {
		this.tasaIva = tasaIva;
	}

	public String getTipoCartera() {
		return tipoCartera;
	}

	public void setTipoCartera(String tipoCartera) {
		this.tipoCartera = tipoCartera;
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

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Double getImportePercibido() {
		return importePercibido;
	}

	public void setImportePercibido(Double importePercibido) {
		this.importePercibido = importePercibido;
	}

	public Double getIvaAcreditable() {
		return ivaAcreditable;
	}

	public void setIvaAcreditable(Double ivaAcreditable) {
		this.ivaAcreditable = ivaAcreditable;
	}

	public Double getIvaRetenido() {
		return ivaRetenido;
	}

	public void setIvaRetenido(Double ivaRetenido) {
		this.ivaRetenido = ivaRetenido;
	}

	public Double getIsrRetenido() {
		return isrRetenido;
	}

	public void setIsrRetenido(Double isrRetenido) {
		this.isrRetenido = isrRetenido;
	}

	public Double getImporteTotal() {
		return importeTotal;
	}

	public void setImporteTotal(Double importeTotal) {
		this.importeTotal = importeTotal;
	}

	public String getRfc() {
		return rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

	public String getTipoPersona() {
		return tipoPersona;
	}

	public void setTipoPersona(String tipoPersona) {
		this.tipoPersona = tipoPersona;
	}

	public Double getIsrAsimilado() {
		return isrAsimilado;
	}

	public void setIsrAsimilado(Double isrAsimilado) {
		this.isrAsimilado = isrAsimilado;
	}

	public Double getIsrSimplificado() {
		return isrSimplificado;
	}

	public void setIsrSimplificado(Double isrSimplificado) {
		this.isrSimplificado = isrSimplificado;
	}

	public String getTipoComisionista() {
		return tipoComisionista;
	}

	public void setTipoComisionista(String tipoComisionista) {
		this.tipoComisionista = tipoComisionista;
	}

	public String getCp() {
		return cp;
	}

	public void setCp(String cp) {
		this.cp = cp;
	}

	public String getCurp() {
		return curp;
	}

	public void setCurp(String curp) {
		this.curp = curp;
	}

	
}
