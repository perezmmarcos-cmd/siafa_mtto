package finanmadrid.dominio.contabilidad;

import hildebrando.framework.util.FechaUtil;
import hildebrando.framework.util.file.ClsILeeArchivoLF;

import java.io.FileWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.beans.procesos.conta.reporte.ContableRptBean;
import finanmadrid.comun.dominio.Str;
import finanmadrid.constantes.SiafaConstantes.ParametrosBD;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.DAO.AsientosContablesDAO;
import finanmadrid.persistencia.ext.pojo.VwCartera;
import finanmadrid.persistencia.ext.sqlQuery.SourceSqlParameters;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.SqlFilterProperties;
import finanmadrid.persistencia.filters.contabilidad.InsertCarteraXXSqlFilter;
import finanmadrid.persistencia.filters.contabilidad.InsertContablesTxtqlFilter;
import finanmadrid.persistencia.filters.procesos.cierre.DeleteAsientosCierreFilter;
import finanmadrid.persistencia.pojo.AsientosTxt;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.CatProcesos;
import finanmadrid.persistencia.pojo.SqlAsientosTxt;
import finanmadrid.persistencia.pojo.SqlCargaContable;
import finanmadrid.persistencia.servicios.FilterService;

@SuppressWarnings("unchecked")
public class AsientosTxtManejador extends SiafaManejador implements AsientosTxtService {
	private static Log log = LogFactory.getLog(AsientosTxtManejador.class);
	
