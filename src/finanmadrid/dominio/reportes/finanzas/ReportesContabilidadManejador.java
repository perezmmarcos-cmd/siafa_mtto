package finanmadrid.dominio.reportes.finanzas;

import hildebrando.framework.util.Fechas;
import hildebrando.framework.util.mail.SMTPTempPLD;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;

import finanmadrid.beans.contabilidad.SqlPagoSaldosAfavor;
import finanmadrid.beans.procesos.conta.reporte.ContableRptBean;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.contabilidad.PagoSaldosAfavorFilter;
import finanmadrid.persistencia.filters.contabilidad.SaldosAfavorSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteDetalleContaSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteInconsistenciasContaSqlFilter;
import finanmadrid.persistencia.filters.reportes.contabilidad.CifrasCobrosFallidosSqlFilter;
import finanmadrid.persistencia.filters.reportes.contabilidad.CifrasCobrosInteresNoVendidoSqlFilter;
import finanmadrid.persistencia.filters.reportes.contabilidad.CifrasCobrosXConceptosSqlFilter;
import finanmadrid.persistencia.filters.reportes.contabilidad.CifrasCobrosXCuentasDetSqlFilter;
import finanmadrid.persistencia.filters.reportes.contabilidad.CifrasCobrosXCuentasSqlFilter;
import finanmadrid.persistencia.pojo.CatBancos;
import finanmadrid.persistencia.pojo.CatProcesos;
import finanmadrid.persistencia.pojo.CatTiposCobro;
import finanmadrid.persistencia.pojo.Cobros;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.FmatfTSaldosDevoluciones;
import finanmadrid.persistencia.pojo.FmatfTestatusSaldos;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.SqlSaldosAfavor;
import finanmadrid.persistencia.pojo.SqlSaldosAfavorPago;
import finanmadrid.persistencia.pojo.VwCriteriosConsulta;
import finanmadrid.persistencia.pojo.cobros.referencia.FmatfTReferenciasPagosPanel;
import finanmadrid.persistencia.pojo.cobros.referencia.FmatfTReferenciasPagosStp;
import finanmadrid.persistencia.pojo.cobros.referencia.FmatfTReferenciasPagosStpBncppl;
import finanmadrid.persistencia.pojo.reportes.ReporteDetalleConta;
import finanmadrid.persistencia.pojo.reportes.ReporteInconsistenciasConta;
import finanmadrid.persistencia.pojo.reportes.contabilidad.SqlCifrasConceptos;
import finanmadrid.persistencia.pojo.reportes.contabilidad.SqlCifrasCuentas;
import finanmadrid.persistencia.pojo.reportes.contabilidad.SqlCifrasCuentasDet;
import finanmadrid.persistencia.pojo.reportes.contabilidad.SqlCifrasFallidos;
import finanmadrid.persistencia.pojo.reportes.contabilidad.SqlCifrasNoVendidos;
import finanmadrid.persistencia.servicios.FilterService;

@SuppressWarnings("unchecked")
public class ReportesContabilidadManejador extends SiafaManejador implements ReportesContabilidadService  {
	private static Log log = LogFactory.getLog(ReportesContabilidadManejador.class);
	private ContabilidadService contabilidadManejador;
	private FilterService filterService;
	
