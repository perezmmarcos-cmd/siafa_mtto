package finanmadrid.dominio.apertura.fisicas;

import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.fmm.dao.HibernateSessionFactory;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.beans.apertura.pdf.SolicitudBuroFaxBean;
import finanmadrid.beans.solicitud.fisica.RefBuroBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.buroCredito.ConsultaBuro;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosConsulta.beans.AutenticacionBean;
import finanmadrid.comun.dominio.buroCredito.autenticacion.util.AutenticaBuroUtil;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.dominio.apertura.AperturaBaseManejador;
import finanmadrid.forms.apertura.pfisicas.CuestionarioBuroForm;
import finanmadrid.persistencia.DAO.BurosAutenticadosDAO;
import finanmadrid.persistencia.DAO.CatEstatusAutenticacionDAO;
import finanmadrid.persistencia.DAO.CatFormaAutenticacionDAO;
import finanmadrid.persistencia.DAO.CatTipoBuroDAO;
import finanmadrid.persistencia.DAO.FisicasDAO;
import finanmadrid.persistencia.DAO.TelefonosDAO;
import finanmadrid.persistencia.ext.dao.CpExtDAO;
import finanmadrid.persistencia.ext.dao.DomiciliosExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO;
import finanmadrid.persistencia.ext.dao.RefBuroExtDAO;
import finanmadrid.persistencia.pojo.BurosAutenticados;
import finanmadrid.persistencia.pojo.CatEstatusAutenticacion;
import finanmadrid.persistencia.pojo.CatFormaAutenticacion;
import finanmadrid.persistencia.pojo.CatTipoBuro;
import finanmadrid.persistencia.pojo.Cp;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RefBuro;
import finanmadrid.persistencia.pojo.Telefonos;

public class BuroManejador extends AperturaBaseManejador {
	private static final String FISICA = "1";

	private transient BurosAutenticadosDAO burosAutenticadosExtDAO = new BurosAutenticadosDAO();
	private transient RefBuroExtDAO refBuroExtDAO = new RefBuroExtDAO();
	private transient DomiciliosExtDAO domiciliosExtDAO = new DomiciliosExtDAO();
	private transient TelefonosDAO telDAO = new TelefonosDAO();
	private transient CatTipoBuroDAO catTipoBuroDAO = new CatTipoBuroDAO();
	private transient CatFormaAutenticacionDAO catFormaAutenticacionDAO = new CatFormaAutenticacionDAO();
	private transient CatEstatusAutenticacionDAO catEstatusAutenticacionDAO = new CatEstatusAutenticacionDAO();
//	private transient CatParametrosExtDAO catParametrosExtDAO = new CatParametrosExtDAO();
	private transient FisicasDAO fisDAO = new FisicasDAO();
	private transient ProspectoExtDAO prosDAO = new ProspectoExtDAO();

	private Prospecto pros;
	long idRefMax;

	/**
	 * Regresa la autenticacion (BurosAutenticados) de la persona en caso de que
	 * exista
	 * 
	 * @param cuestionarioBuroForm
	 * @return
	 * @throws Exception
	 */
	public BurosAutenticados buscarAutenticacion(
			CuestionarioBuroForm cuestionarioBuroForm) throws Exception {

		ProspectoOperaciones prospectoOperacion = (ProspectoOperaciones) prospectoOperacionesDao
				.findById(Long.valueOf(cuestionarioBuroForm.getIdProsOper()));

		Prospecto prospecto = new Prospecto(
				prospectoOperacion, 
				Long.valueOf(cuestionarioBuroForm
						.getIdPersona()), Long.valueOf(cuestionarioBuroForm
						.getTipoPersona()), null,
				TipoAccesorio.BUROS_AUTENTICADOS.getIdLong(), Long
						.valueOf(cuestionarioBuroForm.getIdRol()), "S");

		List<Prospecto> autenticaciones = (List<Prospecto>) prospectoDAO
				.findBy(prospecto);

		for (Prospecto autenticacion : autenticaciones) {
			BurosAutenticados burosAutenticados = (BurosAutenticados) burosAutenticadosExtDAO
					.findById(autenticacion.getId().getIdAccesorio());
			// Solo en caso de que el estatus sea *error de respuesta de
			// servicio(id=4)*
			// se puede considerar que no ha sido enviada una peticion para
			// autenticar
			if (burosAutenticados.getCatEstatusAutenticacion()
					.getIdEstatusAutenticacion() != 4L) {
				return burosAutenticados;
			}
		}
		return null;
	}

