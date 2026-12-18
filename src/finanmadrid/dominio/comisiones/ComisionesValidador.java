/**
 * 
 */
package finanmadrid.dominio.comisiones;

import hildebrando.framework.logging.Logger;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.validation.ValidationException;

import org.fmm.archivos.carga.Validador;
import org.fmm.dao.SiafaDAO;

import finanmadrid.beans.comision.CargaMasivaComisionistasBean;
import finanmadrid.beans.comision.PagoComisionImportesBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.TipoComisionista;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.operaciones.criteriosConsulta.ContratoCriteriosConsultaSqlFilter;
import finanmadrid.persistencia.pojo.CatComisionistas;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.FmatfTCatCalculoAsimilados;
import finanmadrid.persistencia.pojo.FmatfTCatTipoComisionista;
import finanmadrid.persistencia.pojo.FmatftBitacoraIva;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.PagoComisiones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RelComisionistaOperaciones;
import finanmadrid.persistencia.pojo.SqlUsuarioCriteriosConsulta;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwComisionCedidaInicial;
import finanmadrid.persistencia.pojo.VwProsAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.catalogos.RechazadosHacienda;
import finanmadrid.persistencia.servicios.FilterService;

public class ComisionesValidador<T> extends Validador<T> {

	private SiafaDAO siafaDAO;
	private FilterService filterService;
	private String diferenciadorProceso;
	
	List<CargaMasivaComisionistasBean> listaXls = new ArrayList<CargaMasivaComisionistasBean>();
	
