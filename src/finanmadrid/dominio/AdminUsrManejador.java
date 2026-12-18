package finanmadrid.dominio;

import hildebrando.framework.security.CadenaB64;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.DAO.CatStatusUsuarioDAO;
import finanmadrid.persistencia.DAO.CobradoresDAO;
import finanmadrid.persistencia.ext.dao.CatUsuariosExtDAO;
import finanmadrid.persistencia.ext.dao.RelUsuarioNivelExtDAO;
import finanmadrid.persistencia.ext.dao.RelUsuarioPerfilesExtDAO;
import finanmadrid.persistencia.ext.dao.VwProsVehiculoCotizacionExtDAO;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Cobradores;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.RelUsuarioNivel;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;

public class AdminUsrManejador extends SiafaManejador implements AdminUsrService 
{
	private transient RelUsuarioPerfilesExtDAO relUsuarioPerfilesExtDAO = new RelUsuarioPerfilesExtDAO();
	protected transient CatUsuariosExtDAO catUsuariosExtDAO = new CatUsuariosExtDAO();
	protected CadenaB64 cifrado = new CadenaB64();

	public CatUsuarios whoLog(String user, String pass)
	{
		
		CatUsuarios catUsuarios = new CatUsuarios();
		catUsuarios.setUsuario(user);
		catUsuarios.setPassword(cifrado.cifra(pass));
//		List<CatUsuarios> usuarios = (List<CatUsuarios>)findByProperties(CatUsuarios.class, "usuario = ? and password = ? ", catUsuarios.getUsuario(), catUsuarios.getPassword());
		List<CatUsuarios> usuarios = catUsuariosExtDAO.findByUsrPass(catUsuarios);
		if(usuarios.isEmpty()) {
			return null;
		}
		return usuarios.get(0);
	}

	public List<CatPerfiles> mkPersUser(CatUsuarios user) throws FinanMadridException
	{
		if(user == null)
		{
			throw new FinanMadridException("NoLoggedUser");
		}
		
		return relUsuarioPerfilesExtDAO.findPerByUsr(user.getIdUsuario());
	}
	
	public Set<CatPerfiles> getPerfilesFromUser(CatUsuarios usuario) throws FinanMadridException
	{
		usuario = (CatUsuarios) findById(usuario.getIdUsuario(),CatUsuarios.class);
		Set<CatPerfiles> perfilesSet = new HashSet<CatPerfiles>();
		for (Object rel : usuario.getRelUsuarioPerfileses()) {
			RelUsuarioPerfiles relUsuarioPerfiles = (RelUsuarioPerfiles) rel;
			perfilesSet.add(relUsuarioPerfiles.getId().getCatPerfiles());
		}
		return perfilesSet;
	}
	
	public Cobradores getCobraDatos(CatUsuarios user)
	{
		CobradoresDAO cdao = new CobradoresDAO();
		List<Cobradores>cobras = cdao.findByProperty("catUsuarios", user);
		for(Cobradores cobra : cobras)
		{
			return cobra;
		}
		return null;
	}
	/**
	 * datos per niveles del objeto usuarios 
	 * excepcion: no aplica para navegacion (apertura, consulta) 
	 * @see SessionManejador.datosByUName(String user)
	 * @param usr
	 * @return
	 */
	public DatosPerNiveles getDatosFUsr(CatUsuarios usr)
	{
		RelUsuarioNivelExtDAO runDAO = new RelUsuarioNivelExtDAO();
		RelUsuarioNivel find = new RelUsuarioNivel();
		find.setCatUsuarios(usr);
		List<RelUsuarioNivel>runs = runDAO.findBy(find);
		for(RelUsuarioNivel run : runs)
		{
			return run.getDatosPerNiveles();
		}
		return null;
	}
	
	public CatUsuarios getCUser(String user)
	{
		if(!Parser.isCad(user))
			return null;
		CatUsuariosExtDAO udao = new CatUsuariosExtDAO();
		CatStatusUsuarioDAO sudao = new CatStatusUsuarioDAO();
		CatUsuarios fuser = new CatUsuarios();
		fuser.setUsuario(user);
		fuser.setCatStatusUsuario(sudao.findById(1L));
		List<CatUsuarios> cus = udao.find(fuser);
		for(CatUsuarios cu : cus)
			return cu;
		return null;
	}
		
	/**
	 * seleccionar mejor usuario 
	 * criterio: 
	 * 		1 usuario de capura de operacion, 
	 * 		2 usuario de sistema
	 * @param user
	 * @param idProsOper
	 * @return
	 */
	public CatUsuarios bestUserPO(CatUsuarios user, Long idProsOper)
	{
		VwProsVehiculoCotizacionExtDAO pvcDAO = new VwProsVehiculoCotizacionExtDAO();
		if(idProsOper == null)
			return user;
		CatUsuarios buser = pvcDAO.findUserPO(idProsOper);
		if(buser != null || idProsOper != null)
			return buser;
		return user;
	}
	
	

}
