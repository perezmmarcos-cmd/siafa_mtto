package finanmadrid.dominio.servicios;

import hildebrando.framework.logging.Logger;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.Unmarshaller;
import javax.xml.namespace.QName;

import mapfre.services.EmisionTWClient;
import mapfre.services.EmisionTWSoap;

import org.apache.xerces.dom.ElementNSImpl;
import org.fmm.logger.RegistroTiempos;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.tempuri.wsemisiontw.emisiontw.WSTWACotiza;
import org.tempuri.wsemisiontw.emisiontw.WSTWACotizaResponse;
import org.tempuri.wsemisiontw.emisiontw.WSTWAEmite;
import org.tempuri.wsemisiontw.emisiontw.WSTWAEmiteResponse;
import org.w3c.dom.Document;

import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.beans.apertura.cotizador.CotizadorBean;
import finanmadrid.beans.apertura.solicitud.fisica.BeneficiarioBean;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.SessionManejador;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.comun.dominio.servicios.ParserXml;
import finanmadrid.constantes.AperturaConstantes.TipoPolizaCotizador;
import finanmadrid.dominio.AdminUsrManejador;
import finanmadrid.persistencia.pojo.CatModelos;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.webservices.services.Call_WS_FinanMadrid_;
import finanmadrid.webservices.services.Mapfre;

public class ServiciosManejador extends SessionManejador {	
	
	/**
	 * obtiene el monto de la poliza de un vehiculo [POLIZA DE AUTO INTERNO]
	 * @param model 
	 * @param vig plazo de la operacion
	 * @param cveEstado
	 * @param cveCiudad
	 * @param modalidad
	 * @param cveTipoVehiculo
	 * @param fFactureSeg
	 * @param importe
	 * @param usado
	 * @param user las operaciones del cotizador externo no tienen seguro.(guardar)
	 * @return
	 */
	public String mkCotizador( CatModelos model, Object vig[], String cveEstado, String cveCiudad, String modalidad, String cveTipoVehiculo, 
		String cveUsoVehiculo, Date fFactureSeg, Double importe, String usado, CatUsuarios user, String seguroAnual,Long plazo) {
//		CatParametrosExtDAO parametro = new CatParametrosExtDAO();
		if(model == null)
			return "";
    	if(usado.equals("N"))
    		fFactureSeg = new Date();
    	
		EmisionTWClient client = new EmisionTWClient();
		EmisionTWSoap service = client.getEmisionTWSoap();
		WSTWACotiza serv = new WSTWACotiza();
		serv.setXml("<xml> <seguridad><user id=\"" + DataHard.MAPFRE_USER + "\" pwd=\"" + DataHard.MAPFRE_PASS + "\"/></seguridad> <data>" +
			"<cotizacion> <DATOS_POLIZA PCT_AGT='100' COD_SECTOR =\"4\" " +
			"COD_RAMO =\"" + model.getId().getCatTiposRamo().getCveRamo() + "\" " + longInsura(vig,seguroAnual,plazo) + 
			"COD_FRACC_PAGO=\"1\" NUM_CONTRATO=\"40113\" NUM_POLIZA_GRUPO=\"4FINANMADRID1\" COD_CUADRO_COM=\"20\" " + 
			"COD_AGT =\""+ usrMapfre(user)+"\" TIP_GESTOR =\"AG\" " + 
			"COD_GESTOR =\""+ usrMapfre(user)+"\" " + 
			"COD_USR =\"" + DataHard.MAPFRE_USER + "\" COD_NIVEL3_CAPTURA =\"0\" TIP_DOCUM =\"RFC\" COD_DOCUM =\"PRUEBA\" " +
			"COD_ESTADO=\"" + cveEstado +  "\" " +
			"COD_PROV=\"" + cveCiudad + "\" /><DATOS_VARIABLES NUM_RIESGO=\"1\" TIP_NIVEL=\"2\" ><CAMPO " +
			"COD_CAMPO='COD_MODALIDAD' VAL_CAMPO=\"" + modalidad + "\"/><CAMPO " +
			"COD_CAMPO='ANIO_FABRICA' VAL_CAMPO=\"" + model.getId().getAnio() + "\"/><CAMPO " +
			"COD_CAMPO='COD_MARCA' VAL_CAMPO=\"" + model.getId().getCatMarcas().getCveMarca() + "\"" + "/><CAMPO " +
			"COD_CAMPO='COD_MODELO' VAL_CAMPO=\"" + model.getId().getCveModelo() + "\"/><CAMPO " + 
			"COD_CAMPO='COD_TIP_VEHI' VAL_CAMPO='" + cveTipoVehiculo + "'/><CAMPO " +
//			"COD_CAMPO='COD_USO_VEHI' VAL_CAMPO='" + parametro.obtenerValor(AperturaConstantes.USO_VEHICULO_MAPFRE) + "'/><CAMPO " +
			"COD_CAMPO='COD_USO_VEHI' VAL_CAMPO='" + ParametrosSistema.obtenerValor(IndiceParametros.USO_VEHICULO_MAPFRE)  + "'/><CAMPO " +
			"COD_CAMPO='MCA_FACTURA' VAL_CAMPO='S'/><CAMPO " + 
			"COD_CAMPO='FEC_FACTURA' VAL_CAMPO='" + Parser.polizaDate(fFactureSeg) + "'/><CAMPO " +
			"COD_CAMPO='NUM_FACTURA' " + "VAL_CAMPO='FACTURA1'/><CAMPO " +
			"COD_CAMPO='VAL_FACTURA' VAL_CAMPO='" + importe + "'/><CAMPO COD_CAMPO='MCA_ACTUAL' VAL_CAMPO='N'/><CAMPO " +
			"COD_CAMPO='MCA_COMERCIAL' VAL_CAMPO='" + usado + "'/></DATOS_VARIABLES></cotizacion></data></xml>");
		cataloga(serv.getXml());
		System.out.print("WS auto: "+serv.getXml());
		RegistroTiempos tiempo = new RegistroTiempos("COTIZADOR_AUTO","WS");
		tiempo.start();
		WSTWACotizaResponse wsAcot = service.wS_TW_ACotiza(serv);
		tiempo.detener();
		tiempo.imprimir();
		
		
		ParserXml par = new ParserXml();
		if (wsAcot.getWSTWACotizaResult().getContent().size() > 0) 
		{
			ElementNSImpl elem = (ElementNSImpl) wsAcot.getWSTWACotizaResult().getContent().get(0);
			par.readList(elem, "cotizacion", "error");
			if(par.getValue().equals("true")){
				par.readList(elem, "cotizacion");
				catalogaSiafaErrorParam(new Exception(), "exceptionCotiza", par.getValue());
				return "0";
				
			}
			
			cataloga(par.print(elem));
			par.readList(elem, "prima_total");
			
		}
		
		return par.getValue();
	}
	
