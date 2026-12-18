package finanmadrid.dominio.comisiones;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.carga.ArchivoCargado;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;

import finanmadrid.beans.comision.PagoComisionImportesBean;
import finanmadrid.beans.comision.PagoComisionistasTxtBean;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.contabilidad.ImpuestosService;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.ContaAsiento;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.constantes.SiafaConstantes.TipoComisionista;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.procesos.comisiones.ComisionistaPorRfcOperacionHqlFilter;
import finanmadrid.persistencia.filters.procesos.comisiones.RptPagoComisionistasDetalleSqlFilter;
import finanmadrid.persistencia.filters.procesos.comisiones.RptPagoComisionistasDetalleSqlFilter.RptPagoComisionistasTipo;
import finanmadrid.persistencia.filters.procesos.comisiones.cedida.ComisionCedidaCuentasContablesSqlFilter;
import finanmadrid.persistencia.filters.procesos.comisiones.cedida.PagoComisionReporteBancarioComisionistaFilter;
import finanmadrid.persistencia.pojo.CatComisionistas;
import finanmadrid.persistencia.pojo.CatFormasPago;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.PagoComisiones;
import finanmadrid.persistencia.pojo.RelComisionistaOperaciones;
import finanmadrid.persistencia.pojo.RelComisionistaOperacionesId;
import finanmadrid.persistencia.pojo.SqlComisionCedidaCuentasContables;
import finanmadrid.persistencia.pojo.SqlRptPagoComisiones;
import finanmadrid.persistencia.pojo.SqlRptPagoComisionistasDetalle;
import finanmadrid.persistencia.pojo.VwComisionActual;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author amarroqu
 *
 */
@SuppressWarnings("unchecked")
public class ConsultaPagoComisionesManejador extends SiafaManejador implements ConsultaPagoComisionesService {
	private static final Log log = LogFactory.getLog(ConsultaPagoComisionesManejador.class);
	
