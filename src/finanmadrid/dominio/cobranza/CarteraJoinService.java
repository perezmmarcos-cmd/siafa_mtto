package finanmadrid.dominio.cobranza;

import java.util.List;

import finanmadrid.dominio.SiafaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlOperacionesCliente;


public interface CarteraJoinService extends SiafaService
{
	public List<SqlOperacionesCliente> findSpread(String rfc) throws FinanMadridException;
	public void guardarIntegracion(List<SqlOperacionesCliente> lstIntegra);
	public Object findPerson(String rfc);
}
