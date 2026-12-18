package finanmadrid.dominio.apertura;

import hildebrando.framework.util.CalcularRFC;

import java.text.SimpleDateFormat;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.solicitud.TelefonoBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.forms.apertura.pfisicas.DatosGeneralesTitularForm;
import finanmadrid.persistencia.DAO.CatIvaDAO;
import finanmadrid.persistencia.DAO.ProspectoDAO;
import finanmadrid.persistencia.DAO.ProspectosFisicosDAO;
import finanmadrid.persistencia.DAO.ProspectosMoralesDAO;
import finanmadrid.persistencia.ext.dao.CotizacionesExtDAO;
import finanmadrid.persistencia.ext.dao.DatosPerNivelesExtDAO;
import finanmadrid.persistencia.ext.dao.DomiciliosExtDAO;
import finanmadrid.persistencia.ext.dao.EmpleosExtDAO;
import finanmadrid.persistencia.ext.dao.RefPersonalesExtDAO;
import finanmadrid.persistencia.ext.dao.TelefonosExtDAO;
import finanmadrid.persistencia.ext.dao.VwConsultaAvalesExtDAO;
import finanmadrid.persistencia.ext.dao.VwProsVehiculoCotizacionExtDAO;
import finanmadrid.persistencia.pojo.CatAccesorios;
import finanmadrid.persistencia.pojo.CatPersonas;
import finanmadrid.persistencia.pojo.CatRoles;
import finanmadrid.persistencia.pojo.CatTipoTelefonos;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.ProspectosMorales;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;

public class DatosGeneralesManejador extends AperturaBaseManejador {
	protected static final Log log = LogFactory.getLog(DatosGeneralesManejador.class);
	
	protected transient DomiciliosExtDAO domicilioDao = new DomiciliosExtDAO();
	protected transient RefPersonalesExtDAO referenciasPersonalesDao = new RefPersonalesExtDAO();
	protected transient TelefonosExtDAO telefonosDao = new TelefonosExtDAO();
	protected transient EmpleosExtDAO empleosDao = new EmpleosExtDAO();
	protected transient DatosPerNivelesExtDAO dpnDao = new DatosPerNivelesExtDAO();
	protected transient VwConsultaAvalesExtDAO vwConsultaAvalesDao = new VwConsultaAvalesExtDAO();
	protected transient VwProsVehiculoCotizacionExtDAO vwCotiza = new VwProsVehiculoCotizacionExtDAO();
	public CotizacionesExtDAO cotizaDao = new CotizacionesExtDAO();
	

	/**
	 * Crea una nueva instancia de telfonoBean, usada principalmente eliminar codigo duplicado
	 * 
	 * @return
	 */
	protected TelefonoBean nuevoTelefonoBean() 
	{
		TelefonoBean telefonoBean = new TelefonoBean();
		telefonoBean.setAccess(new Prospecto());
		telefonoBean.setTelefono(new Telefonos());
		telefonoBean.getTelefono().setCatTipoTelefonos(new CatTipoTelefonos());
		telefonoBean.setSaved(true);
		return telefonoBean;
	}

	/**
	 * Genera RFC a partir de nombe, paterno, materno y fecha de nacimiento obtenidos de la formaa
	 * 
	 * @param vo
	 */
	protected void setRfc(ValueObject vo) {
		DatosGeneralesTitularForm bean = (DatosGeneralesTitularForm) vo;
		SimpleDateFormat sFormat = new SimpleDateFormat("dd/MM/yy");
		try {
			bean.setTxtCliRfc(CalcularRFC.calcularRFC(bean.getTxtNombre(), bean.getTxtPaterno(), bean.getTxtMaterno(), sFormat.format(Parser.mkDate(bean.getTxtFechaNacimiento()))));
		} catch (Exception e) {
			catalogaError(e);
		}
	}
	
