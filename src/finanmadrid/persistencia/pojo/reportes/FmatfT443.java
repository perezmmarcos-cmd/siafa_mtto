package finanmadrid.persistencia.pojo.reportes;

import java.util.Date;

import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.Operaciones;

/**
 * FmatfT443 entity. @author MyEclipse Persistence Tools
 */

public class FmatfT443 implements java.io.Serializable {

	// Fields

	private Integer idReporte;
	private CatUsuarios catUsuarios;
	private CatPeriodosContables catPeriodosContables;
	private Operaciones operaciones;
	private FmatfTCatPropietario fmatfTCatPropietario;
	private Integer consecutivo;
	private Double saldoPrincipalInicioCredito;
	private Double montoCredDispuesto;
	private Double montoPagExig;
	private Double montoEfecPagado;
	private Double montoInteresPagado;
	private Double montoComisDeven;
	private Double numDiasVdos;
	private Double saldoPrincipalFinalPer;
	private Double responsTotalFinalPer;
	private Double tipoBajaCredito;
	private Double montoReconocidoQuebranto;
	private Date fechaCreacion;

	// Constructors

	/** default constructor */
	public FmatfT443() {
	}

	/** minimal constructor */
	public FmatfT443(Integer idReporte, CatUsuarios catUsuarios, CatPeriodosContables catPeriodosContables, Operaciones operaciones, FmatfTCatPropietario fmatfTCatPropietario, Integer consecutivo,
			Date fechaCreacion) {
		this.idReporte = idReporte;
		this.catUsuarios = catUsuarios;
		this.catPeriodosContables = catPeriodosContables;
		this.operaciones = operaciones;
		this.fmatfTCatPropietario = fmatfTCatPropietario;
		this.consecutivo = consecutivo;
		this.fechaCreacion = fechaCreacion;
	}

	public FmatfT443(CatUsuarios catUsuarios, CatPeriodosContables catPeriodosContables, Operaciones operaciones, FmatfTCatPropietario fmatfTCatPropietario, Integer consecutivo,
			Double saldoPrincipalInicioCredito, Double montoCredDispuesto, Double montoPagExig, Double montoEfecPagado, Double montoInteresPagado, Double montoComisDeven, Double numDiasVdos,
			Double saldoPrincipalFinalPer, Double responsTotalFinalPer, Double tipoBajaCredito, Double montoReconocidoQuebranto, Date fechaCreacion) {		
		this.catUsuarios = catUsuarios;
		this.catPeriodosContables = catPeriodosContables;
		this.operaciones = operaciones;
		this.fmatfTCatPropietario = fmatfTCatPropietario;
		this.consecutivo = consecutivo;
		this.saldoPrincipalInicioCredito = saldoPrincipalInicioCredito;
		this.montoCredDispuesto = montoCredDispuesto;
		this.montoPagExig = montoPagExig;
		this.montoEfecPagado = montoEfecPagado;
		this.montoInteresPagado = montoInteresPagado;
		this.montoComisDeven = montoComisDeven;
		this.numDiasVdos = numDiasVdos;
		this.saldoPrincipalFinalPer = saldoPrincipalFinalPer;
		this.responsTotalFinalPer = responsTotalFinalPer;
		this.tipoBajaCredito = tipoBajaCredito;
		this.montoReconocidoQuebranto = montoReconocidoQuebranto;
		this.fechaCreacion = fechaCreacion;
	}

	/** full constructor */
	public FmatfT443(Integer idReporte, CatUsuarios catUsuarios, CatPeriodosContables catPeriodosContables, Operaciones operaciones, FmatfTCatPropietario fmatfTCatPropietario, Integer consecutivo,
			Double saldoPrincipalInicioCredito, Double montoCredDispuesto, Double montoPagExig, Double montoEfecPagado, Double montoInteresPagado, Double montoComisDeven, Double numDiasVdos,
			Double saldoPrincipalFinalPer, Double responsTotalFinalPer, Double tipoBajaCredito, Double montoReconocidoQuebranto, Date fechaCreacion) {
		this.idReporte = idReporte;
		this.catUsuarios = catUsuarios;
		this.catPeriodosContables = catPeriodosContables;
		this.operaciones = operaciones;
		this.fmatfTCatPropietario = fmatfTCatPropietario;
		this.consecutivo = consecutivo;
		this.saldoPrincipalInicioCredito = saldoPrincipalInicioCredito;
		this.montoCredDispuesto = montoCredDispuesto;
		this.montoPagExig = montoPagExig;
		this.montoEfecPagado = montoEfecPagado;
		this.montoInteresPagado = montoInteresPagado;
		this.montoComisDeven = montoComisDeven;
		this.numDiasVdos = numDiasVdos;
		this.saldoPrincipalFinalPer = saldoPrincipalFinalPer;
		this.responsTotalFinalPer = responsTotalFinalPer;
		this.tipoBajaCredito = tipoBajaCredito;
		this.montoReconocidoQuebranto = montoReconocidoQuebranto;
		this.fechaCreacion = fechaCreacion;
	}

