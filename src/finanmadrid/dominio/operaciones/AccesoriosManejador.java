package finanmadrid.dominio.operaciones;

import java.util.List;

import finanmadrid.comun.dominio.Manejador;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.persistencia.ext.dao.CatTarifasExtDAO;
import finanmadrid.persistencia.ext.dao.CotizacionesExtDAO;
import finanmadrid.persistencia.ext.dao.VariantesConfianzaExtDAO;
import finanmadrid.persistencia.ext.dao.VariantesExtraExtDAO;
import finanmadrid.persistencia.ext.dao.VwProsVehiculoCotizacionExtDAO;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatfTRelCarenciaTarifa;
import finanmadrid.persistencia.pojo.VariantesConfianza;
import finanmadrid.persistencia.pojo.VariantesExtra;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.tarifas.CondicionesTarifa;

public class AccesoriosManejador extends Manejador {
	private transient VariantesConfianzaExtDAO varConfiaDAO = new VariantesConfianzaExtDAO();
	private transient VariantesExtraExtDAO varExtraDAO = new VariantesExtraExtDAO();
	private transient CotizacionesExtDAO cotDAO = new CotizacionesExtDAO();
	private transient VwProsVehiculoCotizacionExtDAO vwProsVehiculoCotizacionExtDAO = new VwProsVehiculoCotizacionExtDAO();
	private transient CatTarifasExtDAO catTarifasExtDAO = new CatTarifasExtDAO();
	
	
	public Long mkSubPrime(Long idProsOper){
		Long contador = 0L;
		CotizacionesExtDAO cotizacionesExtDAO = new CotizacionesExtDAO();
		List<Cotizaciones> cotizaciones = cotizacionesExtDAO.findByIdSubPrime(idProsOper);
		
		if(!cotizaciones.isEmpty()){
			contador = SiafaConstantes.UNO_LONG;
		}
		return  contador;
	}
	
	public Long mkReestructurado(Long idProsOper){
		Long contador = 0L;
		CotizacionesExtDAO cotizacionesExtDAO = new CotizacionesExtDAO();
		List<FmatFtRelReestructurados> fmatFtRelReestructurados = cotizacionesExtDAO.findByIdReestructura(idProsOper);
		
		if(!fmatFtRelReestructurados.isEmpty()){
			contador = SiafaConstantes.UNO_LONG;
		}
		return  contador;
	}
	
	public Long mkComisionInteres(Long idProsOper){
		Long contador = 0L;
		VwProsVehiculoCotizacion vwProsVehiculoCotizacion = vwProsVehiculoCotizacionExtDAO.findByPOper(idProsOper);
		Cotizaciones cotizaciones = cotDAO.findById(vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
		CondicionesTarifa condicionesTarifa = catTarifasExtDAO.findByIdCondiciones(cotizaciones.getCondicionesTarifa().getIdCondicion());
		FmatfTRelCarenciaTarifa fmatfTRelCarenciaTarifa = catTarifasExtDAO.findByIdFmatfTRelCarenciaTarifa(condicionesTarifa.getCatTarifas().getCveTarifa());
		
		if(fmatfTRelCarenciaTarifa!= null){
			contador = SiafaConstantes.UNO_LONG;
		}
		return  contador;
	}
	
	public List<VariantesExtra> mkExtras(Long idCotizacion) 
	{
		return  varExtraDAO.findByCot(cotDAO.findById(idCotizacion));
	}
	
	public boolean mkConfia(Long idCotizacion) 
	{
		List<VariantesConfianza> cat = varConfiaDAO.findByCot(cotDAO.findById(idCotizacion));
		if(cat!= null && cat.size()>0)
			return true;
		return false;
	}
}
