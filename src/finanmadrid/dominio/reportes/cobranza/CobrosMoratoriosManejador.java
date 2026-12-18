package finanmadrid.dominio.reportes.cobranza;

import java.math.BigDecimal;
import java.util.List;

import finanmadrid.beans.procesos.moratorios.MoraCtaOrdenBean;
import finanmadrid.comun.dominio.decora.AmortizaDeco;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.cobranza.CobrosMoratoriosSqlFilter;
import finanmadrid.persistencia.filters.cobranza.CondonacionCobrosMoratoriosSqlFilter;
import finanmadrid.persistencia.filters.cobranza.ConsultaImpagadosMoratoriosSqlFilter;
import finanmadrid.persistencia.filters.contabilidad.ContabilidadSqlFilter;
import finanmadrid.persistencia.filters.contabilidad.ContabilidadXperiodoYtransaccionSqlFilter;
import finanmadrid.persistencia.filters.procesos.cierre.moratorios.MoratoriosCuentasOrdenSqlFilter;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.AsientosContables;
import finanmadrid.persistencia.pojo.CatCuentasContables;
import finanmadrid.persistencia.pojo.CatGuias;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatTransacciones;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Penalizaciones;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.SqlCobrosMoratorios;
import finanmadrid.persistencia.pojo.SqlMoratorioCuentasOrden;
import finanmadrid.persistencia.pojo.SqlPendientes;
import finanmadrid.persistencia.pojo.VwFechaPeriodoConta;
import finanmadrid.persistencia.servicios.FilterService;

public class CobrosMoratoriosManejador extends SiafaManejador implements CobrosMoratoriosService{
	private FilterService filterService;
	private ContabilidadService contabilidadManejador;
	
