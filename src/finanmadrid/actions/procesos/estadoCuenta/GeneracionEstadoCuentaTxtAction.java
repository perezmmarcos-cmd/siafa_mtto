package finanmadrid.actions.procesos.estadoCuenta;

import hildebrando.framework.util.Fechas;

import java.io.PrintWriter;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.time.DateUtils;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessage;
import org.fmm.archivos.ArchivoException;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.constantes.SiafaConstantes.PropietarioEdoCuenta;
import finanmadrid.dominio.cat.CalculoCatService;
import finanmadrid.dominio.procesos.cobros.Parametros;
import finanmadrid.dominio.procesos.estadoCuenta.EstadoCuentaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.procesos.estadoCuenta.ConsultaEstadoCuentaForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTContingenciaDetalle;
import finanmadrid.persistencia.pojo.SqlEstadoCuenta;
import finanmadrid.persistencia.pojo.seguros.FmatfTAvisoRenovaciones;

/**
 * 
 *
 */
public class GeneracionEstadoCuentaTxtAction extends MenuSiafaAction {
	
	private EstadoCuentaService estadoCuentaTxtManejador;
	private CalculoCatService calculoCatManejador;

	
	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {
		ConsultaEstadoCuentaForm forma = (ConsultaEstadoCuentaForm) form;
		estadoCuentaTxtManejador.aplicarActualizacionLoteCAT(forma.getIdUsr());
		forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("cat.actualizacion"));
	}
	
	protected void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  
			throws FinanMadridException, ValidationException, ArchivoException {
		ConsultaEstadoCuentaForm forma = (ConsultaEstadoCuentaForm) form;
		
		List<SqlEstadoCuenta> listaConsultaEstadoCuenta = null;
		List<FmatfTAvisoRenovaciones> lstAviso = null;
		List<FmatfTAvisoRenovaciones> lstRenov = null;
		List<FmatfTContingenciaDetalle> lstBenef = null;
		Integer conteoEstados  = 0;
		Long periodo = null;
		Long idOper = null;
		periodo = estadoCuentaTxtManejador.getMaxID(CatPeriodosContables.class, "idPeriodo") - 1;
		lstAviso = (List<FmatfTAvisoRenovaciones>) estadoCuentaTxtManejador.findByProperties(FmatfTAvisoRenovaciones.class, "idPeriodo = ? and tipoAviso = ?", periodo, 1L);
		lstRenov = (List<FmatfTAvisoRenovaciones>) estadoCuentaTxtManejador.findByProperties(FmatfTAvisoRenovaciones.class, "idPeriodo = ? and tipoAviso = ?", periodo, 2L);
		lstBenef = (List<FmatfTContingenciaDetalle>) estadoCuentaTxtManejador.findAll(FmatfTContingenciaDetalle.class);
		
		if (validarContratos(forma.getContratosFaltantes())) {
			Long[] contratos = convertirContratos(forma.getContratosFaltantes());
			conteoEstados = contratos.length;
			listaConsultaEstadoCuenta = (List<SqlEstadoCuenta>) estadoCuentaTxtManejador.consultaEstadosDeCuenta(contratos);
		} else {
			conteoEstados = estadoCuentaTxtManejador.conteoEstadosDeCuentaTxt(PropietarioEdoCuenta.getById(forma.getComboCartera()));
			listaConsultaEstadoCuenta = (List<SqlEstadoCuenta>) estadoCuentaTxtManejador.consultaEstadosDeCuenta(PropietarioEdoCuenta.getById(forma.getComboCartera()), periodo - 1L);
		}
		
		if (listaConsultaEstadoCuenta == null || listaConsultaEstadoCuenta.isEmpty()){
			throw new ValidationException("msg.rpt.noRegistros");
		}
		
		//TODO Agregar Avisos de Renovación de Seguros e Importes de Seguros en los 
		for (SqlEstadoCuenta sqlEstadoCuenta : listaConsultaEstadoCuenta) {
			for (FmatfTAvisoRenovaciones fmatfTAvisoRenovaciones : lstAviso) {
				idOper = Long.parseLong(fmatfTAvisoRenovaciones.getContrato().substring(fmatfTAvisoRenovaciones.getContrato().length() - 5, fmatfTAvisoRenovaciones.getContrato().length()));
				if(idOper.equals(sqlEstadoCuenta.getIdOper()) && fmatfTAvisoRenovaciones.getTipoAviso().equals(1L)){
					SimpleDateFormat sdf = new SimpleDateFormat("MM/yyyy");
					try {
						Calendar cal= Calendar.getInstance();
						int year = cal.get(Calendar.YEAR);
						String anio = Integer.toString(year);
						if(fmatfTAvisoRenovaciones.getFechaAplicacion() != null){
							Date fecha = sdf.parse(fmatfTAvisoRenovaciones.getFechaAplicacion()+"/"+anio);
							String header = "";
							header = sqlEstadoCuenta.getHh()+"|AVISO|Estimado Cliente, le informamos que está próximo a vencer su seguro de daños y/o vida. En cumplimiento del contrato le informamos que de no presentar la póliza autorizada de renovación se le estaría incrementando su capital a financiar que se vería reflejado en la mensualidad de vencimiento "+sdf.format(DateUtils.addMonths(fecha, 2));
							sqlEstadoCuenta.setHh(header);
							break;
						}else{
							//Date fecha = sdf.parse(fmatfTAvisoRenovaciones.getFechaAplicacion()+"/"+anio);
							String header = "";
							header = sqlEstadoCuenta.getHh()+"|AVISO|Estimado Cliente, le informamos que está próximo a vencer su seguro de daños y/o vida. En cumplimiento del contrato le informamos que de no presentar la póliza autorizada de renovación se le estaría incrementando su capital a financiar que se vería reflejado en la mensualidad de vencimiento "+"01/"+sdf.format(DateUtils.addMonths(new Date(), 2));
							sqlEstadoCuenta.setHh(header);
							break;
						}

					} catch (ParseException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}

				}
			}
		}
		
		for (SqlEstadoCuenta sqlEstadoCuenta : listaConsultaEstadoCuenta) {
			for (FmatfTAvisoRenovaciones fmatfTAvisoRenovaciones : lstRenov) {
				idOper = Long.parseLong(fmatfTAvisoRenovaciones.getContrato().substring(fmatfTAvisoRenovaciones.getContrato().length() - 5, fmatfTAvisoRenovaciones.getContrato().length()));
				if(idOper.equals(sqlEstadoCuenta.getIdOper()) && fmatfTAvisoRenovaciones.getTipoAviso().equals(2L)){
					//TODO
					if(fmatfTAvisoRenovaciones.getTipoPoliza().equals("1")){
						String header = "";
						DecimalFormat myFormatter = new DecimalFormat("###,###.###");
						header = "|:DD||"+fmatfTAvisoRenovaciones.getFechaAplicacion()+"|SEGURO DE DAÑOS|"+myFormatter.format(fmatfTAvisoRenovaciones.getMontoTotalPrima())+"|";
						sqlEstadoCuenta.setDdSegAuto(header);						
					}else{
						String header = "";
						DecimalFormat myFormatter = new DecimalFormat("###,###.00#");
						header = "|:DD||"+fmatfTAvisoRenovaciones.getFechaAplicacion()+"|SEGURO DE VIDA|"+myFormatter.format(fmatfTAvisoRenovaciones.getMontoTotalPrima())+"|";
						sqlEstadoCuenta.setDdSegVida(header);
					}

				}
			}
		}		
		
		//AVISO CONTRATOS BENEFICIADOS
		for (SqlEstadoCuenta sqlEstadoCuenta : listaConsultaEstadoCuenta) {
			for(FmatfTContingenciaDetalle benef : lstBenef){
				idOper = benef.getOperaciones().getIdOper();
				if(idOper.equals(sqlEstadoCuenta.getIdOper())){
					String header = "";
					header = sqlEstadoCuenta.getHh()+"|DIFERIMIENTO MENSUALIDADES|Estimado Cliente, le informamos que, de acuerdo a su petición para diferir las mensualidades de su crédito hasta por "+benef.getMeses()+" meses, los intereses ordinarios generados durante ese periodo los verá reflejado en su estado de cuenta con la descripción 'Interés Diferimiento' por el resto del plazo del crédito. En caso de alguna duda al respecto, puede contactar al área de Cobranza al correo electrónico cobranza@cibanco.com";
					sqlEstadoCuenta.setHh(header);
					
				}
			}
		}
				
		
//		for (SqlEstadoCuenta sqlEstadoCuenta : listaConsultaEstadoCuenta) {
//			if(sqlEstadoCuenta.getIdOper() == 29088){
//				System.out.println("HH: "+sqlEstadoCuenta.getHh());
//				System.out.println("Auto: "+sqlEstadoCuenta.getDdSegAuto());
//				System.out.println("Vida: "+sqlEstadoCuenta.getDdSegVida());
//			}
//		}
		
		try {
			
			
			String nombreArchivo = Parametros.NOMBRE_ESTADO_CUENTA +(genNombArchivo(forma).length() == 0 ?"":"_"+genNombArchivo(forma)) +"_"+conteoEstados +".txt";		
			response.setHeader("Content-disposition", "attachment;filename=\"" + nombreArchivo + "\"");
			response.setContentType("text/html");
			PrintWriter out = response.getWriter();
			estadoCuentaTxtManejador.generarArchivoEstadoCuenta(listaConsultaEstadoCuenta, out);		
			out.close();
			log.info(request.getUserPrincipal()+" "+request.getLocalAddr()+" "+nombreArchivo);
			
		} catch (Exception e) {
			throw new FinanMadridException("error.general","Al escribir archivo txt");
		}
	}
	
	private boolean validarContratos(String contratos) throws ValidationException {
		if (StringUtils.isNotBlank(contratos)) {
			return true;
		} else {
			return false;
		}
	}
	
	private Long[] convertirContratos(String contratos) throws ValidationException {
		String[] contratosStringArray  = contratos.split(",");
		Long[] contratosArray =  new Long[contratosStringArray.length];
		for (int i = 0; i < contratosStringArray.length; i++) {
			contratosArray[i] = Long.valueOf(contratosStringArray[i]);
		}
		return contratosArray;
	}
	
	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {
		ConsultaEstadoCuentaForm forma = (ConsultaEstadoCuentaForm) form;
		Integer conteoEstados = estadoCuentaTxtManejador.conteoEstadosDeCuentaTxt(PropietarioEdoCuenta.getById(forma.getComboCartera()));
		if (conteoEstados == null) {
			conteoEstados = 0;
		}
		forma.setConteoEstados(new Long(conteoEstados));
//		forma.setMsg(" El total de Estados de Cuenta es: "+estadoCuentaTxtManejador.conteoEstadosDeCuentaTxt(Propietario.getById(idCartera)));			
	}

	@SuppressWarnings("unused")
	private String obtenerPeriodoEstadoCuenta()throws FinanMadridException {
		try {
			  String fechaPeriodo= "";
		 	  Calendar hoy = Calendar.getInstance();
         	  int dia = hoy.get(Calendar.DATE);
         	  int mes =hoy.get(Calendar.MONTH);
         	  int anio=hoy.get(Calendar.YEAR);
         	  
         	  fechaPeriodo= Fechas.strFechaMA(Parser.mkAnioMes(hoy.getTime()));
         	 
         	  if(dia <=5){
         		 Calendar hoy2 = Calendar.getInstance();
         		  int dia2 = hoy.get(Calendar.DATE);
         		  int mes2 = hoy.get(Calendar.MONTH);
         		  int anio2 =hoy.get(Calendar.YEAR);
             	  hoy.add(Calendar.MONTH,-1);
             	  fechaPeriodo= Fechas.strFechaMA(Parser.mkAnioMes(hoy.getTime()));
         	  }
         	 return fechaPeriodo;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e);
		} 
	}
	
	private String genNombArchivo(ConsultaEstadoCuentaForm form) {
		String descCartera= "";		 
		if(form.getComboCartera() != null) {
			PropietarioEdoCuenta propSelec = PropietarioEdoCuenta.getById(form.getComboCartera());
			if (propSelec != null){
				for (PropietarioEdoCuenta propietario : PropietarioEdoCuenta.values()) {
					if(propietario.equals(propSelec)) {
						 descCartera = propietario.name();
					 }
				}
			}
		}
		
		 return descCartera;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.BaseForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		ConsultaEstadoCuentaForm forma = (ConsultaEstadoCuentaForm) form;
		
		forma.setPeriodoEdoCuenta(obtenerPeriodoEstadoCuenta());
		forma.setUltimaActualizacion(calculoCatManejador.consultarUltimaActualizacion());
		
		 List<ClaveDescripcion> listaCartera = new ArrayList <ClaveDescripcion>();
//		 for (Propietario propietario : Propietario.values()) {
//			listaCartera.add(new ClaveDescripcion(propietario.getId(),propietario.name()));
//		 }
		 for (PropietarioEdoCuenta propietario : PropietarioEdoCuenta.values()) {
			listaCartera.add(new ClaveDescripcion(propietario.getId(),propietario.name()));
		 }		 
		 forma.setListaCartera(listaCartera);	
		
	}

	public void setEstadoCuentaTxtManejador(EstadoCuentaService estadoCuentaTxtManejador) {
		this.estadoCuentaTxtManejador = estadoCuentaTxtManejador;
	}

	public void setCalculoCatManejador(CalculoCatService calculoCatManejador) {
		this.calculoCatManejador = calculoCatManejador;
	}


}