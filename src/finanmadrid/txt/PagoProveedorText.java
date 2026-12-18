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
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.procesos.pagos.PagoProveedoresService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.ext.pojo.VwLayoutPagosProv;
import hildebrando.framework.logging.Logger;

public class PagoProveedorText extends SiafaBaseAction {
	private PagoProveedoresService pagoProveedoresManejador;

	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) 
		throws ValidationException, FinanMadridException, Exception 
	{
		Date ini = (Date) session.getAttribute("val1");
		Date fin = (Date) session.getAttribute("val2");
		Logger.log(Logger.INFO, PagoProveedorText.class.getName() + " generaRelacion:Range: " + ini + " to " + fin);
		StringBuilder registro = new StringBuilder();
		String patron = "dd-MM-yyyy";
		SimpleDateFormat formato = new SimpleDateFormat(patron);
		
		try
		{
			
			List<VwLayoutPagosProv> pagos2 = pagoProveedoresManejador.consultaDatosProveedoresBancomer(ini, fin, "");
			
			String nombreArchivo = "PagoProveedorBBVA";

			if(pagos2 !=null){
				registro.append(generaRegistros( pagos2));
				try{
					String pathParam = ParametrosSistema.obtenerValor(IndiceParametros.PATH_ARCHIVOS_PAGOS_PROVEEDORES);
					String ambiente= ParametrosSistema.obtenerValor(IndiceParametros.AMBIENTE_DE_WEB_SERVICES_ACTIVO);
					ArchivoUtil.generarArchivoTxt(pathParam, formato.format(new Date())+nombreArchivo, registro);
					if("1".equals(ambiente))
						FTPUtil.enviarArchivoFTP(pathParam, formato.format(new Date())+nombreArchivo, 1);
				}catch(Exception e){
					e.printStackTrace();
					throw new FinanMadridException(e);
				}
			}

			form.setForward("PAGOBBVA");
		} catch(Exception e) {
			ActionErrors errores = new ActionErrors();
			errores.add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("error.general"));
			form.setForward("PRNTERROR");
		}
	}
	private String generaRegistros(List<VwLayoutPagosProv> pagos2 ){
		String numContrato = "";
		
		String contratoNombre = "";
		String montoCeros = "";
		String numCta = "";
		String entero = "";
		String decimal = "";
		
//		String patron = "ddMMyy";
//		SimpleDateFormat formato = new SimpleDateFormat(patron);
		StringBuilder registro = new StringBuilder();
		
		Map<String, VwLayoutPagosProv> mapAgencias = new HashMap<String, VwLayoutPagosProv>();
		
		for(VwLayoutPagosProv registroCons :pagos2){
			String key = registroCons.getId().getNumeroContrato()+"-"+ registroCons.getId().getIdProveedor();
			if (mapAgencias.isEmpty())
				mapAgencias.put(key,registroCons );
		    else{
		    	VwLayoutPagosProv reg= new VwLayoutPagosProv();
		    	
		    	reg= mapAgencias.remove(key);
		    	if(reg ==null)
		    		mapAgencias.put(key,registroCons);
		    	
		    	if(reg!= null && (key.equals(reg.getId().getNumeroContrato()+"-"+reg.getId().getIdProveedor()))){
		    		reg.setMonto(reg.getMonto()+ registroCons.getMonto());
		    		mapAgencias.put(key, reg);
		    	}
		    }
		}
		
		for(String key : mapAgencias.keySet()){
			VwLayoutPagosProv reg= new VwLayoutPagosProv();
	    	
	    	reg= mapAgencias.get(key);
			
			montoCeros = Parser.smpNumber((reg.getMonto()));
			entero = montoCeros.substring(0, montoCeros.indexOf("."));
		    decimal = montoCeros.substring(montoCeros.indexOf(".")+1,montoCeros.length());
		    numContrato = reg.getId().getNumeroContrato().replaceFirst("^0*", "");
		    
		    
		    contratoNombre = "OP"+reg.getId().getNumeroContrato() + reg.getCliente();
		    contratoNombre = contratoNombre.length() >= 30 ? contratoNombre.substring(0, 30) : Parser.rpad(contratoNombre, ' ', 30);
		    montoCeros = Parser.smpNumber(reg.getMonto());
		    entero = montoCeros.substring(0, montoCeros.indexOf("."));
		    decimal = montoCeros.substring(montoCeros.indexOf(".")+1,montoCeros.length());
		    numCta = reg.getNumCuenta() != null ? reg.getNumCuenta() : "";
		    numCta = numCta.substring(6, 17);
		    numContrato = reg.getId().getNumeroContrato().replaceFirst("^0*", "");
		    
			if (reg!= null){
			    registro.append(Parser.lpad(numCta, '0', 18));
//			    registro.append(DataHard.getParamStr("PAGO_PROV_FINAN"));
			    registro.append(ParametrosSistema.obtenerValor(IndiceParametros.PAGO_PROV_FINAN));
			    registro.append(Parser.lpad(entero,'0',13));
			    registro.append(".");
			    registro.append(Parser.rpad(decimal,'0',2));
				registro.append(Parser.rpad("PAGO OPERACION "+numContrato, ' ', 30)+"\r\n");
				
			}
		}
		return registro.toString();
	}
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {}

	public void setPagoProveedoresManejador(
			PagoProveedoresService pagoProveedoresManejador) {
		this.pagoProveedoresManejador = pagoProveedoresManejador;
	}


}