	@SuppressWarnings("unchecked")
	@Override
	public List<SqlCobrosMoratorios> consultarMoratoriosCobranza()throws FinanMadridException {
		CobrosMoratoriosSqlFilter sqlFilter = new CobrosMoratoriosSqlFilter();
		List <SqlCobrosMoratorios> list = (List <SqlCobrosMoratorios>) filterService.findBySqlFilter(sqlFilter);

		return list;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<SqlCobrosMoratorios> consultarMoratoriosCobranzaCondonacion()throws FinanMadridException {
		CondonacionCobrosMoratoriosSqlFilter sqlFilter = new CondonacionCobrosMoratoriosSqlFilter();
		List <SqlCobrosMoratorios> list = (List <SqlCobrosMoratorios>) filterService.findBySqlFilter(sqlFilter);

		return list;
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.cobranza.CobrosMoratoriosService#determinarCondonacionXusuario(java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public String determinarCondonacionXusuario(Long idUsuario)throws FinanMadridException{
		try {
			List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) findByProperties(RelUsuarioPerfiles.class,"id.catUsuarios.idUsuario = ? ",idUsuario);
			for (RelUsuarioPerfiles element : relUsuarioPerfiles) {
				if(new Long(SiafaConstantes.GERENTE_COBRANZA).equals(element.getId().getCatPerfiles().getCvePerfil())){
					return "usuarioGerencial";
				}
//				else if(new Long(SiafaConstantes.SUPERVISOR_COBRANZA).equals(element.getId().getCatPerfiles().getCvePerfil())){
//					return "usuarioGerencial";
//				}
				else if(new Long(SiafaConstantes.PERFIL_SOPORTEPRO).equals(element.getId().getCatPerfiles().getCvePerfil())){
					return "usuarioGerencial";
				}
			}
			return "usuarioConvencional";
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en determinarCondonacionXusuario.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.cobranza.CobrosMoratoriosService#obtenerCandidadosImpagados(java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	public List<SqlPendientes> obtenerCandidadosImpagados(Long idOper)throws FinanMadridException{
		try {
			ConsultaImpagadosMoratoriosSqlFilter  filter = new ConsultaImpagadosMoratoriosSqlFilter(idOper);
			List <SqlPendientes> lista = (List <SqlPendientes>) filterService.findBySqlFilter(filter);
			if(!lista.isEmpty()){
				return lista;
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerCandidadosImpagados.");
		}
		return null;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.cobranza.CobrosMoratoriosService#obtenerDiasMasFechaExigibilidad(java.lang.Long)
	 */
	public Long obtenerDiasMasFechaExigibilidad()throws FinanMadridException{
		try {
			CatParametros catParametrosA = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.DIAS_MAS_EXIGIBILIDAD_COBRANZA);
			return Parser.mkLong(catParametrosA.getValor());
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerDiasMasFechaExigibilidad.");
		}
	}
	
	@SuppressWarnings("unchecked")
	public void guardarMoratorioCalculadoSugerido(Long idUsuario, Long numeroRecibo, Long idOper, Double pendienteNominal, Double pendienteCovid)throws FinanMadridException{
		try {
			Amortizaciones amortizacion = null;
			List<Amortizaciones> consultaAmortizacion = (List<Amortizaciones>) 
			findByProperties(Amortizaciones.class , "id.operaciones.idOper = ? and id.numeroRecibo = ?  ",idOper,numeroRecibo);
			if(!consultaAmortizacion.isEmpty()){
				for (Amortizaciones element : consultaAmortizacion) {
					amortizacion = element;
				}
			}
			
			Double tasaAnual = (60.0/100.0);
			int diasTrans = AmortizaDeco.diasRetraso(amortizacion, null).intValue();

			Double mensualidadTotal = (pendienteNominal==null?0.0:pendienteNominal)+(pendienteCovid==null?0.0:pendienteCovid);
			Long   diasImpago = new Long(diasTrans);
			Double calculo = mensualidadTotal * tasaAnual ;
			calculo = calculo/360;
			calculo = calculo * diasImpago;
			
			Double calculoIva = calculo * 0.16;
			Double calculoFinal = 0.0;
			calculoFinal = calculo + calculoIva;
			
			
			Double moratorioSeparadoInteres = 0.0;
			Double moratorioSeparadoIva = 0.0;
			
			moratorioSeparadoInteres = Parser.round2(calculoFinal)/(1+0.16);
			moratorioSeparadoIva = moratorioSeparadoInteres * 0.16;
			
			
			
//			List<FmatfTimpagoMoraCalculado> list = (List<FmatfTimpagoMoraCalculado>) findByProperties(FmatfTimpagoMoraCalculado.class, "operaciones.idOper =  ? and numeroRecibo = ? ",idOper,numeroRecibo);
//			if(!list.isEmpty()){
//				for (FmatfTimpagoMoraCalculado element : list) {
//					element.setCatUsuarios(new CatUsuarios(idUsuario));
//					element.setFecha(new Date());
//					element.setNumeroRecibo(numeroRecibo);
//					element.setOperaciones(new Operaciones(idOper));
//					element.setMontoCalculado(Parser.round2(calculoFinal));
//					element.setImporte(Parser.round2(moratorioSeparadoInteres));
//					element.setIva(Parser.round2(moratorioSeparadoIva));
//					guardar(element);
//				}
//			}else{
//				FmatfTimpagoMoraCalculado fmatfTimpagoMoraCalculado = new FmatfTimpagoMoraCalculado();
//				fmatfTimpagoMoraCalculado.setCatUsuarios(new CatUsuarios(idUsuario));
//				fmatfTimpagoMoraCalculado.setFecha(new Date());
//				fmatfTimpagoMoraCalculado.setNumeroRecibo(numeroRecibo);
//				fmatfTimpagoMoraCalculado.setOperaciones(new Operaciones(idOper));
//				fmatfTimpagoMoraCalculado.setMontoCalculado(Parser.round2(calculoFinal));
//				fmatfTimpagoMoraCalculado.setImporte(Parser.round2(moratorioSeparadoInteres));
//				fmatfTimpagoMoraCalculado.setIva(Parser.round2(moratorioSeparadoIva));
//				guardar(fmatfTimpagoMoraCalculado);
//				
//			}
			
			
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarMoratorioCalculadoSugerido.");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.cobranza.CobrosMoratoriosService#guardarAsignacionPenalizacion(java.util.List)
	 */
	public void guardarAsignacionPenalizacion(List<Penalizaciones> penalizaciones)throws ValidationException,FinanMadridException {
		try {
			for(Penalizaciones pena : penalizaciones){
				guardar(pena);
			}			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarAsignacionPenalizacion ");
		}
	}
public void ejecutarAsignacionMoratoriosCtasOrden() throws FinanMadridException, ValidationException {
		
//		log.debug("Ejecutando el proceso provisión de vencidos a Cuentas de Orden...");
		try {
			VwFechaPeriodoConta vwFechaPeriodoConta = (VwFechaPeriodoConta) findUniqueByProperties(VwFechaPeriodoConta.class, "abierto = ? ", SiafaConstantes.ACTIVO);
			Long periodoAreversar = vwFechaPeriodoConta.getIdPeriodo();
			
			//busca el max de contabilidad por periodo y tx
			ContabilidadSqlFilter filter = new ContabilidadSqlFilter(periodoAreversar, Transaccion.CALCULO_MORATORIO_CTAS_ORDEN.getId());
			filter.setUniqueOperation(UniqueOperation.single());
			BigDecimal idContabilidad = (BigDecimal) filterService.getUniqueResultBySqlFilter(filter);
			
			if(idContabilidad ==null){//si no esta el id actual busca el del mes pasado 
				//Buscca el idcontabilidad por tx, periodo y reverso =1
				ContabilidadXperiodoYtransaccionSqlFilter filter2 = new ContabilidadXperiodoYtransaccionSqlFilter(periodoAreversar-1,Transaccion.CALCULO_MORATORIO_CTAS_ORDEN.getId());
				filter2.setUniqueOperation(UniqueOperation.single());
				idContabilidad = (BigDecimal) filterService.getUniqueResultBySqlFilter(filter2);				
			}
			
			if(idContabilidad !=null){
				Contabilidad contaActual = contabilidadManejador.guardarContabilidad();
				List<AsientosContables> consultalist = (List<AsientosContables>) findByProperties(AsientosContables.class, 
						"catTransacciones.idTransaccion = ? and contabilidad.idContabilidad = ? ",Transaccion.CALCULO_MORATORIO_CTAS_ORDEN.getId(),idContabilidad.longValue());
				if(!consultalist.isEmpty()){
					for (AsientosContables element : consultalist) {
						
						AsientosContables asientosContables = new AsientosContables();
						asientosContables.setCatCuentasContables(new CatCuentasContables());
						asientosContables.getCatCuentasContables().setIdCuenta(element.getCatCuentasContables().getIdCuenta());
						//asientosContables.setCatTiposReferencia(new CatTiposReferencia());
						asientosContables.setContabilidad(contaActual);
						asientosContables.setImporte(element.getImporte());

						if("C".equals(element.getNaturaleza())){
							asientosContables.setNaturaleza("D");
						}else if("D".equals(element.getNaturaleza())){
							asientosContables.setNaturaleza("C");
						}
						
						asientosContables.setCatTransacciones(new CatTransacciones(Transaccion.CALCULO_MORATORIO_CTAS_ORDEN.getId()));
						asientosContables.setNumeroRecibo(element.getNumeroRecibo());
						asientosContables.setOperaciones(new Operaciones());
						asientosContables.getOperaciones().setIdOper(element.getOperaciones().getIdOper());
						asientosContables.setReferencia(null);
						asientosContables.setReverso(2L);
						asientosContables.setFmatfTCatSubidentificador(element.getFmatfTCatSubidentificador());
						insertar(asientosContables);
					}
				}	
			}
			
			@SuppressWarnings("unchecked")
			List<SqlMoratorioCuentasOrden> sqlMoratoriosCuentaList = (List<SqlMoratorioCuentasOrden>) 
						filterService.findBySqlFilter(new MoratoriosCuentasOrdenSqlFilter());

			if (sqlMoratoriosCuentaList.isEmpty()) {
				throw new ValidationException("procesoCierre.vln.MoratoriosCtasOrden", false);
			}
			Contabilidad contabilidadMoratorios = contabilidadManejador.guardarContabilidad();
			List<CatGuias> guiasList = contabilidadManejador.getGuia(Transaccion.CALCULO_MORATORIO_CTAS_ORDEN, new MoraCtaOrdenBean());

			for (SqlMoratorioCuentasOrden moratorio : sqlMoratoriosCuentaList) {
				MoraCtaOrdenBean moratorioBean = new MoraCtaOrdenBean();
				moratorioBean.setIdOper(moratorio.getId().getIdOper());
				moratorioBean.setImporte(moratorio.getInteres());
				moratorioBean.setIva(moratorio.getIva());moratorio.getIdTipoCartera();
				moratorioBean.setNumeroRecibo(moratorio.getId().getNumeroRecibo());;
				
					contabilidadManejador.ejecutarGeneradorContabilidad(contabilidadMoratorios, (GuiableOperacion) moratorioBean, 
						DireccionContable.ORDINARIO, guiasList);
			}
			System.out.println("Terimina proceso");
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al ejecutar Moratorios Cuentas de Orden.");
		}
	}
	
	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
}
