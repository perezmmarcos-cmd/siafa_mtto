package finanmadrid.dominio.servicios;

import hildebrando.framework.util.MapeaWebServiceVida;

import java.util.List;

import mapfre.services.WSVidaFMClient;
import mapfre.services.WSVidaFMSoap;

import org.apache.xerces.dom.ElementNSImpl;
import org.fmm.logger.RegistroTiempos;
import org.tempuri.wslistasvalortw.wsvidafm.WMCotizacionVidaTW;
import org.tempuri.wslistasvalortw.wsvidafm.WMCotizacionVidaTWResponse;
import org.tempuri.wslistasvalortw.wsvidafm.WMCotizacionVidaTWResponse.WMCotizacionVidaTWResult;
import org.tempuri.wslistasvalortw.wsvidafm.WMEmisionVidaTW;
import org.tempuri.wslistasvalortw.wsvidafm.WMEmisionVidaTWResponse;
import org.tempuri.wslistasvalortw.wsvidafm.WMEmisionVidaTWResponse.WMEmisionVidaTWResult;

import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.beans.apertura.cotizador.CotizadorBean;
import finanmadrid.beans.apertura.solicitud.fisica.BeneficiarioBean;
import finanmadrid.beans.servicios.CotizacionSeguroVidaVO;
import finanmadrid.comun.dominio.servicios.ParserXml;
import finanmadrid.exceptions.CotizadorException;
/**
 * 
 * @author jesusechn
 *
 */
public class ServiciosManejadorSeguroVida extends ServiciosManejador
{
	/**
	 * obtiene la cotizaciòn seguro de vida de el webservice mapfre
	 */
	public CotizacionSeguroVidaVO getCotizaSeguroVida(OperacionBean oper, CotizadorBean bean, Long plazo)
	{
		WSVidaFMClient client = new WSVidaFMClient();        	
        WSVidaFMSoap service = client.getWSVidaFMSoap();        		       
        WMCotizacionVidaTW cotiza=new WMCotizacionVidaTW();
        cotiza.setXml(generateXMLCotizaSegVida(oper, oper.getSol().getIdProsOper() + "", plazoPoliza(bean), bean,plazo));
        cataloga(cotiza.getXml());
        RegistroTiempos tiempo = new RegistroTiempos("COTIZADOR_VIDA","WS");
        tiempo.start();
        WMCotizacionVidaTWResponse wsAcot = service.wM_CotizacionVidaTW(cotiza);
		tiempo.detener();
		tiempo.imprimir();
        CotizacionSeguroVidaVO cotizaVO =getObejctCotiza(wsAcot.getWMCotizacionVidaTWResult());		
        return cotizaVO;
	}
		
	/**
	 * obtiene la emision del seguro de vida de el webservice mapfre
	 */
	public CotizacionSeguroVidaVO getEmisionSeguroVida(OperacionBean oper,CotizadorBean bean,Long plazo) throws CotizadorException
	{
//		WSVidaFMClient client = new WSVidaFMClient();
//        WSVidaFMSoap service = client.getWSVidaFMSoap();
//        WMEmisionVidaTW emision=new WMEmisionVidaTW();
        CotizacionSeguroVidaVO cotizador=new CotizacionSeguroVidaVO();	
//        String xml=generateXMLCotizaSegVida( oper,oper.getOper().getNumeroContrato(),null,bean,plazo);
//        emision.setXml(xml);
//		RegistroTiempos tiempo = new RegistroTiempos("COTIZADOR_VIDA","WS");
//		tiempo.start();
//        WMEmisionVidaTWResponse wsAcot = service.wM_EmisionVidaTW(emision);        
//		tiempo.detener();
//		tiempo.imprimir();

//        getEmisionPoliza(cotizador,wsAcot.getWMEmisionVidaTWResult());		
        return cotizador;
	}
	/**
	 * llena el obejto CotizacionSeguroVidaVO cuando se genera una cotizacion del webservice de mapfre
	 * @param resul
	 * @return
	 */
	public CotizacionSeguroVidaVO  getObejctCotiza(WMCotizacionVidaTWResult resul)
	{
		ParserXml par = new ParserXml();
		CotizacionSeguroVidaVO cotiza=new CotizacionSeguroVidaVO();
		if (resul.getContent().size() > 0) 
		{
			ElementNSImpl elem = (ElementNSImpl) resul.getContent().get(0);
			cataloga(par.print(elem));
			par.readList(elem, "PRIMA_TOTAL");
			cotiza.setPrimaTotal(Double.parseDouble(par.getValue()));
			par.readList(elem, "COTIZACION");
			cotiza.setIdCotizacion(Long.parseLong(par.getValue()));
			par.readList(elem, "PRIMA_NETA");
			cotiza.setPrimaNeta(Double.parseDouble(par.getValue()));
			par.readList(elem, "RECARGOS");
			cotiza.setRecargos(Double.parseDouble(par.getValue()));
			par.readList(elem, "DERECHOS");
			cotiza.setDerechos(Double.parseDouble(par.getValue()));
			par.readList(elem, "IMPUESTOS");
			cotiza.setImpuestos(Double.parseDouble(par.getValue()));
			
	 	}
	 	return cotiza;
	}
 