	public void buscarReferenciasBuro(CuestionarioBuroForm cuestionarioBuroForm)
			throws Exception {

		cuestionarioBuroForm.resetValues();

		getAccess(cuestionarioBuroForm, TipoAccesorio.REFERENCIAS_BURO.getId());

		List<Prospecto> prospectosRefBuro = prospectoDAO.findBy(pros);

		// buscar en las referencias de buro
		for (Prospecto prospectoRefBuro : prospectosRefBuro) {

			RefBuro referenciaBuro = refBuroExtDAO.findById(prospectoRefBuro
					.getId().getIdAccesorio());

			// tarjeta de credito
			if (referenciaBuro.getCatTipoBuro().getIdDocBuro().intValue() == 1) {
				cuestionarioBuroForm.setRadTarjCredito("S");
				cuestionarioBuroForm.setTxtTarjCredito(referenciaBuro
						.getReferencia());
				continue;
			}

			// credito hipotecario
			if (referenciaBuro.getCatTipoBuro().getIdDocBuro().intValue() == 5) {
				cuestionarioBuroForm.setRadCreditoHipo("S");
				continue;
			}

			// credito automotriz
			if (referenciaBuro.getCatTipoBuro().getIdDocBuro().intValue() == 6) {
				cuestionarioBuroForm.setRadCreditoAuto("S");
				continue;
			}
		}
	}

	public AutenticacionBean getDatosAutenticacion(CuestionarioBuroForm cuestionarioBuroForm) throws Exception {

		AutenticacionBean autenticacionBean = new AutenticacionBean();

		autenticacionBean.setCreditoAutomotriz((cuestionarioBuroForm.getRadCreditoAuto().equals("S")) ? "V" : "F");
		autenticacionBean.setCreditoHipotecario((cuestionarioBuroForm.getRadCreditoHipo().equals("S")) ? "V" : "F");

		autenticacionBean.setTarjetaCredito((cuestionarioBuroForm.getRadTarjCredito().equals("S")) ? "V" : "F");
		if (autenticacionBean.getTarjetaCredito().equals("V")) 
		{
			autenticacionBean.setUltimosDigitos(cuestionarioBuroForm.getTxtTarjCredito());
		}
		
		
		autenticacionBean.setUsuarioServicioBuro(ParametrosSistema.obtenerValor(IndiceParametros.USUARIO_SERVICIO));
		autenticacionBean.setPasswordServicioBuro(ParametrosSistema.obtenerValor(IndiceParametros.PASSWORD_SERVICIO));
		autenticacionBean.setHostServicioBuro(ParametrosSistema.obtenerValor(IndiceParametros.HOST_SERVICIO_BNC));
		autenticacionBean.setPuertoServicioBuro(ParametrosSistema.obtenerValorInt(IndiceParametros.PUERTO_SERVICIO_BNC));
		
		String names[] = cuestionarioBuroForm.getPersonaFisica().getNombre().split(" ");
		autenticacionBean.setPrimerNombre(names[0]);
		autenticacionBean.setApellidoPaterno(cuestionarioBuroForm.getPersonaFisica().getPaterno());
		autenticacionBean.setApellidoMaterno(cuestionarioBuroForm.getPersonaFisica().getMaterno());
		autenticacionBean.setRfc(cuestionarioBuroForm.getPersonaFisica().getRfc());

		ProspectoOperaciones prospectoOperacion = (ProspectoOperaciones) prospectoOperacionesDao.findById(Long.valueOf(cuestionarioBuroForm.getIdProsOper()));

		Prospecto prospecto = new Prospecto(
			prospectoOperacion, 
			Long.valueOf(cuestionarioBuroForm.getIdPersona()), 
			Long.valueOf(cuestionarioBuroForm.getTipoPersona()), 
			null, 
			TipoAccesorio.DOMICILIO.getIdLong(), 
			Long.valueOf(cuestionarioBuroForm.getIdRol()), 
			AperturaConstantes.ACTIVO);

		List<Prospecto> domicilios = (List<Prospecto>) prospectoDAO
				.findBy(prospecto);

		for (Prospecto domicilio : domicilios) 
		{
			Domicilios dom = domiciliosExtDAO.findById(domicilio.getId().getIdAccesorio());
			autenticacionBean.setCodigoPostal(dom.getCp());

			String addr = "";
			if (dom.getCalle() != null)
				addr = Parser.strQuitaAcentos(dom.getCalle());
			if (dom.getNumeroExt() != null)
				addr += " " + dom.getNumeroExt();
			if (dom.getNumeroInt() != null)
				addr += " " + dom.getNumeroInt();
			autenticacionBean.setDireccion(addr);
			autenticacionBean.setMunicipio(Parser.strQuitaAcentos(dom.getCatCiudades().getDescripcion()));
			
			autenticacionBean.setEstado(dom.getCatEstados().getAbreviatura().trim());
			continue;
		}

		return autenticacionBean;
	}

