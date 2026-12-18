package finanmadrid.persistencia.pojo;

/**
 * VwCobros entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class VwCobros implements java.io.Serializable 
{
	private Long idDetCobro;
	private Cobros cobros;   
	private DetCobros detCobros;
	private CatBancos catBancos;
	private Operaciones operaciones;
	//private VwImpagados vwImpagados;
	private SaldosImpagados saldosImpagados;
	private VwOperacionMensualidad vwOperacionMensualidad;
	
	public VwCobros() {
		super();
	}

	public VwOperacionMensualidad getVwOperacionMensualidad() {
		return vwOperacionMensualidad;
	}
	public void setVwOperacionMensualidad(
			VwOperacionMensualidad vwOperacionMensualidad) {
		this.vwOperacionMensualidad = vwOperacionMensualidad;
	}
	public Cobros getCobros() {
		return cobros;
	}
	public void setCobros(Cobros cobros) {
		this.cobros = cobros;
	}
	public DetCobros getDetCobros() {
		return detCobros;
	}
	public void setDetCobros(DetCobros detCobros) {
		this.detCobros = detCobros;
	}
	public CatBancos getCatBancos() {
		return catBancos;
	}
	public void setCatBancos(CatBancos catBancos) {
		this.catBancos = catBancos;
	}
	public Operaciones getOperaciones() {
		return operaciones;
	}
	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}

	public Long getIdDetCobro() {
		return idDetCobro;
	}
	public void setIdDetCobro(Long idDetCobro) {
		this.idDetCobro = idDetCobro;
	}

	public SaldosImpagados getSaldosImpagados() {
		return saldosImpagados;
	}

	public void setSaldosImpagados(SaldosImpagados saldosImpagados) {
		this.saldosImpagados = saldosImpagados;
	}
	
}