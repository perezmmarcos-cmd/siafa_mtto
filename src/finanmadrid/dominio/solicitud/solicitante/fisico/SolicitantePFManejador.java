package finanmadrid.dominio.solicitud.solicitante.fisico;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.beanutils.PropertyUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.cliente.ClienteBean;
import finanmadrid.comun.dominio.Str;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.clientes.ClienteFisicoService;
import finanmadrid.dominio.domicilios.DomiciliosService;
import finanmadrid.dominio.solicitud.AccesorioService;
import finanmadrid.dominio.solicitud.ProspectoService;
import finanmadrid.dominio.telefonos.TelefonosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO;
import finanmadrid.persistencia.filters.solicitud.solicitantes.AccesoriosSolicitanteCriteriaFilter;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatEstadosCivil;
import finanmadrid.persistencia.pojo.CatEstudios;
import finanmadrid.persistencia.pojo.CatNacionalidades;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatSituacionVivienda;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatfTDocumentoMigratorio;
import finanmadrid.persistencia.pojo.FmatfTSoliciExtranjero;
import finanmadrid.persistencia.pojo.FmatfTTipoResidenciaExtran;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoId;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.RefBancarias;
import finanmadrid.persistencia.pojo.RefPersonales;
import finanmadrid.persistencia.pojo.SqlDomicilios;
import finanmadrid.persistencia.pojo.SqlTelefonos;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.cliente.SqlProspectosFisicos;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.util.FechaUtil;

/**
 * 
 * @author amarroqu
 *
 */
@SuppressWarnings("unchecked")
public class SolicitantePFManejador extends SiafaManejador implements SolicitantePFService {
	private static Log log = LogFactory.getLog(SolicitantePFManejador.class);
	
