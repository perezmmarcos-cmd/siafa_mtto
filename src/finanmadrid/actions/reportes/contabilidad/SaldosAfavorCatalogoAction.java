package finanmadrid.actions.reportes.contabilidad;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.beans.consulta.DocumentumBean;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.DigitoVerificadorNumeracion;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.dominio.expedientes.ExpedientesService;
import finanmadrid.dominio.operaciones.CalculoDigitoVerificadorManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.credito.SaldosAfavorForm;
import finanmadrid.persistencia.filters.contabilidad.SaldosAfavorSqlFilter;
import finanmadrid.persistencia.pojo.CatBancos;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatTiposCuenta;
import finanmadrid.persistencia.pojo.FmatFtExpedienteCibanco;
import finanmadrid.persistencia.pojo.FmatfTSaldosDevoluciones;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlSaldosAfavor;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;

public class SaldosAfavorCatalogoAction extends MenuSiafaAction {
	private ExpedientesService expedientesManejador;
	
	/**
	 * 
	 */
	@SuppressWarnings("unchecked")
	@Override
	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {
		SaldosAfavorForm forma = (SaldosAfavorForm) form;
		log.info(forma.getUser().getUsuario()+": consultar SaldosAfavorCatalogoAction ");
		RegistroTiempos tiempo = new RegistroTiempos("catalogo","consultar");
		tiempo.start();

		try {
			if(Mensajes.messages.getMessage("Accion.preBan").equals(forma.getSubOp())){
						prexBank(forma);	
			}else if("consultarCatalogo".equals(forma.getSubOp())){
						
						forma.setCuenta(forma.getTxtCuenta1() + forma.getTxtCuenta2() + forma.getTxtCuenta3() + forma.getTxtCuenta4() + forma.getTxtCuenta5()
								+ forma.getTxtCuenta6() + forma.getTxtCuenta7() + forma.getTxtCuenta8() + forma.getTxtCuenta9() + forma.getTxtCuenta10() + forma.getTxtCuenta11()
								+ forma.getTxtCuenta12() + forma.getTxtCuenta13() + forma.getTxtCuenta14() + forma.getTxtCuenta15() + forma.getTxtCuenta16() + forma.getTxtCuenta17()
								+ forma.getTxtCuenta18());
					      	
						List<SqlSaldosAfavor> listSaldosAfavor = new ArrayList<SqlSaldosAfavor>();
						SaldosAfavorSqlFilter saldosAfavorSqlFilter = new SaldosAfavorSqlFilter(
								forma.getTxtContratoBitacora(),
								forma.getTxtNombreBitacora(),
								forma.getTxtPaternoBitacora(),
								forma.getTxtMaternoBitacora(),
								
								null,
								null,
								null,
								
								null,
								null,
								
								null,
								null,
								null,
								null,
								"TERCERO",
								""
						);
						listSaldosAfavor = (List<SqlSaldosAfavor>) filterService.findBySqlFilter(saldosAfavorSqlFilter);
						forma.setListaSaldosAfavor(listSaldosAfavor);
						request.setAttribute("consultaBitacoralist", forma.getListaSaldosAfavor());
						tiempo.imprimir();

					      	
			}if("cargarCatalogo".equals(forma.getSubOp())){
				
				RegistroTiempos tiempo2 = new RegistroTiempos("cargarCatalogo","consultar");
				tiempo2.start();
				
				FmatfTSaldosDevoluciones consultaBitacora = (FmatfTSaldosDevoluciones)getSiafaManejador().findUniqueByProperties(FmatfTSaldosDevoluciones.class, 
						"idSaldosDevolucion = ?" ,forma.getIdSaldosDevolucion());		
				
				if(consultaBitacora.getCuenta() == null){
					
							Operaciones operaciones = (Operaciones)getSiafaManejador().findUniqueByProperties(Operaciones.class, 
									"prospectoOperaciones.idProsOper = ?" ,forma.getIdProsOper());
							
							VwClientesProspecto vwClientesProspecto = (VwClientesProspecto)getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, 
									"idProsOper = ?" ,forma.getIdProsOper());		
							
							VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion)getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class, 
									"idProsOper = ?" ,forma.getIdProsOper());
							
							forma.setTxtContratoBitacora(operaciones.getNumeroContrato());
							forma.setTxtNombreBitacora(vwClientesProspecto.getNombre());
							forma.setTxtPaternoBitacora(vwClientesProspecto.getPaterno());
							forma.setTxtMaternoBitacora(vwClientesProspecto.getMaterno());
							forma.setTxtRfcBitacora(vwClientesProspecto.getRfc());
							if(vwProsVehiculoCotizacion.getCotizaciones().getCatTiposCuenta()!=null){
								forma.setTipoCuenta(vwProsVehiculoCotizacion.getCotizaciones().getCatTiposCuenta().getCveTipoCuenta());
							}
							if(vwProsVehiculoCotizacion.getCotizaciones().getCatBancos()!=null){
								forma.setBancos(new Long(vwProsVehiculoCotizacion.getCotizaciones().getCatBancos().getIdBanco()));
							}
							
							if(vwProsVehiculoCotizacion.getCotizaciones().getNumCuenta()!=null){
								String numCta = vwProsVehiculoCotizacion.getCotizaciones().getNumCuenta().trim();
								forma.setTxtCuenta1(numCta.substring(0, 1));
								forma.setTxtCuenta2(numCta.substring(1, 2));
								forma.setTxtCuenta3(numCta.substring(2, 3));
								forma.setTxtCuenta4(numCta.substring(3, 4));
								forma.setTxtCuenta5(numCta.substring(4, 5));
								forma.setTxtCuenta6(numCta.substring(5, 6));
								forma.setTxtCuenta7(numCta.substring(6, 7));
								forma.setTxtCuenta8(numCta.substring(7, 8));
								forma.setTxtCuenta9(numCta.substring(8, 9));
								forma.setTxtCuenta10(numCta.substring(9, 10));
								forma.setTxtCuenta11(numCta.substring(10, 11));
								forma.setTxtCuenta12(numCta.substring(11, 12));
								forma.setTxtCuenta13(numCta.substring(12, 13));
								forma.setTxtCuenta14(numCta.substring(13, 14));
								forma.setTxtCuenta15(numCta.substring(14, 15));
								forma.setTxtCuenta16(numCta.substring(15, 16));
								if (new Long(3).equals(vwProsVehiculoCotizacion.getCotizaciones().getCatTiposCuenta().getCveTipoCuenta())) {
									forma.setTxtCuenta17(numCta.substring(16, 17));
									forma.setTxtCuenta18(numCta.substring(17, 18));
								}
							}	
							
							
					
				}else{
				
							Operaciones operaciones = (Operaciones)getSiafaManejador().findUniqueByProperties(Operaciones.class, 
							"idOper = ?" ,consultaBitacora.getIdOper());
					
							forma.setTxtContratoBitacora(operaciones.getNumeroContrato());
							forma.setTxtNombreBitacora(consultaBitacora.getNombre());
							forma.setTxtPaternoBitacora(consultaBitacora.getPaterno());
							forma.setTxtMaternoBitacora(consultaBitacora.getMaterno());
							forma.setTxtRfcBitacora(consultaBitacora.getRfc());
							forma.setTipoCuenta(consultaBitacora.getCatTiposCuenta().getCveTipoCuenta());
							forma.setBancos(new Long(consultaBitacora.getCatBancos().getIdBanco()));
							
							String numCta = consultaBitacora.getCuenta().trim();
							forma.setTxtCuenta1(numCta.substring(0, 1));
							forma.setTxtCuenta2(numCta.substring(1, 2));
							forma.setTxtCuenta3(numCta.substring(2, 3));
							forma.setTxtCuenta4(numCta.substring(3, 4));
							forma.setTxtCuenta5(numCta.substring(4, 5));
							forma.setTxtCuenta6(numCta.substring(5, 6));
							forma.setTxtCuenta7(numCta.substring(6, 7));
							forma.setTxtCuenta8(numCta.substring(7, 8));
							forma.setTxtCuenta9(numCta.substring(8, 9));
							forma.setTxtCuenta10(numCta.substring(9, 10));
							forma.setTxtCuenta11(numCta.substring(10, 11));
							forma.setTxtCuenta12(numCta.substring(11, 12));
							forma.setTxtCuenta13(numCta.substring(12, 13));
							forma.setTxtCuenta14(numCta.substring(13, 14));
							forma.setTxtCuenta15(numCta.substring(14, 15));
							forma.setTxtCuenta16(numCta.substring(15, 16));
							if (new Long(3).equals(consultaBitacora.getCatTiposCuenta().getCveTipoCuenta())) {
								forma.setTxtCuenta17(numCta.substring(16, 17));
								forma.setTxtCuenta18(numCta.substring(17, 18));
							}
						}
				tiempo2.imprimir();

			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	
	}
	
	/**
	 * 
	 */
	@SuppressWarnings("unchecked")
	@Override
	protected void guardar(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, ValidationException {
		SaldosAfavorForm forma = (SaldosAfavorForm) form;
		RegistroTiempos tiempo2 = new RegistroTiempos("cargarCatalogo","consultar");
		tiempo2.start();
		log.info(forma.getUser().getUsuario()+": guardar SaldosAfavorCatalogoAction ");
		try {
			if("guardarCatalogo".equals(forma.getSubOp())){
				RegistroTiempos tiempo = new RegistroTiempos("cargarCatalogo","consultar");
				tiempo.start();
				
				forma.setCuenta(forma.getTxtCuenta1() + forma.getTxtCuenta2() + forma.getTxtCuenta3() + forma.getTxtCuenta4() + forma.getTxtCuenta5()
						+ forma.getTxtCuenta6() + forma.getTxtCuenta7() + forma.getTxtCuenta8() + forma.getTxtCuenta9() + forma.getTxtCuenta10() + forma.getTxtCuenta11()
						+ forma.getTxtCuenta12() + forma.getTxtCuenta13() + forma.getTxtCuenta14() + forma.getTxtCuenta15() + forma.getTxtCuenta16() + forma.getTxtCuenta17()
						+ forma.getTxtCuenta18());
				Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "numeroContrato like ? ","%"+forma.getTxtContratoBitacora().trim()+"%");
				
				Long digitoVerificador = 0L;

				if (DigitoVerificadorNumeracion.TARJETA_DEBITO.getId().equals(new Long(forma.getTipoCuenta()))) {
					digitoVerificador = CalculoDigitoVerificadorManejador.consultarCalculoDigitoVerificador(DigitoVerificadorNumeracion.TARJETA_DEBITO, new Long(forma.getTxtCuenta1()), new Long(
							forma.getTxtCuenta2()), new Long(forma.getTxtCuenta3()), new Long(forma.getTxtCuenta4()), new Long(forma.getTxtCuenta5()), new Long(forma.getTxtCuenta6()), new Long(
							forma.getTxtCuenta7()), new Long(forma.getTxtCuenta8()), new Long(forma.getTxtCuenta9()), new Long(forma.getTxtCuenta10()), new Long(forma.getTxtCuenta11()), new Long(
							forma.getTxtCuenta12()), new Long(forma.getTxtCuenta13()), new Long(forma.getTxtCuenta14()), new Long(forma.getTxtCuenta15()), null, null);

					if (!digitoVerificador.equals(new Long(forma.getTxtCuenta16()))) {
						throw new ValidationException("error.validacion", "La cuenta no tiene el digito verificador correcto.");
					}

				} else if (DigitoVerificadorNumeracion.CLABE_INTERBANCARIA.getId().equals(new Long(forma.getTipoCuenta()))) {
					//if(!SiafaConstantes.BANCOMER_CLAVE.equals(forma.getBancos())){
						digitoVerificador = CalculoDigitoVerificadorManejador.consultarCalculoDigitoVerificador(DigitoVerificadorNumeracion.CLABE_INTERBANCARIA, new Long(forma.getTxtCuenta1()),
								new Long(forma.getTxtCuenta2()), new Long(forma.getTxtCuenta3()), new Long(forma.getTxtCuenta4()), new Long(forma.getTxtCuenta5()), new Long(forma.getTxtCuenta6()),
								new Long(forma.getTxtCuenta7()), new Long(forma.getTxtCuenta8()), new Long(forma.getTxtCuenta9()), new Long(forma.getTxtCuenta10()), new Long(forma.getTxtCuenta11()),
								new Long(forma.getTxtCuenta12()), new Long(forma.getTxtCuenta13()), new Long(forma.getTxtCuenta14()), new Long(forma.getTxtCuenta15()),
								new Long(forma.getTxtCuenta16()), new Long(forma.getTxtCuenta17()));

						if (!digitoVerificador.equals(new Long(forma.getTxtCuenta18()))) {
							forma.setMensajeGuardarCatalogo("La cuenta no tiene el digito verificador correcto. ["+digitoVerificador+"]");								

							throw new ValidationException("error.validacion", "La cuenta no tiene el digito verificador correcto. ["+digitoVerificador+"]");
						}						
					//}
				}
				
				List<FmatfTSaldosDevoluciones> consultaBitacoralist = (List<FmatfTSaldosDevoluciones>) 
				getSiafaManejador().findByProperties(FmatfTSaldosDevoluciones.class, 
						"operaciones.idOper = ? ",
						operaciones.getIdOper());	
				
				if(!consultaBitacoralist.isEmpty()){
					for (FmatfTSaldosDevoluciones element : consultaBitacoralist) {
							element.setCatBancos(new CatBancos(forma.getBancos()));
							element.setCatTiposCuenta(new CatTiposCuenta(forma.getTipoCuenta()));
							element.setCuenta(forma.getCuenta());
							element.setMaterno(forma.getTxtMaternoBitacora());
							element.setNombre(forma.getTxtNombreBitacora());
							element.setPaterno(forma.getTxtPaternoBitacora());
							element.setRfc(forma.getTxtRfcBitacora());
							getSiafaManejador().guardar(element);
						}
						forma.setMensajeGuardarCatalogo("SE GUARDO EXITOSAMENTE...");
				}
				
				
				tiempo.imprimir();

						
			}else if("cambioEstatus".equals(forma.getSubOp())){
				
				RegistroTiempos tiempo = new RegistroTiempos("cambioEstatus","guardar");
				tiempo.start();
				
				Operaciones operaciones = (Operaciones)getSiafaManejador().findUniqueByProperties(Operaciones.class, 
						"idOper = ?" ,forma.getIdOper());	
				ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones)getSiafaManejador().findUniqueByProperties(ProspectoOperaciones.class, 
						"idProsOper = ?" ,operaciones.getProspectoOperaciones().getIdProsOper());	
				
				
				
					List<FmatfTSaldosDevoluciones> consultaBitacoralist = (List<FmatfTSaldosDevoluciones>) 
					getSiafaManejador().findByProperties(FmatfTSaldosDevoluciones.class, 
							"operaciones.idOper = ? and idSaldosDevolucion = ?",
							 forma.getIdOper(), forma.getIdSaldosDevolucion());	
					
					for (FmatfTSaldosDevoluciones element : consultaBitacoralist) {
						if(SiafaConstantes.POR_VALIDAR.equals(element.getFmatfTestatusSaldos().getIdEstatusSaldos())){
							
							
							List<DocumentumBean> lstDocum = null;
							CatParametros catParametrosExpedientes = (CatParametros)  siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_EXPEDIENTES_CIBANCO);
							if("ACTIVO".equals(catParametrosExpedientes.getValor())){
							
								List<FmatFtExpedienteCibanco> fmatFtExpedienteCibancoLista = (List<FmatFtExpedienteCibanco>) siafaManejador.findByProperties(FmatFtExpedienteCibanco.class, "prospectoOperaciones.idProsOper = ? ",forma.getIdProsOper());
								if(!fmatFtExpedienteCibancoLista.isEmpty()) {
									lstDocum = expedientesManejador.consultarExpedientesCiBanco(forma.getIdProsOper().toString(), prospectoOperaciones.getRfc(), forma.getUser());
								}else{
									lstDocum = expedientesManejador.consultarExpedientes(forma.getIdProsOper().toString(), prospectoOperaciones.getRfc(), forma.getUser());
								}
							
							}else {
								lstDocum = expedientesManejador.consultarExpedientes(forma.getIdProsOper().toString(), prospectoOperaciones.getRfc(), forma.getUser());
								
							}
									
									
									if(validarExpedientes(lstDocum).equals("EXPEDIENTE_COMPLETO")){
										element.getFmatfTestatusSaldos().setIdEstatusSaldos(SiafaConstantes.POR_PAGAR);
										element.setFechaValidarPorPagar(new Date());
										getSiafaManejador().guardar(element);
										forma.setMensajeGuardarCatalogo("SE CAMBIO ESTATUS [POR PAGAR] EXITOSAMENTE...");								
									}else{
										forma.setMensajeGuardarCatalogo("NO SE PUEDE CAMBIAR ESTATUS, POR EXPEDIENTE INCOMPLETO");								
									}
						}else{
							forma.setMensajeGuardarCatalogo("NO SE PUEDE CAMBIAR ESTATUS, CUANDO EL ESTATUS ES: "+element.getFmatfTestatusSaldos().getDescripcion());
						}
					}
					tiempo.imprimir();

			}		
			
		} catch (ValidationException e) {
			e.printStackTrace();
		}
		
	}
	
	/**
	 * 
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		SaldosAfavorForm forma = (SaldosAfavorForm) form;
		log.info(forma.getUser().getUsuario()+": generarArchivo SaldosAfavorCatalogoAction ");

		RegistroTiempos tiempo = new RegistroTiempos("generarArchivo","consultar");
		tiempo.start();
		
			List<SqlSaldosAfavor> listSaldosAfavor = new ArrayList<SqlSaldosAfavor>();
			SaldosAfavorSqlFilter saldosAfavorSqlFilter = new SaldosAfavorSqlFilter(
					forma.getTxtContrato(),
					forma.getTxtNombre(),
					forma.getTxtPaterno(),
					forma.getTxtMaterno(),
					
					forma.getComboPropietario(),
					forma.getComboEstatus(),
					forma.getComboPeriodoLiquidacion(),
					
					forma.getFechaInicio(),
					forma.getFechaFinal(),
					
					forma.getTxtRfcBitacora(),
					forma.getTipoCuenta(),
					forma.getBancos(),
					forma.getCuenta(),
					
					"TERCERO",
					""
			);
			listSaldosAfavor = (List<SqlSaldosAfavor>) filterService.findBySqlFilter(saldosAfavorSqlFilter);
			forma.setListaSaldosAfavor(listSaldosAfavor);
				
			tiempo.imprimir();

			RegistroTiempos tiempo2 = new RegistroTiempos("generarArchivo","exportar");
			tiempo2.start();
			
			
			try {
				Map<String,List<?>> contenidoMap = new HashMap<String, List<?>>();
				ArchivosExcelHoja[] reportesArray = ArchivosExcelHoja.getByArchivo(Archivos.SALDOS_A_FAVOR);
				for (ArchivosExcelHoja hoja: reportesArray) {
					if (listSaldosAfavor != null){
						contenidoMap.put(hoja.getTitulo(), listSaldosAfavor);
					}
				}
				generadorExcel.generarArchivo(Archivos.SALDOS_A_FAVOR,"Saldos_a_favor",response, contenidoMap);
			} catch (Exception e) {
				e.printStackTrace();
			}
			forma.setForward(null);
			
			tiempo.imprimir();
		
	}
	/**
	 * 
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		SaldosAfavorForm forma = (SaldosAfavorForm) form;
		
		forma.setListaBanco(catalogosService.getCatalogoComoClaveDescripcion(CatBancos.class, "idBanco", "descripcion"));
		forma.setListaTipoCta(catalogosService.getCatalogoComoClaveDescripcion(CatTiposCuenta.class, "cveTipoCuenta", "descripcion"));
	}

	/**
	 * 
	 * @param i
	 * @return
	 */
	static public List<NombreValor> llenaHoraMinutos(int i) {
		List<NombreValor> datos = new ArrayList<NombreValor>();
		for (int j = 0; j < i; j++) {
			String.valueOf(j);
			datos.add(new NombreValor(Parser.lpad(String.valueOf(j), '0', 2),
					Parser.lpad(String.valueOf(j), '0', 2)));
		}
		return datos;
	}
	
	/**
	 * 
	 * @param idBank
	 * @return
	 * @throws FinanMadridException
	 */
	public String prexBank(Long idBank) throws FinanMadridException{
		if (idBank == null)
			return null;
		CatBancos bank = (CatBancos) getSiafaManejador().findUniqueByProperties(CatBancos.class, "idBanco = ?",idBank);
		if (bank == null || bank.getCveBanco() == null)
			return null;
		return bank.getCveBanco();
	}
	
	public void prexBank(SaldosAfavorForm bean) throws FinanMadridException{
		try {
			if (!Parser.isCad(bean.getBancos().toString()))
				return;
			String prex = prexBank(Parser.mkLong(bean.getBancos().toString()));
			if (prex == null)
				return;
			bean.setTxtCuenta1(prex.substring(0, 1));
			bean.setTxtCuenta2(prex.substring(1, 2));
			bean.setTxtCuenta3(prex.substring(2, 3));
			bean.setTxtValCuenta1(prex.substring(0, 1));
			bean.setTxtValCuenta2(prex.substring(1, 2));
			bean.setTxtValCuenta3(prex.substring(2, 3));
		} catch (Exception e) {
			throw new FinanMadridException(e);
		}
		
	}
	
	/**
	 * 
	 * @param validaExpedienteBean
	 * @return
	 * @throws FinanMadridException
	 */
	public String validarExpedientes(List<DocumentumBean> validaExpedienteBean)throws FinanMadridException{
		try {
			boolean  CONTRATO_FACTURAS=false;
			String mensaje = "";
			
			for (DocumentumBean elemento : validaExpedienteBean) {
				if("REGI_C".equals(elemento.getCategoria())){
					CONTRATO_FACTURAS=true;
				}
			}
			
			if(CONTRATO_FACTURAS == true){
				mensaje = "EXPEDIENTE_COMPLETO";
			}else{
				mensaje = "EXPEDIENTE_INCOMPLETO";
			}
			
			return mensaje;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al validar expediente");
		}
		
	}
	

	public void setExpedientesManejador(ExpedientesService expedientesManejador) {
		this.expedientesManejador = expedientesManejador;
	}
	

}
