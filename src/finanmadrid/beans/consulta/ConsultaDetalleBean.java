package finanmadrid.beans.consulta;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.SaldosImpagados;
import finanmadrid.persistencia.pojo.SqlDetalle;
import finanmadrid.persistencia.pojo.SqlSaldosAmortiza;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.pojo.VwMontoFinanciado;

public class ConsultaDetalleBean implements ValueObject {
	private static final long serialVersionUID = 1L;
	
	private SaldosImpagados saldosImpagados;
	private SqlDetalle detalleCobros;
	private SqlSaldosAmortiza saldos;
	private VwMontoFinanciado vwMontoFinanciado;
	private String campana;
	private Long incidencias;
	private BigDecimal mensualActual;
	private int recPagados;
	private int plazoActual;
	private Date ultImpagado;
	private Date ultPago;
	private Date finContraActual;
	private Date finContraInicio;
	private Double comCedida;
	private List<Telefonos> telsJob;
	private List<Telefonos> tels;
	private List<Domicilios> doms;
	private String mail="";
	private double cat;
	private double porcentaje;
	private Long numeroCobros;
	private Long peorCartera;
	
	private List<ResidenciaMovtosCotizacion> lstResidenciaMovtosCotizacion;
	
	private String fechaVencimientoPoliza;
	
	public String getFechaVencimientoPoliza() {
		return fechaVencimientoPoliza;
	}

	public void setFechaVencimientoPoliza(String fechaVencimientoPoliza) {
		this.fechaVencimientoPoliza = fechaVencimientoPoliza;
	}

	public List<ResidenciaMovtosCotizacion> getLstResidenciaMovtosCotizacion() {
		return lstResidenciaMovtosCotizacion;
	}

	public void setLstResidenciaMovtosCotizacion(
			List<ResidenciaMovtosCotizacion> lstResidenciaMovtosCotizacion) {
		this.lstResidenciaMovtosCotizacion = lstResidenciaMovtosCotizacion;
	}
	public Long getPeorCartera() {
		return peorCartera;
	}

	public void setPeorCartera(Long peorCartera) {
		this.peorCartera = peorCartera;
	}
		
	public String getMndSaldoImpagado()
	{
		if(saldosImpagados == null || saldosImpagados.getSaldosImpagados() == null)
			return Parser.toFmtMoneda(0);
		return Parser.toFmtMoneda(saldosImpagados.getSaldosImpagados().doubleValue());
	}
		
	public String getSdtUltImpagado()
	{
		if(ultImpagado == null)
			return "";
		return Parser.shDate(ultImpagado);
	}
	
	public String getSdtFinContraActual()
	{
		if(finContraActual == null)
			return "";
		return Parser.shDate(finContraActual);
		
	}
	
	public Double getMontoFinanciado()
	{
		if(vwMontoFinanciado == null || vwMontoFinanciado.getMonto() == null)
			return 0d;
		return vwMontoFinanciado.getMonto();
	}
	
	public String getMndMontoFinanciado()
	{
		return Parser.toFmtMoneda(getMontoFinanciado());
	}

	public String getMndInsoluto()
	{	
		return Parser.toFmtMoneda(saldos.getNoDevengado());
	}
	
	public SaldosImpagados getSaldosImpagados() {
		return saldosImpagados;
	}
	public void setSaldosImpagados(SaldosImpagados saldosImpagados) {
		this.saldosImpagados = saldosImpagados;
	}

	public VwMontoFinanciado getVwMontoFinanciado() {
		return vwMontoFinanciado;
	}
	public void setVwMontoFinanciado(VwMontoFinanciado vwMontoFinanciado) {
		this.vwMontoFinanciado = vwMontoFinanciado;
	}
	public String getCampana() {
		return campana;
	}
	public void setCampana(String campana) {
		this.campana = campana;
	}
	public BigDecimal getMensualActual() {
		return mensualActual;
	}
	public void setMensualActual(BigDecimal mensualActual) {
		this.mensualActual = mensualActual;
	}
	public int getRecPagados() {
		return recPagados;
	}
	public void setRecPagados(int recPagados) {
		this.recPagados = recPagados;
	}
	public int getPlazoActual() {
		return plazoActual;
	}
	public void setPlazoActual(int plazoActual) {
		this.plazoActual = plazoActual;
	}
	public Date getUltImpagado() {
		return ultImpagado;
	}
	public void setUltImpagado(Date ultImpagado) {
		this.ultImpagado = ultImpagado;
	}
	public Date getUltPago() {
		return ultPago;
	}
	public void setUltPago(Date ultPago) {
		this.ultPago = ultPago;
	}
	public List<Telefonos> getTelsJob() {
		return telsJob;
	}
	public void setTelsJob(List<Telefonos> telsJob) {
		this.telsJob = telsJob;
	}
	public Date getFinContraActual() {
		return finContraActual;
	}
	public void setFinContraActual(Date finContraActual) {
		this.finContraActual = finContraActual;
	}
	public Date getFinContraInicio() {
		return finContraInicio;
	}
	public void setFinContraInicio(Date finContraInicio) {
		this.finContraInicio = finContraInicio;
	}
	public Double getComCedida() {
		return comCedida;
	}
	public void setComCedida(Double comCedida) {
		this.comCedida = comCedida;
	}
	public List<Telefonos> getTels() {
		return tels;
	}
	public void setTels(List<Telefonos> tels) {
		this.tels = tels;
	}
	public List<Domicilios> getDoms() {
		return doms;
	}
	public void setDoms(List<Domicilios> doms) {
		this.doms = doms;
	}

	public Long getIncidencias() {
		return incidencias;
	}

	public void setIncidencias(Long incidencias) {
		this.incidencias = incidencias;
	}

	public String getMail() {
		return mail;
	}

	public void setMail(String mail) {
		this.mail = mail;
	}

	public double getCat() {
		return cat;
	}

	public void setCat(double cat) {
		this.cat = cat;
	}

	public SqlSaldosAmortiza getSaldos() {
		return saldos;
	}

	public void setSaldos(SqlSaldosAmortiza saldos) {
		this.saldos = saldos;
	}

	public SqlDetalle getDetalleCobros() {
		return detalleCobros;
	}

	public void setDetalleCobros(SqlDetalle detalleCobros) {
		this.detalleCobros = detalleCobros;
	}

	public double getPorcentaje() {
		return porcentaje;
	}

	public void setPorcentaje(double porcentaje) {
		this.porcentaje = porcentaje;
	}

	public Long getNumeroCobros() {
		return numeroCobros;
	}

	public void setNumeroCobros(Long numeroCobros) {
		this.numeroCobros = numeroCobros;
	}

}