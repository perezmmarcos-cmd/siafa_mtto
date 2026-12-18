package finanmadrid.txt;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMessage;
import org.fmm.archivos.ArchivoUtil;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.fmm.sc.ftp.FTPUtil;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.procesos.conta.reporte.ContableRptBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.AccesoriosFinanciados;
import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.dominio.activacion.ActivacionesService;
import finanmadrid.dominio.contabilidad.ExtraccionContableService;
import finanmadrid.dominio.procesos.pagos.PagoProveedoresService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.ext.pojo.VwLayoutContables;
import finanmadrid.persistencia.ext.pojo.VwLayoutPagosProv;
import hildebrando.framework.logging.Logger;
import hildebrando.framework.util.FechaUtil;

public class PagoProveedorInterText extends SiafaBaseAction {
	
	private ActivacionesService activacionesManejador;
	private PagoProveedoresService pagoProveedoresManejador;
	private ExtraccionContableService extraccionContableManejador;
	
	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) 
		throws ValidationException, FinanMadridException, Exception 
	{
		Date ini = (Date) session.getAttribute("val1");
		Date fin = (Date) session.getAttribute("val2");
		Integer idTipoReporte      = (Integer) session.getAttribute("idTipoReporte");
		Integer idPeriodoProveedor = (Integer) session.getAttribute("idPeriodoProveedor");
		
		
		Logger.log(Logger.INFO, PagoProveedorInterText.class.getName() + " generaRelacion:Range: " + ini + " to " + fin);
		//response.setContentType("text/plain");
		//response.setHeader("Content-Disposition", "attachment;filename= PagoProveedorInter.txt");
//		String patron = "ddMMyy";
//		SimpleDateFormat formato = new SimpleDateFormat(patron);
		String patron2 = "dd-MM-yyyy";
		SimpleDateFormat formato2 = new SimpleDateFormat(patron2);
		StringBuilder registro = new StringBuilder();
		
		try{			
			List<VwLayoutPagosProv> pagos2 = null;
			String nombreArchivo = "PagoProveedorInterbancario_CA";
			
			if(idTipoReporte.intValue() ==1 ){//extraccion sin asistencia y garantia
				pagos2 = pagoProveedoresManejador.consultaDatosProveedoresInterbancario(ini, fin, "");
				nombreArchivo  = "PagoProveedorInterbancario_Localizador_Diario";
				if(pagos2 !=null){
					registro.append(generaRegistrosLocalizador( pagos2));
				}
			}
			if(idTipoReporte.intValue() ==2 ){//extraccion solo asistencia y garantia mensual
				pagos2 = pagoProveedoresManejador.consultaDatosProveedoresInterbancario(ini, fin,  " 9,10 "); 
				nombreArchivo  = "PagoProveedorInterbancario_Asist_Garant_Mensual";
				if(pagos2!=null){
					registro.append(generaRegsConsolidado( pagos2,ini,idPeriodoProveedor));
				}
			}
			if(idTipoReporte.intValue() ==11 ){//extraccion solo asistencia y garantia mensual
				pagos2 = pagoProveedoresManejador.consultaDatosProveedoresInterbancario(ini, fin,  " 11 "); 
				nombreArchivo  = "PagoProveedorInterbancario_Plus_Key_Mensual";
				if(pagos2!=null){
					registro.append(generaRegsConsolidado( pagos2,ini,idPeriodoProveedor));
				}
			}
			if(idTipoReporte.intValue() ==12 ){//extraccion solo asistencia y garantia mensual
				pagos2 = pagoProveedoresManejador.consultaDatosProveedoresInterbancario(ini, fin,  " 12 "); 
				nombreArchivo  = "PagoProveedorInterbancario_Cero_Deducible_Mensual";
				if(pagos2!=null){
					registro.append(generaRegsConsolidado( pagos2,ini,idPeriodoProveedor));
				}
			}
			if(idTipoReporte.intValue() ==13 ){//extraccion solo asistencia y garantia mensual
				pagos2 = pagoProveedoresManejador.consultaDatosProveedoresInterbancario(ini, fin,  " 13 "); 
				nombreArchivo  = "PagoProveedorInterbancario_Rines_Llantas_Mensual";
				if(pagos2!=null){
					registro.append(generaRegsConsolidado( pagos2,ini,idPeriodoProveedor));
				}
			}
			if(idTipoReporte.intValue() ==14 ){//extraccion solo asistencia y garantia mensual
				pagos2 = pagoProveedoresManejador.consultaDatosProveedoresInterbancario(ini, fin,  " 14 "); 
				nombreArchivo  = "PagoProveedorInterbancario_Asist_Funeraria_Mensual";
				if(pagos2!=null){
					registro.append(generaRegsConsolidado( pagos2,ini,idPeriodoProveedor));
				}
			}
			if(idTipoReporte.intValue() ==15 ){//extraccion car cover
				pagos2 = pagoProveedoresManejador.consultaDatosProveedoresBancomer(ini, fin,  " 15 "); 
				nombreArchivo  = "PagoProveedorInterbancario_Car_Cover";
				if(pagos2!=null){
					registro.append(generaRegsConsolidado( pagos2,ini,idPeriodoProveedor));
				}
			}
			
//			CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesContable.LOCALIZADOR_OPERA_INDIVIDUAL);
//			if("ACTIVO".equals(catParametros.getValor())) {
//				if(idTipoReporte.intValue() ==5 ){//extraccion localizador
//					pagos2 = pagoProveedoresManejador.consultaDatosProveedoresBancomer(ini, fin,  " 5 "); 
//					nombreArchivo  = "PagoProveedorInterbancario_Localizador";
//					if(pagos2!=null){
//						registro.append(generaRegsConsolidado( pagos2,ini,idPeriodoProveedor));
//					}
//				}				
//			}
			
			if(registro.length()  > 0)
			{
				try{
					String pathParam = ParametrosSistema.obtenerValor(IndiceParametros.PATH_ARCHIVOS_PAGOS_PROVEEDORES);
					String ambiente= ParametrosSistema.obtenerValor(IndiceParametros.AMBIENTE_DE_WEB_SERVICES_ACTIVO);
					
					ArchivoUtil.generarArchivoTxt(pathParam, formato2.format(new Date())+nombreArchivo, registro);
					if("1".equals(ambiente))
						FTPUtil.enviarArchivoFTP(pathParam, formato2.format(new Date())+nombreArchivo, 1);
					
				} catch(Exception e) {
					throw new FinanMadridException(e);
				}
			}
			//out.close();
			form.setForward("PAGOINTB");
		} catch(Exception e) {
			ActionErrors errores = new ActionErrors();
			errores.add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("error.general"));
			form.setForward("PRNTERROR");
		}
	}
	private String generaRegsConsolidado(List<VwLayoutPagosProv> pagos2,Date FechaInicio, Integer periodo) throws FinanMadridException{
		String montoCeros = "";
		String entero = "";
		String decimal = "";
		String leyendaConsolidados = "";
		
		String patron = "ddMMyy";
		SimpleDateFormat formato = new SimpleDateFormat(patron);
		StringBuilder registro = new StringBuilder();
		
		Map<Long, VwLayoutPagosProv> mapProv = new HashMap<Long, VwLayoutPagosProv>();
//		int numRegs =0;
		
		for(VwLayoutPagosProv registroDatos :pagos2)
		{
			// Asistencia integral (trans 951)
			if(registroDatos.getId().getIdAccesorioFinanciado().equals(AccesoriosFinanciados.BENEFICIA.getIdAcc())){
				if(validaAsientoContable(registroDatos,new Long(periodo),Transaccion.ASISTENCIA_INTEGRAL_PP.getId())){
					//se debe generar el registro contable
					System.out.println("se debe generar el registro contable asistencia" + registroDatos.getId().getNumeroContrato());
					activacionesManejador.guardarRegistroContableAccesorio(registroDatos.getIdOper(),Transaccion.ASISTENCIA_INTEGRAL_PP.getId());
				}
				else
					System.out.println("no se genera registro contable asistencia" + registroDatos.getId().getNumeroContrato());	
			}
			if(registroDatos.getId().getIdAccesorioFinanciado().equals(AccesoriosFinanciados.GARANTIA_ESTETICA.getIdAcc())){
				//valida Garantia Estetica (trans 952)
				if(validaAsientoContable(registroDatos,new Long(periodo),Transaccion.GARANTIA_ESTETICA_PP.getId())){
					//se debe generar el registro contable
					System.out.println("se debe generar el registro contable garantia" + registroDatos.getId().getNumeroContrato());
					activacionesManejador.guardarRegistroContableAccesorio(registroDatos.getIdOper(),Transaccion.GARANTIA_ESTETICA_PP.getId());
				}
				else
					System.out.println("no se genera registro contable garantia" + registroDatos.getId().getNumeroContrato());	
			}
			if(registroDatos.getId().getIdAccesorioFinanciado().equals(AccesoriosFinanciados.PLUS_KEY.getIdAcc())){
				//PLUS KEY 955
				if(validaAsientoContable(registroDatos,new Long(periodo),Transaccion.PLUS_KEY_PP.getId())){
					//se debe generar el registro contable
					System.out.println("se debe generar el registro contable KEY PLUS" + registroDatos.getId().getNumeroContrato());
					activacionesManejador.guardarRegistroContableAccesorio(registroDatos.getIdOper(),Transaccion.PLUS_KEY_PP.getId());
				}
				else
					System.out.println("no se genera registro contable plus key" + registroDatos.getId().getNumeroContrato());	
			}
			if(registroDatos.getId().getIdAccesorioFinanciado().equals(AccesoriosFinanciados.CERO_DEDUCIBLE.getIdAcc())){
				//CERO DEDUCIBLE 956
				if(validaAsientoContable(registroDatos,new Long(periodo),Transaccion.CERO_DEDUCIBLE_PP.getId())){
					//se debe generar el registro contable
					System.out.println("se debe generar el registro contable CERO DED" + registroDatos.getId().getNumeroContrato());
					activacionesManejador.guardarRegistroContableAccesorio(registroDatos.getIdOper(),Transaccion.CERO_DEDUCIBLE_PP.getId());
				}
				else
					System.out.println("no se genera registro contable CERO DED" + registroDatos.getId().getNumeroContrato());	
			}
			if(registroDatos.getId().getIdAccesorioFinanciado().equals(AccesoriosFinanciados.LLANTA_RIN.getIdAcc())){
				//llanta rin --957
				if(validaAsientoContable(registroDatos,new Long(periodo),Transaccion.LLANTA_RIN_PP.getId())){
					//se debe generar el registro contable
					System.out.println("se debe generar el registro contable llanta rin" + registroDatos.getId().getNumeroContrato());
					activacionesManejador.guardarRegistroContableAccesorio(registroDatos.getIdOper(),Transaccion.LLANTA_RIN_PP.getId());
				}
				else
					System.out.println("no se genera registro contable llanta rin" + registroDatos.getId().getNumeroContrato());	
			}
			if(registroDatos.getId().getIdAccesorioFinanciado().equals(AccesoriosFinanciados.FUNERARIOS.getIdAcc())){
				//958	ASISTENCIA FUNERARIA
				if(validaAsientoContable(registroDatos,new Long(periodo),Transaccion.ASISTENCIA_FUNERARIA.getId())){
					//se debe generar el registro contable
					System.out.println("se debe generar el registro contable asistencia funeraria" + registroDatos.getId().getNumeroContrato());
					activacionesManejador.guardarRegistroContableAccesorio(registroDatos.getIdOper(),Transaccion.ASISTENCIA_FUNERARIA.getId());
				}
				else
					System.out.println("no se genera registro contable asistencia funeraria" + registroDatos.getId().getNumeroContrato());	
			}
			if(registroDatos.getId().getIdAccesorioFinanciado().equals(AccesoriosFinanciados.CAR_COVER.getIdAcc())){
				//959	CAR_COVER
				if(validaAsientoContable(registroDatos,new Long(periodo),Transaccion.CAR_COVER_PP.getId())){
					//se debe generar el registro contable
					System.out.println("se debe generar el registro contable asistencia funeraria" + registroDatos.getId().getNumeroContrato());
					activacionesManejador.guardarRegistroContableAccesorio(registroDatos.getIdOper(),Transaccion.CAR_COVER_PP.getId());
				}
				else
					System.out.println("no se genera registro contable asistencia funeraria" + registroDatos.getId().getNumeroContrato());	
			}
			
//			CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesContable.LOCALIZADOR_OPERA_INDIVIDUAL);
//			if("ACTIVO".equals(catParametros.getValor())) {
//				if(registroDatos.getId().getIdAccesorioFinanciado().equals(AccesoriosFinanciados.LOCALIZADOR.getIdAcc())){
//					//960	LOCALIZADOR
//					if(validaAsientoContable(registroDatos,new Long(periodo),Transaccion.LOCALIZADOR_PP.getId())){
//						//se debe generar el registro contable
//						System.out.println("se debe generar el registro contable asistencia funeraria" + registroDatos.getId().getNumeroContrato());
//						activacionesManejador.guardarRegistroContableAccesorio(registroDatos.getIdOper(),Transaccion.LOCALIZADOR_PP.getId());
//					}
//					else
//						System.out.println("no se genera registro contable localizador" + registroDatos.getId().getNumeroContrato());	
//				}
//			}
//			numRegs++;
		    if (mapProv.isEmpty()){
		    	registroDatos.setConteo(registroDatos.getConteo()+1);//
		    	mapProv.put(registroDatos.getId().getIdProveedor(),registroDatos );
		    }else{
		    	VwLayoutPagosProv reg= new VwLayoutPagosProv();
		    	
		    	reg= mapProv.remove(registroDatos.getId().getIdProveedor());
		    	if(reg ==null){
		    		registroDatos.setConteo(registroDatos.getConteo()+1);//
		    		mapProv.put(registroDatos.getId().getIdProveedor(),registroDatos );
		    	}
		    		
		    	if(reg!= null && (reg.getId().getIdProveedor().intValue() == registroDatos.getId().getIdProveedor().intValue())){
		    		reg.setMonto(reg.getMonto()+ registroDatos.getMonto());
		    		reg.setConteo(reg.getConteo()+1);//
		    		mapProv.put(reg.getId().getIdProveedor(), reg);
		    	}
		    }
		}
		for(Long key : mapProv.keySet()){
			VwLayoutPagosProv reg= new VwLayoutPagosProv();
	    	
	    	reg= mapProv.get(key);
			
			montoCeros = Parser.smpNumber((reg.getMonto()));
			entero = montoCeros.substring(0, montoCeros.indexOf("."));
		    decimal = montoCeros.substring(montoCeros.indexOf(".")+1,montoCeros.length());
//		    numContrato = reg.getId().getNumeroContrato().replaceFirst("^0*", "");
		    leyendaConsolidados = " "+ Parser.lpad(new Integer(reg.getConteo()).toString(),' ',5) + " "+
		    						FechaUtil.getFechaFormateada(FechaInicio,"MM-yyyy");
		    
			registro.append(Parser.lpad(reg.getNumCuenta(),' ',18));
			
//			registro.append(DataHard.getParamStr("PAGO_PROV_FINAN"));
			registro.append(ParametrosSistema.obtenerValor(IndiceParametros.PAGO_PROV_FINAN));
			
			registro.append(Parser.lpad(entero,'0',13));
			registro.append(".");
			registro.append(Parser.rpad(decimal,'0',2));
			
			registro.append(Parser.strQuitaCarac(Parser.rpad(reg.getProveedor(),' ',30).substring(0, 30)));
			registro.append("40");
			registro.append(reg.getCatBancos().getCveBanco());
			
			switch (reg.getId().getIdAccesorioFinanciado().intValue()){
			case 5:
				registro.append(Parser.rpad("PAGO LOCALIZADOR "+leyendaConsolidados, ' ', 30));
				break;
			case 10:
				registro.append(Parser.rpad("GARANTIA ESTETI"+leyendaConsolidados, ' ', 30));
				break;
			case 9:
				registro.append(Parser.rpad("SERVIC ASISTENC"+leyendaConsolidados, ' ', 30));
				break;
			case 11:
				registro.append(Parser.rpad("PLUS_KEY"+leyendaConsolidados, ' ', 30));
				break;
			case 12:
				registro.append(Parser.rpad("CERO_DEDUCIBLE"+leyendaConsolidados, ' ', 30));
				break;
			case 13:
				registro.append(Parser.rpad("RINESYLLANTAS"+leyendaConsolidados, ' ', 30));
				break;
			case 14:
				registro.append(Parser.rpad("ASIST FUNERARIA"+leyendaConsolidados, ' ', 30));
				break;
			case 15:
				registro.append(Parser.rpad("CAR COVER"+leyendaConsolidados, ' ', 30));
				break;
			default:
				registro.append(Parser.rpad("PAGO OPERACION"+leyendaConsolidados, ' ', 30));
			}
			registro.append("0");
			registro.append(formato.format(new Date())+"H"+"\r\n");
		}
		
		return registro.toString();
	}
	private boolean validaAsientoContable(VwLayoutPagosProv reg,Long periodo, Long tx) throws FinanMadridException{
//		Long props []= {1L};
		int count= 0;
		int countPP= 0;
		
		ContableRptBean bean= null;
//		List<SqlLayoutContablesSci> lista = new ArrayList<SqlLayoutContablesSci>();
		//Valida Asistencia Integral
		
		bean = new ContableRptBean(100L,reg.getId().getNumeroContrato() , 1L, null, null, null, null,periodo );
		 List<VwLayoutContables> vwLayoutContables = extraccionContableManejador.queryLayoutContableTXT(null,bean,null,null);
		
		count= vwLayoutContables.size();
		
		bean= new ContableRptBean(tx,reg.getId().getNumeroContrato() , 1L, null, null, null, null,null );
		List<VwLayoutContables> vwLayoutContables_PP = extraccionContableManejador.queryLayoutContableTXT(null,bean,null,null);
		
		countPP= vwLayoutContables_PP.size();
			
		
		//no tiene ese accesorio financiado  
		if(count ==0 && countPP==0)
			return false;
		//no existe la combinacion
		else if(count ==0 && countPP > 1)
			return false;
		//ya esta completa la conta, y falta el pago a proveedores 
		else if(count > 1 && countPP==0)
			return true;
		//falta la conta de proveedores 
		else if((count == 1 && countPP==0))
			return true;
		//ya esta completa la conta
		else if(count == 1 && countPP > 1)
			return false;
		else
			return false;
	}