	public void insertaRefBuro(CuestionarioBuroForm cuestionarioBuroForm) {
		// Construir accesorio
		getAccess(cuestionarioBuroForm, TipoAccesorio.REFERENCIAS_BURO.getId());

		// Tipos de referencias
		List<RefBuroBean> lrb = new ArrayList<RefBuroBean>();
		Iterator<CatTipoBuro> itb = catTipoBuroDAO.findAll().iterator();
		while (itb.hasNext()) {
			RefBuroBean refBuro = new RefBuroBean();
			refBuro.setCatTipoBuro((CatTipoBuro) itb.next());
			lrb.add(refBuro);
		}

		List<Prospecto> catRefBuro = prospectoDAO.findByPropertyRol(pros);
		idRefMax = refBuroExtDAO.maxId();
		for (int k = 0; k < catRefBuro.size(); k++) // buscar en las referencias
		{
			Prospecto prosRefBuro = (Prospecto) catRefBuro.get(k);
			RefBuro refBuro = refBuroExtDAO.findById(prosRefBuro.getId()
					.getIdAccesorio());
			for (int i = 0; i < lrb.size(); i++) // referencias posibles
			{
				RefBuroBean bean = (RefBuroBean) lrb.get(i);
				if (bean.getCatTipoBuro().equals(refBuro.getCatTipoBuro())) {
					bean.setAcc(prosRefBuro);
					bean.setRefBuro(refBuro);
					lrb.set(i, bean);
				}

			}
		}
		for (int i = 0; i < lrb.size(); i++) // referencias posibles
		{
			RefBuroBean bean = (RefBuroBean) lrb.get(i);
			updRefBuro(bean, cuestionarioBuroForm);
			if (bean.getRefBuro() != null && bean.isSave())
				bean.getRefBuro().setCatTipoBuro(bean.getCatTipoBuro());
			lrb.set(i, bean);
		}
		svRefBuro(lrb, cuestionarioBuroForm);
	}

	private void svRefBuro(List<RefBuroBean> refs, CuestionarioBuroForm cuestionarioBuroForm) {
		List<RefBuroBean> refsBuro = refs;

		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {
			for (RefBuroBean refBuro : refsBuro) {
				if (refBuro.getRefBuro() == null)
					continue;
				if (refBuro.getRefBuro().getIdRefBuro() == null
						&& refBuro.isSave()) {
					refBuro.getRefBuro().setIdRefBuro(idRefMax++);
				}
				if (refBuro.getAcc() != null && !refBuro.isSave()) {
					refBuroExtDAO.delete(refBuroExtDAO.findById(refBuro
							.getAcc().getId().getIdAccesorio()));
					prospectoDAO.delete(refBuro.getAcc(),session);
				}
				if (refBuro.getAcc() == null && refBuro.isSave()) {
					String acPros[] = new String[7];
					acPros[0] = cuestionarioBuroForm.getIdProsOper();
					acPros[1] = TipoAccesorio.REFERENCIAS_BURO.getId();
					acPros[2] = cuestionarioBuroForm.getIdRol();
					acPros[3] = FISICA;
					acPros[4] = cuestionarioBuroForm.getIdPersona();
					acPros[5] = refBuro.getRefBuro().getIdRefBuro().toString();
					acPros[6] = "S";
					prospectoDAO.attachDirty(prospectoDAO.mkProsNull(acPros));
				}
				if (refBuro.isSave())
					refBuroExtDAO.attachDirty(refBuro.getRefBuro());
			}
			tx.commit();
		} catch (Exception e) {
			tx.rollback();
			catalogaError(e);
		} finally {
			session.close();
		}

	}