	public ComisionesValidador(SiafaDAO siafaDAO, FilterService filterService, String diferenciadorProceso) {
		super();
		this.siafaDAO = siafaDAO;
		this.filterService = filterService;
		this.diferenciadorProceso = diferenciadorProceso;
	}

	
	@SuppressWarnings({ "unchecked"})
	public void aplicarValidacionesNegocio(T objetoAValidar) throws ValidationException {
		try {
			Long   contadorErrores = 0L;
			String descripcionErrores = "";
			CargaMasivaComisionistasBean bean = (CargaMasivaComisionistasBean) objetoAValidar;

			listaXls.add(bean);
			Operaciones operaciones = null;
			Long   idComisionista = 0L;
			
			Long errorXRFC = 0L;
			
			if("CARGA_PAGO_COMISIONISTAS".equals(diferenciadorProceso) || "CARGA_TEST_COMISIONISTAS".equals(diferenciadorProceso)) {
						String contratoOficinaAsesor = "";
				
				
						if(bean.getNumeroContrato() == null  ||
								bean.getCliente() == null  ||
								bean.getComisionAsignada() == null  ||
								bean.getComisionMontoFinanciar() == null  ||
								bean.getComisionPagada() == null  ||
								bean.getCuenta() == null  ||
								bean.getImporteTotalRecibo() == null  ||
								bean.getMontoFinanciar() == null  ||
								bean.getPorcentaje() == null  ||
								bean.getRfc() == null  ||
								bean.getTipoComisionista() == null
						){
							//contratoOficinaAsesor = "@SECUENCIA---"+bean.getNumeroConsecutivo()+"@CONTRATO---@";
							contadorErrores++;
							bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
							descripcionErrores += "@SECUENCIA---"+bean.getNumeroConsecutivo()+"@Informacion Faltante---hay campos vacios en el registro@";

						}else{
							
							
							operaciones = (Operaciones) siafaDAO.findUniqueByProperties(Operaciones.class, " to_number(numeroContrato) = ? ", new Long(bean.getNumeroContrato()));
							//mete los datos de la operacion
							if(operaciones != null) {
								
//								ProspectoOperaciones solicitud = operaciones.getProspectoOperaciones();
//								if (EstatusOperacion.VIGENTE.getClave().equals(solicitud.getCatStatusOperacion().getCveStatus())
//									|| EstatusOperacion.VENCIDO.getClave().equals(solicitud.getCatStatusOperacion().getCveStatus())
//									|| EstatusOperacion.JURIDICO.getClave().equals(solicitud.getCatStatusOperacion().getCveStatus())
//									|| EstatusOperacion.VEHICULO_RETIRADO.getClave().equals(solicitud.getCatStatusOperacion().getCveStatus())
//									) {
									
									SqlFilter filter = new ContratoCriteriosConsultaSqlFilter(operaciones.getIdOper());
									List<SqlUsuarioCriteriosConsulta> datosConsultaLista = (List<SqlUsuarioCriteriosConsulta>) filterService.findBySqlFilter(filter);
									
									String nombreComisionistaErrores ="";
									String paterno = "";
									String materno = "";
									String fullNameAsesor = "";
									
									List<CatComisionistas> catComisionistasOperacionlist = (List<CatComisionistas>) siafaDAO.findByProperties(CatComisionistas.class, "comRfc = ? and numCuenta = ? and fmatfTEstatusComisionista.idEstatusComisionista = 1 ",bean.getRfc().trim(),bean.getCuenta().trim());
									if(!catComisionistasOperacionlist.isEmpty()){
										for (CatComisionistas element : catComisionistasOperacionlist) {
											nombreComisionistaErrores = element.getNombre();
											paterno = (element.getPaterno()==null)?"":element.getPaterno();
											materno = (element.getMaterno()==null)?"":element.getMaterno();
											
										}								
									}
									
									fullNameAsesor = nombreComisionistaErrores+" "+paterno+" "+materno;
									
									for (SqlUsuarioCriteriosConsulta sqlUsuarioCriteriosConsulta : datosConsultaLista) {
										contratoOficinaAsesor = "@SECUENCIA---"+bean.getNumeroConsecutivo()+"@CONTRATO---"+sqlUsuarioCriteriosConsulta.getNumeroContrato()+"@OFICINA_SUCURSAL---"+sqlUsuarioCriteriosConsulta.getOficina()+"@ASESOR---"+fullNameAsesor+"@COMRFC---"+sqlUsuarioCriteriosConsulta.getRfc()+"@";
									}
									 	
//								} else {
//									contadorErrores++;
//									bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
//									descripcionErrores += contratoOficinaAsesor+"@Estatus Contrato--- No es posible pagar comisiï¿½n de contrato en estatus "+solicitud.getCatStatusOperacion().getDescripcion()+"@";
								}

//							} 
					
								
							if(operaciones != null){
								ProspectoOperaciones solicitud = operaciones.getProspectoOperaciones();
								if(!EstatusOperacion.VIGENTE.getClave().equals(solicitud.getCatStatusOperacion().getCveStatus())){
									if(!EstatusOperacion.VENCIDO.getClave().equals(solicitud.getCatStatusOperacion().getCveStatus())){
										if(!EstatusOperacion.JURIDICO.getClave().equals(solicitud.getCatStatusOperacion().getCveStatus())){
											if(!EstatusOperacion.VEHICULO_RETIRADO.getClave().equals(solicitud.getCatStatusOperacion().getCveStatus())){
												contadorErrores++;
												bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
												descripcionErrores += contratoOficinaAsesor+"@Estatus Contrato---No es posible pagar comisión de contrato en estatus "+solicitud.getCatStatusOperacion().getDescripcion()+"@";
											}
										}
									}
								}
							}
							
							//validar tipo de comisionista
//							String tipoComisionista = "";
//							if("C".equals(bean.getTipoComisionista())){
//								tipoComisionista = "Comisionista";
//							}else if("H".equals(bean.getTipoComisionista())){
//								tipoComisionista = "Honorarios";
//							}else if("A".equals(bean.getTipoComisionista())){
//								tipoComisionista = "Asimilados";
//							}
							Long tipoComisionista = 0L;
							
							if("C".equals(bean.getTipoComisionista())){
								tipoComisionista =TipoComisionista.COMISIONISTA.getId();// "Comisionista";
							}else if("H".equals(bean.getTipoComisionista())){
								tipoComisionista = TipoComisionista.HONORARIOS.getId();//"Honorarios";
							}else if("A".equals(bean.getTipoComisionista())){
								tipoComisionista = TipoComisionista.ASIMILADOS.getId();//"Asimilados";
							}else if("RS".equals(bean.getTipoComisionista())){
								tipoComisionista = TipoComisionista.R_SIMPLIFICADO.getId();
							}else if("MI".equals(bean.getTipoComisionista())){
								tipoComisionista = TipoComisionista.PERSONA_MORAL_PMI.getId();
							}else if("FI".equals(bean.getTipoComisionista())){
								tipoComisionista = TipoComisionista.PERSONA_FISICA_PFI.getId();
							}else if("CO".equals(bean.getTipoComisionista())){
								tipoComisionista = TipoComisionista.COSTOS_ORIGINACION_CO.getId();
							}else if("RH".equals(bean.getTipoComisionista())){
								tipoComisionista = TipoComisionista.COSTOS_OPERACION_RH.getId();
							}else if("RI".equals(bean.getTipoComisionista())){
								tipoComisionista = TipoComisionista.R_SIMPLIFICADO_INCENTIVO.getId();
							}else if("AI".equals(bean.getTipoComisionista())){
								tipoComisionista = TipoComisionista.ASIMILADO_INCENTIVO.getId();
							}else {
								contadorErrores++;
								bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
								descripcionErrores += "@ "+bean.getNumeroConsecutivo()+"TIPO_COMISIONISTA_CVE"+ "_____"+bean.getTipoComisionista()+" NO SE CAPTURO CORRECTAMENTE LA CLAVE DE TIPO DE COMISIONISTA... @";
							
							}

							//agrega el error errorXRFC(en caso de encontrarlo, no se pintaran mas validaciones)
							//unicamente valida RFC
							List<CatComisionistas> catComisionistasValidaCero = (List<CatComisionistas>) siafaDAO.findByProperties(CatComisionistas.class, "comRfc = ? and fmatfTEstatusComisionista.idEstatusComisionista = 1 ",bean.getRfc().trim());

							if(catComisionistasValidaCero.isEmpty()){
								contadorErrores++;
								bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
								descripcionErrores += contratoOficinaAsesor+"@RFC 0---Existen error en RFC@";
								errorXRFC++;
							}else {//Costos Orig. Operacion(RH) solo aplica para personas fisicas.
								if("RH".equals(bean.getTipoComisionista()) && catComisionistasValidaCero.get(0).getCatPersonas().getTipoPersona().intValue()!= 1){
//									contadorErrores++;
//									bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
//									descripcionErrores += contratoOficinaAsesor+"Tipo comisionista 0---El tipo de comisionista solo aplica para P.  Fisica@";
//									errorXRFC++;
									
									contadorErrores++;
									bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
									descripcionErrores += contratoOficinaAsesor+"@Tipo de Comisionista---El tipo de comisionista solo aplica para P.  Fisica@";
//									errorXRFC++;
								}
							}
							
							//validar tipo comisionista por segunda ocacion
							Long idTipoComisionistaDato = 0L;
							List<CatComisionistas> catComisionistasValida = (List<CatComisionistas>) siafaDAO.findByProperties(CatComisionistas.class, "comRfc = ?  and numCuenta = ? and fmatfTEstatusComisionista.idEstatusComisionista = 1 ",bean.getRfc().trim(),bean.getCuenta().trim());

							for (CatComisionistas element : catComisionistasValida) {
								idTipoComisionistaDato = element.getFmatfTCatTipoComisionista().getIdTipoComisionista();
							}
							
							//agrega el error errorXRFC(en caso de encontrarlo, no se pintaran mas validaciones)
							//validar que no haya nulos en la consulta de rfc y cuenta
							if(catComisionistasValida.isEmpty()){
								contadorErrores++;
								bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
								descripcionErrores += contratoOficinaAsesor+"@RFC 1---Existen error en RFC o cuenta@";
								errorXRFC++;
							}
							
							//validar tipo de comisionista
							FmatfTCatTipoComisionista fmatfTCatTipoComisionista = (FmatfTCatTipoComisionista) 
									siafaDAO.findUniqueByProperties(FmatfTCatTipoComisionista.class, "idTipoComisionista = ? ", tipoComisionista);
							if(fmatfTCatTipoComisionista == null){
								if(errorXRFC.equals(0L) ){
									contadorErrores++;
									bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
									descripcionErrores += contratoOficinaAsesor+"@Tipo de Comisionista---Tipo de Comisionista no existe@";
								}
							}
							
							//mas de un rfc
							if(!catComisionistasValida.isEmpty()){
								if(catComisionistasValida.size() > 1){
									if(errorXRFC.equals(0L) ){
										contadorErrores++;
										bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
										descripcionErrores += contratoOficinaAsesor+"@RFC 2---Existen mas de una correspondencia de RFc y cuenta@";
									}
								}
							}
							
							if(fmatfTCatTipoComisionista!=null) {
								if(!idTipoComisionistaDato.equals(fmatfTCatTipoComisionista.getIdTipoComisionista()) ){
									if(errorXRFC.equals(0L) ){	
										contadorErrores++;
										bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
										descripcionErrores += contratoOficinaAsesor+"@Tipo de Comisionista---Tipo de Comisionista no valido@";
									}
								}	
							}
							
							
							// valida por segunda ocasión el tipo comisionista
							List<CatComisionistas> listaComisionistaA = (List<CatComisionistas>) siafaDAO.findByProperties(CatComisionistas.class, "comRfc = ? and numCuenta = ?  and fmatfTEstatusComisionista.idEstatusComisionista = 1 ", bean.getRfc().trim(),bean.getCuenta().trim());

							if(!listaComisionistaA.isEmpty()){
								for (CatComisionistas catComisionistas : listaComisionistaA) {
									if(!tipoComisionista.equals(catComisionistas.getFmatfTCatTipoComisionista().getIdTipoComisionista())){
										if(errorXRFC.equals(0L) ){
											contadorErrores++;
											bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
											descripcionErrores += contratoOficinaAsesor+"@Tipo de Comisionista 2---Tipo de Comisionista no existe@";
										}
									} 
								}
							}
							
							
							
							// validar el numero de contrato
							if(operaciones == null){
									contadorErrores++;
									bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
									throw new ValidationException("@SECUENCIA---"+bean.getNumeroConsecutivo()+"@Numero de Contrato---Contrato erroneo "+bean.getNumeroContrato()+"/No encontrado@");
							}
			
							// validar nombre de cliente 
							if(operaciones!=null){
									VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaDAO.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
									String nombreCliente = vwClientesProspecto.getNombre()+" "+(vwClientesProspecto.getPaterno()==null?"":vwClientesProspecto.getPaterno())+" "+(vwClientesProspecto.getMaterno()==null?"":vwClientesProspecto.getMaterno());
									if(!nombreCliente.trim().equals(bean.getCliente().trim())){
										if(errorXRFC.equals(0L) ){
											contadorErrores++;
											bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
											descripcionErrores += contratoOficinaAsesor+"@Nombre Cliente---Contrato y Nombre no coinciden@";
										}
									}
							}
			
							// validar RFC en catalogo de comisionistas
							List<CatComisionistas> listaComisionista = (List<CatComisionistas>) siafaDAO.findByProperties(CatComisionistas.class, "comRfc = ? and numCuenta = ?  and fmatfTEstatusComisionista.idEstatusComisionista = 1 ", bean.getRfc().trim(),bean.getCuenta().trim());
							if(listaComisionista.isEmpty()){
								if(errorXRFC.equals(0L) ){
									contadorErrores++;
									bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
									descripcionErrores += contratoOficinaAsesor+"@RFC 3---RFC Incorrecto "+bean.getRfc()+"/No existe@";
								}
							}
							
							// validar correspondencia RFC y cuenta del comisionista
							List<CatComisionistas> listaComisionistaCuentaRfc = (List<CatComisionistas>) siafaDAO.findByProperties(CatComisionistas.class, "comRfc = ? and numCuenta = ? and fmatfTEstatusComisionista.idEstatusComisionista = 1 ", bean.getRfc().trim(),bean.getCuenta().trim());
							if(listaComisionistaCuentaRfc.isEmpty()){
								if(errorXRFC.equals(0L) ){
									contadorErrores++;
									bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
							
									descripcionErrores += contratoOficinaAsesor+"@RFC 4---Cuenta no corresponde a la registrada en  RFC@";
								}
							
							}
							// validar que RFC y Cuenta tienen dos o mas registros 
							if(!listaComisionistaCuentaRfc.isEmpty()){
								if(listaComisionistaCuentaRfc.size()>1){
									if(errorXRFC.equals(0L) ){
										contadorErrores++;
										bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
										descripcionErrores += contratoOficinaAsesor+"@RFC 5---RFC Y cuenta se encuentran duplicado@";
									}
								}
							}
							
								//En caso de ser mayor el monto a financiar del archivo entra en la validacion 
								VwProsAccesoriosFinanciados vwProsAccesoriosFinanciadosCompleto = (VwProsAccesoriosFinanciados) siafaDAO.findUniqueByProperties(VwProsAccesoriosFinanciados.class, "prospectoOperaciones.idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
								Double montoFinanciadoRequerido = vwProsAccesoriosFinanciadosCompleto.getAuto() +vwProsAccesoriosFinanciadosCompleto.getAccesorios();
//								Logger.log(Logger.DEBUG,"---------Monto requerido SIAFA: "+montoFinanciadoRequerido);
//								Double montoFinanciadoRequeridoCompleto = vwProsAccesoriosFinanciadosCompleto.getAuto()+vwProsAccesoriosFinanciadosCompleto.getLocalizador()+vwProsAccesoriosFinanciadosCompleto.getGarantiaExtendida()+vwProsAccesoriosFinanciadosCompleto.getAccesorios();		
//								
//								VwProsAccesoriosFinanciados vwProsAccesoriosFinanciadosAuto = (VwProsAccesoriosFinanciados) siafaDAO.findUniqueByProperties(VwProsAccesoriosFinanciados.class, "prospectoOperaciones.idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
//								Double montoFinanciadoRequeridoAuto = vwProsAccesoriosFinanciadosAuto.getAuto();		
//								
//								//distancia.- entre dato de xls y alguno de los montos financiados
//								Double diferenciaFinanciadoRequeridoCompleto = Math.abs(montoFinanciadoRequeridoCompleto - bean.getMontoFinanciar());
//								Double diferenciaFinanciadoRequeridoAuto = Math.abs(montoFinanciadoRequeridoAuto - bean.getMontoFinanciar());
//								Double diferencia= 0.0; 
								
								
//								if(!diferenciaFinanciadoRequeridoCompleto.equals(diferenciaFinanciadoRequeridoAuto)){
//									if(diferenciaFinanciadoRequeridoAuto > diferenciaFinanciadoRequeridoCompleto){
//										diferencia = diferenciaFinanciadoRequeridoCompleto;
//										montoFinanciadoRequerido = montoFinanciadoRequeridoCompleto;
//									}else if(diferenciaFinanciadoRequeridoCompleto > diferenciaFinanciadoRequeridoAuto){
//										diferencia = diferenciaFinanciadoRequeridoAuto;
//										montoFinanciadoRequerido = montoFinanciadoRequeridoAuto;
//									}
//								}else{
//									montoFinanciadoRequerido = montoFinanciadoRequeridoCompleto;
//								}
//								if(!"H".equals(bean.getTipoComisionista()) ){	
//									if(diferencia > 1){
//										if(errorXRFC.equals(0L) ){
//											contadorErrores++;
//											bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
//											descripcionErrores += contratoOficinaAsesor+"@Monto Financiado---Monto a financiar incorrecto ( siafa "+montoFinanciadoRequerido+" excel "+bean.getMontoFinanciar()+")	@";
//										}
//									}
//								}
							
								
							// asignacion menor a cero	
							if(!"H".equals(bean.getTipoComisionista()) && !"RH".equals(bean.getTipoComisionista()) 
									&& !"FI".equals(bean.getTipoComisionista())&& !"CO".equals(bean.getTipoComisionista())
									&& !"RI".equals(bean.getTipoComisionista())&& !"MI".equals(bean.getTipoComisionista())
									&& !"AI".equals(bean.getTipoComisionista())){	
								if(bean.getComisionAsignada() < 0){
									if(errorXRFC.equals(0L) ){
										contadorErrores++;
										bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
										descripcionErrores += contratoOficinaAsesor+"@Comision Asignada---Es menor a cero@";
									}
								}
							}
			
							// comision asignada y comision pagada deben ser montos iguales
							if(!"H".equals(bean.getTipoComisionista()) && !"RH".equals(bean.getTipoComisionista())
									&& !"FI".equals(bean.getTipoComisionista())&& !"CO".equals(bean.getTipoComisionista())
									&& !"RI".equals(bean.getTipoComisionista())&& !"MI".equals(bean.getTipoComisionista())
									&& !"AI".equals(bean.getTipoComisionista())){	
								Double comisionAsignada = bean.getComisionAsignada();
								Double comisionPagada = bean.getComisionPagada();
								Double diferenciaComision = comisionAsignada - comisionPagada;
								
								
									if(diferenciaComision !=0){
										if(errorXRFC.equals(0L) ){
											contadorErrores++;
											bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
											descripcionErrores += contratoOficinaAsesor+"@Comision Asignada 2---Comision pagada y asiganda deben ser montos iguales@";
										}
									}								
								

								
								
							}
			
							// comision asignada y comision por monto financiado deben ser iguales
							if(!"H".equals(bean.getTipoComisionista()) && !"RH".equals(bean.getTipoComisionista())
									&& !"FI".equals(bean.getTipoComisionista())&& !"CO".equals(bean.getTipoComisionista())
									&& !"RI".equals(bean.getTipoComisionista())&& !"MI".equals(bean.getTipoComisionista())
									&& !"AI".equals(bean.getTipoComisionista())){		
								
								Double comisionAsignada = bean.getComisionAsignada();
								Double comisionMontoFinanciar = bean.getComisionMontoFinanciar();
								Double diferenciaComision = comisionAsignada - comisionMontoFinanciar;
								Logger.log(Logger.DEBUG,"---------comisionAsignada: "+comisionAsignada + " comisionMontoFinanciar:" + comisionMontoFinanciar + " diferenciaComision:" + diferenciaComision );
								if(diferenciaComision !=0){
									if(errorXRFC.equals(0L) ){
										contadorErrores++;
										bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
										descripcionErrores += contratoOficinaAsesor+"@Comision Asignada 3---Comision x Mnto a Financiar No coincide con la comision asignada@";
									}
								}
							}
							
//							VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) siafaDAO.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
//							Cotizaciones cotizaciones = (Cotizaciones) siafaDAO.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
//							CondicionesTarifa condicionesTarifa = (CondicionesTarifa) siafaDAO.findUniqueByProperties(CondicionesTarifa.class, "idCondicion = ? ", cotizaciones.getCondicionesTarifa().getIdCondicion());
//							Double comisionPrescriptor = condicionesTarifa.getComisionPrescriptor();
							
							VwComisionCedidaInicial vwComisionCedidaInicial= (VwComisionCedidaInicial) siafaDAO.findUniqueByProperties(VwComisionCedidaInicial.class, 
									"idOper = ? ", operaciones.getIdOper());
							
							Double comisionFinalTopeSistema = 0.0;//(comisionPrescriptor/100)*(montoFinanciadoRequerido);
							Double comisionFinalTopePago	=0.0;
							
							if(vwComisionCedidaInicial!=null){
								comisionFinalTopeSistema =  vwComisionCedidaInicial.getMonto();
								comisionFinalTopePago	= vwComisionCedidaInicial.getMonto();
							}else{
								comisionFinalTopeSistema =  operaciones.getComisionCedida();
								comisionFinalTopePago	= operaciones.getComisionCedida();
							}
//							Logger.log(Logger.DEBUG,"---------Comision cedida SIAFA conta: "+comisionFinalTopeSistema);
							
							if(!listaComisionistaCuentaRfc.isEmpty()){
								if(listaComisionistaCuentaRfc.size()==1){
									for (CatComisionistas catComisionistas : listaComisionistaCuentaRfc) {
										idComisionista = catComisionistas.getIdComisionista();
									}						
								}
							}
							
							
							List<RelComisionistaOperaciones> listaRelComisionistaOperacionesActual = (List<RelComisionistaOperaciones>) siafaDAO.findByProperties(RelComisionistaOperaciones.class, "id.operaciones.idOper = ? and id.catComisionistas.idComisionista = ? and activo = 'S' ", operaciones.getIdOper(),idComisionista);
							
							// si se mete una segunda asignación para comisionista se negara la carga
							for (RelComisionistaOperaciones relComisionistaOperaciones : listaRelComisionistaOperacionesActual) {
								if(relComisionistaOperaciones.getImporteAsignado() > 0.0){
									if(errorXRFC.equals(0L) ){
										contadorErrores++;
										bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
										descripcionErrores += contratoOficinaAsesor+"@Contrato y RFC---Ya existe una comison pagada para el RFC@";
									}
								}
							}
			
							Double comisionAsignadaBase = 0.0;
							List<RelComisionistaOperaciones> listaRelComisionistaOperaciones = (List<RelComisionistaOperaciones>) siafaDAO.findByProperties(RelComisionistaOperaciones.class, "id.operaciones.idOper = ? and id.catComisionistas.idComisionista != ?  and id.catComisionistas.fmatfTCatTipoComisionista.idTipoComisionista in (1,3,4) and activo = 'S' ", operaciones.getIdOper(),idComisionista);
							//valida el tope de comision asigada
							for (RelComisionistaOperaciones relComisionistaOperaciones : listaRelComisionistaOperaciones) {
								comisionAsignadaBase = comisionAsignadaBase+relComisionistaOperaciones.getImporteAsignado();
							}
							Double comisionAsignadaFinalXLS =  comisionAsignadaBase + bean.getComisionAsignada();
							Logger.log(Logger.DEBUG,"---------comisionAsignadaFinalXLS:"+comisionAsignadaFinalXLS+ " comisionFinalTopeSistema+1:"  + (comisionFinalTopeSistema+1) );
							//comision tope tiene que ser mayor o igual a la suma de la comision sumada
							if(!"H".equals(bean.getTipoComisionista()) && !"RH".equals(bean.getTipoComisionista())
									&& !"FI".equals(bean.getTipoComisionista())&& !"CO".equals(bean.getTipoComisionista())
									&& !"RI".equals(bean.getTipoComisionista())&& !"MI".equals(bean.getTipoComisionista())
									&& !"AI".equals(bean.getTipoComisionista())){		
								if(comisionAsignadaFinalXLS > comisionFinalTopeSistema+1){
									if(errorXRFC.equals(0L) ){
										contadorErrores++;
										bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
										descripcionErrores += contratoOficinaAsesor+"@Comision Asignada---Comision Asignada rebasa la com final ( excel "+bean.getComisionAsignada()+" pagada siafa "+comisionAsignadaBase+" comision final siafa "+comisionFinalTopeSistema+" )@";
									}
								}
							}
							
							// Pago menor a 0 sera rechazado
							if(bean.getComisionPagada() < 0){
								if(errorXRFC.equals(0L) ){
									contadorErrores++;
									bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
									descripcionErrores += contratoOficinaAsesor+"@Comision Pagada---Es menor a cero@";
								}
							}
							if( bean.getComisionPagada() > 0){	
								if(errorXRFC.equals(0L) ){
									
									if("RH".equals(bean.getTipoComisionista())) {
										contadorErrores++;
										bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
										descripcionErrores += contratoOficinaAsesor+"@Comision Pagada---Debe ser cero en RH@";	
									}else if("CO".equals(bean.getTipoComisionista())) {
										contadorErrores++;
										bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
										descripcionErrores += contratoOficinaAsesor+"@Comision Pagada---Debe ser cero en CO@";	
									}
									
								}
							}
			
//							VwProsVehiculoCotizacion vwProsVehiculoCotizacionPago = (VwProsVehiculoCotizacion) siafaDAO.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
//							Cotizaciones cotizacionesPago = (Cotizaciones) siafaDAO.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacionPago.getCotizaciones().getIdCotizacion());
//							CondicionesTarifa condicionesTarifaPago = (CondicionesTarifa) siafaDAO.findUniqueByProperties(CondicionesTarifa.class, "idCondicion = ? ", cotizacionesPago.getCondicionesTarifa().getIdCondicion());
//							Double comisionPrescriptorPago = condicionesTarifaPago.getComisionPrescriptor();
//							Double comisionFinalTopePago = (comisionPrescriptorPago/100)*(montoFinanciadoRequerido);
							
							CatComisionistas catComisionistasValidacion = new CatComisionistas();
							if(!listaComisionistaCuentaRfc.isEmpty()){
								for (CatComisionistas catComisionistas : listaComisionistaCuentaRfc) {
									idComisionista = catComisionistas.getIdComisionista();
									catComisionistasValidacion = catComisionistas;
								}
							}
							
							if(!"H".equals(bean.getTipoComisionista()) && !"RH".equals(bean.getTipoComisionista())
									&& !"FI".equals(bean.getTipoComisionista())&& !"CO".equals(bean.getTipoComisionista())
									&& !"RI".equals(bean.getTipoComisionista())&& !"MI".equals(bean.getTipoComisionista())
									&& !"AI".equals(bean.getTipoComisionista())){	
									if(operaciones!=null){
										
										//valida comision por monto financiado en sistema
										Double porcentaje = new Double (bean.getPorcentaje());
										Double validaComisionXmontoFinanciado = (montoFinanciadoRequerido)*(porcentaje/100);
										Logger.log(Logger.DEBUG,"---------porcentaje:"+ porcentaje+ " validaComisionXmontoFinanciado:"+validaComisionXmontoFinanciado );
										Double montoXfinanciarBean = (bean.getMontoFinanciar()*(porcentaje/100));
										Double diferenciaXcomiFinanciada = bean.getComisionMontoFinanciar() - montoXfinanciarBean;
//										Logger.log(Logger.DEBUG,"---------montoXfinanciarBean:"+ montoXfinanciarBean+ " diferenciaXcomiFinanciada:"+diferenciaXcomiFinanciada );
										
										//diferenciaXcomiFinanciada = Math.abs(diferenciaXcomiFinanciada);
										if(diferenciaXcomiFinanciada > 1){
											if(errorXRFC.equals(0L) ){
												contadorErrores++;
												bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
												descripcionErrores += contratoOficinaAsesor+"@Comision Mnto Financiar 1---Incorrecto en Layout@";
											}
										}
										
//										if(!"H".equals(bean.getTipoComisionista()) ){
//												Double diferenciaComisionMontoFinanciar = Math.abs(validaComisionXmontoFinanciado - bean.getComisionMontoFinanciar());
//												diferenciaComisionMontoFinanciar = Math.abs(diferenciaComisionMontoFinanciar);										if( diferenciaComisionMontoFinanciar > 1 ){
//												contadorErrores++;
//												bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
//												descripcionErrores += contratoOficinaAsesor+"@Comision Mnto Financiar 2---Incorrecto en LAYOUT@";
//											
//											}
//										}
										//valida porcentaje en sistema
										Double validaPorcentaje = validaComisionXmontoFinanciado/montoFinanciadoRequerido;
										if(!"H".equals(bean.getTipoComisionista())&& !"RH".equals(bean.getTipoComisionista())
												&& !"FI".equals(bean.getTipoComisionista())&& !"CO".equals(bean.getTipoComisionista())
												&& !"RI".equals(bean.getTipoComisionista())&& !"MI".equals(bean.getTipoComisionista())
												&& !"AI".equals(bean.getTipoComisionista())){	
												Double diferenciaPorcentaje =  Math.abs(validaPorcentaje - (porcentaje/100));
												//diferenciaPorcentaje = Math.abs(diferenciaPorcentaje);
											if(diferenciaPorcentaje > 1){
												if(errorXRFC.equals(0L) ){
													contadorErrores++;
													bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
													descripcionErrores += contratoOficinaAsesor+"@Comision Mnto Financiar 3---Incorrecto en Layout contra SIAFA  ( en xls "+porcentaje/100+"  en siafa "+validaPorcentaje+" ) 	@";
												}
											}
										}
										//valida comision asignada en sistema
										Double validaComision = montoFinanciadoRequerido * validaPorcentaje;
										if(!"H".equals(bean.getTipoComisionista())&& !"RH".equals(bean.getTipoComisionista())
												&& !"FI".equals(bean.getTipoComisionista())&& !"CO".equals(bean.getTipoComisionista())
												&& !"RI".equals(bean.getTipoComisionista())&& !"MI".equals(bean.getTipoComisionista())
												&& !"AI".equals(bean.getTipoComisionista())){	
//											Double diferenciaComision = Math.abs(validaComision - bean.getComisionAsignada());
											Double diferenciaComision = bean.getComisionAsignada()- validaComision;
											
											Logger.log(Logger.DEBUG,"---------Error 5, comision asignada, comision de montoFinanciado : "+ bean.getComisionAsignada() +", "+ validaComision);
											if(diferenciaComision > 1){
												if(errorXRFC.equals(0L) ){
													contadorErrores++;
													bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
													descripcionErrores += contratoOficinaAsesor+"@Comision Asignada 5---Incorrecto en Layout contra SIAFA  ( en excel "+bean.getComisionAsignada()+" en siafa "+validaComision+" )@";
												}
											}
										}
										
										//valida el importe pago por recibo en sistema
//										if(!"H".equals(bean.getTipoComisionista()) ){
//											if(catComisionistasValidacion!=null){
//												 if(catComisionistasValidacion.getComRfc()!=null){
//														if(bean.getComisionPagada() > 0){
//															PagoComisionImportesBean pagoComisionImportesBean = calcularImpuestosComisionista(operaciones.getIdOper(),new Date() , catComisionistasValidacion, bean.getComisionPagada());
//															
//															Double importeTotalReciboSistema = pagoComisionImportesBean.getImporte();
//															Double importeTotalReciboXLS = bean.getImporteTotalRecibo();
//															Double diferenciaFinanciado = Math.abs(importeTotalReciboSistema - importeTotalReciboXLS);
//															
//															if(diferenciaFinanciado > 1){
//																if(errorXRFC.equals(0L) ){
//																	contadorErrores++;
//																	bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
//																	descripcionErrores += contratoOficinaAsesor+"@Importe Total del Recibo---Incorrecto en Layout contra SIAFA  ( en excel "+importeTotalReciboXLS+" en siafa "+importeTotalReciboSistema+" )	@";
//																}
//															}
//														}
//												}
//											 }	
//										}	
										
									}
							}
							
	///////////////////////////////////////
	///////////////////////////////////////
	///////////////////////////////////////
							if(!"H".equals(bean.getTipoComisionista()) && !"RH".equals(bean.getTipoComisionista())
									&& !"FI".equals(bean.getTipoComisionista())&& !"CO".equals(bean.getTipoComisionista())
									&& !"RI".equals(bean.getTipoComisionista())&& !"MI".equals(bean.getTipoComisionista())
									&& !"AI".equals(bean.getTipoComisionista())){	
								Double montoFinanciarEXCEL = bean.getMontoFinanciar();
								Double porcentajeEXCEL = new Double(bean.getPorcentaje());
								Double porcentajeDecimal = porcentajeEXCEL/100;
								Double comisionXmontoFinanciarCalculado = montoFinanciarEXCEL *  porcentajeDecimal;
								
								//Double diferenciaXmontoFinanciar = Math.abs(comisionXmontoFinanciarCalculado - bean.getComisionMontoFinanciar());
								//Si hay una diferencia solo se permite si el monto a financiar del excel es menor al monto calculado, ejem mtoEx=auto, mtoCalc=Auto+accesorios
								Double diferenciaXmontoFinanciar = comisionXmontoFinanciarCalculado - bean.getComisionMontoFinanciar();
								
								Logger.log(Logger.DEBUG,"---------comisionXmontoFinanciarCalculado:"+ comisionXmontoFinanciarCalculado+ " bean.getComisionMontoFinanciar():"+bean.getComisionMontoFinanciar()+ 
										" diferenciaXmontoFinanciar:"+diferenciaXmontoFinanciar);
								if(diferenciaXmontoFinanciar > 1){
									if(errorXRFC.equals(0L) ){
										contadorErrores++;
										bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
										descripcionErrores += contratoOficinaAsesor+"@Comision Pagada 2---Los puntos no cuadran con la comision por monto a financiar@";
										System.out.println("COMISION PAGADA2:" +"CONTRATO:"+ bean.getNumeroContrato() + ", Comision Pagada 2---Los puntos no cuadran con la comision por monto a financiar(Comision calculada:"+comisionXmontoFinanciarCalculado +", comision en excel:"+ bean.getComisionMontoFinanciar()+")");
									}
								}
							}
							
							List<PagoComisiones> listaPagoComisiones = (List<PagoComisiones>) siafaDAO.findByProperties(PagoComisiones.class, "relComisionistaOperaciones.id.operaciones.idOper = ? and relComisionistaOperaciones.id.catComisionistas.idComisionista = ? and aux = 1 ", operaciones.getIdOper(),idComisionista);
							// si se mete un segundo pago para comisionista se negara la carga
							for (@SuppressWarnings("unused") PagoComisiones pagoComisiones : listaPagoComisiones) {
								if(errorXRFC.equals(0L) ){
									contadorErrores++;
									bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
									descripcionErrores += contratoOficinaAsesor+"@Comision Pagada 3---Comision Pagada tiene un pago previamente@";
								}
							}
			
							
							Double comisionPagada = 0.0;
							List<PagoComisiones> listaPagoComisionesPagada = (List<PagoComisiones>) siafaDAO.findByProperties(PagoComisiones.class, "relComisionistaOperaciones.id.operaciones.idOper = ? and relComisionistaOperaciones.id.catComisionistas.idComisionista != ? and aux = 1 and relComisionistaOperaciones.id.catComisionistas.fmatfTCatTipoComisionista.idTipoComisionista in (1,3,4) ", operaciones.getIdOper(),idComisionista);
							
							for (PagoComisiones relComisionistaOperaciones : listaPagoComisionesPagada) {
								comisionPagada = comisionPagada + relComisionistaOperaciones.getImportePago();
							}
							Double comisionPagadaFinalXLS =  comisionPagada + bean.getComisionPagada();

							//comision tope tiene que ser mayor o igual a la suma de la comision sumada pagada
							if(!"H".equals(bean.getTipoComisionista())&& !"RH".equals(bean.getTipoComisionista())
									&& !"FI".equals(bean.getTipoComisionista())&& !"CO".equals(bean.getTipoComisionista())
									&& !"RI".equals(bean.getTipoComisionista())&& !"MI".equals(bean.getTipoComisionista())
									&& !"AI".equals(bean.getTipoComisionista())){	
								
								Double diferenciaFinal = comisionPagada - bean.getComisionPagada();
								if(comisionPagadaFinalXLS > comisionFinalTopePago+1){
									if(errorXRFC.equals(0L) ){
										contadorErrores++;
										bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
										descripcionErrores += contratoOficinaAsesor+"@Comision Pagada 4---Comisión Pagada rebasa la com final( en excel "+bean.getComisionPagada()+" y Comisión final siafa "+comisionPagada+". Diferencia "+diferenciaFinal+" )@";
									}
								}
							}
					
							
							if(bean.getRfc()!= null){
								if(!"".equals(bean.getRfc())){
									RechazadosHacienda noAutorizado = (RechazadosHacienda) siafaDAO.findUniqueByProperties(RechazadosHacienda.class, "rfc = ? and catStatusUsuario.cveStatusUsuario = ? ", bean.getRfc().trim(),1l);
										if (noAutorizado != null) {
											contadorErrores++;
											bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
											descripcionErrores += contratoOficinaAsesor+"@RFC en lista No Autorizados---El RFC "+bean.getRfc().trim()+" se encuentra en la lista no autorizada por la Secretaría de Hacienda"+""+" )@";
										}				
								}
							}
							
							//valida que no existan contrato y comisiones iguales en la carga y rfc
							for (CargaMasivaComisionistasBean iterable_element : listaXls) {
								if(!bean.getNumeroConsecutivo().equals(iterable_element.getNumeroConsecutivo())){
										if(bean.getNumeroContrato().equals(iterable_element.getNumeroContrato()) &&
												bean.getComisionAsignada().equals(iterable_element.getComisionAsignada()) &&
												bean.getComisionPagada().equals(iterable_element.getComisionPagada()) &&
												bean.getRfc().equals(iterable_element.getRfc())){
											contadorErrores++;
											bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
											descripcionErrores += contratoOficinaAsesor+"@Registro Duplicado---Comisión Asignada y Pagada respecto a contrato@";
										}
									}
							}
							
							
							
							
						}//else
						
						//si hay errores en el contador, se manada a bitacora
						if(contadorErrores > 0){
							String erroresSinDobleArroba =  descripcionErrores.replace("@@", "@");
							throw new ValidationException(erroresSinDobleArroba);
						}
			
		}
			
			
			System.out.println("finalización de ciclo ...");
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new ValidationException("GENERAL"+ SEPARADOR + "Error de sistema "+e.getLocalizedMessage());
		}
		    
					
	}
	
	
	public PagoComisionImportesBean calcularImpuestosComisionista(final Long idOper,final Date fecha,final CatComisionistas comisionista, final Double pago) throws FinanMadridException{
		try {
			PagoComisionImportesBean pagoComision = null;
			if (comisionista != null){
				if (TipoPersona.FISICA.getId().equals(comisionista.getCatPersonas().getTipoPersona())){
					switch(TipoComisionista.getById(comisionista.getFmatfTCatTipoComisionista().getIdTipoComisionista())){
						case COMISIONISTA: pagoComision = calcularImpuestosComisionistaExterno(idOper,pago,fecha);break;
						case HONORARIOS: pagoComision = calcularImpuestosComisionistaHonorarios(idOper,pago,fecha); break;
						case ASIMILADOS: pagoComision = calcularImpuestosAsimilados(idOper, Parser.redondear(pago), fecha); break;
					}
				} else if (TipoPersona.MORAL.getId().equals(comisionista.getCatPersonas().getTipoPersona())){
					pagoComision = calcularImpuestosComisionistaMoral(idOper,pago,fecha);
				}
			}
			return pagoComision;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException();
		}
		
	}
	
	
	
	@SuppressWarnings("unchecked")
	private PagoComisionImportesBean calcularImpuestosAsimilados(final Long idOper,final Double pago,final Date fechaPago) throws FinanMadridException{
		try {
			Double pagoLimiteInferior = 0.0;
			Double cuotaFija =0.0;
			Double porcentaje = 0.0;
			List<FmatfTCatCalculoAsimilados> lista = (List<FmatfTCatCalculoAsimilados>) siafaDAO.findByProperties(FmatfTCatCalculoAsimilados.class, "idCalculoAsimilados != ? order by idCalculoAsimilados asc  ",0L);
			for (FmatfTCatCalculoAsimilados element : lista) {
				if(element.getLimiteInferior() <= pago){
					if(element.getLimiteSuperior() >= pago){
						pagoLimiteInferior = element.getLimiteInferior();
						porcentaje = element.getPorcentaje();
						cuotaFija = element.getCuotaFija();
					}
				}
			}
			
			Double diferencia =  pago - pagoLimiteInferior;
			Double impuestoMarginal =  diferencia * (porcentaje/100);
			Double impuestoPrevio =  cuotaFija + impuestoMarginal;
			
			Double persepcionEfectiva = pago - impuestoPrevio;
			
			PagoComisionImportesBean pagoComision = new PagoComisionImportesBean();
			pagoComision.setIdOper(idOper);
			
			pagoComision.setImportePercibido(pago);
			pagoComision.setImporte(persepcionEfectiva);
			pagoComision.setIsrAsimilado(impuestoPrevio);
			pagoComision.setIvaAcreditable(null);
			pagoComision.setIvaRetenido(null);
			
			return pagoComision;
			
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al calcular el los impuestos del comisionista");
		}
	}
	
	private PagoComisionImportesBean calcularImpuestosComisionistaMoral(final Long idOper, final Double pago,final Date fechaPago) throws FinanMadridException {
		try {
			PagoComisionImportesBean pagoComision = new PagoComisionImportesBean();
			pagoComision.setIdOper(idOper);
			pagoComision.setImportePercibido(pago);
			pagoComision.setIvaAcreditable(calcularIvaAcreditable(idOper, pago, fechaPago));
			pagoComision.setImporte(pago + pagoComision.getIvaAcreditable());
			return pagoComision;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al calcular el los impuestos del comisionista");
		}
	}
	
	private PagoComisionImportesBean calcularImpuestosComisionistaHonorarios(final Long idOper,final Double pago,final Date fechaPago) throws FinanMadridException{
		try {
			PagoComisionImportesBean pagoComision = new PagoComisionImportesBean();
			pagoComision.setIdOper(idOper);
			pagoComision.setImportePercibido(pago);
			pagoComision.setIvaAcreditable(calcularIvaAcreditable(idOper, pago, fechaPago));
			pagoComision.setIsrRetenido(calcularIsrRetenido(pago));
			pagoComision.setIvaRetenido(calcularIvaRetenido(idOper,pago,fechaPago));
			pagoComision.setImporte(pago + pagoComision.getIvaAcreditable() - pagoComision.getIvaRetenido() - pagoComision.getIsrRetenido());
			return pagoComision;	
		}	 catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al calcular el los impuestos del comisionista");
		}
	}
	