	/**
	 * Verifica si el titular tiene correo electronico
	 * 
	 * @param idProsOper
	 * @param idPersona
	 * @param tipoPersona
	 * @return
	 */
	public  boolean tieneCorreo(Long idProsOper, Long idPersona, TipoPersona tipoPersona){
		boolean ban = false;
		try {
			ProspectoDAO prospectoDAO = new ProspectoDAO();
			if (TipoPersona.FISICA.equals(tipoPersona)){
				Prospecto prospecto = prospectoDAO.findUniqueByProperties("p.id.prospectoOperaciones = ? and p.id.idPersona = ? and p.id.catPersonas  = ? and p.id.catAccesorios  = ? and p.id.catRoles  = ? and p.statusActivo = ?", new ProspectoOperaciones(idProsOper),idPersona,new CatPersonas(tipoPersona.getId()),new CatAccesorios(TipoAccesorio.PROSPECTO_FISICO.getIdLong()),new CatRoles(Rol.TITULAR.getIdLong()),SiafaConstantes.ACTIVO);
				ProspectosFisicosDAO prospectosFisicosDAO = new ProspectosFisicosDAO();				 
				ProspectosFisicos prospectosFisicos = prospectosFisicosDAO.findById(prospecto.getId().getIdAccesorio());
				ban = (!Str.esVacio(prospectosFisicos.getCorreo()));
			} 
			if (TipoPersona.MORAL.equals(tipoPersona)){
				Prospecto prospecto = prospectoDAO.findUniqueByProperties("p.id.prospectoOperaciones = ? and p.id.idPersona = ? and p.id.catPersonas  = ? and p.id.catAccesorios  = ? and p.id.catRoles  = ? and p.statusActivo = ?", new ProspectoOperaciones(idProsOper),idPersona,new CatPersonas(tipoPersona.getId()),new CatAccesorios(TipoAccesorio.PROSPECTOS_MORALES.getIdLong()),new CatRoles(Rol.TITULAR.getIdLong()),SiafaConstantes.ACTIVO);
				ProspectosMoralesDAO prospectosMoralesDAO = new ProspectosMoralesDAO();				 
				ProspectosMorales prospectosMorales = prospectosMoralesDAO.findById(prospecto.getId().getIdAccesorio());
				ban = (!Str.esVacio(prospectosMorales.getCorreo()));
			} 
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ban;	
	}
	
	public  Boolean isFacturado(Long idProsOper, Long idPersona, TipoPersona tipoPersona){
		Boolean ban = null;
		try {
			ProspectoDAO prospectoDAO = new ProspectoDAO();
			Prospecto prospecto = prospectoDAO.findUniqueByProperties("p.id.prospectoOperaciones = ? and p.id.idPersona = ? and p.id.catPersonas  = ? and p.id.catAccesorios  = ? and p.id.catRoles  = ? and p.statusActivo = ?", new ProspectoOperaciones(idProsOper),idPersona,new CatPersonas(tipoPersona.getId()),new CatAccesorios(TipoAccesorio.FACTURA.getIdLong()),new CatRoles(Rol.TITULAR.getIdLong()),SiafaConstantes.ACTIVO);
			if (prospecto != null){
				ban = (prospecto.getId().getIdAccesorio() == 1);	
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ban;	
	}
	
	
	public Boolean comparaIva(Long idProsOper, Long ivaPantalla){
		Boolean compara = false;
		VwProsVehiculoCotizacion vwCot = (VwProsVehiculoCotizacion)vwCotiza.findByPOper(idProsOper);
		if(vwCot==null)
			return true;
		
		if(vwCot.getCotizaciones()==null)
			return true;
		
		
		Long ivaCotizacion = vwCot.getCotizaciones().getCatIva().getCveIva();
		if(ivaCotizacion.toString().equals(ivaPantalla.toString())){
			compara = true;
		}else{
			Cotizaciones cotiza = cotizaDao.findById(vwCot.getCotizaciones().getIdCotizacion());
			CatIvaDAO civa = new CatIvaDAO();
			
			cotiza.setCatIva(civa.findById(ivaPantalla));
			cotizaDao.save(cotiza);
		}
		
		return compara;	
	}
}
