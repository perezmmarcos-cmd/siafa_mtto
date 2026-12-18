package finanmadrid.dominio.cobranza;

import java.util.List;

import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.dominio.SiafaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatUsuarios;

public interface CatalogosCobranzaService extends SiafaService
{
	public List<NombreValor> mkCatCobraEmp(String idEmp) throws FinanMadridException;
	public List<NombreValor> mkCatCobraEmpPerfil(String idEmp ,CatUsuarios usuario) throws FinanMadridException;
	public List<NombreValor> mkCatEmpsCarte(String idCarte);
	public List<NombreValor> mkCatEmpsCartePerfil(String idCarte,Long idUsuario);
	public List<NombreValor>[] getCatasDB()throws FinanMadridException;
	public List<NombreValor> getEmpresaPerfil(CatUsuarios usuario,String idEmp) throws NumberFormatException, FinanMadridException;
	public boolean ejecutarPerfilesSupervisor(CatUsuarios catUsuarios) throws FinanMadridException;
}
