package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;


//import finanmadrid.beans.cobranza.VehiculosRetiradosBean;
//import finanmadrid.comun.dominio.Decora;
//import finanmadrid.comun.dominio.decora.SegCobraDeco;
//import finanmadrid.comun.dominio.parser.Parser;


public class SqlAccionesPendientes implements Serializable
{
	private static final long serialVersionUID = 1L;
	private SqlSegCobraId id;
	private Date nextGestion;
	private Date lastGestion;
	private Date fechaMovto;
	private EmpresasCartera empresaCartera;
	private SaldosImpagados saldosImpagados;
	private Cobradores cobrador;
	private Cartera cartera;
	private VwClientesProspecto vwClientesProspecto;
	private AccionesCobranza accionesCobranza; 
	private DetCobros detCobros;
	private RelDetalleCartera relDetalleCartera;
	private String nombrePropietario;
	
	public String getNombrePropietario() {
		return nombrePropietario;
	}
	public void setNombrePropietario(String nombrePropietario) {
		this.nombrePropietario = nombrePropietario;
	}

	public SqlAccionesPendientes() {
		super();
	}

	public SqlSegCobraId getId() {
		return id;
	}

	public void setId(SqlSegCobraId id) {
		this.id = id;
	}

	public SqlAccionesPendientes(SqlSegCobraId id) {
		super();
		this.id = id;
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

	public void setFechaMovto(Date fechaMovto) {
		this.fechaMovto = fechaMovto;
	}

	public Date getFechaMovto() {
		return fechaMovto;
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

	public Date getNextGestion() {
		return nextGestion;
	}

	public void setNextGestion(Date nextGestion) {
		this.nextGestion = nextGestion;
	}

	public Date getLastGestion() {
		return lastGestion;
	}

	public void setLastGestion(Date lastGestion) {
		this.lastGestion = lastGestion;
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

	
	
}
