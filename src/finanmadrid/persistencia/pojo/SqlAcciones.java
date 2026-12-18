package finanmadrid.persistencia.pojo;

import java.io.Serializable;

//import finanmadrid.beans.cobranza.VehiculosRetiradosBean;
//import finanmadrid.comun.dominio.Decora;
//import finanmadrid.comun.dominio.decora.SegCobraDeco;
//import finanmadrid.comun.dominio.parser.Parser;


public class SqlAcciones implements Serializable
{

	private static final long serialVersionUID = 1L;
	private EmpresasCartera empresaCartera;
	private SaldosImpagados saldosImpagados;
	private Cobradores cobrador;
	private Cartera cartera;
	private VwClientesProspecto vwClientesProspecto;
	private AccionesCobranza accionesCobranza; 
	private DetCobros detCobros;
	private RelDetalleCartera relDetalleCartera;
	private Double pago;
	private Double reverso;
	private Long idAccionCobranza;
	private String nombrePropietario;
	
	public String getNombrePropietario() {
		return nombrePropietario;
	}
	public void setNombrePropietario(String nombrePropietario) {
		this.nombrePropietario = nombrePropietario;
	}
	
	public SqlAcciones() {
		super();
	}

	public EmpresasCartera getEmpresaCartera() {
		if (empresaCartera == null){
			empresaCartera = new EmpresasCartera();
		}
		return empresaCartera;
	}
	public void setEmpresaCartera(EmpresasCartera empresaCartera) {
		this.empresaCartera = empresaCartera;
	}

	public SaldosImpagados getSaldosImpagados() {
		return saldosImpagados;
	}

	public void setSaldosImpagados(SaldosImpagados saldosImpagados) {
		this.saldosImpagados = saldosImpagados;
	}

	public Cobradores getCobrador() {
		return cobrador;
	}

	public void setCobrador(Cobradores cobrador) {
		this.cobrador = cobrador;
	}


	public VwClientesProspecto getVwClientesProspecto() {
		if (vwClientesProspecto == null){
			vwClientesProspecto = new VwClientesProspecto();
		}
		return vwClientesProspecto;
	}

	public void setVwClientesProspecto(VwClientesProspecto vwClientesProspecto) {
		this.vwClientesProspecto = vwClientesProspecto;
	}

	public Cartera getCartera() {
		if (cartera == null){
			cartera = new Cartera();
		}
		return cartera;
	}

	public AccionesCobranza getAccionesCobranza() {
		if (accionesCobranza == null){
			accionesCobranza = new AccionesCobranza();
		}
		return accionesCobranza;
	}

	public void setAccionesCobranza(AccionesCobranza accionesCobranza) {
		this.accionesCobranza = accionesCobranza;
	}

	public void setCartera(Cartera cartera) {
		this.cartera = cartera;
	}

	public DetCobros getDetCobros() {
		if (detCobros == null){
			detCobros = new DetCobros();
		}
		return detCobros;
	}

	public void setDetCobros(DetCobros detCobros) {
		this.detCobros = detCobros;
	}

	public RelDetalleCartera getRelDetalleCartera() {
		if (relDetalleCartera == null){
			relDetalleCartera = new RelDetalleCartera();
		}
		return relDetalleCartera;
	}

	public void setRelDetalleCartera(RelDetalleCartera relDetalleCartera) {
		this.relDetalleCartera = relDetalleCartera;
	}

	public Double getPago() {
		return pago;
	}

	public void setPago(Double pago) {
		this.pago = pago;
	}

	public Double getReverso() {
		return reverso;
	}

	public void setReverso(Double reverso) {
		this.reverso = reverso;
	}

	public Long getIdAccionCobranza() {
		return idAccionCobranza;
	}

	public void setIdAccionCobranza(Long idAccionCobranza) {
		this.idAccionCobranza = idAccionCobranza;
	}

	public SqlAcciones(EmpresasCartera empresaCartera,
			SaldosImpagados saldosImpagados, Cobradores cobrador,
			Cartera cartera, VwClientesProspecto vwClientesProspecto,
			AccionesCobranza accionesCobranza, DetCobros detCobros,
			RelDetalleCartera relDetalleCartera, Double pago, Double reverso,
			Long idAccionCobranza) {
		super();
		this.empresaCartera = empresaCartera;
		this.saldosImpagados = saldosImpagados;
		this.cobrador = cobrador;
		this.cartera = cartera;
		this.vwClientesProspecto = vwClientesProspecto;
		this.accionesCobranza = accionesCobranza;
		this.detCobros = detCobros;
		this.relDetalleCartera = relDetalleCartera;
		this.pago = pago;
		this.reverso = reverso;
		this.idAccionCobranza = idAccionCobranza;
	}
}
