
package finanmadrid.forms.procesos.cobros;

import java.util.List;
import java.util.regex.Matcher;

import javax.validation.ValidationException;

import org.fmm.archivos.carga.Validador;
import org.fmm.dao.SiafaDAO;

import finanmadrid.beans.procesos.cobros.CargaMasivaPagoCobrosBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.FmatfTCatTipoPago;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.servicios.FilterService;

public class CargaCobrosValidador<T> extends Validador<T> {

	private SiafaDAO siafaDAO;
	private FilterService filterService;
	

	public CargaCobrosValidador(SiafaDAO siafaDAO, FilterService filterService) {
		super();
		this.siafaDAO = siafaDAO;
		this.filterService = filterService;
	}

	
	@SuppressWarnings("unchecked")
	public void aplicarValidacionesNegocio(T objetoAValidar) throws ValidationException {
		Long   contadorErrores = 0L;
		String errores = "";
		try {
			
			CargaMasivaPagoCobrosBean bean = (CargaMasivaPagoCobrosBean) objetoAValidar;
			
			String tipoPago = bean.getTipoPago();
			
			if(tipoPago == null){
				errores += "TIPO_PAGO - "+bean.getTipoPago()+" Invalido               ";
				contadorErrores = contadorErrores+1;
			}else{
				
				tipoPago = tipoPago.trim();
				boolean validaTipoPago = true;
				
				List<FmatfTCatTipoPago> catTipoPagolist = (List<FmatfTCatTipoPago>) siafaDAO.findByProperties(FmatfTCatTipoPago.class, "idTipoPago <> ? ",999L);
				for (FmatfTCatTipoPago element : catTipoPagolist) {
					if(element.getDescripcion().equals(tipoPago)){
						validaTipoPago = false;break;
					}
				}
				
				if(validaTipoPago == true){
					errores += "TIPO_PAGO - "+bean.getTipoPago()+" Invalido               ";
					contadorErrores = contadorErrores+1;
				}
			}

			

			
			String contrato = "";
			contrato = Parser.lpad(bean.getNumeroContrato().trim(), '0', 13);
			
			Operaciones operaciones = (Operaciones) siafaDAO.findUniqueByProperties(Operaciones.class, "numeroContrato = ? ", contrato);
			if(operaciones==null){
				errores += "CONTRATO - "+bean.getNumeroContrato().trim()+" Invalido               ";
				contadorErrores = contadorErrores+1;
			}
			
			if(bean.getBanco() == null){
				errores += "BANCO - "+bean.getBanco().trim()+" Invalido               ";
				contadorErrores = contadorErrores+1;
			}else if("".equals(bean.getBanco())){
				errores += "BANCO - "+bean.getBanco().trim()+" Invalido               ";
				contadorErrores = contadorErrores+1;
			}else if(!"banamex ingresos".equals(bean.getBanco()) &&
					!"bbva bancomer ingresos".equals(bean.getBanco()) &&
					!"bbva bancomer pagos".equals(bean.getBanco()) &&
					!"hsbc ingresos".equals(bean.getBanco()) &&
					!"hsbc pagos".equals(bean.getBanco()) &&
					!"santander serfin".equals(bean.getBanco()) &&
					!"scotiabank inverlat".equals(bean.getBanco())  &&
					!"cibanco pagos".equals(bean.getBanco())  &&
					!"cibanco ingresos".equals(bean.getBanco())  &&
					!"finsus ingresos".equals(bean.getBanco())  &&
					!"finsus pagos".equals(bean.getBanco())  &&
					!"personal ingresos".equals(bean.getBanco())  &&
					!"personal pagos".equals(bean.getBanco())  &&
					!"stp".equals(bean.getBanco()) &&
					!"bancoppel pagos".equals(bean.getBanco())&&
					!"bancoppel ingresos".equals(bean.getBanco()) 
					){//mpm
				errores +="BANCO - "+bean.getBanco().trim()+" Invalido               ";
				contadorErrores = contadorErrores+1;
			}
			
			if(bean.getTipoAplicacion() == null){
				errores += "TIPO APLICACION - "+bean.getTipoAplicacion().trim()+" Invalido               ";
				contadorErrores = contadorErrores+1;
			}else if("".equals(bean.getTipoAplicacion())){
			    errores += "TIPO APLICACION - "+bean.getTipoAplicacion().trim()+" Invalido               ";
				contadorErrores = contadorErrores+1;
			}else if(!"ordinario".equals(bean.getTipoAplicacion()) &&
					!"plazo directo".equals(bean.getTipoAplicacion()) &&
					!"plazo ordinario".equals(bean.getTipoAplicacion()) &&
					!"cuota directo".equals(bean.getTipoAplicacion()) &&
					!"cuota ordinario".equals(bean.getTipoAplicacion()) &&
					!"liq total".equals(bean.getTipoAplicacion()) &&
					!"liq siniestro".equals(bean.getTipoAplicacion()) &&
					!"liq refinanciado".equals(bean.getTipoAplicacion())
					
					){
				
				errores += "TIPO APLICACION - "+bean.getTipoAplicacion().trim()+" Invalido               ";
				contadorErrores = contadorErrores+1;
			}
			
			if(bean.getMonto()==null){
				errores += "MONTO - "+bean.getMonto()+" Invalido               ";
				contadorErrores = contadorErrores+1;
			}else if("".equals(bean.getMonto())){
				errores += "MONTO - "+bean.getMonto()+" Invalido               ";
				contadorErrores = contadorErrores+1;
			}else if(bean.getMonto()< 0.0){
				errores +="MONTO - "+bean.getMonto()+" Invalido               ";
				contadorErrores = contadorErrores+1;
			}
			
			String dia = bean.getFecha().substring(0,2);
			String diagonal1 = bean.getFecha().substring(2,3);
			String mes = bean.getFecha().substring(3,5);
			String diagonal2 = bean.getFecha().substring(5,6);
			String anio = bean.getFecha().substring(6,10);
			
			
			if(bean.getFecha() == null){
				errores += "MONTO - "+bean.getMonto()+" Invalido               ";
				contadorErrores = contadorErrores+1;
			}if("".equals(bean.getFecha())){
				errores += "MONTO - "+bean.getMonto()+" Invalido               ";
				contadorErrores = contadorErrores+1;
			}
			
			if(bean.getFecha().length() != 10){
				errores += "MONTO - "+bean.getMonto()+" Invalido               ";		
				contadorErrores = contadorErrores+1;
			}else if(dia.length()!=2){
				errores += "MONTO - "+bean.getMonto()+" Invalido               "; 		
				contadorErrores = contadorErrores+1;
			}else if(diagonal1.length() != 1){
				errores += "MONTO - "+bean.getMonto()+" Invalido               ";		
				contadorErrores = contadorErrores+1;
			}else if(mes.length() != 2){
				errores += "MONTO - "+bean.getMonto()+" Invalido               ";		
				contadorErrores = contadorErrores+1;
			}else if(diagonal2.length() != 1){
				errores += "MONTO - "+bean.getMonto()+" Invalido               ";		
				contadorErrores = contadorErrores+1;
			}else if(anio.length() != 4){
				errores += "MONTO - "+bean.getMonto()+" Invalido               ";		
				contadorErrores = contadorErrores+1;
			}else if(!"/".equals(diagonal1)){
				errores +=  "MONTO - "+bean.getMonto()+" Invalido               ";
				contadorErrores = contadorErrores+1;
			}else if(!"/".equals(diagonal2)){
				errores +=  "MONTO - "+bean.getMonto()+" Invalido               ";
				contadorErrores = contadorErrores+1;
			}
			
		if(contadorErrores > 0){
			throw new ValidationException(errores);
		}
			
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new ValidationException("GENERAL - Error de sistema "+e.getLocalizedMessage());
		}
		    
					
	}
	
	/**
	 * en caso de true el formato es correcto [dd/mm/yyyy] de lo contrario false
	 * @param dato
	 * @return
	 */
	private boolean validaFormatoFecha(String dato){
	      boolean resultado= false;
	      java.util.regex.Pattern p = java.util.regex.Pattern.compile("[0-9]{2}/[0-9]{2}/[0-9]{4}");
	      Matcher m = p.matcher(dato);
	      if (m.find())
	        resultado = true;
	      return resultado; 
	}
	
	
}
