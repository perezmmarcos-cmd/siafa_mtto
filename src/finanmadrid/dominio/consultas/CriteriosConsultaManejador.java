/**
 * 
 */
package finanmadrid.dominio.consultas;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.PersonaBean;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.SiafaConstantes.ParametrosBD;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.login.UsuarioService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.Paginador;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.operaciones.criteriosConsulta.CriteriosConsulta2SqlFilter;
import finanmadrid.persistencia.filters.operaciones.criteriosConsulta.UsuarioNavegaCriteriosConsultaSqlFilter;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.SqlUsuarioCriteriosConsulta;
import finanmadrid.persistencia.pojo.SqlUsuarioNavegaCriteriosConsulta;
import finanmadrid.persistencia.servicios.FilterService;

@SuppressWarnings("unchecked")
public class CriteriosConsultaManejador extends SiafaManejador implements CriteriosConsultaService {	
	private static Log log = LogFactory.getLog(CriteriosConsultaManejador.class);
	
	private FilterService filterManejador;
	private UsuarioService usuarioManejador;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.CriteriosConsultaService#consultarXusurio(finanmadrid.beans.PersonaBean, java.lang.String, java.lang.Long, java.lang.Long, java.util.Date, java.util.Date)
	 */
	@Override
	public List<SqlUsuarioCriteriosConsulta> consultarXusurio(PersonaBean persona, Rol rol,String contrato, Long cveEstatus , Long tipoPlan,Date fechaIniacial, Date fechaFinal, String idNivel1, Paginador paginador,Long perfil,Long nivel) throws FinanMadridException {
		log.debug("Consultando operaciones por criterio...");
		try {
			SqlFilter filter = new CriteriosConsulta2SqlFilter(persona,rol, contrato, cveEstatus, tipoPlan,fechaIniacial,fechaFinal,idNivel1,perfil,nivel);
			filter.setSort("op.fecha_activacion desc, op.numero_contrato desc, s.id_rol", SortDirection.ASCENDENTE);
			List<SqlUsuarioCriteriosConsulta> datosConsultaLista = (List<SqlUsuarioCriteriosConsulta>) filterManejador.findBySqlFilter(filter, paginador.getCurrentIndex(), paginador.getPageSize());
			return datosConsultaLista;
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error al consultar operaciones por criterio");
		}
	}
	
	@Override
	public List<SqlUsuarioCriteriosConsulta> consultarXusurio(PersonaBean persona, Rol rol,String contrato, Long cveEstatus , Long tipoPlan,Date fechaIniacial, Date fechaFinal, String idNivel1,Long perfil,Long nivel) throws FinanMadridException {
		log.debug("Consultando operaciones por criterio...");
		try {
			
			SqlFilter filter = new CriteriosConsulta2SqlFilter(persona,rol, contrato, cveEstatus, tipoPlan,fechaIniacial,fechaFinal,idNivel1,perfil,nivel);
			filter.setSort("op.fecha_activacion desc, op.numero_contrato desc, s.id_rol", SortDirection.ASCENDENTE);
			List<SqlUsuarioCriteriosConsulta> datosConsultaLista = (List<SqlUsuarioCriteriosConsulta>) filterManejador.findBySqlFilter(filter);
			return datosConsultaLista;
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error al consultar operaciones por criterio");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.CriteriosConsultaService#contarConsultaXusurio(finanmadrid.beans.PersonaBean, finanmadrid.constantes.AperturaConstantes.Rol, java.lang.String, java.lang.Long, java.lang.Long, java.util.Date, java.util.Date, java.lang.String)
	 */
	@Override
	public Integer contarConsultaXusurio(PersonaBean persona, Rol rol,String contrato, Long cveEstatus , Long tipoPlan,Date fechaIniacial, Date fechaFinal, String idNivel1,Long perfil,Long nivel) throws FinanMadridException {
		log.debug("Consultando operaciones por criterio...");
		try {
			SqlFilter filter = new CriteriosConsulta2SqlFilter(persona,rol, contrato, cveEstatus, tipoPlan,fechaIniacial,fechaFinal,idNivel1,perfil,nivel);
			filter.setUniqueOperation(UniqueOperation.count());
			Integer registros = ((BigDecimal) filterManejador.getUniqueResultBySqlFilter(filter)).intValue();
			return registros;
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error al consultar operaciones por criterio");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.CriteriosConsultaService#consultarUsuarioNavegador(java.lang.String)
	 */
	@Override
	public SqlUsuarioNavegaCriteriosConsulta consultarUsuarioNavegador(String usuario) throws FinanMadridException {
		log.debug("Consultando operaciones por criterio...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "idParametro = ? ", ParametrosBD.PSNL_NAVEGA.getId());
			UsuarioNavegaCriteriosConsultaSqlFilter filter = new UsuarioNavegaCriteriosConsultaSqlFilter(usuario, catParametros.getValor());
			filter.setUniqueOperation(UniqueOperation.single());
			SqlUsuarioNavegaCriteriosConsulta datoNavegador = (SqlUsuarioNavegaCriteriosConsulta) filterManejador.getUniqueResultBySqlFilter(filter);
			return datoNavegador;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error al ejecutar la consultarUsuarioNavegador");
		}
	}
	
	@Override
	public String obtieneOficinaUsuario(CatUsuarios user) {
		String idOficina = "";
		try{
			DatosPerNiveles datos = usuarioManejador.getDatosPerNivelByUsuario(user);
			if (datos.getCatNivel1().getCveNivel1() != null)
				idOficina =datos.getCatNivel1().getCveNivel1();
		}catch (Exception e) {
			// TODO: handle exception/
			//Si encuentra mas de un registro o no tiene datos pernivel devuelve vacio
		}
		return idOficina;
	}
	
	public void setFilterManejador(FilterService filterManejador) {
		this.filterManejador = filterManejador;
	}

	public void setUsuarioManejador(UsuarioService usuarioManejador) {
		this.usuarioManejador = usuarioManejador;
	}	
}