	private void updRefBuro(RefBuroBean refBuro,
			CuestionarioBuroForm cuestionarioBuroForm) {

		if (refBuro.getCatTipoBuro().getIdDocBuro().intValue() == 1
				&& cuestionarioBuroForm.getRadTarjCredito().equals("S")) {
			if (refBuro.getRefBuro() == null)
				refBuro.setRefBuro(new RefBuro());
			refBuro.getRefBuro().setReferencia(
					cuestionarioBuroForm.getTxtTarjCredito());
			refBuro.setSave(true);
			return;
		}
		if (refBuro.getCatTipoBuro().getIdDocBuro().intValue() == 5
				&& cuestionarioBuroForm.getRadCreditoHipo().equals("S")) {
			if (refBuro.getRefBuro() == null)
				refBuro.setRefBuro(new RefBuro());
			refBuro.getRefBuro().setReferencia("S");
			refBuro.setSave(true);
			return;
		}

		if (refBuro.getCatTipoBuro().getIdDocBuro().intValue() == 6
				&& cuestionarioBuroForm.getRadCreditoAuto().equals("S")) {
			if (refBuro.getRefBuro() == null)
				refBuro.setRefBuro(new RefBuro());
			refBuro.getRefBuro().setReferencia("S");
			refBuro.setSave(true);
			return;
		}
	}

	private void getAccess(CuestionarioBuroForm cuestionarioBuroForm,
			String access) {
		// 0 idProsOper 1 tipoAccesorio 2 idRol 3 tipoPersona 4 idPersona 5
		// idAccesorio 6 estatus
		String stPros[] = new String[7];
		stPros[0] = cuestionarioBuroForm.getIdProsOper();
		stPros[1] = access;
		stPros[2] = cuestionarioBuroForm.getIdRol();
		stPros[3] = null;
		stPros[4] = cuestionarioBuroForm.getIdPersona();
		stPros[5] = null;
		stPros[6] = null;
		pros = prospectoDAO.mkProsNull(stPros);
	}

	@SuppressWarnings("finally")//guarda desde apertura
	public BurosAutenticados guardarConsultaBuro(CuestionarioBuroForm forma,
			ConsultaBuro consultaBuro, long formaAutenticacion) {

		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		BurosAutenticados burosAutenticados = new BurosAutenticados();

		try {

			CatFormaAutenticacion catFormaAutenticacion = catFormaAutenticacionDAO
					.findById(formaAutenticacion);
			burosAutenticados.setCatFormaAutenticacion(catFormaAutenticacion);
			
			long respuesta=2L;
				
			if(consultaBuro.getConsultaLinea().getRespuesta().startsWith("INTL")){
				respuesta=1l;
			}else if(consultaBuro.getConsultaLinea().getRespuesta().equals("4")){
				respuesta=4l;
			}
			
			
			CatEstatusAutenticacion catEstatusAutenticacion = catEstatusAutenticacionDAO
					.findById(respuesta);
			burosAutenticados
					.setCatEstatusAutenticacion(catEstatusAutenticacion);
			
			
			
			burosAutenticados.setFechaAutenticacion(new Date());
			burosAutenticados.setCadEnviada(consultaBuro.getConsultaLinea()
					.getCadenaConsulta());
			burosAutenticados.setCadRecibida(consultaBuro.getConsultaLinea()
					.getRespuesta());
			burosAutenticados.setUsuario(forma.getUser().getUsuario());
			burosAutenticados.setNumControlBc(AutenticaBuroUtil.numeroControl(consultaBuro.getConsultaLinea().getRespuesta()));
			
			burosAutenticadosExtDAO.save(burosAutenticados);
			
			String acPros[] = new String[7];
			acPros[0] = forma.getIdProsOper();
			acPros[1] = TipoAccesorio.BUROS_AUTENTICADOS.getId();
			acPros[2] = forma.getIdRol();
			acPros[3] = FISICA;
			acPros[4] = forma.getIdPersona();
			acPros[5] = burosAutenticados.getIdAutenticacion().toString();
			acPros[6] = (catEstatusAutenticacion.getIdEstatusAutenticacion() == 1) ? "S" : "N";

			prospectoDAO.attachDirty(prospectoDAO.mkProsNull(acPros));
			
			tx.commit();
			return burosAutenticados;
		} catch (Exception e) {
			tx.rollback();
			catalogaError(e);
			return burosAutenticados;
		} finally {
			session.close();
			return burosAutenticados;
		}
	}
	
