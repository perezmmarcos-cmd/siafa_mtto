package finanmadrid.dominio.procesos.cobros;


import java.io.InputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.carga.ArchivoCargado;
import org.fmm.archivos.carga.BitacoraCargaArchivo;
import org.fmm.archivos.excel.LectorExcel;
import org.fmm.dao.HibernateSessionFactory;
import org.fmm.dao.SiafaDAO;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.actions.procesos.cobros.PagosManualesAction;
import finanmadrid.beans.procesos.cobros.CargaMasivaPagoCobrosBean;
import finanmadrid.beans.procesos.cobros.CobrosBean;
import finanmadrid.beans.procesos.cobros.PagoManualBean;
import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.Manejador;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.procesos.cobros.CargaCobrosValidador;
import finanmadrid.forms.procesos.cobros.PagosManualesForm;
import finanmadrid.persistencia.DAO.CatTipoAplicacionCobroDAO;
import finanmadrid.persistencia.DAO.OperacionesDAO;
import finanmadrid.persistencia.ext.dao.CatBancosExtDAO;
import finanmadrid.persistencia.ext.dao.CobrosExtDAO;
import finanmadrid.persistencia.ext.dao.DetCobrosExtDAO;
import finanmadrid.persistencia.ext.dao.RefBancariasExtDAO;
import finanmadrid.persistencia.ext.dao.SaldosImpagadosExtDAO;
import finanmadrid.persistencia.ext.dao.VwCobrosExtDAO;
import finanmadrid.persistencia.pojo.CatBancos;
import finanmadrid.persistencia.pojo.CatTipoAplicacionCobro;
import finanmadrid.persistencia.pojo.CatTiposCobro;
import finanmadrid.persistencia.pojo.Cobros;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.FmatfTCatTipoPago;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.RefBancarias;
import finanmadrid.persistencia.pojo.SaldosImpagados;
import finanmadrid.persistencia.pojo.VwCobros;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.util.Fechas;

//@SuppressWarnings("unchecked")
public class PagosManualesManejador extends Manejador implements PagosManualesService {	
	//private transient CatalogosManejador catalogos = new CatalogosManejador();
	private static Log log = LogFactory.getLog(PagosManualesAction.class);
	
	private transient final SaldosImpagadosExtDAO sidao = new SaldosImpagadosExtDAO();
	private transient final CobrosExtDAO cobrosDAO = new CobrosExtDAO();
	private transient final DetCobrosExtDAO detCobrosDAO = new DetCobrosExtDAO();
	private transient final VwCobrosExtDAO vwCobrosExtDAO = new VwCobrosExtDAO();

	private LectorExcel<CargaMasivaPagoCobrosBean> lectorExcel;	
	private ArchivosService archivosManejador;
	private SiafaDAO siafaDAO;
	private FilterService filterService;
	
