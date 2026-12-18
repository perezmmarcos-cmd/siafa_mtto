/**
 * 
 */
package finanmadrid.dominio.procesos.renovacionSeguros;

import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;

import javax.validation.ValidationException;

import org.apache.commons.lang.StringUtils;
import org.fmm.archivos.carga.Validador;
import org.fmm.dao.SiafaDAO;

import finanmadrid.beans.procesos.renovacionesSeguros.RenovacionesSegurosBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.TipoPolizaCotizador;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.seguros.ConstantesSeguros;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoBroker;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoSeguro;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.cobros.DatosTablaAmortizacionSqlFilter;
import finanmadrid.persistencia.filters.procesos.renovaciones.ConsultaPagosFueraRangoSinSegurosSqlFilter;
import finanmadrid.persistencia.filters.procesos.renovaciones.ConsultaRangosActivosNiveladosSqlFilter;
import finanmadrid.persistencia.filters.procesos.renovaciones.ReglasRenovacionesSegurosSqlFilter;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatFtNiveladaRangosCoberturas;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatfTContingenciaDetalle;
import finanmadrid.persistencia.pojo.FmatftMensualidadNivelada;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlConsultaRangosActivosNivelada;
import finanmadrid.persistencia.pojo.SqlDatosTablaAmortizacion;
import finanmadrid.persistencia.pojo.SqlReglasRenovacionesSeguros;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.seguros.FmatFtCatSegVidaEdad;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatAseguradoraBroker;
import finanmadrid.persistencia.pojo.seguros.FmatfTPolizaSeguros;
import finanmadrid.persistencia.servicios.FilterService;

public class RenovacionesValidador<T> extends Validador<T> {

	private SiafaDAO siafaDAO;
	private FilterService filterService;
	