	@Override
	public List<String> generarTxtPagoSaldosPendientesBancomer(
			String ContratoPago,
			String NombrePago,
			String PaternoPago,
			String MaternoPago,
			Long   PropietarioPago,
			Long   PeriodoLiquidacionPago,
			String FechaInicioPago,
			String CboHoraIni,
			String CboMinIni,
			String FechaFinalPago,
			String CboHoraFin,
			String CboMinFin,
			Long Bancos,
			String multiBancos
			) throws FinanMadridException {
		log.debug("generarTxtPagoSaldosPendientesBancomer...");
		String patron = "ddMMyy";
		SimpleDateFormat formato = new SimpleDateFormat(patron);
		String numCta = "";
		try {
			List<String> lineasArchivo = new ArrayList<String>();
			
			PagoSaldosAfavorFilter filtro = new PagoSaldosAfavorFilter(
					ContratoPago,
					NombrePago,
					PaternoPago,
					MaternoPago,
					PropietarioPago,
					PeriodoLiquidacionPago,
					Parser.formatoFechaHoraMinuto(FechaInicioPago,CboHoraIni,CboMinIni),
					Parser.formatoFechaHoraMinuto(FechaFinalPago,CboHoraFin,CboMinFin),
					Bancos,
					multiBancos		
			);
			List<SqlPagoSaldosAfavor> saldosList = (List<SqlPagoSaldosAfavor>) filterService.findBySqlFilter(filtro);
			String contratos = "";

			
		   	SMTPTempPLD smtp = new SMTPTempPLD();
			String direccion= "saguirre@finanmadrid.com.mx";
			String [] ccp = {"iretana@cibanco.com","vgalindo@finanmadrid.com.mx","asesor24@finanmadrid.com.mx","asesor16@finanmadrid.com.mx","salejandro@finanmadrid.com.mx","maguirre@finanmadrid.com.mx","itinajeros@finanmadrid.com.mx"}; 
	
			smtp.sendSaldosAfavorTesoreria
			("Creditos con saldo a favor Pagados"
					, direccion
					, ccp
					, null
					, null
					, false
					, null
					, null
					, contratos
					, ""
					,null
					,new Long(0L));
			
			for (SqlPagoSaldosAfavor element : saldosList) {
				contratos += "Nombre: "+element.getNombre()+" "+element.getPaterno()+" "+element.getMaterno()+" Contrato: "+element.getIdOper()+" Saldo a Favor: "+Parser.toMoneda(element.getImportePago())+ "Cuenta: "+element.getCuenta()+"\n";
				SqlSaldosAfavorPago sqlSaldosAfavorPago = guardarDevolucion(element.getIdOper(), element.getImportePago(),element.getCatBancos().getIdBanco(),element.getDetCobros().getIdDetCobro());
				contabilidadManejador.ejecutarGeneradorContabilidad(sqlSaldosAfavorPago, DireccionContable.ORDINARIO, Transaccion.PAGO_SALDOS_A_FAVOR.getId());
			
			}

		
			
			
			for (SqlPagoSaldosAfavor pago : saldosList) {
				StringBuilder registro = new StringBuilder();
				
				numCta = pago.getCuenta();
				if(numCta.length() > 10){
					numCta = numCta.substring(6, 17);
				}	
				registro.append(Parser.lpad(numCta, '0', 18));
				registro.append(ParametrosSistema.obtenerValor(IndiceParametros.PAGO_PROV_FINAN));
				
				double importePago = 0.0;
				
				importePago = pago.getImportePago();
				registro.append(Parser.lpad(Parser.toInt(importePago) + "", '0', 13));
				registro.append(".");
				registro.append(Parser.lpad(Parser.getDecimal(importePago) + "", '0', 2));
				
				registro.append(Parser.rpad(pago.getNombre()+" "+((pago.getPaterno() == null)? ' ': pago.getPaterno())
						+" "+((pago.getMaterno() == null)? ' ': pago.getMaterno()),' ',23));
				registro.append(" "+formato.format(new Date()));
				System.out.println(""+registro.toString());
				lineasArchivo.add(registro.toString());
			}
			return lineasArchivo;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar generarTxtPagoSaldosPendientesBancomer");
		}
	}
	
	
	private SqlSaldosAfavorPago guardarDevolucion(Long idOper,Double monto,Long idBanco,Long idDetCobro)throws FinanMadridException{
		try {
			FmatfTSaldosDevoluciones fmatfTSaldosDevoluciones = (FmatfTSaldosDevoluciones) findUniqueByProperties(FmatfTSaldosDevoluciones.class, "operaciones.idOper = ? ", idOper);
			if (monto > 0.0) {
				fmatfTSaldosDevoluciones.setSaldoPagado(monto);
				fmatfTSaldosDevoluciones.setFechaSaldoApagar(new Date());
				fmatfTSaldosDevoluciones.setFmatfTestatusSaldos(new FmatfTestatusSaldos(SiafaConstantes.PAGADO));
				guardar(fmatfTSaldosDevoluciones);
			}
			SqlSaldosAfavorPago sqlSaldosAfavorPago = new SqlSaldosAfavorPago();
			sqlSaldosAfavorPago.setOperaciones(new Operaciones(idOper));
			sqlSaldosAfavorPago.setImporte(monto);
			sqlSaldosAfavorPago.setDetCobros(new DetCobros(idDetCobro));
			sqlSaldosAfavorPago.getDetCobros().setCobros(new Cobros());
			sqlSaldosAfavorPago.getDetCobros().getCobros().setCatBancos(new CatBancos(SiafaConstantes.BANCOMER_PAGO));
			
			return sqlSaldosAfavorPago;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisiones.ConsultaPagoComisionesService#generarTxtPagoComisionistasInterbancario(java.util.Date, java.util.Date)
	 */
	@Override
	public List<String> generarTxtPagoSaldosPendientesInterbancario(
			String ContratoPago,
			String NombrePago,
			String PaternoPago,
			String MaternoPago,
			Long   PropietarioPago,
			Long   PeriodoLiquidacionPago,
			String FechaInicioPago,
			String CboHoraIni,
			String CboMinIni,
			String FechaFinalPago,
			String CboHoraFin,
			String CboMinFin,
			Long Bancos 		
	) throws FinanMadridException {
		log.debug("generarTxtPagoSaldosPendientesInterbancario...");
		String patron = "ddMMyy";
		SimpleDateFormat formato = new SimpleDateFormat(patron);
		try {
			List<String> lineasArchivo = new ArrayList<String>();
			PagoSaldosAfavorFilter filtro = new PagoSaldosAfavorFilter(
					ContratoPago,
					NombrePago,
					PaternoPago,
					MaternoPago,
					PropietarioPago,
					PeriodoLiquidacionPago,
					Parser.formatoFechaHoraMinuto(FechaInicioPago,CboHoraIni,CboMinIni),
					Parser.formatoFechaHoraMinuto(FechaFinalPago,CboHoraFin,CboMinFin),
					Bancos,
					"INTERBANCARIO"
			);
			List<SqlPagoSaldosAfavor> saldosList = (List<SqlPagoSaldosAfavor>) filterService.findBySqlFilter(filtro);

			String contratos = "";
			
		   	SMTPTempPLD smtp = new SMTPTempPLD();
			String direccion= "saguirre@finanmadrid.com.mx";
			String [] ccp = {"iretana@cibanco.com","vgalindo@finanmadrid.com.mx","asesor24@finanmadrid.com.mx","asesor16@finanmadrid.com.mx","salejandro@finanmadrid.com.mx","maguirre@finanmadrid.com.mx","itinajeros@finanmadrid.com.mx"}; 
	
			smtp.sendSaldosAfavorTesoreria
			("Creditos con saldo a favor Pagados"
					, direccion
					, ccp
					, null
					, null
					, false
					, null
					, null
					, contratos
					, ""
					,null
					,new Long(0L));

			
			for (SqlPagoSaldosAfavor element : saldosList) {
				SqlSaldosAfavorPago sqlSaldosAfavorPago = guardarDevolucion(element.getIdOper(),element.getImportePago(), element.getCatBancos().getIdBanco(),element.getDetCobros().getIdDetCobro());
				contabilidadManejador.ejecutarGeneradorContabilidad(sqlSaldosAfavorPago, DireccionContable.ORDINARIO, Transaccion.PAGO_SALDOS_A_FAVOR.getId());
			}

		
			
			
			
			for (SqlPagoSaldosAfavor pago : saldosList) {
				StringBuilder registro = new StringBuilder();
				registro.append(Parser.lpad(pago.getCuenta(), ' ', 18));
				registro.append(ParametrosSistema.obtenerValor(IndiceParametros.PAGO_PROV_FINAN));

				double importePago = 0.0;
				importePago = pago.getImportePago();
				registro.append(Parser.lpad(Parser.toInt(importePago) + "", '0', 13));
				registro.append(".");
				registro.append(Parser.rpad(Parser.getDecimal(importePago) + "", '0', 2));
				
				registro.append(Parser.rpad(pago.getNombre()+" "+((pago.getPaterno() == null)? ' ': pago.getPaterno())
						+" "+((pago.getMaterno() == null)? ' ': pago.getMaterno()),' ',30));
				registro.append("40");
				registro.append(pago.getCveBanco());
				registro.append(Parser.rpad("SALDO A FAVOR", ' ', 30));
				
				registro.append("0");
				registro.append(formato.format(new Date())+"H");				
				System.out.println(""+registro);
				lineasArchivo.add(registro.toString());
			}
			return lineasArchivo;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar generarTxtPagoSaldosPendientesInterbancario");
		}
	}
	
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.finanzas.ReportesContabilidadService#consultarSaldosAfavor()
	 */
	public List<SqlSaldosAfavor> consultarSaldosAfavor() throws FinanMadridException{
		try {
			SqlFilter filter = new SaldosAfavorSqlFilter(); 
			List <SqlSaldosAfavor> lista = (List<SqlSaldosAfavor>) filterService.findBySqlFilter(filter);
			return lista;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.finanzas.ReportesContabilidadService#contarCifrasCobranzaConta(java.lang.String, java.lang.Long)
	 */
	@Override
	public List<SqlCifrasConceptos> consultarCifrasCobrosConceptos(Long idPeriodo, Long propietario) throws FinanMadridException {
		log.debug("Consultando cifras cobranza contabilidad...");
		try {
			SqlFilter filter = new CifrasCobrosXConceptosSqlFilter(idPeriodo, Propietario.getById(propietario)); 
			List <SqlCifrasConceptos> lista = (List<SqlCifrasConceptos>) filterService.findBySqlFilter(filter);
			return lista;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al cosultar cifras cobranza contabilidad");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.finanzas.ReportesContabilidadService#consultarCifrasCobrosCuentas(java.lang.Long, java.lang.Long)
	 */
	@Override
	public List<SqlCifrasCuentas> consultarCifrasCobrosCuentas(Long idPeriodo, Long propietario) throws FinanMadridException {
		log.debug("Consultando cifras cobranza contabilidad...");
		try {
			SqlFilter filter = new CifrasCobrosXCuentasSqlFilter(idPeriodo, propietario); 
			List <SqlCifrasCuentas> lista = (List<SqlCifrasCuentas>) filterService.findBySqlFilter(filter);
			return lista;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al cosultar cifras cobranza contabilidad");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.finanzas.ReportesContabilidadService#consultarCifrasCobrosCuentas(java.lang.Long, java.lang.Long)
	 */
	@Override
	public List<SqlCifrasCuentasDet> consultarCifrasCobrosCuentasDet(Long idPeriodo, Long propietario) throws FinanMadridException {
		log.debug("Consultando cifras cobranza contabilidad...");
		try {
			SqlFilter filter = new CifrasCobrosXCuentasDetSqlFilter(idPeriodo, propietario); 
			List <SqlCifrasCuentasDet> lista = (List<SqlCifrasCuentasDet>) filterService.findBySqlFilter(filter);
			return lista;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al cosultar cifras cobranza contabilidad");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.finanzas.ReportesContabilidadService#consultarCifrasCobrosFallidos(java.lang.Long, java.lang.Long)
	 */
	@Override
	public List<SqlCifrasFallidos> consultarCifrasCobrosFallidos(Long idPeriodo, Long propietario) throws FinanMadridException {
		log.debug("Consultando cifras cobranza contabilidad...");
		try {
			SqlFilter filter = new CifrasCobrosFallidosSqlFilter(idPeriodo, Propietario.getById(propietario)); 
			List <SqlCifrasFallidos> lista = (List<SqlCifrasFallidos>) filterService.findBySqlFilter(filter);
			return lista;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al cosultar cifras cobranza contabilidad");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.finanzas.ReportesContabilidadService#consultarCifrasCobrosNoVendidos(java.lang.Long)
	 */
	@Override
	public List<SqlCifrasNoVendidos> consultarCifrasCobrosNoVendidos(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando cifras cobranza contabilidad...");
		try {
			SqlFilter filter = new CifrasCobrosInteresNoVendidoSqlFilter(idPeriodo); 
			List <SqlCifrasNoVendidos> lista = (List<SqlCifrasNoVendidos>) filterService.findBySqlFilter(filter);
			return lista;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al cosultar cifras cobranza contabilidad");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.finanzas.ReportesContabilidadService#consultarDetalleContabilidad(java.lang.String, java.lang.String)
	 */
	@Override
	public List<ReporteDetalleConta> consultarDetalleContabilidad(String periodo, String idOperaciones) throws FinanMadridException {
		log.debug("Consultando detalle contabilidad...");
		try {
			Long idPeriodo = Long.parseLong(periodo);
			ReporteDetalleContaSqlFilter filterNR = new ReporteDetalleContaSqlFilter(idPeriodo, idOperaciones); 
			List <ReporteDetalleConta> lista = (List<ReporteDetalleConta>) filterService.findBySqlFilter(filterNR);
			return lista;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al cosultar detalle contabilidad");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.finanzas.ReportesContabilidadService#consultarInconsistenciasConta(java.lang.String, java.lang.Long[])
	 */
	@Override
	public List<ReporteInconsistenciasConta> consultarInconsistenciasConta(String periodo, Long[] propietario) throws FinanMadridException {
		log.debug("Consultando Inconsistencias contabilidad...");
		try {
			Long idPeriodo = Long.parseLong(periodo);
			ReporteInconsistenciasContaSqlFilter filterNR = new ReporteInconsistenciasContaSqlFilter(idPeriodo, propietario); 
			List <ReporteInconsistenciasConta> lista = (List<ReporteInconsistenciasConta>) filterService.findBySqlFilter(filterNR);
			
			return lista;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al cosultar detalle contabilidad");
		}
	}
	
	@Override
	public String mkFileName(ContableRptBean vo, String ext) {
		String fileName = "C_";
		if (vo.getLayout().getIdProceso() != null) {
			CatProcesos catProcesos = (CatProcesos) findById(vo.getLayout().getIdProceso(), CatProcesos.class);
			fileName += catProcesos.getNomArchivo();
		}

		if (vo.getLayout().getIdBanco() != null) {
			if (vo.getLayout().getIdTipoCobro() != null) {
				CatTiposCobro catTiposCobro = (CatTiposCobro) findById(vo.getLayout().getIdTipoCobro(), CatTiposCobro.class);
				fileName += catTiposCobro.getDescripcion().substring(0, 3) + "_";
			}
			CatBancos catBancos = (CatBancos) findById(vo.getLayout().getIdBanco(), CatBancos.class);
			fileName += catBancos.getDescripcion() + "_";
		}
		if (vo.getRinit() != null) {
			fileName += Fechas.strFechaSinSeparador(vo.getRinit()) + "_AL_";
		}
		if (vo.getRend() == null)
			vo.setRend(new Date());
		fileName += Fechas.strFechaSinSeparador(vo.getRend());

		if (Str.tieneValor(ext)) {
			fileName = fileName + "." + ext;
		}
		return fileName;
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.finanzas.ReportesContabilidadService#consultarDetalleContabilidad(java.lang.String, java.lang.String)
	 */
	@Override
	public VwCriteriosConsulta consultarDatosClienteSTP(String referencia) throws FinanMadridException {
		log.debug("Consultando detalle contabilidad...");
		try {
			FmatfTReferenciasPagosStp fmatfTReferenciasPagosStp = (finanmadrid.persistencia.pojo.cobros.referencia.FmatfTReferenciasPagosStp) 
					findUniqueByProperty( "referencia",referencia,FmatfTReferenciasPagosStp.class);
			if(fmatfTReferenciasPagosStp!=null) {

				List <VwCriteriosConsulta> vwCriteriosConsulta=(List<VwCriteriosConsulta>)findByProperty( "idOper", fmatfTReferenciasPagosStp.getIdOper(), VwCriteriosConsulta.class);
				
				if(vwCriteriosConsulta.size() !=0) {
					return vwCriteriosConsulta.get(0);
//					System.out.println();
				}	else {
					return null;
				}
			}else {
				return null;
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al cosultar detalle contabilidad");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.finanzas.ReportesContabilidadService#consultarDetalleContabilidad(java.lang.String, java.lang.String)
	 */
	@Override
	public VwCriteriosConsulta consultarDatosClienteSTPBncpl(String referencia) throws FinanMadridException {
		log.debug("Consultando detalle contabilidad...");
		try {
			FmatfTReferenciasPagosStpBncppl fmatfTReferenciasPagosStp = (FmatfTReferenciasPagosStpBncppl) 
					findUniqueByProperty( "referencia",referencia,FmatfTReferenciasPagosStpBncppl.class);
			if(fmatfTReferenciasPagosStp!=null) {

				List <VwCriteriosConsulta> vwCriteriosConsulta=(List<VwCriteriosConsulta>)findByProperty( "idOper", fmatfTReferenciasPagosStp.getIdOper(), VwCriteriosConsulta.class);
				
				if(vwCriteriosConsulta.size() !=0) {
					return vwCriteriosConsulta.get(0);
//					System.out.println();
				}	else {
					return null;
				}
			}else {
				return null;
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al cosultar detalle contabilidad");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.finanzas.ReportesContabilidadService#consultarDetalleContabilidad(java.lang.String, java.lang.String)
	 */
	@Override
	public VwCriteriosConsulta consultarDatosClienteSTPFinsus(String referencia) throws FinanMadridException {
		log.debug("Consultando detalle contabilidad...");
		try {
			FmatfTReferenciasPagosPanel fmatfTReferencias = (FmatfTReferenciasPagosPanel) 
					findUniqueByProperty( "ctaClabe",referencia,FmatfTReferenciasPagosPanel.class);
			if(fmatfTReferencias!=null) {
				List <VwCriteriosConsulta> vwCriteriosConsulta=(List<VwCriteriosConsulta>)findByProperty( "idOper", fmatfTReferencias.getIdOper(), VwCriteriosConsulta.class);
				if(vwCriteriosConsulta.size() !=0) {
					return vwCriteriosConsulta.get(0);
//					System.out.println();
				}	else {
					return null;
				}
			}else {
				return null;
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al cosultar detalle contabilidad");
		}
	}
	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}
