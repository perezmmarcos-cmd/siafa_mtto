package finanmadrid.dominio.solicitud;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.solicitud.DatosCancelacionBean;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.solicitud.SolicitudesPorCancelarSqlFilter;
import finanmadrid.persistencia.filters.solicitud.SolicitudesPorCancelarSqlFilter.Operaciones;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTBitacoraExpediente;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlSolicitudACancelar;
import finanmadrid.persistencia.servicios.FilterService;

public class CancelacionSolicitudesManejador extends SiafaManejador implements CancelacionSolicitudesService{
	private static Log log = LogFactory.getLog(CancelacionSolicitudesManejador.class);
	private FilterService filterService;

	@SuppressWarnings("unchecked")
	public List <DatosCancelacionBean> consultaSolicitudes() throws FinanMadridException{
		
		CatParametros catParametrosDiasImpreso = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.DIAS_CANCELACION_IMPRESOS);
		CatParametros catParametrosMesesAprobado = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.MESES_CANCELACION_APROBADAS);
		CatParametros catParametrosMesesParcial = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.MESES_CANCELACION_PARCIALES);
		CatParametros catParametrosCancelaImpresos = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_CANCELAR_MASIVO_IMPRESOS);

		SolicitudesPorCancelarSqlFilter sqlFilter = new SolicitudesPorCancelarSqlFilter(""
				,catParametrosDiasImpreso.getValor(),catParametrosMesesAprobado.getValor(),catParametrosMesesParcial.getValor(),catParametrosCancelaImpresos.getValor());
		
		ArrayList<DatosCancelacionBean> listaSolicitudes = new ArrayList<DatosCancelacionBean>();
		try {
			
			sqlFilter.setAccion(Operaciones.CONSULTA);
			List<SqlSolicitudACancelar> lista = (List<SqlSolicitudACancelar>) filterService.findBySqlFilter(sqlFilter);
			int i= 0;
			for(SqlSolicitudACancelar elemento: lista){
				DatosCancelacionBean dato= new DatosCancelacionBean();
				SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy"); 
				dato.setFechaEntrada( sdf.format(elemento.getFechaEntrada()));
				dato.setIdProsOper(elemento.getIdProsOper());
				dato.setNombreCliente(
						elemento.getNombre()+
						( elemento.getPaterno() != null ? " " + elemento.getPaterno()+ " " :"") +
						(elemento.getMaterno() != null ? elemento.getMaterno() :"") 
						);
				dato.setNombreOficina(elemento.getNombreOficina());
				dato.setStatus(elemento.getDescripcion());
				dato.setMonto(elemento.getMonto());
				dato.setSeleccionada(true);
				dato.setCancela(elemento.getIdProsOper().toString());
				dato.setRegistroPar(i % 2 == 0 ? "2" : "1");
				dato.setCveStatus(elemento.getCveStatus());
				listaSolicitudes.add(dato);
				i++;
			}
		} catch (Exception e) {
			log.error(e.toString());
			throw new FinanMadridException();
		}
		return listaSolicitudes;		
	}
	
	public void cancelaSolicitudes(String solicitudesActualizar) throws FinanMadridException{
		
		CatParametros catParametrosDiasImpreso = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.DIAS_CANCELACION_IMPRESOS);
		CatParametros catParametrosMesesAprobado = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.MESES_CANCELACION_APROBADAS);
		CatParametros catParametrosMesesParcial = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.MESES_CANCELACION_PARCIALES);
		CatParametros catParametrosCancelaImpresos = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_CANCELAR_MASIVO_IMPRESOS);
		
		SolicitudesPorCancelarSqlFilter sqlFilter = new SolicitudesPorCancelarSqlFilter(solicitudesActualizar
				,catParametrosDiasImpreso.getValor(),catParametrosMesesAprobado.getValor(),catParametrosMesesParcial.getValor(),catParametrosCancelaImpresos.getValor());
		try {
			sqlFilter.setAccion(Operaciones.ACTUALIZA);
			filterService.executeBySqlFilter(sqlFilter);
		} catch (Exception e) {
			log.error(e.toString());
			throw new FinanMadridException();
		}
	}
	
	
	public void guardarBitacoraExpedientes(Long idUsuario, List <DatosCancelacionBean> lista) throws FinanMadridException{
		try {
			for (DatosCancelacionBean datosCancelacionBean : lista) {
				FmatfTBitacoraExpediente fmatfTBitacoraExpediente = new FmatfTBitacoraExpediente();
				fmatfTBitacoraExpediente.setCatUsuarios(new CatUsuarios());
				fmatfTBitacoraExpediente.getCatUsuarios().setIdUsuario(idUsuario);
				fmatfTBitacoraExpediente.setEstatus("N");
				fmatfTBitacoraExpediente.setFechaActualizacionProceso(null);
				fmatfTBitacoraExpediente.setFechaActualizacionUsuario(new Date());
				fmatfTBitacoraExpediente.setProspectoOperaciones(new ProspectoOperaciones());
				fmatfTBitacoraExpediente.getProspectoOperaciones().setIdProsOper(datosCancelacionBean.getIdProsOper());
				insertar(fmatfTBitacoraExpediente);
			}
			
		} catch (Exception e) {
			log.error(e.toString());
			throw new FinanMadridException();
		}
	}
	
	public String consultarAutomaticoCancelacionesActivo() throws FinanMadridException{
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CANCELACIONES_MASIVAS_AUTOMATICAS);
			return catParametros.getValor();
		} catch (Exception e) {
			log.error(e.toString());
			throw new FinanMadridException();
		}
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}


}