	private RefPersonalesService refPersonalesManejador;
	private ProspectoService prospectoManejador;
	private DomiciliosService domiciliosManejador;
	private TelefonosService telefonosManejador;
	private ClienteFisicoService clientesManejador;
	private FilterService filterService;
	private AccesorioService accesorioManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.fisicas.DatosGeneralesFisicasService#getFisicoByRfc(java.lang.String)
	 */
	@Override
	public Fisicas getFisicoByRfc(final String rfc) throws FinanMadridException {
		log.debug("Consultando persona fisica por su RFC");
		try {
			return (Fisicas) findUniqueByProperty("rfc", rfc, Fisicas.class);	
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al consultar persona fisica por su RFC");
		}
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.fisicas.DatosGeneralesFisicasService#getFisico(java.lang.Long, java.lang.Long, finanmadrid.constantes.AperturaConstantes.TipoAccesorio, finanmadrid.constantes.AperturaConstantes.Rol)
	 */
	@Override
	public Fisicas getFisico(final Long idProsOper, final Long idPersona,final TipoAccesorio tipoAccesorio, final Rol rol) throws FinanMadridException {
		log.debug("Consultando solcititante fisico");
		try {
			Prospecto prospecto = new Prospecto(idProsOper, idPersona,TipoPersona.FISICA.getId(), null, tipoAccesorio.getIdLong(), rol.getIdLong(), SiafaConstantes.ACTIVO);
			List<Prospecto> prospectos =  prospectoManejador.findByEntity(prospecto);
			Fisicas fisica=null;
			if (prospectos != null && prospectos.size() > 0) {
				fisica=(Fisicas) findById(prospectos.get(0).getId().getIdAccesorio(), Fisicas.class);
			}
			return fisica;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al consultar solicitante fisico");
		}
	}

	/*
	 *  (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.solicitante.fisico.SolicitantePFService#consultarTitular(java.lang.Long)
	 */
	@Override
	public ClienteBean consultarTitular(final Long idProsOper) throws FinanMadridException {
		log.debug("Consultando titular de solicitud "+idProsOper);
		try {
			ClienteBean clienteBean = null;
			List<Prospecto> prospectoLista = (List<Prospecto>) findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ?  and statusActivo = 'S' and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 4 ",idProsOper);
			if(!prospectoLista.isEmpty()) {
				for (Prospecto element : prospectoLista) {
					
					//VwClientesProspecto cliente = (VwClientesProspecto)findById(idProsOper, VwClientesProspecto.class);
					if (element != null){
						Fisicas fisica = (Fisicas) findById(element.getId().getIdPersona(), Fisicas.class);
						clienteBean = new ClienteBean();
						clienteBean.setTipoPersona(element.getId().getCatPersonas().getTipoPersona());
						PropertyUtils.copyProperties(clienteBean, fisica);
						clienteBean.setFechaNacimientoStr(FechaUtil.formateaFechas(clienteBean.getFechaNacimiento(), "dd/MM/yyyy"));
					}
				}
			}
			return clienteBean;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al consultar titular");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.solicitante.fisico.SolicitantePFService#consultarAval(java.lang.Long, java.lang.Long)
	 */
	@Override
	public ClienteBean consultarAval(final Long idProsOper, final Long idPersona) throws FinanMadridException {
		log.debug("Consultando titular de solicitud "+idProsOper);
		try {
			
			Fisicas fisica = (Fisicas) findById(idPersona, Fisicas.class);
			ClienteBean clienteBean = new ClienteBean();
			clienteBean.setTipoPersona(TipoPersona.FISICA.getId());
			PropertyUtils.copyProperties(clienteBean, fisica);
			clienteBean.setFechaNacimientoStr(FechaUtil.formateaFechas(clienteBean.getFechaNacimiento(), "dd/MM/yyyy"));
			return clienteBean;
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar aval");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.fisicas.DatosGeneralesFisicasService#consultarProspectosFisico(finanmadrid.persistencia.pojo.ProspectoOperaciones, java.lang.Long, java.lang.Long)
	 */
	@Override
	public ProspectosFisicos consultarProspectosFisico(final ProspectoOperaciones prospectoOperacion, final Long idPersona, final Long idRol) throws FinanMadridException {
		log.debug("Consultando telefono");
		try {
			Prospecto prospecto = new Prospecto(prospectoOperacion, idPersona, TipoPersona.FISICA.getId(), null, TipoAccesorio.PROSPECTO_FISICO.getIdLong(), idRol, AperturaConstantes.ACTIVO);
			prospecto = (Prospecto) prospectoManejador.findUniqueByEntity(prospecto);
			return (ProspectosFisicos) findById(prospecto.getId().getIdAccesorio(), ProspectosFisicos.class);
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al sonsultar los datos del prospecto fisico. IdPersona: "+idPersona+" idProsOper: " + prospectoOperacion.getIdProsOper());
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.fisicas.DatosGeneralesFisicasService#consultarRefBancarias(finanmadrid.persistencia.pojo.ProspectoOperaciones, java.lang.Long, finanmadrid.constantes.SiafaConstantes.TipoPersona, finanmadrid.constantes.AperturaConstantes.Rol)
	 */
	@Override
	public List<RefBancarias> consultarRefBancarias(final ProspectoOperaciones prospectoOperaciones, final Long idPersona, final TipoPersona tipoPersona, final Rol rol) throws FinanMadridException {
		log.debug("Consultando Referencias bancarias de operación " + prospectoOperaciones.getIdProsOper() + " persona " +tipoPersona.name()+ " "+ idPersona);
		try {
			List<RefBancarias> refBancarias = new ArrayList<RefBancarias>();	
			Prospecto prospecto = ProspectoExtDAO.construirProspecto(prospectoOperaciones, idPersona, tipoPersona.getId(), null, TipoAccesorio.REFERENCIAS_BANCARIAS.getIdLong(), rol.getIdLong(), SiafaConstantes.ACTIVO);
			List<Prospecto> prospectos= prospectoManejador.findByEntity(prospecto);
			for(Prospecto a:prospectos) {
				refBancarias.add((RefBancarias) findById(a.getId().getIdAccesorio(),RefBancarias.class));
			}
			return refBancarias;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al consultar las referencias bancarias de la solicitud: " + prospectoOperaciones.getIdProsOper());
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.solicitante.fisico.SolicitantePFService#guardarSolicitantePF(java.lang.Long, finanmadrid.constantes.AperturaConstantes.Rol, finanmadrid.beans.cliente.ClienteBean, finanmadrid.persistencia.pojo.cliente.SqlProspectosFisicos, finanmadrid.persistencia.pojo.SqlDomicilios, finanmadrid.persistencia.pojo.SqlDomicilios, finanmadrid.persistencia.pojo.SqlTelefonos, finanmadrid.persistencia.pojo.SqlTelefonos, finanmadrid.persistencia.pojo.SqlTelefonos)
	 */
	@Override
	public Long guardarSolicitantePF(
			
			Long Anios_residencia,
			Date Fecha_vencimi_forma_mig, 
			Date Fecha_vencimi_pasap,
			Long Id_documento_migratorio, 
			Long Id_tipo_residencia,
			String Numero_docum_migratorio, 
			String Num_ident_fiscal,
			String Num_pasaporte, 
			Long IdProsOper, 
			Long Pais_que_asigna,
			String Residencia_en_pais,
			String EstadoExtranjero,
			
			final Long idProsOper, Rol rol,ClienteBean clienteBean, SqlProspectosFisicos prospectoFisicoVO
			, SqlDomicilios domicilioVO, SqlDomicilios domicilioAntVO, SqlTelefonos telefonoCasaVO, SqlTelefonos telefonoOtroVO
			, SqlTelefonos telefonoFaxVO
			, Long idUsuario
			,String isActividadEmpresarial
			, Long claveBanxico
	) throws ValidationException, FinanMadridException {		
		log.debug("Guardando solicitante personas fisicas");
		try {
			
			ClienteBean clienteAnterior = null;
			String activo = SiafaConstantes.ACTIVO;
			switch(rol) {
			case AVAL:
				activo = SiafaConstantes.NO_ACTIVO;
				if (clienteBean.getIdPersona() != null) {
					clienteAnterior = consultarAval(idProsOper, clienteBean.getIdPersona());
				} 
				break;
			case TITULAR:
				clienteAnterior = consultarTitular(idProsOper);
				break;
			}
			
			ClienteBean cliente = clientesManejador.consultarCliente(clienteBean.getRfc(), TipoPersona.FISICA);
			
			
			CatParametros catParametrosPersonaFisica = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_RFC_PERSONA_FISICA_ACTUALIZA);
			if("ACTIVO".equals(catParametrosPersonaFisica.getValor())){
				if (cliente == null) {
					cliente = clientesManejador.guardarClienteFisico(clienteBean.getRfc(), clienteBean.getFechaNacimientoStr(), clienteBean.getNombre(), clienteBean.getPaterno(),clienteBean.getMaterno(),isActividadEmpresarial, claveBanxico);
				}else {
					clientesManejador.actualizarClienteFisicoProspecto(clienteBean);

				}
			}else {
				if (cliente == null) {
					cliente = clientesManejador.guardarClienteFisico(clienteBean.getRfc(), clienteBean.getFechaNacimientoStr(), clienteBean.getNombre(), clienteBean.getPaterno(),clienteBean.getMaterno(),isActividadEmpresarial, claveBanxico);
				}
			}
			
			TipoPersona tipoPersona = TipoPersona.getTipoPersonaById(clienteBean.getTipoPersona()); 
			
			if (idProsOper != null && clienteAnterior != null && clienteAnterior.getIdPersona() != null && !clienteAnterior.getIdPersona().equals(cliente.getIdPersona())) {
				guardarTraspasoAccesoriosEntreClientes(idProsOper, tipoPersona, cliente.getIdPersona(), clienteAnterior.getIdPersona(), rol);
			}
			
			if(prospectoFisicoVO.getCveGradoEstudios() == null) {
				prospectoFisicoVO.setCveGradoEstudios(6L);
			}
			
			if(prospectoFisicoVO.getCveVivienda() == null) {
				prospectoFisicoVO.setCveVivienda(5L);
			}
			
			ProspectosFisicos prospectoFisico = guardarProspectoFisico(prospectoFisicoVO);
			accesorioManejador.guardarAccesorio(idProsOper, cliente.getIdPersona(), tipoPersona, rol, TipoAccesorio.PROSPECTO_FISICO, prospectoFisico.getIdProsFisico(),activo);

			if (Rol.AVAL.equals(rol)) {
				RefPersonales refPersonales = refPersonalesManejador.guardarParentesco(idProsOper, cliente.getIdPersona(), clienteBean.getCveParentesco());
				accesorioManejador.guardarAccesorio(idProsOper, cliente.getIdPersona(), tipoPersona, rol, TipoAccesorio.REFERENCIA_PERSONAL, refPersonales.getIdRefPersonales());
			}
			
			Domicilios domicilio = domiciliosManejador.guardarDomicilio(domicilioVO);
			accesorioManejador.guardarAccesorio(idProsOper, cliente.getIdPersona(), tipoPersona, rol, TipoAccesorio.DOMICILIO, domicilio.getIdDomicilio());
			
			Domicilios domicilioAnterior = domiciliosManejador.guardarDomicilio(domicilioAntVO);
			if (domicilioAnterior != null){
				if (domicilio.getAniosResidencia() > 1) {
					accesorioManejador.eliminarAccesorio(idProsOper, cliente.getIdPersona(), tipoPersona, rol, TipoAccesorio.DOMICILIO, domicilioAnterior.getIdDomicilio());
					domiciliosManejador.eliminarDomicilio(domicilioAntVO.getIdDomicilio());
				} else {
					accesorioManejador.guardarAccesorio(idProsOper, cliente.getIdPersona(), tipoPersona, rol, TipoAccesorio.DOMICILIO, domicilioAnterior.getIdDomicilio(),SiafaConstantes.NO_ACTIVO);
				}
			}

			Telefonos telefonoCasa = telefonosManejador.guardarTelefono(telefonoCasaVO);
			accesorioManejador.guardarAccesorio(idProsOper, cliente.getIdPersona(), tipoPersona, rol, TipoAccesorio.TELEFONO, telefonoCasa.getIdTelefono());
			
			Telefonos telefonoOtro = telefonosManejador.guardarTelefono(telefonoOtroVO);
			if (telefonoOtro != null) {
				accesorioManejador.guardarAccesorio(idProsOper, cliente.getIdPersona(), tipoPersona, rol, TipoAccesorio.TELEFONO, telefonoOtro.getIdTelefono());
			} else if (telefonoOtroVO.getIdTelefono() != null && Str.esVacio(telefonoOtroVO.getLada()) && Str.esVacio(telefonoOtroVO.getTelefono())) {
				accesorioManejador.eliminarAccesorio(idProsOper, cliente.getIdPersona(), tipoPersona,  rol, TipoAccesorio.TELEFONO, telefonoOtroVO.getIdTelefono());
				telefonosManejador.eliminarTelefono(telefonoOtroVO.getIdTelefono());
			}
			
			Telefonos telefonoFax = telefonosManejador.guardarTelefono(telefonoFaxVO);
			if (telefonoFax != null) {
				accesorioManejador.guardarAccesorio(idProsOper, cliente.getIdPersona(), tipoPersona, rol, TipoAccesorio.TELEFONO, telefonoFax.getIdTelefono());
			} else if (telefonoFaxVO.getIdTelefono() != null && Str.esVacio(telefonoFaxVO.getLada()) && Str.esVacio(telefonoFaxVO.getTelefono())) {
				accesorioManejador.eliminarAccesorio(idProsOper, cliente.getIdPersona(), tipoPersona,  rol, TipoAccesorio.TELEFONO, telefonoFaxVO.getIdTelefono());
				telefonosManejador.eliminarTelefono(telefonoFaxVO.getIdTelefono());
			}
			
			
			if(!new Long(33L).equals(prospectoFisicoVO.getCveLugNacimiento())){
				FmatfTSoliciExtranjero fmatf=(FmatfTSoliciExtranjero) findUniqueByProperties(FmatfTSoliciExtranjero.class, "prospectoOperaciones.idProsOper = ? and fisicas.idPersona = ? and tipo_pep = ? ", idProsOper, cliente.getIdPersona(),"TITULAR");
				if(fmatf != null){
					eliminar(fmatf);
				}
			}else{
				
				FmatfTSoliciExtranjero fmatf=(FmatfTSoliciExtranjero) findUniqueByProperties(FmatfTSoliciExtranjero.class, "prospectoOperaciones.idProsOper = ? and fisicas.idPersona = ? and tipo_pep = ? ", idProsOper, cliente.getIdPersona(),"TITULAR");
				if(fmatf != null){
					
					fmatf.setAniosResidencia(Anios_residencia);
					fmatf.setFechaVencimiFormaMig(Fecha_vencimi_forma_mig);
					fmatf.setFechaVencimiPasap(Fecha_vencimi_pasap);
					fmatf.setFmatfTDocumentoMigratorio(new FmatfTDocumentoMigratorio(Id_documento_migratorio));
					fmatf.setFmatfTTipoResidenciaExtran(new FmatfTTipoResidenciaExtran());
					fmatf.getFmatfTTipoResidenciaExtran().setIdTipoResidencia(Id_tipo_residencia);
					fmatf.setNumeroDocumMigratorio(Numero_docum_migratorio);
					fmatf.setNumIdentFiscal(Num_ident_fiscal);
					fmatf.setNumPasaporte(Num_pasaporte);
					fmatf.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
					fmatf.setPaisQueAsigna(new CatNacionalidades(Pais_que_asigna));
					fmatf.setResidenciaEnPais(Residencia_en_pais);	
					fmatf.setEstadoExtranjero(EstadoExtranjero);
					fmatf.setFisicas(new Fisicas((clienteBean.getIdPersona()==null?cliente.getIdPersona():clienteBean.getIdPersona())));
					fmatf.setTipo_pep("TITULAR");
					guardar(fmatf);
				}else{
					FmatfTSoliciExtranjero fmatfTSoliciExtranjero = new FmatfTSoliciExtranjero();
				
					if(Anios_residencia != null && Fecha_vencimi_pasap !=null && Id_documento_migratorio != null &&
							Id_tipo_residencia != null && Numero_docum_migratorio != null){

						fmatfTSoliciExtranjero.setAniosResidencia(Anios_residencia);
						fmatfTSoliciExtranjero.setFechaVencimiFormaMig(Fecha_vencimi_forma_mig);
						fmatfTSoliciExtranjero.setFechaVencimiPasap(Fecha_vencimi_pasap);
						fmatfTSoliciExtranjero.setFmatfTDocumentoMigratorio(new FmatfTDocumentoMigratorio(Id_documento_migratorio));
						fmatfTSoliciExtranjero.setFmatfTTipoResidenciaExtran(new FmatfTTipoResidenciaExtran());
						fmatfTSoliciExtranjero.getFmatfTTipoResidenciaExtran().setIdTipoResidencia(Id_tipo_residencia);
						fmatfTSoliciExtranjero.setNumeroDocumMigratorio(Numero_docum_migratorio);
						fmatfTSoliciExtranjero.setNumIdentFiscal(Num_ident_fiscal);
						fmatfTSoliciExtranjero.setNumPasaporte(Num_pasaporte);
						fmatfTSoliciExtranjero.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
						fmatfTSoliciExtranjero.setPaisQueAsigna(new CatNacionalidades(Pais_que_asigna));
						fmatfTSoliciExtranjero.setResidenciaEnPais(Residencia_en_pais);	
						fmatfTSoliciExtranjero.setEstadoExtranjero(EstadoExtranjero);
						fmatfTSoliciExtranjero.setFisicas(new Fisicas(cliente.getIdPersona()));
						fmatfTSoliciExtranjero.setTipo_pep("TITULAR");
						guardar(fmatfTSoliciExtranjero);
					}
				}
				
			}
				
			
			
			 return cliente.getIdPersona();
		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al guardar solicitante persona fisica"); 
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.solicitante.fisico.SolicitantePFService#guardarTraspasoAccesoriosEntreClientes(java.lang.Long, finanmadrid.constantes.SiafaConstantes.TipoPersona, java.lang.Long, java.lang.Long, finanmadrid.constantes.AperturaConstantes.Rol)
	 */
	@Override
	public void guardarTraspasoAccesoriosEntreClientes(Long idProsOper, TipoPersona tipoPersona, Long idPersona, Long idPersonaAnterior, Rol rol) throws FinanMadridException {
		log.debug("Traspasando accesorios entres titular anterior y nuevo... ");
		try {
			AccesoriosSolicitanteCriteriaFilter filter = new AccesoriosSolicitanteCriteriaFilter(idProsOper, idPersonaAnterior, tipoPersona, rol);
			List<Prospecto> accesoriosList = (List<Prospecto>) filterService.findByCriteriaFilter(filter);
			for (Prospecto prospectoAnterior : accesoriosList) {
				
				ProspectoId prospectoId = new ProspectoId(idProsOper, idPersona, prospectoAnterior.getId().getCatPersonas().getTipoPersona(), prospectoAnterior.getId().getIdAccesorio(), prospectoAnterior.getId().getCatAccesorios().getTipoAccesorio(), prospectoAnterior.getId().getCatRoles().getIdRol());
				Prospecto prospectoNuevo = new Prospecto(prospectoId,prospectoAnterior.getStatusActivo());
				
				eliminar(prospectoAnterior);
				guardar(prospectoNuevo);
			}
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al traspasar accesorios entre titular anterior y nuevo");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.solicitante.fisico.SolicitantePFService#guardarProspectoFisico(SqlProspectosFisicos)
	 */
	@Override
	public ProspectosFisicos guardarProspectoFisico(SqlProspectosFisicos prospectoFisicoVO) throws FinanMadridException {
		log.debug("Guardando prospecto físico...");
		try {
			ProspectosFisicos prospectoFisico = null;
			if (prospectoFisicoVO.getCveLugNacimiento() != null && prospectoFisicoVO.getCveGradoEstudios() != null && prospectoFisicoVO.getCveVivienda() != null && prospectoFisicoVO.getDependientes() != null) {
				prospectoFisico = new ProspectosFisicos();

				if (prospectoFisicoVO.getIdProsFisico() != null) {
					prospectoFisico = (ProspectosFisicos) findById(prospectoFisicoVO.getIdProsFisico(), ProspectosFisicos.class);
				}

				prospectoFisico.setCargoPublico(prospectoFisicoVO.getCargoPublico());
				prospectoFisico.setCorreo(prospectoFisicoVO.getCorreo());
				prospectoFisico.setCurp(prospectoFisicoVO.getCurp());
				prospectoFisico.setDependientes(prospectoFisicoVO.getDependientes());
		
				prospectoFisico.setSexo(prospectoFisicoVO.getSexo());
				
				prospectoFisico.setCatEstadosCivil(new CatEstadosCivil(prospectoFisicoVO.getCveEdoCivil()));
				prospectoFisico.setCatEstudios(new CatEstudios(prospectoFisicoVO.getCveGradoEstudios()));
				prospectoFisico.setCatEstados(new CatEstados(prospectoFisicoVO.getCveLugNacimiento()));
				prospectoFisico.setCatNacionalidades(new CatNacionalidades(prospectoFisicoVO.getCveNacionalidad()));
				prospectoFisico.setCatSituacionVivienda(new CatSituacionVivienda(prospectoFisicoVO.getCveVivienda()));
				
				guardar(prospectoFisico);
			}
			return prospectoFisico;
		} catch (Exception e) {	
			throw new FinanMadridException(e,"error.general","Error al guardar prospecto fisico");
		}
	}
	
	public void setRefPersonalesManejador(RefPersonalesService refPersonalesManejador) {
		this.refPersonalesManejador = refPersonalesManejador;
	}

	public void setProspectoManejador(ProspectoService prospectoManejador) {
		this.prospectoManejador = prospectoManejador;
	}

	public void setDomiciliosManejador(DomiciliosService domiciliosManejador) {
		this.domiciliosManejador = domiciliosManejador;
	}

	public void setTelefonosManejador(TelefonosService telefonosManejador) {
		this.telefonosManejador = telefonosManejador;
	}

	public void setClientesManejador(ClienteFisicoService clientesManejador) {
		this.clientesManejador = clientesManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setAccesorioManejador(AccesorioService accesorioManejador) {
		this.accesorioManejador = accesorioManejador;
	}
	
}
