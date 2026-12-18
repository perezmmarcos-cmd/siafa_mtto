package finanmadrid.dominio.catalogos.tarifas;

import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.AperturaConstantes.EstatusTarifa;
import finanmadrid.constantes.AperturaConstantes.TipoPolizaCotizador;
import finanmadrid.constantes.AperturaConstantes.TipoPolizaTarifa;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.login.UsuarioService;
import finanmadrid.dominio.tarifas.Facultades;
import finanmadrid.dominio.tarifas.FacultadesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatTiposRamo;
import finanmadrid.persistencia.pojo.CatUsoVehiculo;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.FmatfTCatClienteEmpleado;
import finanmadrid.persistencia.pojo.FmatfTRelCarenciaTarifa;
import finanmadrid.persistencia.pojo.FmatfTRelCarenciaTarifaId;
import finanmadrid.persistencia.pojo.PlazosMaximos;
import finanmadrid.persistencia.pojo.seguros.FmatFtCatTipoPolizaTarifa;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatTipoPoliza;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;
import finanmadrid.persistencia.pojo.tarifas.CatTasas;
import finanmadrid.persistencia.pojo.tarifas.CatTipoAutoTarifa;
import finanmadrid.persistencia.pojo.tarifas.CatTipoPersonaTarifa;
import finanmadrid.persistencia.pojo.tarifas.CondicionesTarifa;
import finanmadrid.persistencia.pojo.tarifas.FmatfTCatCarenciaPlazo;
import finanmadrid.persistencia.pojo.tarifas.FmatfTCatEstatusTarifa;
import finanmadrid.persistencia.pojo.tarifas.FmatfTRelTarifaUsoRamo;
import finanmadrid.persistencia.pojo.tarifas.FmatfTRelTarifaUsoRamoId;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaCanal;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaVariante;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaVarianteId;
import finanmadrid.persistencia.pojo.tarifas.VwTarifas;
import hildebrando.framework.util.FechaUtil;
/**
 * 
 * @author AMARROQUIN
 * @since 20170912
 */
@SuppressWarnings("unchecked")
public class TarifasManejador extends SiafaManejador implements TarifasService {
	private static final Log log = LogFactory.getLog(TarifasManejador.class);	
	
