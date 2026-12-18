package finanmadrid.actions.apertura.cotizador;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang.StringUtils;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMessages;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.amortizador.PagoBean;
import finanmadrid.beans.apertura.cotizador.AccesorioFinanciableBean;
import finanmadrid.beans.consulta.DocumentumBean;
import finanmadrid.beans.solicitud.MultiCotizacionBean;
import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.contabilidad.ImpuestosService;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.AccesoriosFinanciados;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.AperturaConstantes.TipoClienteEmpleado;
import finanmadrid.constantes.AperturaConstantes.TipoFinanciamiento;
import finanmadrid.constantes.AperturaConstantes.TipoPolizaCotizador;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.DigitoVerificadorNumeracion;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.dominio.apertura.AperturaBaseManejador;
import finanmadrid.dominio.apertura.MenuAperturaManejador;
import finanmadrid.dominio.apertura.consultas.AperturaObservacionesService;
import finanmadrid.dominio.apertura.cotizador.CotizadorManejador;
import finanmadrid.dominio.apertura.cotizador.SimuladorService;
import finanmadrid.dominio.autorizaciones.ConsultasAutorizacionesManejador;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.observaciones.ObservacionesService;
import finanmadrid.dominio.cat.Cat2015Service;
import finanmadrid.dominio.catalogos.tarifas.ConsultasTarifasService;
import finanmadrid.dominio.expedientes.ExpedientesService;
import finanmadrid.dominio.operaciones.CalculoDigitoVerificadorManejador;
import finanmadrid.dominio.operaciones.StatusOperManejador;
import finanmadrid.dominio.operacionesFinanmadrid.VehiculosService;
import finanmadrid.dominio.procesos.autorizaciones.ProcesosService;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoBroker;
import finanmadrid.dominio.seguros.SegurosService;
import finanmadrid.dominio.servicios.MultiCotizadorWsService;
import finanmadrid.dominio.solicitud.SolicitudConsultasService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.apertura.cotizador.CotizadorForm;
import finanmadrid.persistencia.pojo.CatIva;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatProveedores;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Empleos;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatFtExpedienteCibanco;
import finanmadrid.persistencia.pojo.FmatfTBitComisionInteres;
import finanmadrid.persistencia.pojo.FmatfTCatCostoAintegral;
import finanmadrid.persistencia.pojo.FmatfTCatSeguroVidaPlazo;
import finanmadrid.persistencia.pojo.FmatfTRelCarenciaTarifa;
import finanmadrid.persistencia.pojo.FmatfTSeguroAccFusionados;
import finanmadrid.persistencia.pojo.FmatfTSeguroAccFusionadosId;
import finanmadrid.persistencia.pojo.FmatfTrelSubprimeTarifa;
import finanmadrid.persistencia.pojo.FmatftAnualesAdelantados;
import finanmadrid.persistencia.pojo.ObservacionOperaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.RelPagoProveedor;
import finanmadrid.persistencia.pojo.RelUsuarioNivel;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwProsAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatTipoPoliza;
import finanmadrid.persistencia.pojo.seguros.FmatfTCotizacionSeguro;
import finanmadrid.persistencia.pojo.seguros.FmatfTSegurosGratis;
import finanmadrid.persistencia.pojo.tarifas.CondicionesTarifa;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaVariante;
import hildebrando.framework.logging.Logger;
import hildebrando.framework.util.FormatNumber;

public class CotizadorAction extends SiafaBaseAction {

	private CatalogosManejador catManejador = new CatalogosManejador();
	private CotizadorManejador manejador = new CotizadorManejador();
	private AperturaBaseManejador aperturaBaseManejador = new AperturaBaseManejador();
	
	private MultiCotizadorWsService multiCotizadorWsManejador;
	private Cat2015Service cat2015Manejador;
	private SegurosService segurosManejador;
	private ExpedientesService expedientesManejador;
	private ConsultasTarifasService consultasTarifasManejador;
	private ImpuestosService impuestosManejador;
	private SolicitudConsultasService solicitudConsultasManejador; 
	private VehiculosService vehiculosManejador;
	private AperturaObservacionesService aperturaObservacionesManejador;
	private ObservacionesService observacionesManejador;
	private ProcesosService asignacionSolicitudesManejador;
	private SimuladorService simuladorManejador;
	private ConsultasAutorizacionesManejador consultasAutorizacionesManejador;

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		
	}
	
	
	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, 
	FinanMadridException, Exception {

		CotizadorForm forma = (CotizadorForm) form;
		
		boolean seguroExterno = false;
		boolean seguroGratis = false;
		
		String idProsOper = (String) session.getAttribute("idProsOper");
		determinarEmpleadoCibancoParaNivelada(Parser.mkLong(idProsOper), forma);
		
		forma.setUrlCotiza(ParametrosSistema.obtenerValor(IndiceParametros.URL_COTIZACION));
		
		validarExtraOrdinariosNivelada(forma,Parser.mkLong(idProsOper));
		
		forma.setApagarAnualNivelado(segurosManejador.consultarApagarAnualNivelado());
		
		
		if(forma.getCotiza() != null) {
			if(forma.getCotiza().getAmortiza() != null) {
				if(!forma.getCotiza().getAmortiza().getPagos().isEmpty()) {
					if(validarPrimerReciboConExtraordinario(forma.getCotiza().getAmortiza().getPagos())) {
						throw new ValidationException("error.validacion", "No se ingresan extraordinarios en recibo 1");
					}
				}
			}
		}
				
		
		if(forma.getIdProsOper() != null) {
			if(!"".equals(forma.getIdProsOper())) {
				if("ACTIVO".equals(segurosManejador.consultarApagarAnualNivelado())) {
					almacenarMontosMensualidadNivelada(forma, Parser.mkLong(forma.getIdProsOper()));
				}
			}
		}
		
		String indicadorguardar = "";
		
		if ("AltaSal".equals(forma.getOp()) || "Alta".equals(forma.getOp())) {
			indicadorguardar = "SE_REGISTRO_GUARDAR_COTIZACION";
			asignarComisionXapertura(forma);
			
			if (validarTarifaComisionApertura(new Long(forma.getTarifas()), new Long(forma.getIdProsOper()), forma.getListAccFinan())) {
				throw new ValidationException("error.validacion", "No se ha calculado la comision apertura para la tarifa seleccionada.");
			}
		
			Long digitoVerificador = 0L;
			if (!"".equals(forma.getTipoCuenta())) {
				if (forma.getTipoCuenta() != null) {

					if (DigitoVerificadorNumeracion.TARJETA_DEBITO.getId().equals(new Long(forma.getTipoCuenta()))) {
						digitoVerificador = CalculoDigitoVerificadorManejador.consultarCalculoDigitoVerificador(DigitoVerificadorNumeracion.TARJETA_DEBITO, new Long(forma.getTxtCuenta1()), new Long(
								forma.getTxtCuenta2()), new Long(forma.getTxtCuenta3()), new Long(forma.getTxtCuenta4()), new Long(forma.getTxtCuenta5()), new Long(forma.getTxtCuenta6()), new Long(
								forma.getTxtCuenta7()), new Long(forma.getTxtCuenta8()), new Long(forma.getTxtCuenta9()), new Long(forma.getTxtCuenta10()), new Long(forma.getTxtCuenta11()), new Long(
								forma.getTxtCuenta12()), new Long(forma.getTxtCuenta13()), new Long(forma.getTxtCuenta14()), new Long(forma.getTxtCuenta15()), null, null);

						if (!digitoVerificador.equals(new Long(forma.getTxtCuenta16()))) {
							throw new ValidationException("error.validacion", "La cuenta no tiene el digito verificador correcto.");
						}

					} else if (DigitoVerificadorNumeracion.CLABE_INTERBANCARIA.getId().equals(new Long(forma.getTipoCuenta()))) {
						digitoVerificador = CalculoDigitoVerificadorManejador.consultarCalculoDigitoVerificador(DigitoVerificadorNumeracion.CLABE_INTERBANCARIA, new Long(forma.getTxtCuenta1()),
								new Long(forma.getTxtCuenta2()), new Long(forma.getTxtCuenta3()), new Long(forma.getTxtCuenta4()), new Long(forma.getTxtCuenta5()), new Long(forma.getTxtCuenta6()),
								new Long(forma.getTxtCuenta7()), new Long(forma.getTxtCuenta8()), new Long(forma.getTxtCuenta9()), new Long(forma.getTxtCuenta10()), new Long(forma.getTxtCuenta11()),
								new Long(forma.getTxtCuenta12()), new Long(forma.getTxtCuenta13()), new Long(forma.getTxtCuenta14()), new Long(forma.getTxtCuenta15()),
								new Long(forma.getTxtCuenta16()), new Long(forma.getTxtCuenta17()));

						if (!digitoVerificador.equals(new Long(forma.getTxtCuenta18()))) {
							throw new ValidationException("error.validacion", "La cuenta no tiene el digito verificador correcto.");
						}

					}
				}
			}

			CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CONTINGENCIA_COTIZADOR);
			if("ACTIVO".equals(catParametros.getValor())){
				List<DocumentumBean> lista = getListDocumentos(forma);
				if (validacionExpedientes(lista, forma)) {
					throw new ValidationException("error.validacion", "falta Digitalizar los siguientes documentos: " + forma.getLeyendaDocumentosFaltantes(), "");
				}

			}
			
			
			if (consultarTarifasEmpleados(forma)) {
				throw new ValidationException("error.validacion", " Seleccionar empleado de Finanmadrid en DATOS LABORAL ", "");
			}
			
			CatParametros catParam = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_VENDEDOR);
			if("ACTIVO".equals(catParam.getValor())){
					if ("".equals(forma.getVendedor())) {
							throw new ValidationException("error.validacion", " El campo de vendedor es obligatorio ", "");
					}
			}


		}

