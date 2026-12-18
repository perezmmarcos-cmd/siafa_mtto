package finanmadrid.actions.seguros;

import hildebrando.framework.logging.Logger;
import hildebrando.framework.util.mail.SMTPSeguimiento;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import javax.activation.DataHandler;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.dominio.consultas.AmortizacionManejador;
import finanmadrid.dominio.seguros.CampaniasService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.consulta.TablaAmortizacionForm;
import finanmadrid.forms.seguros.ConsultaCampaniasSegurosForm;
import finanmadrid.pdf.documentos.AmortizaRenSegurosPDF;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatfTBitComisionInteres;
import finanmadrid.persistencia.pojo.FmatfTContingenciaDetalle;
import finanmadrid.persistencia.pojo.FmatfTRelCarenciaTarifa;
import finanmadrid.persistencia.pojo.FmatfTSaldoComisionInteres;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.SQLConsultaRenovaSeguimiento;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.seguros.FmatfTSeguimientoRenSeg;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;

public class ConsultaCampaniaSeguroAction extends SiafaBaseAction {
	private static final Log log = LogFactory.getLog(ConsultaCampaniaSeguroAction.class);
	
	private CampaniasService campaniasManejador;
	private AmortizacionManejador tablaAmortizacionManejador = new AmortizacionManejador();
	
	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		
	}

	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		ConsultaCampaniasSegurosForm forma = (ConsultaCampaniasSegurosForm) baseForm;
		forma.setForward("EXITO");
		String paterno=null, materno=null, nombre=null, rfc=null, contrato=null ;
		String razonSocial =null;
		
		if (forma.getOp() != null) {
			Logger.log(Logger.INFO, getClass().getName() + " user: " + forma.getUsr() + " op: " + forma.getOp());

			List<SQLConsultaRenovaSeguimiento> lista = null;
			
			if (forma.getOp().equals("init")){
				if(forma.getPaterno()!=null && !"".equals(forma.getPaterno()))
					paterno =forma.getPaterno();
				if (forma.getMaterno()!=null && !"".equals(forma.getMaterno()))
					materno = forma.getMaterno();
				if(forma.getNombre()!=null && !"".equals(forma.getNombre()))
					nombre = forma.getNombre();
				if(forma.getRazonSocial()!=null && !"".equals(forma.getRazonSocial()))
					razonSocial = forma.getRazonSocial() ;
				if(forma.getContrato()!=null && !"".equals(forma.getContrato()))
					contrato =forma.getContrato();
				if(forma.getRfc() != null && !"".equals(forma.getRfc() )) 
					rfc = forma.getRfc();
				if(forma.getRazonSocial()!=null && !"".equals(forma.getRazonSocial()))
					razonSocial =forma.getRazonSocial();

				
				lista =campaniasManejador.consultaNuevos(paterno, materno, nombre, rfc, contrato,razonSocial);
				forma.setForward("EXITO");
				forma.setLstRenovaciones(lista);
			}
			if (forma.getOp().equals("Limpiar")){
				forma.setPaterno(null);
				forma.setMaterno(null);
				forma.setNombre(null);
				forma.setRfc(null);
				forma.setContrato(null);
				forma.setContrato(null);
				forma.setRazonSocial(null);
				
				lista =campaniasManejador.consultaNuevos(paterno, materno, nombre, rfc, contrato,razonSocial);
				
				//lista =campaniasManejador.consultaNuevos(paterno, materno, nombre, rfc, contrato);
				forma.setLstRenovaciones(lista);
			}
			if (forma.getOp().equals("Consultar")){
				paterno= forma.getPaterno().trim().equals("")?null:forma.getPaterno().trim(); 
				materno=forma.getMaterno().trim().equals("")?null:forma.getMaterno().trim();
				nombre=forma.getNombre().trim().equals("")?null:forma.getNombre().trim();
				razonSocial = forma.getRazonSocial().trim().equals("")?null:forma.getRazonSocial().trim();
				
				rfc=forma.getRfc().trim().equals("")?null:forma.getRfc().trim();
				contrato = forma.getContrato().trim().equals("")?null:forma.getContrato().trim();
				//lista =campaniasManejador.consultaNuevos(paterno, materno, nombre, rfc,contrato);
				
				lista =campaniasManejador.consultaNuevos(paterno, materno, nombre, rfc, contrato,razonSocial);
				forma.setLstRenovaciones(lista);
			}
			if(forma.getOp().equals("Editar")){
				forma.setCboContactado(forma.getIdContactado());
				forma.setCboTipoContacto(forma.getIdTipoContacto());
				forma.setCboEstatusSeguimiento(forma.getIdEstatusSeguimiento());
				forma.setCboMotivoRechazo(forma.getIdMotivoRechazo());
				cargaCombos(forma);
				forma.setForward("DETALLE");
				forma.setEnviado("N");
				
			}
			if (forma.getOp().equals("Guardar")
					|| forma.getOp().equals("GuardarDatos")) {
				FmatfTSeguimientoRenSeg registro = campaniasManejador
						.consultaDetalle(forma.getIdPoliza());
				if (registro != null) {
					if (registro.getIdPolizaSeguros() != 0L) {
						if (forma.getOp().equals("Guardar")) {
							if (forma.getCboContactado() == null
									|| forma.getCboContactado().equals(""))
								registro.setIdContactado(null);
							else
								registro.setIdContactado(new Long(forma
										.getCboContactado()));

							if (forma.getCboTipoContacto() == null
									|| forma.getCboTipoContacto().equals(""))
								registro.setIdTipoContacto(null);

							else
								registro.setIdTipoContacto(new Long(forma
										.getCboTipoContacto()));

							if (forma.getCboEstatusSeguimiento() == null
									|| forma.getCboEstatusSeguimiento().equals(
											""))
								registro.setIdEstatusSeguimiento(null);
							else
								registro.setIdEstatusSeguimiento(new Long(forma
										.getCboEstatusSeguimiento()));

							if (forma.getCboMotivoRechazo() == null
									|| forma.getCboMotivoRechazo().equals("")) {
								registro.setIdMotivoRechazo(null);
							} else
								registro.setIdMotivoRechazo(new Long(forma
										.getCboMotivoRechazo()));

							registro.setObservaciones(forma
									.getDetObservaciones());

							if (registro.getIdContactado() != null
									&& registro.getIdEstatusSeguimiento() != null) {
								if (registro.getIdContactado() == 1
										&& registro.getIdEstatusSeguimiento() == 1) {
									registro.setIdStatusEfectivo(1L);
								} else
									registro.setIdStatusEfectivo(null);
							} else
								registro.setIdStatusEfectivo(null);

						} else {// Solo guarda el correo
							registro.setCorreoSeguimiento(forma
									.getDetEmailSeguimiento());
						}
						campaniasManejador.guardaDetalle(registro);

					}
				}

				forma.setMsg("Se guardaron los datos exitosamente");
				cargaCombos(forma);
				forma.setForward("DETALLE");
			}
			if (forma.getOp().equals("EnviarCorreo")) {

				Object datos[] = enviaCorreo(forma.getUrlPoliza(), forma
						.getDetEmailSeguimiento(), forma.getIdOper());
				Boolean respuesta = (Boolean) datos[0];

				if (respuesta == true) {// pudo enviar el correo
					// actualiza a enviado
					guardaEstatusEnvio(forma.getIdPoliza(), "S");
					forma.setMsg((String) datos[1]);
					forma.setEnviado("S");
				} else {
					// forma.setMsg("Ocurrio un error al enviar notificacion por correo");
					forma.setMsg((String) datos[1]);
					guardaEstatusEnvio(forma.getIdPoliza(), "N");
				}

				cargaCombos(forma);
				forma.setForward("DETALLE");

			}
		}
	}
	private void guardaEstatusEnvio(String idPoliza, String estatusEnvio){
		try {
			FmatfTSeguimientoRenSeg registro = campaniasManejador.consultaDetalle(idPoliza);
			if(registro!=null){
				if(registro.getIdPolizaSeguros()!=0L){
					registro.setStatusEnvioCorreo(estatusEnvio);
					campaniasManejador.guardaDetalle(registro);	
				}	
			}
		} catch (FinanMadridException e) {
			log.error("No se pudo actualizar el estatus de envio de la poliza con id: " +idPoliza );
			e.printStackTrace();
		}
	}
	
	

	@SuppressWarnings({"unchecked" })
	private List<FmatfTBitComisionInteres> obtenerComisionInteres(Long idOper){
		try {
			Operaciones operaciones = 
				(Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
				(VwProsVehiculoCotizacion)  siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
			Cotizaciones cotizaciones = 
				(Cotizaciones)  siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			CatTarifas catTarifas = 
				(CatTarifas)  siafaManejador.findUniqueByProperties(CatTarifas.class, "cveTarifa = ? ", cotizaciones.getCondicionesTarifa().getCatTarifas().getCveTarifa());
			FmatfTRelCarenciaTarifa fmatfTRelCarenciaTarifa = 
				(FmatfTRelCarenciaTarifa)  siafaManejador.findUniqueByProperties(FmatfTRelCarenciaTarifa.class, "id.catTarifas.cveTarifa = ? ", catTarifas.getCveTarifa());
			if(fmatfTRelCarenciaTarifa != null){
				List<FmatfTBitComisionInteres> fmatfTBitComisionInteresLista = (List<FmatfTBitComisionInteres>) siafaManejador.findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
				return fmatfTBitComisionInteresLista;
			}

			Long idContingencia =(Long) siafaManejador.getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+idOper);
			
			FmatfTContingenciaDetalle fmatfTContingenciaDetalle =
					(FmatfTContingenciaDetalle) siafaManejador.findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ? and id.idContingencia = ? ", idOper, idContingencia.shortValue());
			
//			FmatfTContingenciaDetalle fmatfTContingenciaDetalle = 
//				(FmatfTContingenciaDetalle) siafaManejador.findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ? ", idOper);

			if(fmatfTContingenciaDetalle!= null){
				List<FmatfTBitComisionInteres> fmatfTBitComisionInteresLista = (List<FmatfTBitComisionInteres>) siafaManejador.findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? order by recibo asc ",operaciones.getProspectoOperaciones().getIdProsOper());
				return fmatfTBitComisionInteresLista;
			}
			
			FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados)siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
	
			if(fmatFtRelReestructurados!=null){
				List<FmatfTBitComisionInteres> fmatfTBitComisionInteresLista = (List<FmatfTBitComisionInteres>) siafaManejador.findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? order by recibo asc ",operaciones.getProspectoOperaciones().getIdProsOper());
				return fmatfTBitComisionInteresLista;
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	
	@SuppressWarnings("unchecked")
	private List<FmatfTSaldoComisionInteres> obtenerComisionPagada(Long idOper){
		try {
			Operaciones operaciones = 
				(Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
				(VwProsVehiculoCotizacion)  siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
			Cotizaciones cotizaciones = 
				(Cotizaciones)  siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			CatTarifas catTarifas = 
				(CatTarifas)  siafaManejador.findUniqueByProperties(CatTarifas.class, "cveTarifa = ? ", cotizaciones.getCondicionesTarifa().getCatTarifas().getCveTarifa());
			FmatfTRelCarenciaTarifa fmatfTRelCarenciaTarifa = 
				(FmatfTRelCarenciaTarifa)  siafaManejador.findUniqueByProperties(FmatfTRelCarenciaTarifa.class, "id.catTarifas.cveTarifa = ? ", catTarifas.getCveTarifa());
			if(fmatfTRelCarenciaTarifa != null){
				List<FmatfTSaldoComisionInteres> fmatfTSaldoComisionInteresLista = (List<FmatfTSaldoComisionInteres>) 
				siafaManejador.findByProperties(FmatfTSaldoComisionInteres.class, 
						"prospectoOperaciones.idProsOper = ? order by recibo asc ",operaciones.getProspectoOperaciones().getIdProsOper());
				return fmatfTSaldoComisionInteresLista;
			}
			
			Long idContingencia =(Long) siafaManejador.getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+idOper);
						
			FmatfTContingenciaDetalle fmatfTContingenciaDetalle =
					(FmatfTContingenciaDetalle) siafaManejador.findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ? and id.idContingencia = ? ", idOper, idContingencia.shortValue());
			
			/*FmatfTContingenciaDetalle fmatfTContingenciaDetalle = 
				(FmatfTContingenciaDetalle) siafaManejador.findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ? ", idOper); */

			if(fmatfTContingenciaDetalle!= null){
				List<FmatfTSaldoComisionInteres> fmatfTSaldoComisionInteresLista = (List<FmatfTSaldoComisionInteres>)
				siafaManejador.findByProperties(FmatfTSaldoComisionInteres.class, 
						"prospectoOperaciones.idProsOper = ? order by recibo asc ",operaciones.getProspectoOperaciones().getIdProsOper());
				return fmatfTSaldoComisionInteresLista;
			}
			
			FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados)siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
			
			if(fmatFtRelReestructurados!=null){
				List<FmatfTSaldoComisionInteres> fmatfTSaldoComisionInteresLista = (List<FmatfTSaldoComisionInteres>)
				siafaManejador.findByProperties(FmatfTSaldoComisionInteres.class, 
						"prospectoOperaciones.idProsOper = ? order by recibo asc ",operaciones.getProspectoOperaciones().getIdProsOper());
				return fmatfTSaldoComisionInteresLista;
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	private Object[] enviaCorreo(String urlPoliza, String direccion, String idOper) {
		System.out.println("opening connection");
		URL url =null;
		DataHandler dhTAmortiza, dhPoliza, dhImg ;
		DataHandler arrDatos[];
		String names[];
		
		Object respuesta[]=new Object[2]; 
		TablaAmortizacionForm tablaAmortizacionForm ;
		
		tablaAmortizacionForm = new TablaAmortizacionForm();
		tablaAmortizacionForm.setIdOper(idOper);
		//ARREGLAR_PARAMETRO
		tablaAmortizacionManejador.cargarDatos(tablaAmortizacionForm,obtenerComisionInteres(new Long(idOper))
				,obtenerComisionPagada(new Long(idOper)));
		
		AmortizaRenSegurosPDF amortizaPDF = new AmortizaRenSegurosPDF();
		dhTAmortiza = amortizaPDF.generaRelacion(tablaAmortizacionForm);
		
		boolean guardoEstatus = false;
		SMTPSeguimiento smtp = new SMTPSeguimiento();
		//genera PDF de poliza
		if(urlPoliza.equals(" ")){//No recupero poliza del seguro
			arrDatos  = new DataHandler[1];
			names = new String [1];
			
			arrDatos[0] = dhTAmortiza;
			names[0] = "TablaAmortizacion.pdf";
			
			respuesta[0]= new Boolean(true);
			respuesta[1]= new String("");
		}else{
			arrDatos  = new DataHandler[2];
			names = new String [2];
			
			arrDatos[0] = dhTAmortiza;
			names[0] = "TablaAmortizacion.pdf";
			
			try {
				url = new URL(urlPoliza);
				dhPoliza = new DataHandler(url);
				System.out.println("File downloaded");
				
				names[1] = "PolizaSeguro.pdf";
				arrDatos[1] = dhPoliza;
				
				BufferedReader in = new BufferedReader(new InputStreamReader(url.openStream()));
//				guardoEstatus=true;
				respuesta[0]= new Boolean(true);
				respuesta[1] = new String("");
			}catch(FileNotFoundException ex){
				respuesta[0]= new Boolean(false);
				respuesta[1] = new String("Error al adjuntar poliza");
				ex.printStackTrace();
			}catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				respuesta[0]= new Boolean(false);
				respuesta[1] = new String("Error al adjuntar attachment");
			}
		}
		//Envio de correo
		guardoEstatus = (Boolean)respuesta[0];  
		if (guardoEstatus  ==true){//adjuntos ok
			try {
				guardoEstatus= smtp.send("Renovacion Seguro Finanmadrid", direccion , null, null, null,true, names, arrDatos);
				respuesta[0] =guardoEstatus;
				if(guardoEstatus){
					respuesta[1] = (String)"Correo enviado exitosamente";
				}else{
					respuesta[1] = (String)"Error al enviar correo.";
				}
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				respuesta[0]=(Boolean)false;
				respuesta[1] = (String)"Error al enviar correo.";
			}	
		}
		return respuesta;
	}
	private void cargaCombos(ConsultaCampaniasSegurosForm forma) throws FinanMadridException{
		List<ClaveDescripcion> ListaContactado = new ArrayList<ClaveDescripcion>();
		ListaContactado.add(new ClaveDescripcion("---- Selecccionar ----"));
		ListaContactado.addAll(campaniasManejador.consultarCatalogoContactado());
		forma.setLstContactado(ListaContactado);		
		try {
				if(forma.getCboContactado()== null ||forma.getCboContactado().equals("")){
					List<ClaveDescripcion> nombreValorList = new ArrayList<ClaveDescripcion>();
					nombreValorList.add(new ClaveDescripcion("---- Selecccionar ----"));
					forma.setLstTipoContacto(nombreValorList);
					

				}else{//llena lista para tipo de contacto con valor de combo contactado
					List<ClaveDescripcion> nombreValorList2 = new ArrayList<ClaveDescripcion>();
					nombreValorList2.add(new ClaveDescripcion("---- Selecccionar ----"));
					nombreValorList2.addAll(campaniasManejador.consultarCatalogoTipoContacto(new Long(forma.getCboContactado())));
					forma.setLstTipoContacto(nombreValorList2);
				}
			
			List<ClaveDescripcion> ListaEstatus= new ArrayList<ClaveDescripcion>();
			ListaEstatus.add(new ClaveDescripcion(0L, "---- Selecccionar ----"));
			ListaEstatus.addAll(campaniasManejador.consultarCatalogoEstatus());
			forma.setLstEstatusSeguimiento(ListaEstatus);
				if(forma.getCboEstatusSeguimiento()== null ||forma.getCboEstatusSeguimiento().equals("")){
					List<ClaveDescripcion> nombreValorList2 = new ArrayList<ClaveDescripcion>();
					nombreValorList2.add(new ClaveDescripcion("---- Selecccionar ----"));
					forma.setLstMotivoRechazo(nombreValorList2);
					

				}else{					
					List<ClaveDescripcion> nombreValorList3 = new ArrayList<ClaveDescripcion>();
					nombreValorList3.add(new ClaveDescripcion(0L, "---- Selecccionar ----"));
					nombreValorList3.addAll(campaniasManejador.consultarCatalogoMotivos(new Long(forma.getCboEstatusSeguimiento())));
					forma.setLstMotivoRechazo(nombreValorList3);
				}
						
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general"," Al consultar catalogos");
		}
		
	}
	
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}

	public void setCampaniasManejador(CampaniasService campaniasManejador) {
		this.campaniasManejador = campaniasManejador;
	}
	
}