	/**
	 * obtiene el monto de la poliza de un vehiculo 
	 * @param model 
	 * @param vig plazo de la operacion
	 * @param cveEstado
	 * @param cveCiudad
	 * @param modalidad
	 * @param cveTipoVehiculo
	 * @param fFactureSeg
	 * @param importe
	 * @param usado
	 * @param user las operaciones del cotizador externo no tienen seguro.
	 * @return
	 */
	public String mkCotizador( CatModelos model, Object vig[], String cveEstado, String cveCiudad, String modalidad, String cveTipoVehiculo, 
		String cveUsoVehiculo, Date fFactureSeg, Double importe, String usado, String user,String seguroAnual,Long plazo ) {
//		CatParametrosExtDAO parametro = new CatParametrosExtDAO();
		if(model == null)
			return "";
    	if(usado.equals("N"))
    		fFactureSeg = new Date();
    	
		EmisionTWClient client = new EmisionTWClient();
		EmisionTWSoap service = client.getEmisionTWSoap();
		WSTWACotiza serv = new WSTWACotiza();
		serv.setXml("<xml> <seguridad><user id=\"" + DataHard.MAPFRE_USER + "\" pwd=\"" + DataHard.MAPFRE_PASS + "\"/></seguridad> <data>" +
			"<cotizacion> <DATOS_POLIZA PCT_AGT='100' COD_SECTOR =\"4\" " +
			"COD_RAMO =\"" + model.getId().getCatTiposRamo().getCveRamo() + "\" " + longInsura(vig,seguroAnual,plazo) + 
			"COD_FRACC_PAGO=\"1\" NUM_CONTRATO=\"40113\" NUM_POLIZA_GRUPO=\"4FINANMADRID1\" COD_CUADRO_COM=\"20\" " + 
			"COD_AGT =\""+ user+"\" TIP_GESTOR =\"AG\" " + 
			"COD_GESTOR =\""+ user+"\" " + 
			"COD_USR =\"" + DataHard.MAPFRE_USER + "\" COD_NIVEL3_CAPTURA =\"0\" TIP_DOCUM =\"RFC\" COD_DOCUM =\"PRUEBA\" " +
			"COD_ESTADO=\"" + cveEstado +  "\" " +
			"COD_PROV=\"" + cveCiudad + "\" /><DATOS_VARIABLES NUM_RIESGO=\"1\" TIP_NIVEL=\"2\" ><CAMPO " +
			"COD_CAMPO='COD_MODALIDAD' VAL_CAMPO=\"" + modalidad + "\"/><CAMPO " +
			"COD_CAMPO='ANIO_FABRICA' VAL_CAMPO=\"" + model.getId().getAnio() + "\"/><CAMPO " +
			"COD_CAMPO='COD_MARCA' VAL_CAMPO=\"" + model.getId().getCatMarcas().getCveMarca() + "\"" + "/><CAMPO " +
			"COD_CAMPO='COD_MODELO' VAL_CAMPO=\"" + model.getId().getCveModelo() + "\"/><CAMPO " + 
			"COD_CAMPO='COD_TIP_VEHI' VAL_CAMPO='" + cveTipoVehiculo + "'/><CAMPO " +
			"COD_CAMPO='COD_USO_VEHI' VAL_CAMPO='" + ParametrosSistema.obtenerValor(IndiceParametros.USO_VEHICULO_MAPFRE) + "'/><CAMPO " +
			"COD_CAMPO='MCA_FACTURA' VAL_CAMPO='S'/><CAMPO " + 
			"COD_CAMPO='FEC_FACTURA' VAL_CAMPO='" + Parser.polizaDate(fFactureSeg) + "'/><CAMPO " +
			"COD_CAMPO='NUM_FACTURA' " + "VAL_CAMPO='FACTURA1'/><CAMPO " +
			"COD_CAMPO='VAL_FACTURA' VAL_CAMPO='" + importe + "'/><CAMPO COD_CAMPO='MCA_ACTUAL' VAL_CAMPO='N'/><CAMPO " +
			"COD_CAMPO='MCA_COMERCIAL' VAL_CAMPO='" + usado + "'/></DATOS_VARIABLES></cotizacion></data></xml>");
		cataloga(serv.getXml());
		System.out.print("WS auto2: "+serv.getXml());
		RegistroTiempos tiempo = new RegistroTiempos("COTIZADOR_AUTO","WS");
		tiempo.start();
		WSTWACotizaResponse wsAcot = service.wS_TW_ACotiza(serv);
		tiempo.detener();
		tiempo.imprimir();
		ParserXml par = new ParserXml();
		if (wsAcot.getWSTWACotizaResult().getContent().size() > 0) 
		{
			ElementNSImpl elem = (ElementNSImpl) wsAcot.getWSTWACotizaResult().getContent().get(0);
			par.readList(elem, "cotizacion", "error");
			if(par.getValue().equals("true")){
				par.readList(elem, "cotizacion");
				catalogaSiafaErrorParam(new Exception(), "exceptionCotiza", par.getValue());
				return "ERROR:INGRESO_DATOS "+par.getValue();
			}
			
			cataloga(par.print(elem));
			par.readList(elem, "prima_total");
			
		}
		
		return par.getValue();
	}	
	
