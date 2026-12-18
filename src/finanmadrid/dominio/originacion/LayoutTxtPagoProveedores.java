package finanmadrid.dominio.originacion;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.ext.pojo.VwLayoutPagosProv;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class LayoutTxtPagoProveedores {

	/**
	 * Regresa 
	 * 
	 * @param pagos2
	 * @return
	 */
	public static String generarLayoutInterbancario(List<VwLayoutPagosProv> pagos2 ) throws FinanMadridException {
		try {
			String patron = "ddMMyy";
			SimpleDateFormat formato = new SimpleDateFormat(patron);
			StringBuilder registro = new StringBuilder();
			
			for(VwLayoutPagosProv pago :pagos2) {
				 
				String montoCeros = Parser.smpNumber((pago.getMonto()));
				String entero = montoCeros.substring(0, montoCeros.indexOf("."));
				String decimal = montoCeros.substring(montoCeros.indexOf(".")+1,montoCeros.length());
				String numContrato = pago.getId().getNumeroContrato().replaceFirst("^0*", "");
				
				if (pago != null){
					registro.append(Parser.lpad(pago.getNumCuenta(),' ',18));
//					registro.append(DataHard.getParamStr("PAGO_PROV_FINAN"));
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
			System.out.println(registro.toString());
			return registro.toString();
	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar cadena con layout de pago a proveedores interbancario");
		}
	}
	
	/**
	 * 
	 * @param pagos
	 * @return
	 */
	public static String generarLayoutBancomer(List<VwLayoutPagosProv> pagos ) {
		
		StringBuilder registro = new StringBuilder();
		
		Map<String, VwLayoutPagosProv> mapAgencias = new HashMap<String, VwLayoutPagosProv>();
		
		for(VwLayoutPagosProv registroCons :pagos){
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
			
	    	String montoCeros = Parser.smpNumber((reg.getMonto()));
	    	String entero = montoCeros.substring(0, montoCeros.indexOf("."));
	    	String decimal = montoCeros.substring(montoCeros.indexOf(".")+1,montoCeros.length());
	    	String numContrato = reg.getId().getNumeroContrato().replaceFirst("^0*", "");
		    
		    
	    	String contratoNombre = "OP"+reg.getId().getNumeroContrato() + reg.getCliente();
		    contratoNombre = contratoNombre.length() >= 30 ? contratoNombre.substring(0, 30) : Parser.rpad(contratoNombre, ' ', 30);
		    montoCeros = Parser.smpNumber(reg.getMonto());
		    entero = montoCeros.substring(0, montoCeros.indexOf("."));
		    decimal = montoCeros.substring(montoCeros.indexOf(".")+1,montoCeros.length());
		    String numCta = reg.getNumCuenta() != null ? reg.getNumCuenta() : "";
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
		System.out.println(registro.toString());
		return registro.toString();
	}
	public static String generaRegistrosCibancoInter(List<VwLayoutPagosProv> pagos2 ){
		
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
				if(Parser.strQuitaCarac(pago.getProveedor()).length() >35) {
					registro.append(Parser.strQuitaCarac(pago.getProveedor()).substring(0,35)+",");	
				}else {
					registro.append(Parser.strQuitaCarac(pago.getProveedor())+",");	
				}
				registro.append(",");
				registro.append(descripcion);
				registro.append("\r\n");
				totalRegs= totalRegs+1;
			}
		}
		//agrega trailer
		df = new DecimalFormat("#.00");
		registro.append("T,"+totalRegs.toString()+","+df.format(montoTotal));
		
		return registro.toString();
	}
}
