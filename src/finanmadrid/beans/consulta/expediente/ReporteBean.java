package finanmadrid.beans.consulta.expediente;

import java.util.List;

import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.beans.consulta.ConsultaDetalleBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.FmatfTEstadoCuenta;
import finanmadrid.persistencia.pojo.SqlVencidoOpera;
import finanmadrid.persistencia.pojo.VwEstadoCuenta;

public class ReporteBean implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	private VwEstadoCuenta /*FmatfTEstadoCuenta*/ edoCuenta;
	private SqlVencidoOpera vencidoOpera; 
	private ConsultaDetalleBean detail;
	private List<FmatfTEstadoCuenta>movtos;
	private OperacionBean opera;
	//private List<VwEdoCuenta>movtos;
	private List<SaldoAbonautoBean> saldos;
	
	public List<FmatfTEstadoCuenta> getMovtos() {
		return movtos;
	}
	public VwEstadoCuenta getEdoCuenta() {
		return edoCuenta;
	}
	public void setEdoCuenta(VwEstadoCuenta edoCuenta) {
		this.edoCuenta = edoCuenta;
	}
	public void setMovtos(List<FmatfTEstadoCuenta> movtos) {
		this.movtos = movtos;
	}
	public List<SaldoAbonautoBean> getSaldos() {
		return saldos;
	}
	public void setSaldos(List<SaldoAbonautoBean> saldos) {
		this.saldos = saldos;
	}
	public ConsultaDetalleBean getDetail() {
		return detail;
	}
	public void setDetail(ConsultaDetalleBean detail) {
		this.detail = detail;
	}
	public SqlVencidoOpera getVencidoOpera() {
		return vencidoOpera;
	}
	public void setVencidoOpera(SqlVencidoOpera vencidoOpera) {
		this.vencidoOpera = vencidoOpera;
	}
	public OperacionBean getOpera() {
		return opera;
	}
	public void setOpera(OperacionBean opera) {
		this.opera = opera;
	}

}
