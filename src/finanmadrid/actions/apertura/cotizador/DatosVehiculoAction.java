package finanmadrid.actions.apertura.cotizador;

import java.util.Collections;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.criterion.Order;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.catalogos.DateConverter;
import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.apertura.MenuAperturaManejador;
import finanmadrid.dominio.apertura.cotizador.DatosVehiculoService;
import finanmadrid.dominio.domicilios.DomiciliosService;
import finanmadrid.dominio.operaciones.StatusOperManejador;
import finanmadrid.dominio.operacionesFinanmadrid.VehiculosService;
import finanmadrid.dominio.solicitud.DatosUnidadService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.apertura.cotizador.DatosVehiculoForm;
import finanmadrid.persistencia.pojo.CatCiudades;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatMarcas;
import finanmadrid.persistencia.pojo.CatModelos;
import finanmadrid.persistencia.pojo.CatUsoVehiculo;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.FmatFTCatUsosBroker;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.Vehiculos;
import finanmadrid.persistencia.servicios.CatalogosService;

/**
 * 
 * @author amarroqu - mantenimiento 15.05.2012
 *
 */
@SuppressWarnings("unchecked")
public class DatosVehiculoAction extends SiafaBaseAction {
	private static final Log log = LogFactory.getLog(DatosVehiculoAction.class);