	// Property accessors

	public Integer getIdReporte() {
		return this.idReporte;
	}

	public void setIdReporte(Integer idReporte) {
		this.idReporte = idReporte;
	}

	public CatUsuarios getCatUsuarios() {
		return this.catUsuarios;
	}

	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}

	public CatPeriodosContables getCatPeriodosContables() {
		return this.catPeriodosContables;
	}

	public void setCatPeriodosContables(CatPeriodosContables catPeriodosContables) {
		this.catPeriodosContables = catPeriodosContables;
	}

	public Operaciones getOperaciones() {
		return this.operaciones;
	}

	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}

	public FmatfTCatPropietario getFmatfTCatPropietario() {
		return this.fmatfTCatPropietario;
	}

	public void setFmatfTCatPropietario(FmatfTCatPropietario fmatfTCatPropietario) {
		this.fmatfTCatPropietario = fmatfTCatPropietario;
	}

	public Integer getConsecutivo() {
		return this.consecutivo;
	}

	public void setConsecutivo(Integer consecutivo) {
		this.consecutivo = consecutivo;
	}

	public Double getSaldoPrincipalInicioCredito() {
		return this.saldoPrincipalInicioCredito;
	}

	public void setSaldoPrincipalInicioCredito(Double saldoPrincipalInicioCredito) {
		this.saldoPrincipalInicioCredito = saldoPrincipalInicioCredito;
	}

	public Double getMontoCredDispuesto() {
		return this.montoCredDispuesto;
	}

	public void setMontoCredDispuesto(Double montoCredDispuesto) {
		this.montoCredDispuesto = montoCredDispuesto;
	}

	public Double getMontoPagExig() {
		return this.montoPagExig;
	}

	public void setMontoPagExig(Double montoPagExig) {
		this.montoPagExig = montoPagExig;
	}

	public Double getMontoEfecPagado() {
		return this.montoEfecPagado;
	}

	public void setMontoEfecPagado(Double montoEfecPagado) {
		this.montoEfecPagado = montoEfecPagado;
	}

	public Double getMontoInteresPagado() {
		return this.montoInteresPagado;
	}

	public void setMontoInteresPagado(Double montoInteresPagado) {
		this.montoInteresPagado = montoInteresPagado;
	}

	public Double getMontoComisDeven() {
		return this.montoComisDeven;
	}

	public void setMontoComisDeven(Double montoComisDeven) {
		this.montoComisDeven = montoComisDeven;
	}

	public Double getNumDiasVdos() {
		return this.numDiasVdos;
	}

	public void setNumDiasVdos(Double numDiasVdos) {
		this.numDiasVdos = numDiasVdos;
	}

	public Double getSaldoPrincipalFinalPer() {
		return this.saldoPrincipalFinalPer;
	}

	public void setSaldoPrincipalFinalPer(Double saldoPrincipalFinalPer) {
		this.saldoPrincipalFinalPer = saldoPrincipalFinalPer;
	}

	public Double getResponsTotalFinalPer() {
		return this.responsTotalFinalPer;
	}

	public void setResponsTotalFinalPer(Double responsTotalFinalPer) {
		this.responsTotalFinalPer = responsTotalFinalPer;
	}

	public Double getTipoBajaCredito() {
		return this.tipoBajaCredito;
	}

	public void setTipoBajaCredito(Double tipoBajaCredito) {
		this.tipoBajaCredito = tipoBajaCredito;
	}

	public Double getMontoReconocidoQuebranto() {
		return this.montoReconocidoQuebranto;
	}

	public void setMontoReconocidoQuebranto(Double montoReconocidoQuebranto) {
		this.montoReconocidoQuebranto = montoReconocidoQuebranto;
	}

	public Date getFechaCreacion() {
		return this.fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

}