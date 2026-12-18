package finanmadrid.dominio;

import finanmadrid.comun.dominio.Manejador;
import finanmadrid.persistencia.DAO.FmatfTCatFacturarDAO;
import finanmadrid.persistencia.ext.dao.CotizacionesExtDAO;
import finanmadrid.persistencia.ext.dao.DomiciliosExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectosFisicosExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectosMoralesExtDAO;
import finanmadrid.persistencia.ext.dao.TelefonosExtDAO;
import finanmadrid.persistencia.ext.dao.VehiculosExtDAO;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.FmatfTCatFacturar;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.ProspectosMorales;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.pojo.Vehiculos;

public class CatAccesorioManejador extends Manejador 
{
	private transient final static CotizacionesExtDAO cdao = new CotizacionesExtDAO();
	private transient final static VehiculosExtDAO vdao = new VehiculosExtDAO();
	private transient final static DomiciliosExtDAO ddao = new DomiciliosExtDAO();
	private transient final static TelefonosExtDAO tdao = new TelefonosExtDAO();
	private transient final static FmatfTCatFacturarDAO fdao = new FmatfTCatFacturarDAO();
	private transient final static ProspectosFisicosExtDAO pfdao = new ProspectosFisicosExtDAO();
	private transient final static ProspectosMoralesExtDAO pmdao = new ProspectosMoralesExtDAO();
	
	public Cotizaciones getCotizacion(Long id)
	{ 
		return cdao.findById(id);
	}
	public Vehiculos getVehiculo(Long id)
	{
		return vdao.findById(id);
	}
	public Domicilios getDomicilio(Long id)
	{
		return ddao.findById(id);
	}
	public Telefonos getTelefono(Long id)
	{
		return tdao.findById(id);
	}
	public FmatfTCatFacturar getFactura(Long id)
	{
		return fdao.findById(id);
	}
	public ProspectosFisicos getProspectoFisico(Long id)
	{
		return pfdao.findById(id);
	}
	public ProspectosMorales getProspectoMoral(Long id)
	{
		return pmdao.findById(id);
	}
}