	private DatosVehiculoService datosVehiculoManejador;
	private VehiculosService vehiculosManejador;
	private CatalogosService catalogosService;
	private DatosUnidadService datosUnidadManejador;  
	private DomiciliosService domicilioManejador;
	
	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		DatosVehiculoForm forma = (DatosVehiculoForm) baseForm;
		forma.setIdProsOper((String) session.getAttribute("idProsOper"));
		forma.setIdPersona((String) session.getAttribute("idPersona"));
		forma.setTipoPersona((String) session.getAttribute("TipoPersona"));
	}
	
	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		DatosVehiculoForm forma = (DatosVehiculoForm) form;

		if (forma.getOp() != null) {
			
			if ("Alta".equals(forma.getOp())) {
				log.info(forma.getUsr() + ": Guardando datos del vehiculo solicitud " + forma.getIdProsOper() + "...");
				datosVehiculoManejador.inserta(forma);
				// Verifica y Actualiza el Estatus de la Operacion
				StatusOperManejador stManage = new StatusOperManejador();
				stManage.verificaOperacion(Parser.mkLong(forma.getIdProsOper()), forma.getUser().getIdUsuario());
			}
		}
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		DatosVehiculoForm forma = (DatosVehiculoForm) baseForm;
		cargarInfoPantalla(forma, forma.getUser());
		forma.setOp("");
		MenuAperturaManejador menuManejador = new MenuAperturaManejador();
		session.setAttribute("menuPrincipal", menuManejador.menuPrincipal(Parser.mkLong(forma.getIdProsOper()), Parser.mkLong(forma.getIdPersona()), "datosVehiculo", request.getContextPath(), (String) session.getAttribute("TipoPersona")));
		session.setAttribute("subMenu", menuManejador.subMenuOperacion(Parser.mkLong(forma.getIdProsOper()), request.getContextPath(), "datosVehiculo"));
		session.setAttribute("msg", Parser.isCad(forma.getNoCotiza()) ? forma.getNoCotiza() : "");
		
		
	}

	/**
	 * 
	 * @param forma
	 * @param usuario
	 * @throws FinanMadridException
	 */
	private void cargarInfoPantalla(DatosVehiculoForm forma, CatUsuarios usuario) throws FinanMadridException {
		try {
			ProspectoOperaciones prospecto = new ProspectoOperaciones(new Long (forma.getIdProsOper()));
			
			
			prospecto = (ProspectoOperaciones )siafaManejador.findUniqueByProperty("idProsOper", prospecto.getIdProsOper(),ProspectoOperaciones.class );
			if(prospecto.getFmatfTCatTipoBroker()!=null){
				if(prospecto.getFmatfTCatTipoBroker().getIdTipoBroker()!=null){
					 forma.setRadBroker(prospecto.getFmatfTCatTipoBroker().getIdTipoBroker().toString());
				}
			}			 
			if (StringUtils.isNotEmpty(forma.getIdProsOper())){
				
				forma.setListaRamo(vehiculosManejador.consultarCatalogoRamos(usuario));
				Collections.sort(forma.getListaRamo());
				
				forma.setListaEstado(catalogosService.getCatalogoComoClaveDescripcion(CatEstados.class, "cveEstado", "descripcion", Order.asc("descripcion")));
				
//				forma.setListaUsoVehiculo(vehiculosManejador.consultarUsos(Integer.parseInt(forma.getCboTipoVehiculo().toString())));
				Vehiculos vehiculo = datosUnidadManejador.consultaInfVehiculo(Parser.mkLong(forma.getIdProsOper()));
				
				if (vehiculo != null && vehiculo.getIdVehiculo() != null) {
					forma.setHdusado(vehiculo.getUsado());
					forma.setCboRamo(vehiculo.getCatModelos().getId().getCatTiposRamo().getCveRamo());
					forma.setListaTipoVehiculo(datosVehiculoManejador.mkCboTpVehiculo(forma.getCboRamo()));
					Collections.sort(forma.getListaTipoVehiculo());
					Long broker = new Long(forma.getRadBroker());
					
					forma.setCboUsoVehiculo(vehiculo.getCveUsoVehiculo());
					
					if(forma.getRadBroker().equals("1")){//Mapfre
						forma.setListaUsoVehiculo(catalogosService.getCatalogoComoClaveDescripcion(CatUsoVehiculo.class, "cveUsoVehiculo", "descripcion", Order.asc("descripcion")));
						forma.setUsoVehiculo("Particular");
					}else{
						
						forma.setListaUsoVehiculo(vehiculosManejador.consultarUsos(broker, Integer.parseInt(vehiculo.getCatTipoVehiculo().getCveTipoVehiculo().toString())));
						FmatFTCatUsosBroker uso  =vehiculosManejador.consultarUso( vehiculo.getCveUsoVehiculo()
								,vehiculo.getCatModelos().getId().getCatTiposRamo().getCveRamo()
								,vehiculo.getCatTipoVehiculo().getCveTipoVehiculo(), broker
						);
						if(uso!=null){
							forma.setUsoVehiculo(uso.getDescripcion());
						}
						
					}
					
					
					forma.setCboMarca(vehiculo.getCatModelos().getId().getCatMarcas().getCveMarca());
					forma.setCveMarcaGuardada(vehiculo.getCatModelos().getId().getCatMarcas().getCveMarca());
					List<CatMarcas> marcasList = (List<CatMarcas>) vehiculosManejador.consultarMarcas(vehiculo.getCatModelos().getId().getCatTiposRamo().getCveRamo());
					for (CatMarcas catMarcas : marcasList) {
						if(catMarcas.getBloqueado())//si esta marcado como bloqueado
						{
							if(forma.getCveMarcaGuardada().equals(catMarcas.getCveMarca()))//si la marca actual esta bloqueada la agrega						
							{
								forma.getListaMarca().add(new ClaveDescripcion(catMarcas.getCveMarca(), catMarcas.getDescripcion()));
								//System.out.println("es la misma ");
							}
						}else {
							forma.getListaMarca().add(new ClaveDescripcion(catMarcas.getCveMarca(), catMarcas.getDescripcion()));	
						}
						
					}
					Collections.sort(forma.getListaMarca());
										
					forma.setCboModelo(vehiculo.getCatModelos().getId().getCveModelo());
					List<CatModelos> modelosList ;
					if(forma.getRadBroker().equals("1")){
							modelosList = vehiculosManejador.consultarModelos(vehiculo.getCatModelos().getId().getCatTiposRamo().getCveRamo(), vehiculo.getCatModelos().getId().getCatMarcas().getCveMarca(), vehiculo.getCatModelos().getId().getAnio());	
					}else{
						modelosList = vehiculosManejador.consultaModelosBroker (vehiculo.getCatModelos().getId().getCatTiposRamo().getCveRamo(), vehiculo.getCatModelos().getId().getCatMarcas().getCveMarca(), vehiculo.getCatModelos().getId().getAnio(),broker);
					}
					
					for (CatModelos catModelos : modelosList) {
						forma.getListaModelo().add(new ClaveDescripcion(catModelos.getId().getCveModelo(), catModelos.getDescripcion()));
					}
					Collections.sort(forma.getListaModelo());
					forma.setCboAnio(vehiculo.getCatModelos().getId().getAnio());
					List<Long> aniosList = vehiculosManejador.consultarAnios(vehiculo.getCatModelos().getId().getCatTiposRamo().getCveRamo());
					for (Long anio : aniosList) {
						forma.getListaAnio().add(new ClaveDescripcion(anio,anio.toString()));
					}
					
					forma.setCboEstado(vehiculo.getCatEstados().getCveEstado());
					if (!vehiculo.getUsado().equals("N") ){
						forma.setTxtFechaFact(DateConverter.getFechaEsp(vehiculo.getFechaFactura()));
					}
					forma.setCboCiudad(vehiculo.getCatCiudades().getCveCiudad());
				} else {
					forma.setCveMarcaGuardada(0L);
					Domicilios domicilio = domicilioManejador.consultarDomicilioActualTitular(Parser.mkLong(forma.getIdProsOper()));
					forma.setCboEstado(domicilio.getCatEstados().getCveEstado());
					
					forma.setCboCiudad(domicilio.getCatCiudades().getCveCiudad());
					
				}
				
				if(vehiculosManejador.consultarParametros()){
					forma.setHabilitaUsadosPM("ACTIVO");//System.out.println("habilito bandera");
				}else
					forma.setHabilitaUsadosPM("");
				
				List<CatCiudades> ciudaddesList = (List<CatCiudades>) siafaManejador.findByProperty("catEstados.cveEstado", forma.getCboEstado(), CatCiudades.class, Order.asc("descripcion"));
				for (CatCiudades catCiudades : ciudaddesList) {
					forma.getListaCiudad().add(new ClaveDescripcion(catCiudades.getCveCiudad(), catCiudades.getDescripcion()));
				}
				
				
//				forma.setListaEstatusRestringidas(getCatalogoComoClaveDescripcion(FmatfTcatCoincidenciasRegi.class, "idCoincidencias", "descripcion"));

				
				
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException();
		}
	}
	
	public void setDatosVehiculoManejador(DatosVehiculoService datosVehiculoManejador) {
		this.datosVehiculoManejador = datosVehiculoManejador;
	}

	public void setVehiculosManejador(VehiculosService vehiculosManejador) {
		this.vehiculosManejador = vehiculosManejador;
	}

	public void setCatalogosService(CatalogosService catalogosService) {
		this.catalogosService = catalogosService;
	}

	public void setDatosUnidadManejador(DatosUnidadService datosUnidadManejador) {
		this.datosUnidadManejador = datosUnidadManejador;
	}

	public void setDomicilioManejador(DomiciliosService domicilioManejador) {
		this.domicilioManejador = domicilioManejador;
	}

}
