package finanmadrid.beans.cobranza;

import finanmadrid.persistencia.pojo.DetalleCartera;
import finanmadrid.persistencia.pojo.EmpresasCartera;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.RelDetalleCartera;

public class CarteraDBBean 
{
	private Operaciones oper;
	private EmpresasCartera empresa;
	private DetalleCartera detalleCartera;
	//private RelCarteraOperaciones relCarteraOperaciones;
	//private DetalleCartera detalleCarteraDB;
	//private RelCarteraOperaciones relCarteraOperacionesDB;
	private RelDetalleCartera relDetalleCartera; 
	
	public Operaciones getOper() {
		return oper;
	}
	public void setOper(Operaciones oper) {
		this.oper = oper;
	}
	
	public DetalleCartera getDetalleCartera() {
		return detalleCartera;
	}
	public void setDetalleCartera(DetalleCartera detalleCartera) {
		this.detalleCartera = detalleCartera;
	}
	public EmpresasCartera getEmpresa() {
		return empresa;
	}
	public void setEmpresa(EmpresasCartera empresa) {
		this.empresa = empresa;
	}
	public RelDetalleCartera getRelDetalleCartera() {
		return relDetalleCartera;
	}
	public void setRelDetalleCartera(RelDetalleCartera relDetalleCartera) {
		this.relDetalleCartera = relDetalleCartera;
	}
}
