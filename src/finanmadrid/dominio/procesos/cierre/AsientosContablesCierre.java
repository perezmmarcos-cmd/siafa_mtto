package finanmadrid.dominio.procesos.cierre;

import finanmadrid.dominio.SiafaService;

public interface AsientosContablesCierre extends SiafaService
{
//	public List<SqlCargaContable> findCargaPerido() throws FinanMadridException;
	/**
	 * 
	 * @param directorios
	 * @return
	 */
//	public List<NombreValor>  findArchivos(FormFile Archivo);
	/**
	 * 
	 * @param files
	 * @return
	 */
//	public boolean generaCvs(List<InputStream> files,List<String> listaNombre);
	/**
	 * 
	 */
//	public void executeLoader();
	
	/**
	 * 
	 * @param files
	 * @return
	 */	
//	public List<NombreValor>  contables(AsientosContablesForm forma);
	/**
	 * 
	 * @param files
	 * @return
	 */	
//	public List<SqlAsientosTxt> chLsts();
	/**
	 * 
	 * @return
	 */
	public String getPeriodoActual();
	
}
