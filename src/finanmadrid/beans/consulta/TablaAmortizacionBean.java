package finanmadrid.beans.consulta;

import java.util.List;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.SqlAmortizaciones;
import finanmadrid.persistencia.pojo.VwClientesProspecto;

//@SuppressWarnings("unchecked")
public class TablaAmortizacionBean implements ValueObject
{
	private static final long serialVersionUID = 1L;
	private Operaciones Operaciones;
	private VwClientesProspecto vwclientesprospecto;
	//private VwTablaAmortiza vwTablaAmortiza;
	private List<SqlAmortizaciones> lstAmortiza;
	private Double sumaAmortizacion = 0D;
	private Double sumaInteres = 0D;
	private Double sumaIva = 0D;
	private Double sumaMoratorios = 0D;
	private Double sumaMensualidad = 0D;
	private Double comisionInteres = 0D;
	
	public Double getComisionInteres() {
		return comisionInteres;
	}

	public void setComisionInteres(Double comisionInteres) {
		this.comisionInteres = comisionInteres;
	}

	public VwClientesProspecto getVwclientesprospecto() {
		return vwclientesprospecto;
	}

	public void setVwclientesprospecto(VwClientesProspecto vwclientesprospecto) {
		this.vwclientesprospecto = vwclientesprospecto;
	}

	public Operaciones getOperaciones() {
		return Operaciones;
	}

	public void setOperaciones(Operaciones operaciones) {
		Operaciones = operaciones;
	}

	public List<SqlAmortizaciones> getLstAmortiza() {
		return lstAmortiza;
	}

	public void setLstAmortiza(List<SqlAmortizaciones> lstAmortiza) {
		this.lstAmortiza = lstAmortiza;
	}

	public Double getSumaAmortizacion() {
		return sumaAmortizacion;
	}

	public void setSumaAmortizacion(Double sumaAmortizacion) {
		this.sumaAmortizacion = sumaAmortizacion;
	}

	public Double getSumaInteres() {
		return sumaInteres;
	}

	public void setSumaInteres(Double sumaInteres) {
		this.sumaInteres = sumaInteres;
	}

	public Double getSumaIva() {
		return sumaIva;
	}

	public void setSumaIva(Double sumaIva) {
		this.sumaIva = sumaIva;
	}

	public Double getSumaMoratorios() {
		return sumaMoratorios;
	}

	public void setSumaMoratorios(Double sumaMoratorios) {
		this.sumaMoratorios = sumaMoratorios;
	}

	public Double getSumaMensualidad() {
		return sumaMensualidad;
	}

	public void setSumaMensualidad(Double sumaMensualidad) {
		this.sumaMensualidad = sumaMensualidad;
	}

	public void addSumaMensualidad(Double sumaMensualidad) {
		this.sumaMensualidad += sumaMensualidad;
	}
	
	public void addSumaAmortizacion(Double sumaAmortizacion) {
		this.sumaAmortizacion += sumaAmortizacion;
	}

	public void addSumaInteres(Double sumaInteres) {
		this.sumaInteres += sumaInteres;
	}

	public void addSumaIva(Double sumaIva) {
		this.sumaIva += sumaIva;
	}

	public void addSumaMoratorios(Double sumaMoratorios) {
		this.sumaMoratorios += sumaMoratorios;
	}

	
	
}

	