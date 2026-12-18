package finanmadrid.dominio.procesos.cobros;

import hildebrando.framework.logging.Logger;
import hildebrando.framework.util.Fechas;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.struts.util.LabelValueBean;
import org.fmm.dao.HibernateSessionFactory;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.beans.procesos.cobros.DomiciliadoBean;
import finanmadrid.beans.procesos.cobros.GeneraDomiciliadoBean;
import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.Manejador;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.decora.OperaDeco;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.procesos.cobros.GeneraDomiciliadoForm;
import finanmadrid.persistencia.ext.dao.BitacoraArchivoDomExtDAO;
import finanmadrid.persistencia.ext.dao.ConstantesArchivoDomExtDAO;
import finanmadrid.persistencia.pojo.BitacoraArchivoDom;
import finanmadrid.persistencia.pojo.CatBancos;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.ConstantesArchivoDom;
import finanmadrid.persistencia.pojo.VwDatosDomicilia;
import finanmadrid.persistencia.pojo.VwNextDomicilia;

public class GeneraDomiciliadoManejador extends Manejador {
	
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

	public void generaArchivo(GeneraDomiciliadoForm bean) throws FinanMadridException {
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

	public void generaArchivoBanco(GeneraDomiciliadoForm bean) throws FinanMadridException {
		try {

			cargaConstantes(Parser.mkLong(bean.getCboBancosDomicilia()));

			bean.setConsucutivo(String.valueOf(obtenConsecutivo(bean.getCboBancosDomicilia())));

			bean.setArchivo("SB" + generaNombreArchivo(bean.getConsucutivo()) + Parametros.EXTENCION_ARCHIVO_DOM);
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

	public String crearListaBancosClt(String[] selectedBanks) {
		StringBuilder sb = new StringBuilder();
		CatalogosManejador catalogos = new CatalogosManejador();
		for (int i = 0; i < selectedBanks.length; i++) {
			 
			if (selectedBanks[i].equals("99")) {
				sb.append(catalogos.getAllBancosbyCve() );	
				return sb.toString();
			} else 	if (selectedBanks[i].equals("0")) {
//				sb.append(DataHard.getParamStr(Parametros.CVE_BANCOS_RST_DOM));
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


	public void limpiar(Object obj) throws FinanMadridException {
		try {
			cargaCombos(obj);
			limpia(obj, true);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al limpiar pantalla Genera Domiciliados");
		}

	}

	private boolean isDomable(VwDatosDomicilia vwDatos) {
		try { // regla de negocio... agregar aca si el recibo ya fue domiciliado
			if (vwDatos.getFechaExigibilidad().after(new Date()) || vwDatos.getIva() < 0 || Parser.mkDouble(vwDatos.getPrimaNeta()) < 0)
				return false;
		} catch (Exception e) {
			catalogaSiafaErrorParam(e, "error.general");
			return false;
		}
		return true;
	}

//	private DomiciliadoBean vaciaDatosConsulta(VwNextDomicilia vwDatos, String par) {
//		DomiciliadoBean domiciliadoBean = new DomiciliadoBean();
//		Double primaNeta = null;
//		try {
//			domiciliadoBean.setContrato(vwDatos.getId().getAmortizaciones().getId().getOperaciones().getNumeroContrato());			 
//			domiciliadoBean.setIdBanco(vwDatos.getId().getVwProsVehiculoCotizacion().getCotizaciones().getCatBancos().getCveBanco());							 												
//			domiciliadoBean.setCveTipoCuenta(vwDatos.getId().getVwProsVehiculoCotizacion().getCotizaciones().getCatTiposCuenta().getCveDomicilia());			 			
//			domiciliadoBean.setNumeroRecibo(vwDatos.getId().getAmortizaciones().getId().getNumeroRecibo().toString());
//			domiciliadoBean.setNumCuenta(vwDatos.getId().getVwProsVehiculoCotizacion().getCotizaciones().getNumCuenta());
//			domiciliadoBean.setFechaExigibilidad(Parser.shDate(OperaDeco.getVence(vwDatos)));
//			domiciliadoBean.setIva(OperaDeco.num2Dec(OperaDeco.getTaxes(vwDatos)) + "");
//			domiciliadoBean.setNombre(vwDatos.getId().getVwClientesProspecto().getNombre());
//			domiciliadoBean.setPaterno(vwDatos.getId().getVwClientesProspecto().getPaterno());
//			domiciliadoBean.setMaterno(vwDatos.getId().getVwClientesProspecto().getMaterno());
//			
//			primaNeta = OperaDeco.getPrimaNeta(vwDatos);
//			if(primaNeta >= 50000.00){
//				domiciliadoBean.setPrimaNeta("45000.00");
//				domiciliadoBean.setImporte("45000.00");
//			}else{
//				domiciliadoBean.setPrimaNeta(OperaDeco.num2Dec(OperaDeco.getPrimaNeta(vwDatos)) + "");
//				domiciliadoBean.setImporte(OperaDeco.num2Dec(OperaDeco.getPrimaNeta(vwDatos)) + "");
//			}
//			
//			//domiciliadoBean.setPrimaNeta(OperaDeco.num2Dec(OperaDeco.getPrimaNeta(vwDatos)) + "");
//			domiciliadoBean.setReferncia(OperaDeco.getReference(vwDatos));
//			domiciliadoBean.setReferenciaUnica(vwDatos.getId().getAmortizaciones().getId().getOperaciones().getReferenciaUnica());
//			domiciliadoBean.setRegistroPar(par);
//			domiciliadoBean.setAdjuntar("S");
//			return domiciliadoBean;
//		} catch (Exception e) {
//			catalogaError(e);
//			return null;
//		}
//	}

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
			Logger.log(Logger.ERROR, GeneraDomiciliadoManejador.class.getName() + " error:generaNombreArchivo " + e.getMessage());
		}
		return nombreArchivo.toString();
	}

	public void cargaCombos(Object obj) throws FinanMadridException {
		CatalogosManejador catalogos = new CatalogosManejador();
		GeneraDomiciliadoForm domiciliado = (GeneraDomiciliadoForm) obj;

		/* Grupo de checkboxes de Bancos */
		List<LabelValueBean> allbanks = catalogos.getlstBancosbyPropertyInCve("idBanco", obtenIdsBancos());
		allbanks.add(0, new LabelValueBean("Todos", "99") );
		allbanks.add(new LabelValueBean("Restantes...", "0"));		
		
		

		List<NombreValor> listaDatoD = catalogos.lstBancosbyPropertyIn("idBanco", obtenIdsBancosDom());
		
		if (allbanks != null && allbanks.size() > 0) {
			domiciliado.setAllBanks(allbanks);
		}		
		domiciliado.setLstTipoCuenta(catalogos.listaTipoCuentas() );		
		domiciliado.setLstCarteras(catalogos.listaCartera());
		domiciliado.setLstBancosDomicilia(listaDatoD);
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
		if (todo)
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
			Logger.log(Logger.ERROR, GeneraDomiciliadoManejador.class.getName() + " error:generaEncabezadoBanco " + e.getMessage());
			return "";
		}
		return hd.toString();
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
			Logger.log(Logger.ERROR, GeneraDomiciliadoManejador.class.getName() + " error:generaEncabezado " + e.getMessage());
			return "";
		}
		return encabezado;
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
			catalogaError(e);
			Logger.log(Logger.ERROR, GeneraDomiciliadoManejador.class.getName() + " error:armaArchivo " + e.getMessage());
		} catch (Exception e) {
			catalogaError(e);
			Logger.log(Logger.ERROR, GeneraDomiciliadoManejador.class.getName() + " error:armaArchivo " + e.getMessage());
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
			Logger.log(Logger.ERROR, GeneraDomiciliadoManejador.class.getName() + " error:generaDetalle " + e.getMessage());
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
			catalogaError(e);
			Logger.log(Logger.ERROR, GeneraDomiciliadoManejador.class.getName() + " error:generaDetalle " + e.getMessage());
			return false;
		}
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
			Logger.log(Logger.ERROR, GeneraDomiciliadoManejador.class.getName() + " error:generaDetalle " + e.getMessage());
			return "";
		}
		return sumario;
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
			Logger.log(Logger.ERROR, GeneraDomiciliadoManejador.class.getName() + " error:guardaBitacora " + e.getMessage());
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
			Logger.log(Logger.ERROR, GeneraDomiciliadoManejador.class.getName() + " error:llenaBitacora " + e.getMessage());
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

	public List<Long> obtenIdsBancos() {
		String[] idsBancos = Parametros.ID_BANCOS_DOMICILIA_CLIENTE.split(",");
		List<Long> bancos = new ArrayList<Long>();
		for (int i = 0; i < idsBancos.length; i++) {
			bancos.add(Parser.mkLong(idsBancos[i]));
		}
		return bancos;
	}

	public List<Long> obtenIdsBancosDom() {
		String[] idsBancos = Parametros.ID_BANCOS_DOMICILIA.split(",");
		List<Long> bancos = new ArrayList<Long>();
		for (int i = 0; i < idsBancos.length; i++) {
			bancos.add(Parser.mkLong(idsBancos[i]));
		}
		return bancos;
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
}