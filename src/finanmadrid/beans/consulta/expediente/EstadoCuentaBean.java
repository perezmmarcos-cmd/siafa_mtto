package finanmadrid.beans.consulta.expediente;
import java.util.Date;
import java.util.List;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.FmatfTEstadoCuenta;
import finanmadrid.persistencia.pojo.FmatfTMovtosEstadoCuenta;
import finanmadrid.persistencia.pojo.Operaciones;

/**
 * 
 * @author jbaldera
 *
 */
public class EstadoCuentaBean implements ValueObject
{	
	private static final long serialVersionUID = 1L;	
	private Operaciones operaciones;
	private FmatfTMovtosEstadoCuenta mvtosEdoCta;
	private DetCobros detCobro;
	private Long rever;
	private Date fecha;
	private CatUsuarios usr;
	
	private List<FmatfTEstadoCuenta> movtos;
	
	public CatUsuarios getUsr() {
		return usr;
	}
	public void setUsr(CatUsuarios usr) {
		this.usr = usr;
	}
	public Date getFecha() {
		return fecha;
	}
	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	public Operaciones getOperaciones() {
		return operaciones;
	}
	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}
	public FmatfTMovtosEstadoCuenta getMvtosEdoCta() {
		return mvtosEdoCta;
	}
	public void setMvtosEdoCta(FmatfTMovtosEstadoCuenta mvtosEdoCta) {
		this.mvtosEdoCta = mvtosEdoCta;
	}
	public Long getRever() {
		return rever;
	}
	public void setRever(Long rever) {
		this.rever = rever;
	}
	public List<FmatfTEstadoCuenta> getMovtos() {
		return movtos;
	}
	public void setMovtos(List<FmatfTEstadoCuenta> movtos) {
		this.movtos = movtos;
	}
	public DetCobros getDetCobro() {
		return detCobro;
	}
	public void setDetCobro(DetCobros detCobro) {
		this.detCobro = detCobro;
	}
}
