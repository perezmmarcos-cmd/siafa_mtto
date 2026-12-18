package finanmadrid.txt;

import java.text.DecimalFormat;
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

public class PagoProveedorCIBInterCsv extends SiafaBaseAction {
	
	private ActivacionesService activacionesManejador;
	private PagoProveedoresService pagoProveedoresManejador;
	private ExtraccionContableService extraccionContableManejador;
	
	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) 
		throws ValidationException, FinanMadridException, Exception 
	{
		Date ini = (Date) session.getAttribute("val1");
		Date fin = (Date) session.getAttribute("val2");
		
		
		Logger.log(Logger.INFO, PagoProveedorCIBInterCsv.class.getName() + " generaRelacion:Range: " + ini + " to " + fin);
		String patron = "ddMMyy";
		SimpleDateFormat formato = new SimpleDateFormat(patron);
		StringBuilder registro = new StringBuilder();
		
		try{			
			List<VwLayoutPagosProv> pagos2 = null;
			String nombreArchivo = "O_1000038268" ;
			pagos2 = pagoProveedoresManejador.consultaDatosProveedoresCibInterbancario(ini, fin, "");
			if(pagos2 !=null){
				registro.append(generaRegistrosCibancoInter( pagos2));
			}
			
			if(registro.length()  > 0)
			{
				try{
					String pathParam = ParametrosSistema.obtenerValor(IndiceParametros.PATH_ARCHIVOS_PAGOS_PROVEEDORES);
					String ambiente= ParametrosSistema.obtenerValor(IndiceParametros.AMBIENTE_DE_WEB_SERVICES_ACTIVO);
					
					ArchivoUtil.generarArchivoCsv(pathParam, nombreArchivo, registro);
					if("1".equals(ambiente))
						FTPUtil.enviarArchivoFTPCsv(pathParam, nombreArchivo, 1);
					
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


	
	
	private String generaRegistrosCibancoInter(List<VwLayoutPagosProv> pagos2 ){
		
		String patron = "ddMMyy";
		SimpleDateFormat formato = new SimpleDateFormat(patron);
		StringBuilder registro = new StringBuilder();
		DecimalFormat df = new DecimalFormat("#.00");
		Double montoTotal = 0.0;
		Long totalRegs= 0l;
		Map<String, VwLayoutPagosProv> mapAgencias = new HashMap<String, VwLayoutPagosProv>();
		
		for(VwLayoutPagosProv pago :pagos2)
		{
			String key = pago.getId().getNumeroContrato()+"-"+ pago.getId().getIdProveedor();
			if (mapAgencias.isEmpty())
				mapAgencias.put(key,pago );
		    else{
		    	VwLayoutPagosProv reg= new VwLayoutPagosProv();
		    	
		    	reg= mapAgencias.remove(key);
		    	if(reg ==null)
		    		mapAgencias.put(key,pago);
		    	
		    	if(reg!= null && (key.equals(reg.getId().getNumeroContrato()+"-"+reg.getId().getIdProveedor()))){
		    		reg.setMonto(reg.getMonto()+ pago.getMonto());
		    		mapAgencias.put(key, reg);
		    	}
		    }
		}
	    String cuentaCargoCib = "00000398470";
	    String param = ParametrosSistema.obtenerValor("CTA_CARGO_CIB");
		if(param!=null && !param.isEmpty()) {
			cuentaCargoCib = param;
		}
		
		for(String key : mapAgencias.keySet()){
			VwLayoutPagosProv pago= new VwLayoutPagosProv();
			pago= mapAgencias.get(key);
		    String descripcion = pago.getId().getNumeroContrato().replaceFirst("^0*", "");
			if (pago!= null){
				
				montoTotal =montoTotal + pago.getMonto();
				df = new DecimalFormat("#.00");

				registro.append("D,");
				registro.append(cuentaCargoCib+",");
				registro.append(df.format(pago.getMonto())+",");
				registro.append(Parser.lpad(pago.getNumCuenta(),'0',18)+",");
				String nombre =pago.getProveedor();
				nombre= Parser.strQuitaAcentos(nombre);
				nombre= Parser.strQuitaCarac(nombre);
				nombre= nombre.replace("-"," ");
				nombre= nombre.replace("+"," ");
				nombre= nombre.replace("&"," ");
				nombre= nombre.replace("."," ");
				nombre= nombre.replace("'"," ");
				
				if(nombre.length() >35) {
					registro.append(Parser.strQuitaCarac(nombre).substring(0,35)+",");	
				}else {
					registro.append(Parser.strQuitaCarac(nombre)+",");	
				}
				registro.append(",");
				registro.append(descripcion);
				registro.append("\r\n");
				totalRegs= totalRegs+1;
			}
		}
		//agrega trailer
		df = new DecimalFormat("#.00");
		registro.append("T,"+totalRegs+","+df.format(montoTotal));
		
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