	private FilterService filterService;
	private ImpuestosService impuestosManejador; 
	private ContabilidadService contabilidadManejador;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisiones.ConsultaPagoComisionesService#consultarPagoComisionistasDetalle(finanmadrid.persistencia.filters.procesos.comisiones.RptPagoComisionistasDetalleSqlFilter.RptPagoComisionistasTipo, java.util.Date, java.util.Date, java.lang.Long, java.lang.String, finanmadrid.constantes.SiafaConstantes.Propietario, java.lang.Long)
	 */
	@Override
	public List<SqlRptPagoComisionistasDetalle> consultarPagoComisionistasDetalle(Date fechaInicio, Date fechaFin, Long periodo, String contrato, Propietario propietario, Long tipoCartera) throws FinanMadridException {
		log.debug("Generando pago comisionistas...");
		try {
			SqlFilter sqlFilter = new RptPagoComisionistasDetalleSqlFilter(RptPagoComisionistasTipo.X_COMISIONISTA, fechaInicio, fechaFin, periodo, contrato, propietario, tipoCartera);
			List<SqlRptPagoComisionistasDetalle> contenido = (List<SqlRptPagoComisionistasDetalle>) filterService.findBySqlFilter(sqlFilter);
			return contenido;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Error al generar txt pago comisionistas");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisiones.ConsultaPagoComisionesService#consultarPagoComisiones(finanmadrid.persistencia.filters.procesos.comisiones.RptPagoComisionistasDetalleSqlFilter.RptPagoComisionistasTipo, java.util.Date, java.util.Date, java.lang.Long, java.lang.String, finanmadrid.constantes.SiafaConstantes.Propietario, java.lang.Long)
	 */
	@Override
	public List<SqlRptPagoComisiones> consultarPagoComisiones(Date fechaInicio, Date fechaFin, Long periodo, String contrato, Propietario propietario, Long tipoCartera) throws FinanMadridException {
		log.debug("Generando pago comisiones...");
		try {
			SqlFilter sqlFilter = new RptPagoComisionistasDetalleSqlFilter(RptPagoComisionistasTipo.X_CONTRATO, fechaInicio, fechaFin, periodo, contrato, propietario, tipoCartera);
			List<SqlRptPagoComisiones> contenido = (List<SqlRptPagoComisiones>) filterService.findBySqlFilter(sqlFilter);
			return contenido;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Error al generar txt pago comisionistas");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisiones.ConsultaPagoComisionesService#generarTxtPagoComisionistasBancomer(java.util.Date, java.util.Date)
	 */
	@Override
	public List<String> generarTxtPagoComisionistasBancomer(final Date fechaIni, final Date fechaFin ) throws FinanMadridException {
		log.debug("Generando pago txt comisionistas BANCOMER...");
		String patron = "ddMMyy";
		SimpleDateFormat formato = new SimpleDateFormat(patron);
		String numCta = "";
		try {
			List<String> lineasArchivo = new ArrayList<String>();
			
			PagoComisionReporteBancarioComisionistaFilter filtro = new PagoComisionReporteBancarioComisionistaFilter(fechaIni, fechaFin, DataHard.BANCOMER);
			List<PagoComisionistasTxtBean> comisionistasList = (List<PagoComisionistasTxtBean>) filterService.findBySqlFilter(filtro);
			
			for (PagoComisionistasTxtBean pago : comisionistasList) {
				if(pago ==null ||(pago.getImportePago()==0)) {
					continue;
				}
				StringBuilder registro = new StringBuilder();
				
				numCta = pago.getCuenta();
				numCta = numCta.substring(6, 17);
				
				registro.append(Parser.lpad(numCta, '0', 18));
//				registro.append(DataHard.getParamStr("PAGO_PROV_FINAN"));
				registro.append(ParametrosSistema.obtenerValor(IndiceParametros.PAGO_PROV_FINAN));
				
				double importePago = 0.0;
				CatComisionistas catComisionista = (CatComisionistas)findById(pago.getIdComisionista(), CatComisionistas.class);
				//PagoComisionImportesBean pagoComisionImportesBean = impuestosManejador.calcularImpuestosComisionista(pago.getIdOper(), pago.getFechaPago(), catComisionista, pago.getImportePago()); 
				//importePago = pagoComisionImportesBean.getImporte();
				importePago = pago.getImportePago();
				registro.append(Parser.lpad(Parser.toInt(importePago) + "", '0', 13));
				registro.append(".");
				registro.append(Parser.lpad(Parser.getDecimal(importePago) + "", '0', 2));
				
				registro.append(Parser.rpad(catComisionista.getNombre()+" "+((catComisionista.getPaterno() == null)? ' ': catComisionista.getPaterno())
						+" "+((catComisionista.getMaterno() == null)? ' ': catComisionista.getMaterno()),' ',23));
				//registro.append(Parser.rpad("PAGO COMISION "+formato.format(new Date()),' ',30));
				registro.append(" "+formato.format(new Date()));
				//registro.append(Parser.rpad(catComisionista.getNombre()+" "+((catComisionista.getPaterno() == null)? ' ': catComisionista.getPaterno())
				//		+" "+((catComisionista.getMaterno() == null)? ' ': catComisionista.getMaterno()),' ',25));
				//registro.append(pago.getNumeroContrato().substring(8, 13));
				
				lineasArchivo.add(registro.toString());
			}
			return lineasArchivo;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar txt pago comisionistas");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisiones.ConsultaPagoComisionesService#generarTxtPagoComisionistasInterbancario(java.util.Date, java.util.Date)
	 */
	@Override
	public List<String> generarTxtPagoComisionistasInterbancario(final Date fechaIni, final Date fechaFin ) throws FinanMadridException {
		log.debug("Generando pago txt comisionistas INTERBANCARIOS...");
		String patron = "ddMMyy";
		SimpleDateFormat formato = new SimpleDateFormat(patron);
		try {
			List<String> lineasArchivo = new ArrayList<String>();
			
			PagoComisionReporteBancarioComisionistaFilter filtro = new PagoComisionReporteBancarioComisionistaFilter(fechaIni, fechaFin, DataHard.INTERBANCARIO);
			List<PagoComisionistasTxtBean> comisionistasList = (List<PagoComisionistasTxtBean>) filterService.findBySqlFilter(filtro);
			
			for (PagoComisionistasTxtBean pago : comisionistasList) {
				if(pago ==null ||(pago.getImportePago()==0)) {
					continue;
				}
				StringBuilder registro = new StringBuilder();
				registro.append(Parser.lpad(pago.getCuenta(), ' ', 18));
//				registro.append(DataHard.getParamStr("PAGO_PROV_FINAN"));
				registro.append(ParametrosSistema.obtenerValor(IndiceParametros.PAGO_PROV_FINAN));

				double importePago = 0.0;
				CatComisionistas catComisionista = (CatComisionistas)findById(pago.getIdComisionista(), CatComisionistas.class);
				//PagoComisionImportesBean pagoComisionImportesBean = impuestosManejador.calcularImpuestosComisionista(pago.getIdOper(), pago.getFechaPago(), catComisionista, pago.getImportePago()); 
				//importePago = pagoComisionImportesBean.getImporte();
				importePago = pago.getImportePago();
				registro.append(Parser.lpad(Parser.toInt(importePago) + "", '0', 13));
				registro.append(".");
				registro.append(Parser.rpad(Parser.getDecimal(importePago) + "", '0', 2));
				
				//VwClientesProspecto cliente = (VwClientesProspecto)findById(pago.getIdProsOper(), VwClientesProspecto.class);
				//registro.append(Parser.strQuitaCarac(Parser.fitSubstring("OP" + pago.getNumeroContrato() + Decora.getFullName(cliente), 30)));
				//registro.append(Parser.strQuitaCarac(Parser.fitSubstring(Decora.getFullName(cliente), 30)));
				registro.append(Parser.rpad(catComisionista.getNombre()+" "+((catComisionista.getPaterno() == null)? ' ': catComisionista.getPaterno())
						+" "+((catComisionista.getMaterno() == null)? ' ': catComisionista.getMaterno()),' ',30));
				registro.append("40");
				registro.append(pago.getCveBanco());
				registro.append(Parser.rpad("PAGO COMISION", ' ', 30));
				
				//registro.append(Parser.rpad(pago.getNumeroContrato()+Decora.getFullName(cliente), ' ', 30));
				registro.append("0");
				registro.append(formato.format(new Date())+"H");				

				lineasArchivo.add(registro.toString());
			}
			return lineasArchivo;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar txt pago comisionistas");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisiones.ConsultaPagoComisionesService#generarTxtPagoComisionistasBancomer(java.util.Date, java.util.Date)
	 */
	@Override
	public List<String> generarTxtPagoComisionistasStpCib(final Date fechaIni, final Date fechaFin ) throws FinanMadridException {
		log.debug("Generando pago txt comisionistas CIBANCO...");
		String patronRastreo = "yyyyMMddHHmm"; //"ddMMyy";
		SimpleDateFormat formatoRastreo = new SimpleDateFormat(patronRastreo);
		DecimalFormat df = new DecimalFormat("#.00");
		
		try {
			List<String> lineasArchivo = new ArrayList<String>();


			PagoComisionReporteBancarioComisionistaFilter filtro = new PagoComisionReporteBancarioComisionistaFilter(fechaIni, fechaFin, DataHard.CIBANCO);
			List<PagoComisionistasTxtBean> comisionistasList = (List<PagoComisionistasTxtBean>) filterService.findBySqlFilter(filtro);
			
			for (PagoComisionistasTxtBean pago : comisionistasList) {
				if(pago ==null ||(pago.getImportePago()==0)) {
					continue;
				}
				StringBuilder registro = new StringBuilder();
				//participante,INSTITUCION_CONTRAPARTE
				registro.append(pago.getParticipanteStp()+"\t");
				//clave rastreo,CLAVE_RASTREO
				registro.append("PAGO"+formatoRastreo.format(new Date())+"\t");
				//NOMBRE,NOMBRE_BENEFICIARIO
				String nombre =pago.getNombre();
				nombre= Parser.strQuitaAcentos(nombre);
				nombre= Parser.strQuitaCarac(nombre);
				nombre= nombre.replace("-"," ");
				nombre= nombre.replace("+"," ");
				nombre= nombre.replace("&"," ");
				nombre= nombre.replace("."," ");
				nombre= nombre.replace("'"," ");
				
				registro.append(nombre+"\t");
				//Seleccion RFC,RFC_CURP_BENEFICIARIO
				registro.append(""+"\t");
				//tipo pago,TIPO_PAGO
				registro.append("1\t");
				//tipo cuenta,TIPO_CUENTA_BENEFICIARIO
				registro.append("40\t");
				//monto,MONTO
				registro.append(df.format(pago.getImportePago())+"\t");
				//CUENTA	,	CUENTA_BENEFICIARIO				
				registro.append(Parser.lpad(pago.getCuenta(), '0', 18)+"\t");
				//concepto de pago,CONCEPTO_PAGO
				registro.append("Pago de comision" +pago.getIdComisionista()+"\t");
				//referncia numerica,REFERENCIA_NUMERICA
				registro.append(pago.getIdComisionista()+"\t");
				//institucion operante,INSTITUCION_OPERANTE
				registro.append("90646"+"\t");
				//empresa,EMPRESA
				registro.append("FINANMADRID");
				
				lineasArchivo.add(registro.toString());
			}
			return lineasArchivo;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar txt pago comisionistas");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisiones.ConsultaPagoComisionesService#generarTxtPagoComisionistasBancomer(java.util.Date, java.util.Date)
	 */
	@Override
	public List<String> generarTxtPagoComisionistasCib(final Date fechaIni, final Date fechaFin ) throws FinanMadridException {
		log.debug("Generando pago txt comisionistas CIBANCO...");
		String patron = "ddMMyy";
		SimpleDateFormat formato = new SimpleDateFormat(patron);
		
		Double montoTotal = 0.0;
		Long totalRegs= 0l;
		String descripcion = "Pago de comision";
		DecimalFormat df = new DecimalFormat("#.00");
		String numCta = "";
		
		String cuentaCargoCib = "00000398470";
	    String param = ParametrosSistema.obtenerValor("CTA_CARGO_CIB");
		if(param!=null && !param.isEmpty()) {
			cuentaCargoCib = param;
		}
		
		try {
			List<String> lineasArchivo = new ArrayList<String>();
			
			PagoComisionReporteBancarioComisionistaFilter filtro = new PagoComisionReporteBancarioComisionistaFilter(fechaIni, fechaFin, DataHard.CIBANCO);
			List<PagoComisionistasTxtBean> comisionistasList = (List<PagoComisionistasTxtBean>) filterService.findBySqlFilter(filtro);
			
			for (PagoComisionistasTxtBean pago : comisionistasList) {
				if(pago ==null ||(pago.getImportePago()==0)) {
					continue;
				}
				StringBuilder registro = new StringBuilder();
				System.out.println("comisionista:" +pago.getIdComisionista() + ", monto"+ pago.getImportePago());
				numCta = pago.getCuenta();
				numCta = numCta.substring(6, 17);
				
				registro.append("D,");
				registro.append(cuentaCargoCib+",");
				registro.append(df.format(pago.getImportePago())+",");
				registro.append(Parser.lpad(pago.getCuenta(),'0',18)+",");
				
				String nombre =pago.getNombre();
				nombre= Parser.strQuitaAcentos(nombre);
				nombre= Parser.strQuitaCarac(nombre);
				nombre= nombre.replace("-"," ");
				nombre= nombre.replace("+"," ");
				nombre= nombre.replace("&"," ");
				nombre= nombre.replace("."," ");
				nombre= nombre.replace("'"," ");
				if(Parser.strQuitaCarac(pago.getNombre()).length() >35) {
					registro.append(Parser.strQuitaCarac(nombre).substring(0,35)+",");	
				}else {
					registro.append(Parser.strQuitaCarac(nombre)+",");	
				}
				registro.append(",");
				registro.append(descripcion);
				
				totalRegs= totalRegs+1;
				montoTotal = montoTotal +pago.getImportePago();
				
				lineasArchivo.add(registro.toString()+"\r\n");
			}
			lineasArchivo.add("T,"+totalRegs+","+df.format(montoTotal));
			return lineasArchivo;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar txt pago comisionistas");
		}
	}
	
	public void ejecutarMasivoComisiones(String contrato,String rfc,String cuenta,boolean validadorOguardar,
			ArchivoCargado cargaArchivo,Double comision, CatUsuarios usuario)throws FinanMadridException{
		try {
			relacionComisionistaOperacionMasivo(contrato, rfc, cuenta, true);
			asignacionComisionistasMasivo(cargaArchivo, contrato, rfc, comision, usuario, true);
			pagoComisionMasivo(cargaArchivo, contrato, rfc, comision, usuario, true);
		
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"Error al guardar al comisionista " +rfc+" en la operación"+contrato);
		}
		
	}
	
	
	public void relacionComisionistaOperacionMasivo(final String contrato, final String rfcComisionista,final String cuenta, boolean validadorOguardar) throws ValidationException,FinanMadridException {
		Long idComisionista = 0L;
		Long idOper = 0L;
		try {
			
			CatComisionistas catComisionistas = (CatComisionistas)findUniqueByProperties(CatComisionistas.class, "comRfc = ? and numCuenta = ? and fmatfTEstatusComisionista.idEstatusComisionista = 1 ", rfcComisionista.trim(),cuenta.trim());
			idComisionista = catComisionistas.getIdComisionista();
			Operaciones operaciones = (Operaciones)findUniqueByProperties(Operaciones.class, "to_number(numeroContrato) = ? ", new Long(contrato));
			idOper =operaciones.getIdOper();
			
			
			RelComisionistaOperaciones relComisionistaOperaciones = (RelComisionistaOperaciones)findUniqueByProperties(RelComisionistaOperaciones.class, "id.catComisionistas.idComisionista = ? and id.operaciones.idOper = ? ", idComisionista, idOper);
 			if (relComisionistaOperaciones != null) {
				if (SiafaConstantes.NO_ACTIVO.equals(relComisionistaOperaciones.getActivo())) {
					relComisionistaOperaciones.setActivo(SiafaConstantes.ACTIVO);
					relComisionistaOperaciones.setFechaAsignacion(new Date());
				}
			} else {
				relComisionistaOperaciones = new RelComisionistaOperaciones(new RelComisionistaOperacionesId(idComisionista, idOper));
				relComisionistaOperaciones.setFechaAsignacion(new Date());
				relComisionistaOperaciones.setActivo(SiafaConstantes.ACTIVO);
			}
 			if(validadorOguardar){
 				guardar(relComisionistaOperaciones);
 				//flush();
 			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error al guardar al comisionista " +idComisionista+" en la operación"+idOper);
		}
	}
	
	
	
	public void asignacionComisionistasMasivo(ArchivoCargado cargaArchivo, 
			String numeroContrato, String rfc, Double comision, CatUsuarios usuario, boolean validadorOguardar) 
	throws FinanMadridException, ValidationException {
		try {
			
			Operaciones OperacionesInicial = (Operaciones) findUniqueByProperties(Operaciones.class, "to_number(numeroContrato) = ? ", new Long(numeroContrato));
			Long idOper = OperacionesInicial.getIdOper();
			
			ComisionistaPorRfcOperacionHqlFilter filter = new ComisionistaPorRfcOperacionHqlFilter(idOper, rfc);
			filter.setUniqueOperation(UniqueOperation.single());
			Long idComisionista = (Long) filterService.getUniqueResultByHqlFilter(filter);

			Operaciones operacion = (Operaciones) findById(idOper,Operaciones.class);
			CatComisionistas comisionistas = (CatComisionistas) findById(idComisionista.longValue(),CatComisionistas.class);
			RelComisionistaOperaciones relComisionistaOperacion = (RelComisionistaOperaciones) findById(new RelComisionistaOperacionesId(comisionistas,operacion),RelComisionistaOperaciones.class);
			VwComisionActual vwComisionActual = (VwComisionActual) findById(idOper,VwComisionActual.class);
			Double difComision = comision - relComisionistaOperacion.getImporteAsignado(); 
			if (difComision != 0) {
				relComisionistaOperacion.setImporteAsignado(comision);
				if(validadorOguardar){
					guardar(relComisionistaOperacion);
					//flush();
				}
				
				Double totalActual = vwComisionActual.getComisionActual() + difComision;
				
				ComisionCedidaCuentasContablesSqlFilter comisionCedidaSqlFilter = new ComisionCedidaCuentasContablesSqlFilter(idOper);
				comisionCedidaSqlFilter.setUniqueOperation(UniqueOperation.single());
				SqlComisionCedidaCuentasContables comisionCedidaReporte = (SqlComisionCedidaCuentasContables) filterService.getUniqueResultBySqlFilter(comisionCedidaSqlFilter);
				Double importeContable = 0.0;
				if (comisionCedidaReporte != null && comisionCedidaReporte.getComisionCedida() != null){
					importeContable =  totalActual - comisionCedidaReporte.getComisionCedida();
				} else {
					importeContable =  totalActual;
				}
				Operaciones guiable = new Operaciones(idOper); 
				guiable.setComisionCedida(importeContable);
				
				System.out.println("Guardar conta asignacion comision masiva idoper: "+ guiable.getIdOper());
				
				if(validadorOguardar){
//					contabilidadManejador.ejecutarGeneradorContabilidad((GuiableOperacion)guiable,DireccionContable.ORDINARIO, Transaccion.FIXALTA_COMISIONES.getId(), Transaccion.FIXTRANS_COMISIONES.getId());	
				
					if(comisionistas.getFmatfTCatTipoComisionista().getIdTipoComisionista().equals( TipoComisionista.COSTOS_ORIGINACION_CO.getId())) {
						if( TipoPersona.FISICA.getId().equals(comisionistas.getCatPersonas().getTipoPersona()) ) {
							contabilidadManejador.ejecutarGeneradorContabilidad((GuiableOperacion)guiable,DireccionContable.ORDINARIO, Transaccion.COSTO_X_ORIGINACION_FIS.getId());
							System.out.println("Transaccion: " + Transaccion.COSTO_X_ORIGINACION_FIS.getId());
						}
						if( TipoPersona.MORAL.getId().equals(comisionistas.getCatPersonas().getTipoPersona()) ) {
							contabilidadManejador.ejecutarGeneradorContabilidad((GuiableOperacion)guiable,DireccionContable.ORDINARIO, Transaccion.COSTO_X_ORIGINACION_MOR.getId());
							System.out.println("Transaccion: " + Transaccion.COSTO_X_ORIGINACION_MOR.getId());
						}
					}else if(comisionistas.getFmatfTCatTipoComisionista().getIdTipoComisionista().equals(TipoComisionista.COSTOS_OPERACION_RH.getId())) {
						contabilidadManejador.ejecutarGeneradorContabilidad((GuiableOperacion)guiable,DireccionContable.ORDINARIO, Transaccion.INCENTIVO_COMERCIAL_RH.getId());
						System.out.println("Transaccion: " + Transaccion.INCENTIVO_COMERCIAL_RH.getId());
					}else {
						contabilidadManejador.ejecutarGeneradorContabilidad((GuiableOperacion)guiable,DireccionContable.ORDINARIO, Transaccion.FIXALTA_COMISIONES.getId(), Transaccion.FIXTRANS_COMISIONES.getId());
						System.out.println("Transacciones: " + Transaccion.FIXALTA_COMISIONES.getId() + ", FIXTRANS_COMISIONES");
					}
				}
				
			}
			
			
		} 
		catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();	
			throw new FinanMadridException("Error al elecutar renovacion de seguro");
		}
	}
	
	
	
	public void pagoComisionMasivo(ArchivoCargado cargaArchivo, 
			String numeroContrato, String rfc, Double comision, CatUsuarios usuario
			, boolean validadorOguardar) throws FinanMadridException{
		try {
			
			Operaciones OperacionesInicial = (Operaciones) findUniqueByProperties(Operaciones.class, "to_number(numeroContrato) = ? ", new Long(numeroContrato));
			Long idOper = OperacionesInicial.getIdOper();
			
			ComisionistaPorRfcOperacionHqlFilter filter = new ComisionistaPorRfcOperacionHqlFilter(idOper, rfc);
			filter.setUniqueOperation(UniqueOperation.single());
			Long idComisionista = (Long) filterService.getUniqueResultByHqlFilter(filter);

			
			Operaciones operaciones = (Operaciones) findById(idOper,Operaciones.class);
			CatComisionistas comisionista = (CatComisionistas) findById(idComisionista.longValue(),CatComisionistas.class);
			RelComisionistaOperaciones relComisionistaOperacion = (RelComisionistaOperaciones) findById(new RelComisionistaOperacionesId(comisionista,operaciones),RelComisionistaOperaciones.class);
			
			Double importePagado = relComisionistaOperacion.getImporteAsignado();
			if(!comisionista.getFmatfTCatTipoComisionista().getIdTipoComisionista().equals(TipoComisionista.COSTOS_ORIGINACION_CO.getId()) 
				&&!comisionista.getFmatfTCatTipoComisionista().getIdTipoComisionista().equals(TipoComisionista.COSTOS_OPERACION_RH.getId()) ) {
				if (comision <= importePagado ) {
					
					PagoComisiones pagoComisiones = new PagoComisiones();
					pagoComisiones.setRelComisionistaOperaciones(relComisionistaOperacion);
					pagoComisiones.setFechaPago(new Date());
					pagoComisiones.setAux(ContaAsiento.ORDINARIO.getId().byteValue());				
					pagoComisiones.setCatFormasPago(new CatFormasPago(1L));
					pagoComisiones.setImportePago(comision);
					
					if(validadorOguardar){
						guardar(pagoComisiones);
						//flush();
					}
					
					//guardarContaTransaccion422_103(pagoComisiones, comisionista, comision, idOper, validadorOguardar);
					PagoComisionImportesBean pagoComisionImportesBean = impuestosManejador.calcularImpuestosComisionista(idOper, new Date(), comisionista, comision);
					Long idPagoComision = 0L; 
					List<PagoComisiones> pagoComisionesLista = (List<PagoComisiones>) findByProperties(PagoComisiones.class, "relComisionistaOperaciones.id.catComisionistas.idComisionista = ? and relComisionistaOperaciones.id.operaciones.idOper = ? and aux= 1 and relComisionistaOperaciones.activo = 'S' ",comisionista.getIdComisionista(),idOper );
					for (PagoComisiones element : pagoComisionesLista) {
						idPagoComision = element.getIdPagoComision();
					}
					pagoComisionImportesBean.setIdPagoComision(idPagoComision);
	
					
					//pagoComisionImportesBean.setIdPagoComision(pagoComisiones.getIdPagoComision());
					
					if(validadorOguardar){
						contabilidadManejador.ejecutarGeneradorContabilidad((GuiableOperacion)pagoComisionImportesBean, DireccionContable.ORDINARIO, Transaccion.PAGO_COMISION.getId());
					}
					
					
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error al guardar el pago de la comisión");
		}
	}
	
	
	
	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setImpuestosManejador(ImpuestosService impuestosManejador) {
		this.impuestosManejador = impuestosManejador;
	}
	
}