	private FacultadesService facultadesManejador;
	private UsuarioService usuarioManejador;
	private ConsultasTarifasService consultasTarifasManejador;
	
	
	public void guardarVigencia(Long cveTarifa, Date fechaVigencia) throws FinanMadridException, ValidationException {
		log.debug("Actualizando fecha de vigencia...");
		try {
						
			if (cveTarifa == null){
				throw new ValidationException("error.validacion","Se requiere del id de la Tarfia para modificar su vigencia");
			}
			
			CatTarifas tarifa = (CatTarifas) findById(cveTarifa, CatTarifas.class);
			
			if (tarifa == null){
				throw new ValidationException("error.validacion","Tarfia con clave "+cveTarifa+"no Existe");
			}
			
			
			if (!FechaUtil.anterior(new Date(), fechaVigencia)) {
				throw new ValidationException("error.validacion","La nueva vigencia no debe ser anterior a "+ FechaUtil.formateaFechas(FechaUtil.sumarDias(new Date(), 1), "dd/MM/yyyy"));
			}
			
			tarifa.setFmatfTCatEstatusTarifa(new FmatfTCatEstatusTarifa(EstatusTarifa.PENDIENTE.getId()));
			tarifa.setFechaFinVigencia(fechaVigencia);
			guardar(tarifa);
		
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al actualizar fecha de vigencia");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.tarifas.TarifasService#ejecutarProcesoTarifasVencidas()
	 */
	@Override
	public void ejecutarProcesoTarifasVencidas() throws FinanMadridException {
		log.debug("Ejecutando proceso de tarifas vencidas...");
		try {
			
			List<CatTarifas> tarifasList = consultasTarifasManejador.consultarVencidas();
			
			for (CatTarifas catTarifas : tarifasList) {
				catTarifas.setFmatfTCatEstatusTarifa(new FmatfTCatEstatusTarifa(EstatusTarifa.VENCIDA.getId()));
				guardar(catTarifas);
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al ejecutar proceso de tarifas vencidas");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.tarifas.TarifasService#guardarCanales(java.lang.Long, java.lang.Long[])
	 */
	@Override
	public void guardarCanales(final Long cveTarifa, final Long... cveCanales) throws FinanMadridException {
		log.debug("Guardardando relacion entrea canal y tarifas...");
		try {
			
			eliminar(RelTarifaCanal.class, "id.catTarifas.cveTarifa = ? ", cveTarifa);
			if (cveCanales != null) {
				for (Long cveCanal : cveCanales) {
					RelTarifaCanal  rel = new RelTarifaCanal(cveTarifa, cveCanal);
					guardar(rel);
				}
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al guardar relacion entrea canal y tarifas");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.tarifas.TarifasService#guardarTarifa(java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Long, java.util.Date, java.util.Date, java.lang.Long, java.lang.String, java.lang.Long, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Long, java.lang.Long, java.lang.Double, java.lang.Double)
	 */
	@Override
	public CatTarifas guardarTarifa(final Long cveTarifa, final Long idVariante, final Long antiguedad, final Long idTipoAutoTarifa, final Long idTipoPersonaTarifa, final Date fechaInicioVigencia, final Date fechaFinVigencia,
			final Long idClienteEmpleado, final String nombre, final Long cveRamo, final Long cveUsoVehiculo, final Long comboPlazoCarencia, final Long[] tipoPoliza) throws FinanMadridException, ValidationException {
		
		log.debug("Guardardando tarifa...");
		try {

			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.SWITCH_ANUAL_NIVELADO);
			if("ACTIVO".equals(catParametros.getValor())) {
				if (tipoPoliza == null) {
					throw new ValidationException("error.validacion", "Tipo de Poliza es obligatorio");
				}				
			}
			
			CatTarifas tarifa = new CatTarifas();
			
			if (cveTarifa != null) {
				VwTarifas  tarifaForma = new VwTarifas(cveTarifa, idVariante, nombre,
														fechaInicioVigencia,fechaFinVigencia, antiguedad,
														idTipoAutoTarifa, "",idTipoPersonaTarifa, 
														"","", idClienteEmpleado);     
				validarTarifa(cveTarifa, tarifaForma);
				tarifa = (CatTarifas) findById(cveTarifa, CatTarifas.class);
			} 
			
			tarifa.setCatTipoAutoTarifa(new CatTipoAutoTarifa(idTipoAutoTarifa));
			tarifa.setAntiguedad(antiguedad);
			tarifa.setFechaInicioVigencia(fechaInicioVigencia);
			tarifa.setFechaFinVigencia(fechaFinVigencia);
			tarifa.setCatTipoPersonaTarifa(new CatTipoPersonaTarifa(idTipoPersonaTarifa));
			tarifa.setFmatfTCatClienteEmpleado(new FmatfTCatClienteEmpleado(idClienteEmpleado));
			tarifa.setNombre(nombre);
			
			EstatusTarifa estatus = obtenerEstatus(fechaFinVigencia);
			tarifa.setFmatfTCatEstatusTarifa(new FmatfTCatEstatusTarifa(estatus.getId()));
				 
			if(tipoPoliza != null) {
				Long posicionCero = 0L;
				Long posicionUno = 0L;
				Long posicionDos = 0L;

				 tarifa.setFmatFtCatTipoPolizaTarifa(new FmatFtCatTipoPolizaTarifa());
				 if(tipoPoliza.length == 1) {
					 
					 if(TipoPolizaCotizador.ANUAL.getId().equals(tipoPoliza[0])) {
						 tarifa.getFmatFtCatTipoPolizaTarifa().setTipoPolizaTarifa(TipoPolizaCotizador.ANUAL.getId());
					 }else if(TipoPolizaCotizador.MULTIANUAL.getId().equals(tipoPoliza[0])) {
						 tarifa.getFmatFtCatTipoPolizaTarifa().setTipoPolizaTarifa(TipoPolizaCotizador.MULTIANUAL.getId());
					 }else if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(tipoPoliza[0])) {
						 tarifa.getFmatFtCatTipoPolizaTarifa().setTipoPolizaTarifa(TipoPolizaCotizador.ANUAL_NIVELADO.getId());
					 }
				 }else if(tipoPoliza.length == 2) {
					 
					 posicionCero = tipoPoliza[0];
					 posicionUno = tipoPoliza[1];
					 
					 if(TipoPolizaCotizador.ANUAL.getId().equals(posicionCero) && TipoPolizaCotizador.MULTIANUAL.getId().equals(posicionUno)) {
						 tarifa.getFmatFtCatTipoPolizaTarifa().setTipoPolizaTarifa(TipoPolizaTarifa.ANUAL_MULTIANUAL.getClave());
					 }else if(TipoPolizaCotizador.ANUAL.getId().equals(posicionCero) && TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(posicionUno)) {
						 tarifa.getFmatFtCatTipoPolizaTarifa().setTipoPolizaTarifa(TipoPolizaTarifa.ANUAL_NIVELADO.getClave());
					 }else if(TipoPolizaCotizador.MULTIANUAL.getId().equals(posicionCero) && TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(posicionUno)) {
						 tarifa.getFmatFtCatTipoPolizaTarifa().setTipoPolizaTarifa(TipoPolizaTarifa.MULTIANUAL_NIVELADO.getClave());
					 }
				 }else if(tipoPoliza.length == 3) {
					 
					 posicionCero = tipoPoliza[0];
					 posicionUno = tipoPoliza[1];
					 posicionDos = tipoPoliza[2];
					 
					 if(TipoPolizaCotizador.ANUAL.getId().equals(posicionCero) && TipoPolizaCotizador.MULTIANUAL.getId().equals(posicionUno) && TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(posicionDos) ) {
						 tarifa.getFmatFtCatTipoPolizaTarifa().setTipoPolizaTarifa(TipoPolizaTarifa.ANUAL_MULTIANUAL_NIVELADO.getClave());
					 }
				 }
			}
			guardar(tarifa);
			
			
			if (idVariante == null) {
				throw new ValidationException("error.validacion", "Tipo de plan es un elemento obligatorio");
			}
			
			
			RelTarifaVariante relTarifaVariante = (RelTarifaVariante) findById( new RelTarifaVarianteId(tarifa.getCveTarifa(), idVariante), RelTarifaVariante.class);
			
			if (relTarifaVariante == null) {
				
				List<RelTarifaVariante> relTarifaVarianteList = (List<RelTarifaVariante>) findByProperty("id.cveTarifa", tarifa.getCveTarifa(), RelTarifaVariante.class);
				
				for (RelTarifaVariante rel : relTarifaVarianteList) {
					eliminar(rel);
				}
				
				relTarifaVariante = new RelTarifaVariante(tarifa.getCveTarifa(), idVariante);
				guardar(relTarifaVariante);
			}
			
			//TODO Insertar en nueva tabla la relación TARIFA - USO - RAMO
			FmatfTRelTarifaUsoRamo relTarifaUsoRamo = new FmatfTRelTarifaUsoRamo();
			FmatfTRelTarifaUsoRamoId relTarifaUsoRamoId = new FmatfTRelTarifaUsoRamoId(tarifa, new CatTiposRamo(cveRamo, null), new CatUsoVehiculo(cveUsoVehiculo, null));
			relTarifaUsoRamo.setId(relTarifaUsoRamoId);
			guardar(relTarifaUsoRamo);			
			
			return tarifa;
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al guardar tarifa");
		}
	}
	
	@Override
	public void guardarPlazoCarencia(final Long cveTarifa, final Long idVariante, final Long comboPlazoCarencia) throws FinanMadridException, ValidationException {
		log.debug("Guardando guardarPlazoCarencia...");
		try {
			if(SiafaConstantes.TRES_LONG.equals(idVariante)){
				if(comboPlazoCarencia != null){
						List<FmatfTRelCarenciaTarifa> consultalist = (List<FmatfTRelCarenciaTarifa>) findByProperties(FmatfTRelCarenciaTarifa.class, "id.catTarifas.cveTarifa = ? ",cveTarifa);
						if(!consultalist.isEmpty()){
							for (FmatfTRelCarenciaTarifa element : consultalist) {
								element.setId(new FmatfTRelCarenciaTarifaId(new CatTarifas(cveTarifa), new FmatfTCatCarenciaPlazo(comboPlazoCarencia)));
							}
						}else{
							FmatfTRelCarenciaTarifa fmatfTRelCarenciaTarifa = new FmatfTRelCarenciaTarifa();
							fmatfTRelCarenciaTarifa.setId(new FmatfTRelCarenciaTarifaId(new CatTarifas(cveTarifa), new FmatfTCatCarenciaPlazo(comboPlazoCarencia)));
							guardar(fmatfTRelCarenciaTarifa);	
						}		
				}
			}else if(SiafaConstantes.CERO_LONG.equals(idVariante) || SiafaConstantes.UNO_LONG.equals(idVariante) || SiafaConstantes.DOS_LONG.equals(idVariante)|| SiafaConstantes.CUATRO_LONG.equals(idVariante)){
				List<FmatfTRelCarenciaTarifa> consultalist = (List<FmatfTRelCarenciaTarifa>) findByProperties(FmatfTRelCarenciaTarifa.class, "id.catTarifas.cveTarifa = ? ",cveTarifa);
				if(!consultalist.isEmpty()){
					for (FmatfTRelCarenciaTarifa element : consultalist) {
						eliminar(element);	
					}
					
				}
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al guardarPlazoCarencia");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.tarifas.TarifasService#guardarTarifa(java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double)
	 */
	@Override
	public CondicionesTarifa guardarCondicion(final Long idCondicion, final Long cveTarifa, final Long plazoInicial, final Long plazoFinal, final Long cveTasa, final Double comisionApertura, final Double comisionPrescriptor, final Double comisionUDI, final Double enganche, final Double sobreTasa, final Double tasaBase) throws FinanMadridException, ValidationException {
		
		log.debug("Guardardando condicion tarifa...");
		try {
			
			CondicionesTarifa condiciones = new CondicionesTarifa(); 

			if (idCondicion != null) {
				validarCondicion(idCondicion);
				validarPlazos(idCondicion,cveTarifa, plazoInicial,plazoFinal);
				condiciones = (CondicionesTarifa) findById(idCondicion, CondicionesTarifa.class);
			} else {
				validarCondicionPlazo(plazoInicial);
				validarCondicionPlazo(plazoFinal);
			}
			
			condiciones.setCatTarifas(new CatTarifas(cveTarifa));
			condiciones.setCatTasas(new CatTasas(2L));
			
			
			if (comisionApertura > 5) {
				throw new ValidationException("error.validacion", "La comisión por apertura NO debe ser mayor a 5");
			}
			
			if (comisionPrescriptor > 7) {
				throw new ValidationException("error.validacion", "La comisión del prescriptor NO debe ser mayor a 7");
			}
			
			if (comisionUDI > 7) {
				throw new ValidationException("error.validacion", "La UDI NO debe ser mayor a 7");
			}
			
			if (tasaBase > 35) {
				throw new ValidationException("error.validacion", "La tasa de interes base NO debe ser mayor a 35");
			}
			
			if (enganche > 99) {
				throw new ValidationException("error.validacion", "El enganche NO debe ser mayor a 99");
			}
			
			
			condiciones.setComisionApertura(comisionApertura);
			condiciones.setComisionPrescriptor(comisionPrescriptor);
			condiciones.setComisionUDI(comisionUDI);
			condiciones.setEnganche(enganche);
			condiciones.setPlazoInicial(plazoInicial);
			condiciones.setPlazoFinal(plazoFinal);
			condiciones.setSobreTasa(0.0);
			condiciones.setTasaBase(tasaBase);
			
			guardar(condiciones);
			
			return condiciones;
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al guardar condicion tarifa");
		}
	}

	
	/**
	 * 
	 * @param idCondicion
	 * @param cveTarifa
	 * @param plazo
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	private void validarCondicionPlazo(final Long plazo) throws FinanMadridException, ValidationException {
		log.debug("Validando condicion tarifa rango de plazos...");
		try {
			
			if (plazo <= 0) {
				throw new ValidationException("error.validacion", "El plazo final debe ser mayor a cero");
			}
			
			if (plazo > 72) {
				throw new ValidationException("error.validacion", "El plazo incial NO debe ser mayor a 60");
			}
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al validar tarifa");
		}
	}
	
	private void validarPlazos(final Long plazoInicial, final Long plazoFinal) throws FinanMadridException, ValidationException {
		log.debug("Validando condicion plazos...");
		try {
			
			if (plazoInicial > plazoFinal) {
				throw new ValidationException("error.validacion", "El plazo incial no puede ser mayor al final");
			}
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al validar condicion tarifa plazos");
		}
	}
	/**
	 * 
	 * @param plazoInicial
	 * @param plazoFinal
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	private void validarPlazos(final Long idCondicion, final Long cveTarifa, final Long plazoInicial, final Long plazoFinal) throws FinanMadridException, ValidationException {
		log.debug("Validando condicion plazos...");
		try {
			
			validarPlazos(plazoInicial, plazoFinal);
			
			List<CondicionesTarifa> crucePlazoInicial = (List<CondicionesTarifa>) findByProperties(CondicionesTarifa.class, "idCondicion <> ? and catTarifas.cveTarifa = ? and  ? between plazoInicial and plazoFinal ", idCondicion, cveTarifa, plazoInicial);
			List<CondicionesTarifa> crucePlazoFinal = (List<CondicionesTarifa>) findByProperties(CondicionesTarifa.class, "idCondicion <> ? and catTarifas.cveTarifa = ? and  ? between plazoInicial and plazoFinal ", idCondicion, cveTarifa, plazoFinal);
			if (!crucePlazoInicial.isEmpty() || !crucePlazoFinal.isEmpty()) {
				throw new ValidationException("error.validacion", "El rango de plazos no se debe intersectar con otros anteriormente definidos");
			}
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al validar condicion tarifa plazos");
		}
	}
	
	/**
	 * 
	 * @param cveTarifa
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	private void validarTarifa(Long cveTarifa,VwTarifas tarifaForma) throws FinanMadridException, ValidationException {
		log.debug("Validando tarifa...");
		try {
			VwTarifas tarifa = (VwTarifas) findById(cveTarifa, VwTarifas.class);
			if (tarifa != null && tarifa.getNumCotizaciones() > 0 ) {
				if(!validarEdicionPermitidos(tarifa, tarifaForma)){
					throw new ValidationException("error.validacion", "En tarifas que estan siendo utilizadas en una cotización"
							+ " solo se permite modificar la fecha fin de vigencia");
				}
			}
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al validar tarifa");
		}
	}
	private boolean validarEdicionPermitidos(VwTarifas tarifaConsulta, VwTarifas tarifaEdicion)throws FinanMadridException, ValidationException {
			//Cambio  la fecha de fin de vigencia y los demas parametros siguen igual 
			if(tarifaConsulta.getFechaFinVigencia().compareTo(tarifaEdicion.getFechaFinVigencia()) != 0 && //fecha fin 
					tarifaConsulta.getIdTipoAutoTarifa().intValue() ==tarifaEdicion.getIdTipoAutoTarifa().intValue() && //tipo auto  
					tarifaConsulta.getIdVariante().intValue() == tarifaEdicion.getIdVariante().intValue() && 		//variante (tipo plan)
					tarifaConsulta.getAntiguedad().intValue() ==  tarifaEdicion.getAntiguedad().intValue() &&		//antiguedad
					tarifaConsulta.getIdTipoPersonaTarifa().intValue() == tarifaEdicion.getIdTipoPersonaTarifa() && //tipo persona 
					tarifaConsulta.getIdClienteEmpleado().intValue() == 
					tarifaEdicion.getIdClienteEmpleado().intValue() 
					//empleado 
					){
				return true;
			}else
				return false;
	}

	/**
	 * 
	 * @param idCondicion
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	private void validarCondicion(Long idCondicion) throws FinanMadridException, ValidationException {
		log.debug("Validando condición...");
		try {
			List<Cotizaciones> cotizacionesList = (List<Cotizaciones>) findByProperty("condicionesTarifa.idCondicion",idCondicion, Cotizaciones.class);
			
			if (!cotizacionesList.isEmpty()) {
				throw new ValidationException("error.validacion", "No se puede modificar una condicion cuando ya se ha utilizado en una cotización");
			}
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al validar condición");
		}
	}
	
	/**
	 * 
	 * @param fechaVencimiento
	 * @return
	 * @throws FinanMadridException
	 */
	private EstatusTarifa obtenerEstatus(Date fechaVencimiento) throws FinanMadridException {
		log.debug("Obteniendo estatus de tarifa...");
		try {
			EstatusTarifa estatus = EstatusTarifa.PENDIENTE; 
			if ((new Date()).after(fechaVencimiento)) {
				estatus = EstatusTarifa.VENCIDA;
			}
			return estatus;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al obtener estatus de tarifa");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.tarifas.TarifasService#guardarPlazosMaxMin(java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Long)
	 */
	@Override
	public void guardarPlazosMaxMin(final Long cveTarifa, final Long modelo, final Long plazoMaximo, final Long plazoMinimo) throws FinanMadridException, ValidationException {
		log.debug("Guardardando tarifa...");
		try {
			
			if (cveTarifa == null) {
				throw new ValidationException("error.validacion", "No es posible guardar plazos maximos a una tarifa que no existe.");
				
			}
				
			PlazosMaximos plazosMaximos = (PlazosMaximos) findUniqueByProperties(PlazosMaximos.class, " cveTarifa = ? and  modelo = ?", cveTarifa,modelo); 
				
			if (plazosMaximos == null) {
				plazosMaximos = new PlazosMaximos(cveTarifa,modelo);
			}
			
			validarPlazos(plazoMinimo, plazoMaximo);
			
			plazosMaximos.setPlazoMin(plazoMinimo);
			plazosMaximos.setPlazoMax(plazoMaximo);
			
			guardar(plazosMaximos);
			
		} catch (ValidationException e) {	
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al guardar plazos maximos");
		}
		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.tarifas.TarifasService#guardarEstatus(java.lang.Long, finanmadrid.constantes.AperturaConstantes.EstatusTarifa, java.lang.String, java.lang.String)
	 */
	@Override
	public void guardarEstatus(final Long cveTarifa, final EstatusTarifa estatusTarifa, final String nombreUsuario, final String contrasenia) throws FinanMadridException, ValidationException {
		try {
			
			CatUsuarios usuario = usuarioManejador.validarCredencialesUsuario(nombreUsuario, contrasenia);
			facultadesManejador.validaFacultades(Facultades.TARIFAS, usuario.getIdUsuario());
			
			validarAutorizacion(cveTarifa);
			CatTarifas tarifa = (CatTarifas) findById(cveTarifa, CatTarifas.class);
			tarifa.setFmatfTCatEstatusTarifa(new FmatfTCatEstatusTarifa(estatusTarifa.getId()));
			guardar(tarifa);
		
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al guardar estatus tarifa");
		}
	}
	
	/**
	 * 
	 * @param cveTarifa
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	private void validarAutorizacion(final Long cveTarifa) throws FinanMadridException, ValidationException {
		log.debug("Validando autorizacion de tarifa...");
		try {
			List<CondicionesTarifa> cotizacionesList = (List<CondicionesTarifa>) findByProperty("catTarifas.cveTarifa",cveTarifa, CondicionesTarifa.class);
			
			if (cotizacionesList.isEmpty()) {
				throw new ValidationException("error.validacion", "No se puede autorizar la tarifa sin al menos una condición definida ");
			}
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al validar la autorizacion de tarifa");
		}
	}
	
	@Override
	public void guardarNiveladaEnTarifas(final Long cveTarifa, final Long[] tipoPoliza) throws FinanMadridException {
		log.debug("Guardando guardarNiveladaEnTarifas...");
		try {
//			if(cveTarifa != null) {
//				CatTarifas catTarifas = (CatTarifas) findUniqueByProperties(CatTarifas.class, "cveTarifa = ? ", cveTarifa);
//				if(catTarifas != null) {
//					if(tipoPoliza != null) {
//						catTarifas.setFmatfTCatTipoPoliza(new FmatfTCatTipoPoliza());
//						catTarifas.getFmatfTCatTipoPoliza().setIdTipoPoliza(tipoPoliza);
//					}else {
//						catTarifas.setFmatfTCatTipoPoliza(null);
//					}
//					guardar(catTarifas);
//				}
//			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al guardarNiveladaEnTarifas");
		}
	}
	
	public void setConsultasTarifasManejador(ConsultasTarifasService consultasTarifasManejador) {
		this.consultasTarifasManejador = consultasTarifasManejador;
	}

	public void setFacultadesManejador(FacultadesService facultadesManejador) {
		this.facultadesManejador = facultadesManejador;
	}

	public void setUsuarioManejador(UsuarioService usuarioManejador) {
		this.usuarioManejador = usuarioManejador;
	}



}