	/**
	 * metodo para la cotizacion de webservice auto
	 * @param bean
	 * @return
	 */
	protected Object[] plazoPoliza(CotizadorBean bean)
	{
		Object vig[] = {new Date(), bean.getPlazo()}; 
    	return vig; 

	}
	    
	public String mkCotizador(CotizadorBean vo, CatUsuarios user, Long idProsOper, String seguroAnual,Long plazo) {
		AdminUsrManejador handler = new AdminUsrManejador(); 
		CatUsuarios cuser = handler.bestUserPO(user, idProsOper);
//		CatParametrosExtDAO parametro = new CatParametrosExtDAO();
		
    	return mkCotizador(
    		vo.getVehi().getVehi().getCatModelos(), 
    		plazoPoliza(vo),
    		vo.getVehi().getCveEstado(), 
    		vo.getVehi().getCveCiudad(), 
    		vo.getVehi().getModalidad(), 
    		vo.getVehi().getCveTipoVehiculo(), 
    		ParametrosSistema.obtenerValor(IndiceParametros.USO_VEHICULO_MAPFRE),
    		vo.getVehi().getVehi().getFechaFactura(), 
    		vo.getVehValor(), 
    		vo.getVehi().getUsadoSh(), cuser, seguroAnual,plazo);
	}
    
