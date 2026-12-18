package finanmadrid.comun.dominio.impuestos;

import java.util.Calendar;
import java.util.Date;

import org.apache.commons.lang.StringUtils;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.ext.dao.CatParametrosExtDAO;
import finanmadrid.persistencia.ext.dao.CotizacionesExtDAO;
import finanmadrid.persistencia.ext.dao.OperacionesExtDAO;
import finanmadrid.persistencia.ext.dao.VwProsVehiculoCotizacionExtDAO;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class IvaManejador {

//	private static CatParametrosExtDAO cpdao = new CatParametrosExtDAO();
	private static OperacionesExtDAO operDAO = new OperacionesExtDAO();
	private static CotizacionesExtDAO cdao = new CotizacionesExtDAO();
	private static VwProsVehiculoCotizacionExtDAO pvcDAO = new VwProsVehiculoCotizacionExtDAO();
	
	public static double getIva(Long idOper, Long idProsOper, Long idCotiza, Date at) {
		//TODO: Validar factor IVA
		double iva = .16;
		if (idOper != null) {
			Operaciones oper = operDAO.findById(idOper);
			if (oper != null)
				idProsOper = oper.getProspectoOperaciones().getIdProsOper();
		}
		if (idProsOper != null) {
			VwProsVehiculoCotizacion pvc = pvcDAO.findByPOper(idProsOper);
			if (pvc != null && pvc.getCotizaciones() != null && pvc.getCotizaciones().getCatIva() != null && pvc.getCotizaciones().getCatIva().getValor() != null)
				iva = pvc.getCotizaciones().getCatIva().getValor();
		}
		if (idCotiza != null) {
			Cotizaciones cotiza = cdao.findById(idCotiza);
			if (cotiza != null && cotiza.getCatIva() != null && cotiza.getCatIva().getValor() != null)
				iva = cotiza.getCatIva().getValor();
		}
		return getIva(iva, at);
	}

	public static double getIva(double iva, Date at) {
		Calendar cat = Calendar.getInstance();
		Calendar civa = Calendar.getInstance();

		if (at != null) {
			cat.setTime(at);
		}
		
		String fechaNewIVA = ParametrosSistema.obtenerValor(IndiceParametros.FECHA_NEW_IVA);
		if (StringUtils.isNotBlank(fechaNewIVA)) {
			civa.setTime(Parser.mkDate(fechaNewIVA));
		}
		
		if (cat.before(civa) && (iva == .11 || iva == .16)) {
			return iva - .01;
		}
		
		if (!cat.before(civa) && (iva == .10 || iva == .15)) {
			return iva + .01;
		}
		
		return iva;
	}
}
