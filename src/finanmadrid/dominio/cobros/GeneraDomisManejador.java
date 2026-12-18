package finanmadrid.dominio.cobros;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.util.LabelValueBean;
import org.fmm.dao.HibernateSessionFactory;
import org.fmm.logger.RegistroTiempos;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Order;

import finanmadrid.beans.procesos.cobros.DomiciliadoBean;
import finanmadrid.beans.procesos.cobros.GeneraDomiciliadoBean;
import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.ICatalogaError;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.decora.OperaDeco;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.procesos.cobros.Parametros;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.procesos.cobros.GeneraDomiciliadoForm;
import finanmadrid.persistencia.ext.dao.BitacoraArchivoDomExtDAO;
import finanmadrid.persistencia.ext.dao.ConstantesArchivoDomExtDAO;
import finanmadrid.persistencia.filters.cobros.DomiciliadosExtSqlFilter;
import finanmadrid.persistencia.filters.cobros.DomiciliadosSqlFilter;
import finanmadrid.persistencia.pojo.BitacoraArchivoDom;
import finanmadrid.persistencia.pojo.CatBancos;
import finanmadrid.persistencia.pojo.CatTiposCuenta;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.ConstantesArchivoDom;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.FmatfTContingenciaDetalle;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwDatosDomicilia;
import finanmadrid.persistencia.pojo.VwDatosDomicilia2;
import finanmadrid.persistencia.pojo.VwNextDomicilia2;
import finanmadrid.persistencia.servicios.CatalogosService;
import finanmadrid.persistencia.servicios.FilterService;
import finanmadrid.persistencia.storeProcedure.domiciliado.MaterializaVistaSPCaller;
import hildebrando.framework.logging.Logger;
import hildebrando.framework.util.Fechas;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class GeneraDomisManejador extends SiafaManejador implements GeneraDomisService {

	private static final FmatfTContingenciaDetalle FmatfTContingenciaDetalleId = null;

	private static Log log = LogFactory.getLog(GeneraDomisManejador.class);
	
	private CatalogosService catalogosService;
	private FilterService filterService;

	private int totalCobrados = 0;
	private int totalNoCobrados = 0;
/*
NUEVO
 * */	
	private transient GeneraDomiciliadoBean bean = new GeneraDomiciliadoBean();
	private transient final BitacoraArchivoDomExtDAO baddao = new BitacoraArchivoDomExtDAO();
	
	private int numSecuencia = 1;
	private Long impTotalO = 0L;
	
	public String[] genRDom(String cades[][], String idBancoDom, CatUsuarios user) throws FinanMadridException {
		try {
			String solve[] = { "", "", "" }; // msg, file, path
			if (user == null) {
				solve[0] = Mensajes.messages.getMessage("msg.noUser");
				return solve;
			}
			Logger.log(Logger.INFO, getClass().getName() + " user: " + user.getUsuario() + " genRDom");
			GeneraDomiciliadoForm bean = new GeneraDomiciliadoForm();
			bean.setUser(user);
			bean.setOrderList(new ArrayList<DomiciliadoBean>());
			Logger.log(Logger.INFO, getClass().getName() + " Processing records... " + cades.length);
			for (String cade[] : cades) {
				bean.getOrderList().add(mkDomBean(cade));
			}

			if (idBancoDom != null && !idBancoDom.equals("")) {
				bean.setCboBancosDomicilia(idBancoDom);
				if (bean.getCboBancosDomicilia().equals("45")) { // Scotiabank
					generaArchivoBanco(bean);
				} else if (bean.getCboBancosDomicilia().equals("2")) { // Banamex
					generaArchivo(bean);
				}
			} else {
				solve[0] = Mensajes.messages.getMessage("msg.noBankSelection");
				return solve;
				// Mensaje que debe seleccionar un banco para domiciliar
			}

			if (Parser.isCad(bean.getPath())) {
				solve[2] = bean.getPath();
			}
			if (Parser.isCad(bean.getArchivo())) {
				solve[1] = bean.getArchivo();
			}
			if (Parser.isCad(bean.getMsg())) {
				solve[0] = bean.getMsg();
			}
			Logger.log(Logger.INFO, getClass().getName() + "------ Records processed -----  ");
			return solve;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al obtener domiciliado");
		}
	}

	/**
	 * Creates DomiciliadoBean from from table, taking checked records.
	 * 
	 * @param cade
	 * @return
	 */
	public DomiciliadoBean mkDomBean(String cade[]) {
		DomiciliadoBean bean = new DomiciliadoBean();
		if (cade.length > 0)
			bean.setAdjuntar(cade[0]);
		if (cade.length > 1)
			bean.setNumeroRecibo(cade[1]);
		if (cade.length > 2)
			bean.setFechaExigibilidad(cade[2]);
		if (cade.length > 3)
			bean.setPrimaNeta(cade[3]);
		if (cade.length > 4)
			bean.setIva(cade[4]);
		if (cade.length > 5)
			bean.setNumCuenta(cade[5]);
		if (cade.length > 6)
			bean.setCveTipoCuenta(cade[6]);
		if (cade.length > 7)
			bean.setNombre(cade[7]);
		if (cade.length > 8)
			bean.setPaterno(cade[8]);
		if (cade.length > 9)
			bean.setMaterno(cade[9]);
		if (cade.length > 10)
			bean.setReferenciaUnica(cade[10]);
		if (cade.length > 11)
			bean.setContrato(cade[11]);
		if (cade.length > 12)
			bean.setIdBanco(cade[12]);
		if (cade.length > 13)
			bean.setReferncia(cade[13]);
		return bean;
	}

	public void cargar(Object obj) throws FinanMadridException {
		try {
			cargaCombos(obj);
			limpia(obj, true);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al cargar pantalla Genera Domiciliados");
		}
	}

	public void generaArchivo(GeneraDomiciliadoForm bean) throws FinanMadridException {//por RDomBean
		try {
			cargaConstantes(Parser.mkLong(bean.getCboBancosDomicilia()));
			bean.setConsucutivo(String.valueOf(obtenConsecutivo(bean.getCboBancosDomicilia())));
			bean.setArchivo(generaNombreArchivo(bean.getConsucutivo()) + Parametros.EXTENCION_ARCHIVO_DOM);
			if (bean.getArchivo() != null) {//genera consolidado 
				if (guardaBitacora(bean) && generaDetalle(bean)) {
					bean.setMuestraGuardar("S");
					bean.setPath(Parametros.PATH_DOMICILIADO_SD);
				}
			}
			cargaCombos(bean);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar archivo Domiciliados");
		}
	}
	
	public void generaArchivoCECOBAN(GeneraDomiciliadoForm bean) throws FinanMadridException {
		try {
			cargaConstantes(Parser.mkLong(bean.getCboBancosDomicilia()));
			bean.setConsucutivo(String.valueOf(obtenConsecutivo(bean.getCboBancosDomicilia())));
			bean.setArchivo(generaNombreArchivoCcoban(bean.getConsucutivo()) + Parametros.EXTENCION_ARCHIVO_DOM_CECOBAN);
			
			 List<DomiciliadoBean> ListaFinal = new ArrayList() ;
			 boolean excepcion= false;
			String registros[] = bean.getDatosSeleccionados().split("&");
			for (DomiciliadoBean regLista: bean.getOrderList()){//barre los elementos de la consulta
				excepcion= false;
				for(int i = 0; i<registros.length;i++){			//barre los elementos de los modificados
					String elementos[] =registros[i].split("_");
					if(elementos.length == 4){
						//si coinciden los elemeto de los dos listados
						if(regLista.getContrato().equals(elementos[0]) && //contrato
								regLista.getNumeroRecibo().equals(elementos[1]) ){//recibo
							
							if( elementos[3].indexOf("M")!= -1){//operacion, 				//si se modifica se actualiza el monto
//								Double importePantalla = new Double(elementos[2]);//monto
								regLista.setPrimaNeta(elementos[2]);
//								rompe con el for de los modificados
								break;
							}else{
//								rompe con el for de los modificados
								excepcion= true;
								break;
							}
								
						} 
						
					}
				}
				if(!excepcion)
					ListaFinal.add(regLista);
			}
			bean.setOrderList(ListaFinal);
			
			if (bean.getArchivo() != null) {//genera consolidado 
				if (guardaBitacora(bean) && generaDetalleCECOBAN(bean)) {
					bean.setMuestraGuardar("S");
					bean.setPath(Parametros.PATH_DOMICILIADO_SD);
				}
			}
			cargaCombos(bean);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar archivo Domiciliados");
		}
	}
	public void generaArchivo2(GeneraDomiciliadoForm bean) throws FinanMadridException {
		try {
			cargaConstantes(Parser.mkLong(bean.getCboBancosDomicilia()));
			bean.setConsucutivo(String.valueOf(obtenConsecutivo(bean.getCboBancosDomicilia())));
			bean.setArchivo(generaNombreArchivo(bean.getConsucutivo()) + Parametros.EXTENCION_ARCHIVO_DOM);
			
			 List<DomiciliadoBean> ListaFinal = new ArrayList() ;
			 boolean excepcion= false;
			String registros[] = bean.getDatosSeleccionados().split("&");
			for (DomiciliadoBean regLista: bean.getOrderList()){//barre los elementos de la consulta
				excepcion= false;
				for(int i = 0; i<registros.length;i++){			//barre los elementos de los modificados
					String elementos[] =registros[i].split("_");
					if(elementos.length == 4){
						//si coinciden los elemeto de los dos listados
						if(regLista.getContrato().equals(elementos[0]) && //contrato
								regLista.getNumeroRecibo().equals(elementos[1]) ){//recibo
							
							if( elementos[3].indexOf("M")!= -1){//operacion, 				//si se modifica se actualiza el monto
//								Double importePantalla = new Double(elementos[2]);//monto
								regLista.setPrimaNeta(elementos[2]);
//								rompe con el for de los modificados
								break;
							}else{
//								rompe con el for de los modificados
								excepcion= true;
								break;
							}
								
						} 
						
					}
				}
				if(!excepcion)
					ListaFinal.add(regLista);
			}
			bean.setOrderList(ListaFinal);
			
			if (bean.getArchivo() != null) {//genera consolidado 
				if (guardaBitacora(bean) && generaDetalle(bean)) {
					bean.setMuestraGuardar("S");
					bean.setPath(Parametros.PATH_DOMICILIADO_SD);
				}
			}
			cargaCombos(bean);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar archivo Domiciliados");
		}
	}

	public void generaArchivoBanco(GeneraDomiciliadoForm bean) throws FinanMadridException {
		try {

			cargaConstantes(Parser.mkLong(bean.getCboBancosDomicilia()));

			bean.setConsucutivo(String.valueOf(obtenConsecutivo(bean.getCboBancosDomicilia())));

			bean.setArchivo("SB" + generaNombreArchivo(bean.getConsucutivo()) + Parametros.EXTENCION_ARCHIVO_DOM);
			
			List<DomiciliadoBean> ListaFinal = new ArrayList() ;
			 boolean excepcion= false;
			String registros[] = bean.getDatosSeleccionados().split("&");
			for (DomiciliadoBean regLista: bean.getOrderList()){//barre los elementos de la consulta
				excepcion= false;
				for(int i = 0; i<registros.length;i++){			//barre los elementos de los modificados
					String elementos[] =registros[i].split("_");
					if(elementos.length == 4){
						//si coinciden los elemeto de los dos listados
						if(regLista.getContrato().equals(elementos[0]) && //contrato
								regLista.getNumeroRecibo().equals(elementos[1]) ){//recibo
							
							if( elementos[3].indexOf("M")!= -1){//operacion, 				//si se modifica se actualiza el monto
								regLista.setPrimaNeta(elementos[2]);
//								rompe con el for de los modificados
								break;
							}else{
//								rompe con el for de los modificados
								excepcion= true;
								break;
							}
								
						} 
						
					}
				}
				if(!excepcion)
					ListaFinal.add(regLista);
			}
			bean.setOrderList(ListaFinal);
			
			if (bean.getArchivo() != null) {
				if (guardaBitacora(bean) && armaArchivo(bean)) {
					bean.setMuestraGuardar("S");
					bean.setPath(Parametros.PATH_DOMICILIADO_SD);
				}
			}
			cargaCombos(bean);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar archivo Domiciliados");
		}
	}

	public String crearListaBancosClt(String[] selectedBanks) throws FinanMadridException {
		StringBuilder sb = new StringBuilder();
		CatalogosManejador catalogos = new CatalogosManejador();
		for (int i = 0; i < selectedBanks.length; i++) {
			 
			if (selectedBanks[i].equals("99")) {
				List<CatBancos> listaDato;
				try {
					listaDato = (List<CatBancos>) catalogosService.findCatalog(CatBancos.class);
				} catch (FinanMadridException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
					throw new FinanMadridException("Error al generar archivo Domiciliados");
				}
				CatBancos element = null;
				for (int j = 0; j < listaDato.size(); j++ ){		
					element = listaDato.get(j);
					sb.append("'" + element.getCveBanco() + "'");					
					if (j < listaDato.size() - 1) {
						sb.append(", ");
					}					
				}
				
				return sb.toString();
			} else 	if (selectedBanks[i].equals("0")) {
				sb.append(ParametrosSistema.obtenerValor(IndiceParametros.CVE_BANCOS_RST_DOM));
				
			} else {
				sb.append("'" + selectedBanks[i] + "'");
			}			
			if (i < selectedBanks.length - 1) {
				sb.append(", ");
			}
		}
		return sb.toString();
	}

	public void consultar(GeneraDomiciliadoForm forma) throws FinanMadridException {
		try {
			forma.setOrderList(null);
			cargaCombos(forma);
			consultaDatosDomiciliar(forma);
			forma.setCheckboxExc("S");
			forma.setMuestraGenerar("S");

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar en pantalla Genera Domiciliados");
		}
	}

	public void limpiar(Object obj) throws FinanMadridException {
		try {
			cargaCombos(obj);
			limpia(obj, true);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al limpiar pantalla Genera Domiciliados");
		}

	}

	private boolean isDomable2(VwDatosDomicilia2 vwDatos) {
		try { // regla de negocio... agregar aca si el recibo ya fue domiciliado
			if (vwDatos.getFechaExigibilidad().after(new Date()) || vwDatos.getIva() < 0 || Parser.mkDouble(vwDatos.getPrimaNeta()) < 0)
				return false;
		} catch (Exception e) {
//			catalogaSiafaErrorParam(e, "error.general");
			return false;
		}
		return true;
	}
	
	private List<DomiciliadoBean> domiciliaOrd(Date fechaIni, Date fechaFin, String lstBC,String operacion, VwDatosDomicilia vwDatos) {
		RegistroTiempos tiempo= null;
		if (operacion.equals("Consultar")||
				operacion.equals("ConsGenera")){
			tiempo = new RegistroTiempos("PROCESOS_GENERACION_DOMICILIADO","SProcedure");
			tiempo.start();
			try {
				MaterializaVistaSPCaller materializaVistaSPCallerDom = new MaterializaVistaSPCaller(Parametros.VW_DOMICILIA);
				ejecutarSP(materializaVistaSPCallerDom);
				
				MaterializaVistaSPCaller materializaVistaSPCallerMora = new MaterializaVistaSPCaller(Parametros.VW_MORATORIO);
				ejecutarSP(materializaVistaSPCallerMora);
			} catch (Exception e) {
				// TODO: handle exception
			}
			tiempo.detener();
			tiempo.imprimir();
		}
		
		try {
			tiempo = new RegistroTiempos("PROCESOS_GENERACION_DOMICILIADO","CONSULTA");
			
			List<DomiciliadoBean> lst = new ArrayList<DomiciliadoBean>();
			int i = 1;
			
			lst.clear();
			DomiciliadosSqlFilter filter = new DomiciliadosSqlFilter( fechaIni,  fechaFin,  vwDatos, lstBC);;
			
			List<VwDatosDomicilia2> lista = (List<VwDatosDomicilia2>) filterService.findBySqlFilter(filter);		
			for (VwDatosDomicilia2 vwDatosDomicilia : lista) {
				if(vwDatosDomicilia.getPrimaNeta()!=null){
					
					String pesosDomiParam = ParametrosSistema.obtenerValor(IndiceParametros.PESOS_DOMICILIADO);
					if(new Double(vwDatosDomicilia.getPrimaNeta()) < new Double(pesosDomiParam)){
						Logger.log(Logger.INFO, getClass().getName() + "--- CONTRATO OMITIDO POR NO ALCANZAR MONTO MINIMO---  "+ vwDatosDomicilia.getReferencia() );
						continue;
					}	
				}
				if (!isDomable2(vwDatosDomicilia))
					continue;
				
				lst.add(vaciaDatosConsulta2(vwDatosDomicilia, (i % 2 == 0 ? "2" : "1")));
				
				
//				FmatfTContingenciaDetalleId id=		new   FmatfTContingenciaDetalleId((short) 1,vwDatosDomicilia.getId().getIdOper().intValue());
//				FmatfTContingenciaDetalle contratoConvenio= (FmatfTContingenciaDetalle) this.findById(id, FmatfTContingenciaDetalle.class);
//				//no tiene beneficio, se agrega a los domiciliados
//				if(contratoConvenio==null){ 
//					lst.add(vaciaDatosConsulta2(vwDatosDomicilia, (i % 2 == 0 ? "2" : "1")));
//					System.out.println("SE agrega el contrato sin beneficio :" +vwDatosDomicilia.getContrato() +"a domiciliados");
//				}else{//tiene beneficio, 
//					//Si la fecha fin de la tabla detallle es mayor  a la fecha de exigibilidad del recibo no se domicilia
//					Date fechaFinRecibo = FechaUtil.sumarDias(vwDatosDomicilia.getFechaExigibilidad(), -1);
//					System.out.println("Contrato con beneficio:\t"+vwDatosDomicilia.getContrato());
//					System.out.println("Fechafinrecibo:\t\t" +fechaFinRecibo);
//					System.out.println("FechainicioBenef:\t\t"+ contratoConvenio.getFechaInicio());
//					System.out.println("FechaFinBenef:\t\t"+contratoConvenio.getFechaFin());
//					
//					if(FechaUtil.mismoDia(fechaFinRecibo, contratoConvenio.getFechaInicio()) ||
//							FechaUtil.anterior(contratoConvenio.getFechaInicio(), fechaFinRecibo) ){
//						System.out.println("Fecha recibo es mayor a inicio");
//						if(
//							FechaUtil.mismoDia(fechaFinRecibo, contratoConvenio.getFechaFin()) ||
//							FechaUtil.anterior( fechaFinRecibo,contratoConvenio.getFechaFin())
//						)
//						System.out.println("No se domicilia el contrato :" +vwDatosDomicilia.getContrato() +"al archivo por beneficio");
//					}
//					else{
//						System.out.println("SI se domicilia el contrato :" +vwDatosDomicilia.getContrato() );
//						lst.add(vaciaDatosConsulta2(vwDatosDomicilia, (i % 2 == 0 ? "2" : "1")));
//					}
//				}
				
				i++;
			}
			tiempo.detener();
			tiempo.imprimir();
			
			return lst;
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println(e.getMessage());
//			catalogaSiafaErrorParam(e, "error.general");
			return new ArrayList<DomiciliadoBean>();
		}
	}

	private List<DomiciliadoBean> domiciliaNext(VwDatosDomicilia vwDatos, String listaBancos) {
		
		List<DomiciliadoBean> lst = new ArrayList<DomiciliadoBean>();
		int i = 1;
		
		DomiciliadosExtSqlFilter filter = new DomiciliadosExtSqlFilter(vwDatos,listaBancos ); 
		DomiciliadoBean domiciliadoBean = null;		
		
		try {
			List<VwNextDomicilia2> lista = (List<VwNextDomicilia2>) filterService.findBySqlFilter(filter);		
			for (VwNextDomicilia2 vwDatosDomicilia : lista) {
				if(vwDatosDomicilia.getSaldoAmortiza()!=null){
					String pesosDomParam = ParametrosSistema.obtenerValor(IndiceParametros.PESOS_DOMICILIADO);
					if(vwDatosDomicilia.getSaldoAmortiza() < new Double(pesosDomParam)){
						System.out.print(vwDatosDomicilia.getSaldoAmortiza());
						continue;
					}
				}
				domiciliadoBean = vaciaDatosConsulta(vwDatosDomicilia, (i % 2 == 0 ? "2" : "1"));				
				if ( domiciliadoBean != null){					
					lst.add(domiciliadoBean);
					i++;
				}		
				
			}
		
		} catch (Exception e){
			Logger.log(Logger.INFO, getClass().getName() + e.getMessage() );
		}
		return lst;
	}
	
	private void consultaDatosDomiciliar(GeneraDomiciliadoForm vo) {
		List<DomiciliadoBean> lst = new ArrayList<DomiciliadoBean>();
		VwDatosDomicilia vwDatos = llenaVwDatosDomiciliaId(vo);
		String listaBancos ="";
		try {
			listaBancos = crearListaBancosClt(vo.getSelectedBanksList());
		} catch (FinanMadridException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			Logger.log(Logger.ERROR, GeneraDomisManejador.class.getName() + " error:consulta" + e.getMessage());
		}
		if (vwDatos.getEsRia().equals("A")) {
			lst = domiciliaNext(vwDatos, listaBancos);//busqueda 1
			if(lst!= null)
				Logger.log(Logger.INFO,getClass().getName() +"-Ejecuta consulta adelantados con: " + lst.size() + " registros.");
		} else {//busqueda 2
			lst = domiciliaOrd(Parser.mkDate(vo.getTxtFechaExIni()), Parser.mkDate(vo.getTxtFechaExFin()),listaBancos, vo.getOp(), vwDatos);
			if(lst!= null)
				Logger.log(Logger.INFO,getClass().getName() + "-Ejecuta consulta ordinarios con: " + lst.size() + " registros.");
		}
		//Collections.sort(lst);
		vo.setOrderList(lst);
		vo.setNumReg(lst.size() + "");
	}
	

	private DomiciliadoBean vaciaDatosConsulta(VwNextDomicilia2 vwDatos, String par) {
		DomiciliadoBean domiciliadoBean = new DomiciliadoBean();
		Double primaNeta = null;
		try {
			domiciliadoBean.setContrato(vwDatos.getContrato());			 
			domiciliadoBean.setIdBanco(vwDatos.getCveBanco());							 												
			domiciliadoBean.setCveTipoCuenta(vwDatos.getCveDomicilia());			 			
			domiciliadoBean.setNumeroRecibo(vwDatos.getId().getNumeroRecibo().toString());
			domiciliadoBean.setNumCuenta(vwDatos.getNumCuenta());
			domiciliadoBean.setFechaExigibilidad(vwDatos.getFecha_fin());
			domiciliadoBean.setIva(OperaDeco.num2Dec(OperaDeco.getTaxes(vwDatos)) + "");
			domiciliadoBean.setNombre(vwDatos.getNombre()==null?"":vwDatos.getNombre());
			domiciliadoBean.setPaterno(vwDatos.getPaterno()==null?"":vwDatos.getPaterno());
			domiciliadoBean.setMaterno(vwDatos.getMaterno()==null?"":vwDatos.getMaterno());
			
			domiciliadoBean.setNomCompleto( domiciliadoBean.getNombre() + " "+ domiciliadoBean.getPaterno() +" " + domiciliadoBean.getMaterno()	);
			
			primaNeta = OperaDeco.getPrimaNeta(vwDatos);
			if(primaNeta >= 50000.00){
				domiciliadoBean.setPrimaNeta("45000.00");
				domiciliadoBean.setImporte("45000.00");
			}else{
				domiciliadoBean.setPrimaNeta(OperaDeco.num2Dec(OperaDeco.getPrimaNeta(vwDatos)) + "");
				domiciliadoBean.setImporte(OperaDeco.num2Dec(OperaDeco.getPrimaNeta(vwDatos)) + "");
			}
			
			//domiciliadoBean.setPrimaNeta(OperaDeco.num2Dec(OperaDeco.getPrimaNeta(vwDatos)) + "");
			domiciliadoBean.setReferncia(OperaDeco.getReference(vwDatos));
			domiciliadoBean.setReferenciaUnica(vwDatos.getReferenciaUnica());
			domiciliadoBean.setRegistroPar(par);
			domiciliadoBean.setAdjuntar("S");
			return domiciliadoBean;
		} catch (Exception e) {
//			catalogaError(e);
			return null;
		}
	}
	private DomiciliadoBean vaciaDatosConsulta2(VwDatosDomicilia2 vwDatos, String par) {
		DomiciliadoBean bean = new DomiciliadoBean();
		Double primaNeta = null;
		try {
			bean.setContrato(vwDatos.getContrato());
			bean.setNumeroRecibo(vwDatos.getId().getNumeroRecibo().toString());
			
			if (vwDatos.getCveBanco() != null && !vwDatos.getCveBanco().isEmpty()) {
				bean.setIdBanco(vwDatos.getCveBanco());
			}
				if (vwDatos.getCveTipoCuenta() != null ) {
					bean.setCveTipoCuenta(vwDatos.getCveTipoCuenta().toString());
				}
				bean.setNumCuenta(vwDatos.getNumCuenta());
			
			bean.setFechaExigibilidad(Parser.shDate(vwDatos.getFechaExigibilidad()));
			bean.setIva(vwDatos.getIva().toString());
			bean.setNombre(vwDatos.getNombre());
			bean.setPaterno(vwDatos.getPaterno());
			bean.setMaterno(vwDatos.getMaterno());
			bean.setNomCompleto(bean.getNombre() + " " +bean.getPaterno() + " " + bean.getMaterno());
			
			primaNeta = Double.parseDouble(vwDatos.getPrimaNeta());
			if(primaNeta >= 50000.00){
				bean.setPrimaNeta("45000.00");
				bean.setImporte("45000.00");
			}else{
				bean.setPrimaNeta(vwDatos.getPrimaNeta());
				bean.setImporte(vwDatos.getPrimaNeta());
			}
			
			bean.setReferncia(vwDatos.getReferencia());
			bean.setReferenciaUnica(vwDatos.getReferenciaUnica());
			bean.setRegistroPar(par);
			bean.setAdjuntar("S");
			return bean;
		} catch (Exception e) {
//			catalogaError(e);
			return null;
		}
	}

	
	private VwDatosDomicilia llenaVwDatosDomiciliaId(GeneraDomiciliadoForm forma) {
		VwDatosDomicilia dato = new VwDatosDomicilia();
		dato.setContrato(forma.getTxtContrato());
		Cotizaciones cot = new Cotizaciones();
		CatTiposCuenta ctc = new CatTiposCuenta();
		cot.setCatTiposCuenta(ctc);
		 
		dato.setCotizaciones(cot);

		
		if (Parser.isCad(forma.getCboBancosCliente())) { // TODO: Bancos cliente
			dato.getCotizaciones().setCatBancos(new CatBancos(forma.getCboBancosCliente()));
		}

		if (Parser.isCad(forma.getCboCartera())) {
			dato.setIdPropietario(Parser.mkLong(forma.getCboCartera()));
		}

		dato.setVwClientesProspecto(new VwClientesProspecto());
		dato.getVwClientesProspecto().setNombre(forma.getTxtNombre());
		dato.getVwClientesProspecto().setPaterno(forma.getTxtPaterno());
		dato.getVwClientesProspecto().setMaterno(forma.getTxtMaterno());
		dato.setEsRia(forma.getCboRIA());		
		if ( forma.getCboTipoCuenta() != null && !forma.getCboTipoCuenta().equals("") ){
			Long idTipoCuenta = new Long(forma.getCboTipoCuenta());		
			dato.getCotizaciones().getCatTiposCuenta().setCveTipoCuenta(idTipoCuenta);  			
		}		
		return dato;
	}
	
	public String generaNombreArchivo(String consecutivo) {
		StringBuilder nombreArchivo = new StringBuilder();
		// metodo para nombre archivo Banamex
		try {
			nombreArchivo.append(Parametros.IDENTIFICADOR_ARCHIVO_DOM);
			nombreArchivo.append(Fechas.strGetAnio(new Date()).substring(2, 4));
			nombreArchivo.append(Fechas.strGetMes(new Date()));
			nombreArchivo.append(Fechas.strGetDia(new Date()));
			if (bean.getENC() != null) {
				nombreArchivo.append(Parser.rpad(bean.getENC().getConstante(), ' ', bean.getENC().getLongitud().intValue()));
			}
			nombreArchivo.append(Parser.lpad(consecutivo, '0', bean.getETR().getLongitud().intValue()));
		} catch (Exception e) {
			Logger.log(Logger.ERROR, GeneraDomisManejador.class.getName() + " error:generaNombreArchivo " + e.getMessage());
		}
		return nombreArchivo.toString();
	}
	public String generaNombreArchivoCcoban(String consecutivo) {
		StringBuilder nombreArchivo = new StringBuilder();
		// metodo para nombre archivo Banamex
		try {
			nombreArchivo.append(Parametros.IDENTIFICADOR_ARCHIVO_DOM_CECOBAN);
			nombreArchivo.append(Fechas.strGetDia(new Date()));
//			if (bean.getENC() != null) {
//				nombreArchivo.append(Parser.rpad(bean.getENC().getConstante(), ' ', bean.getENC().getLongitud().intValue()));
//			}
			nombreArchivo.append(Parser.lpad(consecutivo, '0', bean.getETR().getLongitud().intValue()));
		} catch (Exception e) {
			Logger.log(Logger.ERROR, GeneraDomisManejador.class.getName() + " error:generaNombreArchivo " + e.getMessage());
		}
		return nombreArchivo.toString();
	}
	public void cargaCombos(Object obj) throws FinanMadridException {
		
		GeneraDomiciliadoForm domiciliado = (GeneraDomiciliadoForm) obj;

		/* Grupo de checkboxes de Bancos */
		List<LabelValueBean> allbanks = new ArrayList<LabelValueBean>();
		List<CatBancos> listaDato  = (List<CatBancos>) catalogosService.findCatalog(CatBancos.class,true,"idBanco",1L,2L,3L,4L,45L);

		for (CatBancos element : listaDato) {			
			allbanks.add( new LabelValueBean(element.getDescripcion(), element.getCveBanco()) );
		}
		
		allbanks.add(0, new LabelValueBean("Todos", "99") );
		allbanks.add(new LabelValueBean("Restantes...", "0"));		
		
		
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		List<CatBancos> listaDato2  = (List<CatBancos>) catalogosService.findCatalog(CatBancos.class,true,"idBanco",2L,45L,76L);
		for (CatBancos bank : listaDato2) {
			listaDatos.add(new NombreValor(bank.getDescripcion(), bank.getIdBanco().toString()));
		}
		Parser.orderLNV(listaDatos, true);
		
		if (allbanks != null && allbanks.size() > 0) {
			domiciliado.setAllBanks(allbanks);
		}		
		
		
		List<NombreValor> listaTipoCuentas = new ArrayList<NombreValor>();
		List<CatTiposCuenta> listaCuenta  = (List<CatTiposCuenta>) catalogosService.findCatalog(CatTiposCuenta.class);
		for (CatTiposCuenta element : listaCuenta) {
			listaTipoCuentas.add(new NombreValor(element.getDescripcion(), element.getCveTipoCuenta().toString()));
		}
		Parser.orderLNV(listaTipoCuentas, true);
		
		domiciliado.setLstTipoCuenta(listaTipoCuentas);
		
		List<NombreValor> listaCobros = new ArrayList<NombreValor>();
		List<FmatfTCatPropietario> carterasList = (List<FmatfTCatPropietario>)catalogosService.findCatalog(FmatfTCatPropietario.class,Order.asc("descripcion")); 
				
		for (FmatfTCatPropietario cartera : carterasList) {
			listaCobros.add(new NombreValor(cartera.getDescripcion(), cartera.getIdPropietario().toString()));
		}
		Parser.orderLNV(listaCobros, true);
		domiciliado.setLstCarteras(listaCobros);
		
		
		domiciliado.setLstBancosDomicilia(listaDatos);
		domiciliado.setLstRIA(lstRIA());
	}
	
	public void limpia(Object obj, boolean todo) {
		GeneraDomiciliadoForm forma = (GeneraDomiciliadoForm) obj;
		forma.setTxtContrato("");
		forma.setTxtNombre("");
		forma.setTxtMaterno("");
		forma.setTxtPaterno("");
		forma.setTxtFechaExIni("");
		forma.setTxtFechaExFin("");
		forma.setCboBancosCliente("");
		forma.setMuestraGuardar("");
		forma.setMuestraGenerar("");
		forma.setCheckboxExc("");
		forma.setCheckboxMod("");
		forma.setSelectedBanksList(null);
		forma.setCboRIA("");
		forma.setCboTipoCuenta("");
		if (todo){
			forma.setOrderList(null);
			forma.setArchivo("");
			forma.setPath("");
		}
			forma.setOrderList(null);
	}
	
	/**
	 * Metodo para generar encabezado de un archivo domiciliado, correspondiente
	 * a un banco
	 * 
	 * @param obj
	 * @return 
	 * 1 Tipo de Registro 
	 * 2 Número de Secuencia 
	 * 3 Código de Operación 
	 * 4 Banco Participante 
	 * 5 Sentido 
	 * 6 Servicio 
	 * 7 Número de Bloque 
	 * 8 Fecha de Presentación 
	 * 9 Código de Divisa 
	 * 10 Causa de Rechazo de Bloque 
	 * 11 Uso Futuro 
	 * 12 Razón Social del Emisor 
	 * 13 RFC del Emisor
	 * 14 Uso Futuro
	 * 
	 */
	public String generaEncabezadoBanco(String consecutivo) {
		StringBuilder hd = new StringBuilder();
		try {
			hd.append(bean.getETR().getConstante());
			hd.append(bean.getENS().getConstante());
			hd.append(bean.getECO().getConstante());
			hd.append(bean.getEBP().getConstante());
			hd.append(bean.getESN().getConstante());
			hd.append(bean.getESR().getConstante());
			hd.append(Fechas.strGetDia(new Date()));
			hd.append(Parser.lpad(consecutivo, '0', 5));
			hd.append(Fechas.strGetAnio(new Date()));
			hd.append(Fechas.strGetMes(new Date()));
			hd.append(Fechas.strGetDia(new Date()));
			hd.append(bean.getECD().getConstante());
			hd.append(bean.getECR().getConstante());
			hd.append(Parser.rpad("", ' ', bean.getEUF1()));
			hd.append(Parser.rpad(bean.getERS().getConstante(), ' ', bean.getERS().getLongitud().intValue()));
			hd.append(Parser.rpad(bean.getERFC().getConstante(), ' ', bean.getERFC().getLongitud().intValue()));
			hd.append(Parser.rpad("", ' ', bean.getEUF2()));
		} catch (Exception e) {
			Logger.log(Logger.ERROR, GeneraDomisManejador.class.getName() + " error:generaEncabezadoBanco " + e.getMessage());
			return "";
		}
		return hd.toString();
	}
	
	public boolean armaArchivo(GeneraDomiciliadoForm forma) {
		
		File fichero = new File(Parametros.PATH_DOMICILIADOS);
		fichero.mkdir();
		FileWriter writer;
		
		boolean armado = false;
		try {
			writer = new FileWriter(Parametros.PATH_DOMICILIADOS + forma.getArchivo());
			writer.write(generaEncabezadoBanco(forma.getConsucutivo()) + "\r\n");
			writer.write(generaDetalleBanco(forma.getOrderList()));
			writer.write(generaSumarioBanco(forma.getConsucutivo()));
			writer.close();
			forma.setMsg(Parametros.MSJ_EXITO_DOMICILIADO);
			armado = true;
		} catch (IOException e) {
			e.printStackTrace();
//			catalogaError(e);
			Logger.log(Logger.ERROR, GeneraDomisManejador.class.getName() + " error:armaArchivo " + e.getMessage());
		} catch (Exception e) {
//			catalogaError(e);
			Logger.log(Logger.ERROR, GeneraDomisManejador.class.getName() + " error:armaArchivo " + e.getMessage());
		}
		return armado;
	}
	
	/**
	 * 
	 * 15 Tipo de Registro 
	 * 16 Número de Secuencia 
	 * 17 Código de Operación 
	 * 18 Código de Divisa 
	 * 19 Importe de la Operación 
	 * 20 Fecha de Liquidación -- igual a 23 
	 * 21 Uso Futuro 
	 * 22 Tipo de Operación 
	 * 23 Fecha de Vencimiento -- fecha del dia de generación del archivo 
	 * 24 Banco Receptor del Cliente Usuario 
	 * 25 Tipo de Cuenta del Cliente Usuario 
	 * 26 Número de Cuenta del Cliente Usuario 
	 * 27 Nombre del Cliente Usuario 
	 * 28* Referencia del Servicio con el Emisor 
	 * 29 Nombre del Titular del Servicio 
	 * 30 Importe del IVA de la Operación 
	 * 31 Referencia Numérica del Emisor 
	 * 32 Referencia Leyenda del Emisor 
	 * 33 Motivo de Devolución 
	 * 34 Uso Futuro
	 * 
	 * @param forma
	 * @return
	 */
	public String generaDetalleBanco(List<DomiciliadoBean> registros) {

		StringBuilder hd = new StringBuilder();
		numSecuencia = 1;
		impTotalO = 0L;
		
		Date nextDate = Fechas.getFechaNextDiaHabil(new Date());
		for (DomiciliadoBean domiciliadoBean : registros) {
			if (domiciliadoBean.getAdjuntar() != null && domiciliadoBean.getAdjuntar().equals("S")) {
				hd.append(bean.getDTR().getConstante());
				hd.append(Parser.lpad(String.valueOf(++numSecuencia).trim(), '0', 7));
				hd.append(bean.getDCO().getConstante());
				hd.append(bean.getDCD().getConstante());
				hd.append(Parser.lpad(String.valueOf(domiciliadoBean.getPrimaNeta()).replace(".", ""), '0', 15));			 
				hd.append(Fechas.strGetAnio(nextDate));
				hd.append(Fechas.strGetMes(nextDate));
				hd.append(Fechas.strGetDia(nextDate));
				hd.append(Parser.rpad("", ' ', 24)); 				 
				hd.append(bean.getDTO().getConstante());
				hd.append(Fechas.strGetAnio(new Date()));
				hd.append(Fechas.strGetMes(new Date()));
				hd.append(Fechas.strGetDia(new Date()));
				hd.append(Parser.lpad(String.valueOf(domiciliadoBean.getIdBanco()).trim(), '0', 3));
				hd.append(Parser.lpad(String.valueOf(domiciliadoBean.getCveTipoCuenta()).trim(), '0', 2));
				hd.append(Parser.lpad(String.valueOf(domiciliadoBean.getNumCuenta()).trim(), '0', 20));
				hd.append(Decora.getFullName40(domiciliadoBean));
				hd.append(Parser.rpad(String.valueOf(domiciliadoBean.getReferncia()).trim(), ' ', 40));
				hd.append(Decora.getFullName40(domiciliadoBean));			 
				hd.append(Parser.lpad("0", '0', 15)); // IVA
				hd.append(bean.getDRN().getConstante());
				hd.append(Parser.rpad(bean.getDRL().getConstante(), ' ', 40));
				hd.append(bean.getDMD().getConstante());
				hd.append(Parser.rpad("", ' ', 21)); // 21 espacios
				hd.append("\r\n");
				impTotalO += Parser.mkLong(String.valueOf(domiciliadoBean.getPrimaNeta()).replace(".", ""));
			}
		}
		return hd.toString();
	}
	
	/**
	 * 35 Tipo de Registro 
	 * 36 Número de Secuencia 
	 * 37 Código de Operación 
	 * 38 Número de Bloque 
	 * 39 Número de Operaciones 
	 * 40 Importe Total Operaciones 
	 * 41 Uso Futuro 
	 * 42 Uso Futuro
	 * 
	 * @param consecutivo
	 * @return
	 */
	public String generaSumarioBanco(String consecutivo) {
		StringBuilder hd = new StringBuilder();
		try {
			hd.append(bean.getSTR().getConstante());
			hd.append(Parser.lpad(String.valueOf(++numSecuencia), '0', 7));
			hd.append(bean.getSCO().getConstante());
			hd.append(Fechas.strGetDia(new Date()));
			hd.append(Parser.lpad(consecutivo, '0', 5)); // mismo valor que el  encabezado
			hd.append(Parser.lpad(String.valueOf(numSecuencia - 2), '0', 7));
			hd.append(Parser.lpad(impTotalO.toString(), '0', 18));
			hd.append(Parser.rpad("", ' ', 17));
			hd.append(Parser.rpad("", ' ', 240));
		} catch (Exception e) {
			Logger.log(Logger.ERROR, GeneraDomisManejador.class.getName() + " error:generaDetalle " + e.getMessage());
			return "";
		}
		return hd.toString();
	}
	
	public boolean generaDetalle(Object vo) {
		GeneraDomiciliadoForm forma = (GeneraDomiciliadoForm) vo;
		try {
			File fichero = new File(Parametros.PATH_DOMICILIADOS);
			fichero.mkdir();
			FileWriter writer = new FileWriter(Parametros.PATH_DOMICILIADOS + forma.getArchivo());
			impTotalO=0L;			
			numSecuencia = 1;
			writer.write(generaEncabezado(vo) + '\r' + '\n');
			for (DomiciliadoBean domiciliadoBean : forma.getOrderList()) {
				if (domiciliadoBean.getAdjuntar() != null && domiciliadoBean.getAdjuntar().equals("S")) {
					String detalle = "";
					detalle += Parser.rpad(bean.getDTR().getConstante().trim(), ' ', bean.getDTR().getLongitud().intValue());
					detalle += Parser.lpad(String.valueOf(numSecuencia++).trim(), '0', 7);
					detalle += Parser.rpad(bean.getDCO().getConstante().trim(), ' ', bean.getDCO().getLongitud().intValue());
					detalle += Parser.rpad(bean.getDCD().getConstante().trim(), ' ', bean.getDCD().getLongitud().intValue());
					detalle += Parser.lpad(String.valueOf(domiciliadoBean.getPrimaNeta()).replace(".", ""), '0', 15);
					detalle += Fechas.strGetAnio(new Date());
					detalle += Fechas.strGetMes(new Date());
					detalle += Fechas.strGetDia(new Date());
					detalle += Parser.rpad(bean.getDCR().getConstante().trim(), ' ', bean.getDCR().getLongitud().intValue());
					detalle += Parser.rpad("", ' ', bean.getDUF1());
					detalle += Parser.rpad(bean.getDTO().getConstante().trim(), ' ', bean.getDTO().getLongitud().intValue());
					detalle += Fechas.strGetAnio(new Date());
					detalle += Fechas.strGetMes(new Date());
					detalle += Fechas.strGetDia(new Date());
					detalle += Parser.lpad(String.valueOf(domiciliadoBean.getIdBanco()).trim(), '0', 3);
					detalle += Parser.lpad(String.valueOf(domiciliadoBean.getCveTipoCuenta()).trim(), '0', 2);
					detalle += Parser.lpad(String.valueOf(domiciliadoBean.getNumCuenta()).trim(), '0', 20);
					String nombre = Decora.getFullName(domiciliadoBean);				 
					if (nombre.length() < 40) {
						nombre = Parser.rpad(nombre, ' ', 40);
					} else {
						nombre = nombre.substring(0, 40);
					}
					detalle += nombre;
					detalle += Parser.rpad(String.valueOf(domiciliadoBean.getReferncia()).trim(), ' ', 40);
					detalle += nombre;
					detalle += Parser.lpad(String.valueOf(domiciliadoBean.getIva()).replace(".", ""), '0', 15);
					detalle += Parser.rpad(bean.getDRN().getConstante().trim(), ' ', bean.getDRN().getLongitud().intValue());
					detalle += Parser.rpad(bean.getDRL().getConstante().trim(), ' ', bean.getDRL().getLongitud().intValue());
					detalle += Parser.rpad(bean.getDMD().getConstante().trim(), ' ', bean.getDMD().getLongitud().intValue());
					detalle += Parser.rpad("", ' ', bean.getDUF2());
					detalle += Parser.rpad(bean.getDDV().getConstante().trim(), ' ', bean.getDDV().getLongitud().intValue());
					detalle += Parser.rpad(bean.getDNC().getConstante().trim(), ' ', bean.getDNC().getLongitud().intValue());
					detalle += Parser.rpad(bean.getDIP().getConstante().trim(), ' ', bean.getDIP().getLongitud().intValue());
					detalle += Parser.rpad(bean.getDAB().getConstante().trim(), ' ', bean.getDAB().getLongitud().intValue());
					detalle += Fechas.strGetAnio(new Date());
					detalle += Fechas.strGetMes(new Date());
					detalle += Fechas.strGetDia(new Date());
					detalle += Parser.lpad(forma.getConsucutivo(), '0', 2);
					detalle += Parser.rpad("", ' ', bean.getREF1());
					detalle += Parser.rpad("", ' ', bean.getREF2());
					detalle += Parser.rpad("", ' ', bean.getREF3());
					detalle += Parser.rpad("", ' ', bean.getDUF3());
					writer.write(detalle + '\r' + '\n');
					impTotalO += Parser.mkLong(String.valueOf(domiciliadoBean.getPrimaNeta()).replace(".", ""));
				}
			}
			writer.write(generaSumario(vo));
			writer.close();
			forma.setMsg(Parametros.MSJ_EXITO_DOMICILIADO);
			return true;
		} catch (Exception e) {
//			catalogaError(e);
			Logger.log(Logger.ERROR, GeneraDomisManejador.class.getName() + " error:generaDetalle " + e.getMessage());
			return false;
		}
	}
	public String generaEncabezado(Object obj) {
		GeneraDomiciliadoForm forma = (GeneraDomiciliadoForm) obj;
		String encabezado = "";
		try {
			encabezado += Parser.rpad(bean.getETR().getConstante().trim(), ' ', bean.getETR().getLongitud().intValue());
			encabezado += Parser.lpad(String.valueOf(numSecuencia++).trim(), '0', 7);
			encabezado += Parser.rpad(bean.getECO().getConstante().trim(), ' ', bean.getECO().getLongitud().intValue());
			encabezado += Parser.rpad(bean.getEBP().getConstante().trim(), ' ', bean.getEBP().getLongitud().intValue());
			encabezado += Parser.rpad(bean.getESE().getConstante().trim(), ' ', bean.getESE().getLongitud().intValue());
			encabezado += Parser.rpad(bean.getESV().getConstante().trim(), ' ', bean.getESV().getLongitud().intValue());
			encabezado += Fechas.strGetDia(new Date());
			encabezado += Parser.lpad(forma.getConsucutivo(), '0', 5);
			encabezado += Fechas.strGetAnio(new Date());
			encabezado += Fechas.strGetMes(new Date());
			encabezado += Fechas.strGetDia(new Date());
			encabezado += Parser.rpad(bean.getECD().getConstante(), ' ', bean.getECD().getLongitud().intValue());
			encabezado += Parser.rpad(bean.getECR().getConstante(), ' ', bean.getECR().getLongitud().intValue());
			encabezado += Parser.rpad("", ' ', bean.getEUF1());
			encabezado += Parser.rpad(bean.getERS().getConstante(), ' ', bean.getERS().getLongitud().intValue());
			encabezado += Parser.rpad(bean.getERFC().getConstante(), ' ', bean.getERFC().getLongitud().intValue());
			encabezado += Parser.rpad("", ' ', bean.getEUF2());
			encabezado += Parser.rpad(bean.getENC().getConstante(), ' ', bean.getENC().getLongitud().intValue());
			encabezado += Parser.lpad(forma.getConsucutivo(), '0', 2);
			encabezado += Parser.rpad("", ' ', bean.getEUF3());
		} catch (Exception e) {
			Logger.log(Logger.ERROR, GeneraDomisManejador.class.getName() + " error:generaEncabezado " + e.getMessage());
			return "";
		}
		return encabezado;
	}
	
	public String generaSumario(Object obj) {
		GeneraDomiciliadoForm forma = (GeneraDomiciliadoForm) obj;
		String sumario = "";
		try {
			sumario += Parser.rpad(bean.getSTR().getConstante().trim(), ' ', bean.getETR().getLongitud().intValue());
			sumario += Parser.lpad(String.valueOf(numSecuencia++).trim(), '0', 7);
			sumario += Parser.rpad(bean.getSCO().getConstante().trim(), ' ', bean.getSCO().getLongitud().intValue());
			sumario += Fechas.strGetDia(new Date());
			sumario += Parser.lpad(forma.getConsucutivo(), '0', 5);
			sumario += Parser.lpad(String.valueOf(numSecuencia - 3).trim(), '0', 7);
			sumario += Parser.lpad(impTotalO.toString(), '0', 18);
			sumario += Parser.rpad("", ' ', bean.getSUF1());
			sumario += Parser.rpad("", ' ', bean.getSUF2());
			sumario += Parser.rpad("", ' ', bean.getSUF3());
		} catch (Exception e) {
			Logger.log(Logger.ERROR, GeneraDomisManejador.class.getName() + " error:generaDetalle " + e.getMessage());
			return "";
		}
		return sumario;
	}
	public String generaEncabezadoCecoban(Object obj) {
		GeneraDomiciliadoForm forma = (GeneraDomiciliadoForm) obj;
		String encabezado = "";
		try {
			encabezado += Parser.lpad(bean.getETR().getConstante().trim(), '0', bean.getETR().getLongitud().intValue());
			encabezado += Parser.lpad(String.valueOf(numSecuencia++).trim(), '0', 7);
			encabezado += Parser.rpad(bean.getECO().getConstante().trim(), ' ', bean.getECO().getLongitud().intValue());
			encabezado += Parser.rpad(bean.getEBP().getConstante().trim(), ' ', bean.getEBP().getLongitud().intValue());
			encabezado += Parser.rpad(bean.getESE().getConstante().trim(), ' ', bean.getESE().getLongitud().intValue());
			encabezado += Parser.rpad(bean.getESV().getConstante().trim(), ' ', bean.getESV().getLongitud().intValue());
			encabezado += Fechas.strGetDia(new Date());
			encabezado += Parser.lpad(forma.getConsucutivo(), '0', 5);
			encabezado += Fechas.strGetAnio(new Date());
			encabezado += Fechas.strGetMes(new Date());
			encabezado += Fechas.strGetDia(new Date());
			encabezado += Parser.lpad(bean.getECD().getConstante(), '0', bean.getECD().getLongitud().intValue());
			encabezado += Parser.lpad(bean.getECR().getConstante(), '0', bean.getECR().getLongitud().intValue());
			encabezado += Parser.rpad(bean.getEMO().getConstante(), ' ', bean.getEMO().getLongitud().intValue());
			
			encabezado += Parser.rpad("", ' ', 41);
			encabezado += Parser.rpad("", ' ', 345);
		} catch (Exception e) {
			Logger.log(Logger.ERROR, GeneraDomisManejador.class.getName() + " error:generaEncabezado " + e.getMessage());
			return "";
		}
		return encabezado;
	}
	public String generaSumarioCecoban(Object obj) {
		GeneraDomiciliadoForm forma = (GeneraDomiciliadoForm) obj;
		String sumario = "";
		try {
			sumario += Parser.lpad(bean.getSTR().getConstante().trim(), '0', bean.getETR().getLongitud().intValue());
			sumario += Parser.lpad(String.valueOf(numSecuencia++).trim(), '0', 7);
			sumario += Parser.rpad(bean.getSCO().getConstante().trim(), ' ', bean.getSCO().getLongitud().intValue());
			sumario += Fechas.strGetDia(new Date());
			sumario += Parser.lpad(forma.getConsucutivo(), '0', 5);
			sumario += Parser.lpad(String.valueOf(numSecuencia - 3).trim(), '0', 7);
			sumario += Parser.lpad(impTotalO.toString(), '0', 18);
			sumario += Parser.rpad("", ' ', 40);
			sumario += Parser.rpad("", ' ', 339);
		} catch (Exception e) {
			Logger.log(Logger.ERROR, GeneraDomisManejador.class.getName() + " error:generaDetalle " + e.getMessage());
			return "";
		}
		return sumario;
	}
	public boolean generaDetalleCECOBAN(Object vo) {
		GeneraDomiciliadoForm forma = (GeneraDomiciliadoForm) vo;
		try {
			File fichero = new File(Parametros.PATH_DOMICILIADOS);
			fichero.mkdir();
			//quitar mpm
//			forma.setArchivo(forma.getArchivo()+".csv");
			FileWriter writer = new FileWriter(Parametros.PATH_DOMICILIADOS + forma.getArchivo());
			impTotalO=0L;			
			numSecuencia = 1;
			int claveRastreo=1;
			Date nextDate = Fechas.getFechaNextDiaHabil(new Date());
			writer.write(generaEncabezadoCecoban(vo) + '\r' + '\n');
			for (DomiciliadoBean domiciliadoBean : forma.getOrderList()) {
				if (domiciliadoBean.getAdjuntar() != null && domiciliadoBean.getAdjuntar().equals("S")) {
					if("143".equals(domiciliadoBean.getIdBanco().trim())) {
						System.out.println("numero de cuenta CIBANCO:"+domiciliadoBean.getNumCuenta());
						continue;
					}
					String detalle = "";
//					Tipo de Registro	
					detalle += Parser.lpad(bean.getDTR().getConstante().trim(), '0', bean.getDTR().getLongitud().intValue());
//					Numero de Secuencia	
					detalle += Parser.lpad(String.valueOf(numSecuencia++).trim(), '0', 7);
//					Cód de Operación	
					detalle += Parser.rpad(bean.getDCO().getConstante().trim(), ' ', bean.getDCO().getLongitud().intValue());
//					Cód de Divisa DBP
					detalle += Parser.lpad(bean.getDCD().getConstante().trim(), '0', bean.getDCD().getLongitud().intValue());
//					Fecha de Transferencia	
					detalle += Fechas.strGetAnio(nextDate);
					detalle += Fechas.strGetMes(nextDate);
					detalle += Fechas.strGetDia(nextDate);//va un dia mas
//					Banco Presentador	
					detalle += Parser.rpad(bean.getDBP().getConstante().trim(), ' ', bean.getDBP().getLongitud().intValue());
//					Banco Receptor	
					detalle += Parser.lpad(String.valueOf(domiciliadoBean.getIdBanco()).trim(), '0', 3);//revisar dato
					
					
//					Importe de la Operación	
					detalle += Parser.lpad(String.valueOf(domiciliadoBean.getPrimaNeta()).replace(".", ""), '0', 15);
//					Uso Futuro CCEN	
					detalle += Parser.rpad("", ' ', 16);
//					Tipo de Operación
					detalle += Parser.rpad(bean.getDTO().getConstante().trim(), ' ', bean.getDTO().getLongitud().intValue());
//					Fecha de Aplicación
					detalle += Fechas.strGetAnio(new Date());
					detalle += Fechas.strGetMes(new Date());
					detalle += Fechas.strGetDia(new Date());
//					Tipo de Cta Ordenante
					detalle += Parser.rpad(bean.getDTC().getConstante().trim(), ' ', bean.getDTC().getLongitud().intValue());
//					Núm de Cta Ordenante
					detalle += Parser.lpad(bean.getDNC().getConstante().trim(), '0', bean.getDNC().getLongitud().intValue());
//					Nombre del Ordenante
					detalle += Parser.rpad(bean.getDNO().getConstante().trim(), ' ', bean.getDNO().getLongitud().intValue());
//					RFC o CURP del Ordenante
					detalle += Parser.rpad(bean.getDRF().getConstante().trim(), ' ', bean.getDRF().getLongitud().intValue());
//					Tipo de Cta del Receptor 
					detalle += Parser.rpad(domiciliadoBean.getCveTipoCuenta(), ' ', 2);	
//					Núm de Cta Receptor
					detalle += Parser.lpad(String.valueOf(domiciliadoBean.getNumCuenta()).trim(), '0', 20);
//					Nombre del Receptor	
					String nombre = Decora.getFullName(domiciliadoBean);				 
					nombre= Parser.strQuitaAcentos(nombre);
					nombre= Parser.strQuitaCarac(nombre);
					nombre= nombre.replace("-"," ");
					nombre= nombre.replace("+"," ");
					nombre= nombre.replace("&"," ");
					nombre= nombre.replace("."," ");
					nombre= nombre.replace("'"," ");
					 
					if (nombre.length() < 40) {
						nombre = Parser.rpad(nombre, ' ', 40);
					} else {
						nombre = nombre.substring(0, 40);
					}
					
					detalle += nombre;
//					RFC o CURP del Receptor	
					detalle += Parser.lpad("0000000000000000ND", ' ', 18);
//					Referencia del Servicio con el Emisor
					detalle += Parser.rpad(String.valueOf(domiciliadoBean.getReferncia()).trim(), ' ', 40);
//					Nombre del Titular del Servicio
					detalle += nombre;
//					Importe IVA de la Operación	
					detalle += Parser.lpad(String.valueOf(domiciliadoBean.getIva()).replace(".", ""), '0', 15);
//					Referencia Númerica Ordenante
					detalle += Parser.lpad(bean.getDRN().getConstante().trim(), '0', bean.getDRN().getLongitud().intValue());
//					Referencia Leyenda Ordenante	 
					detalle += Parser.rpad("DOMICILIACION CREDITO FINANMADRID", ' ', 40);
//					Clave de Rastreo	
					detalle += Parser.lpad(Parser.lpad(Parser.lpad(""+claveRastreo, '1', 7),'0',11),' ',30);
//					Motivo de Devolución
					detalle += Parser.rpad(bean.getDMD().getConstante().trim(), ' ', bean.getDMD().getLongitud().intValue());
//					Fecha Presentación Inicial
					detalle += Fechas.strGetAnio(new Date());
					detalle += Fechas.strGetMes(new Date());
					detalle += Fechas.strGetDia(new Date());
//					Uso Futuro
					detalle += Parser.rpad("", ' ', 12);
					
					writer.write(detalle + '\r' + '\n');
					impTotalO += Parser.mkLong(String.valueOf(domiciliadoBean.getPrimaNeta()).replace(".", ""));
					
					claveRastreo= claveRastreo+1;
				}
			}
			writer.write(generaSumarioCecoban(vo));
			writer.close();
			forma.setMsg(Parametros.MSJ_EXITO_DOMICILIADO);
			return true;
		} catch (Exception e) {
//			catalogaError(e);
			Logger.log(Logger.ERROR, GeneraDomisManejador.class.getName() + " error:generaDetalle " + e.getMessage());
			return false;
		}
	}
	public boolean guardaBitacora(Object obj) {
		BitacoraArchivoDom bitDom = llenaBitacora(obj);

		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {
			baddao.attachDirty(bitDom);
			tx.commit();
		} catch (Exception e) {
			tx.rollback();
			Logger.log(Logger.ERROR, GeneraDomisManejador.class.getName() + " error:guardaBitacora " + e.getMessage());
			return false;
		} finally {
			session.close();
		}
		return true;
	}
	
	public int obtenConsecutivo(String idBanco) {
		BitacoraArchivoDomExtDAO bitacoraExtDAO = new BitacoraArchivoDomExtDAO();
		Calendar c1 = Calendar.getInstance();
		c1.set(Calendar.HOUR_OF_DAY, 0);
		c1.set(Calendar.MINUTE, 0);
		Calendar c2 = Calendar.getInstance();
		c2.set(Calendar.HOUR_OF_DAY, 23);
		c2.set(Calendar.MINUTE, 59);
		c2.set(Calendar.SECOND, 59);
		return bitacoraExtDAO.consecutivo(c1.getTime(), c2.getTime(), idBanco);  		 
	}
	
	public BitacoraArchivoDom llenaBitacora(Object obj) {
		GeneraDomiciliadoForm forma = (GeneraDomiciliadoForm) obj;
		BitacoraArchivoDom bitacora = new BitacoraArchivoDom();
		try {
			bitacora.setArchivo(forma.getArchivo());
			bitacora.setAudUsuario(forma.getIdUsr());
			bitacora.setCatBancos(llenaBanco(Parser.mkLong(forma.getCboBancosDomicilia())));
			bitacora.setFechaCreacion(new Date());
			bitacora.setRuta(Parametros.PATH_DOMICILIADO);
		} catch (Exception e) {
			Logger.log(Logger.ERROR, GeneraDomisManejador.class.getName() + " error:llenaBitacora " + e.getMessage());
			return null;
		}
		return bitacora;
	}
	
	public void cargaConstantes(Long idBanco) {
		ConstantesArchivoDomExtDAO cDAO = new ConstantesArchivoDomExtDAO();		 
		bean.setENS(cDAO.findBy(llenaConstante(idBanco, "ENS")));
		bean.setESN(cDAO.findBy(llenaConstante(idBanco, "ESN")));
		bean.setESR(cDAO.findBy(llenaConstante(idBanco, "ESR")));
		bean.setETR(cDAO.findBy(llenaConstante(idBanco, "ETR")));
		bean.setECO(cDAO.findBy(llenaConstante(idBanco, "ECO")));
		bean.setEBP(cDAO.findBy(llenaConstante(idBanco, "EBP")));
		bean.setESE(cDAO.findBy(llenaConstante(idBanco, "ESE")));
		bean.setESV(cDAO.findBy(llenaConstante(idBanco, "ESV")));
		bean.setECD(cDAO.findBy(llenaConstante(idBanco, "ECD")));
		bean.setECR(cDAO.findBy(llenaConstante(idBanco, "ECR")));
		bean.setERS(cDAO.findBy(llenaConstante(idBanco, "ERS")));
		bean.setERFC(cDAO.findBy(llenaConstante(idBanco, "ERFC")));
		bean.setENC(cDAO.findBy(llenaConstante(idBanco, "ENC")));
		bean.setDTR(cDAO.findBy(llenaConstante(idBanco, "DTR")));
		bean.setDCO(cDAO.findBy(llenaConstante(idBanco, "DCO")));
		bean.setDCD(cDAO.findBy(llenaConstante(idBanco, "DCD")));
		bean.setDCR(cDAO.findBy(llenaConstante(idBanco, "DCR")));
		bean.setDTO(cDAO.findBy(llenaConstante(idBanco, "DTO")));
		bean.setDRN(cDAO.findBy(llenaConstante(idBanco, "DRN")));
		bean.setDRL(cDAO.findBy(llenaConstante(idBanco, "DRL")));
		bean.setDMD(cDAO.findBy(llenaConstante(idBanco, "DMD")));
		bean.setDDV(cDAO.findBy(llenaConstante(idBanco, "DDV")));
		bean.setDNC(cDAO.findBy(llenaConstante(idBanco, "DNC")));
		bean.setDIP(cDAO.findBy(llenaConstante(idBanco, "DIP")));
		bean.setDAB(cDAO.findBy(llenaConstante(idBanco, "DAB")));
		bean.setSTR(cDAO.findBy(llenaConstante(idBanco, "STR")));
		bean.setSCO(cDAO.findBy(llenaConstante(idBanco, "SCO")));
		
		bean.setDBP(cDAO.findBy(llenaConstante(idBanco, "DBP")));
		bean.setDTC(cDAO.findBy(llenaConstante(idBanco, "DTC")));
		bean.setDNO(cDAO.findBy(llenaConstante(idBanco, "DNO")));
		bean.setDRF(cDAO.findBy(llenaConstante(idBanco, "DRF")));
		bean.setDRE(cDAO.findBy(llenaConstante(idBanco, "DRE")));
		bean.setEMO(cDAO.findBy(llenaConstante(idBanco, "EMO")));
		
	}
	
	public ConstantesArchivoDom llenaConstante(Long idBanco, String abreviatura) {
		ConstantesArchivoDom constantesArchivoDom = new ConstantesArchivoDom();
		constantesArchivoDom.setCatBancos(llenaBanco(idBanco));
		constantesArchivoDom.setAbreviatura(abreviatura);
		return constantesArchivoDom;
	}

	public CatBancos llenaBanco(Long idBanco) {
		if (idBanco == null)
			return null;
		CatBancos catBancos = new CatBancos();
		catBancos.setIdBanco(idBanco);
		return catBancos;
	}
		

	
	public List<NombreValor> lstRIA() {
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		listaDatos.add(new NombreValor("", ""));
		listaDatos.add(new NombreValor("SI", "S"));
		listaDatos.add(new NombreValor("NO", "N"));
		listaDatos.add(new NombreValor("Adelantada", "A"));
		listaDatos.add(new NombreValor("Moratorio", "M"));
		return listaDatos;
	}
	
	
	/*
	 * ANTERIORES
	 * */
	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * finanmadrid.dominio.procesos.cobros.CobrosService#cargar(java.lang.Object
	 * )
	 */


	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * finanmadrid.dominio.procesos.cobros.CobrosService#validaGuarda(java.lang
	 * .Object)
	 */

	 
	/**
	 * validacion sintactica de datos de la forma de entrada
	 * 
	 * @param obj Forma de entrada 
	 * @return
	 */


	/** 
	 * Valid size and previous processing of the incoming file
	 * @param ccobrosForm 
	 * @return
	 */


	/** 
	 * Valida que el tamaño del archivo no sea 0 k
	 * @param obj
	 * @return
	 */

	
	
	/**
	 * lee el archivo de respuesta de cobros y obtiene un bean de cobros por cada linea. 
	 * Asignando solo el atributo de cadena archivo. Sin hacer el parser de cada linea.
	 * 
	 * @param fileName
	 * @param banco
	 * @param tipoApp
	 * @return
	 * @throws IOException
	 */

	
	/**
	 * Metodo para leer el Archivo 
	 * @param obj CargaCobrosForm
	 * @return boolean
	 * @author gerflore
	 * @since 02/08/2012
	 */

	
	/**
	 * Valida que exista la ultima linea de sumario y que incluya el numero correcto de total de registros.
	 * @param cform
	 * @return
	 */
	
	/**
	 * Catalogo de causas de devolucion
	 *  01	Cuenta inexistente
		02	Cuenta bloqueada 
		03	Cuenta cancelada
		04	Cuenta con insuficiencia de fondos
		05	Cuenta en otra divisa
		06	Cuenta no pertenece al Banco Cliente Usuario
		07	Transacción duplicada*
		08	Por orden del cliente: Orden de no pagar a ese Emisor
		09	Por orden del cliente: Importe mayor al autorizado
		10	Por orden del cliente: Cancelación del Servicio
		11	Cliente no tiene autorizado el servicio
		13	Solicitud de reverso
		99	Cuenta Correcta  en la validación de cuentas
	Genera un archivo de no cobrados en caso de que existan registros no cobrados 
	 * @param cForm
	 * @return
	 */

	
	@SuppressWarnings("unchecked")