	private String mkPolizaComer(OperacionBean oper, CatUsuarios cuser, String seguroAnual, Long plazo) {
//		CatParametrosExtDAO parametro = new CatParametrosExtDAO();
		
		WSTWAEmite serv = new WSTWAEmite();
		serv.setXml("<xml><seguridad><user id='" + DataHard.MAPFRE_USER + "' pwd='" + DataHard.MAPFRE_PASS +  "' /></seguridad><data>" +
			"<poliza><DATOS_POLIZA COD_SECTOR='4' " + 
			"COD_RAMO='" + oper.getSol().getOperBean().getVehi().getCveRamo() + "' " + longInsura(oper,seguroAnual,plazo) + 
			"COD_FRACC_PAGO='1' NUM_CONTRATO='40113' NUM_POLIZA_GRUPO='4FINANMADRID1' COD_CUADRO_COM='20' " + 
			"COD_AGT='" + usrMapfre(cuser) +"' " + "TIP_GESTOR='AG' " +
			"COD_GESTOR='" + usrMapfre(cuser) + "' COD_USR='" + DataHard.MAPFRE_USER + "' " +
			"COD_NIVEL3_CAPTURA='0' TIP_DOCUM='RFC' COD_DOCUM='" + oper.getRFC() + "' " + 
			"COD_ESTADO='" + oper.getSol().getOperBean().getVehi().getCveEstado() + "' " + 
			"COD_PROV='" + oper.getSol().getOperBean().getVehi().getCveCiudad() +  "' PCT_AGT='100' />" +
			"<DATOS_VARIABLES NUM_RIESGO='1' TIP_NIVEL='2'>" +
			"<CAMPO COD_CAMPO='NUM_SERIE' VAL_CAMPO='" + oper.getSol().getOperBean().getVehi().getSerie() + "'/>" +
			"<CAMPO COD_CAMPO='COD_MODALIDAD' VAL_CAMPO='" + oper.getSol().getOperBean().getVehi().getModalidad() + "'/>" +
			"<CAMPO COD_CAMPO='ANIO_FABRICA' VAL_CAMPO='" + oper.getSol().getOperBean().getVehi().getAnio() + "'/>" +
			"<CAMPO COD_CAMPO='COD_MARCA' VAL_CAMPO='" + oper.getSol().getOperBean().getVehi().getCveMarca() + "'/>" +
			"<CAMPO COD_CAMPO='COD_MODELO' VAL_CAMPO='" + oper.getSol().getOperBean().getVehi().getCveModelo() + "'/>" +
			"<CAMPO COD_CAMPO='COD_TIP_VEHI' VAL_CAMPO='" + oper.getSol().getOperBean().getVehi().getCveTipoVehiculo() + "'/>" +
			"<CAMPO COD_CAMPO='COD_USO_VEHI' VAL_CAMPO='" +ParametrosSistema.obtenerValor(IndiceParametros.USO_VEHICULO_MAPFRE)  + "'/>" +
			"<CAMPO COD_CAMPO='MCA_FACTURA' VAL_CAMPO='N'/></DATOS_VARIABLES>" +
			"<TERCEROS>" + mkWho(oper) + mkBeneFinan() + mkBene(oper) + "</TERCEROS>" +
			"</poliza></data></xml>");
		System.out.print("WS comer: "+serv.getXml());
		return callService(serv);
	}

	protected String getNameMapfre(String name)
	{
		if(!Parser.isCad(name))
			return "";
		if(name.length() < 31)
			return name;
		return name.substring(0,30);
	}
	
	protected String regresaNChars(String dom, int nchar) //tag size 30 chars
	{	
		if(dom.length()>nchar){
			return dom.substring(0,nchar -1);
		}
		return dom;
	}
	