//		CatParametros parametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.VALIDADOR_COTIZACION_FINANCIADO);
//		forma.setValidadorFinanciado(parametros.getValor());
		forma.setValidadorFinanciado(ParametrosSistema.obtenerValor(IndiceParametros.VALIDADOR_COTIZACION_FINANCIADO));
		

		String op = forma.getOp();
		guardarTipoFinanciamientoVida(forma);

		manejador.getCatalogaError().setErrores(new ActionErrors());
		manejador.getCatMensaje().setMensajes(new ActionMessages());
		catManejador.getCatError().setErrores(manejador.getCatError().getErrores());
		catManejador.getCatMensaje().setMensajes(manejador.getCatMensaje().getMensajes());
		aperturaBaseManejador.getCatError().setErrores(manejador.getCatError().getErrores());
		aperturaBaseManejador.getCatMensaje().setMensajes(manejador.getCatMensaje().getMensajes());
		
		if(forma.getIdProsOper()==null){
			forma.setIdProsOper((String) session.getAttribute("idProsOper"));
		}else{
			session.setAttribute("idProsOper", forma.getIdProsOper());
		}
		
		obtenerTipoBroker(forma);
		forma.setIdPersona((String) session.getAttribute("idPersona"));
		forma.setTipoPersona((String) session.getAttribute("TipoPersona"));
		forma.setTipoCartera(solicitudConsultasManejador.consultarTipoCartera(Long.valueOf(forma.getIdProsOper())));
		aperturaBaseManejador.setContext(forma);
		manejador.setContext(forma);//aqui consulta el idCotizacion

		if (forma.getListAccFinan() == null) {//los accesorios financiados de objeto cotiza 
			forma.setListAccFinan(manejador.mkAccFinan());
		}
		
		
		if (forma.getTipoPersona().equals("1")) {//solo para fisicas
			String valores =consultarMontoSeguroVida(Long.valueOf(forma.getIdProsOper()));
			String [] arrValores= valores.split(",");;
			
			forma.setPlazoSegMaxVida(arrValores[0]);
			forma.setMontoSeguroVida(arrValores[1]);
			if("0".equals(forma.getPlazoSegMaxVida())) {
				forma.setExcepcionEdadVida(false);
			}else if("99".equals(forma.getPlazoSegMaxVida())) {
				forma.setExcepcionEdadVida(false);
			}else {
				forma.setExcepcionEdadVida(true);
			}
			
		}else {
			forma.setPlazoSegMaxVida("99");
			forma.setMontoSeguroVida("0.0");
			forma.setExcepcionEdadVida(false);
		}
		
		forma.setHabilita(solicitudConsultasManejador.buscarHabilita());
		if (forma.getOp() != null) {
			Logger.log(Logger.INFO, getClass().getName() + " op: " + forma.getOp());
			if (forma.getOp().equals(Mensajes.messages.getMessage("Accion.preBan"))) {
				manejador.prexBank(forma);
			}
			if (forma.getOp().equals(Mensajes.messages.getMessage("Accion.Engper")) && !forma.getTarifas().equals("-1")) {
				manejador.calEngPer(forma);
			}
			if (forma.getOp().equals(Mensajes.messages.getMessage("Accion.Engmon")) && !forma.getTarifas().equals("-1")) {
				manejador.calEngMon(forma);
			}
			if (forma.getOp().equals(Mensajes.messages.getMessage("Accion.tar"))) {
				if (Parser.intStr(forma.getTarifas()) > 0)
					manejador.chgSetVaria(forma);
			}
			if (forma.getOp().equals(Mensajes.messages.getMessage("Accion.rsExt"))) {
				manejador.rsExtPay(forma);
			}

			//ProspectoOperaciones prospectoOp = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", Long.valueOf(forma.getIdProsOper()));
			if (forma.getIsTipoSeguro() != null) {
//				if ("ANUAL".equals(forma.getIsTipoSeguro())) {
//					forma.setIdTipoSeguro(1L);
//				}
//				if ("MULTIANUAL".equals(forma.getIsTipoSeguro())) {
//					forma.setIdTipoSeguro(2L);
//				}
				manejador.guardarTipoPoliza(forma);
			}

			Prospecto prospecto = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class,
					"id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio in (4) and statusActivo = 'S' ", Long.valueOf(forma.getIdProsOper()));
			if (prospecto != null) {
				if (new Long(1).equals(prospecto.getId().getCatPersonas().getTipoPersona())) {
					ProspectosFisicos prospectosFisicos = (ProspectosFisicos) siafaManejador.findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ?  ", prospecto.getId().getIdAccesorio());
					if (prospectosFisicos != null) {
						manejador.guardarConsumoComercial(1L, Long.valueOf(prospectosFisicos.getIdProsFisico()));
					}
				}
			}

			// recalcula las cotizaciones anteriores para determinar el correcto
			// saldo inicial LORANT o MAPFRE (WS)
			// if(forma.isClaveMuestraBotonMapfre()){
			
				
				Long cveTarifa =0L;
				if(forma.getTarifas()!=null &&!"".equals(forma.getTarifas()))
						cveTarifa = new Long(forma.getTarifas());
				guardarComisionInteresTotal(new Long(forma.getIdProsOper()), null,cveTarifa,forma);
			
			if (forma.getIdTipoBroker().equals(TipoBroker.MAPFRE.getId())) {
				manejador.setCotiza(forma, Parser.mkLong(forma.getMeses()));
			} else {
				manejador.setCotizaLorant(forma, Parser.mkLong(forma.getMeses()));
			}

			// GUARDAR GUARDAR GUARDAR
			if (forma.getOp().equals(Mensajes.messages.getMessage("Accion.Alta")) || 
					forma.getOp().equals(Mensajes.messages.getMessage("Accion.AltaSal"))) {
				
				if(forma.getComboRenovacionAnticipada() != null) {
					if(forma.getCotiza() != null) {
						if(!forma.getCotiza().getListAccFinan().isEmpty()) {
							Double montoVida = Parser.mkDouble(forma.getCotiza().getListAccFinan().get(1).getMonto());
							for (AccesorioFinanciableBean element : forma.getCotiza().getListAccFinan()) {
								if(new Long(3L).equals(element.getCatAccesoriosFinanciados().getIdAccesorioFinanciado())  ||
										new Long(8L).equals(element.getCatAccesoriosFinanciados().getIdAccesorioFinanciado())){
									
										segurosManejador.guardarAnualidadesAdelantadas(Parser.mkLong(forma.getIdProsOper()),Parser.mkDouble(element.getMonto()) , montoVida,forma.getComboRenovacionAnticipada());
										break;
									
								}
							}
						}
					}
					
				}else {
					segurosManejador.eliminarAnualidadesAdelantadas(Parser.mkLong(forma.getIdProsOper()));
				}
				
				if(consultasAutorizacionesManejador.validarCondicionadaTipoReconsideracion(Parser.mkLong(forma.getIdProsOper()),forma.getUser().getUsuario())) {
					throw new ValidationException("error.validacion", "Ingresar observaciones de reconsideracion");
				}
				
				
				//antes de guardar verifica accesorios financiados
				VwProsAccesoriosFinanciados vwProsAccesoriosFinanTodos = (VwProsAccesoriosFinanciados) siafaManejador.findUniqueByProperties(VwProsAccesoriosFinanciados.class, "idProsOper = ? ",forma.getProspectoOperacion().getIdProsOper());
				if(vwProsAccesoriosFinanTodos!=null) {//ya tenia cotizacion y sin asistencia
					if(vwProsAccesoriosFinanTodos.getAsistenciaFuneraria()!=null &&
							vwProsAccesoriosFinanTodos.getAsistenciaFuneraria()!=0.0) {
						//aplica para pesonas fisicas
//						if (forma.getTipoPersona().equals("1")) {
						
						AccesorioFinanciableBean acc = getAccesorioFinanBean(forma.getListAccFinan(),
								AperturaConstantes.AccesoriosFinanciados.FUNERARIOS.getIdAcc().intValue()) ;
						if("0.00".equals(acc.getMonto())) { 
							//	Se genera observacion automatica cuando no hay asistencia funeraria
							forma.getCliente().setTipoPersona(new Long(forma.getTipoPersona()));
							forma.getCliente().setIdPersona(new Long(forma.getIdPersona()));
							aperturaObservacionesManejador.guardarObservacion(new Long(forma.getIdProsOper()), forma.getCliente(), "LA SOLICITUD NO TIENE ASISTENCIA FUNERARIA", forma.getUsr());	
						}
//						}	
					}
					if(vwProsAccesoriosFinanTodos.getCarCover()!=null ) {//&&
//							vwProsAccesoriosFinanTodos.getCarCover()!=0.0) {
						//aplica para pesonas fisicas
						AccesorioFinanciableBean acc = getAccesorioFinanBean(forma.getListAccFinan(),
								AperturaConstantes.AccesoriosFinanciados.CAR_COVER.getIdAcc().intValue()) ;
						if("0.00".equals(acc.getMonto())) { 
							//	Se genera observacion automatica cuando no hay car cover
							forma.getCliente().setTipoPersona(new Long(forma.getTipoPersona()));
							forma.getCliente().setIdPersona(new Long(forma.getIdPersona()));
							aperturaObservacionesManejador.guardarObservacion(new Long(forma.getIdProsOper()), forma.getCliente(), 
									"LA SOLICITUD NO TIENE 	CAR COVER", forma.getUsr());	
						}
					}
					
					//Si no tenia cotizacion  y es persona Fisica
					//valida si guarda en seguro acc Financiado 
					FmatfTSeguroAccFusionados seguroFusionado = null;//new FmatfTSeguroAccFusionados();
					FmatfTSeguroAccFusionadosId idSeguroFusionado = new FmatfTSeguroAccFusionadosId(new Long(forma.getIdProsOper()), 14L);
					
					seguroFusionado = (FmatfTSeguroAccFusionados) siafaManejador.findById(idSeguroFusionado, FmatfTSeguroAccFusionados.class);
					if(seguroFusionado!=null) {
						AccesorioFinanciableBean acc = getAccesorioFinanBean(forma.getListAccFinan(),
								AperturaConstantes.AccesoriosFinanciados.FUNERARIOS.getIdAcc().intValue()) ;
						
						seguroFusionado = new FmatfTSeguroAccFusionados();
						seguroFusionado.setId(idSeguroFusionado);
						seguroFusionado.setMontoTotal(new Double(acc.getMonto()));
//						siafaManejador.actualizar(seguroFusionado);
						siafaManejador.guardar(seguroFusionado);
					}
				}else {
					//aplica para pesonas fisicas
					if (forma.getTipoPersona().equals("1")) {
						AccesorioFinanciableBean acc = getAccesorioFinanBean(forma.getListAccFinan(),
								AperturaConstantes.AccesoriosFinanciados.FUNERARIOS.getIdAcc().intValue()) ;
						if("0.00".equals(acc.getMonto())) { 
							//				Se genera observacion automatica cuando no hay asistencia funeraria
											forma.getCliente().setTipoPersona(new Long(forma.getTipoPersona()));
											forma.getCliente().setIdPersona(new Long(forma.getIdPersona()));
											aperturaObservacionesManejador.guardarObservacion(new Long(forma.getIdProsOper()), forma.getCliente(), "LA SOLICITUD NO TIENE ASISTENCIA FUNERARIA", forma.getUsr());	
						}	
						
						//Si no tenia cotizacion  y es persona Fisica
						//valida si guarda en seguro acc Financiado 
						FmatfTSeguroAccFusionados seguroFusionado = null;//new FmatfTSeguroAccFusionados();
						FmatfTSeguroAccFusionadosId idSeguroFusionado = new FmatfTSeguroAccFusionadosId(new Long(forma.getIdProsOper()), 14L);
						
						seguroFusionado = (FmatfTSeguroAccFusionados) siafaManejador.findById(idSeguroFusionado, FmatfTSeguroAccFusionados.class);
						if(seguroFusionado==null) {
							seguroFusionado = new FmatfTSeguroAccFusionados();
							seguroFusionado.setId(idSeguroFusionado);
							seguroFusionado.setMontoTotal(new Double(acc.getMonto()));
							siafaManejador.guardar(seguroFusionado);
						}
					}
					
					AccesorioFinanciableBean accCC = getAccesorioFinanBean(forma.getListAccFinan(),
							AperturaConstantes.AccesoriosFinanciados.CAR_COVER.getIdAcc().intValue()) ;
					if("0.00".equals(accCC.getMonto())) { 
						//				Se genera observacion automatica cuando no hay asistencia funeraria
										forma.getCliente().setTipoPersona(new Long(forma.getTipoPersona()));
										forma.getCliente().setIdPersona(new Long(forma.getIdPersona()));
										aperturaObservacionesManejador.guardarObservacion(new Long(forma.getIdProsOper()), forma.getCliente(), 
												"LA SOLICITUD NO TIENE CAR COVER", forma.getUsr());	
					}
				}
					
				// seteo de idCotizacionReserva en idCotizacionMultiple
				ProspectoOperaciones prospectoOpera = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", Long.valueOf(forma.getIdProsOper()));
				// 1.- en caso de ser nulo el IdCotizacionMultiple, no hizo
				// cotizacion explicita
				try {
					if (TipoBroker.LORANT.getId().equals(prospectoOpera.getFmatfTCatTipoBroker().getIdTipoBroker())) {
						if (forma.getIdCotizacionMultiple() == null) {
							if (consultaUsoIdCotizacionReserva(new Long(forma.getIdProsOper()), forma)) {// cambiaron
																											// datos
																											// de
																											// los
																											// accesorios(insoluto
																											// forma
																											// x
																											// insoluto
																											// BD)
								consultaMultiCotizacion(new Long(forma.getIdProsOper()), forma);
							}
						}

						if (forma.isSeguroGratis()) {
							if (forma.getIdCotizacionMultiple() == null) {
								throw new ValidationException("mensajes.gratis.validacion", "Validación, volver a cotizar; debido a seguro gratis. ", "");
							}
						}

					}
				} catch (ValidationException e) {
					throw e;
				} finally {
					if (forma.isSeguroGratis()) {

						
						
						List<CatIva> catalogoIVA = impuestosManejador.consultarCatalogoIVAActivo(new Date(), forma.getTipoCartera());
						List<ClaveDescripcion> listaIVA = new ArrayList<ClaveDescripcion>();
						for (CatIva catIva : catalogoIVA) {
							listaIVA.add(new ClaveDescripcion(catIva.getCveIva(), catIva.getValor().toString()));
						}
						forma.setListaIva(listaIVA);

						manejador.setLstProvs(forma.getListAccFinan());
						manejador.setLstProvsAuto(forma);
						forma.setListaTipoCta(catManejador.mkTpCta());
						forma.setListaBanco(catManejador.lstBancosbyPropertyNotIn("idBanco", catManejador.obtenIdsBancos()));
						if (forma.getProspectoOperacion() != null) {
							if (forma.getProspectoOperacion().getIdProsOper() != null) {
								if (forma.getProspectoOperacion().getDatosPerNiveles() != null) {
									if (forma.getProspectoOperacion().getDatosPerNiveles().getIdDatosPerNivel() != null) {
										ProspectoOperaciones prospectoOpe = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",
												new Long(forma.getIdProsOper()));
										RelUsuarioNivel relUsuarioNivel = (RelUsuarioNivel) siafaManejador.findUniqueByProperties(RelUsuarioNivel.class, "idDatosPerNivel = ? ", prospectoOpe
												.getDatosPerNiveles().getIdDatosPerNivel());
										forma.setListaTarifas(consultasTarifasManejador.consultarTarifasCotizador(Parser.mkLong(forma.getIdProsOper()), new CatUsuarios(relUsuarioNivel
												.getCatUsuarios().getIdUsuario())));
									}
								}
							}
						}
					}

				}

				// ACTUALIZAR EN FMATF_T_SEGURO_GRATIS
				FmatfTSegurosGratis segGratis = (FmatfTSegurosGratis) siafaManejador.findUniqueByProperties(FmatfTSegurosGratis.class, "prospectoOperaciones.idProsOper = ?",
						Long.valueOf(forma.getIdProsOper()));
				if (segGratis != null) {
					Long indicador = null;
					if (forma.isSeguroGratis()) {
						indicador = 1L;
					} else {
						indicador = 0L;
					}
					segGratis.setEsSeguroGratis(indicador);
					siafaManejador.actualizar(segGratis);
				}

				// SALVA SI ES EXCENTO
				// if(forma.getTipoPersona()!= null &&
				// forma.getTipoPersona().equals("1")){
				// manejador.guardarExento(forma);
				// }
				
				manejador.insertCotiza(forma);// disparador de la informacion
												// que se guarda para cualquier
												// broker
				
				
				if (forma.getIdCotizacionMultiple() == null || forma.getIdCotizacionMultiple().equals("")) {
					// recupera id_cotizacion de auto si no hubo cotizacion
					FmatfTCotizacionSeguro fmatfTCotizacionSeguro = segurosManejador.obtenerUltimaCotizacionSeguro(forma.getProspectoOperacion().getIdProsOper(), 1L);
					if (fmatfTCotizacionSeguro != null)
						forma.setIdCotizacionMultiple(fmatfTCotizacionSeguro.getIdCotizacionBroker());
					else
						forma.setIdCotizacionMultiple(forma.getCotiza().getCotizaDB().getIdCotizacion());
				}

				// Guardar cotizacion seguros nuevo modelo
				segurosManejador.guardarEnCotizacionSeguro(forma.getProspectoOperacion().getIdProsOper(), forma);

				
				
				manejador.setFacturacion(forma);

				if (!forma.isSeguroGratis()) {
					VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ",
							Long.valueOf(forma.getIdProsOper()));
					guardarComisionInteresTotal(new Long(forma.getIdProsOper()), vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion(), cveTarifa, forma);
					if (forma.getCotiza() != null && forma.getCotiza().getCotizaDB() != null && forma.getCotiza().getCotizaDB().getIdCotizacion() != null) {
						
							Double importeSeguroVida = 0.0;
							Double importeSeguroAuto = 0.0;
						
							if(!forma.getListAccFinan().isEmpty()){
								for (AccesorioFinanciableBean element : forma.getListAccFinan()) {
									if(AccesoriosFinanciados.SEGURO_VIDA.getIdAcc().equals(element.getCatAccesoriosFinanciados().getIdAccesorioFinanciado())){
										importeSeguroVida = Parser.mkDouble(element.getMonto());
									}
									if(AccesoriosFinanciados.SEGURO_AUTO.getIdAcc().equals(element.getCatAccesoriosFinanciados().getIdAccesorioFinanciado())){
										importeSeguroAuto = Parser.mkDouble(element.getMonto());
									}		
									if(AccesoriosFinanciados.SEGURO_ESPECIAL.getIdAcc().equals(element.getCatAccesoriosFinanciados().getIdAccesorioFinanciado())){
										Double seguroExternoMonto = Parser.mkDouble(element.getMonto());
										if(seguroExternoMonto > 0.0){
											seguroExterno = true;
										}else{
											seguroExterno = false;
										}
									}	
								}
							}
							if(forma.isSeguroGratis()){
								seguroGratis = true;
							}else{
								seguroGratis = false;
							}
							
							boolean seguroContado = false;//despues de guardar
							VwProsAccesoriosFinanciados vwProsAccesoriosFinanciados = (VwProsAccesoriosFinanciados) siafaManejador.findUniqueByProperties(VwProsAccesoriosFinanciados.class, "idProsOper = ? ",forma.getProspectoOperacion().getIdProsOper());
							List<ResidenciaMovtosCotizacion> residenciaMovtosCotizacionList = (List<ResidenciaMovtosCotizacion>) siafaManejador.findByProperties(ResidenciaMovtosCotizacion.class, " id.catOpcionesAccesorios.idOpcionAccesorio = 3 and catFormaLiquidacion.idFormaLiquidacion = 2 and id.cotizaciones.idCotizacion = ? ",vwProsAccesoriosFinanciados.getCotizaciones().getIdCotizacion());

							if(!residenciaMovtosCotizacionList.isEmpty()){
								seguroContado = true;
							}else{
								seguroContado = false;
							}
							
							
						Double cat = cat2015Manejador.mkCatOpGenerico(forma.getCotiza().getCotizaDB().getIdCotizacion(), new Date(),null,forma.getIsTipoSeguro(),importeSeguroVida,importeSeguroAuto,seguroExterno,seguroGratis,seguroContado);
						cat = FormatNumber.porcentaje(cat, 1);
						manejador.guardarCat(Long.valueOf(forma.getIdProsOper()), cat, forma.getCotiza().getCotizaDB().getIdCotizacion());
						System.out.println("------>SOLICITUD: " + forma.getIdProsOper() + " CAT CALCULADO APERTURA: " + cat + "<------");
					}
				}

				forma.setIdCotizacionMultiple(null);

				if (forma.getOp().equals(Mensajes.messages.getMessage("Accion.AltaSal")))// Verifica
																							// y
																							// Actualiza
																							// el
																							// Estatus
																							// de
																							// la
																							// Operacion
				{
					if (!manejador.getCatalogaError().isError())
						forma.setForward("EXITOSAL");
				}

				StatusOperManejador stManage = new StatusOperManejador();
				stManage.verificaOperacion(forma.getProspectoOperacion().getIdProsOper(), forma.getIdUsr());

				if (forma.getIdProsOper() != null) {
					if (!"".equals(forma.getIdProsOper())) {

						ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ?  ",
								Long.valueOf(forma.getIdProsOper()));
						if (forma.isSeguroGratis()) {
							prospectoOperaciones.setSeguroGratis(AperturaConstantes.SEGURO_GRATIS);
							prospectoOperaciones.setFmatfTCatTipoPoliza(new FmatfTCatTipoPoliza());
							if (TipoPolizaCotizador.ANUAL.getDescripcion().equals(forma.getIsTipoSeguro())) {
								prospectoOperaciones.getFmatfTCatTipoPoliza().setIdTipoPoliza(TipoPolizaCotizador.ANUAL.getId());
							}
							if (TipoPolizaCotizador.MULTIANUAL.getDescripcion().equals(forma.getIsTipoSeguro())) {
								prospectoOperaciones.getFmatfTCatTipoPoliza().setIdTipoPoliza(TipoPolizaCotizador.MULTIANUAL.getId());
							}
							if (TipoPolizaCotizador.ANUAL_NIVELADO.getDescripcion().equals(forma.getIsTipoSeguro())) {
								prospectoOperaciones.getFmatfTCatTipoPoliza().setIdTipoPoliza(TipoPolizaCotizador.ANUAL_NIVELADO.getId());
							}
							siafaManejador.guardar(prospectoOperaciones);
						}

						
						if (prospectoOperaciones.getFmatfTCatTipoPoliza() != null) {
							if (prospectoOperaciones.getFmatfTCatTipoPoliza().getDescripcion() != null) {
								forma.setIsTipoSeguro(prospectoOperaciones.getFmatfTCatTipoPoliza().getDescripcion());

//								if ("ANUAL".equals(forma.getIsTipoSeguro())) {
//									forma.setIdTipoSeguro(1L);
//								} else if ("MULTIANUAL".equals(forma.getIsTipoSeguro())) {
//									forma.setIdTipoSeguro(2L);
//								}

							}
						}
						
						
					}
				}
				

				
			//el monto obligatorio de plus key se guarda en cero, se genera observacion
