package finanmadrid.actions.autorizaciones.operadores;

import java.util.List;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMessage;
import org.fmm.logger.RegistroTiempos;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.hibernate.criterion.Order;

import finanmadrid.actions.autorizaciones.AutorizacionBaseAction;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.constantes.AperturaConstantes.NivelesVentas;
import finanmadrid.constantes.AutorizacionesConstantes.AutorizacionOperaciones;
import finanmadrid.dominio.autorizaciones.operadores.OperadorService;
import finanmadrid.dominio.comercial.EstructuraVentasService;
import finanmadrid.dominio.tarifas.FacultadesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;
import finanmadrid.forms.autorizaciones.operadores.EdicionOperadorForm;
import finanmadrid.persistencia.filters.operadores.OperadoresPosiblesHqlFilter;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.LimiteAutorizadoAnalista;
import finanmadrid.persistencia.pojo.RelOperadorOficinaAuxiliar;
import finanmadrid.persistencia.pojo.RelUsuarioNivel;
import finanmadrid.util.singleton.SingleCatParametros;
/**
 * @version 1.0.0 12-02-2010
 * @author amarroqu
 */
public class EdicionOperadorAction extends AutorizacionBaseAction {
	private static Log log = LogFactory.getLog(EdicionOperadorAction.class);
	
	public static final String FORWARD_EDICION_OPERADOR = "edicionOperador";
	private static final String facultadMuestraCombo = "AUTORIZA_EDICION_COMBO";
	private static final String facultadOperador = "AUTORIZA_EDICION_OPERA";

	private OperadorService operadorManejador;
	private FacultadesService facultadesManejador;
	private EstructuraVentasService estructuraVentasManejador; 
	
	
	