	public Double calcularIvaRetenido(final Long idOper,final Double monto,final Date fechaPago ) throws FinanMadridException  {
		try {
			return Parser.round(monto*obtenerIvaAcreditable( idOper, fechaPago) * 2 / 3);		
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al calcular el iva retenido");
		}
	}
	
	public Double calcularIsrRetenido(final Double monto) throws FinanMadridException {	
		try {
			return monto * 0.10;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al calcular el isr retenido");
		}
	}
	
	private PagoComisionImportesBean calcularImpuestosComisionistaExterno(final Long idOper,final Double pago,final Date fechaPago) throws FinanMadridException{
		try {
			PagoComisionImportesBean pagoComision = new PagoComisionImportesBean();
			pagoComision.setIdOper(idOper);
			pagoComision.setImportePercibido(pago);
			pagoComision.setIvaAcreditable(calcularIvaAcreditable(idOper, pago, fechaPago));
			pagoComision.setIvaRetenido(calcularIvaRetenido(idOper,pago,fechaPago));
			pagoComision.setImporte(pago + pagoComision.getIvaAcreditable() - pagoComision.getIvaRetenido());
			return pagoComision;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al calcular el los impuestos del comisionista");
		}
	}
	
	public Double calcularIvaAcreditable(final Long idOper,final Double monto,final Date fechaPago )  throws FinanMadridException  {
		try {
			return Parser.round(monto*obtenerIvaAcreditable( idOper, fechaPago));
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al calcular el isr retenido");
		}
	}
	
	
	@SuppressWarnings("unchecked")
	public  double obtenerIvaAcreditable(final Long idOper, final Date fechaPago)  throws FinanMadridException  {
		try {
			//TODO: Validar factor IVA
			double iva = SiafaConstantes.IVA_VIGENTE;
		
			List<FmatftBitacoraIva> bitacora = (List<FmatftBitacoraIva>) siafaDAO.findByProperty("operaciones.idOper", idOper, FmatftBitacoraIva.class);
			
			if(bitacora.isEmpty()){

				iva = SiafaConstantes.IVA_VIGENTE;
				
			}else{
				FmatftBitacoraIva bitIva = (FmatftBitacoraIva) siafaDAO.findUniqueByProperties(FmatftBitacoraIva.class, "operaciones.idOper = ? AND " + "sysdate BETWEEN fechaInicio AND fechaFin", idOper);
			
				if(bitIva.getCatIva().getValor() == 0){	
					iva = bitIva.getCatIva().getValor();
				} else {
					iva = SiafaConstantes.IVA_VIGENTE;
				}
				
			}
			
			return getIva(iva, fechaPago);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al calcular el iva retenido");
		}
	}
	
	
	
	public  double getIva(double iva, Date fechaPago) throws FinanMadridException {
		try {
			Calendar cat = Calendar.getInstance();
			Calendar civa = Calendar.getInstance();
			CatParametros param = (CatParametros) siafaDAO.findUniqueByProperty("descripcion", "FECHA_NEW_IVA", CatParametros.class);		
			if(fechaPago != null){
				cat.setTime(fechaPago);
			}
			if(param != null){
				civa.setTime(Parser.mkDate(param.getValor()));
			}
			//TODO: Validar factor IVA
			if(cat.before(civa) && (iva == .11 || iva == .16)){	
				return iva -.01;
			}
			if(!cat.before(civa) && (iva == .10 || iva == .15)){
				return iva +.01;
			}
			return iva;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al obtener iva");
		}
		
	}
	
	
//	public Double calcularIvaRetenido(final Double monto) throws FinanMadridException {	
//		try {
//			CatIva iva = (CatIva) siafaDAO.findById(3, CatIva.class);
//			return monto * iva.getValor();
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new FinanMadridException();
//		}
//	}
	
	

	
	
}

