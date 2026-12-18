package finanmadrid.persistencia.pojo.cobros;

import java.io.Serializable;

import finanmadrid.constantes.ConstantesContable.TiposReferencia;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class SqlCobros implements Serializable, GuiableOperacion {

	private static final long serialVersionUID = -7515293687208328245L;
	
	private Long idOper;
	private Long numeroRecibo;
	private Long idDetCobro;
	private Long idBanco;
	private Double amortizacion;
	private Double comisionApertura;
	private Double ivaComisionApertura;
	private Double interes;
	private Double iva;
	private Double comisionInteres;
	private Double comisionIva;

	public SqlCobros() {
		super();
	}
	
	public SqlCobros(Long idOper, Long numeroRecibo, Long idDetCobro,
			Long idBanco, Double amortizacion, Double comisionApertura,
			Double ivaComisionApertura, Double interes, Double iva,
			Double comisionInteres, Double comisionIva) {
		super();
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
		this.idDetCobro = idDetCobro;
		this.idBanco = idBanco;
		this.amortizacion = amortizacion;
		this.comisionApertura = comisionApertura;
		this.ivaComisionApertura = ivaComisionApertura;
		this.interes = interes;
		this.iva = iva;
		this.comisionInteres = comisionInteres;
		this.comisionIva = comisionIva;
	}


	public SqlCobros(Long idOper, Long numeroRecibo, Long idDetCobro) {
		super();
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
		this.idDetCobro = idDetCobro;
	}

	public SqlCobros(Long idOper, Long numeroRecibo, Long idDetCobro, Long idBanco) {
		super();
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
		this.idDetCobro = idDetCobro;
		this.idBanco = idBanco;
	}

	public SqlCobros(Long idOper, Long numeroRecibo, Long idDetCobro, Double amortizacion, Double interes, Double iva) {
		super();
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
		this.idDetCobro = idDetCobro;
		this.amortizacion = amortizacion;
		this.interes = interes;
		this.iva = iva;
	}
	
	public SqlCobros(Long idOper, Long numeroRecibo, Long idDetCobro, Double amortizacion, Double comisionApertura, Double ivaComisionApertura, Double interes, Double iva) {
		super();
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
		this.idDetCobro = idDetCobro;
		this.amortizacion = amortizacion;
		this.comisionApertura = comisionApertura;
		this.ivaComisionApertura = ivaComisionApertura;
		this.interes = interes;
		this.iva = iva;
	}
	
	public Double getComisionInteres() {
		return comisionInteres;
	}

	public void setComisionInteres(Double comisionInteres) {
		this.comisionInteres = comisionInteres;
	}

	public Double getComisionIva() {
		return comisionIva;
	}

	public void setComisionIva(Double comisionIva) {
		this.comisionIva = comisionIva;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getNumeroRecibo() {
		return numeroRecibo;
	}

	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}

	public Long getIdDetCobro() {
		return idDetCobro;
	}

	public void setIdDetCobro(Long idDetCobro) {
		this.idDetCobro = idDetCobro;
	}

	public Double getAmortizacion() {
		return amortizacion;
	}

	public void setAmortizacion(Double amortizacion) {
		this.amortizacion = amortizacion;
	}

	public Double getComisionApertura() {
		return comisionApertura;
	}

	public void setComisionApertura(Double comisionApertura) {
		this.comisionApertura = comisionApertura;
	}

	public Double getIvaComisionApertura() {
		return ivaComisionApertura;
	}

	public void setIvaComisionApertura(Double ivaComisionApertura) {
		this.ivaComisionApertura = ivaComisionApertura;
	}

	public Double getInteres() {
		return interes;
	}

	public void setInteres(Double interes) {
		this.interes = interes;
	}

	public Double getIva() {
		return iva;
	}

	public void setIva(Double iva) {
		this.iva = iva;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@Override
	public Long getIdBanco() {
		return idBanco;
	}
	
	public void setIdBanco(Long idBanco) {
		this.idBanco = idBanco;
	}

	@Override
	public Long getReferencia() {
		return idDetCobro;
	}

	@Override
	public Long getTipoReferencia() {
		return TiposReferencia.APLICACION_COBROS.getId();
	}

	@Override
	public Long getIdEstatusCartera() {
		return null;
	}

	@Override
	public Long getIdTipoCartera() {
		return null;
	}

}
