package finanmadrid.dominio.procesos.estadoCuenta;

import java.io.PrintWriter;
import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;

import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.constantes.SiafaConstantes.PropietarioEdoCuenta;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.cat.BatchCalculoCatService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.procesos.estadoCuenta.EstadosDeCuentaSqlFilter;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.SqlEstadoCuenta;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.util.FechaUtil;
import hildebrando.framework.util.Fechas;

/**
 * 
 * 
 */
@SuppressWarnings("unchecked")
public class EstadoCuentaManejador extends SiafaManejador implements EstadoCuentaService {

	private static Log log = LogFactory.getLog(EstadoCuentaManejador.class);

	private FilterService filterService;
	private BatchCalculoCatService batchCalculoCatManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.estadoCuenta.EstadoCuentaService#conteoEstadosDeCuentaTxt()
	 */
	@Override
	public int conteoEstadosDeCuentaTxt(PropietarioEdoCuenta propietario) throws FinanMadridException {
		log.debug("Inicia ejecucion del conteo de Estados de Cuenta");
		try {
			
			Long periodo = null;
			periodo = getMaxID(CatPeriodosContables.class, "idPeriodo") - 1;
			
			//CatParametros catParametrosAnexo = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.ANEXO_ESTADO_CUENTA);
			//CatParametros catParametrosPropietarios = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PROPIETARIOS_ESTADO_CUENTA);
			
			//SqlFilter sqlFilter = new EstadosDeCuentaSqlFilter(propietario, periodo,catParametrosAnexo.getValor(),catParametrosPropietarios.getValor());
			SqlFilter sqlFilter = new EstadosDeCuentaSqlFilter(propietario, periodo);
			sqlFilter.setUniqueOperation(UniqueOperation.count());
			BigDecimal conteo = (BigDecimal) filterService.getUniqueResultBySqlFilter(sqlFilter);
			
			if (conteo == null) {
				conteo = BigDecimal.ZERO;
			}
			
			return conteo.intValue();
		} catch (FinanMadridException fme) {
			throw fme;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al consultar layout Estados de Cuenta");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.estadoCuenta.EstadoCuentaService#consultaEstadosDeCuenta(boolean, java.lang.String)
	 */
	@Override
	public List<SqlEstadoCuenta> consultaEstadosDeCuenta(PropietarioEdoCuenta propietario, Long idPeriodo) throws FinanMadridException {
		log.debug("Consulta los estados de cuenta que se enviarán al impresor");
		try {
			CatParametros catParametrosAnexo = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.ANEXO_ESTADO_CUENTA);
			CatParametros catParametrosPropietarios = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PROPIETARIOS_ESTADO_CUENTA);

			EstadosDeCuentaSqlFilter estadosDeCuentaSqlFilter = new EstadosDeCuentaSqlFilter(propietario, idPeriodo,catParametrosAnexo.getValor(),catParametrosPropietarios.getValor());
			List<SqlEstadoCuenta> lstEstadosCuenta = (List<SqlEstadoCuenta>) filterService.findBySqlFilter(estadosDeCuentaSqlFilter);
			
			return lstEstadosCuenta;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al consultar layout Estados de Cuenta");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.estadoCuenta.EstadoCuentaService#consultaEstadosDeCuenta(java.lang.Long[])
	 */
	@Override
	public List<SqlEstadoCuenta> consultaEstadosDeCuenta(Long[] contratos) throws FinanMadridException {
		log.debug("Consulta los estados de cuenta que se enviarán al impresor");
		try {
			CatParametros catParametrosAnexo = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.ANEXO_ESTADO_CUENTA);
			CatParametros catParametrosPropietarios = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PROPIETARIOS_ESTADO_CUENTA);

			EstadosDeCuentaSqlFilter estadosDeCuentaSqlFilter = new EstadosDeCuentaSqlFilter(contratos,catParametrosAnexo.getValor(),catParametrosPropietarios.getValor());
			List<SqlEstadoCuenta> lstEstadosCuenta = (List<SqlEstadoCuenta>) filterService.findBySqlFilter(estadosDeCuentaSqlFilter);			
			return lstEstadosCuenta;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al consultar layout Estados de Cuenta");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.estadoCuenta.EstadoCuentaService#generarProcesoEstadoCuenta(java.util.List, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void generarProcesoEstadoCuenta(List<SqlEstadoCuenta> listaUno, HttpServletResponse response)throws FinanMadridException{
		try {
			response.setHeader("Content-Disposition", "attachment; filename=" + "EdoCuenta.txt");
			response.setContentType("text/plain");
			PrintWriter out = response.getWriter();

			String salida ="";
			for (SqlEstadoCuenta sqlEstadoCuenta : listaUno) {
				System.out.println("Porcessing... ");

				StringBuilder line = new StringBuilder();
				
				line.append(sqlEstadoCuenta.getHh());
				line.append(sqlEstadoCuenta.getIp());
				
				if(!sqlEstadoCuenta.getDdIva().contains("CAMPO_VACIO")){
					line.append(sqlEstadoCuenta.getDdIva());
				}
				
				if(!sqlEstadoCuenta.getDdIntMor().contains("CAMPO_VACIO")) { 
					line.append(sqlEstadoCuenta.getDdIntMor());
				}
				if(!sqlEstadoCuenta.getDdIvaInt().contains("CAMPO_VACIO")) {
					line.append(sqlEstadoCuenta.getDdIvaInt());
				}
				if(!sqlEstadoCuenta.getDdIntVen().contains("CAMPO_VACIO")) {
					line.append(sqlEstadoCuenta.getDdIntVen());
				}
				if(!sqlEstadoCuenta.getDdCapVenc().contains("CAMPO_VACIO")) {
					line.append(sqlEstadoCuenta.getDdCapVenc());
				}
				
				line.append(sqlEstadoCuenta.getFl());
				line.append(sqlEstadoCuenta.getFp());
				line.append(sqlEstadoCuenta.getTt());
				line.append(sqlEstadoCuenta.getSu());
				
				 
				final String[] fragmento = line.toString().split(":");
				//Inicia la escritura en el archivo
				salida = fragmento[0];
				for (int i = 1; i < fragmento.length; i++) {

					System.out.println(fragmento[i]);
					salida = fragmento[i];
					out.println(salida);
				}
			}
			out.close();
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("msg.error.arg", "Error al crear el archivo txt");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.estadoCuenta.EstadoCuentaService#generarArchivoEstadoCuenta(java.util.List, java.io.PrintWriter)
	 */
	@Override
	public void generarArchivoEstadoCuenta(List<SqlEstadoCuenta> listaUno, PrintWriter out) throws FinanMadridException {
		try {

			String salida ="";
			for (SqlEstadoCuenta sqlEstadoCuenta : listaUno) {
				StringBuilder line = new StringBuilder();
				
				line.append(sqlEstadoCuenta.getHh());
				line.append(sqlEstadoCuenta.getIp());
				
				if(!sqlEstadoCuenta.getDdIva().contains("CAMPO_VACIO")){
					line.append(cambiaFmtoFecha(sqlEstadoCuenta.getDdIva()));
				}
				if(!sqlEstadoCuenta.getDdIntMor().contains("CAMPO_VACIO")){ 
					line.append(cambiaFmtoFecha(sqlEstadoCuenta.getDdIntMor()));
				}
				if(!sqlEstadoCuenta.getDdIvaInt().contains("CAMPO_VACIO")){
					line.append(cambiaFmtoFecha(sqlEstadoCuenta.getDdIvaInt()));
				}
				if(!sqlEstadoCuenta.getDdIntVen().contains("CAMPO_VACIO")){
					line.append(cambiaFmtoFecha(sqlEstadoCuenta.getDdIntVen()));
				}
				if(!sqlEstadoCuenta.getDdCapVenc().contains("CAMPO_VACIO")){
					line.append(cambiaFmtoFecha(sqlEstadoCuenta.getDdCapVenc()));
				}
				if(sqlEstadoCuenta.getDdSegAuto() != null){
					line.append(sqlEstadoCuenta.getDdSegAuto());
				}
				if(sqlEstadoCuenta.getDdSegVida() != null){
					line.append(sqlEstadoCuenta.getDdSegVida());
				}
				if(!sqlEstadoCuenta.getDdComBen().contains("CAMPO_VACIO")){
					line.append(cambiaFmtoFecha(sqlEstadoCuenta.getDdComBen()));
				}
				if(!sqlEstadoCuenta.getDdIvaComBen().contains("CAMPO_VACIO")){
					line.append(cambiaFmtoFecha(sqlEstadoCuenta.getDdIvaComBen()));
				}
				
				line.append(sqlEstadoCuenta.getFl());
				line.append(sqlEstadoCuenta.getFp());
				line.append(sqlEstadoCuenta.getTt());
				line.append(sqlEstadoCuenta.getSu());
				
				 
				final String[] fragmento = line.toString().split(":");
				salida = fragmento[0];
				for (int i = 1; i < fragmento.length; i++) {

					salida = fragmento[i];
					out.println(salida);
				}
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("msg.error.arg", "Error al crear el archivo txt");
		}
	}
	
	private String cambiaFmtoFecha (String sLineaEntrada) {
		String sLineaSalida = "";
		String linea = sLineaEntrada;
		String fecha =linea.substring(6, 16);
		fecha= FechaUtil.getFechaFormateada(Fechas.datConvierteFecha(fecha,"dd/MM/yyyy"),	"dd/MMM/yyyy",new Locale("es","MX"));
		sLineaSalida = sLineaEntrada.substring(0,6) +fecha.substring(0,6).toUpperCase() +sLineaEntrada.substring(16);
		return sLineaSalida;
	}	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.estadoCuenta.EstadoCuentaService#ejecutarActualizacionLoteCAT(java.lang.Long)
	 */
	@Override
	public void aplicarActualizacionLoteCAT(Long idUsuario) throws FinanMadridException {
		log.debug("Actualizando calculo de CAT Mensual...");
		try {
			
			batchCalculoCatManejador.generarCalculoCat(idUsuario);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","al ejecutar proceso actualizacion CAT"); 
		}
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setBatchCalculoCatManejador(BatchCalculoCatService batchCalculoCatManejador) {
		this.batchCalculoCatManejador = batchCalculoCatManejador;
	}

}
