package finanmadrid.actions.procesos.cobros;

import java.io.PrintWriter;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;
import org.hibernate.criterion.Order;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.procesos.cobros.AsientosEditablesForm;
import finanmadrid.persistencia.filters.contabilidad.CuentasPorTransaccionSqlFilter;
import finanmadrid.persistencia.pojo.AsientosContables;
import finanmadrid.persistencia.pojo.CatCuentasContables;
import finanmadrid.persistencia.pojo.CatGuias;
import finanmadrid.persistencia.pojo.CatTransacciones;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.FmatfTbitacoraContabilidadManual;
import finanmadrid.persistencia.pojo.SqlCuentasPorTransaccion;
import finanmadrid.persistencia.pojo.VwFechaPeriodoConta;
import finanmadrid.persistencia.servicios.CatalogosService;
import finanmadrid.persistencia.servicios.FilterService;

public class AsientosEditablesAction extends SiafaBaseAction{
	
	private static final Log log = LogFactory.getLog(AsientosEditablesAction.class);
	
	private FilterService filterService;
	private CatalogosService catalogosService; 
	private ContabilidadService contabilidadManejador; 

	@SuppressWarnings("unchecked")
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {

		AsientosEditablesForm forma = (AsientosEditablesForm) baseForm;		

		if (forma.getOp() != null){
			if("insertarAsiento".equals(forma.getOp())){
				log.info(forma.getUsr()+": insertarAsiento...");
				
				RegistroTiempos tiempo = new RegistroTiempos("CONTABILIDAD_MANUAL","INSERTAR");
				tiempo.start();
				Contabilidad contabilidad = contabilidadManejador.guardarContabilidad();
				contabilidadManejador.guardarAsientoIndividual(contabilidad, forma.getIdCuenta(), forma.getReferencia(), forma.getIdTransaccion()
						, forma.getImporteDinero(), forma.getNaturaleza(), 
						forma.getReciboConta(), forma.getIdOper(), forma.getReferencia(), forma.getReverso(), forma.getSubIdentificador(), forma.getUser().getIdUsuario());
				forma.setMensajeExito("Se inserto el contable correctamente..");
				
				
				if(forma.getIdTransaccion() != null){
					
					CatTransacciones catTransacciones =(CatTransacciones) siafaManejador.findUniqueByProperties (CatTransacciones.class, "idTransaccion = ?", Parser.mkLong(forma.getIdTransaccion()));
					forma.setNombreTransaccion(catTransacciones.getDescripcion());
					
				   CuentasPorTransaccionSqlFilter  filter =new CuentasPorTransaccionSqlFilter(Parser.mkLong(forma.getIdTransaccion()));
				   List <SqlCuentasPorTransaccion> lista = (List <SqlCuentasPorTransaccion>) filterService.findBySqlFilter(filter);
				   if(!lista.isEmpty()){
					   for (SqlCuentasPorTransaccion element : lista) {
						   forma.getListaCuentasFormateada().add(new ClaveDescripcion(element.getIdCuenta(),element.getNombreCuenta()));
					   }
				   }
				}
				
				
				tiempo.detener();
				tiempo.imprimir();
				
				
				
			}else if("generarAsientosContables".equals(forma.getOp())){
				log.info(forma.getUsr()+": generarAsientosContables...");
				
				RegistroTiempos tiempo = new RegistroTiempos("REPORTE_CONTABILIDAD_MANUAL","CONSULTAR");
				tiempo.start();
				List<AsientosContables> asientosLista = (List<AsientosContables>) siafaManejador.findByProperties(AsientosContables.class, "operaciones.idOper = ? ",forma.getIdOper());
				response.setHeader("Content-Disposition", "attachment; filename=" + "asientos.csv");
				response.setContentType("text/plain");//application/CSV
				PrintWriter out = response.getWriter();
				out.println("ID_CONTABLE,TRANSACCION,CONTABILIDAD,ID_CUENTA,IMPORTE,NATURALEZA,REFERENCIA,RECIBO,REVERSO,ID_OPER");				
				for (AsientosContables conta : asientosLista) {
						out.println(mkRegister(conta));
				}
				out.close();
				forma.setMensajeExito("Se genero el csv correctamente..");
				tiempo.detener();
				tiempo.imprimir();

			}else if("eliminarAsiento".equals(forma.getOp())){
				log.info(forma.getUsr()+": eliminarAsiento...");

				RegistroTiempos tiempo = new RegistroTiempos("ASIENTO_CONTABILIDAD_MANUAL","ELIMINAR");
				tiempo.start();
				forma.setMensajeExito(contabilidadManejador.eliminarAsiento(forma.getIdContableEliminar(), forma.getUser().getIdUsuario()));
				tiempo.detener();
				tiempo.imprimir();
				
			}else if("llenarCuentasConTransaccion".equals(forma.getOp())){
				log.info(forma.getUsr()+": llenarCuentasNormales...");
				
				RegistroTiempos tiempo = new RegistroTiempos("LLENAR_CUENTAS_CONTABILIDAD_MANUAL","CONSULTAR");
				tiempo.start();
				if(forma.getIdTransaccion() != null){
					
					CatTransacciones catTransacciones =(CatTransacciones) siafaManejador.findUniqueByProperties (CatTransacciones.class, "idTransaccion = ?", Parser.mkLong(forma.getIdTransaccion()));
					forma.setNombreTransaccion(catTransacciones.getDescripcion());
					
				   CuentasPorTransaccionSqlFilter  filter =new CuentasPorTransaccionSqlFilter(Parser.mkLong(forma.getIdTransaccion()));
				   List <SqlCuentasPorTransaccion> lista = (List <SqlCuentasPorTransaccion>) filterService.findBySqlFilter(filter);
				   if(!lista.isEmpty()){
					   for (SqlCuentasPorTransaccion element : lista) {
						   forma.getListaCuentasFormateada().add(new ClaveDescripcion(element.getIdCuenta(),element.getNombreCuenta()));
					   }
				   }
				}
				tiempo.detener();
				tiempo.imprimir();
				
				
			}else if("colocarCuentaNumerica".equals(forma.getOp())){
				log.info(forma.getUsr()+": llenaCuentaNormal...");
				
				RegistroTiempos tiempo = new RegistroTiempos("SETEAR_NOMBRE_CUENTA_NORMAL","CONSULTAR");
				tiempo.start();
				if(forma.getNumeroCuenta() != null ){
					CatCuentasContables catCuentasContables =(CatCuentasContables) siafaManejador.findUniqueByProperties (CatCuentasContables.class, "idCuenta = ?", Parser.mkLong(forma.getNumeroCuenta()));
					forma.setNumeroCuenta(catCuentasContables.getIdCuenta().toString());
					forma.setIdCuenta(forma.getNumeroCuenta());
				}
				
				if(forma.getIdTransaccion() != null){
					CatTransacciones catTransacciones =(CatTransacciones) siafaManejador.findUniqueByProperties (CatTransacciones.class, "idTransaccion = ?", Parser.mkLong(forma.getIdTransaccion()));
					forma.setNombreTransaccion(catTransacciones.getDescripcion());
					
				    CuentasPorTransaccionSqlFilter  filter =new CuentasPorTransaccionSqlFilter(Parser.mkLong(forma.getIdTransaccion()));
				    List <SqlCuentasPorTransaccion> lista = (List <SqlCuentasPorTransaccion>) filterService.findBySqlFilter(filter);
				    if(!lista.isEmpty()){
					   for (SqlCuentasPorTransaccion element : lista) {
						   forma.getListaCuentasFormateada().add(new ClaveDescripcion(element.getIdCuenta(),element.getNombreCuenta()));
					   }
				    }
				}
				
				
				tiempo.detener();
				tiempo.imprimir();
				
				
			}else if("llenarCuentasNormalesLiquidados".equals(forma.getOp())){
				log.info(forma.getUsr()+": llenarCuentasNormalesLiquidados...");
				
				RegistroTiempos tiempo = new RegistroTiempos("SETEAR_NOMBRE_CUENTA_LIQUIDADOS","CONSULTAR");
				tiempo.start();
				if(forma.getIdCuentaSaneaLiquidados() != null){
					CatCuentasContables catCuentasContables =(CatCuentasContables) siafaManejador.findUniqueByProperties (CatCuentasContables.class, "idCuenta = ?", forma.getIdCuentaSaneaLiquidados());
					forma.setNumeroCuentaLiquidados(catCuentasContables.getIdCuenta().toString());
				}
				tiempo.detener();
				tiempo.imprimir();
				
				
			}else if("llenarCuentasNormalesFallidos".equals(forma.getOp())){
				log.info(forma.getUsr()+": llenarCuentasNormalesFallidos...");
				
				RegistroTiempos tiempo = new RegistroTiempos("SETEAR_NOMBRE_CUENTA_FALLIDOS","CONSULTAR");
				tiempo.start();
				if(forma.getIdCuentaSaneaFallidos() != null){
					CatCuentasContables catCuentasContables =(CatCuentasContables) siafaManejador.findUniqueByProperties (CatCuentasContables.class, "idCuenta = ?", forma.getIdCuentaSaneaFallidos());
					forma.setNumeroCuentaFallidos(catCuentasContables.getIdCuenta().toString());
				}
				tiempo.detener();
				tiempo.imprimir();
				
				
			}else if("llenarCuentasNormalesVigentes".equals(forma.getOp())){
				log.info(forma.getUsr()+": llenarCuentasNormalesVigentes...");
				
				RegistroTiempos tiempo = new RegistroTiempos("SETEAR_NOMBRE_CUENTA_VIGENTES","CONSULTAR");
				tiempo.start();
				if(forma.getIdCuentaSaneaVencidos() != null){
					CatCuentasContables catCuentasContables =(CatCuentasContables) siafaManejador.findUniqueByProperties (CatCuentasContables.class, "idCuenta = ?", forma.getIdCuentaSaneaVencidos());
					forma.setNumeroCuentaVigentes(catCuentasContables.getIdCuenta().toString());
				}
				tiempo.detener();
				tiempo.imprimir();
				
				
			}else if("ingresarSaneamientoLiquidados".equals(forma.getOp())){
				log.info(forma.getUsr()+": ingresarSaneamientoLiquidados...");
				
				RegistroTiempos tiempo = new RegistroTiempos("LIQUIDADOS_SANEAMIENTO_CONTABILIDAD_MANUAL","GUARDAR");
				tiempo.start();
				contabilidadManejador.guardarSaneamientoLiquidados(forma.getIdCuentaSaneaLiquidados(), forma.getTipoReferencia(), forma.getImporteDinero(), forma.getNaturaleza(), 
						forma.getReciboConta(), forma.getReferencia(), forma.getReverso(), Parser.mkLong(forma.getIdTransaccion()), Parser.mkLong(forma.getSubIdentificador()), forma.getIdOper(), forma.getUser().getIdUsuario());
				forma.setMensajeExito("Se inserto el contable correctamente para saneamiento liquidados..");
				
				if(forma.getIdTransaccion() != null){
					
					CatTransacciones catTransacciones =(CatTransacciones) siafaManejador.findUniqueByProperties (CatTransacciones.class, "idTransaccion = ?", Parser.mkLong(forma.getIdTransaccion()));
					forma.setNombreTransaccion(catTransacciones.getDescripcion());
					
				   CuentasPorTransaccionSqlFilter  filter =new CuentasPorTransaccionSqlFilter(Parser.mkLong(forma.getIdTransaccion()));
				   List <SqlCuentasPorTransaccion> lista = (List <SqlCuentasPorTransaccion>) filterService.findBySqlFilter(filter);
				   if(!lista.isEmpty()){
					   for (SqlCuentasPorTransaccion element : lista) {
						   forma.getListaCuentasFormateada().add(new ClaveDescripcion(element.getIdCuenta(),element.getNombreCuenta()));
					   }
				   }
				}
				
				
				tiempo.detener();
				tiempo.imprimir();
				
			}else if("ingresarSaneamientoFallidos".equals(forma.getOp())){
				log.info(forma.getUsr()+": ingresarSaneamientoFallidos...");
				
				RegistroTiempos tiempo = new RegistroTiempos("FALLIDOS_SANEAMIENTO_CONTABILIDAD_MANUAL","GUARDAR");
				tiempo.start();
				contabilidadManejador.guardarSaneamientoFallidos(forma.getIdCuentaSaneaFallidos(), forma.getTipoReferencia(), forma.getImporteDinero(), forma.getNaturaleza(), 
						forma.getReciboConta(), forma.getReferencia(), forma.getReverso(), Parser.mkLong(forma.getIdTransaccion()), Parser.mkLong(forma.getSubIdentificador()), forma.getIdOper(), forma.getUser().getIdUsuario());
				forma.setMensajeExito("Se inserto el contable correctamente para saneamiento fallidos..");
				
				
				if(forma.getIdTransaccion() != null){
					
					CatTransacciones catTransacciones =(CatTransacciones) siafaManejador.findUniqueByProperties (CatTransacciones.class, "idTransaccion = ?", Parser.mkLong(forma.getIdTransaccion()));
					forma.setNombreTransaccion(catTransacciones.getDescripcion());
					
				   CuentasPorTransaccionSqlFilter  filter =new CuentasPorTransaccionSqlFilter(Parser.mkLong(forma.getIdTransaccion()));
				   List <SqlCuentasPorTransaccion> lista = (List <SqlCuentasPorTransaccion>) filterService.findBySqlFilter(filter);
				   if(!lista.isEmpty()){
					   for (SqlCuentasPorTransaccion element : lista) {
						   forma.getListaCuentasFormateada().add(new ClaveDescripcion(element.getIdCuenta(),element.getNombreCuenta()));
					   }
				   }
				}
				
				tiempo.detener();
				tiempo.imprimir();
				
			}else if("ingresarSaneamientoVigentesVencidos".equals(forma.getOp())){
				log.info(forma.getUsr()+": ingresarSaneamientoVigentesVencidos...");
				
				RegistroTiempos tiempo = new RegistroTiempos("VIGENTES_SANEAMIENTO_CONTABILIDAD_MANUAL","GUARDAR");
				tiempo.start();
				contabilidadManejador.guardarSaneamientoVigentesVencidos(forma.getIdCuentaSaneaVencidos(), forma.getTipoReferencia(), forma.getImporteDinero(), forma.getNaturaleza(), 
						forma.getReciboConta(), forma.getReferencia(), forma.getReverso(), Parser.mkLong(forma.getIdTransaccion()), Parser.mkLong(forma.getSubIdentificador()), forma.getIdOper(), forma.getUser().getIdUsuario());
				forma.setMensajeExito("Se inserto el contable correctamente para saneamiento vigentes / vencidos..");
				
				
				if(forma.getIdTransaccion() != null){
					
					CatTransacciones catTransacciones =(CatTransacciones) siafaManejador.findUniqueByProperties (CatTransacciones.class, "idTransaccion = ?", Parser.mkLong(forma.getIdTransaccion()));
					forma.setNombreTransaccion(catTransacciones.getDescripcion());
					
				   CuentasPorTransaccionSqlFilter  filter =new CuentasPorTransaccionSqlFilter(Parser.mkLong(forma.getIdTransaccion()));
				   List <SqlCuentasPorTransaccion> lista = (List <SqlCuentasPorTransaccion>) filterService.findBySqlFilter(filter);
				   if(!lista.isEmpty()){
					   for (SqlCuentasPorTransaccion element : lista) {
						   forma.getListaCuentasFormateada().add(new ClaveDescripcion(element.getIdCuenta(),element.getNombreCuenta()));
					   }
				   }
				}
				
				tiempo.detener();
				tiempo.imprimir();
				
			}else if("eliminaSaneamientoLiquidados".equals(forma.getOp())){
				log.info(forma.getUsr()+": eliminaSaneamientoLiquidados...");
				
				RegistroTiempos tiempo = new RegistroTiempos("LIQUIDADOS_SANEAMIENTO_CONTABILIDAD_MANUAL","ELIMINAR");
				tiempo.start();
				forma.setMensajeExito(contabilidadManejador.eliminarSaneamientoLiquidadosMasivo(forma.getIdOperElimina(), forma.getUser().getIdUsuario(),forma.getCuentasElimina()));
				tiempo.detener();
				tiempo.imprimir();
				
			}else if("eliminaSaneamientoFallidos".equals(forma.getOp())){
				log.info(forma.getUsr()+": eliminaSaneamientoFallidos...");
				
				RegistroTiempos tiempo = new RegistroTiempos("FALLIDOS_SANEAMIENTO_CONTABILIDAD_MANUAL","ELIMINAR");
				tiempo.start();
				forma.setMensajeExito(contabilidadManejador.eliminarSaneamientoFallidosMasivo(forma.getIdOperElimina(), forma.getUser().getIdUsuario(),forma.getCuentasElimina()));
				tiempo.detener();
				tiempo.imprimir();

			}else if("eliminaSaneamientoVencidos".equals(forma.getOp())){
				log.info(forma.getUsr()+": eliminaSaneamientoVencidos...");

				RegistroTiempos tiempo = new RegistroTiempos("VENCIDOS_SANEAMIENTO_CONTABILIDAD_MANUAL","ELIMINAR");
				tiempo.start();
				forma.setMensajeExito(contabilidadManejador.eliminarSaneamientoVigentesVencidosMasivo(forma.getIdOperElimina(), forma.getUser().getIdUsuario(),forma.getCuentasElimina()));
				tiempo.detener();
				tiempo.imprimir();

			}else if("consultarTotalSaneamiento".equals(forma.getOp())){
				log.info(forma.getUsr()+": consultarTotalSaneamiento...");

				RegistroTiempos tiempo = new RegistroTiempos("CSV_SANEAMIENTO_CONTABILIDAD_MANUAL","CONSULTAR");
				tiempo.start();
				Long idContabilidadElmina = null;
				VwFechaPeriodoConta vwFechaPeriodoConta = (VwFechaPeriodoConta) siafaManejador.findUniqueByProperties(VwFechaPeriodoConta.class, "abierto = ? ", SiafaConstantes.ACTIVO);
				
				List<AsientosContables> asientosListaContabilidad = (List<AsientosContables>) siafaManejador.findByProperties
				(AsientosContables.class, "catTransacciones.idTransaccion in ("+Transaccion.AJUSTE_VIG_VEN.getId()+","+Transaccion.AJUSTE_FALLIDOS.getId()+","+Transaccion.AJUSTE_LIQUIDADOS.getId()+") and contabilidad.catPeriodosContables.idPeriodo = ? order by idContable desc  ",vwFechaPeriodoConta.getIdPeriodo());
				
				if(!asientosListaContabilidad.isEmpty()){
					for (AsientosContables element : asientosListaContabilidad) {
						idContabilidadElmina = element.getContabilidad().getIdContabilidad();
						break;
					}
					
				}
				
				if(idContabilidadElmina != null){
					List<AsientosContables> asientosLista = (List<AsientosContables>) siafaManejador.findByProperties(AsientosContables.class, "contabilidad.idContabilidad = ? ",idContabilidadElmina);
					
					response.setHeader("Content-Disposition", "attachment; filename=" + "asientos_saneamiento.csv");
					response.setContentType("text/plain");//application/CSV
					PrintWriter out = response.getWriter();
					out.println("ID_CONTABLE,TRANSACCION,CONTABILIDAD,ID_CUENTA,IMPORTE,NATURALEZA,REFERENCIA,RECIBO,REVERSO,ID_OPER");				
					for (AsientosContables conta : asientosLista) {
							out.println(mkRegister(conta));
					}
					out.close();
					forma.setMensajeExito("Se genero el csv de saneamiento total correctamente..");					
				}else{
					forma.setMensajeExito("No hay ejecucion de saneamiento para el actual periodo contable..");	
				}
				tiempo.detener();
				tiempo.imprimir();

				
			}else if("consultaAuditoria".equals(forma.getOp())){
				log.info(forma.getUsr()+": consultaAuditoria...");
				
				RegistroTiempos tiempo = new RegistroTiempos("CSV_AUDITORIA_CONTABILIDAD_MANUAL","CONSULTAR");
				tiempo.start();
				Date fechaBase = Parser.mkDate(forma.getFechaMes());
				
				Date fechaFinMes = Parser.obtenerUltimoDiaXmes(fechaBase);
				Date fechaInicioMes = Parser.obtenerFechaEntrada(fechaBase);
				
				List<FmatfTbitacoraContabilidadManual> fmatfTbitacoraContabilidadManualLista = (List<FmatfTbitacoraContabilidadManual>)
				siafaManejador.findByProperties(FmatfTbitacoraContabilidadManual.class, "fecha between ? and ? ",fechaInicioMes,fechaFinMes);
				
				response.setHeader("Content-Disposition", "attachment; filename=" + "reportes_auditoria.csv");
				response.setContentType("text/plain");//application/CSV
				PrintWriter out = response.getWriter();
				out.println("ID_CONTABILIDAD_MANUAL,ID_CONTABLE,IMPORTE,NATURALEZA,ID_OPER,ID_CUENTA,REFERENCIA,NUMERO_RECIBO,ID_TRANSACCION,ID_TIPO_REFERENCIA,REVERSO,ID_CONTABILIDAD,ID_SUBIDENTIFICADOR,TIPO_BITACORA,USUARIO,FECHA");				
				for (FmatfTbitacoraContabilidadManual conta : fmatfTbitacoraContabilidadManualLista) {
						out.println(mkRegisterAuditoria(conta));
				}
				out.close();
				forma.setMensajeExito("Se genero el csv de consultaAuditoria correctamente..");	
				tiempo.detener();
				tiempo.imprimir();
			}
		}
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		@SuppressWarnings("unused")
		AsientosEditablesForm forma = (AsientosEditablesForm) baseForm;		
		
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		AsientosEditablesForm forma = (AsientosEditablesForm) baseForm;		

		forma.setListaTransacciones(catalogosService.getCatalogoComoClaveDescripcion(CatTransacciones.class, "idTransaccion", "idTransaccion", Order.asc("descripcion")));
		
		forma.setListaCuentas(catalogosService.getCatalogoComoClaveDescripcion(CatGuias.class, "idGuia", "catCuentasContables.idCuenta", Order.asc("catCuentasContables.idCuenta")));
		
		forma.getListaSaneamientoFallidos().add(new ClaveDescripcion(13120200L,"Capital vigente no exigible"));
		forma.getListaSaneamientoFallidos().add(new ClaveDescripcion(13190800L,"Interes No Exigible"));
		forma.getListaSaneamientoFallidos().add(new ClaveDescripcion(14030002L,"IVA DEL INTERES NO EXIGIBLE"));
		forma.getListaSaneamientoFallidos().add(new ClaveDescripcion(13120100L,"CAPITAL EXIGIBLE"));
		forma.getListaSaneamientoFallidos().add(new ClaveDescripcion(13190500L,"Interes Exigible"));
		forma.getListaSaneamientoFallidos().add(new ClaveDescripcion(14030100L,"IVA DEL INTERES EXIGIBLE"));
		forma.getListaSaneamientoFallidos().add(new ClaveDescripcion(13533200L,"CAPITAL VENCIDO NO EXIGIBLE"));
		forma.getListaSaneamientoFallidos().add(new ClaveDescripcion(13530300L,"CAPITAL VENCIDO  EXIGIBLE"));
		forma.getListaSaneamientoFallidos().add(new ClaveDescripcion(13720100L,"INTERES VENCIDO EXIGIBLE"));
		forma.getListaSaneamientoFallidos().add(new ClaveDescripcion(14030200L,"IVA DEL INTERES VENCIDO EXIGIBLE"));
		

		forma.getListaSaneamientoVigentesVencidos().add(new ClaveDescripcion(13120200L,"Capital vigente no exigible"));
		forma.getListaSaneamientoVigentesVencidos().add(new ClaveDescripcion(13533200L,"CAPITAL VENCIDO NO EXIGIBLE"));
		forma.getListaSaneamientoVigentesVencidos().add(new ClaveDescripcion(13190800L,"Interes No Exigible"));
		forma.getListaSaneamientoVigentesVencidos().add(new ClaveDescripcion(13720100L,"INTERES VENCIDO EXIGIBLE"));
		forma.getListaSaneamientoVigentesVencidos().add(new ClaveDescripcion(14030002L,"IVA DEL INTERES NO EXIGIBLE"));
		forma.getListaSaneamientoVigentesVencidos().add(new ClaveDescripcion(14030200L,"IVA DEL INTERES VENCIDO EXIGIBLE"));
		forma.getListaSaneamientoVigentesVencidos().add(new ClaveDescripcion(13120100L,"CAPITAL EXIGIBLE"));
		forma.getListaSaneamientoVigentesVencidos().add(new ClaveDescripcion(13530300L,"CAPITAL VENCIDO  EXIGIBLE"));
		forma.getListaSaneamientoVigentesVencidos().add(new ClaveDescripcion(13190500L,"Interes Exigible"));
		forma.getListaSaneamientoVigentesVencidos().add(new ClaveDescripcion(14030100L,"IVA DEL INTERES EXIGIBLE"));
		

		forma.getListaSaneamientoLiquidados().add(new ClaveDescripcion(13120200L,"Capital vigente no exigible"));
		forma.getListaSaneamientoLiquidados().add(new ClaveDescripcion(13190800L,"Interes No Exigible"));
		forma.getListaSaneamientoLiquidados().add(new ClaveDescripcion(14030002L,"IVA DEL INTERES NO EXIGIBLE"));
		forma.getListaSaneamientoLiquidados().add(new ClaveDescripcion(13120100L,"CAPITAL EXIGIBLE"));
		forma.getListaSaneamientoLiquidados().add(new ClaveDescripcion(13190500L,"Interes Exigible"));
		forma.getListaSaneamientoLiquidados().add(new ClaveDescripcion(14030100L,"IVA DEL INTERES EXIGIBLE"));
		forma.getListaSaneamientoLiquidados().add(new ClaveDescripcion(13533200L,"CAPITAL VENCIDO NO EXIGIBLE"));
		forma.getListaSaneamientoLiquidados().add(new ClaveDescripcion(13530300L,"CAPITAL VENCIDO  EXIGIBLE"));
		forma.getListaSaneamientoLiquidados().add(new ClaveDescripcion(13720100L,"INTERES VENCIDO EXIGIBLE"));
		forma.getListaSaneamientoLiquidados().add(new ClaveDescripcion(14030200L,"IVA DEL INTERES VENCIDO EXIGIBLE"));
		
		
		
	}

