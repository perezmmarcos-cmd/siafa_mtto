package finanmadrid.beans.consulta;
import java.util.List;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.VwEdoCuenta;
import finanmadrid.persistencia.pojo.VwEstadoCuenta;

public class EstadoCuentaBean implements ValueObject
{	
	private static final long serialVersionUID = 1L;
	private VwEstadoCuenta edoCuenta;
	private ConsultaDetalleBean detail;
	private List<VwEdoCuenta>movtos;
	private List<SaldoAbonautoBean> saldos;
	
	public VwEstadoCuenta getEdoCuenta() {
		return edoCuenta;
	}
	public void setEdoCuenta(VwEstadoCuenta edoCuenta) {
		this.edoCuenta = edoCuenta;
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
	public List<VwEdoCuenta> getMovtos() {
		return movtos;
	}
	public void setMovtos(List<VwEdoCuenta> movtos) {
		this.movtos = movtos;
	}
}
