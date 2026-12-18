package finanmadrid.beans.procesos.cobros;

import java.util.List;

import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.beans.consulta.ConsultaDetalleBean;
import finanmadrid.beans.consulta.Detallable;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Penalizaciones;

public class MoratorioBean implements Detallable 
{
	private ConsultaDetalleBean detail;
	private OperacionBean opera;

	/**
	 * total impagado
	 */
	private double timpagado = 0.0;
	private double tasa=0.00;
	private double pago;
	/**
	 * now iva
	 */
	private double niva=0.00;

	private Operaciones oper;
	private List<Penalizaciones> penas;
	
	public Operaciones getOper() {
		return oper;
	}

	public void setOper(Operaciones oper) {
		this.oper = oper;
	}

	public List<Penalizaciones> getPenas() {
		return penas;
	}

	public void setPenas(List<Penalizaciones> penas) {
		this.penas = penas;
	}

	public double getTimpagado() {
		return timpagado;
	}

	public void setTimpagado(double timpagado) {
		this.timpagado = timpagado;
	}

	public void addTimpagado(double timpagado) {
		this.timpagado += timpagado;
	}
	
	public double getNiva() {
		return niva;
	}

	public void setNiva(double niva) {
		this.niva = niva;
	}

	public double getTasa() {
		return tasa;
	}

	public void setTasa(double tasa) {
		this.tasa = tasa;
	}

	public double getPago() {
		return pago;
	}

	public void setPago(double pago) {
		this.pago = pago;
	}

	public ConsultaDetalleBean getDetail() {
		return detail;
	}

	public void setDetail(ConsultaDetalleBean detail) {
		this.detail = detail;
	}

	public OperacionBean getOpera() {
		return opera;
	}

	public void setOpera(OperacionBean opera) {
		this.opera = opera;
	}
}
