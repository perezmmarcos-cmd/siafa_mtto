package finanmadrid.forms.procesos.factura;

import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.SqlConteoFacturas;
import finanmadrid.persistencia.pojo.SqlReporteFacturas;

/**
 * 
 * @author MCHAVEZ
 * @since 20/03/2018
 * @version 1.0
 */

public class ConteoFacturasForm extends BaseForm{

	private static final long serialVersionUID = -3453579966401951489L;
	
	private List<FmatfTCatPropietario> propietarios;
	private List<CatPeriodosContables> periodos;
	private List<SqlConteoFacturas> facturasTotal;
	private List<SqlConteoFacturas> facturasEmitidas;
	private List<SqlConteoFacturas> facturasNoEmitidas;
	private List<SqlReporteFacturas> lstFacturas;
	private String periodo;
	
	public void reset(){
		super.reset();

	}

	public List<FmatfTCatPropietario> getPropietarios() {
		return propietarios;
	}

	public void setPropietarios(List<FmatfTCatPropietario> propietarios) {
		this.propietarios = propietarios;
	}

	public String getPeriodo() {
		return periodo;
	}

	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}

	public List<CatPeriodosContables> getPeriodos() {
		return periodos;
	}

	public void setPeriodos(List<CatPeriodosContables> periodos) {
		this.periodos = periodos;
	}

	public List<SqlConteoFacturas> getFacturasTotal() {
		return facturasTotal;
	}

	public void setFacturasTotal(List<SqlConteoFacturas> facturasTotal) {
		this.facturasTotal = facturasTotal;
	}

	public List<SqlConteoFacturas> getFacturasEmitidas() {
		return facturasEmitidas;
	}

	public void setFacturasEmitidas(List<SqlConteoFacturas> facturasEmitidas) {
		this.facturasEmitidas = facturasEmitidas;
	}

	public List<SqlConteoFacturas> getFacturasNoEmitidas() {
		return facturasNoEmitidas;
	}

	public void setFacturasNoEmitidas(List<SqlConteoFacturas> facturasNoEmitidas) {
		this.facturasNoEmitidas = facturasNoEmitidas;
	}

	public List<SqlReporteFacturas> getLstFacturas() {
		return lstFacturas;
	}

	public void setLstFacturas(List<SqlReporteFacturas> lstFacturas) {
		this.lstFacturas = lstFacturas;
	}

}