//	private boolean validaAsientoContableAsistencia(VwLayoutPagosProv reg,Long periodo) throws FinanMadridException{
////		Long props []= {1L};
//		int count= 0;
//		int countPP= 0;
//		
//		ContableRptBean bean= null;
////		List<SqlLayoutContablesSci> lista = new ArrayList<SqlLayoutContablesSci>();
//		//Valida Asistencia Integral
//		
//		bean = new ContableRptBean(100L,reg.getId().getNumeroContrato() , 1L, null, null, null, null,periodo );
//		 List<VwLayoutContables> vwLayoutContables = extraccionContableManejador.queryLayoutContableTXT(null,bean,null,null);
//		
//		count= vwLayoutContables.size();
//		
//		bean= new ContableRptBean(953L,reg.getId().getNumeroContrato() , 1L, null, null, null, null,null );
//		List<VwLayoutContables> vwLayoutContables_PP = extraccionContableManejador.queryLayoutContableTXT(null,bean,null,null);
//		
//		countPP= vwLayoutContables_PP.size();
//			
//		
//		//no tiene ese accesorio financiado  
//		if(count ==0 && countPP==0)
//			return false;
//		//no existe la combinacion
//		else if(count ==0 && countPP > 1)
//			return false;
//		//ya esta completa la conta, y falta el pago a proveedores 
//		else if(count > 1 && countPP==0)
//			return true;
//		//falta la conta de proveedores 
//		else if((count == 1 && countPP==0))
//			return true;
//		//ya esta completa la conta
//		else if(count == 1 && countPP > 1)
//			return false;
//		else
//			return false;
//	}
//	private boolean validaAsientoContableGarantia(VwLayoutPagosProv reg,Long periodo) throws FinanMadridException{
////		Long props []= {1L};
//		int count= 0;
//		int countPP= 0;
//		
//		ContableRptBean bean= null;
////		List<SqlLayoutContablesSci> lista = new ArrayList<SqlLayoutContablesSci>();
//		//Valida Asistencia Integral
//
//		//Valida Garantia Estetica
//		bean= new ContableRptBean(100L,reg.getId().getNumeroContrato() , 1L, null, null, null, null,periodo );
////		lista = (List<SqlLayoutContablesSci>)  extraccionContableManejador.queryLayoutContableXTrans(props, bean, null, true, false, null);
//		List<VwLayoutContables> vwLayoutContables = extraccionContableManejador.queryLayoutContableTXT(null,bean,null,null);
//		
//		count= vwLayoutContables.size();
//		
//		bean= new ContableRptBean(954L,reg.getId().getNumeroContrato() , 1L, null, null, null, null,null );
////		lista = (List<SqlLayoutContablesSci>)  extraccionContableManejador.queryLayoutContableXTrans(props, bean, null, true, false, null);
//		List<VwLayoutContables> vwLayoutContables_PP = extraccionContableManejador.queryLayoutContableTXT(null,bean,null,null);
//		
//		countPP= vwLayoutContables_PP.size();
//			
//		
//		//no tiene ese accesorio financiado  
//		if(count ==0 && countPP==0)
//			return false;
//		//no existe la combinacion
//		else if(count ==0 && countPP > 1)
//			return false;
//		//ya esta completa la conta, y falta el pago a proveedores
//		else if(count > 1 && countPP==0)
//			return true;
//		//falta la conta de proveedores 
//		else if((count == 1 && countPP==0))
//			return true;
//		//ya esta completa la conta
//		else if(count == 1 && countPP > 1)
//			return false;
//		else
//			return false;
//	}
//	private boolean validaAsientoContablePlusKey(VwLayoutPagosProv reg,Long periodo) throws FinanMadridException{
//		int count= 0;
//		int countPP= 0;
//		
//		ContableRptBean bean= null;
//
//		//Valida Plus Key
//		bean= new ContableRptBean(100L,reg.getId().getNumeroContrato() , 1L, null, null, null, null,periodo );
//		List<VwLayoutContables> vwLayoutContables = extraccionContableManejador.queryLayoutContableTXT(null,bean,null,null);
//		
//		count= vwLayoutContables.size();
//		
//		bean= new ContableRptBean(955L,reg.getId().getNumeroContrato() , 1L, null, null, null, null,null );
//		List<VwLayoutContables> vwLayoutContables_PP = extraccionContableManejador.queryLayoutContableTXT(null,bean,null,null);
//		
//		countPP= vwLayoutContables_PP.size();
//		
//		//no tiene ese accesorio financiado  
//		if(count ==0 && countPP==0)
//			return false;
//		//no existe la combinacion
//		else if(count ==0 && countPP > 1)
//			return false;
//		//ya esta completa la conta, y falta el pago a proveedores
//		else if(count > 1 && countPP==0)
//			return true;
//		//falta la conta de proveedores 
//		else if((count == 1 && countPP==0))
//			return true;
//		//ya esta completa la conta
//		else if(count == 1 && countPP > 1)
//			return false;
//		else
//			return false;
//	}
	
	
	private String generaRegistrosLocalizador(List<VwLayoutPagosProv> pagos2 ){
		String montoCeros = "";
		String entero = "";
		String decimal = "";
		String numContrato = "";
		
		String patron = "ddMMyy";
		SimpleDateFormat formato = new SimpleDateFormat(patron);
		StringBuilder registro = new StringBuilder();
		
		for(VwLayoutPagosProv pago :pagos2)
		{
			 
			 
			montoCeros = Parser.smpNumber((pago.getMonto()));
			entero = montoCeros.substring(0, montoCeros.indexOf("."));
		    decimal = montoCeros.substring(montoCeros.indexOf(".")+1,montoCeros.length());
		    numContrato = pago.getId().getNumeroContrato().replaceFirst("^0*", "");
			if (pago!= null){
				registro.append(Parser.lpad(pago.getNumCuenta(),' ',18));
//				registro.append(DataHard.getParamStr("PAGO_PROV_FINAN"));
				registro.append(ParametrosSistema.obtenerValor(IndiceParametros.PAGO_PROV_FINAN));
				registro.append(Parser.lpad(entero,'0',13));
				registro.append(".");
				registro.append(Parser.rpad(decimal,'0',2));
				registro.append(Parser.strQuitaCarac(Parser.rpad(pago.getProveedor(),' ',30).substring(0, 30)));
				registro.append("40");
				registro.append(pago.getCatBancos().getCveBanco());
				switch (pago.getId().getIdAccesorioFinanciado().intValue()){
				case 5:
					registro.append(Parser.rpad("PAGO LOCALIZADOR "+numContrato, ' ', 30));
					break;
				case 10:
					registro.append(Parser.rpad("GARANTIA ESTETI"+numContrato, ' ', 30));
					break;
				case 9:
					registro.append(Parser.rpad("SERVIC ASISTENC"+numContrato, ' ', 30));
					break;
				default:
					registro.append(Parser.rpad("PAGO OPERACION"+numContrato, ' ', 30));
				}

				registro.append("0");
				registro.append(formato.format(new Date())+"H"+"\r\n");
				
			}
		}
		return registro.toString();
	}
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {}
	public PagoProveedoresService getPagoProveedoresManejador() {
		return pagoProveedoresManejador;
	}
	public void setPagoProveedoresManejador(
			PagoProveedoresService pagoProveedoresManejador) {
		this.pagoProveedoresManejador = pagoProveedoresManejador;
	}
	public void setExtraccionContableManejador(
			ExtraccionContableService extraccionContableManejador) {
		this.extraccionContableManejador = extraccionContableManejador;
	}
	public void setActivacionesManejador(
			ActivacionesService activacionesManejador) {
		this.activacionesManejador = activacionesManejador;
	}	
}