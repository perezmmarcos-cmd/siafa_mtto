package finanmadrid.dominio;

import java.util.List;
import java.util.Set;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Cobradores;
import finanmadrid.persistencia.pojo.DatosPerNiveles;

public interface AdminUsrService extends SiafaService
{
//	public CatUsuarios whoLog(String user, String pass);
	/**
	 * Regresa un Set de los perfiles relacionados con el Usuario
	 * 
	 * @param usuario
	 * @return
	 * @throws FinanMadridException
	 */
	public Set<CatPerfiles> getPerfilesFromUser(CatUsuarios usuario) throws FinanMadridException;
	public List<CatPerfiles> mkPersUser(CatUsuarios user) throws FinanMadridException;
	public Cobradores getCobraDatos(CatUsuarios user);
	/**
	 * datos per niveles del objeto usuarios 
	 * excepcion: no aplica para navegacion (apertura, consulta) 
	 * @see SessionManejador.datosByUName(String user)
	 * @param usr
	 * @return
	 */
	public DatosPerNiveles getDatosFUsr(CatUsuarios usr);
//	public CatUsuarios getCUser(String user);
//	public boolean findObject(List<CatObjetos> btn, List<CatPerfiles> catPerfils);
//	public void setUser(CatUsuarios user, Userable vo);
//	public void definePerfilUsuario(Object obj);
//	public void cargaAdministradores(Object obj);
	/**
	 * seleccionar mejor usuario 
	 * criterio: 
	 * 		1 usuario de capura de operacion, 
	 * 		2 usuario de sistema
	 * @param user
	 * @param idProsOper
	 * @return
	 */
//	public CatUsuarios bestUserPO(CatUsuarios user, Long idProsOper);
}