	@Override
	public void ejecutarOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		EdicionOperadorForm forma = (EdicionOperadorForm) autorizacionBaseForm;
		forma.setAction(FORWARD_EDICION_OPERADOR);
		forma.setForward(FORWARD_EDICION_OPERADOR);
		switch (AutorizacionOperaciones.getIdByDescription(forma.getOp())) {
		case GUARDAR:
			guardarAnalista(forma);
			break;
		case EDITAR:			
			prepararEdicion(forma);
			break;	
		 default:
				break;
		}
	}
	
	private void guardarAnalista(EdicionOperadorForm forma) throws FinanMadridException, ValidationException {
		log.info(forma.getUser().getUsuario()+": Guardando operador...");
		RegistroTiempos tiempo = new RegistroTiempos("AUTORIZACIONES_OPERADORES","GUARDAR");
		{
			operadorManejador.guardarOperador(forma.getIdAnalista(), forma.getIdPerfil(), forma.getIdOficina(), forma.getLimiteFisicas(), forma.getLimiteMorales());
			
			forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.guardardo","El analista"));
			forma.setForward(CatalogoOperadoresAction.FORWARD_CATALOGO_OPERADORES);
		}
		tiempo.imprimir();
		
	}
	
	/**
	 * Identifica si el operador a ser editado tiene una instancia en  LimiteAutorizadoAnalista, en caso contrario crea una nueva.
	 * 
	 * @param forma
	 * @throws FinanMadridException
	 */
	private void prepararEdicion(EdicionOperadorForm forma) throws FinanMadridException {
		log.info(forma.getUser().getUsuario()+": Consultando información de operador " + forma.getIdAnalista() + " para su edición...");
		try {						
			LimiteAutorizadoAnalista limiteAutorizadoAnalista = (LimiteAutorizadoAnalista) siafaManejador.findById( forma.getIdAnalista(), LimiteAutorizadoAnalista.class);
			if (limiteAutorizadoAnalista != null) {
				forma.setLimiteFisicas(limiteAutorizadoAnalista.getMonto());
				forma.setLimiteMorales(limiteAutorizadoAnalista.getMontoPersonasMorales());
			}
			
			DatosPerNiveles operador = (DatosPerNiveles) siafaManejador.findById(forma.getIdAnalista(), DatosPerNiveles.class);
			forma.setNombreAnalista(operador.getNombreCompletoN());
			
			RelUsuarioNivel relUsuarioNivel = (RelUsuarioNivel) siafaManejador.findUniqueByProperty("idDatosPerNivel", operador.getIdDatosPerNivel(), RelUsuarioNivel.class);
			//Si es del grupo de operadores (es decir tiene facultades)
//			if(facultadesManejador.validaFacultades(relUsuarioNivel.getCatUsuarios() , facultadOperador)){
//				List<BigDecimal> listaCvePerfil = facultadesManejador.devuelvePerfilesPorFacultad(relUsuarioNivel.getCatUsuarios() , facultadOperador);
//				if (!listaCvePerfil.isEmpty()) {
////					CatPerfiles perfil = new CatPerfiles();
//					String sVar = listaCvePerfil.get(0).toString();
////					perfil.setCvePerfil(new Long(sVar));
//					
//					CatPerfiles perfil = (CatPerfiles) siafaManejador.findById(new Long(sVar), CatPerfiles.class);
//					
//					forma.setPerfilDescripcion(perfil.getNombre());	
//				}
//			}
			
			Set<CatPerfiles> perfiles = usuarioManejador.consultarPerfiles(relUsuarioNivel.getCatUsuarios().getIdUsuario());
			for (CatPerfiles perfil : perfiles) {
				forma.setIdPerfil(perfil.getCvePerfil());
				forma.setPerfilDescripcion(perfil.getNombre());		
			}
			
			RelOperadorOficinaAuxiliar relOperadorOficinaAuxiliar = (RelOperadorOficinaAuxiliar) siafaManejador.findById( forma.getIdAnalista(), RelOperadorOficinaAuxiliar.class);
			if (relOperadorOficinaAuxiliar != null){
				DatosPerNiveles oficina = (DatosPerNiveles) siafaManejador.findById(relOperadorOficinaAuxiliar.getIdDatosPerNivelOficina(), DatosPerNiveles.class);
				forma.setIdOficina(oficina.getCatNivel1().getId().getIdNivel1());
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error al preparar la información del operador para su edición");
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	public void postOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {
		EdicionOperadorForm forma = (EdicionOperadorForm) autorizacionBaseForm;	

		try {
			RegistroTiempos tiempo = new RegistroTiempos("AUTORIZACIONES_OPERADORES","CONSULTAR");
			
			//determina si se muestra o no el combo
			forma.setFacultadHabilitada(facultadesManejador.validaFacultades(autorizacionBaseForm.getUser(), facultadMuestraCombo));
			
			//Si se va a generar un analista nuevo entonces reiniciamos la informacion y llenamos los combos
			if (forma.getIdAnalista() == null) {
				OperadoresPosiblesHqlFilter operadoresPosiblesHqlFilter =  new OperadoresPosiblesHqlFilter();
				forma.setPosiblesAnalistasList((List<DatosPerNiveles>) filterService.findByHqlFilter(operadoresPosiblesHqlFilter));
			}
			
//			forma.getPerfilesList().addAll((List<ClaveDescripcion>) catalogosService.getCatalogoComoClaveDescripcion(CatPerfiles.class,"cvePerfil","nombre", Order.asc("nombre"),true, "cvePerfil",
//																						  SingleCatParametros.getInstance().getPerfilCoordComercial(),
//																						  SingleCatParametros.getInstance().getPerfilAsesorFMM(),
//																						  SingleCatParametros.getInstance().getPerfilAsesorExt(),
//																						  SingleCatParametros.getInstance().getPerfilAnalista(),
//																						  SingleCatParametros.getInstance().getPerfilMesaControl()));
		
			forma.getPerfilesList().addAll((List<ClaveDescripcion>) catalogosService.getCatalogoComoClaveDescripcion(CatPerfiles.class,"cvePerfil","nombre", Order.asc("nombre"),true, "cvePerfil",
						ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_COORD_COMERCIAL),
						ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_ASESOR_FMM),
						ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_ASESOR_EXT),
						ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_ANALISTA_CREDITO),
						ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_MESA_CONTROL)
					  ));

			
			forma.setOficinasList(estructuraVentasManejador.consultarCatalogoNivel(NivelesVentas.OFICINA));
			tiempo.imprimir();
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error al preparar consulata de catalogos");
		}
		
		
	}

	public void setOperadorManejador(OperadorService operadorManejador) {
		this.operadorManejador = operadorManejador;
	}

	public void setFacultadesManejador(FacultadesService facultadesManejador) {
		this.facultadesManejador = facultadesManejador;
	}

	public void setEstructuraVentasManejador(EstructuraVentasService estructuraVentasManejador) {
		this.estructuraVentasManejador = estructuraVentasManejador;
	}

}