	private String getTagDom2(String dom, int schar) //address to long should have this tag
	{	
		if(dom.length()>schar)
		{
			return " NOM_DOMICILIO2='" + regresaNChars(dom.substring(schar),schar) + "' "; 
		}
		return "";
	}
	
	private String mkWho(OperacionBean oper)
	{
		String who = "<CONTRATANTE COD_DOCUM='" + oper.getRFC() + "' " + 
		"MCA_FISICO='" + oper.getTPersonSeg() + "' " + 
		"APE1_TERCERO='" + oper.getPaterno() + "' " + 
		"APE2_TERCERO='" + oper.getMaterno() + "' " + 
		"NOM_TERCERO='" + getNameMapfre(oper.getName()) + "' " + 
		"NOM_DOMICILIO1='" + regresaNChars(oper.getDomExt().getDomAll(),40) + "' " + getTagDom2(oper.getDomExt().getDomAll(),40) +
		"NOM_DOMICILIO3='" + regresaNChars(oper.getDomExt().getColDesc(),30) + "' " + 
		"COD_ESTADO='" + oper.getDomEdo() + "' " + 
		"COD_PROV='" + oper.getDomCd() + "' " + 
		"COD_LOCALIDAD='" + oper.getDomCd() + "' MCA_SEXO='"+oper.getSexoSegs()+"' " + 
		"FEC_NACIMIENTO='" + oper.getBirth() + "' " + 
		"COD_POSTAL='" + oper.getDomCp() + "' " + 
		"TLF_NUMERO='" + oper.getNETel(1) + "' " + 
		"EMAIL='" + oper.getMail() + "' " + 
		"TLF_MOVIL='" + oper.getNETel(3) + "' MODIFICADO='N'/>" +
		"<CONDUCTOR COD_DOCUM='" + oper.getRFC() + "' " + 
		"MCA_FISICO='" + oper.getTPersonSeg() + "' " + 
		"APE1_TERCERO='" + oper.getPaterno() + "' " + 
		"APE2_TERCERO='" + oper.getMaterno() + "' " + 
		"NOM_TERCERO='" + getNameMapfre(oper.getName()) + "' " + 
		"NOM_DOMICILIO1='" + regresaNChars(oper.getDom(),40) + "' " + getTagDom2(oper.getDom(),40) +
		"NOM_DOMICILIO3='" + oper.getDomCol() + "' " + 
		"COD_ESTADO='" + oper.getDomEdo() + "' " + 
		"COD_PROV='" + oper.getDomCd() + "' " + 
		"COD_LOCALIDAD='" + oper.getDomCd() + "' MCA_SEXO='"+oper.getSexoSegs()+"' " + 
		"FEC_NACIMIENTO='" + oper.getBirth() + "' " + 
		"COD_POSTAL='" + oper.getDomExt().getCp() + "' " + 
		"TLF_NUMERO='" + oper.getNETel(1) + "' " + 
		"EMAIL='" + oper.getMail() + "' " + 
		"TLF_MOVIL='" + oper.getNETel(3) + "' MODIFICADO='N'/>";
		return who;
	}
	
	private String mkBene(OperacionBean oper) 
	{
		if (oper == null || oper.getSol() == null || oper.getSol().getSolFisBean() == null || 
			oper.getSol().getSolFisBean().getBenes() == null)
			return "";
		List<BeneficiarioBean> benes = oper.getSol().getSolFisBean().getBenes();
		String cbenes = "";
		for(BeneficiarioBean bene : benes) 
		{	
			cbenes += "<YO COD_DOCUM='" + bene.getBene().getBene().getRfc() + "' " +
				"MCA_FISICO='S' APE1_TERCERO='" + bene.getBene().getBene().getPaterno() + "' " +
				"APE2_TERCERO='" + bene.getBene().getBene().getMaterno() + "' " +
				"NOM_TERCERO='" + getNameMapfre(bene.getBene().getBene().getNombre()) + 
				"' NOM_DOMICILIO1='BLVD. MAGNOCENTRO NO. 5 CENTRO' NOM_DOMICILIO3='URBANO INTERLOMAS' COD_ESTADO='15' COD_PROV='15037' " +
				"COD_LOCALIDAD='15037' " +
				"MCA_SEXO='" + bene.getSexoSeg() + "' " +
				"FEC_NACIMIENTO='" + bene.getBene().getFNacio() + "' COD_POSTAL='52760' TLF_NUMERO='11002400' " +
				"EMAIL='" + bene.getBene().getCorreo() + "' TLF_MOVIL='' MODIFICADO='N'/>";
		}
		return cbenes;
	}