	private AsientosContablesDAO asientosContablesDAO = new AsientosContablesDAO();
	private FilterService filterService;
	private ContabilidadService contabilidadManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.AsientosTxtService#generaCvs(java.util.List, java.util.List)
	 */
	@Override
	public boolean generaCvs(List<InputStream> files, List<String> listaNombre) {

		boolean seGenero = true;
		try {
			PrintWriter mobjEscritor = null;
			ClsILeeArchivoLF clas = new ClsILeeArchivoLF();
			int[] posinicial = { 0, 15, 22, 47, 65, 77, 88, 228, 252, 265, 286 };
			int[] posrango = { 8, 7, 8, 18, 1, 11, 98, 24, 14, 21, 115 };
			clas.setPosInicial(posinicial);
			clas.setRangos(posrango);

			CatParametros parametro = (CatParametros) findById(ParametrosBD.PATH_AC_TXT_RMI.getId(), CatParametros.class);
			mobjEscritor = new PrintWriter(new FileWriter(parametro.getValor(), false));
			for (int j = 0; j < files.size(); j++) {
				InputStream fileContent = files.get(j);
				InputStreamReader imnput = new InputStreamReader(fileContent);
				clas.setArchivo(imnput);
//				int numLine = 0;
				while (clas.leeLineaAplitudes()) {
					String linea = "";
					for (int i = 0; i < clas.getValores().length; i++) {
						String[] arreglo = clas.getValores();
						if (i == 6 || i == 10 || i == 11 || i == 4 || i == 5 || i == 9) {
							linea += "\"" + arreglo[i].trim() + "\"";
						} else {
							if (i == 3) {
								Double var1 = new Double(arreglo[i].trim()) / 1000;
								linea += var1;
							} else {
								linea += arreglo[i].trim();
							}
						}
						if (i != (clas.getValores().length - 1)) {
							linea += ",";
						}
					}
					linea += ",\"" + listaNombre.get(j) + "\"";
					mobjEscritor.println(linea);
//					numLine++;
				}
			}
			mobjEscritor.close();
		} catch (Exception e) {
			e.printStackTrace();
			seGenero = false;
		}
		return seGenero;
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.AsientosTxtService#findCargaPerido()
	 */
	@Override
	public List<SqlCargaContable> findCargaPerido() throws FinanMadridException {
		
		SqlFilterProperties filter = new SqlFilterProperties(SqlCargaContable.class, SourceSqlParameters.sqlCierreCargaRDAO, "cargaConta");
		List<CatPeriodosContables> periodos = (List<CatPeriodosContables>) findByProperty("abierto", "S", CatPeriodosContables.class);
		for (CatPeriodosContables periodo : periodos) {
			filter.addRequiredParameter("periodo", periodo.getPeriodoTxt());
		}
		filter.setSort("at.nombre_archivo", SortDirection.ASCENDENTE);
		return (List<SqlCargaContable>) filterService.findBySqlFilter(filter);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see finanmadrid.dominio.procesos.cierre.AsientosContablesCierre#chLsts()
	 */
	@Override
	public List<SqlAsientosTxt> chLsts() {
		return asientosContablesDAO.getTableCierre();
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.AsientosTxtService#getPeriodoActual()
	 */
	@Override
	public String getPeriodoActual() {
		return asientosContablesDAO.getPeriodoActual();
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.AsientosTxtService#guardarAsientosEnTxt(java.util.List, finanmadrid.persistencia.pojo.CatProcesos, java.lang.String)
	 */
	@Override
	public void guardarAsientosEnTxt(ContableRptBean contableRptBean, Long[] cveCartera, Long tipoPersona, Long tipoCartera, String usuario) throws FinanMadridException,ValidationException {
		log.info(usuario+": Guardando asientos contables como TXT");		
		try {			
			RegistroTiempos tiempo = new RegistroTiempos("CONTABILIDAD_TXT","GUARDAR");
			
			CatPeriodosContables periodoActivo = (CatPeriodosContables) contabilidadManejador.findActivePeriod();
			if (!periodoActivo.getIdPeriodo().equals(contableRptBean.getLayout().getIdPeriodo())){
				throw new ValidationException("error.validacion","Se debe elegir un periodo contable activo");
			}

			CatProcesos proceso = (CatProcesos) findUniqueByProperties(CatProcesos.class, "idProceso = ? ",contableRptBean.getLayout().getIdProceso());
			
			String nombreArchivo = generarNombreArchivo(periodoActivo.getPeriodo(),proceso, cveCartera);
			InsertContablesTxtqlFilter insertContables = new InsertContablesTxtqlFilter(nombreArchivo,contableRptBean.getLayout().getNumCtoCompleto(), cveCartera, contableRptBean.getLayout().getIdPeriodo(), contableRptBean.getRinit(), contableRptBean.getRend(), contableRptBean.getLayout().getIdProceso(), contableRptBean.getLayout().getIdBanco(), contableRptBean.getLayout().getIdTransaccion(), contableRptBean.getLayout().getIdTipoCobro(),tipoPersona,tipoCartera);
			filterService.executeBySqlFilter(insertContables);
			tiempo.imprimir();
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al guardar asientos contables como TXT");
		}
	}
	
	/*
	 * 
	 */
	@Override
	public void eliminarContablesTxt(final Long periodo, final String nombreArchivo) throws FinanMadridException {
		log.debug("Eliminando contables formato TXT...");		
		try {
			AsientosTxt asientosTxt = new AsientosTxt(periodo, nombreArchivo);
			DeleteAsientosCierreFilter delete = new DeleteAsientosCierreFilter(asientosTxt.getPeriodo(), asientosTxt.getNombreArchivo());
			filterService.executeBySqlFilter(delete);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Al eliminar asientos contables");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.AsientosTxtService#actualizarCarteraXX()
	 */
	@Override
	public void actualizarCarteraXX() throws FinanMadridException {
		log.debug("Actualizando informacion de Cartera XX...");
		try {
			eliminar(VwCartera.class,"1=1");
			
			SqlFilter sqlFilter = new InsertCarteraXXSqlFilter();
			filterService.executeBySqlFilter(sqlFilter);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Al actualizar información de cartera XX");
		}
	}
	
	private String generarNombreArchivo(String periodo, CatProcesos proceso, Long[] cvesCartera) {
		StringBuilder nombreArchivo = new StringBuilder(); 
		nombreArchivo.append("C");
		if (cvesCartera != null && cvesCartera.length > 0){
			
			if (cvesCartera.length > 1){
				
				
				String fmm = null;
				String ci = null;
				String mtva = null;
				for (Long cveCartera : cvesCartera) {
					Propietario propietario = Propietario.getById(cveCartera);
					switch (propietario) {
					case FINANMADRID:
						fmm = propietario.getAbreviatura();
						break;
					case CIBANCO:
						ci = propietario.getAbreviatura();
						break;
					case MULTIVA:
						mtva = propietario.getAbreviatura();
						break;
					default:
						break;
					}
				}
				if (!Str.esVacio(fmm)){
					nombreArchivo.append("_"+fmm);
				}
				if (!Str.esVacio(ci)){
					nombreArchivo.append("_"+ci);
				}
				if (!Str.esVacio(mtva)){
					nombreArchivo.append("_"+mtva);
				}
			} else {
				Propietario tipoCartera = Propietario.getById(cvesCartera[0]);
				nombreArchivo.append("_"+tipoCartera.getAbreviatura());
			}
			
		}
		nombreArchivo.append("_"+proceso.getNomArchivo());
		nombreArchivo.append("_"+periodo);
		nombreArchivo.append("_"+FechaUtil.formateaFechas(new Date(),"yyyyMMddHHmm"));
		nombreArchivo.append(".txt");
		return nombreArchivo.toString();
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setAsientosContablesDAO(AsientosContablesDAO asientosContablesDAO) {
		this.asientosContablesDAO = asientosContablesDAO;
	}

	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}
	
}
