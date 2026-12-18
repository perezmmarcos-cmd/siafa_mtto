/**
 * 
 */
package finanmadrid.dominio.regulatorios.cnbv_r04;

import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.reportes.FmatfT443;
import finanmadrid.persistencia.pojo.reportes.SqlReporte443;

/**
 * @author AMARROQUIN
 *
 */
public class Rpt443Manejador extends SiafaManejador implements Rpt443Service {
	private static Log log = LogFactory.getLog(Rpt443Manejador.class);
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cnbv_r04.Rpt443Service#guardarReporte(java.lang.Long, java.util.List, java.lang.Long)
	 */
	@Override
	public void guardarReporte(final Long idPeriodo, List<SqlReporte443> contenidoList, Long idUsuario) throws FinanMadridException {
		log.debug("Guardando reporte 443...");
		try {
			eliminar(FmatfT443.class, "fmatfTCatPropietario.idPropietario = ? and catPeriodosContables.idPeriodo = ?",Propietario.FINANMADRID.getId(), idPeriodo);
			int i=1;
			Date fechaCreacion = new Date();
			for (SqlReporte443 sqlReporte443 : contenidoList) {

				FmatfT443 rpt443 = new FmatfT443();
				rpt443.setCatPeriodosContables(new CatPeriodosContables(idPeriodo));
				rpt443.setCatUsuarios(new CatUsuarios(idUsuario));
				rpt443.setConsecutivo(i);
				rpt443.setFechaCreacion(fechaCreacion);
				rpt443.setOperaciones(new Operaciones(sqlReporte443.getIdOper()));
				rpt443.setFmatfTCatPropietario(new FmatfTCatPropietario(Propietario.FINANMADRID.getId()));
				rpt443.setMontoComisDeven(sqlReporte443.getMontoComisDeven().doubleValue());
				rpt443.setMontoCredDispuesto(sqlReporte443.getMontoCredDispuesto().doubleValue());
				rpt443.setMontoEfecPagado(sqlReporte443.getMontoEfecPagado().doubleValue());
				rpt443.setMontoInteresPagado(sqlReporte443.getMontoInteresPagado().doubleValue());
				rpt443.setMontoPagExig(sqlReporte443.getMontoPagExig().doubleValue());
				rpt443.setMontoReconocidoQuebranto(sqlReporte443.getMontoReconocidoQuebranto().doubleValue());
				rpt443.setNumDiasVdos(sqlReporte443.getNumDiasVdos().doubleValue());
				rpt443.setOperaciones(new Operaciones(sqlReporte443.getIdOper()));
				rpt443.setResponsTotalFinalPer(sqlReporte443.getResponsTotalFinalPer().doubleValue());
				rpt443.setSaldoPrincipalFinalPer(sqlReporte443.getSaldoPrincipalFinalPer().doubleValue());
				rpt443.setSaldoPrincipalInicioCredito(sqlReporte443.getSaldoPrincipalInicioCredito().doubleValue());
				rpt443.setTipoBajaCredito(sqlReporte443.getTipoBajaCredito().doubleValue());
				
				guardar(rpt443);
				i++;
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al guardar reporte 443");
		}

	}

}
