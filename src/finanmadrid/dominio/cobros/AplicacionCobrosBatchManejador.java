package finanmadrid.dominio.cobros;

import java.io.PrintWriter;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.CobrosConstantes;
import finanmadrid.constantes.CobrosConstantes.TipoPantallaCobros;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.ParametrosBD;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.cobros.CobrosPorAplicarCriteriaFilter;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.FmatFtCatPantallaCobros;
import finanmadrid.persistencia.pojo.FmatFtRegistroMensajesCobros;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * Objeto para la aplicacion de cobros recibidos
 * 
 * @author jbaldera
 * @version 1
 *
 * @author amarroquin 
 * @version 20141024 - Reingeniería
 *
 */
@SuppressWarnings("unchecked")
public class AplicacionCobrosBatchManejador extends SiafaManejador implements AplicacionCobrosBatchService {
	private static Log log = LogFactory.getLog(AplicacionCobrosBatchManejador.class);

	
	private ContabilidadService contabilidadManejador;
	private FilterService filterService;
	private AplicacionCobrosDetalleService aplicacionCobrosManejador; 
	
	/**
	 * @param usr - usuario que dispara el proceso
	 */
	@Override
	public void aplicarCobrosEnLote(CatUsuarios usr, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		log.info(usr.getUsuario() + ": Ejecutando aplicacion de cobros por lote...");
		RegistroTiempos tiempo = new RegistroTiempos("APLICACION_DE_COBROS", "APLICAR_LOTE");

		try {

			Contabilidad contabilidad = contabilidadManejador.guardarContabilidad(usr.getIdUsuario());
			CatParametros parametroTipoCobro = (CatParametros) findById(ParametrosBD.PAY_TP_APLICA.getId(), CatParametros.class);
			
			CriteriaFilter filter = new CobrosPorAplicarCriteriaFilter(StringUtils.splitStringToLongList(parametroTipoCobro.getValor(), ","));
			filter.setSort("c.fechaCobro", SortDirection.ASCENDENTE);
			List<DetCobros> cobrosPendientesList = (List<DetCobros>) filterService.findByCriteriaFilter(filter);

			long totalCobros = cobrosPendientesList.size();
			long contCobros = 1;
			BitacoraAplicacionCobros bitacora = new BitacoraAplicacionCobros(usr.getUsuario(), totalCobros);
			for (DetCobros detCobros : cobrosPendientesList) {
				try {
					aplicacionCobrosManejador.ejecutarAplicacionDeCobro(detCobros, contabilidad.getIdContabilidad(),usr.getIdUsuario());
					log.info(usr.getUsuario() + ": Cobro " + contCobros + " de " + totalCobros + " -  Aplicado - referencia " + detCobros.getReferencia() + " idDetCobro " + detCobros.getIdDetCobro() + " monto " + detCobros.getImpCobro());
					bitacora.agregarMensajeExito(detCobros.getIdDetCobro() + " : referencia " + detCobros.getReferencia() + " monto " + detCobros.getImpCobro());
				} catch (Exception e) {
					log.info(usr.getUsuario() + ": Cobro " + contCobros + " de " + totalCobros + " - NO Aplicado - referencia " + detCobros.getReferencia() + " idDetCobro " + detCobros.getIdDetCobro() + " monto " + detCobros.getImpCobro());
					bitacora.agregarMensajeError(e, detCobros.getReferencia() + "-" + detCobros.getIdDetCobro());
				} finally {
					contCobros++;
				}
			}
			
			log.info(usr.getUsuario() + ": Finaliza aplicacion de cobros por lote.");
			bitacora.construirBitacora("C:\\ArchivoSIAFA\\Cobros\\Bitacora\\", "BitAplicacionCobros");
			
			CatParametros catParametros1 = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_BITACORA_COBROS_CLIENTE);
			if("ACTIVO".equals(catParametros1.getValor().trim())){
				response.setHeader("Content-Disposition", "attachment; filename=" + (Parser.shDateTime(new Date())+"_bitacora_cobros"+"_.txt"));
				response.setContentType("text/plain");
				PrintWriter out = response.getWriter();
				out.println(bitacora.construirBitacoraLocal());
				out.close();
			}
			
			CatParametros catParametros2 = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", CobrosConstantes.CANDADO_BITACORA_COBROS_PERSISTENTE);
			if("ACTIVO".equals(catParametros2.getValor().trim())){
				
				FmatFtRegistroMensajesCobros fmatFtRegistroMensajesCobros =(FmatFtRegistroMensajesCobros)findUniqueByProperties(FmatFtRegistroMensajesCobros.class, "fmatFtCatPantallaCobros.idPantallaCobros = ?", TipoPantallaCobros.APLICACION_COBROS.getId());
				if(fmatFtRegistroMensajesCobros != null) {
					fmatFtRegistroMensajesCobros.setFecha(new Date());
					fmatFtRegistroMensajesCobros.setDescripcionMensajes(bitacora.construirBitacoraLocal());
					fmatFtRegistroMensajesCobros.setCatUsuarios(new CatUsuarios(usr.getIdUsuario()));
					fmatFtRegistroMensajesCobros.setFmatFtCatPantallaCobros(new FmatFtCatPantallaCobros(TipoPantallaCobros.APLICACION_COBROS.getId()));
					guardar(fmatFtRegistroMensajesCobros);
				}else {
					FmatFtRegistroMensajesCobros fmatFtRegistroMensajesCobrosNuevo = new FmatFtRegistroMensajesCobros();
					fmatFtRegistroMensajesCobrosNuevo.setFecha(new Date());
					fmatFtRegistroMensajesCobrosNuevo.setDescripcionMensajes(bitacora.construirBitacoraLocal());
					fmatFtRegistroMensajesCobrosNuevo.setCatUsuarios(new CatUsuarios(usr.getIdUsuario()));
					fmatFtRegistroMensajesCobrosNuevo.setFmatFtCatPantallaCobros(new FmatFtCatPantallaCobros(TipoPantallaCobros.APLICACION_COBROS.getId()));
					guardar(fmatFtRegistroMensajesCobrosNuevo);
				}
			}
			
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "al ejecutar aplicacion de cobros en lote");
		} finally {
			tiempo.imprimir();
		}
		
	}

	
	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}


	public void setAplicacionCobrosManejador(AplicacionCobrosDetalleService aplicacionCobrosManejador) {
		this.aplicacionCobrosManejador = aplicacionCobrosManejador;
	}


}