//	private String getCausaDevDesc(String cveCausa){
//		String descCausaDev = null;
//		CatCausasDevolucionDAO dao = new CatCausasDevolucionDAO();			 
//		List<CatCausasDevolucion> causas = dao.findByCveCausaDev(cveCausa);
//		if (causas.size()  == 1){
//			CatCausasDevolucion causa = (CatCausasDevolucion) causas.get(0);
//			descCausaDev = causa.getDescripcion();
//		}
//		return descCausaDev;
//	}

//
//	private String[] verificaIndices(Object obj) {
//		CargaCobrosForm cobros = (CargaCobrosForm) obj;
//		String[] indice = new String[2];
//		int ini = 0;
//		int j = 0;
//
//		if (cobros.getCboBancos().equals(Parametros.BANAMEX)
//				&& cobros.getCboTipoArchivo().equals(Parametros.REFERENCIADO)) {
//			ini = 1;
//			j = 1;
//		} else if (cobros.getCboBancos().equals(Parametros.SCOTIA)
//				&& cobros.getCboTipoArchivo().equals(Parametros.DOMICILIADO)) {
//			ini = 1;
//			j = 1;
//		}
//		
//			
//		
//		if (cobros.getCboBancos().equals(Parametros.BANAMEX)) {
//			if (cobros.getCboTipoArchivo().equals(Parametros.REFERENCIADO)) {
//				ini = 1;
//				j = 1;
//			} else if (cobros.getCboTipoArchivo().equals(Parametros.DOMICILIADO)) {
//				ini = 0;
//				j = 0;
//			}
//		} else if (cobros.getCboBancos().equals(Parametros.BANCOMER_INGRESOS)) {
//			ini = 0;
//			j = 0;
//		} else if (cobros.getCboBancos().equals(Parametros.HSBC_INGRESOS)) {
//			ini = 0;
//			j = 0;
//		} else if (cobros.getCboBancos().equals(Parametros.SANTANDER)) {
//			ini = 0;
//			j = 0;
//		} else if (cobros.getCboBancos().equals(Parametros.SCOTIA)) {
//			ini = 0;
//			j = 0;
//		}
//		indice[0] = String.valueOf(ini);
//		indice[1] = String.valueOf(j);
//		return indice;
//	}

	
	
	/************************************************************/
	
	/**
	 * Obtiene fecha de presentacion del encabezado. 
	 * Variable AAAAMMDD Numerico de 8 en la Posicion : 24 - 31
	 * @param encabezado
	 * @return
	 */

	
	
	/**
	 * Obtiene una fecha en formato DD/MM/YYYY a apartir de la cadena que contiene la fecha en AAAAMMDD a 
	 * partir de la posicion inicial y posicion final. Contando estas posiciones en una cadena cuyo primer
	 * indice es el 1
	 * @param encabezado
	 * @param posIni
	 * @param posFin
	 * @return
	 */


	@Override
	public ICatalogaError getCatalogaError() {
		// TODO Auto-generated method stub
		return null;
	}

	public void setCatalogosService(CatalogosService catalogosService) {
		this.catalogosService = catalogosService;
	}
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
}