	public RenovacionesValidador(SiafaDAO siafaDAO, FilterService filterService) {
		super();
		this.siafaDAO = siafaDAO;
		this.filterService = filterService;
	}

	
	@SuppressWarnings("unchecked")
	public void aplicarValidacionesNegocio(T objetoAValidar) throws ValidationException {
		try {
			RenovacionesSegurosBean bean = (RenovacionesSegurosBean) objetoAValidar;

			String contrato = "";
			contrato = Parser.lpad(bean.getContrato().trim(), '0', 13);

			Long idOper = (Long) siafaDAO.findUniqueByProperties(Operaciones.class, UniqueOperation.max("idOper"), "numeroContrato = ? ", contrato);
			

			if(idOper == null) {
				throw new ValidationException("CONTRATO"+ SEPARADOR +bean.getContrato().trim()+" Invalido");
			}

			Long idProsOper = (Long) siafaDAO.findUniqueByProperties(Operaciones.class, UniqueOperation.max("prospectoOperaciones.idProsOper"), "idOper = ? and prospectoOperaciones.catStatusOperacion.cveStatus in (7,8,19,20,23,25,31) ", idOper);
			if(idProsOper == null) {
				throw new ValidationException("CONTRATO"+ SEPARADOR + "No pertenece a la cartera viva");
			}

			//Validación para Reestructuras
			ProspectoOperaciones prospecto = (ProspectoOperaciones) siafaDAO.findUniqueByProperty("idProsOper", idProsOper, ProspectoOperaciones.class);
			if(prospecto != null){
				if(prospecto.getCatStatusOperacion().getCveStatus().equals(31L)){
					FmatFtRelReestructurados rees = (FmatFtRelReestructurados) siafaDAO.findUniqueByProperty("operaciones.idOper", idOper, FmatFtRelReestructurados.class);
					if(rees != null){
						ProspectoOperaciones prosOp = (ProspectoOperaciones)siafaDAO.findUniqueByProperty("idProsOper", rees.getProspectoOperaciones().getIdProsOper(), ProspectoOperaciones.class);
						if(prosOp != null){
							Operaciones oper = (Operaciones)siafaDAO.findUniqueByProperty("prospectoOperaciones.idProsOper", prosOp.getIdProsOper(), Operaciones.class);
							if(oper != null){
								throw new ValidationException("CONTRATO"+ SEPARADOR + "Se encuentra reestructurado, su nuevo contrato es "+oper.getNumeroContrato().trim() +". ");
							}
						}
					}
				}
			}
			
			CatParametros catParametrosVida70 = (CatParametros) siafaDAO.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_EDAD_SEGURO_VIDA);
			if("ACTIVO".equals(catParametrosVida70.getValor())) {
				
				if(TipoSeguro.VIDA.getId().equals(Parser.mkLong(bean.getTipoPoliza().trim()))) {
					Long mesesEdad = SiafaConstantes.CERO_LONG;
					VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaDAO.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", idProsOper);
					
					if(vwClientesProspecto != null) {
						if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())) {
							Fisicas fisicas = (Fisicas) siafaDAO.findUniqueByProperties(Fisicas.class, "idPersona = ? ", vwClientesProspecto.getIdPersona());
							mesesEdad = Parser.getMeses(fisicas.getFechaNacimiento());
							FmatFtCatSegVidaEdad fmatFtCatSegVidaEdad12 = (FmatFtCatSegVidaEdad) siafaDAO.findUniqueByProperties(FmatFtCatSegVidaEdad.class, "plazoMax = ? ", 12L);
							if(mesesEdad >= (fmatFtCatSegVidaEdad12.getEdadMaxRenov()*12)) {
								throw new ValidationException("CONTRATO"+ SEPARADOR + "La edad del cliente rebasa "+fmatFtCatSegVidaEdad12.getEdadMaxRenov()+" años "+contrato +". ");
							}
						}
					}
				}
			}
			
			CatParametros catParametrosCierre = (CatParametros) siafaDAO.findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesSeguros.INDICADOR_CIERRE_ACTIVO_PARA_RENOVACIONES );
			
			if("ACTIVO".equals(catParametrosCierre.getValor())) {
				throw new ValidationException("CONTRATO"+ SEPARADOR + "Se esta operando el cierre contable, intenta renovar el siguiente dia habil "+contrato +". ");
			}
			
			if(prospecto != null) {
				if(prospecto.getFmatfTCatTipoPoliza() != null) {
					if(prospecto.getFmatfTCatTipoPoliza().getIdTipoPoliza() != null) {
						if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospecto.getFmatfTCatTipoPoliza().getIdTipoPoliza())) {
							
							FmatftMensualidadNivelada fmatftMensualidadNivelada = (FmatftMensualidadNivelada) siafaDAO.findUniqueByProperties(FmatftMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
							
							if(TipoSeguro.AUTO.getId().equals(Parser.mkLong(bean.getTipoPoliza().trim()))) {
								if(SiafaConstantes.ACTIVO.equals(fmatftMensualidadNivelada.getModoAutomaticoAuto())) {
									throw new ValidationException("CONTRATO"+ SEPARADOR + "Es Nivelado y esta activado el modo automatico, no se renovara con el modo manual "+contrato +". ");
								}							
							}else if(TipoSeguro.VIDA.getId().equals(Parser.mkLong(bean.getTipoPoliza().trim()))) {
								if(SiafaConstantes.ACTIVO.equals(fmatftMensualidadNivelada.getModoAutomaticoVida())) {
									throw new ValidationException("CONTRATO"+ SEPARADOR + "Es Nivelado y esta activado el modo automatico, no se renovara con el modo manual "+contrato +". ");
								}
							}
							
							String busquedaTipoPoliza = "";
							Long   conteoValidaVigenciaInicial = SiafaConstantes.CERO_LONG;
							Long   conteoValidaVigenciaFinal = SiafaConstantes.CERO_LONG;
							Long   idNivelada = SiafaConstantes.CERO_LONG;
							
							if(TipoSeguro.AUTO.getId().equals(Parser.mkLong(bean.getTipoPoliza().trim()))) {
								busquedaTipoPoliza = "seguroAutoActivo";
							}else if(TipoSeguro.VIDA.getId().equals(Parser.mkLong(bean.getTipoPoliza().trim()))) {
								busquedaTipoPoliza = "seguroVidaActivo";
							}
							
							List<FmatFtNiveladaRangosCoberturas> fmatFtNiveladaRangosCoberturasList = (List<FmatFtNiveladaRangosCoberturas>) siafaDAO.findByProperties(FmatFtNiveladaRangosCoberturas.class
									, "prospectoOperaciones.idProsOper = ? and "+busquedaTipoPoliza+" = 'N' ", idProsOper);
							
							if(!fmatFtNiveladaRangosCoberturasList.isEmpty()) {
								for (FmatFtNiveladaRangosCoberturas element : fmatFtNiveladaRangosCoberturasList) {
									
									Date fechaExigibilidadArranque = Parser.obtenerFechaRestandoOsumandoDias(element.getFechaFinRangoArranque(),1);
									Date fechaExigibilidadTermino = Parser.obtenerFechaRestandoOsumandoDias(element.getFechaFinRangoTermino(),1);
									String fechaExigibilidadArranqueCadena = Parser.shDate(fechaExigibilidadArranque);
									String fechaExigibilidadTerminoCadena = Parser.shDate(fechaExigibilidadTermino);
									
									if(bean.getVigenciaInicial().trim().equals(fechaExigibilidadArranqueCadena)) {
										conteoValidaVigenciaInicial++;
										idNivelada = element.getIdNiveladaRangos();
									}
									
									if(bean.getVigenciaFinal().trim().equals(fechaExigibilidadTerminoCadena)) {
										conteoValidaVigenciaFinal++;
										idNivelada = element.getIdNiveladaRangos();
									}									
									
								}
							}
							
							
							if(conteoValidaVigenciaInicial.equals(SiafaConstantes.CERO_LONG)) {
								throw new ValidationException("CONTRATO"+ SEPARADOR + "Es Nivelado y no coincide la cobertura, fecha vigencia inicial "+contrato +". ");
							}
							
							if(conteoValidaVigenciaInicial.equals(SiafaConstantes.CERO_LONG)) {
								throw new ValidationException("CONTRATO"+ SEPARADOR + "Es Nivelado y no coincide la cobertura, fecha vigencia final "+contrato +". ");
							}
							
							
							String polizaExtra = "";				    
							ConsultaRangosActivosNiveladosSqlFilter  rangosSqlFilterExtra =new ConsultaRangosActivosNiveladosSqlFilter(TipoSeguro.AUTO, idOper,"N");
							List <SqlConsultaRangosActivosNivelada> rangosListaExtra = (List <SqlConsultaRangosActivosNivelada>) filterService.findBySqlFilter(rangosSqlFilterExtra);
						    
						    if(!rangosListaExtra.isEmpty()) {
						    	for (SqlConsultaRangosActivosNivelada elementAll : rangosListaExtra) {
						    		if(TipoSeguro.AUTO.getId().equals(Parser.mkLong(bean.getTipoPoliza().trim()))) {
							    		polizaExtra = elementAll.getPolizaExtraAuto();
							    		break;
						    		}else if(TipoSeguro.VIDA.getId().equals(Parser.mkLong(bean.getTipoPoliza().trim()))) {
						    			polizaExtra = elementAll.getPolizaExtraVida();
						    			break;
						    		}
						    		
								}
						    }
								
							if("N".equals(polizaExtra)) {
								throw new ValidationException("CONTRATO"+ SEPARADOR + "no esta activado el ingreso de la poliza extra x contingencia "+contrato +". ");
							}
							
							
							// 1.- es contingencia
							Boolean validacionContingencia = false;
							Long idContingencia =(Long) siafaDAO.getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+idOper);
							FmatfTContingenciaDetalle fmatfTContingenciaDetalle =  (FmatfTContingenciaDetalle) siafaDAO.findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ?  and id.idContingencia = ?  ", idOper,idContingencia.shortValue());
							if(fmatfTContingenciaDetalle != null) {
								validacionContingencia = true;
							}

							// 2.- es el ultimo rango de cobertura
							Boolean validacionRango = false;
							Long ultimoIdNiveladaRango = null;
							List<FmatFtNiveladaRangosCoberturas> todosRangosCoberturasList = (List<FmatFtNiveladaRangosCoberturas>) siafaDAO.findByProperties(FmatFtNiveladaRangosCoberturas.class
									, "prospectoOperaciones.idProsOper = ? order by idNiveladaRangos desc ", idProsOper);
							if(!todosRangosCoberturasList.isEmpty()) {
								for (FmatFtNiveladaRangosCoberturas element : todosRangosCoberturasList) {
									ultimoIdNiveladaRango = element.getIdNiveladaRangos();
									break;
								}
							}
							if(idNivelada.equals(ultimoIdNiveladaRango)) {
								validacionRango = true;
							}
						
							// 3.- autorizacion de seguros
							Boolean validacionPolizaExterna = false;
							List<FmatFtNiveladaRangosCoberturas> buscarUltimoRangoList = (List<FmatFtNiveladaRangosCoberturas>) siafaDAO.findByProperties(FmatFtNiveladaRangosCoberturas.class
									, "prospectoOperaciones.idProsOper = ? order by idNiveladaRangos desc ", idProsOper);
							if(!buscarUltimoRangoList.isEmpty()) {
								for (FmatFtNiveladaRangosCoberturas element : buscarUltimoRangoList) {
									
									if(TipoSeguro.AUTO.getId().equals(Parser.mkLong(bean.getTipoPoliza().trim()))) {

										if(element.getPolizaExtraAuto() == null) {
											validacionPolizaExterna = false;
											break;
										}else if(element.getPolizaExtraAuto().equals("N")) {
											validacionPolizaExterna = false;
											break;
										}else if(element.getPolizaExtraAuto().equals("S")) {
											validacionPolizaExterna = true;
											break;
										}
									}else if(TipoSeguro.VIDA.getId().equals(Parser.mkLong(bean.getTipoPoliza().trim()))) {

										if(element.getPolizaExtraVida() == null) {
											validacionPolizaExterna = false;
											break;
										}else if(element.getPolizaExtraVida().equals("N")) {
											validacionPolizaExterna = false;
											break;
										}else if(element.getPolizaExtraVida().equals("S")) {
											validacionPolizaExterna = true;
											break;
										}
									}
								}
							}
							
							if(validacionContingencia && validacionRango && validacionPolizaExterna) {
								
								
								if(TipoSeguro.AUTO.getId().equals(Parser.mkLong(bean.getTipoPoliza().trim()))) {

									Long idNiveladaMaximoActivo = 0L;
									
									ConsultaRangosActivosNiveladosSqlFilter  rangosSqlFilter =new ConsultaRangosActivosNiveladosSqlFilter(TipoSeguro.AUTO, idOper,"S");
									List <SqlConsultaRangosActivosNivelada> rangosLista = (List <SqlConsultaRangosActivosNivelada>) filterService.findBySqlFilter(rangosSqlFilter);
									
									if(!rangosLista.isEmpty()) {
										for (SqlConsultaRangosActivosNivelada element : rangosLista) {
											idNiveladaMaximoActivo = element.getIdNiveladaRangos();
											break;
										}
									}

									if(idNiveladaMaximoActivo > idNivelada) {
										throw new ValidationException("CONTRATO"+ SEPARADOR + "Renovacion no corresponde a su tiempo, por delante tiene una activacion de auto "+contrato +". ");
									}
									
									
									Long idNiveladaMaximoContrarioActivo = 0L;
									
									ConsultaRangosActivosNiveladosSqlFilter  rangosSqlFilterContrario =new ConsultaRangosActivosNiveladosSqlFilter(TipoSeguro.VIDA, idOper,"S");
									List <SqlConsultaRangosActivosNivelada> rangosListaContrario = (List <SqlConsultaRangosActivosNivelada>) filterService.findBySqlFilter(rangosSqlFilterContrario);

									if(!rangosListaContrario.isEmpty()) {
										for (SqlConsultaRangosActivosNivelada elementRango : rangosListaContrario) {
											idNiveladaMaximoContrarioActivo = elementRango.getIdNiveladaRangos();
											break;
										}
									}

									if(idNiveladaMaximoContrarioActivo > idNivelada) {
										throw new ValidationException("CONTRATO"+ SEPARADOR + "Renovacion no corresponde a su tiempo, por delante tiene una activacion de vida "+contrato +". ");
									}
									
									
									
								}else if(TipoSeguro.VIDA.getId().equals(Parser.mkLong(bean.getTipoPoliza().trim()))) {
									
									
									Long idNiveladaMaximoActivo = 0L;
									
									ConsultaRangosActivosNiveladosSqlFilter  rangosSqlFilter =new ConsultaRangosActivosNiveladosSqlFilter(TipoSeguro.VIDA, idOper,"S");
									List <SqlConsultaRangosActivosNivelada> rangosLista = (List <SqlConsultaRangosActivosNivelada>) filterService.findBySqlFilter(rangosSqlFilter);
									
									if(!rangosLista.isEmpty()) {
										for (SqlConsultaRangosActivosNivelada element : rangosLista) {
											idNiveladaMaximoActivo = element.getIdNiveladaRangos();
											break;
										}
									}

									if(idNiveladaMaximoActivo > idNivelada) {
										throw new ValidationException("CONTRATO"+ SEPARADOR + "Renovacion no corresponde a su tiempo, por delante tiene una activacion de vida "+contrato +". ");
									}
									
									
									Long idNiveladaMaximoContrarioActivo = 0L;
									
									ConsultaRangosActivosNiveladosSqlFilter  rangosSqlFilterContrario =new ConsultaRangosActivosNiveladosSqlFilter(TipoSeguro.AUTO, idOper,"S");
									List <SqlConsultaRangosActivosNivelada> rangosListaContrario = (List <SqlConsultaRangosActivosNivelada>) filterService.findBySqlFilter(rangosSqlFilterContrario);

									if(!rangosListaContrario.isEmpty()) {
										for (SqlConsultaRangosActivosNivelada elementRango : rangosListaContrario) {
											idNiveladaMaximoContrarioActivo = elementRango.getIdNiveladaRangos();
											break;
										}
									}

									if(idNiveladaMaximoContrarioActivo > idNivelada) {
										throw new ValidationException("CONTRATO"+ SEPARADOR + "Renovacion no corresponde a su tiempo, por delante tiene una activacion de auto "+contrato +". ");
									}
									
								}
								
									System.out.println("no hay validacion para aplicaciones de contingencia del ultimo rango de cobertura nivelado");
								
							}else {
								
								
								ConsultaPagosFueraRangoSinSegurosSqlFilter  consultaPagosFueraRangoSinSegurosSqlFilter =new ConsultaPagosFueraRangoSinSegurosSqlFilter(idOper,idNivelada);
								List <ConsultaPagosFueraRangoSinSegurosSqlFilter> listaPagosFueraRango = (List <ConsultaPagosFueraRangoSinSegurosSqlFilter>) filterService.findBySqlFilter(consultaPagosFueraRangoSinSegurosSqlFilter);
								
								if(!listaPagosFueraRango.isEmpty()) {
									throw new ValidationException("CONTRATO"+ SEPARADOR + "Cobros adelantados, Solicitar a finanzas retirar "+contrato +". ");
								}
								
								
								if(TipoSeguro.AUTO.getId().equals(Parser.mkLong(bean.getTipoPoliza().trim()))) {

									Long idNiveladaMaximoActivo = 0L;
									
									ConsultaRangosActivosNiveladosSqlFilter  rangosSqlFilter =new ConsultaRangosActivosNiveladosSqlFilter(TipoSeguro.AUTO, idOper,"S");
									List <SqlConsultaRangosActivosNivelada> rangosLista = (List <SqlConsultaRangosActivosNivelada>) filterService.findBySqlFilter(rangosSqlFilter);
									
									if(!rangosLista.isEmpty()) {
										for (SqlConsultaRangosActivosNivelada element : rangosLista) {
											idNiveladaMaximoActivo = element.getIdNiveladaRangos();
											break;
										}
									}

									if(idNiveladaMaximoActivo >= idNivelada) {
										throw new ValidationException("CONTRATO"+ SEPARADOR + "Renovacion no corresponde a su tiempo, por delante tiene una activacion de auto "+contrato +". ");
									}
									
									
									Long idNiveladaMaximoContrarioActivo = 0L;
									
									ConsultaRangosActivosNiveladosSqlFilter  rangosSqlFilterContrario =new ConsultaRangosActivosNiveladosSqlFilter(TipoSeguro.VIDA, idOper,"S");
									List <SqlConsultaRangosActivosNivelada> rangosListaContrario = (List <SqlConsultaRangosActivosNivelada>) filterService.findBySqlFilter(rangosSqlFilterContrario);

									if(!rangosListaContrario.isEmpty()) {
										for (SqlConsultaRangosActivosNivelada elementRango : rangosListaContrario) {
											idNiveladaMaximoContrarioActivo = elementRango.getIdNiveladaRangos();
											break;
										}
									}

									if(idNiveladaMaximoContrarioActivo > idNivelada) {
										throw new ValidationException("CONTRATO"+ SEPARADOR + "Renovacion no corresponde a su tiempo, por delante tiene una activacion de vida "+contrato +". ");
									}
									
									
									
								}else if(TipoSeguro.VIDA.getId().equals(Parser.mkLong(bean.getTipoPoliza().trim()))) {
									
									
									Long idNiveladaMaximoActivo = 0L;
									
									ConsultaRangosActivosNiveladosSqlFilter  rangosSqlFilter =new ConsultaRangosActivosNiveladosSqlFilter(TipoSeguro.VIDA, idOper,"S");
									List <SqlConsultaRangosActivosNivelada> rangosLista = (List <SqlConsultaRangosActivosNivelada>) filterService.findBySqlFilter(rangosSqlFilter);
									
									if(!rangosLista.isEmpty()) {
										for (SqlConsultaRangosActivosNivelada element : rangosLista) {
											idNiveladaMaximoActivo = element.getIdNiveladaRangos();
											break;
										}
									}

									if(idNiveladaMaximoActivo >= idNivelada) {
										throw new ValidationException("CONTRATO"+ SEPARADOR + "Renovacion no corresponde a su tiempo, por delante tiene una activacion de vida "+contrato +". ");
									}
									
									
									Long idNiveladaMaximoContrarioActivo = 0L;
									
									ConsultaRangosActivosNiveladosSqlFilter  rangosSqlFilterContrario =new ConsultaRangosActivosNiveladosSqlFilter(TipoSeguro.AUTO, idOper,"S");
									List <SqlConsultaRangosActivosNivelada> rangosListaContrario = (List <SqlConsultaRangosActivosNivelada>) filterService.findBySqlFilter(rangosSqlFilterContrario);

									if(!rangosListaContrario.isEmpty()) {
										for (SqlConsultaRangosActivosNivelada elementRango : rangosListaContrario) {
											idNiveladaMaximoContrarioActivo = elementRango.getIdNiveladaRangos();
											break;
										}
									}

									if(idNiveladaMaximoContrarioActivo > idNivelada) {
										throw new ValidationException("CONTRATO"+ SEPARADOR + "Renovacion no corresponde a su tiempo, por delante tiene una activacion de auto "+contrato +". ");
									}
									
								}
							}	
						}
					}
				}
			}

			CatParametros catParametrosA = (CatParametros) siafaDAO.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_REESTRUCTURAS_RENOVACION_SEGUROS);
			if("ACTIVO".equals(catParametrosA.getValor())){
				FmatFtRelReestructurados rees = (FmatFtRelReestructurados) siafaDAO.findUniqueByProperty("operaciones.idOper", idOper, FmatFtRelReestructurados.class);
				if(rees != null){
					VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaDAO.findUniqueByProperties(VwClientesProspecto.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
					throw new ValidationException("CONTRATO"+ SEPARADOR + " "+rees.getOperaciones().getNumeroContrato()+" es candidato a reestructura, de la persona "+vwClientesProspecto.getNombreCompletoN()+" Comunicarse con el area de cobranza ");
				}
			}
			
//			Long idPropietario = (Long) siafaDAO.findUniqueByProperties(Operaciones.class, UniqueOperation.max("fmatfTCatPropietario.idPropietario"), "idOper = ? ", idOper);			
//			if (Propietario.MULTIVA.getId().equals(idPropietario)){
//				throw new ValidationException("CONTRATO"+ SEPARADOR +bean.getContrato().trim()+" pertenece a MULTIVA");
//			}

			ReglasRenovacionesSegurosSqlFilter filter1 = new ReglasRenovacionesSegurosSqlFilter(idOper);
			filter1.setUniqueOperation(UniqueOperation.single());
			SqlReglasRenovacionesSeguros listaRecibosImpagos = (SqlReglasRenovacionesSeguros) filterService.getUniqueResultBySqlFilter(filter1);
			

			CatParametros catParametros = (CatParametros) siafaDAO.findUniqueByProperty("descripcion", "RENOVACION_SEGUROS_IMPAGADOS", CatParametros.class);
			Long umbralImpagos = Parser.mkLong(catParametros.getValor());						
			if(listaRecibosImpagos != null && listaRecibosImpagos.getNumeroRecibo() > umbralImpagos) {
				throw new ValidationException("RECIBOS_IMPAGADOS"+ SEPARADOR + "Mas de " + umbralImpagos+ " impagados");
			}
			
			SqlFilter filter = new DatosTablaAmortizacionSqlFilter(idOper);
			filter.setUniqueOperation(UniqueOperation.single());
			SqlDatosTablaAmortizacion plazoActualBean = (SqlDatosTablaAmortizacion) filterService.getUniqueResultBySqlFilter(filter);
			CatParametros plazoRemanente = (CatParametros) siafaDAO.findUniqueByProperty("descripcion", "MESES_PLAZO_REMANENTE", CatParametros.class);
			if(plazoActualBean.getPlazoRemanente() < Long.parseLong(plazoRemanente.getValor())){
				throw new ValidationException("PLAZO_REMANENTE"+ SEPARADOR + "Menos de "+Long.parseLong(plazoRemanente.getValor())+" meses");
			}
			
			if(StringUtils.isBlank(bean.getPoliza())) {
				throw new ValidationException("POLIZA"+ SEPARADOR +bean.getContrato().trim()+" es requerida");
			}
			
			if(!"1".equals(bean.getTipoPoliza()) && !"2".equals(bean.getTipoPoliza())) {
				throw new ValidationException("TIPO POLIZA"+ SEPARADOR +bean.getTipoPoliza().trim()+" No Valida");
			}
			
			Long idAseguradora = (Long) 
			siafaDAO.findUniqueByProperties(FmatfTCatAseguradoraBroker.class, UniqueOperation.max("id.fmatfTCatAseguradoras.idAseguradora"), "descripcionBroker = ? and id.fmatfTCatTipoBroker.idTipoBroker = ? ", bean.getAseguradora().trim(), TipoBroker.MURGUIA.getId());
			if(idAseguradora == null) {
				throw new ValidationException("ASEGURADORA"+ SEPARADOR +bean.getAseguradora().trim());
			}
			
			List<FmatfTPolizaSeguros> fmatfTPolizaSeguros = (List<FmatfTPolizaSeguros>) siafaDAO.findByProperties(FmatfTPolizaSeguros.class, "poliza = ? and fmatfTCotizacionSeguro.fmatfTCatAseguradoraBroker.id.fmatfTCatAseguradoras.idAseguradora = ?  and fmatfTCatEstatusPoliza.idEstatusPoliza = ? ", bean.getPoliza().trim(), idAseguradora, 1L);
			
			if(!fmatfTPolizaSeguros.isEmpty()) {
				throw new ValidationException("POLIZA"+ SEPARADOR +bean.getPoliza()+" ya fue registrado en sistema y esta activa para el credito "+ idOper);
			}
			
			if(!validaFormatoFecha(bean.getVigenciaInicial())) {
				throw new ValidationException("VigenciaInicial dd/mm/yyyy"+ SEPARADOR + "Formato de fecha Incorrecto");
			}
			
			if(!validaFormatoFecha(bean.getVigenciaFinal())) {
				throw new ValidationException("VigenciaFinal dd/mm/yyyy"+ SEPARADOR + "Formato de fecha Incorrecto");
			}
			
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new ValidationException("GENERAL"+ SEPARADOR + "Error de sistema "+e.getLocalizedMessage());
		}
		    
					
	}
	
	/**
	 * en caso de true el formato es correcto [dd/mm/yyyy] de lo contrario false
	 * @param dato
	 * @return
	 */
	private boolean validaFormatoFecha(String dato){
	      boolean resultado= false;
	      java.util.regex.Pattern p = java.util.regex.Pattern.compile("[0-9]{2}/[0-9]{2}/[0-9]{4}");
	      Matcher m = p.matcher(dato);
	      if (m.find())
	        resultado = true;
	      return resultado; 
	}
	
	
}