//				if("0.00".equals(forma.getAccFinan(12).getMonto()) 
//						){
//				
////				log.info(forma.getUser().getUsuario() +": Guardando observacion en solicitud "+forma.getSolicitud().getIdProsOper());
//				forma.getCliente().setTipoPersona(new Long(forma.getTipoPersona()));
//				forma.getCliente().setIdPersona(new Long(forma.getIdPersona()));
//				aperturaObservacionesManejador.guardarObservacion(new Long(forma.getIdProsOper()), forma.getCliente(), "AUTORIZACION PARA ELIMINAR LLAVE, RIN Y LLANTA EN FINANCIAMIENTO", forma.getUsr());	
//			}
				CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.COMENTARIOS_COTIZADOR_SUBPRIME);
				if("ACTIVO".equals(catParametros.getValor())){
					guardarObservacionSubprime(Parser.mkLong(forma.getIdProsOper()), forma.getUser(), Parser.mkLong(forma.getTarifas()), Parser.mkDouble(forma.getTotalFinanciar()));
				}
				
//			System.out.println("Termina guardado" + forma.getIdPersona() + "" + forma.getTipoPersona()+"monto"+forma.getAccFinan(10).getMonto());	
			}

		} else {// CARGA INICIAL DE LA PANTALLA

			manejador.mkBean(forma);
			manejador.mkBeanFactura(forma);
			
			String montoLlantaRin = simuladorManejador.buscarCostoAccesorioXId(AperturaConstantes.AccesoriosFinanciados.LLANTA_RIN.getIdAcc().intValue());
			if(montoLlantaRin!=null){
				forma.setMontoLlantaRin(montoLlantaRin);
			}
			
			VwClientesProspecto vcp = new VwClientesProspecto();
			if (forma.getTxtNombreCuenta() == null) {
				vcp = manejador.obtenerNombreCliente(forma.getIdProsOper());
				if (vcp != null) {
					forma.setTxtNombreCuenta(vcp.getNombreCompletoN());
				}
			}

//			ProspectoOperaciones prospectoOperaciones = new ProspectoOperaciones();
//			CotizadorManejador cotiManejador = new CotizadorManejador();
//			prospectoOperaciones = cotiManejador.obtenerTipoPoliza(new Long(forma.getIdProsOper()));
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ?  ",
					Long.valueOf(forma.getIdProsOper()));
			if (forma.getIsTipoSeguro() != null) {
//				if ("ANUAL".equals(forma.getIsTipoSeguro())) {
//					forma.setIdTipoSeguro(1L);
//				}
//				if ("MULTIANUAL".equals(forma.getIsTipoSeguro())) {
//					forma.setIdTipoSeguro(2L);
//				}
				manejador.guardarTipoPoliza(forma);
			}

			if (forma.getIdProsOper() != null) {
				if (!"".equals(forma.getIdProsOper())) {
//					cotiManejador.obtenerTipoPoliza(new Long(forma.getIdProsOper()));
					if (prospectoOperaciones.getFmatfTCatTipoPoliza() != null) {
						if (prospectoOperaciones.getFmatfTCatTipoPoliza().getDescripcion() != null) {
							forma.setIsTipoSeguro(prospectoOperaciones.getFmatfTCatTipoPoliza().getDescripcion());

//							if ("ANUAL".equals(forma.getIsTipoSeguro())) {
//								forma.setIdTipoSeguro(1L);
//							} else if ("MULTIANUAL".equals(forma.getIsTipoSeguro())) {
//								forma.setIdTipoSeguro(2L);
//							}

						}
					}
				}
			}

			// recalcula las cotizaciones anteriores para determinar el correcto
			// saldo inicial
			// if(forma.isClaveMuestraBotonMapfre()){
			if (forma.getIdTipoBroker().equals(TipoBroker.MAPFRE.getId())) {//por el momento solo tenemos Murguia, 4 
				manejador.setCotiza(forma, Parser.mkLong(forma.getMeses()));
			}

			manejador.chgSetVaria(forma);
			/*
			 * @author gerflore
			 * 
			 * @since 06/12/12 Muestra en pantalla si el cliente es exento de
			 * IVA
			 */