	@SuppressWarnings("unchecked")
	public void cargarArchivoCobros(String nombreArchivo, InputStream contenido, Long idUsuario, PagosManualesForm forma) 
	throws FinanMadridException, ValidationException {
		log.debug("CargarArchivoCobros...");
		try {
			BitacoraCargaArchivo bitacora = new BitacoraCargaArchivo();
			List<CargaMasivaPagoCobrosBean> list = lectorExcel.leerExcel(ArchivosExcelHoja.MASIVO_COBROS, nombreArchivo, contenido, CargaMasivaPagoCobrosBean.class, idUsuario, bitacora, new CargaCobrosValidador<CargaMasivaPagoCobrosBean>(getSiafaDAO(), filterService) );
			ArchivoCargado 	cargaArchivo = (ArchivoCargado) siafaDAO.findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", nombreArchivo);
			
			if(cargaArchivo == null) {
				throw new ValidationException("error.validacion", "No se registró la carga de archivo en la base de datos");
			}
			
			
			int i = 1;
			int total = list.size();
			String banco = ""; 
			String tipoAplicacion = ""; 
			
			for (CargaMasivaPagoCobrosBean element : list) {
				log.info(i +" de "+total);
				try {
					
					String tipoPago = element.getTipoPago();
					tipoPago = tipoPago.trim();
					boolean validaTipoPago = true;
					Long idTipoPago = 0L;
					List<FmatfTCatTipoPago> catTipoPagolist = (List<FmatfTCatTipoPago>) siafaDAO.findByProperties(FmatfTCatTipoPago.class, "idTipoPago <> ? ",999L);
					for (FmatfTCatTipoPago elemento : catTipoPagolist) {
						if(elemento.getDescripcion().equals(tipoPago)){
							validaTipoPago = false;
							idTipoPago = elemento.getIdTipoPago();break;
						}
					}
					
					if(validaTipoPago == true){
						throw new ValidationException("TIPO_PAGO - "+element.getTipoPago().trim()+" Invalido");
					}
					
					
					String contrato = "";
					contrato = Parser.lpad(element.getNumeroContrato().trim(), '0', 13);
					
					Operaciones operaciones = (Operaciones) siafaDAO.findUniqueByProperties(Operaciones.class, "numeroContrato = ? ", contrato);
					if(operaciones==null){
						throw new ValidationException("CONTRATO - "+element.getNumeroContrato().trim()+" Invalido");
					}
				
					
					if("banamex ingresos".equals(element.getBanco())){
						banco = "69";
					}else if("bbva bancomer ingresos".equals(element.getBanco())){
						banco = "67";
					}else if("bbva bancomer pagos".equals(element.getBanco())){
						banco = "68";
					}else if("hsbc ingresos".equals(element.getBanco())){
						banco = "65";
					}else if("hsbc pagos".equals(element.getBanco())){
						banco = "66";
					}else if("santander serfin".equals(element.getBanco())){
						banco = "1";
					}else if("scotiabank inverlat".equals(element.getBanco())){
						banco = "45";
					}else if("cibanco ingresos".equals(element.getBanco())){
						banco = "76";
					}else if("cibanco pagos".equals(element.getBanco())){
						banco = "84";
					}else if("stp".equals(element.getBanco())){
						banco = "78";
					}else if("bancoppel pagos".equals(element.getBanco())){
						banco = "83";
					}else if("bancoppel ingresos".equals(element.getBanco())){
						banco = "75";
					}else if("finsus ingresos".equals(element.getBanco())){
						banco = "85";
					}else if("finsus pagos".equals(element.getBanco())){
						banco = "86";
					}else if("personal ingresos".equals(element.getBanco())){
						banco = "87";
					}else if("personal pagos".equals(element.getBanco())){
						banco = "88";
					}
					
					
					if("ordinario".equals(element.getTipoAplicacion())){
						tipoAplicacion="1";
					}else if("plazo directo".equals(element.getTipoAplicacion())){
						tipoAplicacion="2";
					}else if("plazo ordinario".equals(element.getTipoAplicacion())){
						tipoAplicacion="11";
					}else if("cuota directo".equals(element.getTipoAplicacion())){
						tipoAplicacion="3";
					}else if("cuota ordinario".equals(element.getTipoAplicacion())){
						tipoAplicacion="12";
					}else if("liq total".equals(element.getTipoAplicacion())){
						tipoAplicacion="4";
					}else if("liq siniestro".equals(element.getTipoAplicacion())){
						tipoAplicacion="5";
					}else if("liq refinanciado".equals(element.getTipoAplicacion())){
						tipoAplicacion="6";
					}
					
				
					if(bitacora.getContErrores() == 0){
						guardarDatosMasivo(banco, element.getFecha(), element.getMonto(), contrato, tipoAplicacion, forma,idTipoPago);
					}
				
				} catch (Exception e) {
					bitacora.restarExito();
					Exception ex = new Exception("GENERAL - "+e.getLocalizedMessage());
					bitacora.agregarMensajeError(ex, "Fila 0");
				}
				i++;
			}
			archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);
		} catch (ValidationException e) {
			throw e;
		} catch (ArchivoException e) {
			throw new ValidationException("error.validacion", e.getLocalizedMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "cargarArchivoCobros");
		}
	}
	
	
	
	
	public boolean guardarDatosMasivo(String banco,String fecha,Double importe
			,String contrato, String tipoAplicacion,PagosManualesForm forma, Long idTipoPago)
	{
		
		forma.setCboBancos(banco);
		forma.setTxtFechaPago(fecha);
		forma.setTxtImporte(importe.toString());
		forma.setTxtContrato(contrato);
		forma.setCboAbono(tipoAplicacion);
		forma.setComboTipoPago(idTipoPago);
		try 
		{			
			Cobros cobro = llenaCobro(forma);
			if(cobro.getCatTiposCobro()!= null){
				cobro.getCatTiposCobro().setIdTipoCobro(4L);
			}
			DetCobros detCobros = llenaDetCobros(forma, cobro, forma.getIdUsr());
			return guardar(cobro, detCobros); 
		} catch (Exception e) {
			catalogaError(e);
			return false;
		}finally{
			forma.setCboBancos("");
			forma.setTxtFechaPago("");
			forma.setTxtImporte("");
			forma.setTxtContrato("");
			forma.setCboAbono("");
		}				
	}
	
	
	
	
	
	
	
	public void cargar(Object obj)
	{
		//cargaCombos(obj);		
		limpia(obj, true);
	}
	
	public void validaGuarda(Object obj)
	{
		PagosManualesForm forma = (PagosManualesForm)obj;
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		Calendar calendario = new GregorianCalendar();
		Calendar calendario2 = new GregorianCalendar();
		Date fecha = null;
		try {
			fecha = sdf.parse(forma.getTxtFechaPago());
		} catch (ParseException e) {
			catalogaError(e);
		}
		calendario2.setTime(fecha);
	
		if (calendario.getTimeInMillis()>calendario2.getTimeInMillis())
		{
			if (Parser.isCad(forma.getHdmodif()))
				if (actualizaDatos(forma))
				{
					forma.setMsg(Parametros.GUARDA_EXITO);	
					limpia(obj, false);
				}else 
					forma.setMsg(Parametros.GUARDA_FALLA);
			else{
				if (guardarDatos(obj))
				{
					forma.setMsg(Parametros.GUARDA_EXITO);	
					limpia(obj, false);
				}else 
					forma.setMsg(Parametros.GUARDA_FALLA);
			}
			
		}else forma.setMsg("La Fecha de Pago no puede ser Mayor a la Fecha de Hoy");
	    //cargaCombos(obj);
    }

	public boolean validaReferencia(Object obj)
	{
		PagosManualesForm forma = (PagosManualesForm)obj;
		
		RefBancarias refBancarias = new RefBancarias();
		RefBancariasExtDAO refBancariasExtDAO = new RefBancariasExtDAO();
		
		CatBancos catBancos = new CatBancos();
		catBancos.setIdBanco(Parser.mkLong(forma.getCboBancos()));
		refBancarias.setCatBancos(catBancos);
		
		//List<RefBancarias> lstRef = refBancariasExtDAO.findByExample(refBancarias);
		
		if(!refBancariasExtDAO.findByExample(refBancarias).isEmpty())//if ((lstRef!= null) && (lstRef.size() > 0)) 
			return true;
		else 
			return false;
	}

	public void limpiar(Object obj){
		//cargaCombos(obj);
		limpia(obj, true);
	}
	
	public void limpia(Object obj, Boolean todo)
	{
		PagosManualesForm forma = (PagosManualesForm)obj;
		forma.setHdmodif("");
		forma.setCboBancos("");
		forma.setTxtFechaPago("");
		forma.setTxtImporte("");
		forma.setTxtContrato("");
		forma.setCboAbono("");
		if (todo)
		{
			forma.setMsg("");
			forma.setOrderList(null);
		}
	}

	public void cargaCombos(Object obj)
	{
		CatalogosManejador catalogos = new CatalogosManejador();
		PagosManualesForm forma = (PagosManualesForm)obj;
		
		List<Long> bancosIdsList = Parser.cadenaAListaLongs(ParametrosSistema.obtenerValor(IndiceParametros.BANCOS_CARGA_COBROS));		
		forma.setLstBancos(catalogos.lstBancosbyPropertyIn("idBanco", bancosIdsList));
		
		forma.setLstAbonos(lstAbonos());
	}


	
	
	public boolean guardarDatos(Object obj)
	{
		PagosManualesForm forma = (PagosManualesForm)obj;		
		try 
		{			
			Cobros cobro = llenaCobro(obj);
			DetCobros detCobros = llenaDetCobros(forma, cobro, forma.getIdUsr());
			return guardar(cobro, detCobros); //obj,
		} catch (Exception e) {
			//Logger.log(Logger.ERROR, PagosManualesManejador.class.getName() + " dt: " + new Date() + " guardarDatos: " + e);
			catalogaError(e);
			return false;
		}
	}
	
	@SuppressWarnings("deprecation")
	private boolean actualizaDatos(PagosManualesForm forma){
		int   maximoIdentificadorCnbv = 0;

		OperacionesDAO operacionesDAO = new OperacionesDAO();
		CatBancosExtDAO catBancosExtDAO = new CatBancosExtDAO();
		forma.setBean(new PagoManualBean());
		forma.getBean().setVc(new VwCobros());
		forma.getBean().getVc().setIdDetCobro(Parser.mkLong (forma.getHdmodif()));
		List <VwCobros> lstCobros = vwCobrosExtDAO.consulta(forma.getBean().getVc());
		for(VwCobros vc: lstCobros)
		{
			forma.getBean().setVc(vc);
		}
		forma.getBean().setDetCobro(detCobrosDAO.findById(forma.getBean().getVc().getDetCobros().getIdDetCobro()));
		forma.getBean().setCobro(forma.getBean().getDetCobro().getCobros());
	
		forma.getBean().getDetCobro().setCatTipoAplicacionCobro(new CatTipoAplicacionCobro());
		forma.getBean().getDetCobro().getCatTipoAplicacionCobro().setIdTipoAplicacionCobro(new Long(forma.getCboAbono()));
		forma.getBean().getDetCobro().setImpCobro(new Double(forma.getTxtImporte()));
		
		List<Operaciones> lstContrato = operacionesDAO.findByNumeroContrato(forma.getTxtContrato());
		
		// incremento de consecutivo en reverso para identificador x cobro cnbv
		if(forma.getBean().getDetCobro()!= null){
			if(forma.getBean().getDetCobro().getReferencia() != null){
				if(!"".equals(forma.getBean().getDetCobro().getReferencia())){
					maximoIdentificadorCnbv = detCobrosDAO.getUltimoIdentificadorXReverso(forma.getBean().getDetCobro().getReferencia());
			
					if(!new Long(maximoIdentificadorCnbv).equals(0L)){
						forma.getBean().getDetCobro().setIdentificadorCobroCnbv(generarIdentificadorCnbv(new Long(maximoIdentificadorCnbv)));
						
					}else{
						forma.getBean().getDetCobro().setIdentificadorCobroCnbv(1L);
					}
				}
			}	
		}
		
		for(Operaciones oper : lstContrato)
		{
			forma.getBean().getDetCobro().setReferencia(oper.getReferenciaUnica());
		}
		forma.getBean().getCobro().setAudFecha(new Date());
		Long id = Parser.mkLong(forma.getCboBancos());
		if(id != null)
			forma.getBean().getCobro().setCatBancos(catBancosExtDAO.findById(id));
		forma.getBean().getCobro().setArchivo("PM_"+forma.getBean().getCobro().getCatBancos().getDescripcion()+"_"+forma.getTxtFechaPago()+forma.getTxtImporte());
		forma.getBean().getCobro().setFechaCarga(new Date());
		forma.getBean().getCobro().setFechaCobro(Parser.mkDate(forma.getTxtFechaPago()));		
		return guardar(forma.getBean().getCobro(), forma.getBean().getDetCobro());
	}
	
	private boolean guardar(Cobros cobro, DetCobros detCobro)  
	{
		Session session = HibernateSessionFactory.getSession();
		HibernateSessionFactory.getSession().flush();
		HibernateSessionFactory.getSession().clear();
		Transaction tx = session.beginTransaction();
		tx.begin();
		try {
			cobrosDAO.attachDirty(cobro);
			detCobrosDAO.attachDirty(detCobro);				
			tx.commit();
			return true;
		} catch (Exception e) {
			tx.rollback();
			catalogaError(e);
			return false;
		} finally {
			session.close();
		}		
	}
	
	public String[] verificaIndices(Object obj){
		PagosManualesForm forma = (PagosManualesForm)obj;
		String[] indice = new String[2];
		int ini = 0;
		int j = 0;
		if (forma.getCboBancos().equals(Parametros.BANAMEX)){	
		} else if (forma.getCboBancos().equals(Parametros.BANCOMER)){			
			ini = 0; j = 0;
		} else if (forma.getCboBancos().equals(Parametros.HSBC)){			
			ini = 1; j = 0;
		} else if (forma.getCboBancos().equals(Parametros.SANTANDER)){			
			ini = 0; j = 0;
		} else if (forma.getCboBancos().equals(Parametros.SCOTIA)){			
			ini = 1; j = 1;
		}
		indice[0] = String.valueOf(ini);
		indice[1] = String.valueOf(j);
		return indice;
	}
	
	private Cobros llenaCobro(Object obj)
	{
		PagosManualesForm forma = (PagosManualesForm)obj;
		try {
			CatBancosExtDAO catBancosExtDAO = new CatBancosExtDAO();
			CatBancos catBancos = new CatBancos();
			catBancos.setIdBanco(Parser.mkLong(forma.getCboBancos()));
			List<CatBancos> banks = catBancosExtDAO.findBy(catBancos);
			String strFecha = forma.getTxtFechaPago();
			String file = "PM_";
			for(CatBancos bank : banks)
				file += bank.getDescripcion();
			file += "_"+strFecha+forma.getTxtImporte()+"_"+forma.getTxtContrato();
			List<Cobros> cobros = cobrosDAO.findByArchivo(file);
			for(Cobros cobro : cobros)
			{
				return cobro;
			}
			
			Cobros cobro = new Cobros();
			cobro.setIdCobro(new Long(cobrosDAO.findMax()));
			cobro.setAudFecha(new Date());
			cobro.setAudUsuario(new Long(forma.getIdUsr()));
			cobro.setCatBancos(catBancos);
			cobro.setArchivo(file);
			CatTiposCobro catTiposCobro = new CatTiposCobro();
			catTiposCobro.setIdTipoCobro(3L);
			cobro.setCatTiposCobro(catTiposCobro);
			cobro.setFechaCarga(new Date());
			cobro.setFechaCobro(Parser.mkDate(forma.getTxtFechaPago()));
			cobro.setRuta(Parametros.PATH_COBROS);
			return cobro;			
		} catch (Exception e) {
			catalogaError(e);
			return null;
		}				
	}
	

	private DetCobros llenaDetCobros(PagosManualesForm forma, Cobros cobro, Long idUsr)
	{
		DetCobros detCobros = new DetCobros();
		String referencia = "";
		String contrato = "";
		contrato = forma.getTxtContrato();
		
		try {
			FmatfTCatTipoPago tipoPago = new FmatfTCatTipoPago(forma.getComboTipoPago());
			detCobros.setAudFecha(new Date());
			detCobros.setAudUsuario(idUsr);
			CatTipoAplicacionCobro catTipoAplicacionCobro = new CatTipoAplicacionCobro();
			catTipoAplicacionCobro.setIdTipoAplicacionCobro(new Long(forma.getCboAbono()));
			detCobros.setCatTipoAplicacionCobro(catTipoAplicacionCobro);
			detCobros.setCatTipoPago(tipoPago);
			detCobros.setCobros(cobro);
			detCobros.setImpCobro(new Double(forma.getTxtImporte()));
			
			int   maximoIdentificadorCnbv = 0;
			
			detCobros.setAplicar("S");
			detCobros.setFechaAplicacion(null);
			
			// incremento de consecutivo en reverso para identificador x cobro cnbv (pago manual)
			if(detCobros!= null){
				
				referencia = detCobrosDAO.getReferenciaXPagoManual(contrato);
				
				if(referencia != null){
					
					if(!"".equals(detCobros.getReferencia())){
					maximoIdentificadorCnbv = detCobrosDAO.getUltimoIdentificadorXReverso(referencia);
					detCobros.setReferencia(referencia);
					if(!new Long(maximoIdentificadorCnbv).equals(0L)){
						detCobros.setIdentificadorCobroCnbv(generarIdentificadorCnbv(new Long(maximoIdentificadorCnbv)));
						
					}else{
						detCobros.setIdentificadorCobroCnbv(1L);
					}
				}
				}	
				
			}
			
			return detCobros;
		} catch (Exception e) {
			catalogaError(e);
			return null;
		}		
	}
		
	
	private Long generarIdentificadorCnbv(Long ultimoIdentificadorCnbv){
		Long contador =0L;
		contador = ultimoIdentificadorCnbv+1;
		return contador;
	}
	
	
		
	public List<NombreValor> lstAbonos()
	{
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		CatTipoAplicacionCobroDAO catTipoAplicacionCobroDAO = new CatTipoAplicacionCobroDAO();
		List<CatTipoAplicacionCobro> listaDato = catTipoAplicacionCobroDAO.findAll();
		listaDatos.add(new NombreValor("Seleccione",""));
		for (CatTipoAplicacionCobro element : listaDato)//Iterator iter = listaDato.iterator(); iter.hasNext();) 
		{
			//CatTipoAplicacionCobro element = (CatTipoAplicacionCobro) iter.next();
			listaDatos.add(new NombreValor(element.getDescripcion() , element.getIdTipoAplicacionCobro().toString()));			
		}
		return listaDatos;
	}
	
	@SuppressWarnings("deprecation")
	public void consultar(Object obj)
	{
		//VwCobrosExtDAO vwCobrosExtDAO = new VwCobrosExtDAO();
		PagosManualesForm forma = (PagosManualesForm)obj;
		List<VwCobros> lstDatos = vwCobrosExtDAO.consulta(llenaVwCobrosId(obj));
		
		forma.setOrderList(new ArrayList<CobrosBean>());
		for(VwCobros cobro : lstDatos)
		{
			CobrosBean cobrosBean = vaciaDatosConsulta(cobro);
			forma.getOrderList().add(cobrosBean);
		}
		//cargaCombos(obj);
	}
	
	public CobrosBean vaciaDatosConsulta(VwCobros vwCobros)
	{
		CobrosBean cobrosBean = new CobrosBean();
		try 
		{
			if(vwCobros.getDetCobros() != null)
			{
				cobrosBean.setIdDetCobro(vwCobros.getDetCobros().getIdDetCobro() + "");
				cobrosBean.setReferencia(vwCobros.getDetCobros().getReferencia());
				cobrosBean.setTipoA(vwCobros.getDetCobros().getCatTipoAplicacionCobro().getIdTipoAplicacionCobro() + "");
				cobrosBean.setAplicar(vwCobros.getDetCobros().getAplicar());
				cobrosBean.setImpPagoF(Str.toMoneda(vwCobros.getDetCobros().getImpCobro()));
				cobrosBean.setImpPago(vwCobros.getDetCobros().getImpCobro());				
			}
			cobrosBean.setBanco(vwCobros.getCatBancos().getDescripcion());
			
			cobrosBean.setIdTipoAplicacion(vwCobros.getCobros().getCatTiposCobro().getIdTipoCobro());
			cobrosBean.setFechaPago(Parser.shDate(vwCobros.getCobros().getFechaCobro()));
			
			if (vwCobros.getOperaciones() != null && vwCobros.getOperaciones().getIdOper()!=null)
				cobrosBean.setAmortizacionVer("VER");
			cobrosBean.setImpagados(0);
			
			if(vwCobros.getOperaciones() != null)
			{
//				SaldosImpagados si = sidao.findById(vwCobros.getOperaciones().getIdOper(),DataHard.getParamStr("SALDOS_COBROS"));
				SaldosImpagados si = sidao.findById(vwCobros.getOperaciones().getIdOper(),ParametrosSistema.obtenerValor(IndiceParametros.SALDOS_COBROS));
				if(si != null)
				{
					if( si.getRecibosImpagados() != null && si.getRecibosImpagados().intValue()!=0)
						cobrosBean.setImpagadosVer("VER");
					cobrosBean.setImpMesualidadF(Str.toMoneda(vwCobros.getOperaciones().getMensualidad()));//si.getMensualidad()));
					cobrosBean.setImpagados(si.getRecibosImpagados().intValue());
				}
				cobrosBean.setContrato(vwCobros.getOperaciones().getNumeroContrato());
				cobrosBean.setIdOper(vwCobros.getOperaciones().getIdOper().toString());
				cobrosBean.setIdProsOper(vwCobros.getOperaciones().getProspectoOperaciones().getIdProsOper().toString());
			}
			
		} catch (Exception e) {
			catalogaError(e);
			return null;
		}		
		return cobrosBean;
	}
	
	public VwCobros llenaVwCobrosId(Object obj)
	{
		PagosManualesForm cobros = (PagosManualesForm)obj;
		VwCobros vwCobros = new VwCobros();
		vwCobros.setOperaciones(new Operaciones());
		if (Parser.isCad(cobros.getTxtContrato()))	  //Contrato
			vwCobros.getOperaciones().setNumeroContrato(cobros.getTxtContrato());
		if (Parser.isCad(cobros.getCboBancos()))  //banco
		{
			vwCobros.setCatBancos(new CatBancos());
			vwCobros.getCatBancos().setIdBanco(new Long(cobros.getCboBancos()));
		}
		
		vwCobros.setDetCobros(new DetCobros());
		if (Parser.isCad(cobros.getTxtImporte()))	  //Importe
			vwCobros.getDetCobros().setImpCobro(Parser.mkDouble(cobros.getTxtImporte()));
		
		if (Parser.isCad(cobros.getCboAbono()))       //Abono
			vwCobros.getDetCobros().setAplicar(cobros.getCboAbono());
		
		vwCobros.setCobros(new Cobros());
		if (Parser.isCad(cobros.getTxtFechaPago()))     //Fecha de pago
		  vwCobros.getCobros().setFechaCobro(Parser.mkDate(cobros.getTxtFechaPago()));
		
		vwCobros.getCobros().setCatTiposCobro(new CatTiposCobro());
		vwCobros.getCobros().getCatTiposCobro().setIdTipoCobro(3L);
		//vwCobros.getCobros().setArchivo("PM");
		
		return vwCobros;
	}
	
	@SuppressWarnings("deprecation")
	public void cargarDatos(Object obj){
		PagosManualesForm forma = (PagosManualesForm)obj;
		VwCobros vwCobros = new VwCobros();
		//VwCobrosExtDAO vwCobrosExtDAO = new VwCobrosExtDAO();
		
		consultar(forma);
		
		if (forma.getHdmodif()!= null){
		  vwCobros.setIdDetCobro(new Long (forma.getHdmodif()));
		  List<VwCobros> lstDatosM = vwCobrosExtDAO.consulta(vwCobros);
		  if((lstDatosM!=null))// && (lstDatosM.size() > 0 ))
		  {
			  for(VwCobros cobro : lstDatosM)
			  {
				  if(cobro.getCatBancos() != null)
					  forma.setCboBancos(String.valueOf(cobro.getCatBancos().getIdBanco()));
				  
				  forma.setTxtFechaPago(Fechas.strFormateaFechaC(cobro.getCobros().getFechaCobro()));
				  forma.setTxtImporte( String.valueOf(cobro.getDetCobros().getImpCobro()));
				  if(cobro.getOperaciones() != null)
				  {
					  forma.setTxtContrato(cobro.getOperaciones().getNumeroContrato());
				  }
				  forma.setCboAbono(String.valueOf(cobro.getDetCobros().getCatTipoAplicacionCobro().getIdTipoAplicacionCobro()));  
			  }
		  }
	    }
	}
	
	@SuppressWarnings("deprecation")
	public void borrarDatos(Object obj)
	{
		PagosManualesForm forma = (PagosManualesForm)obj;
		forma.setBean(new PagoManualBean());
		forma.getBean().setVc(new VwCobros());
		forma.getBean().getVc().setIdDetCobro(Parser.mkLong (forma.getHdmodif()));
		//List <VwCobros> lstCobros = vwCobrosExtDAO.consulta2(vwCobros);
		for(VwCobros vc : vwCobrosExtDAO.consulta(forma.getBean().getVc()))
		{
			//vwCobros = lstCobros.get(0);
			forma.getBean().setDetCobro(detCobrosDAO.findById(vc.getDetCobros().getIdDetCobro()));
			if(forma.getBean().getDetCobro() == null)
				return;
			if(detCobrosDAO.getCobros(forma.getBean().getDetCobro().getIdDetCobro()) < 2)
				forma.getBean().setCobro(forma.getBean().getDetCobro().getCobros());
		}
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {
			detCobrosDAO.delete(forma.getBean().getDetCobro());
			if(forma.getBean().getCobro() != null)
			{
				session.flush();
				cobrosDAO.delete(forma.getBean().getCobro());
			}
			tx.commit();
			forma.setMsg("El Registro se ha Borrado Satisfactoriamente...");
		} catch (Exception e) {
			tx.rollback();
			catalogaError(e);
			//e.printStackTrace();
		} finally {
			session.close();
		}		
	    //cargaCombos(obj);
	    limpia(forma, false);
	}

	
	public LectorExcel<CargaMasivaPagoCobrosBean> getLectorExcel() {
		return lectorExcel;
	}

	public void setLectorExcel(LectorExcel<CargaMasivaPagoCobrosBean> lectorExcel) {
		this.lectorExcel = lectorExcel;
	}

	public ArchivosService getArchivosManejador() {
		return archivosManejador;
	}

	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}

	public SiafaDAO getSiafaDAO() {
		return siafaDAO;
	}

	public void setSiafaDAO(SiafaDAO siafaDAO) {
		this.siafaDAO = siafaDAO;
	}

	public FilterService getFilterService() {
		return filterService;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
	
	
}
