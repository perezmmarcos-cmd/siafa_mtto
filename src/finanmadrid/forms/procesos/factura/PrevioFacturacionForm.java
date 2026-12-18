package finanmadrid.forms.procesos.factura;

import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.EstatusPeriodoFactura;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.FmatfTStatusPeriodoFactura;
import finanmadrid.persistencia.pojo.PropietarioPeriodoFactura;

/**
 * 
 * @author mchavez
 * @since 21/07/2014
 * @version 2.0
 */

public class PrevioFacturacionForm extends BaseForm{

	private static final long serialVersionUID = 1L;
	private String msj = null;
	private String propietario;
	private boolean banderaEmision = false;
	private boolean banderaFacturacion = false;
	private List<FmatfTCatPropietario> propietarios;
	private List<EstatusPeriodoFactura> estatusPeriodo;
	private List<FmatfTStatusPeriodoFactura> estatusPeriodoFinal;
	private List<PropietarioPeriodoFactura> propietarioPeriodoFactura;
	
	public void reset(){
		super.reset();

	}

	public String getMsj() {
		return msj;
	}

	public void setMsj(String msj) {
		this.msj = msj;
	}

	public String getPropietario() {
		return propietario;
	}

	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}
	
	public boolean isBanderaEmision() {
		return banderaEmision;
	}

	public void setBanderaEmision(boolean banderaEmision) {
		this.banderaEmision = banderaEmision;
	}
	
	public boolean isBanderaFacturacion() {
		return banderaFacturacion;
	}

	public void setBanderaFacturacion(boolean banderaFacturacion) {
		this.banderaFacturacion = banderaFacturacion;
	}

	public List<FmatfTCatPropietario> getPropietarios() {
		return propietarios;
	}

	public void setPropietarios(List<FmatfTCatPropietario> propietarios) {
		this.propietarios = propietarios;
	}

	public List<EstatusPeriodoFactura> getEstatusPeriodo() {
		return estatusPeriodo;
	}

	public void setEstatusPeriodo(List<EstatusPeriodoFactura> estatusPeriodo) {
		this.estatusPeriodo = estatusPeriodo;
	}

	public List<FmatfTStatusPeriodoFactura> getEstatusPeriodoFinal() {
		return estatusPeriodoFinal;
	}

	public void setEstatusPeriodoFinal(List<FmatfTStatusPeriodoFactura> estatusPeriodoFinal) {
		this.estatusPeriodoFinal = estatusPeriodoFinal;
	}

	public List<PropietarioPeriodoFactura> getPropietarioPeriodoFactura() {
		return propietarioPeriodoFactura;
	}

	public void setPropietarioPeriodoFactura(List<PropietarioPeriodoFactura> propietarioPeriodoFactura) {
		this.propietarioPeriodoFactura = propietarioPeriodoFactura;
	}


	
		
}

