package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

import finanmadrid.beans.operaciones.OperaStsParams.EstatusCartera;
import finanmadrid.constantes.SiafaConstantes.TipoCartera;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class SqlReporte0420 implements Serializable {

	private static final long serialVersionUID = 1410538895015981130L;
	
	private Long idTipoCartera;
	private Long idEstatusCartera;
		
	private Integer saldoInicial = 0;
	private Integer interesDev = 0;
	private Integer traspasoVencido = 0;
	private Integer altas = 0;
	private Integer reversos = 0;
	private Integer incrementos = 0;
	
	private Integer traspasoVigente = 0;
	private Integer venta = 0;
	private Integer liquidaciones = 0;
	private Integer reestructuras = 0;
	private Integer fallidos = 0;
	private Integer anulados = 0;
	
	private Integer cobranza = 0;
	private Integer saldoFinal = 0;
	
	public SqlReporte0420() {
		super();
	}

	public SqlReporte0420(Long idTipoCartera) {
		super();
		this.idTipoCartera = idTipoCartera;
	}

	public SqlReporte0420(Long idTipoCartera, Long idEstatusCartera, Integer saldoInicial, Integer interesDev, Integer traspasoVencido, Integer altas, Integer reversos, Integer incrementos,
			Integer traspasoVigente, Integer venta, Integer liquidaciones, Integer reestructuras, Integer fallidos, Integer anulados, Integer cobranza, Integer saldoFinal) {
		super();
		this.idTipoCartera = idTipoCartera;
		this.idEstatusCartera = idEstatusCartera;
		this.saldoInicial = saldoInicial;
		this.interesDev = interesDev;
		this.traspasoVencido = traspasoVencido;
		this.altas = altas;
		this.reversos = reversos;
		this.incrementos = incrementos;
		this.traspasoVigente = traspasoVigente;
		this.venta = venta;
		this.liquidaciones = liquidaciones;
		this.reestructuras = reestructuras;
		this.fallidos = fallidos;
		this.anulados = anulados;
		this.cobranza = cobranza;
		this.saldoFinal = saldoFinal;
	}

	public String getTipoCartera() {
		String etiqueta = "TOTAL";
		
		TipoCartera tipoCartera = TipoCartera.getById(this.idTipoCartera);
		if (tipoCartera != null) {
			etiqueta = tipoCartera.name();
		}
		
		return etiqueta;
	}
	
	public String getEstatusCartera() {
		String etiqueta = "";
		
		EstatusCartera estatusCartera = EstatusCartera.getById(this.idEstatusCartera);
		if (estatusCartera != null) {
			etiqueta = estatusCartera.name();
		}
		
		return etiqueta;
	}
	
	public Long getIdTipoCartera() {
		return idTipoCartera;
	}

	public void setIdTipoCartera(Long idTipoCartera) {
		this.idTipoCartera = idTipoCartera;
	}

	public Long getIdEstatusCartera() {
		return idEstatusCartera;
	}

	public void setIdEstatusCartera(Long idEstatusCartera) {
		this.idEstatusCartera = idEstatusCartera;
	}

	public Integer getInteresDev() {
		return interesDev;
	}

	public void setInteresDev(Integer interesDev) {
		this.interesDev = interesDev;
	}

	public Integer getSaldoInicial() {
		return saldoInicial;
	}

	public void setSaldoInicial(Integer saldoInicial) {
		this.saldoInicial = saldoInicial;
	}

	public Integer getTraspasoVencido() {
		return traspasoVencido;
	}

	public void setTraspasoVencido(Integer traspasoVencido) {
		this.traspasoVencido = traspasoVencido;
	}

	public Integer getAltas() {
		return altas;
	}

	public void setAltas(Integer altas) {
		this.altas = altas;
	}

	public Integer getTraspasoVigente() {
		return traspasoVigente;
	}

	public void setTraspasoVigente(Integer traspasoVigente) {
		this.traspasoVigente = traspasoVigente;
	}

	public Integer getVenta() {
		return venta;
	}

	public void setVenta(Integer venta) {
		this.venta = venta;
	}

	public Integer getLiquidaciones() {
		return liquidaciones;
	}

	public void setLiquidaciones(Integer liquidaciones) {
		this.liquidaciones = liquidaciones;
	}

	public Integer getReestructuras() {
		return reestructuras;
	}

	public void setReestructuras(Integer reestructuras) {
		this.reestructuras = reestructuras;
	}

	public Integer getFallidos() {
		return fallidos;
	}

	public void setFallidos(Integer fallidos) {
		this.fallidos = fallidos;
	}

	public Integer getCobranza() {
		return cobranza;
	}

	public void setCobranza(Integer cobranza) {
		this.cobranza = cobranza;
	}

	public Integer getSaldoFinal() {
		return saldoFinal;
	}

	public void setSaldoFinal(Integer saldoFinal) {
		this.saldoFinal = saldoFinal;
	}

	public Integer getReversos() {
		return reversos;
	}

	public void setReversos(Integer reversos) {
		this.reversos = reversos;
	}

	public Integer getIncrementos() {
		return incrementos;
	}

	public void setIncrementos(Integer incrementos) {
		this.incrementos = incrementos;
	}

	public Integer getAnulados() {
		return anulados;
	}

	public void setAnulados(Integer anulados) {
		this.anulados = anulados;
	}

}
