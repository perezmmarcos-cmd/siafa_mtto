package finanmadrid.actions.apertura.cotizador;

import hildebrando.framework.logging.Logger;
import hildebrando.framework.util.mail.SMTPTempCuentaTercero;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.Action;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessages;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.constantes.SiafaConstantes.DigitoVerificadorNumeracion;
import finanmadrid.dominio.apertura.AperturaBaseManejador;
import finanmadrid.dominio.apertura.cotizador.CotizadorManejador;
import finanmadrid.dominio.operaciones.CalculoDigitoVerificadorManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.apertura.cotizador.CotizadorForm;
import finanmadrid.persistencia.ext.dao.CotizacionesExtDAO;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.VwClientesProspecto;

public class ActualizaCotizadorAction extends Action {
	private CatalogosManejador catManejador = new CatalogosManejador();
	private CotizadorManejador manejador = new CotizadorManejador();
	private AperturaBaseManejador aperturaBaseManejador = new AperturaBaseManejador();

	public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		HttpSession session = request.getSession();
		String forward = "NOSES";
		CotizadorForm forma = (CotizadorForm) form;
		forma.setUser((CatUsuarios) session.getAttribute("ctUsr"));
		if (forma.getUser() == null)
			return mapping.findForward(forward);

		forward = "EXITO";
		Long idOper =null;
		CotizacionesExtDAO cotizacionesExtDAO = new CotizacionesExtDAO();
		List<Operaciones> listaOperacion= (List<Operaciones>)cotizacionesExtDAO.findByIdOperaciones(new Long(forma.getIdProsOper()));
		if(!listaOperacion.isEmpty()){
			for (Operaciones element : listaOperacion) {
				idOper = element.getIdOper();
			}
		}
		
		List<FmatFtRelReestructurados> listaRees = (List<FmatFtRelReestructurados>)cotizacionesExtDAO.findByIdReestructuraViejoIdProsOper(idOper);
		if(!listaRees.isEmpty()){
			for (FmatFtRelReestructurados element : listaRees) {
				forma.setIdProsOper(element.getProspectoOperaciones().getIdProsOper().toString());
				
			}
		
		}

		
		
		
		
		manejador.getCatError().setErrores(new ActionErrors());
		manejador.getCatMensaje().setMensajes(new ActionMessages());
		catManejador.getCatError().setErrores(manejador.getCatError().getErrores());
		catManejador.getCatMensaje().setMensajes(manejador.getCatMensaje().getMensajes());
		aperturaBaseManejador.getCatError().setErrores(manejador.getCatError().getErrores());
		aperturaBaseManejador.getCatMensaje().setMensajes(manejador.getCatMensaje().getMensajes());
		aperturaBaseManejador.setContext(forma);
		manejador.setContext(forma);

		VwClientesProspecto vcp = new VwClientesProspecto();
		Operaciones op = new Operaciones();
		op = manejador.buscarOper(Long.valueOf(forma.getIdProsOper()));
		forma.setBandera("");
		
