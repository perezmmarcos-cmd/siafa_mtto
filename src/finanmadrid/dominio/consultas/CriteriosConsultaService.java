package finanmadrid.dominio.consultas;

import java.util.Date;
import java.util.List;

import finanmadrid.beans.PersonaBean;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.Paginador;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.SqlUsuarioCriteriosConsulta;
import finanmadrid.persistencia.pojo.SqlUsuarioNavegaCriteriosConsulta;

public interface CriteriosConsultaService {
	
	/**
	 * Consulta la informacion de datos_per_nivel para determinar que operaciones puede obtener la consulta
	 * 
	 * @param usuario
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlUsuarioNavegaCriteriosConsulta consultarUsuarioNavegador(String usuario)throws FinanMadridException;
	
	/**
	 * Regresa informacion de contratos en un objeto SqlUsuarioCriteriosConsulta
	 * 
	 * @param persona
	 * @param rol
	 * @param contrato
	 * @param cveEstatus
	 * @param tipoPlan
	 * @param fechaIniacial
	 * @param fechaFinal
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlUsuarioCriteriosConsulta> consultarXusurio(PersonaBean persona, Rol rol,String contrato, Long cveEstatus , Long tipoPlan,Date fechaIniacial, Date fechaFinal, String idNivel1, Paginador paginador,Long perfil,Long nivel) throws FinanMadridException;
			
	/**
	 * 
	 * @param persona
	 * @param rol
	 * @param contrato
	 * @param cveEstatus
	 * @param tipoPlan
	 * @param fechaIniacial
	 * @param fechaFinal
	 * @param idNivel1
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlUsuarioCriteriosConsulta> consultarXusurio(PersonaBean persona, Rol rol,String contrato, Long cveEstatus , Long tipoPlan,Date fechaIniacial, Date fechaFinal, String idNivel1,Long perfil,Long nivel) throws FinanMadridException;
	
	/**
	 * 
	 * @param persona
	 * @param rol
	 * @param contrato
	 * @param cveEstatus
	 * @param tipoPlan
	 * @param fechaIniacial
	 * @param fechaFinal
	 * @param idNivel1
	 * @return
	 * @throws FinanMadridException
	 */
	public Integer contarConsultaXusurio(PersonaBean persona, Rol rol,String contrato, Long cveEstatus , Long tipoPlan,Date fechaIniacial, Date fechaFinal, String idNivel1,Long perfil,Long nivel) throws FinanMadridException;
	
	
	/**
	 * 
	 * 
	 * @param user
	 * @return
	 */
	public String obtieneOficinaUsuario(CatUsuarios user);
	
	
	
}