	private String mkBeneFinan() {
		return "<BENEFICIARIO COD_DOCUM='FME050125MS0' MCA_FISICO='N' APE1_TERCERO='' APE2_TERCERO='' " +
			"NOM_TERCERO='FINANMADRID MEXICO, S.A. DE C.V.' NOM_DOMICILIO1='BLVD. MAGNOCENTRO NO. 5 CENTRO' " +
			"NOM_DOMICILIO3='URBANO INTERLOMAS' COD_ESTADO='15' COD_PROV='15037' COD_LOCALIDAD='15037'  MCA_SEXO='' " +
			"FEC_NACIMIENTO='25/01/2005' COD_POSTAL='52760' TLF_NUMERO='11002400' EMAIL='contacto@mapfre.com.mx' MODIFICADO='N'/>";
	}

	private String callService(WSTWAEmite serv) 
	{
		EmisionTWClient client = new EmisionTWClient();
		EmisionTWSoap service = client.getEmisionTWSoap();
		Logger.log(Logger.INFO, serv.getXml());
		WSTWAEmiteResponse resp = service.wS_TW_AEmite(serv);
		ParserXml par = new ParserXml();
		if (resp.getWSTWAEmiteResult().getContent().size() > 0) 
		{
			ElementNSImpl elem = (ElementNSImpl) resp.getWSTWAEmiteResult().getContent().get(0);
			Logger.log(Logger.INFO, par.print(elem));
			par.readList(elem.getChildNodes(), "poliza", "id");
		}
		return par.getValue();
	}

	public String mkPoliza(OperacionBean oper, String seguroAnual,Long plazo)
	{
		if(oper.getSol().getOperBean().getVehi().getVehi() == null)
			return "0";
		AdminUsrManejador handler = new AdminUsrManejador(); 
		CatUsuarios cuser = handler.bestUserPO(oper.getUser(), oper.getProsOper().getIdProsOper());
		
		if(oper.getSol().getOperBean().getVehi().getVehi().getUsado().equals("S") || tpInsuraComer(oper.getSol().getOperBean().getVehi().getVehi().getCatModelos().getId().getAnio()))
			return mkPolizaComer(oper, cuser, seguroAnual,plazo);
		return mkPolizaFact(oper, cuser, seguroAnual,plazo);
	}
	
	private boolean tpInsuraComer(Long model)
	{
		if(model == null)
			return true;
		int year = Calendar.getInstance().get(Calendar.YEAR);
		if(year - model > 1 || (year - model == 1 && Calendar.getInstance().get(Calendar.DAY_OF_YEAR) > 60))
			return true;
		return false;
	}
	
	protected String longInsura(Object vo, String seguroAnual, Long plazo){
		Date dini = null;
		Date fechaFinal =null;
		if(vo != null){
			if(vo instanceof OperacionBean){
				dini = ((OperacionBean)vo).getOperDB().getFechaFirma();
			}else if(vo instanceof Long){
				dini = new Date();
			}else if(vo instanceof Object[]){
				dini = (Date)((Object[])vo)[0];
			}
		}
		if(TipoPolizaCotizador.ANUAL.getDescripcion().equals(seguroAnual)){
			fechaFinal = Parser.obtenerFechaSumandoMes(dini, 12L);
		}else if(TipoPolizaCotizador.MULTIANUAL.getDescripcion().equals(seguroAnual)){
			fechaFinal = Parser.obtenerFechaSumandoMes(dini, plazo); 		
		}else if(TipoPolizaCotizador.ANUAL_NIVELADO.getDescripcion().equals(seguroAnual)){
			fechaFinal = Parser.obtenerFechaSumandoMes(dini, 12L); 		
		}
		
		return " FEC_EFEC_POLIZA='" + Parser.shDate(dini) + "' " + "FEC_VCTO_POLIZA='" + Parser.shDate(fechaFinal) + "' ";
	}
	
	
	
