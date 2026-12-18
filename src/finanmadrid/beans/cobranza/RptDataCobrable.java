package finanmadrid.beans.cobranza;

import java.util.Date;

import finanmadrid.persistencia.pojo.Cobradores;
import finanmadrid.persistencia.pojo.DetalleCartera;
import finanmadrid.persistencia.pojo.EmpresasCartera;

public interface RptDataCobrable 
{
	public DetalleCartera getDetalleCartera();
	public Date getUltimoPago();
	public EmpresasCartera getEmpresasCartera();
	public Cobradores getCobradores(); 
}