//			ProspectoOperaciones prospectoOp = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", Long.valueOf(forma.getIdProsOper()));

			if (AperturaConstantes.SEGURO_GRATIS.equals(prospectoOperaciones.getSeguroGratis())) {

				for (AccesorioFinanciableBean element : forma.getCotiza().getListAccFinan()) {
					if (element != null) {
						if (element.getMonto() != null) {
							if (element.getCatAccesoriosFinanciados() != null) {
								if (AccesoriosFinanciados.SEGURO_ESPECIAL.getIdAcc().equals(element.getCatAccesoriosFinanciados().getIdAccesorioFinanciado())) {
									element.setMonto("0.0");
								}
								if (AccesoriosFinanciados.SEGURO_AUTO.getIdAcc().equals(element.getCatAccesoriosFinanciados().getIdAccesorioFinanciado())) {
									element.setMonto("0.0");
								}
							}
						}
					}
				}
			}

			if (forma.getTipoPersona().equals("1")) {
				if (forma.getIdPersona() != null) {
					Fisicas persona = (Fisicas) siafaManejador.findById(Long.parseLong(forma.getIdPersona()), Fisicas.class);
					// Fisicas persona =
					// fisicaDAO.findById(Long.parseLong(forma.getIdPersona()));
					if (persona.getActividad() != null) {
						forma.setExento(persona.getActividad().toString());
					} else {
						forma.setExento(SiafaConstantes.NO_EXCENTO);
					}

				}
			} else if (forma.getTipoPersona().equals("2")) {
				if (forma.getCotiza().getIva() != null) {
					if (new Long(5L).equals(forma.getCotiza().getIva())) {
						forma.setExento(SiafaConstantes.EXCENTO);// SI
					} else {
						forma.setExento(SiafaConstantes.EXCENTO); // ====> se
																	// coloco
																	// como
																	// (1)para
																	// poner por
																	// default
																	// Exento de
																	// IVA
					}
				}
			}
		}

		if (forma.getMeses() == null)
			forma.setMontoBeneficiaMensual("$0.00");
		else {
			Long plazo = new Long(forma.getMeses());
			forma.setMontoBeneficiaMensual(consultaMontosBeneficia(plazo, forma.getListAccFinan()));
			if (forma.getModelo() != null && !forma.getModelo().equals("") && forma.getTarifas() != null && !forma.getTarifas().equals("") && forma.getTxtUsado() != null
					&& !forma.getTxtUsado().equals("")) {
				String plazos[] = { "", "" };
				plazos = manejador.mkRange(new Long(forma.getModelo()), new Long(forma.getTarifas()), forma.getTxtUsado());
				forma.setIniPlazo(plazos[0]);
				forma.setFinPlazo(plazos[1]);
			}

		}

		manejador.setLstProvs(forma.getListAccFinan());
		manejador.setLstProvsAuto(forma);
		
		
		CatParametros valorHabilita= (CatParametros) siafaManejador.findUniqueByProperty("descripcion", "HABILITA_COTIZADOR", CatParametros.class);
		if(valorHabilita!=null){
			if("SI".equals(valorHabilita.getValor()))
				actualizaListaLocalizadores(forma.getCotiza().getListAccFinan(), forma.getMeses());		
		}
		
		
		
		forma.setListaTipoCta(catManejador.mkTpCta());
		forma.setListaBanco(catManejador.lstBancosbyPropertyNotIn("idBanco", catManejador.obtenIdsBancos()));

		if (forma.getIdProsOper() != null) {
			if (!"".equals(forma.getIdProsOper())) {

				ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ?  ",
						Long.valueOf(forma.getIdProsOper()));
				if (prospectoOperaciones.getNombreAseguradora() != null) {
					
					Double montoAuto= 0.0;//primero despues de  carga inicial
					VwProsAccesoriosFinanciados finan = (VwProsAccesoriosFinanciados) siafaManejador.findUniqueByProperties(VwProsAccesoriosFinanciados.class, "idProsOper = ?  ",
							Parser.mkLong(forma.getIdProsOper()));
					if(finan != null){
						if(finan.getSeguroAuto() >= 0.0){
							montoAuto = finan.getSeguroAuto();
						}
					}
					
					
						if(prospectoOperaciones.getNombreAseguradora() == null){
							if(finan.getSeguroAuto() > 0.0){
									if("Alta".equals(forma.getOp())){
										forma.setNombreAseguradoraTxt("Cotiza nuevamente para obtener la aseguradora en seguros internos ");
										throw new ValidationException("error.validacion", "Cotiza nuevamente para obtener la aseguradora en seguros internos  ", "");
									}
							}
						}else if("".equals(prospectoOperaciones.getNombreAseguradora())){
							if(finan.getSeguroAuto() > 0.0){
									if("Alta".equals(forma.getOp())){
										forma.setNombreAseguradoraTxt("Cotiza nuevamente para obtener la aseguradora en seguros internos ");
										throw new ValidationException("error.validacion", "Cotiza nuevamente para obtener la aseguradora en seguros internos  ", "");
								    }
							}
									
						}else{
							forma.setNombreAseguradoraTxt("Actual Cotizacion con Aseguradora: " + prospectoOperaciones.getNombreAseguradora()+" monto: "+montoAuto);
						}						
							
					
				} else {
					if (TipoBroker.MAPFRE.getId().equals(prospectoOperaciones.getFmatfTCatTipoBroker().getIdTipoBroker()))
						forma.setNombreAseguradoraTxt("Actual Cotizacion con Aseguradora: Mapfre");
					else
						forma.setNombreAseguradoraTxt("");
				}

			}
		}
		CatParametros aplicaFusionSeguroVida = (CatParametros) siafaManejador.findUniqueByProperty("descripcion", "FUSION_VIDA_FUNERARIO", CatParametros.class);

		//segundo despues de carga inicial
		VwProsAccesoriosFinanciados finan = (VwProsAccesoriosFinanciados) siafaManejador.findUniqueByProperties(VwProsAccesoriosFinanciados.class, "idProsOper = ?  ",
				Parser.mkLong(forma.getIdProsOper()));
		if(finan == null){ // no hay cotizacion
			String montoPlusKey="0.0";
			montoPlusKey = simuladorManejador.buscarCostoAccesorioXId(AperturaConstantes.AccesoriosFinanciados.PLUS_KEY.getIdAcc().intValue());
			AccesorioFinanciableBean accPlus=getAccesorioFinanBean( forma.getListAccFinan(), AperturaConstantes.AccesoriosFinanciados.PLUS_KEY.getIdAcc().intValue()) ;
			if(accPlus!=null) {
				accPlus.setMonto(montoPlusKey);	
			}
			
			if(!forma.getMontoLlantaRin().isEmpty()){
				
				AccesorioFinanciableBean accLlantaRin=getAccesorioFinanBean( forma.getListAccFinan(), AperturaConstantes.AccesoriosFinanciados.LLANTA_RIN.getIdAcc().intValue()) ;
				accLlantaRin.setMonto(forma.getMontoLlantaRin());
//				forma.getListAccFinan().get(12).setMonto(forma.getMontoLlantaRin());
				
				if(forma.getMontoLlantaRin()!=null )//trae valor actualizado
				{
					if(accPlus!=null) {
						accPlus.setMonto("0.0");	
					}
					
//					forma.getListAccFinan().get(10).setMonto("0.0");//plus key
				}
					
			}
			//aplica para pesonas fisicas
			if (forma.getTipoPersona().equals("1")) {
					
				if(aplicaFusionSeguroVida!=null && "ACTIVO".equals(aplicaFusionSeguroVida.getValor() )){
					forma.setBanSeguroVidaIntegrado(true);
					Double montoIntegrado = new Double(forma.getMontoSeguroVida());
					
					if(montoIntegrado!=0.0) {
						String montoFunerario = simuladorManejador.buscarCostoAccesorioXId(AperturaConstantes.AccesoriosFinanciados.FUNERARIOS.getIdAcc().intValue());
						if(montoFunerario!=null){
							AccesorioFinanciableBean accFunera=getAccesorioFinanBean( forma.getListAccFinan(), AperturaConstantes.AccesoriosFinanciados.FUNERARIOS.getIdAcc().intValue()) ;
							accFunera.setMonto(montoFunerario);
							forma.setTxtMontoAsistFuneraria(montoFunerario);
							
						montoIntegrado = montoIntegrado + new Double(accFunera.getMonto());
						forma.setTxtMontoSeguroVidaIntegrado(montoIntegrado.toString());	
						}else {
							forma.setTxtMontoSeguroVidaIntegrado(montoIntegrado.toString());
						}
					}else {
						forma.setTxtMontoSeguroVidaIntegrado(montoIntegrado.toString());
					}
				}
			}
			String carCover = simuladorManejador.buscarCostoAccesorioXId(AperturaConstantes.AccesoriosFinanciados.CAR_COVER.getIdAcc().intValue());
			if(carCover!=null){
				AccesorioFinanciableBean accLlantaCarCover=getAccesorioFinanBean( forma.getListAccFinan(), AperturaConstantes.AccesoriosFinanciados.CAR_COVER.getIdAcc().intValue()) ;
				accLlantaCarCover.setMonto(carCover);
			}
			
		}else {
//			forma.getPlazoSegMaxVida()
			
			if(finan.getSeguroVida()== 2499) {//ya tenia cotizacion con precio anterior
				forma.setPlazoSegMaxVida("99");
				forma.setMontoSeguroVida(finan.getSeguroVida().toString());
				forma.setExcepcionEdadVida(false);
			}
			
			FmatfTSeguroAccFusionados seguroFusionado = null;//new FmatfTSeguroAccFusionados();
			FmatfTSeguroAccFusionadosId idSeguroFusionado = new FmatfTSeguroAccFusionadosId(new Long(forma.getIdProsOper()), 14L);
			
			if(aplicaFusionSeguroVida!=null && "ACTIVO".equals(aplicaFusionSeguroVida.getValor() )){
				seguroFusionado = (FmatfTSeguroAccFusionados) siafaManejador.findById(idSeguroFusionado, FmatfTSeguroAccFusionados.class);
				
				Double montoIntegrado = finan.getSeguroVida() + finan.getAsistenciaFuneraria();
				forma.setTxtMontoSeguroVidaIntegrado(montoIntegrado.toString());
 
				if(seguroFusionado== null) {//No aplica fusion
					forma.setBanSeguroVidaIntegrado(false);
				}else {
					forma.setBanSeguroVidaIntegrado(true);
					
				}
			}
			String valor = simuladorManejador.buscarCostoAccesorioXId(AperturaConstantes.AccesoriosFinanciados.FUNERARIOS.getIdAcc().intValue());
			forma.setTxtMontoAsistFuneraria(valor);
			
			

		}

		List<CatIva> catalogoIVA = impuestosManejador.consultarCatalogoIVAActivo(new Date(), forma.getTipoCartera());
		List<ClaveDescripcion> listaIVA = new ArrayList<ClaveDescripcion>();
		for (CatIva catIva : catalogoIVA) {
			listaIVA.add(new ClaveDescripcion(catIva.getCveIva(), catIva.getValor().toString()));
		}
		forma.setListaIva(listaIVA);

		if (forma.getProspectoOperacion() != null) {
			if (forma.getProspectoOperacion().getIdProsOper() != null) {
				if (forma.getProspectoOperacion().getDatosPerNiveles() != null) {
					if (forma.getProspectoOperacion().getDatosPerNiveles().getIdDatosPerNivel() != null) {
						ProspectoOperaciones prospectoOpe = (ProspectoOperaciones) siafaManejador
								.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", new Long(forma.getIdProsOper()));
						RelUsuarioNivel relUsuarioNivel = (RelUsuarioNivel) siafaManejador.findUniqueByProperties(RelUsuarioNivel.class, "idDatosPerNivel = ? ", prospectoOpe.getDatosPerNiveles()
								.getIdDatosPerNivel());
						forma.setListaTarifas(consultasTarifasManejador.consultarTarifasCotizador(Parser.mkLong(forma.getIdProsOper()),
								new CatUsuarios(relUsuarioNivel.getCatUsuarios().getIdUsuario())));
					}
				}
			}
		}

		if (forma.getListaTarifas().size() == 0) {
			manejador.catalogaSiafaMsgParam("msg.noTarifas");
		}
		
		forma.setOp("");
		MenuAperturaManejador menuManejador = new MenuAperturaManejador();
		session.setAttribute("menuPrincipal",menuManejador.menuPrincipal(Parser.mkLong(forma.getIdProsOper()), Parser.mkLong(forma.getIdPersona()), "cotizador", request.getContextPath(), forma.getTipoPersona()));
		session.setAttribute("subMenu", menuManejador.subMenuOperacion(Parser.mkLong(forma.getIdProsOper()), request.getContextPath(), "cotizador"));
		
		if (manejador.getCatalogaError().isError()) {
			saveErrors(request, ((ActionErrors) manejador.getCatalogaError().getErrores()));
			forma.setTotalFinanciar("0");
			forma.setForward("FALLA");
		}
		if (!((ActionMessages) manejador.getCatMensaje().getMensajes()).isEmpty()) {
			saveMessages(request, ((ActionMessages) manejador.getCatMensaje().getMensajes()));
		}

		if (op != null) {
			if (op.equals(Mensajes.messages.getMessage("Accion.Alta")) || op.equals(Mensajes.messages.getMessage("Accion.AltaSal"))) {

				VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ",
						Long.valueOf(forma.getIdProsOper()));
				if (vwProsVehiculoCotizacion != null) {
					if (vwProsVehiculoCotizacion.getCotizaciones() != null) {
						if (vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion() != null) {
							Cotizaciones cotizaciones = (Cotizaciones) siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones()
									.getIdCotizacion());
							if (forma.isSeguroGratis()) {
								if (forma.getCotiza() != null && forma.getCotiza().getCotizaDB() != null && forma.getCotiza().getCotizaDB().getIdCotizacion() != null) {
									
									
									Double importeSeguroVida = 0.0;
									Double importeSeguroAuto = 0.0;
								
									if(!forma.getListAccFinan().isEmpty()){
										for (AccesorioFinanciableBean element : forma.getListAccFinan()) {
											if(AccesoriosFinanciados.SEGURO_VIDA.getIdAcc().equals(element.getCatAccesoriosFinanciados().getIdAccesorioFinanciado())){
												importeSeguroVida = Parser.mkDouble(element.getMonto());
											}
											if(AccesoriosFinanciados.SEGURO_AUTO.getIdAcc().equals(element.getCatAccesoriosFinanciados().getIdAccesorioFinanciado())){
												importeSeguroAuto = Parser.mkDouble(element.getMonto());
											}					
											
											if(AccesoriosFinanciados.SEGURO_ESPECIAL.getIdAcc().equals(element.getCatAccesoriosFinanciados().getIdAccesorioFinanciado())){
												Double seguroExternoMonto = Parser.mkDouble(element.getMonto());
												if(seguroExternoMonto > 0.0){
													seguroExterno = true;
												}else{
													seguroExterno = false;
												}
											}	
											
										}
									}
									
									
									if(forma.isSeguroGratis()){
										seguroGratis = true;
									}else{
										seguroGratis = false;
									}
									//tercero despues de carga inicial
									boolean seguroContado = false;
									VwProsAccesoriosFinanciados vwProsAccesoriosFinanciados = (VwProsAccesoriosFinanciados) siafaManejador.findUniqueByProperties(VwProsAccesoriosFinanciados.class, "idProsOper = ? ",Long.valueOf(forma.getIdProsOper()));
									List<ResidenciaMovtosCotizacion> residenciaMovtosCotizacionList = (List<ResidenciaMovtosCotizacion>) siafaManejador.findByProperties(ResidenciaMovtosCotizacion.class, " id.catOpcionesAccesorios.idOpcionAccesorio = 3 and catFormaLiquidacion.idFormaLiquidacion = 2 and id.cotizaciones.idCotizacion = ? ",vwProsAccesoriosFinanciados.getCotizaciones().getIdCotizacion());

									if(!residenciaMovtosCotizacionList.isEmpty()){
										seguroContado = true;
									}else{
										seguroContado = false;
									}
									
									Double cat = cat2015Manejador.mkCatOpGenerico(cotizaciones.getIdCotizacion(), new Date(),null,forma.getIsTipoSeguro(),importeSeguroVida,importeSeguroAuto,seguroExterno,seguroGratis,seguroContado);
									cat = FormatNumber.porcentaje(cat, 1);
									manejador.guardarCat(Long.valueOf(forma.getIdProsOper()), cat);
									System.out.println("------>SOLICITUD: " + forma.getIdProsOper() + "CAT CALCULADO APERTURA: " + cat + "<------");
								}
							}
						}
					}
				}
			}
		}
		
		Long estatusFinal = SiafaConstantes.CERO_LONG;
		if(forma.getIdProsOper() != null) {
			if(!"".equals(forma.getIdProsOper())) {
				ProspectoOperaciones prospectoOperacionesFinal = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", Parser.mkLong(forma.getIdProsOper()));
				estatusFinal = prospectoOperacionesFinal.getCatStatusOperacion().getCveStatus();
				if(indicadorguardar.equals("SE_REGISTRO_GUARDAR_COTIZACION")){
					asignarFechaAutorizaciones(Parser.mkLong(forma.getIdProsOper()), null, estatusFinal);
				}
			}
		}
		
		if(idProsOper != null) {
			if(!"".equals(idProsOper)) {
				FmatftAnualesAdelantados fmatftAnualesAdelantados = (FmatftAnualesAdelantados) siafaManejador.findUniqueByProperties(FmatftAnualesAdelantados.class, "prospectoOperaciones.idProsOper = ?", Parser.mkLong(idProsOper));
				if(fmatftAnualesAdelantados != null) {
					forma.setComboRenovacionAnticipada(fmatftAnualesAdelantados.getAnualidades());
				}
			}
		}
		

		
	}
	public void actualizaListaLocalizadores(List<AccesorioFinanciableBean> listaAccesorios, String plazo){
		List<ClaveDescripcion> listaProveedores= new ArrayList<ClaveDescripcion>();
		for(AccesorioFinanciableBean accesorio: listaAccesorios){
			if("Localizador".equals(accesorio.getCatAccesoriosFinanciados().getDescripcion())){
				for(ClaveDescripcion provLocalizador: accesorio.getProveedores()){
					if(plazo!=null){
						if(provLocalizador.getDescripcion().contains(plazo)){
							listaProveedores.add(provLocalizador);
						}
						if("60".equals(plazo) &&provLocalizador.getDescripcion().contains("48")){
							listaProveedores.add(provLocalizador);
						}	
					}
				}
				accesorio.setProveedores(listaProveedores);
			}
		}
	}
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		CotizadorForm forma = (CotizadorForm) baseForm;
		if (StringUtils.isNotBlank(forma.getIdProsOper())); {
			consultarSeguroGratis(forma);
			FmatfTCotizacionSeguro fmatfTCotizacionSeguro = segurosManejador.obtenerUltimaCotizacionSeguro(Parser.mkLong(forma.getIdProsOper()), 1L);
			if (fmatfTCotizacionSeguro != null){
				forma.setDerechoPoliza(fmatfTCotizacionSeguro.getDerechoPoliza());
				forma.setPrimaNeta(fmatfTCotizacionSeguro.getPrimaNeta());
				forma.setIvaPrimaNeta(fmatfTCotizacionSeguro.getIva());
			}
		}
		
		if(forma.getIdProsOper() != null) {
			if(!"".equals(forma.getIdProsOper()) ) {
				setearNumeroCuentaAgencia(forma,  Parser.mkLong(forma.getIdProsOper()));
			}
		}		
		
		
	}
	
	

	/**
	 * obtiene el tipo de broker que se opera
	 * 
	 * @param forma
	 * @throws FinanMadridException
	 */
	private void obtenerTipoBroker(CotizadorForm forma) throws FinanMadridException {
		try {
			if (forma.getIdProsOper() != null) {
				if (!"".equals(forma.getIdProsOper())) {
					ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ?  ",
							Long.valueOf(forma.getIdProsOper()));
					forma.setIdTipoBroker(prospectoOperaciones.getFmatfTCatTipoBroker().getIdTipoBroker());
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * setea el idCotizacionMultiple cuando se realize una modificacion en los
	 * parametros del llamado de WS de lorant para garantizar tener el ultimo
	 * idCotizacion de lorant, debido a que se requiere en la capa persistente
	 * un nuevo idCotizacion
	 * 
	 * @param idProsOper
	 * @param forma
	 * @throws FinanMadridException
	 */
	private boolean consultaUsoIdCotizacionReserva(Long idProsOper, CotizadorForm forma) throws FinanMadridException {
		try {
			Double insolutoBD = 0.0;
			Double insolutoForma = 0.0;
			if (idProsOper != null && forma.getMeses() != null) {
				VwProsAccesoriosFinanciados vwProsAccesoriosFinanciados = (VwProsAccesoriosFinanciados) siafaManejador.findUniqueByProperties(VwProsAccesoriosFinanciados.class, "idProsOper = ?  ",
						idProsOper);
				insolutoBD = vwProsAccesoriosFinanciados.getAccesorios() + vwProsAccesoriosFinanciados.getComisionApertura() + vwProsAccesoriosFinanciados.getGarantiaExtendida()
						+ vwProsAccesoriosFinanciados.getAuto() + vwProsAccesoriosFinanciados.getLocalizador() + vwProsAccesoriosFinanciados.getAsistenciaIntegral()
						+ vwProsAccesoriosFinanciados.getGarantiaEstetica()+vwProsAccesoriosFinanciados.getPlusKey()+vwProsAccesoriosFinanciados.getCeroDeducible()
						+ vwProsAccesoriosFinanciados.getLlantaRin();

				if (forma.isSeguroGratis()) {
					return true;
				}

				for (AccesorioFinanciableBean element : forma.getCotiza().getListAccFinan()) {

					if (!new Long(2L).equals(element.getCatAccesoriosFinanciados().getIdAccesorioFinanciado())) {
						if (!new Long(3L).equals(element.getCatAccesoriosFinanciados().getIdAccesorioFinanciado())) {

							insolutoForma += obtenerSaldos(element.getMonto());
							System.out.println("dato: " + element.getMonto());

						}
					}
				}

				if (!insolutoBD.equals(insolutoForma)) {
					return true;
				}

				VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ?  ", idProsOper);
				Cotizaciones cotizaciones = (Cotizaciones) siafaManejador
						.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ?  ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());

				CatIva catIva = (CatIva) siafaManejador.findUniqueByProperties(CatIva.class, "cveIva = ?  ", cotizaciones.getCatIva().getCveIva());

				if (!new Long(forma.getPlazo()).equals(cotizaciones.getPlazo())) {
					return true;
				}
				CatIva catIvaForma = (CatIva) siafaManejador.findUniqueByProperties(CatIva.class, "cveIva = ?  ", new Long(forma.getIva()));

				if (!catIvaForma.getValor().equals(catIva.getValor())) {
					return true;
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	/**
	 * obtiene la lista de informacion correspondiente al WS de lorant
	 * 
	 * @param idProsOper
	 * @param forma
	 * @throws FinanMadridException
	 */
	private void consultaMultiCotizacion(Long idProsOper, CotizadorForm forma) throws FinanMadridException {
		try {
			String nombreAseguradora = "";
			String nombrePaquete = "";

			if (idProsOper != null && forma.getMeses() != null) {
				List<MultiCotizacionBean> lista = (List<MultiCotizacionBean>) multiCotizadorWsManejador.consultarMultiCotizacion(idProsOper, new Integer(forma.getMeses()),
						obtenerSaldos(forma.getImporte()), forma.getIva(), obtenerSaldoInsolutoSinSeguros(forma), forma.getIsTipoSeguro());

				ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ?  ", idProsOper);
				if (prospectoOperaciones != null) {
					if (prospectoOperaciones.getNombreAseguradora() != null && prospectoOperaciones.getNombrePaquete() != null) {
						nombreAseguradora = prospectoOperaciones.getNombreAseguradora();
						nombrePaquete = prospectoOperaciones.getNombrePaquete();
						forma.setNombreAseguradora(nombreAseguradora);
						forma.setNombrePaquete(nombrePaquete);
					}

					for (MultiCotizacionBean element : lista) {
						if (nombreAseguradora.equals(element.getNombreAseguradoraBean()) && nombrePaquete.equals(element.getPaqueteAseguradoraBean())) {
							forma.getAccFinan(1).setMonto(element.getSeguroVidaAseguradoraBean().toString());

							float montoSegExt = Float.valueOf(forma.getAccFinan(7).getMonto());
							if (montoSegExt > 0) {
								// cuando se captura el seguro externo se setea
								// a cero el seguro del auto
								forma.getAccFinan(2).setMonto("0.00");
							} else {
								forma.getAccFinan(2).setMonto(element.getPrimaTotalAseguradoraBean().toString());

							}
							forma.setIdCotizacionMultiple(element.getIdCotizacionAseguradoraBean());
							forma.setDerechoPoliza(element.getDerechoAseguradoraBean());
							// forma.setIdCotizacionReserva(element.getIdCotizacionAseguradoraBean());
							forma.setCotizacionLorant(element);
						}

					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * 
	 * @param importeInicial
	 * @return
	 * @throws FinanMadridException
	 */
	private Double obtenerSaldoInsolutoSinSeguros(CotizadorForm forma) throws FinanMadridException {
		try {
			Double importeTotal = 0.0;
			if (forma.getCotiza() != null) {
				if (!forma.getCotiza().getListAccFinan().isEmpty()) {
					for (AccesorioFinanciableBean element : forma.getCotiza().getListAccFinan()) {
						if (!new Long(2L).equals(element.getCatAccesoriosFinanciados().getIdAccesorioFinanciado())) {
							if (!new Long(3L).equals(element.getCatAccesoriosFinanciados().getIdAccesorioFinanciado())) {
								if (!new Long(8L).equals(element.getCatAccesoriosFinanciados().getIdAccesorioFinanciado())) {
									importeTotal += obtenerSaldos(element.getMonto());
								}
							}
						}
					}
				}
			}
			return importeTotal;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	/**
	 * 
	 * @param importeInicial
	 * @return
	 * @throws FinanMadridException
	 */
	private Double obtenerSaldos(String importeInicial) throws FinanMadridException {
		try {
			String importe = "";
			importe = importeInicial.replace('$', ' ').replace(',', ' ').trim();
			importe = importe.replace(" ", "");
			Double importeDouble = new Double(importe);
			return importeDouble;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	/**
	 * consulta de seguro gratis[setear la pantalla de cotizador con radio]
	 * 
	 * @param forma
	 * @throws FinanMadridException
	 */
	private void consultarSeguroGratis(CotizadorForm forma) throws FinanMadridException {
		try {
			ProspectoOperaciones prospectoOp = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", Long.valueOf(forma.getIdProsOper()));
			if (prospectoOp != null) {
				if (prospectoOp.getSeguroGratis() != null) {
					if (AperturaConstantes.SEGURO_GRATIS.equals(prospectoOp.getSeguroGratis())) {
						forma.setSeguroGratis(true);
					} else {
						forma.setSeguroGratis(false);
					}
				}
			}
			// forma.setSeguroGratis(true);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * 
	 * @param forma
	 * @throws FinanMadridException
	 */
	private void guardarTipoFinanciamientoVida(CotizadorForm forma) throws FinanMadridException {
		try {
			if (StringUtils.isNotBlank(forma.getIdProsOper())) {
				String validadorParam = ParametrosSistema.obtenerValor(IndiceParametros.VALIDADOR_TIPO_FINANCIAMIENTO);
				if (SiafaConstantes.NO_ACTIVO.equals(validadorParam)) {
					manejador.guardarTipoFinanciamientoVida(Long.valueOf(forma.getIdProsOper()), TipoFinanciamiento.MULTIANUAL.getId());
				} else if (SiafaConstantes.ACTIVO.equals(validadorParam)) {
					manejador.guardarTipoFinanciamientoVida(Long.valueOf(forma.getIdProsOper()), TipoFinanciamiento.ANUALIZADO.getId());
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * obtiene la categoria que se pasara al WS de diebold
	 * 
	 * @param forma
	 * @return
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	private List<DocumentumBean> getListDocumentos(BaseForm form) throws Exception {
		CotizadorForm forma = (CotizadorForm) form;
 
//		CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ?  ", AperturaConstantes.DOCUMENTUM_SOLICITUD_ACTIVO);
		String documentumActivoParam = ParametrosSistema.obtenerValor(IndiceParametros.DOCUMENTUM_SOLICITUD_ACTIVO);

		String contrato = forma.getIdProsOper().trim();
//		if ("S".equals(catParametros.getValor())) {
		if (SiafaConstantes.ACTIVO.equals(documentumActivoParam)) {
			contrato = forma.getIdProsOper().trim();
		}
		VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ?  ", new Long(forma.getIdProsOper()));

		
		
		List<DocumentumBean> lstDocum = null;
		
		CatParametros catParametrosExpedientes = (CatParametros)  siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_EXPEDIENTES_CIBANCO);
		if("ACTIVO".equals(catParametrosExpedientes.getValor())){
		
			List<FmatFtExpedienteCibanco> fmatFtExpedienteCibancoLista = (List<FmatFtExpedienteCibanco>) siafaManejador.findByProperties(FmatFtExpedienteCibanco.class, "prospectoOperaciones.idProsOper = ? ",Parser.mkLong(forma.getIdProsOper()));
			if(!fmatFtExpedienteCibancoLista.isEmpty()) {
				lstDocum = expedientesManejador.consultarExpedientesCiBanco(contrato, vwClientesProspecto.getRfc(), forma.getUser());
			}else{
				lstDocum = expedientesManejador.consultarExpedientes(contrato, vwClientesProspecto.getRfc(), forma.getUser());
			}
		
		}else {
			lstDocum = expedientesManejador.consultarExpedientes(contrato, vwClientesProspecto.getRfc(), forma.getUser());
			
		}
		
		Collections.sort(lstDocum);

		return lstDocum;
	}

	/**
	 * si es verdadero falta identificacion y buro, o alguno de los dos
	 * 
	 * @param validaExpedienteBean
	 * @param forma
	 * @return
	 * @throws FinanMadridException
	 */
	private boolean validacionExpedientes(List<DocumentumBean> validaExpedienteBean, CotizadorForm forma) throws FinanMadridException {
		try {
			boolean IDENTIFICACION_RFC = false;
			boolean BURO = false;
			if (!validaExpedienteBean.isEmpty()) {
				for (DocumentumBean elemento : validaExpedienteBean) {
					if ("REGI_I".equals(elemento.getCategoria())) {
						IDENTIFICACION_RFC = true;
					} else if ("REGI_BU".equals(elemento.getCategoria())) {
						BURO = true;
					}
				}
			}

			if (IDENTIFICACION_RFC == true && BURO == true) {
				forma.setLeyendaDocumentosFaltantes("");
				return false;
			} else if (IDENTIFICACION_RFC == true && BURO == false) {
				forma.setLeyendaDocumentosFaltantes(" Buro");
				return true;
			} else if (IDENTIFICACION_RFC == false && BURO == true) {
				forma.setLeyendaDocumentosFaltantes(" Identificación");
				return true;
			} else if (IDENTIFICACION_RFC == false && BURO == false) {
				forma.setLeyendaDocumentosFaltantes(" Identificación y Buro");
				return true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	/**
	 * validación para no cotizar con tarifa de empleados por no seleccionar la
	 * opcion de empleado finanmadrid en la apertura de crédito En caso de
	 * devolver true, no se realizará la validación
	 * 
	 * @param forma
	 * @throws FinanMadridException
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	private boolean consultarTarifasEmpleados(CotizadorForm forma) throws FinanMadridException {
		try {
			CatParametros tarifaEmpleados = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.TARIFA_EMPLEADOS);
			if (tarifaEmpleados.getValor() != null) {
				final String[] tarifasDefinidasBD = tarifaEmpleados.getValor().split(",");
				List<Prospecto> prospectoList = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class,
						"id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 3 and statusActivo = 'S' ", new Long(forma.getIdProsOper()));
				for (Prospecto element : prospectoList) {
					Empleos empleos = (Empleos) siafaManejador.findUniqueByProperties(Empleos.class, "idEmpleo = ?  ", element.getId().getIdAccesorio());
					for (int i = 0; i < tarifasDefinidasBD.length; i++) {
						if (tarifasDefinidasBD[i].equals(forma.getTarifas())) {
							if (TipoClienteEmpleado.NO.getId().equals((empleos.getFmatfTCatClienteEmpleado().getIdClienteEmpleado()))) {
								return true;
							}
						}
					}
				}
			}
		} catch (FinanMadridException e) {
			System.out.println("Seleccionar empleado de Finanmadrid en DATOS LABORAL");
		}
		return false;
	}

	public String consultaMontosBeneficia(Long plazo, List<AccesorioFinanciableBean> lista) throws Exception {

		try {
			FmatfTCatCostoAintegral costoAsistencia = new FmatfTCatCostoAintegral();
			String costo = "$0.0";
			for (AccesorioFinanciableBean element : lista) {
				if (new Long(9L).equals(element.getCatAccesoriosFinanciados().getIdAccesorioFinanciado())) {
					if (obtenerSaldos(element.getMonto()) > 0) {
						costoAsistencia= simuladorManejador.buscaAsistIntegral(plazo);
						if (costoAsistencia != null)
							costo = "$" + costoAsistencia.getCostoMensualTotal().toString();
					}
				}
			}

			return costo;
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}
	
	
	@SuppressWarnings("unchecked")
	private boolean validarTarifaComisionApertura(Long tarifa, Long idProsOper,List<AccesorioFinanciableBean> lista)throws FinanMadridException{
	boolean dato = false;	
		for (AccesorioFinanciableBean element : lista) {
			if(AccesoriosFinanciados.COMISION_APERTURA.getIdAcc().equals(element.getCatAccesoriosFinanciados().getIdAccesorioFinanciado())){
				//CondicionesTarifa condicionesTarifa = (CondicionesTarifa) siafaManejador.findUniqueByProperties(CondicionesTarifa.class, "catTarifas.cveTarifa = ?  ", tarifa);
				List<CondicionesTarifa> condicionesTarifaList = (List<CondicionesTarifa>) siafaManejador.findByProperties(CondicionesTarifa.class, "catTarifas.cveTarifa = ? ",tarifa);
				if(!condicionesTarifaList.isEmpty()){
					for (CondicionesTarifa elemento : condicionesTarifaList) {
						if(elemento.getComisionApertura() > 0.0 && new Double(0.0).equals(new Double(element.getMonto()))  ){
							dato = true; 
						}
					}
				}
			}
		}
		return dato;
	}
	
	private String consultarMontoSeguroVida(Long idOper) throws FinanMadridException {
		
		String seguroVida ="0.0";;
		String strRespuesta = "";
		try {
			int respuesta=simuladorManejador.buscarTipoSegVidaXEdad(Long.valueOf(idOper));
			
			if(respuesta == 0) {
				seguroVida =simuladorManejador.consultarMontoSeguroVida();
			}else if(respuesta >0 && respuesta < 99) {
				seguroVida =simuladorManejador.consultarMontoSeguroVidaExcepcion();
			}else if(respuesta == 99) {
				seguroVida = "0.0";//
			}
			strRespuesta = respuesta+","+seguroVida;
			
			if (seguroVida!=null && !"".equals(seguroVida)) {
				return strRespuesta;
			}
		} catch (Exception e) {
			System.err.println(e.getMessage());
			System.out.println("Error al consultar Seguro de Vida");
		}
		return strRespuesta;
	}
	
	
	private void asignarComisionXapertura(CotizadorForm forma) throws FinanMadridException{
		try {
			CondicionesTarifa conTar = (CondicionesTarifa) siafaManejador.findUniqueByProperties(CondicionesTarifa.class, "catTarifas.cveTarifa = ? and ? between plazoInicial and plazoFinal", new Long(forma.getTarifas()), new Long(forma.getMeses()));
			CatIva ci = (CatIva) vehiculosManejador.findCatIva(new Long(forma.getIva()));
			double comision = 0.0;
			for (AccesorioFinanciableBean element : forma.getListAccFinan()) {
				if(AccesoriosFinanciados.AUTO.getIdAcc().equals(element.getCatAccesoriosFinanciados().getIdAccesorioFinanciado())){
					comision = Parser.round((1 + ci.getValor()) * conTar.getComisionApertura() * new Double(element.getMonto()) / 100);
				}
				if(AccesoriosFinanciados.COMISION_APERTURA.getIdAcc().equals(element.getCatAccesoriosFinanciados().getIdAccesorioFinanciado())){
					element.setMonto(comision+"");
				}
			}
			
		} catch (FinanMadridException e) {
			System.out.println("Asignar comisión por apertura");
		}
	}
	
	
	/**
	 * GUARDA EN COTIZACIONES DATOS DE REFERENCIA INICIAL QUE SE CALCULARON EN RCOTIZA PARA LA COMISION DE INTERES
	 * @param idProsOper
	 * @param idCotizacion
	 * @param cveTarifa
	 * @param forma
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	private void guardarComisionInteresTotal(Long idProsOper, Long idCotizacion, Long cveTarifa,CotizadorForm forma) throws Exception {
		Double comision = 0.0;
		Double iva = 0.0;
		Cotizaciones cotizaciones = null;
		FmatfTRelCarenciaTarifa fmatfTRelCarenciaTarifa = 
				(FmatfTRelCarenciaTarifa) siafaManejador.findUniqueByProperties(FmatfTRelCarenciaTarifa.class, "id.catTarifas.cveTarifa = ? ", new Long(cveTarifa));
		if(idCotizacion!= null){
			cotizaciones = (Cotizaciones) siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", idCotizacion);
		}	
		
		List<FmatfTBitComisionInteres> fmatfTBitComisionInteresListaEliminar = 
				(List<FmatfTBitComisionInteres>) siafaManejador.findByProperties
				(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? order by recibo asc ",idProsOper);
			if(fmatfTRelCarenciaTarifa!=null){
				if( fmatfTRelCarenciaTarifa.getId().getFmatfTCatCarenciaPlazo().getIdCarenciaPlazo()!=null){
					forma.setPlazoCarencia(fmatfTRelCarenciaTarifa.getId().getFmatfTCatCarenciaPlazo().getIdCarenciaPlazo().intValue());
					if(cotizaciones!= null){
						cotizaciones.setPlazoCarencia(fmatfTRelCarenciaTarifa.getId().getFmatfTCatCarenciaPlazo().getIdCarenciaPlazo());
					}
				}
				
				if(!fmatfTBitComisionInteresListaEliminar.isEmpty()){
					for (FmatfTBitComisionInteres element : fmatfTBitComisionInteresListaEliminar) {
						comision += element.getComision();
						iva += element.getIva_comision();
					}
				}
				Date fechaEntradaCarencia = null;
				if(!fmatfTBitComisionInteresListaEliminar.isEmpty()){
					for (FmatfTBitComisionInteres element : fmatfTBitComisionInteresListaEliminar) {
						forma.setComision(element.getComision());
						forma.setIvaComision(element.getIva_comision());
						fechaEntradaCarencia = element.getFechaEntrada();
						break;
					}
				}

				if(cotizaciones!= null){
					cotizaciones.setComisionInteresTotal(Parser.round6(comision));
					cotizaciones.setComisionIvaTotal(Parser.round6(iva));
					cotizaciones.setOriginalComisionInteres(Parser.round6(comision));
					cotizaciones.setOriginalComisionIva(Parser.round6(iva));
					cotizaciones.setFechaInicioCarencia(fechaEntradaCarencia);
					siafaManejador.guardar(cotizaciones);
				}
				
			}else{
				if(!fmatfTBitComisionInteresListaEliminar.isEmpty()){
					for (FmatfTBitComisionInteres element : fmatfTBitComisionInteresListaEliminar) {
						siafaManejador.eliminar(element);
					}
				}
			}
			
	}
	
	/**
	 * guardar observacion en caso de:
	 * 1.- analsis sea subprime y comercial sea plan normal
	 * 2.- analsis sea normal y comercial sea plan subprime con importe a financiar mayor a 800,000 pesos
	 * @param idProsOper
	 * @param catUsuarios
	 * @param cveTarifa
	 * @param importeFinanciar
	 */
	@SuppressWarnings("unchecked")
	private void guardarObservacionSubprime(Long idProsOper, CatUsuarios catUsuarios,Long cveTarifa, Double importeFinanciar){
		
		VwClientesProspecto vwClientesProspecto;
		ProspectoOperaciones prospectoOperaciones;
		Double importeFinanciadoMinimo = 800000.0;
		try {
			FmatfTrelSubprimeTarifa fmatfTrelSubprimeTarifa =(FmatfTrelSubprimeTarifa) siafaManejador.findUniqueByProperties(FmatfTrelSubprimeTarifa.class, "prospectoOperaciones.idProsOper = ?", idProsOper);
			if(fmatfTrelSubprimeTarifa != null){
				List<RelTarifaVariante> relTarifaVariante = (List<RelTarifaVariante>) siafaManejador.findByProperties(RelTarifaVariante.class, "id.cveTarifa = ? and id.catVariantes.idVariante = 4 ",cveTarifa);
				if(relTarifaVariante.isEmpty()){
					vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ?  ", idProsOper);
					prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", idProsOper);
					ObservacionOperaciones observacionOperaciones = observacion(
							"REVISAR CONDICIONES A PLAN SUBPRIME", catUsuarios.getUsuario(), "", "", "", "", "", "");
					Prospecto prospecto = new Prospecto(prospectoOperaciones, vwClientesProspecto.getIdPersona(), vwClientesProspecto.getTp(), null, TipoAccesorio.OBSERVACIONES.getIdLong(), Rol.TITULAR.getIdLong(),
							SiafaConstantes.ACTIVO);
					observacionesManejador.guardarObservaciones(observacionOperaciones, prospecto);
				}
			}
			
			List<RelTarifaVariante> relTarifaVariante = (List<RelTarifaVariante>) siafaManejador.findByProperties(RelTarifaVariante.class, "id.cveTarifa = ? and id.catVariantes.idVariante = 4 ",cveTarifa);
			if(!relTarifaVariante.isEmpty()){
				FmatfTrelSubprimeTarifa fmatfTrelSubprimeTarifaDos =(FmatfTrelSubprimeTarifa) siafaManejador.findUniqueByProperties(FmatfTrelSubprimeTarifa.class, "prospectoOperaciones.idProsOper = ?", idProsOper);
				if(fmatfTrelSubprimeTarifaDos == null){
					if(importeFinanciar > importeFinanciadoMinimo){
						vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ?  ", idProsOper);
						prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", idProsOper);
						ObservacionOperaciones observacionOperaciones = observacion(
								"REVISAR CONDICIONES DEL PLAN SUBPRIME", catUsuarios.getUsuario(), "", "", "", "", "", "");
						Prospecto prospecto = new Prospecto(prospectoOperaciones, vwClientesProspecto.getIdPersona(), vwClientesProspecto.getTp(), null, TipoAccesorio.OBSERVACIONES.getIdLong(), Rol.TITULAR.getIdLong(),
								SiafaConstantes.ACTIVO);
						observacionesManejador.guardarObservaciones(observacionOperaciones, prospecto);

					}
				}	
			}
			
		} catch (FinanMadridException e) {
			e.printStackTrace();
		}
		
	}
	
	private ObservacionOperaciones observacion(String observacion, String usuario,
			String referenciasPersonales, String referenciasLaborales, String referenciasAval, 
			String referenciasEstudio,String resultadoBuroMoral,String resultadoTelefonicoMoral) 
	throws FinanMadridException{
		try {
			ObservacionOperaciones observacionOperaciones = new ObservacionOperaciones();
			observacionOperaciones.setUsuario(usuario);
			StringBuffer stringBuffer = new StringBuffer();
	
			if (StringUtils.isNotEmpty(observacion)){
				stringBuffer.append(" / COMENTARIOS: " + observacion);
			}
			observacionOperaciones.setObservacion(stringBuffer.toString());
			observacionOperaciones.setReferenciasPersonales(referenciasPersonales);
			observacionOperaciones.setReferenciasLaborales(referenciasLaborales);
			observacionOperaciones.setReferenciasAval(referenciasAval);
			observacionOperaciones.setResultadoEstudioSocio(referenciasEstudio);
			observacionOperaciones.setResultadoBuroMoral(resultadoBuroMoral);
			observacionOperaciones.setResultadoTelefonicoMoral(resultadoTelefonicoMoral);
			
			return observacionOperaciones;	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error al construir la observación");
		}
	}
	
	/**
	 * 
	 * @param provRfc
	 * @param form
	 * @throws FinanMadridException
	 */
	@SuppressWarnings({ "unchecked", "unlikely-arg-type" })
	private void setearNumeroCuentaAgencia(CotizadorForm form, Long idProsOper )  throws FinanMadridException{
		try {
			String numeroCuenta = "";
			Long idProveedor = null;
			
			if(idProsOper != null) {
				if(!"".equals(idProsOper)) {
					VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
					
					if(vwProsVehiculoCotizacion != null) {
						if(vwProsVehiculoCotizacion.getCotizaciones() != null) {
							if(vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion() != null) {
								
								List<RelPagoProveedor> relPagoProveedorList = (List<RelPagoProveedor>) siafaManejador.findByProperties(RelPagoProveedor.class, "id.residenciaMovtosCotizacion.id.cotizaciones.idCotizacion = ? "
										+ "and id.residenciaMovtosCotizacion.id.catOpcionesAccesorios.idOpcionAccesorio in ("+AccesoriosFinanciados.AUTO.getIdAcc()+") ",vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
								if(!relPagoProveedorList.isEmpty()) {
									for (RelPagoProveedor element : relPagoProveedorList) {
										if(element != null) {
											if(element.getId() != null) {
												if(element.getId().getCatProveedores() != null) {
													if(element.getId().getCatProveedores().getIdProveedor() != null) {
														idProveedor = element.getId().getCatProveedores().getIdProveedor();
													}	
												}	
											}
										}
									}
								}
								
								if(idProveedor != null) {
										List<CatProveedores> catProveedoresList = (List<CatProveedores>) siafaManejador.findByProperties(CatProveedores.class, " idProveedor = ? ",idProveedor);
										if(!catProveedoresList.isEmpty()) {
											for (CatProveedores element : catProveedoresList) {
												if(element != null) {
													if(element.getNumCuenta() != null) {
														if(element.getCatBancos() != null) { 
															if(element.getCatBancos().getDescripcion() != null) {
																numeroCuenta =  element.getCatBancos().getDescripcion()+" "+element.getNumCuenta();
															}
														}
													}
												}
											}
									}
								}
								
							}
						}
					}
				}
			}
			form.setNumeroCuentaAgencia(numeroCuenta);
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error setearNumeroCuentaAgencia");
		}
	}
	
	/**
	 * almacena los datos de nivelada que seriviran para tener en mano los datos financiados
	 * @param form
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	private void almacenarMontosMensualidadNivelada(CotizadorForm form, Long idProsOper)  throws FinanMadridException{
		try {
			
			Long numeroTablas = (Parser.mkLong(form.getMeses())/12);
			Long numeroTablasSinReciboUno = numeroTablas -SiafaConstantes.UNO_LONG;
			
			FmatfTCatSeguroVidaPlazo fmatfTCatSeguroVidaPlazo = (FmatfTCatSeguroVidaPlazo) siafaManejador.findUniqueByProperties(FmatfTCatSeguroVidaPlazo.class, 
							"idPlazo = ? ", Parser.mkLong(form.getMeses()));
			
			Double montoTotalVida =  (double)fmatfTCatSeguroVidaPlazo.getPrimaTotal();
			
			if("2".equals(form.getTipoPersona())) {
				montoTotalVida = 0.0;
			}
			
			Double montoTotalAuto =  (form.getImporteSeguroAuto()==null?0.0:form.getImporteSeguroAuto()) + ((form.getMontoSubsecuentes()==null?0.0:form.getMontoSubsecuentes()) * numeroTablasSinReciboUno );

			Double montoTotalVidaSinReciboUno =  (form.getImporteSeguroVida()==null?0.0:form.getImporteSeguroVida()) * numeroTablasSinReciboUno;
			Double montoTotalAutoSinReciboUno =  ((form.getMontoSubsecuentes()==null?0.0:form.getMontoSubsecuentes()) * numeroTablasSinReciboUno );
			
			segurosManejador.guardarMensualidadNivelada(Parser.mkLong(form.getIdProsOper()), form.getMontoSubsecuentes(),form.getIsTipoSeguro(),form.getImporteSeguroVida(),form.getImporteSeguroAuto()
					,montoTotalVida,montoTotalAuto,montoTotalVidaSinReciboUno,montoTotalAutoSinReciboUno,form.getDerechoPolizaSubsecuentes(), form.getIvaPolizaSubsecuentes(), form.getPrimaNetaPolizaSubsecuentes());
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error almacenarMontosMensualidadNivelada");
		}
	}
	
	/**
	 * asigna la fecha de asignacion que opera para el modulo de autorizaciones
	 * @param idProsOper
	 * @param estatusAnterior
	 * @param estatusActual
	 * @throws FinanMadridException
	 */
	private void asignarFechaAutorizaciones(Long idProsOper, Long estatusAnterior, Long estatusActual)  throws FinanMadridException{
		try {
					if(EstatusOperacion.INGRESADA.getClave().equals(estatusActual) || EstatusOperacion.RECONCIDERAR.getClave().equals(estatusActual)  ) {
							CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_ASIGNACION_INDIVIDUAL);
							if("ACTIVO".equals(catParametros.getValor())) {
								asignacionSolicitudesManejador.guardarAsignacionDeSolicitudesProcessDetalle(idProsOper);	
							}
					}
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error setearNumeroCuentaAgencia");
		}
	}
	
	/**
	 * coloca variable desde el arranque de la pantalla para determinar si es cliente del banco
	 * @param idProsOper
	 * @param forma
	 * @throws FinanMadridException
	 */
	private void determinarEmpleadoCibancoParaNivelada(Long idProsOper,CotizadorForm forma)  throws FinanMadridException{
		try {
			if(idProsOper != null) {
					Prospecto prospecto = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = 3 and id.catRoles.idRol = 1 and statusActivo = 'S' ", idProsOper);
					if(prospecto != null) {
						
						Empleos empleos = (Empleos) siafaManejador.findUniqueByProperties(Empleos.class, "idEmpleo = ? ", prospecto.getId().getIdAccesorio());
						if(empleos != null) {
							if(SiafaConstantes.UNO_LONG.equals(empleos.getFmatfTCatClienteEmpleado().getIdClienteEmpleado())) {
								forma.setEmpleadoCibancoActivo(false);
							}else if(SiafaConstantes.DOS_LONG.equals(empleos.getFmatfTCatClienteEmpleado().getIdClienteEmpleado())) {
								forma.setEmpleadoCibancoActivo(true);
							}else {
								forma.setEmpleadoCibancoActivo(false);
							}							
						}else {
							forma.setEmpleadoCibancoActivo(false);
						}
					}else {
						forma.setEmpleadoCibancoActivo(false);
					}
			}else {
				forma.setEmpleadoCibancoActivo(false);
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error determinarEmpleadoCibancoParaNivelada");
		}
	}
	
	
	
	private void validarExtraOrdinariosNivelada(CotizadorForm forma, Long idProsOper)  throws FinanMadridException{
		try {
			if(TipoPolizaCotizador.ANUAL_NIVELADO.getDescripcion().equals(forma.getIsTipoSeguro())){
				Double conteoExtra = 0.0;
				if(forma.getCotiza() != null) {
					if(forma.getCotiza().getAmortiza() != null) {
						if(forma.getCotiza().getAmortiza().getPagos() != null) {
							for (PagoBean element : forma.getCotiza().getAmortiza().getPagos()) {
								conteoExtra = conteoExtra + element.getExtra();
							}
						}
					}
				}
				
				if(conteoExtra > 0.0) {
					throw new ValidationException("error.validacion", "El nivelado no acepta pagos extraordinarios.");
				}				
			}
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error validarExtraOrdinariosNivelada");
		}
	}
	protected AccesorioFinanciableBean getAccesorioFinanBean(List<AccesorioFinanciableBean> accs, int tp) {
		for (AccesorioFinanciableBean acc : accs) {
			if (tp == acc.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().intValue())
				return acc;
		}
		return null;
	}
	
	private Boolean validarPrimerReciboConExtraordinario(List<PagoBean> lista)  throws FinanMadridException{
		try {
			int cont = 0;
			if(!lista.isEmpty() ) {
				for (PagoBean element : lista) {
					if(element != null) {
						cont ++;
						if(cont == 1) {
							if(element.getExtra() > 0.0 ) {
								return true;
							}
						}else {
							break;
						}
					}
				}
			}
			return false;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error validarPrimerReciboConExtraordinario");
		}
	}
	
	
	public void setAsignacionSolicitudesManejador( ProcesosService asignacionSolicitudesManejador) {
		this.asignacionSolicitudesManejador = asignacionSolicitudesManejador;
	}
	
	public void setExpedientesManejador(ExpedientesService expedientesManejador) {
		this.expedientesManejador = expedientesManejador;
	}

	public void setMultiCotizadorWsManejador(MultiCotizadorWsService multiCotizadorWsManejador) {
		this.multiCotizadorWsManejador = multiCotizadorWsManejador;
	}

	public void setCat2015Manejador(Cat2015Service cat2015Manejador) {
		this.cat2015Manejador = cat2015Manejador;
	}

	public void setSegurosManejador(SegurosService segurosManejador) {
		this.segurosManejador = segurosManejador;
	}

	public void setConsultasTarifasManejador(ConsultasTarifasService consultasTarifasManejador) {
		this.consultasTarifasManejador = consultasTarifasManejador;
	}

	public void setImpuestosManejador(ImpuestosService impuestosManejador) {
		this.impuestosManejador = impuestosManejador;
	}

	public void setSolicitudConsultasManejador(SolicitudConsultasService solicitudConsultasManejador) {
		this.solicitudConsultasManejador = solicitudConsultasManejador;
	}

	public void setVehiculosManejador(VehiculosService vehiculosManejador) {
		this.vehiculosManejador = vehiculosManejador;
	}


	public void setAperturaObservacionesManejador(
			AperturaObservacionesService aperturaObservacionesManejador) {
		this.aperturaObservacionesManejador = aperturaObservacionesManejador;
	}

	public void setObservacionesManejador(
			ObservacionesService observacionesManejador) {
		this.observacionesManejador = observacionesManejador;
	}

	public void setSimuladorManejador(SimuladorService simuladorManejador) {
		this.simuladorManejador = simuladorManejador;
	}
	
	public void setConsultasAutorizacionesManejador(ConsultasAutorizacionesManejador consultasAutorizacionesManejador) {
		this.consultasAutorizacionesManejador = consultasAutorizacionesManejador;
	}
	
}
