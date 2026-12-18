package finanmadrid.actions.reportes.contabilidad;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.ArchivoUtil;
import org.fmm.logger.RegistroTiempos;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.fmm.sc.ftp.FTPUtil;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.beans.consulta.DocumentumBean;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.CobrosConstantes;
import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.dominio.expedientes.ExpedientesService;
import finanmadrid.dominio.reportes.credito.SaldosAfavorService;
import finanmadrid.dominio.reportes.finanzas.ReportesContabilidadService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.credito.SaldosAfavorForm;
import finanmadrid.persistencia.filters.contabilidad.SaldosAfavorSqlFilter;
import finanmadrid.persistencia.pojo.CatBancos;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.FmatFtExpedienteCibanco;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.FmatfTSaldosAfavor;
import finanmadrid.persistencia.pojo.FmatfTSaldosDevoluciones;
import finanmadrid.persistencia.pojo.FmatfTestatusSaldos;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.SqlSaldosAfavor;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwFechaPeriodoConta;
import hildebrando.framework.util.mail.SMTPTempPLD;

public class SaldosAfavorAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(SaldosAfavorAction.class);

	private ReportesContabilidadService reportesContabilidadManejador;
	private ExpedientesService expedientesManejador;
	
	private SaldosAfavorService saldosAfavorManejador;
	private ContabilidadService contabilidadManejador;

	
	protected void eliminar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {

		SaldosAfavorForm forma = (SaldosAfavorForm) form;
		log.info(forma.getUser().getUsuario()+": consultar SaldosAfavorAction ");
	
		
		String usuarioElimina = ""; 
		CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", CobrosConstantes.USUARIO_ELIMINA_SALDOS_A_FAVOR);
		usuarioElimina = catParametros.getValor();
		
		if(usuarioElimina.equals(forma.getUser().getUsuario())){
			FmatfTSaldosDevoluciones fmatfTSaldosDevoluciones = (FmatfTSaldosDevoluciones) 
			getSiafaManejador().findUniqueByProperties(FmatfTSaldosDevoluciones.class,"idSaldosDevolucion = ?",forma.getIdSaldosDevolucion());	

			   if (fmatfTSaldosDevoluciones != null ){
				   		if(SiafaConstantes.NOTIFICADO.equals(fmatfTSaldosDevoluciones.getFmatfTestatusSaldos().getIdEstatusSaldos())){
						   	   FmatfTSaldosAfavor fmatfTSaldosAfavor = saldosAfavorManejador.eliminarReversoDevoluciones(fmatfTSaldosDevoluciones.getOperaciones().getIdOper());
							   contabilidadManejador.ejecutarGeneradorContabilidad(fmatfTSaldosAfavor, DireccionContable.REVERSO, Transaccion.COBRO_SALDOS_A_FAVOR.getId());
				   		}
			   }else{
				   forma.setMensajeGuardarCatalogo("No existe información para eliminar ");
			   }
			   
			   
		}else{
			   forma.setMensajeGuardarCatalogo("Para poder eliminar se necesita el usuario: "+usuarioElimina+"");
		}
		   
	}
	
	/**
	 * 
	 */
	@SuppressWarnings("unchecked")
	@Override
	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {
		SaldosAfavorForm forma = (SaldosAfavorForm) form;
		log.info(forma.getUser().getUsuario()+": consultar SaldosAfavorAction ");
		
		if("cargarSaldosFavor".equals(forma.getSubOp())){
			
			RegistroTiempos tiempo = new RegistroTiempos("cargarSaldosFavor","consultar");
			tiempo.start();

			
			List<SqlSaldosAfavor> listSaldosAfavor = new ArrayList<SqlSaldosAfavor>();
			SaldosAfavorSqlFilter saldosAfavorSqlFilter = new SaldosAfavorSqlFilter(
					forma.getTxtContrato().trim(),
					forma.getTxtNombre().trim(),
					forma.getTxtPaterno().trim(),
					forma.getTxtMaterno().trim(),
					
					forma.getComboPropietario(),
					forma.getComboEstatus(),
					forma.getComboPeriodoLiquidacion(),
					
					forma.getFechaInicio(),
					forma.getFechaFinal(),
					null,
					null,
					null,
					null,
					"TERCERO",
					""
					
			);
			listSaldosAfavor = (List<SqlSaldosAfavor>) filterService.findBySqlFilter(saldosAfavorSqlFilter);
			forma.setListaSaldosAfavor(listSaldosAfavor);
			request.setAttribute("listaSaldosAfavor", forma.getListaSaldosAfavor());
			tiempo.imprimir();

		}else if("consultarPago".equals(forma.getSubOp())){
			RegistroTiempos tiempo = new RegistroTiempos("consultarPago","consultar");
			tiempo.start();

			List<SqlSaldosAfavor> listSaldosAfavor = new ArrayList<SqlSaldosAfavor>();
			SaldosAfavorSqlFilter saldosAfavorSqlFilter = new SaldosAfavorSqlFilter(
					forma.getTxtContratoPago().trim(),
					forma.getTxtNombrePago().trim(),
					forma.getTxtPaternoPago().trim(),
					forma.getTxtMaternoPago().trim(),
					null,
					forma.getComboEstatus(),
					forma.getComboPeriodoLiquidacionPago(),
					forma.getFechaInicioPago(),
					forma.getFechaFinalPago(),
					
//					Parser.formatoFechaHoraMinuto(forma.getFechaInicioPago(),forma.getCboHoraIni(),forma.getCboMinIni()),
//					Parser.formatoFechaHoraMinuto(forma.getFechaFinalPago(),forma.getCboHoraFin(),forma.getCboMinFin()),
//					
					null,
					null,
					null,
					null,
					"TERCERO",
					"PAGO_SALDOS"
			);
			listSaldosAfavor = (List<SqlSaldosAfavor>) filterService.findBySqlFilter(saldosAfavorSqlFilter);
			forma.setListaSaldosAfavor(listSaldosAfavor);
			request.setAttribute("listaPagosSaldosAfavor", listSaldosAfavor);
			tiempo.imprimir();
			
		}
		

	}
	
	/**
	 * 
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		SaldosAfavorForm forma = (SaldosAfavorForm) form;
		log.info(forma.getUser().getUsuario()+": generarArchivo ");
	    if("generarTxtLayout".equals(forma.getSubOp())){
			RegistroTiempos tiempo = new RegistroTiempos("generarTxtBancomerSaldoAfavor","exportar");
			tiempo.start();
			
	    	generarTxtBancomerSaldoAfavor(mapping, forma, request, response);
	    	generarTxtInterbancarioSaldoAfavor(mapping, forma, request, response);
	    	
	    	forma.setForward("EXITO");
	    	
	    	forma.setMensajeGuardarCatalogo("Se guardo el layout...");
	    	tiempo.imprimir();
	    
	    }else if("generarXlsPago".equals(forma.getSubOp())){
			RegistroTiempos tiempo = new RegistroTiempos("generarXlsPago","consultar");
			tiempo.start();
	
			List<SqlSaldosAfavor> listSaldosAfavor = new ArrayList<SqlSaldosAfavor>();
			SaldosAfavorSqlFilter saldosAfavorSqlFilter = new SaldosAfavorSqlFilter(
					forma.getTxtContratoPago().trim(),
					forma.getTxtNombrePago().trim(),
					forma.getTxtPaternoPago().trim(),
					forma.getTxtMaternoPago().trim(),
					forma.getComboPropietarioPago(),
					forma.getComboEstatus(),
					forma.getComboPeriodoLiquidacionPago(),
					forma.getFechaInicioPago(),
					forma.getFechaFinalPago(),

//					Parser.formatoFechaHoraMinuto(forma.getFechaInicioPago(),forma.getCboHoraIni(),forma.getCboMinIni()),
//					Parser.formatoFechaHoraMinuto(forma.getFechaFinalPago(),forma.getCboHoraFin(),forma.getCboMinFin()),
					null,
					null,
					null,
					null,
					"TERCERO",
					"PAGO_SALDOS"
			);
			listSaldosAfavor = (List<SqlSaldosAfavor>) filterService.findBySqlFilter(saldosAfavorSqlFilter);
			forma.setListaSaldosAfavor(listSaldosAfavor);
				
	    	tiempo.imprimir();

			RegistroTiempos tiempo2 = new RegistroTiempos("generarXlsPago","exportar");
			tiempo.start();
			try {
				Map<String,List<?>> contenidoMap = new HashMap<String, List<?>>();
				ArchivosExcelHoja[] reportesArray = ArchivosExcelHoja.getByArchivo(Archivos.SALDOS_A_FAVOR_CUENTAS);
				for (ArchivosExcelHoja hoja: reportesArray) {
					if (listSaldosAfavor != null){
						contenidoMap.put(hoja.getTitulo(), listSaldosAfavor);
					}
				}
				generadorExcel.generarArchivo(Archivos.SALDOS_A_FAVOR_CUENTAS,"Saldos_a_favor_cuentas",response, contenidoMap);
			} catch (Exception e) {
				e.printStackTrace();
			}
			forma.setForward(null);
	    	
			tiempo2.imprimir();

			
		}else if("generarXls".equals(forma.getSubOp())){
			RegistroTiempos tiempo = new RegistroTiempos("generarXls","consultar");
			tiempo.start();

			List<SqlSaldosAfavor> listSaldosAfavor = new ArrayList<SqlSaldosAfavor>();
			SaldosAfavorSqlFilter saldosAfavorSqlFilter = new SaldosAfavorSqlFilter(
					forma.getTxtContrato().trim(),
					forma.getTxtNombre().trim(),
					forma.getTxtPaterno().trim(),
					forma.getTxtMaterno().trim(),
					
					forma.getComboPropietario(),
					forma.getComboEstatus(),
					forma.getComboPeriodoLiquidacion(),
					
					forma.getFechaInicio(),
					forma.getFechaFinal(),
					null,
					null,
					null,
					null,
					"TERCERO",
					""
			);
			listSaldosAfavor = (List<SqlSaldosAfavor>) filterService.findBySqlFilter(saldosAfavorSqlFilter);
			forma.setListaSaldosAfavor(listSaldosAfavor);
			tiempo.imprimir();

			RegistroTiempos tiempo2 = new RegistroTiempos("generarXls","exportar");
			tiempo.start();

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
			tiempo2.imprimir();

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
		log.info(forma.getUser().getUsuario()+": guardar SaldosAfavorAction ");
		RegistroTiempos tiempo = new RegistroTiempos("cambioEstatus","guardar");
		tiempo.start();
		try {
			if("cambioEstatus".equals(forma.getSubOp())){
				
				VwClientesProspecto vwClientesProspecto = (VwClientesProspecto)getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, 
						"idProsOper = ?" ,forma.getIdProsOper());	
				
					List<FmatfTSaldosDevoluciones> consultaBitacoralist = (List<FmatfTSaldosDevoluciones>) 
					getSiafaManejador().findByProperties(FmatfTSaldosDevoluciones.class,"idSaldosDevolucion = ?",forma.getIdSaldosDevolucion());	
					for (FmatfTSaldosDevoluciones element : consultaBitacoralist) {
						if(SiafaConstantes.POR_VALIDAR.equals(element.getFmatfTestatusSaldos().getIdEstatusSaldos())){
							
									
									List<DocumentumBean> lstDocum = null;
									CatParametros catParametrosExpedientes = (CatParametros)  siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_EXPEDIENTES_CIBANCO);
									if("ACTIVO".equals(catParametrosExpedientes.getValor())){
									
										List<FmatFtExpedienteCibanco> fmatFtExpedienteCibancoLista = (List<FmatFtExpedienteCibanco>) siafaManejador.findByProperties(FmatFtExpedienteCibanco.class, "prospectoOperaciones.idProsOper = ? ",forma.getIdProsOper());
										if(!fmatFtExpedienteCibancoLista.isEmpty()) {
											lstDocum = expedientesManejador.consultarExpedientesCiBanco(forma.getIdProsOper().toString(), vwClientesProspecto.getRfc(), forma.getUser());
										}else{
											lstDocum = expedientesManejador.consultarExpedientes(forma.getIdProsOper().toString(), vwClientesProspecto.getRfc(), forma.getUser());
										}
									
									}else {
										lstDocum = expedientesManejador.consultarExpedientes(forma.getIdProsOper().toString(), vwClientesProspecto.getRfc(), forma.getUser());
										
									}
									
									if(validarExpedientes(lstDocum).equals("EXPEDIENTE_COMPLETO")){
										element.getFmatfTestatusSaldos().setIdEstatusSaldos(SiafaConstantes.POR_PAGAR);
										element.setFechaValidarPorPagar(new Date());
										getSiafaManejador().guardar(element);
										forma.setMensajeGuardarCatalogo("SE CAMBIO ESTATUS EXITOSAMENTE...");		
										
										SMTPTempPLD smtp = new SMTPTempPLD();
										String direccion= "erjimenez@finanmadrid.com.mx";
										String [] ccp = {"itinajeros@finanmadrid.com.mx","salejandro@finanmadrid.com.mx","maguirre@finanmadrid.com.mx"}; 
										
										//for (FmatfTSaldosDevoluciones element : saldosAfavorManejador.consultarBitacoraSaldos()) {
											smtp.sendSaldosAfavorAdmin
											("Creditos con saldo a favor por pagar"
													, direccion
													, ccp
													, null
													, null
													, false
													, null
													, null
													, "Nombre: "+element.getNombre()+" "+element.getPaterno()+" "+element.getMaterno()+" Contrato: "+element.getOperaciones().getNumeroContrato()+" Saldo a Favor: "+Parser.toMoneda(element.getSaldoAfavor())+ "Cuenta: "+element.getCuenta()
													, ""
													,null
													,new Long(0L));
										//}
										
										
										
									}else{
										forma.setMensajeGuardarCatalogo("NO SE PUEDE CAMBIAR ESTATUS, POR EXPEDIENTE INCOMPLETO");								
									}
						}else{
							forma.setMensajeGuardarCatalogo("NO SE PUEDE CAMBIAR ESTATUS, CUANDO ES: "+element.getFmatfTestatusSaldos().getDescripcion());
						}
					}

			}else if("cambioEstatusRevision".equals(forma.getSubOp())){

				
					List<FmatfTSaldosDevoluciones> consultaBitacoralist = (List<FmatfTSaldosDevoluciones>) 
					getSiafaManejador().findByProperties(FmatfTSaldosDevoluciones.class,"idSaldosDevolucion = ?",forma.getIdSaldosDevolucion());	
					
					for (FmatfTSaldosDevoluciones element : consultaBitacoralist) {
						if(SiafaConstantes.PENDIENTE.equals(element.getFmatfTestatusSaldos().getIdEstatusSaldos()) ||
								SiafaConstantes.REVISION.equals(element.getFmatfTestatusSaldos().getIdEstatusSaldos()) ){
							
							if(SiafaConstantes.REVISION.equals(element.getFmatfTestatusSaldos().getIdEstatusSaldos())){
								element.getFmatfTestatusSaldos().setIdEstatusSaldos(SiafaConstantes.PENDIENTE);
								getSiafaManejador().guardar(element);
								forma.setMensajeGuardarCatalogo("SE CAMBIO ESTATUS EXITOSAMENTE...");		
							}else if(SiafaConstantes.PENDIENTE.equals(element.getFmatfTestatusSaldos().getIdEstatusSaldos())){
								element.getFmatfTestatusSaldos().setIdEstatusSaldos(SiafaConstantes.REVISION);
								getSiafaManejador().guardar(element);
								forma.setMensajeGuardarCatalogo("SE CAMBIO ESTATUS EXITOSAMENTE...");		
							}
									
						}else{
							forma.setMensajeGuardarCatalogo("NO SE PUEDE CAMBIAR ESTATUS, CUANDO ES: "+element.getFmatfTestatusSaldos().getDescripcion());
						}
					}
				
				
			}	
			tiempo.start();

		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	

	/**
	 * 
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		SaldosAfavorForm forma = (SaldosAfavorForm) form;
		log.info(forma.getUser().getUsuario()+": obtenerDatosInicilizacionPantalla generarArchivo ");

		//para condicionar la columna de eliminar en el display:table del jsp
		if("FM0093".equals(forma.getUser().getUsuario())){
			forma.setFlagEstatatusNotificado("activo");
			
		}
		
		RelUsuarioPerfiles relUsuarioPerfiles = (RelUsuarioPerfiles) getSiafaManejador().findUniqueByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ",forma.getUser().getIdUsuario());
		CatPerfiles catPerfiles = (CatPerfiles) getSiafaManejador().findUniqueByProperties(CatPerfiles.class, "cvePerfil = ? ", relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil());
		
		if(AperturaConstantes.PERFIL_ADMINISTRACION.equals(catPerfiles.getCvePerfil()) ||
				AperturaConstantes.PERFIL_ADMINISTRACION_GERENTE.equals(catPerfiles.getCvePerfil()) ||
					AperturaConstantes.PERFIL_SIAFA.equals(catPerfiles.getCvePerfil())){
			forma.setTesoreriaAdmin("ADMIN");
		}else if(AperturaConstantes.PERFIL_TESORERIA.equals(catPerfiles.getCvePerfil())){
			forma.setTesoreriaAdmin("TESORERIA");
		}else if(AperturaConstantes.PERFIL_SIAFA.equals(catPerfiles.getCvePerfil())){
			forma.setTesoreriaAdmin("SOPORTEPRO");
		}
		
		forma.setListaPropietario(catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatPropietario.class, "idPropietario", "descripcion"));
		forma.setListaEstatus(catalogosService.getCatalogoComoClaveDescripcion(FmatfTestatusSaldos.class, "idEstatusSaldos", "descripcion"));
		forma.setListaPeriodoLiquidacion(catalogosService.getCatalogoComoClaveDescripcion(VwFechaPeriodoConta.class, "idPeriodo", "periodo", Order.desc("idPeriodo")));
	
		forma.setListaPropietarioPago(catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatPropietario.class, "idPropietario", "descripcion"));
		forma.setListaPeriodoLiquidacionPago(catalogosService.getCatalogoComoClaveDescripcion(VwFechaPeriodoConta.class, "idPeriodo", "periodo", Order.desc("idPeriodo")));
		
		forma.setLstHoraIni(SiafaConstantes.llenaHoraMinutos(24));
		forma.setLstHoraFin(SiafaConstantes.llenaHoraMinutos(24));
		forma.setLstMinIni(SiafaConstantes.llenaHoraMinutos(60));
		forma.setLstMinFin(SiafaConstantes.llenaHoraMinutos(60));
		
		
	}

	;
	
	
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
	
	/**
	 * 
	 * @param bean
	 * @throws FinanMadridException
	 */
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
	

	
	
	
	
	private void generarTxtBancomerSaldoAfavor(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		SaldosAfavorForm forma = (SaldosAfavorForm) form;

		StringBuilder registros = new StringBuilder();
		//CatParametrosExtDAO catParam = new CatParametrosExtDAO(); 
		//CatParametros cp = catParam.findById(SiafaConstantes.PATH_ARCHIVOS_PAGOS_COMISIONISTAS);
		String pathParam = ParametrosSistema.obtenerValor(IndiceParametros.PATH_ARCHIVOS_PAGOS_COMISIONISTAS);

		String patron = "dd-MM-yyyy";
		String patHor = "hhmmss";
		SimpleDateFormat formato = new SimpleDateFormat(patron);
		SimpleDateFormat formHor = new SimpleDateFormat(patHor);
		String hora = formHor.format(new Date());
		String nombreArchivo = "_Transferencia_BBVA_SaldosAfavor";
		try {
			log.info(forma.getUser().getUsuario() + ": generarTxtBancomerSaldoAfavor BANCOMER...");
			List<String> lineas = reportesContabilidadManejador.generarTxtPagoSaldosPendientesBancomer(
					forma.getTxtContratoPago(),
					forma.getTxtNombrePago(),
					forma.getTxtPaternoPago(),
					forma.getTxtMaternoPago(),
					forma.getComboPropietarioPago(),
					forma.getComboPeriodoLiquidacionPago(),
					forma.getFechaInicioPago(),
					forma.getCboHoraIni(),
					forma.getCboMinIni(),
					forma.getFechaFinalPago(),
					forma.getCboHoraFin(),
					forma.getCboMinFin(),
					forma.getBancos(),
					"BANCOMER"
			);
			
			for (String linea : lineas) {
				registros.append(linea+"\r\n");
			}
			try{
				ArchivoUtil.generarArchivoTxt(pathParam, formato.format(new Date())+hora+nombreArchivo, registros);
				FTPUtil.enviarArchivoFTP(pathParam, formato.format(new Date())+hora+nombreArchivo, 2);
			}catch(Exception e){
				e.printStackTrace();
				throw new FinanMadridException(e);
			}
			//((BaseForm) form).setForward("COMISIONBBVA");
		} catch (Exception e) {
			SiafaHandlerException.handler(e, forma);
			forma.setForward("PRNTERROR");
		}
		//return mapping.findForward(null);
	}
	
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	private void generarTxtInterbancarioSaldoAfavor(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		SaldosAfavorForm forma = (SaldosAfavorForm) form;
		StringBuilder registros = new StringBuilder();
		//CatParametrosExtDAO catParam = new CatParametrosExtDAO(); 
		String pathParam = ParametrosSistema.obtenerValor(IndiceParametros.PATH_ARCHIVOS_PAGOS_COMISIONISTAS);
		//CatParametros cp = catParam.findById(SiafaConstantes.PATH_ARCHIVOS_PAGOS_COMISIONISTAS);
		String patron = "dd-MM-yyyy";
		String patHor = "hhmmss";
		SimpleDateFormat formato = new SimpleDateFormat(patron);
		SimpleDateFormat formHor = new SimpleDateFormat(patHor);
		String hora = formHor.format(new Date());
		String nombreArchivo = "_Transferencia_Interbancario_SaldosAfavor";
		try {
			log.info(forma.getUser().getUsuario() + ": Generando arhivo txt de pagos comisionistas INTERBANCARIO...");
			List<String> lineas = reportesContabilidadManejador.generarTxtPagoSaldosPendientesInterbancario(
					
					forma.getTxtContratoPago(),
					forma.getTxtNombrePago(),
					forma.getTxtPaternoPago(),
					forma.getTxtMaternoPago(),
					forma.getComboPropietarioPago(),
					forma.getComboPeriodoLiquidacionPago(),
					forma.getFechaInicioPago(),
					forma.getCboHoraIni(),
					forma.getCboMinIni(),
					forma.getFechaFinalPago(),
					forma.getCboHoraFin(),
					forma.getCboMinFin(),
					forma.getBancos()
			
			
			);
			
			for (String linea : lineas) {
				registros.append(linea+"\r\n");
			}
			try{
				ArchivoUtil.generarArchivoTxt(pathParam, formato.format(new Date())+hora+nombreArchivo, registros);
				FTPUtil.enviarArchivoFTP(pathParam, formato.format(new Date())+hora+nombreArchivo, 2);
				
			}catch(Exception e){
				e.printStackTrace();
				throw new FinanMadridException(e);
			}
			//((BaseForm) form).setForward("COMISIONINTB");
		} catch (Exception e) {
			SiafaHandlerException.handler(e, forma);
			forma.setForward("PRNTERROR");
		}
		//return mapping.findForward(null);
	}
	
	

	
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


	public void setReportesContabilidadManejador(
			ReportesContabilidadService reportesContabilidadManejador) {
		this.reportesContabilidadManejador = reportesContabilidadManejador;
	}

	public void setSaldosAfavorManejador(SaldosAfavorService saldosAfavorManejador) {
		this.saldosAfavorManejador = saldosAfavorManejador;
	}

	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}
	
	
	
	

}