	protected String longInsuraVida(Object vo,Long plazo){
		Date dini = null;
		Date fechaFinal = null;
		if(vo != null)
		{
			if(vo instanceof OperacionBean)
			{
				dini = ((OperacionBean)vo).getOperDB().getFechaFirma();
			} else if(vo instanceof Long){
				dini = new Date();
			} else if(vo instanceof Object[]){
				dini = (Date)((Object[])vo)[0];
			}
		}
		
		fechaFinal = Parser.obtenerFechaSumandoMes(dini, plazo); 

		return " FEC_EFEC_POLIZA='" + Parser.shDate(dini) + "' " + "FEC_VCTO_POLIZA='" + Parser.shDate(fechaFinal) + "' ";
	}

	private String mkPolizaFact(OperacionBean oper, CatUsuarios cuser, String seguroAnual, Long plazo) {
//		CatParametrosExtDAO parametro = new CatParametrosExtDAO();
		WSTWAEmite serv = new WSTWAEmite();
		serv.setXml("<xml><seguridad><user id='" + DataHard.MAPFRE_USER + "' pwd='" + DataHard.MAPFRE_PASS + "' /></seguridad><data>" +
			"<poliza><DATOS_POLIZA COD_SECTOR='4' " + 
			"COD_RAMO='" + oper.getSol().getOperBean().getVehi().getCveRamo() + "' " + longInsura(oper,seguroAnual,plazo) + 
			"COD_FRACC_PAGO='1' NUM_CONTRATO='40113' NUM_POLIZA_GRUPO='4FINANMADRID1' COD_CUADRO_COM='20' " +
			"COD_AGT='" + usrMapfre(cuser) +"' TIP_GESTOR='AG' " +
			"COD_GESTOR='" + usrMapfre(cuser) + "' " + 
			"COD_USR='" + DataHard.MAPFRE_USER + "' COD_NIVEL3_CAPTURA='0' TIP_DOCUM='RFC' " + 
			"COD_DOCUM='" + oper.getRFC() + "' " + 
			"COD_ESTADO='" + oper.getSol().getOperBean().getVehi().getCveEstado() + "' " + 
			"COD_PROV='" + oper.getSol().getOperBean().getVehi().getCveCiudad() + "' " + "PCT_AGT='100' />" +
			"<DATOS_VARIABLES NUM_RIESGO='1' TIP_NIVEL='2'>" +
			"<CAMPO COD_CAMPO='NUM_SERIE' VAL_CAMPO='" + oper.getSol().getOperBean().getVehi().getSerie() + "'/>" +
			"<CAMPO COD_CAMPO='COD_MODALIDAD' VAL_CAMPO='" + oper.getSol().getOperBean().getVehi().getModalidad() + "'/>" +
			"<CAMPO COD_CAMPO='ANIO_FABRICA' VAL_CAMPO='" + oper.getSol().getOperBean().getVehi().getAnio() + "'/>" + 
			"<CAMPO COD_CAMPO='COD_MARCA' VAL_CAMPO='" + oper.getSol().getOperBean().getVehi().getCveMarca() + "'/>" + 
			"<CAMPO COD_CAMPO='COD_MODELO' VAL_CAMPO='" + oper.getSol().getOperBean().getVehi().getCveModelo() + "'/>" + 
			"<CAMPO COD_CAMPO='COD_TIP_VEHI' VAL_CAMPO='" + oper.getSol().getOperBean().getVehi().getCveTipoVehiculo() + "'/>" + 
			"<CAMPO COD_CAMPO='COD_USO_VEHI' VAL_CAMPO='" + ParametrosSistema.obtenerValor(IndiceParametros.USO_VEHICULO_MAPFRE) + "'/>" + 
			"<CAMPO COD_CAMPO='MCA_FACTURA' VAL_CAMPO='S'/><CAMPO COD_CAMPO='FEC_FACTURA' VAL_CAMPO='" + 
			Parser.polizaDate(oper.getSol().getOperBean().getVehi().getVehi().getFechaFactura()) + "'/>" + // ddmmaaaa
			"<CAMPO COD_CAMPO='NUM_FACTURA' VAL_CAMPO='FACTURAXX'/><CAMPO COD_CAMPO='VAL_FACTURA' VAL_CAMPO='" + 
			Parser.smpNumber(oper.getSol().getOperBean().getCot().getCot().getValorVehiculo()) + "'/>" + 
			"<CAMPO COD_CAMPO='MCA_ACTUAL' VAL_CAMPO='N'/><CAMPO COD_CAMPO='MCA_COMERCIAL' VAL_CAMPO='N'/></DATOS_VARIABLES>" +
			"<TERCEROS>" + mkWho(oper) + mkBeneFinan() + mkBene(oper) + "</TERCEROS></poliza></data></xml>");
		System.out.println("WS:fact: "+serv.getXml());
		System.out.println(""+serv.toString());
		
		return callService(serv);
	}