		try {
			RegistroTiempos tiempo = new RegistroTiempos("DETALLE_FORMA_PAGO","CONSULTAR");
			tiempo.start();
			if (forma.getOp() != null) {
				Logger.log(Logger.INFO, getClass().getName() + " user: " + forma.getUsr() + " op: " + forma.getOp());
				if (forma.getOp().equals(Mensajes.messages.getMessage("Accion.preBan"))) {
					manejador.prexBank(forma);
					vcp = manejador.obtenerNombreCliente(forma.getIdProsOper());
					if(vcp != null){
						forma.setTxtNombreCuenta(vcp.getNombreCompletoN());
					}
				}
				if (forma.getOp().equals(Mensajes.messages.getMessage("Accion.actualiza"))) {
					
					
					
					Long digitoVerificador = 0L;
					if(!"".equals(forma.getTipoCuenta())){
						if(forma.getTipoCuenta() != null){
							
							if(DigitoVerificadorNumeracion.TARJETA_DEBITO.getId().equals(new Long(forma.getTipoCuenta()))){
								digitoVerificador = CalculoDigitoVerificadorManejador.consultarCalculoDigitoVerificador(
										DigitoVerificadorNumeracion.TARJETA_DEBITO,
										new Long(forma.getTxtCuenta1()),
										new Long(forma.getTxtCuenta2()),
										new Long(forma.getTxtCuenta3()),
										new Long(forma.getTxtCuenta4()),
										new Long(forma.getTxtCuenta5()),
										new Long(forma.getTxtCuenta6()),
										new Long(forma.getTxtCuenta7()),
										new Long(forma.getTxtCuenta8()),
										new Long(forma.getTxtCuenta9()),
										new Long(forma.getTxtCuenta10()),
										new Long(forma.getTxtCuenta11()),
										new Long(forma.getTxtCuenta12()),
										new Long(forma.getTxtCuenta13()),
										new Long(forma.getTxtCuenta14()),
										new Long(forma.getTxtCuenta15()),
										null,
										null
									);
								
								if(!digitoVerificador.equals(new Long(forma.getTxtCuenta16()))){
										throw new ValidationException("error.validacion","La cuenta no tiene el digito verificador correcto. El correcto es: "+digitoVerificador);
								}
								
								
							}else if(DigitoVerificadorNumeracion.CLABE_INTERBANCARIA.getId().equals(new Long(forma.getTipoCuenta()))){
								digitoVerificador = CalculoDigitoVerificadorManejador.consultarCalculoDigitoVerificador(
										DigitoVerificadorNumeracion.CLABE_INTERBANCARIA,
										new Long(forma.getTxtCuenta1()),
										new Long(forma.getTxtCuenta2()),
										new Long(forma.getTxtCuenta3()),
										new Long(forma.getTxtCuenta4()),
										new Long(forma.getTxtCuenta5()),
										new Long(forma.getTxtCuenta6()),
										new Long(forma.getTxtCuenta7()),
										new Long(forma.getTxtCuenta8()),
										new Long(forma.getTxtCuenta9()),
										new Long(forma.getTxtCuenta10()),
										new Long(forma.getTxtCuenta11()),
										new Long(forma.getTxtCuenta12()),
										new Long(forma.getTxtCuenta13()),
										new Long(forma.getTxtCuenta14()),
										new Long(forma.getTxtCuenta15()),
										new Long(forma.getTxtCuenta16()),
										new Long(forma.getTxtCuenta17())
									);
								
								if(!digitoVerificador.equals(new Long(forma.getTxtCuenta18()))){
									throw new ValidationException("error.validacion","La cuenta no tiene el digito verificador correcto.");
								}
								
							}
						
						}
					}
					
					
					
					
					
					
					
					
					
					
					vcp = manejador.obtenerNombreCliente(forma.getIdProsOper());
					if(vcp != null){
						if(vcp.getNombreCompletoN().equals(forma.getTxtNombreCuenta())){
							manejador.setDomiciliacion(forma);
							manejador.setFacturacion(forma);						
						}else{
							if(manejador.buscarTercero(forma)){
								//Ya existe
								forma.setBandera("No se pueden actualizar los datos hasta que autorice PLD.");
							}else{
								if(forma.getDomiciliado().equals("S")){
									manejador.guardarTercero(forma);
									
//									ProspectoOperaciones po = (ProspectoOperaciones) manejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", Parser.mkLong(forma.getIdProsOper().toString()));
//									DatosPerNiveles dpn = (DatosPerNiveles) manejador.findUniqueByProperties(DatosPerNiveles.class, "idDatosPerNivel = ?", po.getDatosPerNiveles().getIdDatosPerNivel());
//									
//									RelUsuarioNivel relUsuarioNivel = (RelUsuarioNivel) manejador.findUniqueByProperties(RelUsuarioNivel.class, "catUsuarios.idUsuario = ?", forma.getUser().getIdUsuario());
//									DatosPerNiveles dpn2 = (DatosPerNiveles) manejador.findUniqueByProperties(DatosPerNiveles.class, "idDatosPerNivel = ?", relUsuarioNivel.getDatosPerNiveles().getIdDatosPerNivel());
									
									enviarCorreo(op.getNumeroContrato(), forma.getTxtNombreCuenta(), forma.getTxtRfc());
									forma.setBandera("Datos del cliente enviados a PLD para su revisión.");
								}else{
									manejador.setDomiciliacion(forma);
									manejador.setFacturacion(forma);
								}

							}

							//System.out.println("Enviar a PLD para revisar y enviar correo electrónico");
						}
					}
				}
			} else {
				manejador.mkBeanBank(forma);
				manejador.mkBeanFactura(forma);
			}
			forma.setListaTipoCta(catManejador.mkTpCta());
			forma.setListaBanco(catManejador.lstBancosbyPropertyNotIn("idBanco", catManejador.obtenIdsBancos()));	
			tiempo.detener();
			tiempo.imprimir();
			
		} catch (Exception e) {
			SiafaHandlerException.handler(e, (ActionErrors) manejador.getCatError().getErrores());
		}
		
		forma.setOp("");

		if (!((ActionMessages) manejador.getCatMensaje().getMensajes()).isEmpty()) {
			saveMessages(request, ((ActionMessages) manejador.getCatMensaje().getMensajes()));
		}
		if (!((ActionErrors) manejador.getCatalogaError().getErrores()).isEmpty()) {
			saveErrors(request, ((ActionErrors) manejador.getCatalogaError().getErrores()));
			forward = "FALLA";
		}
		return mapping.findForward(forward);
	}
	
	/**
	 * Envía un correo electrónico a PLD indicando que tiene 
	 * una solicitud que atender. 
	 * PASO: De Operativo Contabilidad a PLD
	 * @author MCHAVEZ
	 * @throws FinanMadridException
	 */
	private void enviarCorreo(String mkLong, String nombre, String rfc) throws FinanMadridException {
		SMTPTempCuentaTercero smtpan = new SMTPTempCuentaTercero();

		String direccion= "";
		
		String[] cc = {"liturbide@cibanco.com", "brecio@finanmadrid.com.mx", "ariverav@cibanco.com"};
		direccion= "marodriguez@cibanco.com";
		
		try {
			smtpan.send("Han solicitado cambio de la cuenta de pago del contrato "+ mkLong.toString(), direccion , null, cc, null, false, null, null, mkLong, nombre, rfc);
		} catch (Exception e) {
			e.printStackTrace();
		}
			
	}
	
}
	