	public void solFaxBuro(ValueObject object)
	{
		SolicitudBuroFaxBean bean = (SolicitudBuroFaxBean) object;
		Fisicas fisica = fisDAO.findById(new Long(bean.getIdPersona()));
		// cliente
		bean.setNombre(fisica.getNombre());
		bean.setPaterno(fisica.getPaterno());
		bean.setMaterno(fisica.getMaterno());
		bean.setRfc(fisica.getRfc());
		// 0 idProsOper  1 tipoAccesorio  2 idRol  3 tipoPersona  4 idPersona  5 idAccesorio  6 estatus
		String acPros[] = Parser.inAStr(7);
		if(Parser.isCad(bean.getIdProsOper()))
			acPros[0] = bean.getIdProsOper();
		acPros[1] = TipoAccesorio.DOMICILIO.getId();
		if(Parser.isCad(bean.getRol()))
			acPros[2] = bean.getRol();
		if(Parser.isCad(bean.getIdPersona()))
			acPros[4] = bean.getIdPersona();
		acPros[6] = AperturaConstantes.ACTIVO;
		List<Prospecto> prosDom = prosDAO.findBy(prosDAO.mkProsNull(acPros));
		for(int i=0; i<prosDom.size(); i++)
		{
			// domicilio
			Prospecto proDom = (Prospecto)prosDom.get(i);
			if(proDom.getStatusActivo().equals("N"))
				continue;
			Domicilios dom = domiciliosExtDAO.findNSId(proDom.getId().getIdAccesorio());
			
			if(dom.getCalle() != null)
				bean.setCalle(dom.getCalle());
			if(dom.getNumeroExt() != null)
				bean.setNumExt(dom.getNumeroExt());
			if(dom.getNumeroInt() != null)
				bean.setNumInt(dom.getNumeroInt());
			if(dom.getCp() != null)
				bean.setCp(dom.getCp());
			Cp cp = (new CpExtDAO()).findByIdCp(new Long(dom.getColonia()));
			if(cp.getAsenta() != null)
				bean.setColonia(cp.getAsenta());
			if(dom.getCatCiudades() != null)
				bean.setCd(dom.getCatCiudades().getDescripcion());
			if(dom.getCatEstados() != null)
				bean.setEdo(dom.getCatEstados().getDescripcion());
		}
		acPros[1] = TipoAccesorio.TELEFONO.getId();
		List<Prospecto> prosTel = prosDAO.findBy(prosDAO.mkProsNull(acPros));
		List<String> arLada = new ArrayList<String>();
		List<String> arTel = new ArrayList<String>();
		List<String> arExt = new ArrayList<String>();
		for(int i=0; i<prosTel.size(); i++)
		{
			Prospecto proTel = (Prospecto)prosTel.get(i);
			if(proTel.getStatusActivo().equals(AperturaConstantes.NO_ACTIVO))
				continue;
			Telefonos tel = telDAO.findById(proTel.getId().getIdAccesorio());
			if(tel.getLada() != null)
				arLada.add(tel.getLada());
			else
				arLada.add("");
			if(tel.getTelefono() != null)
				arTel.add(tel.getTelefono());
			if(tel.getExtension() != null)
				arExt.add(tel.getExtension());
			else
				arExt.add("");
		}
		String asLada[] = new String[arTel.size()];
		String asTel[] = new String[arTel.size()];
		String asExt[] = new String[arTel.size()];
		for(int i=0; i<arTel.size(); i++)
		{
			asLada[i] =(String) arLada.get(i);
			asTel[i]=(String) arTel.get(i);
			asExt[i]=(String) arExt.get(i);
		}
		bean.setLada(asLada);
		bean.setTelefono(asTel);
		bean.setExtension(asExt);		
	}
	
}