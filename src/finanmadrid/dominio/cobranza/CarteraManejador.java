package finanmadrid.dominio.cobranza;

import hildebrando.framework.util.hql.PagerBean;
import hildebrando.framework.util.hql.SqlBean;
import hildebrando.framework.util.hql.SqlBean.SqlConds;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.cobranza.CarteraBean;
import finanmadrid.beans.cobranza.CarteraDBBean;
import finanmadrid.beans.cobranza.ZonarBean;
import finanmadrid.beans.operaciones.Contratable;
import finanmadrid.beans.solicitud.AccesorioBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.decora.AmortizaDeco;
import finanmadrid.comun.dominio.decora.CobranzaDeco;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.AdminUsrService;
import finanmadrid.dominio.solicitud.AccesorioService;
import finanmadrid.dominio.tarifas.FacultadesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.cobranza.CobranzaForm;
import finanmadrid.persistencia.ext.dao.EmpresaCarteraSubzonaExtDAO;
import finanmadrid.persistencia.ext.dao.SaldosImpagadosExtDAO;
import finanmadrid.persistencia.ext.sqlQuery.SourceSqlParameters;
import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.HqlFilter;
import finanmadrid.persistencia.filters.SqlFilterProperties;
import finanmadrid.persistencia.filters.cobranza.AsignaMorasDiarioSqlFilter;
import finanmadrid.persistencia.filters.cobranza.AsignaMorasSqlFilter;
import finanmadrid.persistencia.filters.cobranza.CobranzaFilter;
import finanmadrid.persistencia.filters.cobranza.RemoverMorasMensualmenteSqlFilter;
import finanmadrid.persistencia.filters.cobranza.catalogos.CarterasCobranzaCriteriaFilter;
import finanmadrid.persistencia.filters.cobranza.catalogos.CarterasEmpresaCobranzaSqlFilter;
import finanmadrid.persistencia.filters.cobranza.catalogos.CatCiudadesCDCriteriaFilter;
import finanmadrid.persistencia.filters.cobranza.catalogos.SubzonasCDHqlFilter;
import finanmadrid.persistencia.filters.cobranza.catalogos.ZonasCDHqlFilter;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.AmortizacionesId;
import finanmadrid.persistencia.pojo.Cartera;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatTiposPenalizacion;
import finanmadrid.persistencia.pojo.Cobradores;
import finanmadrid.persistencia.pojo.DetalleCartera;
import finanmadrid.persistencia.pojo.DetalleCarteraId;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.EmpresaCarteraSubzona;
import finanmadrid.persistencia.pojo.EmpresaCarteraZona;
import finanmadrid.persistencia.pojo.EmpresasCartera;
import finanmadrid.persistencia.pojo.FmatfTCatCartera;
import finanmadrid.persistencia.pojo.FmatfTCatCobranza;
import finanmadrid.persistencia.pojo.FmatfTHistoricoCartera;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Penalizaciones;
import finanmadrid.persistencia.pojo.RelCarteraEmpresa;
import finanmadrid.persistencia.pojo.RelDetalleCartera;
import finanmadrid.persistencia.pojo.SaldosImpagados;
import finanmadrid.persistencia.pojo.SqlAsignaMoras;
import finanmadrid.persistencia.pojo.SqlCartera;
import finanmadrid.persistencia.pojo.SqlSaldosDomicilios;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwConsultaCobranza;

@SuppressWarnings("unchecked")
public class CarteraManejador extends RulesCarteraManejador implements CarteraService 
{
	private static Log log = LogFactory.getLog(CarteraManejador.class);
	private AdminUsrService adminUsrManejador;
	private AccesorioService accesorioManejador;
	private FacultadesService facultadesManejador;
	//private FilterService filterService;
	private static String facultad_cobradores = "RESTR_OPERADORES";
	private static String facultad_supervisor = "RESTR_SUP_COB";
	
	private transient final EmpresaCarteraSubzonaExtDAO ecszdao = new EmpresaCarteraSubzonaExtDAO();
	private transient static SaldosImpagadosExtDAO sidao = new SaldosImpagadosExtDAO();

	
	@Override
	public void guardarCerosMoratorios(Long idUsuario)throws FinanMadridException {
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CREDITOS_SIN_ASIGNACION_MORATORIA);
			