	/**
	 * Obteien la poliza de para el webservice de mapfre
	 * @param cot
	 * @param result
	 */
	private void  getEmisionPoliza(CotizacionSeguroVidaVO cot,WMEmisionVidaTWResult result) throws CotizadorException
	{
		ParserXml par = new ParserXml();
		if (result.getContent().size() > 0) 
		{
			ElementNSImpl elem=(ElementNSImpl) result.getContent().get(0);
			cataloga(par.print(elem));
			par.readList(elem, "emision", "NUM_POLIZA");
			cot.setPoliza(par.getValue());
			if(cot.getPoliza().equals("0"))
			{
				par.readList(elem, "result");
				if(par.getValue().equals("false"))
				{
					par.readList(elem, "error");
					throw new CotizadorException(par.getValue());
				}	
			}
			
			
		}		
	}

	/**[Seguro de vida Cotizador INTERNO]
	 * Cadena para el llamado de servicios de cotizador y emicion seguro mapre
	 * @param oper
	 * @param valCampo SI es llamado el servicio de cotizacion este valor sera igual id operacion
	 * de lo contrario si es llamado el servicio de emicion es te valor es igual al numero de contrato
	 * @return
	 */
	private String generateXMLCotizaSegVida(OperacionBean oper,String valCampo,Object rango,CotizadorBean bean,Long plazo)
	{
		String tem=" <xml><data><emision> "+
		" <DATOS_POLIZA COD_RAMO='"+"109"+"' COD_AGT='"+"3315"+"' COD_CUADRO_COM='"+"80"+
					   "' NUM_CONTRATO="+"'' "+ longInsuraVida((rango!= null? rango : oper),plazo) +" COD_DOCUM='"+ oper.getRFC()+ 
						"' TIP_GESTOR='AG'  COD_FRACC_PAGO='"+'1' +"' TIP_DURACION='"+'2' +
						"' MCA_PRORRATA='"+"N"+"'/>"+
		" <DATOS_VARIABLES NUM_RIESGO='0' TIP_NIVEL='1'> "+
			" <CAMPO COD_CAMPO='COD_ENVIO'  VAL_CAMPO='1' /> "+
			" <CAMPO COD_CAMPO='COD_MODALIDAD'  VAL_CAMPO='10010' /> "+
			" <CAMPO COD_CAMPO='COD_ZONA'  VAL_CAMPO='99'/> "+
			" <CAMPO COD_CAMPO='COD_RIESGO'  VAL_CAMPO='0'/> "+
			" <CAMPO COD_CAMPO='TIP_RIESGO' VAL_CAMPO='0'/> "+
			" <CAMPO COD_CAMPO='VAL_DURACION_SEGURO'  VAL_CAMPO='1'/> "+
			" <CAMPO COD_CAMPO='TIP_DEDUCIBLE'  VAL_CAMPO='2'/> "+
			" <CAMPO COD_CAMPO='TIP_COMISION' VAL_CAMPO='1'/>"+
			" <CAMPO COD_CAMPO='VAL_FOLIO_SOLICITUD'  VAL_CAMPO='"+valCampo+"'/> "+
			" <CAMPO COD_CAMPO='MCA_BENEFMEN' VAL_CAMPO='N'/> "+
			" <CAMPO COD_CAMPO='MCA_EMPLEADO' VAL_CAMPO='N'/> "+
		" </DATOS_VARIABLES> "+
		" <DATOS_VARIABLES NUM_RIESGO='1' TIP_NIVEL='2'> "+
			" <CAMPO COD_CAMPO='FEC_NACIMIENTO' VAL_CAMPO='"+oper.getBirth()+"' /> " +
			" <CAMPO COD_CAMPO='MCA_SEXO' VAL_CAMPO='"+oper.getSol().getSolFisBean().getTitularBean().getPFis().getSexoSeg()+"'/> "+
			" <CAMPO COD_CAMPO='MCA_FUMAR' VAL_CAMPO='0'/> "+
		" </DATOS_VARIABLES>"+
		" <DATOS_VARIABLES NUM_RIESGO='1' TIP_NIVEL='3'>  "+
			" <CAMPO COD_CAMPO='DTO_FUMAR'  VAL_CAMPO='0'/> "+
			" <CAMPO COD_CAMPO='DTO_SEXO' VAL_CAMPO='0'/> "+
			" <CAMPO COD_CAMPO='DTO_AGENTE_DIR' VAL_CAMPO='0'/> "+
		" </DATOS_VARIABLES>  "+
		" <COBERTURAS> "+
			" <COBERTURA COD_COB='1000' SUM_ASEG='"+ bean.getSumaAsegurarVida()+"'/> "+
			" <COBERTURA COD_COB='1002' SUM_ASEG='"+ bean.getSumaAsegurarVida()+"'/> "+
		" </COBERTURAS> "+
		
		" <DATOS_CONTRATANTE COD_DOCUM='"+oper.getRFC() +
			"' NOM_TERCERO='"+oper.getName()+
			"' APE1_TERCERO='"+(oper.getPaterno().equals("")?".":oper.getPaterno())+ 
			"' APE2_TERCERO='"+(oper.getMaterno().equals("")?".":oper.getMaterno())+
			"' NOM_DOMICILIO1='"+oper.getDomTpCalle()+ 
			"' NOM_DOMICILIO2='"+oper.getDomNumExt() +
			"' NOM_DOMICILIO3='"+ regresaNChars(oper.getDomCol(),30) +
			"' COD_POSTAL='"+oper.getDomCp()+ 
			"' COD_ESTADO='"+ oper.getDomEdo()+
			"' COD_PROV='"+oper.getDomCd() +
			"' COD_PAIS='"+"MEX"+
			"' TLF_NUMERO='"+oper.getNETel(1) +
			"' FEC_NACIMIENTO='"+oper.getBirth()+ 
			"' MCA_SEXO='"+oper.getSexoSegs()+ 
			"' COD_EST_CIVIL='"+oper.getSol().getEdoCivilSegs()+ 
			"' COD_NACIONALIDAD='"+oper.getSol().getNacionalidad() +
			"' MCA_FISICO='"+ oper.getTPersonSeg();
		String mail=oper.getSol().getEMail().equals("")?" ":oper.getSol().getEMail();
		tem+=
			"' EMAIL='"+mail+
			"' TIP_BENEF='2' COD_PROFESION='"+MapeaWebServiceVida.getOcupacion(Integer.valueOf(oper.getSol().getOcupacion()));
		String profecion=oper.getSol().getProfesion().equals("")?"21":oper.getSol().getProfesion();
		tem+="' COD_OCUPACION='"+MapeaWebServiceVida.getParentesco(Integer.valueOf(profecion))+
			"' OBS_ASEGURADO='"+"1.70,70,"+oper.getSol().getSolFisBean().getTitularBean().getFis().getAge()+"'/> "+
			
		" <BENEFICIARIOS> "+
			" <BENEFICIARIO " +
			"MCA_FISICO='"+'N' +
			"' NOM_TERCERO='"+"FINANMADRID" +
			"' APE1_TERCERO='NULL"+
			"' APE2_TERCERO='NULL" +
			"' COD_OCUPACION='3' PCT_PARTICIPACION='100' TIP_BENEF='"+'6'+ "' NUM_SECU='1'/> "+
			mkBene(oper)+
		" </BENEFICIARIOS> </emision> </data> </xml> ";
		System.out.println("WS vida y emite:"+tem);
		return tem;
	}
	/**
	 * 
	 * @param oper
	 * @return
	 */
	private String mkBene(OperacionBean oper) 
	{
		if (oper == null || oper.getSol() == null || oper.getSol().getSolFisBean() == null || 
			oper.getSol().getSolFisBean().getBenes() == null)
			return "";
		List<BeneficiarioBean> benes = oper.getSol().getSolFisBean().getBenes();
		String cbenes = "";
		for(BeneficiarioBean bene : benes) 
		{	
			cbenes += 
				" <BENEFICIARIO " +
					"MCA_FISICO='S' NOM_TERCERO='"+ getNameMapfre(bene.getBene().getBene().getNombre()) +
					"' APE1_TERCERO='"+ bene.getBene().getBene().getPaterno() +
					"' APE2_TERCERO='"+ bene.getBene().getBene().getMaterno() + "' COD_OCUPACION='21' " +
					"PCT_PARTICIPACION='100' TIP_BENEF='15' NUM_SECU='2'/> ";
		}
		return cbenes;
	}

}