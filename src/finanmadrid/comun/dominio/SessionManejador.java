package finanmadrid.comun.dominio;

import java.util.ArrayList;
import java.util.List;

import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.AdminUsrManejador;
import finanmadrid.persistencia.ext.dao.RelPerfilObjetosExtDAO;
import finanmadrid.persistencia.ext.dao.RelUsuarioNivelExtDAO;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.RelPerfilObjetos;

public class SessionManejador extends Manejador 
{
	private transient final RelPerfilObjetosExtDAO rpoDAO = new RelPerfilObjetosExtDAO(); 

	private static Long getIdMapfre(CatUsuarios user)
	{
		if(user == null)
			return null;
		Long id = Parser.mkLong(user.getUsuario());
		if(id != null)
		{
			return id;
		}
		AdminUsrManejador handler = new AdminUsrManejador();
		try
		{
			DatosPerNiveles dpn = handler.getDatosFUsr(user);
			
			
			List<Long> bancosIdsList = Parser.cadenaAListaLongs(ParametrosSistema.obtenerValor(IndiceParametros.OFICINA_ACURA));		
			for(Long iacura : bancosIdsList) {
				if(dpn.getCatNivel1().getId().getIdNivel1().intValue() == iacura.intValue()) {
//					return DataHard.getParamLong("PASS_ACURA");
					return ParametrosSistema.obtenerValorLong(IndiceParametros.PASS_ACURA);
				}
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return null;
	}
	/**
	 * obtener el usuario de sistemas mapfre, usuarios numericos hacen referencia a mapfre, resto usan el numero 3315
	 * @param user
	 * @return
	 */
	public static String usrMapfre(CatUsuarios user)
	{
		Long id = getIdMapfre(user);
		if(id == null)
			return "3315";
		return id + "";
	}

	/**
	 * obtener el password de sistemas mapfre, usuarios numericos hacen referencia a mapfre, resto usan el numero 3315
	 * @param user
	 * @return
	 */
//	public static String passMapfre(CatUsuarios user)
//	{
//		Long id = getIdMapfre(user);
//		if(id == null)
//			return "3315";
//		return id + "";
//	}
	
	/**
	 * Obtiene los permisos del usuario
	 * 
	 * @param user
	 * @return
	 */
	public DatosPerNiveles datosByUName(String user)
    {
    	RelUsuarioNivelExtDAO runDAO = new RelUsuarioNivelExtDAO();
    	return runDAO.getDatosByUserNave(user);
    }

	/**
	 * obtener los objetos de un usuario de la pantalla seleccionada
	 * @param id
	 * @param perfiles
	 * @return
	 */
	public List<RelPerfilObjetos> mkObsUsr(Long id, List<CatPerfiles> perfiles)
	{
		if(id == null || perfiles == null || perfiles.isEmpty())
			return new ArrayList<RelPerfilObjetos>();
		return rpoDAO.findByPerfiles(id, perfiles);
	}
	
	/**
	 * verificar si el nombre del objeto esta contenido en los objetos de un perfil
	 * @param op
	 * @param vos
	 * @return
	 */
	public boolean hasIt(String op, List<RelPerfilObjetos> vos) {
		for (RelPerfilObjetos vo : vos) {
			if (vo.getId().getCatObjetos().getNombre().equals(op))
				return true;
		}
		return false;
	}
}