			RemoverMorasMensualmenteSqlFilter filter = new RemoverMorasMensualmenteSqlFilter(catParametros.getValor()); 
			List <SqlAsignaMoras> listaAsignaMorasMensualList = (List <SqlAsignaMoras>) getFilterService().findBySqlFilter(filter);
			System.out.println("Fin de consulta...");
			for (SqlAsignaMoras element : listaAsignaMorasMensualList) {
				guardarCerosEnMoratorios(element.getId().getIdOper(), idUsuario, element.getId().getRecibo(), 
							element.getCargoMora(), element.getCargoMoraIva(),element.getFechaVigencia());
					System.out.println("id_oper: "+element.getId().getIdOper()+" Recibo:"+element.getId().getRecibo());
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en eliminarMasivoMoratorios.");
		}
		
	}
	
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.CarteraService#guardarMasivoMoratoriosDiario(java.lang.Long)
	 */
	@Override
	public void guardarMasivoMoratoriosDiario(Long idUsuario)throws FinanMadridException {
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CREDITOS_SIN_ASIGNACION_MORATORIA);
			
			AsignaMorasDiarioSqlFilter filter = new AsignaMorasDiarioSqlFilter(catParametros.getValor()); 
			List <SqlAsignaMoras> listaAsignaMorasDiarioList = (List <SqlAsignaMoras>) getFilterService().findBySqlFilter(filter);
			System.out.println("Fin de consulta...");
			for (SqlAsignaMoras element : listaAsignaMorasDiarioList) {
				guardarMoratoriosDiario(element.getId().getIdOper(), idUsuario, element.getId().getRecibo(), 
							element.getCargoMora(), element.getCargoMoraIva(),element.getFechaVigencia());
					System.out.println("id_oper: "+element.getId().getIdOper()+" Recibo: "+element.getId().getRecibo());
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarFechaPeriodoCobranza.");
		}
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.CarteraService#guardarMasivoMoratoriosMensual(java.lang.Long)
	 */
	@Override
	public void guardarMasivoMoratoriosMensual(Long idUsuario)throws FinanMadridException {
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CREDITOS_SIN_ASIGNACION_MORATORIA);
			
			AsignaMorasSqlFilter filter = new AsignaMorasSqlFilter(catParametros.getValor()); 
			List <SqlAsignaMoras> listaAsignaMorasList = (List <SqlAsignaMoras>) getFilterService().findBySqlFilter(filter);
			System.out.println("Fin de consulta...");
			for (SqlAsignaMoras element : listaAsignaMorasList) {
					guardarMoratoriosMensual(element.getId().getIdOper(), idUsuario, element.getId().getRecibo(), 
							element.getCargoMora(), element.getCargoMoraIva(),element.getFechaVigencia());
					System.out.println("id_oper: "+element.getId().getIdOper()+" Recibo: "+element.getId().getRecibo());
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarFechaPeriodoCobranza.");
		}
		
	}
	
	/**
	 * 
	 * @param idOper
	 * @param idUsuario
	 * @param numeroRecibo
	 * @param cargoMora
	 * @param cargoMoraIva
	 * @param fechaVigencia
	 * @throws FinanMadridException
	 */
	private void guardarMoratoriosMensual(Long idOper, Long idUsuario, Long numeroRecibo, 
			Double cargoMora, Double cargoMoraIva, Date fechaVigencia) throws FinanMadridException{
		try {
			Penalizaciones penalizacion = new Penalizaciones();
			penalizacion.setCatTiposPenalizacion(new CatTiposPenalizacion(2L));
			penalizacion.setAudUsuario(idUsuario);
			penalizacion.setAudFecha(new Date());
			
			if(cargoMora!= null){
				penalizacion.setImporte(cargoMora);
			}else{
				System.out.println("faltan datos: "+cargoMora);
			} 
			
			if(cargoMoraIva!= null){
				penalizacion.setIva(cargoMoraIva);
			}else{
				System.out.println("faltan datos: "+cargoMoraIva);
			} 
			
			penalizacion.setImporteAnterior(new Double("0"));
			penalizacion.setFechaVigencia(fechaVigencia);
			
			if(numeroRecibo!= null){
				penalizacion.setAux1(numeroRecibo);
			}else{
				System.out.println("faltan datos: "+numeroRecibo);
			} 
			
			if(idOper!= null){
				penalizacion.setOperaciones(new Operaciones(idOper));
			}else{
				System.out.println("faltan datos: "+idOper);
			} 
			guardar(penalizacion);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarMoratorios Cobranza.");
		}
		
	}
	
	
	/**
	 * 
	 * @param idOper
	 * @param idUsuario
	 * @param numeroRecibo
	 * @param cargoMora
	 * @param cargoMoraIva
	 * @param fechaVigencia
	 * @throws FinanMadridException
	 */
	private void guardarMoratoriosDiario(Long idOper, Long idUsuario, Long numeroRecibo, 
			Double cargoMora, Double cargoMoraIva, Date fechaVigencia) throws FinanMadridException{
		try {
			Penalizaciones penalizacion = (Penalizaciones) findUniqueByProperties(Penalizaciones.class, "operaciones.idOper = ? and aux1 = ? ", idOper,numeroRecibo);

			if(penalizacion!= null){
				penalizacion.setCatTiposPenalizacion(new CatTiposPenalizacion(2L));
				penalizacion.setAudUsuario(idUsuario);
				penalizacion.setAudFecha(new Date());
				
				if(cargoMora!= null){
					penalizacion.setImporte(cargoMora);
				}else{
					System.out.println("faltan datos: "+cargoMora);
				} 
				
				if(cargoMoraIva!= null){
					penalizacion.setIva(cargoMoraIva);
				}else{
					System.out.println("faltan datos: "+cargoMoraIva);
				} 
				
				penalizacion.setImporteAnterior(new Double("0"));
				penalizacion.setFechaVigencia(fechaVigencia);
				
				if(numeroRecibo!= null){
					penalizacion.setAux1(numeroRecibo);
				}else{
					System.out.println("faltan datos: "+numeroRecibo);
				} 
				
				if(idOper!= null){
					penalizacion.setOperaciones(new Operaciones(idOper));
				}else{
					System.out.println("faltan datos: "+idOper);
				} 
				guardar(penalizacion);
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarMoratoriosDiario Cobranza.");
		}
	}
	
	/**
	 * 
	 * @param idOper
	 * @param idUsuario
	 * @param numeroRecibo
	 * @param cargoMora
	 * @param cargoMoraIva
	 * @param fechaVigencia
	 * @throws FinanMadridException
	 */
	private void guardarCerosEnMoratorios(Long idOper, Long idUsuario, Long numeroRecibo, 
			Double cargoMora, Double cargoMoraIva, Date fechaVigencia) throws FinanMadridException{
		try {
			Penalizaciones penalizacion = (Penalizaciones) findUniqueByProperties(Penalizaciones.class, "operaciones.idOper = ? and aux1 = ? ", idOper,numeroRecibo);

			if(penalizacion!= null){
				
				penalizacion.setCatTiposPenalizacion(new CatTiposPenalizacion(2L));
				penalizacion.setAudUsuario(idUsuario);
				penalizacion.setAudFecha(new Date());
				
				if(cargoMora!= null){
					penalizacion.setImporte(new Double("0"));
				}else{
					System.out.println("faltan datos: "+cargoMora);
				} 
				
				if(cargoMoraIva!= null){
					penalizacion.setIva(new Double("0"));
				}else{
					System.out.println("faltan datos: "+cargoMoraIva);
				} 
				
				penalizacion.setImporteAnterior(new Double("0"));
				penalizacion.setFechaVigencia(fechaVigencia);
				
				if(numeroRecibo!= null){
					penalizacion.setAux1(numeroRecibo);
				}else{
					System.out.println("faltan datos: "+numeroRecibo);
				} 
				
				if(idOper!= null){
					penalizacion.setOperaciones(new Operaciones(idOper));
				}else{
					System.out.println("faltan datos: "+idOper);
				} 
				guardar(penalizacion);
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarCerosEnMoratorios Cobranza.");
		}
	}
	
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.CarteraService#guardarFechaPeriodoCobranza(java.util.Date)
	 */
	@Override
	public void guardarFechaPeriodoCobranza(Date fecha)throws FinanMadridException {
		try {
			FmatfTHistoricoCartera fmatfTHistoricoCartera = (FmatfTHistoricoCartera) findUniqueByProperties(FmatfTHistoricoCartera.class, "activa = ? ","S");
			fmatfTHistoricoCartera.setFechaSalida(fecha);
			guardar(fmatfTHistoricoCartera);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarFechaPeriodoCobranza.");
		}
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.CarteraService#guardarSiniestrosEnRetirados(java.lang.Long, java.util.List)
	 */
	@Override
	public void guardarSiniestrosEnRetirados(Long periodoActivo, List<Operaciones> idOper) throws FinanMadridException {
		try {
			Short carteraRetirados = 12;
			Integer empresaRetirdos = 16;
			Integer cobradorRetirados = 33;
			Short tipoCobranza = 1;
			Long idRelDetalleMax = 0L;
			List<SaldosImpagados> saldos = new ArrayList<SaldosImpagados>();
			
			for (Operaciones operaciones : idOper) {
				saldos.add(sidao.findByIdAllSts(operaciones.getIdOper()));
			}
			
			for (SaldosImpagados elem : saldos) {
				if(elem != null){
					DetalleCartera detalleCartera = new DetalleCartera();
					detalleCartera.setId(new DetalleCarteraId());
					detalleCartera.getId().setFmatfTHistoricoCartera(new FmatfTHistoricoCartera(periodoActivo));
					detalleCartera.getId().setOperaciones(new Operaciones(elem.getIdOper()));
					detalleCartera.setCartera(new Cartera(carteraRetirados));
					detalleCartera.setMonto(elem.getSaldosImpagados().doubleValue());
					detalleCartera.setImpagados(elem.getRecibosImpagados().longValue());
		    		Amortizaciones amortizaciones = (Amortizaciones) findUniqueByProperties(Amortizaciones.class, "id.numeroRecibo = ? and id.operaciones.idOper = ? ",elem.getNumReciboRia(),elem.getIdOper());
					detalleCartera.setFechaVencimiento(Parser.getVence(amortizaciones.getFechaFin()));
					guardar(detalleCartera);
				}
			}

			for (Operaciones operaciones : idOper) {
				if(operaciones!=null){
					RelDetalleCartera relDetalleCartera = new RelDetalleCartera();
					idRelDetalleMax = getMaxID(RelDetalleCartera.class, "idRelDetalleCartera");
					relDetalleCartera.setIdRelDetalleCartera(idRelDetalleMax);
					relDetalleCartera.setDetalleCartera(new DetalleCartera());
					relDetalleCartera.getDetalleCartera().setId(new DetalleCarteraId());
					relDetalleCartera.getDetalleCartera().getId().setFmatfTHistoricoCartera(new FmatfTHistoricoCartera(periodoActivo));
					relDetalleCartera.getDetalleCartera().getId().setOperaciones(new Operaciones(operaciones.getIdOper()));
					relDetalleCartera.setEmpresasCartera(new EmpresasCartera(empresaRetirdos));
					relDetalleCartera.setCobradores(new Cobradores(cobradorRetirados));
					relDetalleCartera.setFmatfTCatCobranza(new FmatfTCatCobranza(tipoCobranza));
					guardar(relDetalleCartera);
			    }
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarSiniestrosEnRetirados.");
		}
		
	}
	
	
	
	@Override
	public void guardarFallidos(Long periodoActivo, List<Operaciones> idOper) throws FinanMadridException {
		try {
			
			Short carteraRetirados = 31;
			Integer empresaRetirdos = 29;
			Integer cobradorRetirados = 55;
			Short tipoCobranza = 1;
			Long idRelDetalleMax = 0L;
			Date fecha = null;
			List<SaldosImpagados> saldos = new ArrayList<SaldosImpagados>();
			
			for (Operaciones operaciones : idOper) {
				saldos.add(sidao.findByIdAllSts(operaciones.getIdOper()));
			}
			
			for (SaldosImpagados elem : saldos) {
				
				if(elem != null){
					DetalleCartera detalleCartera = new DetalleCartera();
					detalleCartera.setId(new DetalleCarteraId());
					detalleCartera.getId().setFmatfTHistoricoCartera(new FmatfTHistoricoCartera(periodoActivo));
					detalleCartera.getId().setOperaciones(new Operaciones(elem.getIdOper()));
					detalleCartera.setCartera(new Cartera(carteraRetirados));
					
					if(elem.getSaldosImpagados()!=null){
						detalleCartera.setMonto(elem.getSaldosImpagados().doubleValue());
					}else{
						detalleCartera.setMonto(0.0);
					}
					
					if(elem.getRecibosImpagados()!=null){
						detalleCartera.setImpagados(elem.getRecibosImpagados().longValue());
					}else{
						detalleCartera.setImpagados(0L);
					}
					
					
		    		if(elem.getNumReciboRia()!=null){
						Amortizaciones amortizaciones = (Amortizaciones) findUniqueByProperties(Amortizaciones.class, "id.numeroRecibo = ? and id.operaciones.idOper = ? ",elem.getNumReciboRia(),elem.getIdOper());
						if(amortizaciones !=null){
							fecha = Parser.getVence(amortizaciones.getFechaFin());
						}
		    		}
		    		if(fecha!=null){
			    		detalleCartera.setFechaVencimiento(Parser.getVence(fecha));
		    		}else{
			    		detalleCartera.setFechaVencimiento(null);

		    		}
		    		
					guardar(detalleCartera);
				}
				

			}//for

			for (Operaciones operaciones : idOper) {
				if(operaciones!=null){
					RelDetalleCartera relDetalleCartera = new RelDetalleCartera();
					idRelDetalleMax = getMaxID(RelDetalleCartera.class, "idRelDetalleCartera");
					relDetalleCartera.setIdRelDetalleCartera(idRelDetalleMax);
					relDetalleCartera.setDetalleCartera(new DetalleCartera());
					relDetalleCartera.getDetalleCartera().setId(new DetalleCarteraId());
					relDetalleCartera.getDetalleCartera().getId().setFmatfTHistoricoCartera(new FmatfTHistoricoCartera(periodoActivo));
					relDetalleCartera.getDetalleCartera().getId().setOperaciones(new Operaciones(operaciones.getIdOper()));
					relDetalleCartera.setEmpresasCartera(new EmpresasCartera(empresaRetirdos));
					relDetalleCartera.setCobradores(new Cobradores(cobradorRetirados));
					relDetalleCartera.setFmatfTCatCobranza(new FmatfTCatCobranza(tipoCobranza));
					guardar(relDetalleCartera);
				}
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarSiniestrosEnRetirados.");
		}
		
	}
	
	
	
	
	
	
	/**
	 * 
	 * @param user
	 * @param filter
	 * @throws FinanMadridException
	 */
//	protected void addPerfilSrch(CatUsuarios user, ParamFilter filter/*List<SqlBean> params*/) throws FinanMadridException 
//	{
//		List<CatPerfiles> perfs = null;
//		try
//		{
//			perfs = adminUsrManejador.mkPersUser(user);
//		}catch(Exception e){
//			throw new FinanMadridException(e, "msg.errSaveData");
//		}
//		
//		SqlBean param = null;
//		Cobradores cobra = adminUsrManejador.getCobraDatos(user);
//		for (CatPerfiles perf : perfs)// cobrador | supervisor
//		{
//			//se considera a los perfiles COBRADOR, VISITADOR, APLICADOR COBROS, APLICADOR COBROS 
//			//para restringir las operaciones que pueden ver
//			if (facultadesManejador.validaFacultades(perf.getCvePerfil(),facultad_cobradores)){
//				param = new SqlBean();
//				param.setName("o.id_oper");
//				param.setCond(SqlConds.EQ);
//				param.setVo("rdc.id_oper");
//				filter.addOptional(param);
//
//				param = new SqlBean();
//				param.setName("rdc.id_cobrador");
//				param.setCond(SqlConds.EQ);
//				param.setVo(cobra.getIdCobrador());
//
//				filter.addOptional(param);
//				return;
//			}
//			//Se incluye supervisor de cobranza
//			//para restringir las operaciones de empresa
//
//			if (facultadesManejador.validaFacultades(perf.getCvePerfil(),facultad_supervisor)){
//				System.out.println("ID:" + cobra.getEmpresasCartera().getIdEmpresaCartera().toString());
//				param = new SqlBean();
//				param.setName("o.id_oper");
//				param.setCond(SqlConds.IN);
//				param.setVo("(" + SourceSqlParameters.cobranzaRDAO.getMessage("operasEmpresa", cobra.getEmpresasCartera().getIdEmpresaCartera()) + ")");
//				filter.addOptional(param);
//				
//			}
//		}			
//	}
	/**
	 * 
	 */
	public String[] mkReasignaOper(Long idOper) 
	{
		String data[] = // Contrato, CP, Estado, Empresa Cobranza, Impagados, Monto, Cobrador, nombre, paterno, materno
		{ "", "", "", "", "", "", "", "", "", "" };
		if (idOper == null)
			return data;
		try{
			CobranzaFilter filter = new CobranzaFilter();
			filter.setTcarte(getLastCollect(CollectTrack.INIT));
			mkPatter((Contratable) findById(idOper, Operaciones.class), null, filter);
			for(VwConsultaCobranza vcc : (List<VwConsultaCobranza>)filter.construirSqlQuery(getSiafaDAO().getSesion()).list())
			{
				data[0] = vcc.getId().getDetalleCartera().getId().getOperaciones().getNumeroContrato();
				data[1] = CobranzaDeco.getCp(vcc);
				data[2] = CobranzaDeco.getCveEstado(vcc);
				data[3] = CobranzaDeco.getIdEmpresaCartera(vcc);
				data[4] = CobranzaDeco.getRecsImpa(vcc);
				data[5] = CobranzaDeco.getMonto(vcc);
				data[6] = CobranzaDeco.getIdCobrador(vcc);
				data[7] = CobranzaDeco.getNombre(vcc);
				data[8] = CobranzaDeco.getPaterno(vcc);
				data[9] = CobranzaDeco.getMaterno(vcc);
				return data;				
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return data;
	}
	/**
	 * 
	 */
	public void search(CobranzaForm bean) throws FinanMadridException
	{
		try 
		{
			CobranzaFilter filter = new CobranzaFilter();
			if(bean.getCheckboxTipoOrder() != null)
			{
				if(bean.getCheckboxTipoOrder().equals("S"))
				{
					filter.setSort("o.id_oper", SortDirection.ASCENDENTE);
				}
			}else{
				filter.setSort("dcr.monto", SortDirection.ASCENDENTE);
			}
			filter.setTcarte(getLastCollect(CollectTrack.INIT));
			mkPatter(bean, Parser.mkShort(bean.getCboCartera()), filter);
			bean.setLstCobranza(filter.construirSqlQuery(getSiafaDAO().getSesion()).list());
		} catch (Exception e) {
			bean.setLstCobranza(new ArrayList<VwConsultaCobranza>());
			throw new FinanMadridException(e, "error.general", "consulta");
		}
	}
	/**
	 * 
	 * @param bean
	 * @param carte
	 * @return
	 */
	public PagerBean rptCarte(CobranzaForm bean, Cartera carte)
	{
		if(carte == null)
		{
			carte = new Cartera();
		}
		CobranzaFilter filter = new CobranzaFilter();
		filter.setTcarte(getLastCollect(CollectTrack.INIT));
		for(FmatfTHistoricoCartera hcarte : (List<FmatfTHistoricoCartera>)findByProperty("activa", "S", FmatfTHistoricoCartera.class))
		{
			filter.setTcarte(hcarte.getFechaEntrada());
		}
		mkPatter(bean, carte.getIdCartera(), filter);
		return filter.construirSqlPager( getSiafaDAO().getSesion(), VwConsultaCobranza.class);
		
		
	}
	/**
	 * 
	 * @param vo
	 * @param idCarte
	 * @param filter
	 */
	private void mkPatter(Contratable vo, Short idCarte, CobranzaFilter filter)
	{
		if(idCarte != null)
		{
			SqlBean param = new SqlBean();
			param.setName("dcr.id_cartera");
			param.setCond(SqlConds.EQ);
			param.setVo(idCarte);
			filter.addOptional(param);
		}
		if(vo == null)
		{
			return;
		}
		if(Parser.isCad(vo.getNumeroContrato()))
		{
			SqlBean param = new SqlBean();
			param.setName("o.id_oper");
			param.setCond(SqlConds.IN);
			param.setVo("(select id_oper from operaciones where numero_contrato like '%" + vo.getNumeroContrato().trim() +"%')");
			filter.addOptional(param);
		}
		if(vo instanceof CobranzaForm)
		{
			CobranzaForm bean = (CobranzaForm)vo;
			Integer idEmp = Parser.mkInteger(bean.getTxtEmpCobra());
			if(idEmp != null && idEmp > 0)
			{
				SqlBean param = new SqlBean();
				param.setName("rco.id_empresa_cartera");
				param.setCond(SqlConds.EQ);
				param.setVo(idEmp);
				filter.addOptional(param);//find.getEmpresasCartera().setIdEmpresaCartera();
			}
			if(bean.getMinMonto() != null && bean.getMinMonto() > 0)
			{
				SqlBean param = new SqlBean();
				param.setName("dcr.monto");
				param.setCond(SqlConds.GE);
				param.setVo(bean.getMinMonto());
				filter.addOptional(param);
			}
			if(bean.getMaxMonto() != null && bean.getMaxMonto() > 0)
			{
				SqlBean param = new SqlBean();
				param.setName("dcr.monto");
				param.setCond(SqlConds.LEQ);
				param.setVo(bean.getMaxMonto());
				filter.addOptional(param);
			}
			if(Parser.isCad(bean.getTxtCliente()))
			{
				SqlBean param = new SqlBean();
				param.setName("o.id_pros_oper");
				param.setCond(SqlConds.IN);
				param.setVo("(select id_pros_oper from vw_clientes_prospecto where nombre like '%" + bean.getTxtCliente().trim() +"%')");
				filter.addOptional(param);
			}
			if(Parser.isCad(bean.getTxtPaterno()))
			{
				SqlBean param = new SqlBean();
				param.setName("o.id_pros_oper");
				param.setCond(SqlConds.IN);
				param.setVo("(select id_pros_oper from vw_clientes_prospecto where Paterno like '%" + bean.getTxtPaterno().trim() +"%')");
				filter.addOptional(param);			
			}
			
			if(Parser.isCad(bean.getTxtMaterno()))
			{
				SqlBean param = new SqlBean();
				param.setName("o.id_pros_oper");
				param.setCond(SqlConds.IN);
				param.setVo("(select id_pros_oper from vw_clientes_prospecto where Materno like '%" + bean.getTxtMaterno().trim() +"%')");
				filter.addOptional(param);			
			}
			Long idEdo = Parser.mkLong(bean.getCboEstado());
			if(idEdo != null && idEdo > 0)
			{
				SqlBean param = new SqlBean();
				param.setName("vpd.id_domicilio");
				param.setCond(SqlConds.IN);
				param.setVo("(select id_domicilio from domicilios where cve_estado=" + idEdo + ")");
				filter.addOptional(param); //find.getVwProspectosDomicilio().getId().getDomicilios().setCatEstados((new CatEstadosExtDAO()).findById());
			}
			if(Parser.isCad(bean.getTxtCP()))
			{
				SqlBean param = new SqlBean();
				param.setName("vpd.id_domicilio");
				param.setCond(SqlConds.IN);
				param.setVo("(select id_domicilio from domicilios where cp like '%" + bean.getTxtCP().trim() + "%')");
				filter.addOptional(param);	
			}
			Integer nimpa = Parser.mkInteger(bean.getIntImpagados());
			if(nimpa != null && nimpa > 0)
			{
				SqlBean param = new SqlBean();
				param.setName("o.id_oper");
				param.setCond(SqlConds.IN);
				param.setVo("( select ID_OPER from SALDOS_IMPAGADOS where recibos_impagados = " + nimpa + ")");
				filter.addOptional(param);
			}
			if(bean.isReasign())
			{
				SqlBean param = new SqlBean();
				param.setName("nvl(i.SALDOS_IMPAGADOS,0)");
				param.setCond(SqlConds.GE);
				param.setVo("0");
				filter.addOptional(param);
			}
		}
		
		//return params;
	}

	public PagerBean searchRpt(Object vo, Cartera carte) {
		return rptCarte((CobranzaForm) vo, carte);
	}

	private CarteraDBBean mkBeanDB(Long idOper) throws FinanMadridException {
		try {
			if (idOper == null)
				return null;
			CarteraDBBean carte = new CarteraDBBean();
			carte.setOper((Operaciones) findById(idOper, Operaciones.class));
			carte.setDetalleCartera((DetalleCartera) getSiafaDAO().findUniqueByProperties(DetalleCartera.class,
				" id.operaciones.idOper = ? and id.fmatfTHistoricoCartera.activa = ? ", 
				idOper, 
				AperturaConstantes.ACTIVO));
			String cond= "detalleCartera.id.operaciones.idOper = "+idOper+" and detalleCartera.id.fmatfTHistoricoCartera.activa = 'S' ";
			List<RelDetalleCartera> lrdc = (List<RelDetalleCartera>)getSiafaDAO().findByWhere(cond, RelDetalleCartera.class);
			for(RelDetalleCartera rdc : lrdc)
			{
				carte.setRelDetalleCartera(rdc);
			}
			return carte;			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al obtener cartera bean");
		}
	}
	/**
	 * 
	 * @param carte
	 */
	private void saveDB(CarteraDBBean carte) 
	{
		guardar(carte.getDetalleCartera());
		if (carte.getRelDetalleCartera() != null) 
		{
			guardar(carte.getRelDetalleCartera());
		}
	}
	/**
	 * 
	 * @param idOper
	 * @param idCarte
	 * @param idEmp
	 * @param idCobra
	 * @throws FinanMadridException
	 */
	private void asignaOper(Long idOper, Short idCarte, Integer idEmp, Integer idCobra) throws FinanMadridException {
		CarteraDBBean carte = mkBeanDB(idOper);
		if (carte == null || carte.getOper() == null || carte.getDetalleCartera() == null) {
			throw new FinanMadridException("Sin Datos");
		}
		carte.getDetalleCartera().setCartera(idCarte != null ? (Cartera) findById(idCarte, Cartera.class) : null);
		if (idEmp != null || idCobra != null) {
			carte.setEmpresa(idEmp != null ? (EmpresasCartera) findById(idEmp, EmpresasCartera.class) : null);
			if (carte.getRelDetalleCartera() == null) {
				carte.setRelDetalleCartera(new RelDetalleCartera());
				carte.getRelDetalleCartera().setDetalleCartera(carte.getDetalleCartera());
				carte.getRelDetalleCartera().setIdRelDetalleCartera(getMaxID(RelDetalleCartera.class, "idRelDetalleCartera"));
			}
			if (carte.getEmpresa() != null) {
				carte.getRelDetalleCartera().setEmpresasCartera(carte.getEmpresa());
				carte.getRelDetalleCartera().setCobradores(idCobra != null ? (Cobradores) findById(idCobra, Cobradores.class) : null);
			}
		}
		saveDB(carte);
	}
	/**
	 * 
	 */
	public boolean manualAsigna(String contrato, Integer idEmpresa, Integer idCobrador) throws FinanMadridException
	{
		if (!Parser.isCad(contrato))
			return false;
		Operaciones oper = (Operaciones) findUniqueByProperty("numeroContrato", contrato, Operaciones.class); //odao.findLContra(bean.getTxtContrato().trim());
		try 
		{
			asignaOper(oper.getIdOper(), null, idEmpresa, idCobrador);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "asignaLote");
		}
		return true;
	}
	/**
	 * 
	 * @param dend
	 * @return
	 * @throws FinanMadridException
	 */
	private FmatfTHistoricoCartera initCarteras(Date dend) throws FinanMadridException {
		FmatfTHistoricoCartera hcini = new FmatfTHistoricoCartera();
		hcini.setFechaEntrada(new Date());
		hcini.setFechaSalida(dend);
		hcini.setActiva(AperturaConstantes.ACTIVO);
		hcini.setIdCobranza(getMaxID(FmatfTHistoricoCartera.class, "idCobranza"));
		guardar(hcini);
		return hcini;
	}

	private void closeCarteras() {
		// List<DetalleCartera> carteras = dcdao.noAgain();
		List<FmatfTHistoricoCartera> hcends = (List<FmatfTHistoricoCartera>) findByProperty("activa", "S", FmatfTHistoricoCartera.class);
		for (FmatfTHistoricoCartera hcend : hcends) {
			hcend.setFechaSalida(new Date());
			hcend.setActiva("N");
			guardar(hcend);
		}
	}

	public List<CarteraBean> autoPend() throws FinanMadridException
	{
		try 
		{
			HashMap<Short, List<CarteraBean>> cartes = new HashMap<Short, List<CarteraBean>>();
			HashMap<TipoCartera, List<Cartera>> tcartes = null;
			SqlFilterProperties filter = new SqlFilterProperties(SaldosImpagados.class, SourceSqlParameters.cobranzaRDAO, "pendCollect");
			List<SaldosImpagados> sis = (List<SaldosImpagados>) getFilterService().findBySqlFilter(filter);
			if(!sis.isEmpty())
			{
				tcartes = mkTpCartes();
			}
			for (SaldosImpagados si : sis)
			{
				Domicilios domicilio = null;
				List<AccesorioBean> access = 
					accesorioManejador.findBy(Rol.TITULAR, TipoAccesorio.DOMICILIO, si.getOperaciones().getProspectoOperaciones().getIdProsOper(), SiafaConstantes.ACTIVO);
				for(AccesorioBean acc : access )
				{
					domicilio = acc.getDomicilio();
					break;
				}
				cataloger(si,domicilio, tcartes, cartes);
			}
			List<CarteraBean> allCartes = new ArrayList<CarteraBean>();
			for(List<CarteraBean> lst : cartes.values())
			{
				for(CarteraBean vo : lst)
				{
					vo.setCobra(new Cobradores());
					vo.setEmpresa(new EmpresasCartera());
					vo.setClient((VwClientesProspecto)findById(vo.getOper().getProspectoOperaciones().getIdProsOper(), VwClientesProspecto.class));
					allCartes.add(vo);	
				}
				
			}
			return allCartes;
		} catch (Exception e) {
			throw new FinanMadridException(e, "msg.errSaveData");
		}

	}
	private void commonAsigna(FmatfTHistoricoCartera icart/*, TipoRepartoCartera tp*/) throws FinanMadridException {
		HashMap<Short, List<CarteraBean>> cartes = new HashMap<Short, List<CarteraBean>>();
		SqlFilterProperties vpdFilter = new SqlFilterProperties(SqlSaldosDomicilios.class, SourceSqlParameters.cobranzaRDAO, "saldosDomicilio"/*tp.getTipo()*/);
		List<SqlSaldosDomicilios> impas = (List<SqlSaldosDomicilios>) getFilterService().findBySqlFilter(vpdFilter);
		HashMap<TipoCartera, List<Cartera>> tcartes = mkTpCartes();
		for (SqlSaldosDomicilios impa : impas) {
			cataloger(impa.getSaldosImpagados(), impa.getDomicilios(), tcartes, cartes);
		}
		ZonarBean zonar = mkRootZonar();
		mkCartera(cartes, icart, zonar);
	}

	public void guardarAsignaPend(List<CarteraBean> lstPend)throws FinanMadridException
	{
		FmatfTHistoricoCartera hc = (FmatfTHistoricoCartera) findUniqueByProperty("activa", AperturaConstantes.ACTIVO, FmatfTHistoricoCartera.class);
		for (CarteraBean vo : lstPend) 
		{
			try 
			{
				if(vo.getCartera().getIdCartera() == null)
					continue;
				if(vo.getEmpresa().getIdEmpresaCartera() == null)
					continue;
				if(vo.getEmpresa().getCobradoreses() == null)
					continue;
				vo.setImpa((SaldosImpagados) findById(vo.getImpa().getIdOper(), SaldosImpagados.class));
				vo.setCartera((Cartera)findById(vo.getCartera().getIdCartera(), Cartera.class));
				CarteraDBBean bean = new CarteraDBBean();
				bean.setDetalleCartera(fitCarteraOper(vo, hc));
				bean.setRelDetalleCartera(new RelDetalleCartera());
				bean.getRelDetalleCartera().setDetalleCartera(bean.getDetalleCartera());
				bean.getRelDetalleCartera().setFmatfTCatCobranza((FmatfTCatCobranza) findById((short)1, FmatfTCatCobranza.class));
				bean.getRelDetalleCartera().setEmpresasCartera((EmpresasCartera)findById(vo.getEmpresa().getIdEmpresaCartera(), EmpresasCartera.class));
				bean.getRelDetalleCartera().setCobradores((Cobradores)findById(vo.getCobra().getIdCobrador(), Cobradores.class));
				bean.getRelDetalleCartera().setIdRelDetalleCartera(getMaxID(RelDetalleCartera.class, "idRelDetalleCartera"));
				saveDB(bean);
			} catch (Exception e) {
				throw new FinanMadridException(e, "error.general", "asignaPend");				
			}			
		}
	}
	public void guardarAsignaLote(CobranzaForm bean) throws FinanMadridException// "msg.errSaveData"
	{
		if (bean.getLstCobranza() == null)
			return;
		for (VwConsultaCobranza cobra : bean.getLstCobranza()) 
		{
			try 
			{
				Short ic = Parser.mkShort(cobra.getCartera());
				if(ic == null)
					continue;
				asignaOper(
					cobra.getId().getDetalleCartera().getId().getOperaciones().getIdOper(), 
					ic, 
					Parser.mkInteger(cobra.getEmpresa()), 
					Parser.mkInteger(cobra.getCobrador()));
			} catch (Exception e) {
				bean.setLstCobranza(new ArrayList<VwConsultaCobranza>());
				throw new FinanMadridException(e, "error.general", "asignaLote");				
			}
		}
	}

	/**
	 * asignacion de cartera por saldos impagados, cierra la ultima cartera viva
	 * 
	 * @param bean
	 */
	public void ejecutarAutoAsigna(Date dend) throws FinanMadridException 
	{
		try 
		{
			closeCarteras();
			if (dend == null) 
			{
				Calendar cal = Calendar.getInstance();
				cal.add(Calendar.DAY_OF_MONTH, 30);
				dend = cal.getTime();
			}
			FmatfTHistoricoCartera icart = initCarteras(dend);
			commonAsigna(icart/*, TipoRepartoCartera.Normal*/);
		} catch (Exception e) {
			throw new FinanMadridException(e, "msg.errSaveData");
		}
	}

	private DetalleCartera fitCarteraOper(CarteraBean carte, FmatfTHistoricoCartera icart) // context cartera
	{
		DetalleCartera dc = new DetalleCartera();
		dc.setId(new DetalleCarteraId());
		dc.getId().setOperaciones(carte.getOper());
		dc.getId().setFmatfTHistoricoCartera(icart);
		dc.setMonto(carte.getMonto());
		dc.setImpagados(carte.getImpagados());
		dc.setFechaVencimiento(fechaVenceRIA(carte));
		dc.setCartera(carte.getCartera());
		return dc;
	}

	private Date fechaVenceRIA(CarteraBean carte) 
	{
		if (carte.getImpa() == null)
			return null;
		AmortizacionesId id = new AmortizacionesId();
		id.setOperaciones(carte.getOper());
		id.setNumeroRecibo(carte.getImpa().getNumReciboRia());
		return AmortizaDeco.getExige((Amortizaciones) findById(id, Amortizaciones.class));
	}

	private void relCarteEmpOpera(CarteraBean carte, HashMap<Integer, List<CarteraBean>> operasEmp) 
	{
		if (carte.getRdc().getDetalleCartera() == null || carte.getEmpresa() == null)
			return;
		carte.getRdc().setEmpresasCartera(carte.getEmpresa());
		if (carte.getEmpresa() == null || carte.getEmpresa().getIdEmpresaCartera() == null)
			return;
		if (!operasEmp.containsKey(carte.getEmpresa().getIdEmpresaCartera())) 
		{
			operasEmp.put(carte.getEmpresa().getIdEmpresaCartera(), new ArrayList<CarteraBean>());
		}
		List<CarteraBean> rdcs = operasEmp.get(carte.getEmpresa().getIdEmpresaCartera());
		rdcs.add(carte);
	}

	private void mkCartera(HashMap<Short, List<CarteraBean>> mcartes, FmatfTHistoricoCartera icart, ZonarBean zonar/*, Long seq, HashMap<Integer, List<RelDetalleCartera>> memp*/) throws FinanMadridException 
	{
		HashMap<Integer, List<CarteraBean>> operasEmp = new HashMap<Integer, List<CarteraBean>>();
		for (List<CarteraBean> cartes : mcartes.values()) 
		{
			if (cartes.isEmpty())
				continue;
			List<EmpresasCartera> emps = null;
			for (CarteraBean carte : cartes) 
			{
				carte.setRdc(new RelDetalleCartera());
				carte.getRdc().setFmatfTCatCobranza((FmatfTCatCobranza) findById((short)1, FmatfTCatCobranza.class));
				carte.getRdc().setDetalleCartera(fitCarteraOper(carte, icart));
				if (emps == null)
					emps = mkEmpresasCarte(carte.getCartera());
				if (emps.isEmpty())
					continue;
				asigna(carte, zonar);
				relCarteEmpOpera(carte, operasEmp);
			}
		}
		for (Integer key : operasEmp.keySet()) 
		{
			addCobradores(key, operasEmp.get(key));
		}
		saveDB(mcartes);
	}

	private void saveDB(HashMap<Short, List<CarteraBean>> mcartes) throws FinanMadridException 
	{
		Long seq = getMaxID(RelDetalleCartera.class, "idRelDetalleCartera");
		for (List<CarteraBean> cartes : mcartes.values()) 
		{
			for (CarteraBean carte : cartes) 
			{
				if (carte.getRdc().getIdRelDetalleCartera() == null)
					carte.getRdc().setIdRelDetalleCartera(seq++);
				guardar(carte.getRdc().getDetalleCartera().getId().getFmatfTHistoricoCartera());
				guardar(carte.getRdc().getDetalleCartera());
				guardar(carte.getRdc());
			}
		}
	}

	private void addCobradores(Integer idEmpresa, List<CarteraBean> cartes) throws FinanMadridException 
	{
		if (idEmpresa == null || cartes.isEmpty())
			return;
		List<Cobradores> cobras = findCobraActEmpSinV(idEmpresa.toString());
		if (cobras.isEmpty())
			return;
		int ic = 0;
		for (CarteraBean carte : cartes) 
		{
			carte.getRdc().setCobradores(cobras.get(ic));
			ic++;
			if (ic == cobras.size())
				ic = 0;
		}
	}

	@Override
	public List<SqlCartera> consutlarCarterasByEmpresa(final Integer idEmpresaCartera) throws FinanMadridException 
	{
		log.debug("Consultando las carteras de la empresa de cobranza " + idEmpresaCartera + "...");
		try 
		{
			CarterasEmpresaCobranzaSqlFilter hqlFilter = new CarterasEmpresaCobranzaSqlFilter(idEmpresaCartera);
			hqlFilter.setSort("c.descripcion", SortDirection.ASCENDENTE);
			return (List<SqlCartera>) getFilterService().findBySqlFilter(hqlFilter);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al consultar las carteras de la empresa de cobranza " + idEmpresaCartera);
		}
	}

	@Override
	public List<ClaveDescripcion> findZonasAsignadas(final Integer idEmpresa, final Short idCartera) throws FinanMadridException {
		log.info("Consultando las zonas de la cartera " + idCartera + "...");
		try {
			HqlFilter filter = new ZonasCDHqlFilter(idEmpresa, idCartera);
			return (List<ClaveDescripcion>) getFilterService().findByHqlFilter(filter);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al consultar las zonas de la cartera " + idCartera);
		}
	}

	@Override
	public List<ClaveDescripcion> findSubzonas(final boolean incluye, final Long idZona, final Long... cveCiudades) throws FinanMadridException {
		try {
			CriteriaFilter filter = new CatCiudadesCDCriteriaFilter(idZona, incluye, cveCiudades);
			return (List<ClaveDescripcion>) getFilterService().findByCriteriaFilter(filter);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al consultar las zonas de la cartera " + idZona);
		}
	}

	@Override
	public List<ClaveDescripcion> findSubzonasAsignadas(final boolean incluye, final Integer idEmpresa, final Short idCartera, final Long idZona, final Long... cveCiudades) throws FinanMadridException {
		log.info("Consultando las subzonas de la cartera " + idCartera + "...");
		try {
			HqlFilter filter = new SubzonasCDHqlFilter(idEmpresa, idCartera, idZona, incluye, cveCiudades);
			return (List<ClaveDescripcion>) getFilterService().findByHqlFilter(filter);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al consultar las zonas de la cartera " + idCartera);
		}
	}

	@Override
	public String getTipoCartera(final short idCartera) throws FinanMadridException {
		try {
			String tipoCartera = "";
			Cartera cartera = (Cartera) findById(idCartera, Cartera.class);
			if (cartera != null) {
				tipoCartera = cartera.getCatCartera().getDescripcion();
			}
			return tipoCartera;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al consultar las zonas de la cartera " + idCartera);
		}
	}

	private void zonar(ZonarBean zn) //zonas por empresa (edos)
	{
		List<EmpresaCarteraZona> empsZona = (List<EmpresaCarteraZona>) findByProperty("id.empresasCartera", zn.getVo(),EmpresaCarteraZona.class);//eczdao.findByProperty("id.empresasCartera", zn.getVo());
		if(empsZona == null || empsZona.isEmpty())
		{
			zn.setVos(null);
			zn.setAsgPos(0L);//marca hoja
			return;
		}
		zn.setVos(new HashMap<Long, ZonarBean>());//sig arbol
		for(EmpresaCarteraZona empZona : empsZona)
		{	
			if(empZona == null || empZona.getId()== null || empZona.getId().getCatEstados()== null)
				continue;
			ZonarBean zona = new ZonarBean();
			zona.setLevel(ZonarBean.ZONA);
			zona.setVo(empZona);
			zona.setAsgPos(null);
			zona.setVos(null);
			subzonar(zona);
			zn.getVos().put(empZona.getId().getCatEstados().getCveEstado(), zona);
		}
	}
	/**
	 * 
	 * @param zn
	 */
	private void subzonar(ZonarBean zn) //subzonas por empresa (cds)
	{
		List<EmpresaCarteraSubzona> empsSubzona = null;
		try{
			empsSubzona = //(List<EmpresaCarteraSubzona>) findByProperty("id.empresaCarteraZona.id",((EmpresaCarteraZona)zn.getVo()).getId(),EmpresaCarteraSubzona.class); 
				ecszdao.findByProperty("id.empresaCarteraZona", zn.getVo());
		}catch(Exception e){
			empsSubzona = null;//Logger.log(Logger.ERROR, CobranzaManejador.class.getName() + " Error:subzonar " + e.getMessage());
		}
		if(empsSubzona == null || empsSubzona.isEmpty())
		{
			zn.setVos(null);
			zn.setAsgPos(0L);//marca hoja
			return;
		}
		zn.setVos(new HashMap<Long, ZonarBean>());//sig arbol
		for(EmpresaCarteraSubzona empSubzona : empsSubzona)
		{	
			if(empSubzona == null || empSubzona.getId() == null ||  empSubzona.getId().getCatCiudades() == null || 
				empSubzona.getId().getCatCiudades().getCveCiudad() == null)
				continue;
			ZonarBean zona = new ZonarBean();
			zona.setLevel(ZonarBean.SUBZONA);
			zona.setVo(empSubzona);
			zona.setAsgPos(0L);//marca hoja fin descendencia
			zona.setVos(null);
			zn.getVos().put(empSubzona.getId().getCatCiudades().getCveCiudad(), zona);
		}
	}
	
	/**
	 * genera el arbol zonificacion (tree zones)
	 */
	public ZonarBean mkRootZonar() throws FinanMadridException
	{
		ZonarBean zn = new ZonarBean();
		zn.setLevel(ZonarBean.ROOT);
		zn.setAsgPos(null);
		zn.setVo(null);
		zn.setVos(mkTCarte());
		return zn;
	}
	/**
	 * 
	 * @param zn
	 */
	private void mkEmpCarte(ZonarBean zn) //empresas por cartera
	{
		List<RelCarteraEmpresa> rces = (List<RelCarteraEmpresa>) findByProperty("id.cartera", zn.getVo(),RelCarteraEmpresa.class);//rcedao.findByProperty("id.cartera", zn.getVo());
		
		if(rces == null || rces.isEmpty())
		{
			zn.setVos(null);
			zn.setAsgPos(0L);
			return;
		}
		zn.setVos(new HashMap<Long, ZonarBean>());
		for(RelCarteraEmpresa rce : rces)
		{
			if(rce == null || rce.getId() == null || rce.getId().getEmpresasCartera()==null)
				continue;
			ZonarBean emp = new ZonarBean();
			emp.setLevel(ZonarBean.EMPRESA);
			emp.setVo(rce.getId().getEmpresasCartera());
			emp.setAsgPos(null);
			emp.setVos(null);
			zonar(emp);
			zn.getVos().put(rce.getId().getEmpresasCartera().getIdEmpresaCartera().longValue(), emp);
		}
	}
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	private HashMap<Long, ZonarBean> mkTCarte() throws FinanMadridException//carteras
	{
		HashMap<Long, ZonarBean> carteras = new HashMap<Long, ZonarBean>();
		List<Cartera> cartes = (List<Cartera>) getCatalogosService().findCatalog(Cartera.class);//cdao.findAll();
		for(Cartera carte : cartes)
		{
			ZonarBean zn = new ZonarBean();
			zn.setLevel(ZonarBean.CARTERA);
			zn.setVo(carte);
			zn.setAsgPos(null);
			mkEmpCarte(zn);
			carteras.put(carte.getIdCartera().longValue(), zn);
		}
		return carteras;
	}
	/**
	 * 
	 */
	@Override
	public List<Cartera> consultarCatalogoCarteras(final Long tipoCartera,final String descripcion) throws FinanMadridException 
	{
		try 
		{
			List<Cartera> carterasList = new ArrayList<Cartera>();
			CriteriaFilter criteriaFilter = new CarterasCobranzaCriteriaFilter(tipoCartera,descripcion);
			criteriaFilter.setSort("descripcion", SortDirection.ASCENDENTE);
			carterasList = (List<Cartera>)getFilterService().findByCriteriaFilter(criteriaFilter);
			return carterasList;
		} catch (Exception e) {
			throw new FinanMadridException(e,"cobranza.catCarteras.err.consultar");
		}
	}

	@Override
	public void eliminarCartera(Cartera cartera) throws ValidationException, FinanMadridException {
		try {
			cartera = (Cartera) findById(cartera.getIdCartera(), Cartera.class);
			if (cartera.getDetalleCarteras() != null && !cartera.getDetalleCarteras().isEmpty()){
				throw new ValidationException("cobranza.catCarteras.val.eliminar");
			}
			eliminar(cartera);
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"cobranza.catCarteras.err.eliminar");
		}
	}

	@Override
	public void eliminarCartera(Short idCartera) throws ValidationException, FinanMadridException {
		try {
			Cartera cartera = (Cartera) findById(idCartera, Cartera.class);
			if (cartera.getDetalleCarteras() != null && !cartera.getDetalleCarteras().isEmpty()){
				throw new ValidationException("cobranza.catCarteras.val.eliminar");
			}
			eliminar(cartera);
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"cobranza.catCarteras.err.eliminar");
		}
	}

	@Override
	public void guardarCartera(Cartera cartera) throws ValidationException, FinanMadridException {
		try {			
			if (cartera.getIdCartera() != null){
				Cartera aux = cartera;
				cartera = (Cartera) findById(aux.getIdCartera(), Cartera.class);
				cartera.setDescripcion(aux.getDescripcion());
				cartera.setParametro(aux.getParametro());
				cartera.setCatCartera((FmatfTCatCartera) findById(aux.getCatCartera().getIdTipoCartera(), FmatfTCatCartera.class));
			}
			guardar(cartera);
		} catch (Exception e) {
			throw new FinanMadridException(e,"cobranza.catCarteras.err.guardar");
		}
	}

	@Override
	public boolean validarSiHayOperacionesEnCarteras(final Short idCartera) throws FinanMadridException {
		try {
			Cartera cartera = (Cartera) findById(idCartera, Cartera.class);
				return !cartera.getDetalleCarteras().isEmpty();
		} catch (Exception e) {
			throw new FinanMadridException(e,"cobranza.catCarteras.err.guardar");
		}
	}

	public AdminUsrService getAdminUsrManejador() {
		return adminUsrManejador;
	}

	public void setAdminUsrManejador(AdminUsrService adminUsrManejador) {
		this.adminUsrManejador = adminUsrManejador;
	}
	public enum CollectTrack{INIT,END}
	public Date getLastCollect(CollectTrack ct)
	{
		for(FmatfTHistoricoCartera hc : (List<FmatfTHistoricoCartera>)findByProperty("activa", "S", FmatfTHistoricoCartera.class))
		{
			switch(ct)
			{
				case INIT:
					return hc.getFechaEntrada();
				case END:
					return hc.getFechaSalida();
			}
		}
		return null;
	}
	
	
	public String getFechaFin() throws FinanMadridException
	{
		String cond= "activa = 'S' ";
		List<FmatfTHistoricoCartera> fmatfTHistoricoCartera = (List<FmatfTHistoricoCartera>)findByWhere(cond, FmatfTHistoricoCartera.class);
		for(FmatfTHistoricoCartera hc : fmatfTHistoricoCartera)
		{
			return Parser.shDate(hc.getFechaSalida());
		}
		return "";
	}
	
	public String getUpFechaIni() throws FinanMadridException
	{
		String cond= "activa = 'S' ";
		List<FmatfTHistoricoCartera> fmatfTHistoricoCartera = (List<FmatfTHistoricoCartera>)findByWhere(cond, FmatfTHistoricoCartera.class);
		for(FmatfTHistoricoCartera hc : fmatfTHistoricoCartera)
		{
			return Parser.shDate(hc.getFechaEntrada());
		}
		return "";
	}
	
	String dia,mes,anio;
	public String getDateServidor(){
		Calendar c = Calendar.getInstance();

		if (c.get(Calendar.DATE) < 10) 
		{
		dia = Integer.toString(c.get(Calendar.DATE));
		dia = "0" + dia;
		}
		else{
		dia = Integer.toString(c.get(Calendar.DATE));
		}
	    if (c.get(Calendar.MONTH) < 10) 
	    {
		mes = Integer.toString(c.get(Calendar.MONTH)+1);
    	mes = "0" + mes; 
	    }
	    else{
	    	mes = Integer.toString(c.get(Calendar.MONTH)+1);
	    }
		String today = dia + "/" + mes + "/" + Integer.toString(c.get(Calendar.YEAR));

		return today;
	}
	public AccesorioService getAccesorioManejador() {
		return accesorioManejador;
	}
	public void setAccesorioManejador(AccesorioService accesorioManejador) {
		this.accesorioManejador = accesorioManejador;
	}

	public void setFacultadesManejador(FacultadesService facultadesManejador) {
		this.facultadesManejador = facultadesManejador;
	}


//	public void setFilterService(FilterService filterService) {
//		this.filterService = filterService;
//	}

	

}