	/**
	 * exportacion de reporte de auditoria
	 * @param conta
	 * @return
	 * @throws FinanMadridException
	 */
	public String mkRegisterAuditoria(FmatfTbitacoraContabilidadManual conta) throws FinanMadridException {
		try {
					
			StringBuilder contableTxt = new StringBuilder();
			
			if(conta.getIdContabilidadManual()!=null){
				contableTxt.append(conta.getIdContabilidadManual());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getIdContable()!=null){
				contableTxt.append(conta.getIdContable());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getImporte()!=null){
				contableTxt.append(conta.getImporte());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getNaturaleza()!=null){
				contableTxt.append(conta.getNaturaleza());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getIdOper()!=null){
				contableTxt.append(conta.getIdOper());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getIdCuenta()!=null){
				contableTxt.append(conta.getIdCuenta());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getReferencia()!=null){
				contableTxt.append(conta.getReferencia());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getNumeroRecibo()!=null){
				contableTxt.append(conta.getNumeroRecibo());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getIdTransaccion()!=null){
				contableTxt.append(conta.getIdTransaccion());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getIdTipoReferencia()!=null){
				contableTxt.append(conta.getIdTipoReferencia());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getReverso()!=null){
				contableTxt.append(conta.getReverso());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getIdContabilidad()!=null){
				contableTxt.append(conta.getIdContabilidad());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getIdSubidentificador()!=null){
				contableTxt.append(conta.getIdSubidentificador());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getTipoBitacora()!=null){
				contableTxt.append(conta.getTipoBitacora());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getCatUsuarios()!=null){
				
				String usuario = conta.getCatUsuarios().getUsuario();
				
				contableTxt.append(usuario);
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getFecha()!=null){
				
				String fecha = Parser.shDate(conta.getFecha());
				String cadenaA = fecha.substring(0, 2);
				String cadenaB = fecha.substring(3, 5);
				String cadenaC = fecha.substring(6, 10);
				String cadenaFecha  = cadenaA+"/"+cadenaB+"/"+cadenaC;
				contableTxt.append(cadenaFecha);
				
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			return contableTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar mkRegisterAuditoria");
		}
	}
	
	/**
	 * reportes de exportacion de asientos contables
	 * @param conta
	 * @return
	 * @throws FinanMadridException
	 */
	public String mkRegister(AsientosContables conta) throws FinanMadridException {
		try {
					
			StringBuilder contableTxt = new StringBuilder();
			
			if(conta.getIdContable()!=null){
				contableTxt.append(conta.getIdContable());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getCatTransacciones().getIdTransaccion()!=null){
				contableTxt.append(conta.getCatTransacciones().getIdTransaccion());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getContabilidad().getIdContabilidad()!=null){
				contableTxt.append(conta.getContabilidad().getIdContabilidad());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getCatCuentasContables().getIdCuenta()!=null){
				contableTxt.append(conta.getCatCuentasContables().getIdCuenta());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getImporte()!=null){
				contableTxt.append(conta.getImporte());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getNaturaleza()!=null){
				contableTxt.append(conta.getNaturaleza());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getReferencia()!=null){
				contableTxt.append(conta.getReferencia());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getNumeroRecibo()!=null){
				contableTxt.append(conta.getNumeroRecibo());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getReverso()!=null){
				contableTxt.append(conta.getReverso());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getOperaciones().getIdOper()!=null){
				contableTxt.append(conta.getOperaciones().getIdOper());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			return contableTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar generarAsientosContables");
		}
	}
	
	 
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setCatalogosService(CatalogosService catalogosService) {
		this.catalogosService = catalogosService;
	}
	
	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}
	
	
}
