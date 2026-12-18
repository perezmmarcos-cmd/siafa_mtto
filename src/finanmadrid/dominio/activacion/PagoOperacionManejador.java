package finanmadrid.dominio.activacion;

import hildebrando.framework.util.zip.Zipper;

import java.util.Date;
import java.util.List;

import org.fmm.dao.HibernateSessionFactory;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.beans.activacion.PagoActivaBean;
import finanmadrid.beans.operaciones.OperaStsParams;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.activacion.ActivacionForm;
import finanmadrid.persistencia.DAO.ArchivoPagoDAO;
import finanmadrid.persistencia.ext.dao.OperacionesExtDAO;
import finanmadrid.persistencia.ext.dao.PagosActivacionExtDAO;
import finanmadrid.persistencia.pojo.ArchivoPago;
import finanmadrid.persistencia.pojo.CatPagos;
import finanmadrid.persistencia.pojo.CatProveedores;
import finanmadrid.persistencia.pojo.CatStatusPago;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.PagosActivacion;
import finanmadrid.persistencia.pojo.PagosActivacionId;
import finanmadrid.persistencia.pojo.VwActivacionPago;

public class PagoOperacionManejador extends BaseActivacionManejador implements PagoOperacionesService 
{
	private final transient PagosActivacionExtDAO pagosDAO = new PagosActivacionExtDAO();
	//private final transient VwActivacionPagoExtDAO vwPagosDAO = new VwActivacionPagoExtDAO();
	private final transient OperacionesExtDAO operDAO = new OperacionesExtDAO();
	private Long sts[] = { OperaStsParams.VIGENTE };
	
	/* (non-Javadoc)
	 * @see finanmadrid.dominio.activacion.PagoOperacionesService#center(finanmadrid.forms.activacion.ActivacionForm)
	 */
	public void center(ActivacionForm bean) throws Exception
	{
		bean.setLstPagoPend(null);
		if (bean.getOp() != null) 
		{
			if (bean.getOp().equals(Mensajes.messages.getMessage("Accion.svPag"))) 
			{
				savePago(bean);
				
			}
			/*if (bean.getOp().equals(Mensajes.messages.getMessage("Accion.mkPagos"))) 
			{
				mkPagos(bean);
				bean.setOp("pagosText");
			}*/
			if (bean.getOp().equals(Mensajes.messages.getMessage("Accion.find"))) // operations from selection module
			{
				super.center(bean);
			}
		}
		mkBean(bean, getStrSts(sts));
		if (!bean.getOp().equals("pagosText"))
			bean.setOp("");
	}
/*
	public void mkPagos(ActivacionForm bean) 
	{
		bean.setLstPagoPend(vwPagosDAO.findAll());
		if (bean.getLstPagoPend() == null || bean.getLstPagoPend().size() == 0)
			return;
		List<PagoActivaBean> pagos = new ArrayList<PagoActivaBean>();
		for (VwActivacionPago vap : bean.getLstPagoPend()) 
		{
			PagoActivaBean pago = new PagoActivaBean();
			pago.setPagoPend(vap);
			pago.setPagoActiva(mkPagoAct(pago.getPagoPend()));
			mkNombreProv(pago.getPagoActiva());

			if (pago == null)
				continue;
			pagos.add(pago);
		}
		svPagosDB(pagos);
		bean.setLstPagoPend(pagos);
	}
*/
	/* (non-Javadoc)
	 * @see finanmadrid.dominio.activacion.PagoOperacionesService#svPagosDB(java.util.List)
	 */
	public void svPagosDB(List<PagoActivaBean> pagos) 
	{
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try 
		{
			for (PagoActivaBean pago : pagos) 
			{
				pagosDAO.attachDirty(pago.getPagoActiva());
			}
			tx.commit();
		} catch (Exception e) {
			tx.rollback();
			catalogaError(e);
			pagos = null;
		} finally {
			session.close();	
		}
		
	}

	/* (non-Javadoc)
	 * @see finanmadrid.dominio.activacion.PagoOperacionesService#mkPagoAct(finanmadrid.persistencia.pojo.VwActivacionPago)
	 */
	public PagosActivacion mkPagoAct(VwActivacionPago vpa) 
	{
		if (vpa == null || vpa.getId() == null)
			return null;
		PagosActivacion pago = new PagosActivacion();
		pago.setId(new PagosActivacionId());
		pago.getId().setRelPagoProveedor(vpa.getId().getRelPagoProveedor());
		if (pago.getId().getRelPagoProveedor() == null)
			return null;
		pago.getId().setCatPagos(new CatPagos());
		pago.getId().getCatPagos().setIdPago(vpa.getId().getRelPagoProveedor().getId().getResidenciaMovtosCotizacion().getId()
			.getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getIdAccesorioFinanciado());
		pago.setFechaPago(new Date());
		pago.setCatStatusPago(new CatStatusPago());
		pago.getCatStatusPago().setIdStatusPago(1L);
		pago.setMonto(vpa.getId().getRelPagoProveedor().getId().getResidenciaMovtosCotizacion().getMonto());
		return pago;
	}

	/* (non-Javadoc)
	 * @see finanmadrid.dominio.activacion.PagoOperacionesService#mkNombreProv(finanmadrid.persistencia.pojo.PagosActivacion)
	 */
	public void mkNombreProv(PagosActivacion pago) {
		if (pago == null || pago.getId() == null
				|| pago.getId().getRelPagoProveedor().getId() == null)
			return;

		pago.getId().getRelPagoProveedor().getId().setCatProveedores(new CatProveedores());
		pago.getId().getRelPagoProveedor().getId().getCatProveedores().getNombre();
	}

	/* (non-Javadoc)
	 * @see finanmadrid.dominio.activacion.PagoOperacionesService#savePago(finanmadrid.forms.activacion.ActivacionForm)
	 */
	public void savePago(ActivacionForm bean) 
	{
		Operaciones oper = operDAO.findByIdProsOper(Parser.mkLong(bean.getIdProsOper()));
		ArchivoPagoDAO svArchivo = new ArchivoPagoDAO();
//		CatParametrosDAO catPar = new  CatParametrosDAO();
//		CatParametros varParam = new CatParametros();
//		varParam= catPar.findById(19L);
//		String DOWNLOAD_LOCATION=varParam.getValor();
		
		String downloadParam = ParametrosSistema.obtenerValor(IndiceParametros.DOWNLOAD_LOCATION);
		
		if(oper == null)
		{
			catalogaSiafaErrorParam(new FinanMadridException(), "msgErr.noAllData"); //bean.setMsg("Seleccionar una operacion");
			return;
		}
		if(oper.getProspectoOperaciones().getCatStatusOperacion().getCveStatus() != 7)
		{
			catalogaSiafaErrorParam(new FinanMadridException(), "msg.noStatus");
			return;
		} 
		cataloga("contentType: " + bean.getPago().getContentType() + "File Name: " + bean.getPago().getFileName() + "File Size: " + bean.getPago().getFileSize());
		Zipper zipper = new Zipper();
		zipper.upLoadFile(bean.getPago(),  bean.getTxtContrato()+ ".pdf");
        
		// Llena el bean con el nombre y la ruta del archivo
		ArchivoPago beanArchivo = new ArchivoPago();
		beanArchivo.setIdOper(oper.getIdOper());
		beanArchivo.setIdProsOper(oper.getProspectoOperaciones().getIdProsOper());
		beanArchivo.setArchivo(bean.getTxtContrato()+ ".pdf" );
		beanArchivo.setRuta(downloadParam);
		svArchivo.save(beanArchivo);
		svArchivo.getSession().clear();
		
	    }
}