	/**
	 * 
	 * @param opb
	 * @return
	 */
	public org.w3c.dom.Document mkPolizaGeneral(OperacionBean opb) 
	{
		String num_pol_end = "Numero_Endoso";
		String num_pol_gen = "Numero_Poliza";
		String types = "String";
		ArrayList<String> ltypes = new ArrayList<String>();
		ArrayList<String> lparams =

		new ArrayList<String>();
		ArrayList<String> lvalues =

		new ArrayList<String>();
		org.w3c.dom.Document xmlDoc = null;

		try {
			Call_WS_FinanMadrid_ cwsf = new Call_WS_FinanMadrid_();
			ltypes.add(types);
			ltypes.add(types);

			lparams.add(num_pol_gen);
			lparams.add(num_pol_end);

			lvalues.add(opb.getOperDB().getPoliza());
			lvalues.add("0"); // Poliza_Endoso instead of '0'

			xmlDoc = cwsf.WS_AccessServices("disimpws", "cls_polizageneral", ltypes, "xml", lparams, lvalues,"POST");
		} catch (Exception e) {
		}
		return xmlDoc;
	}

	/**
	 * 
	 * @param poliza
	 * @return
	 */
	public org.w3c.dom.Document mkPolizaGeneral(String poliza) {
		String num_pol_end = "Numero_Endoso";
		String num_pol_gen = "Numero_Poliza";
		String types = "String";
		ArrayList<String> ltypes = new ArrayList<String>();
		ArrayList<String> lparams =

		new ArrayList<String>();
		ArrayList<String> lvalues =

		new ArrayList<String>();
		org.w3c.dom.Document xmlDoc = null;

		try 
		{
			Call_WS_FinanMadrid_ cwsf = new Call_WS_FinanMadrid_();
			ltypes.add(types);
			ltypes.add(types);

			lparams.add(num_pol_gen);
			lparams.add(num_pol_end);

			lvalues.add(poliza);
			lvalues.add("0"); // Poliza_Endoso instead of '0'

			xmlDoc = cwsf.WS_AccessServices("disimpws", "cls_polizageneral", ltypes, "xml", lparams, lvalues,"POST");
		}catch (Exception e) {
			
		}
		return xmlDoc;
	}

	public Object generaPoliza(Document documento) 
	{
		//String xmlLanguage = XMLConstants.W3C_XML_SCHEMA_NS_URI;
		JAXBContext context;
		Object object = null;
		try {
			Class<?> clase = Class.forName("finanmadrid.beans.documentos.PolizaBean");
			Class<?> parametro[] = new Class[1];
			parametro[0] = Class.forName("java.lang.String");

			Method setValor = null;
			object = clase.newInstance();
			
			context = JAXBContext.newInstance("finanmadrid.webservices.services");
			
			Unmarshaller u = context.createUnmarshaller();			
			finanmadrid.webservices.services.Mapfre mapfre = (Mapfre) u.unmarshal(documento);
			List<JAXBElement<String>> valores = mapfre.getContent();
			String nombreAnterior = "";
			String valor = "";
			for (JAXBElement<String> campo : valores) 
			{
				QName nombre = campo.getName();
				String name = nombre.getLocalPart();
				if (nombreAnterior.equals(name)) {
					valor += campo.getValue() + "\n";
				} else {
					nombreAnterior = name;
					valor = campo.getValue();
				}
				setValor = clase.getMethod("set" + name, parametro);
				setValor.invoke(object, valor);
			}
			return object;
		} catch (Exception e) {
			e.printStackTrace();
		} 
		return object;
	}
	/**
	 * servicio para seguro de vida
	 */
	public String mkInsuLife(){
		
		return null;
	}
}