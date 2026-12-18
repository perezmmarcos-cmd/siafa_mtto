package finanmadrid.actions.procesos.cobros;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionErrors;
import org.fmm.logger.RegistroTiempos;
import org.hibernate.criterion.Order;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.dominio.procesos.cobros.PagosManualesManejador;
import finanmadrid.dominio.procesos.cobros.PagosManualesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.procesos.cobros.PagosManualesForm;
import finanmadrid.persistencia.pojo.FmatfTCatTipoPago;
import hildebrando.framework.logging.Logger;

public class PagosManualesAction extends SiafaBaseAction {
	private static Log log = LogFactory.getLog(PagosManualesAction.class);
	private PagosManualesService pagosManualesManejador;
	private ArchivosService archivosManejador;

	
	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) 
		throws ValidationException, FinanMadridException, Exception {
		log.info("PagosManualesAction...");
		ActionErrors errores = new ActionErrors();
		PagosManualesForm forma = (PagosManualesForm) form;		
		PagosManualesManejador pagos = new PagosManualesManejador();
		pagos.getCatalogaError().setErrores(errores);
			
			try {
				if (forma.getOp() != null){
					Logger.log(Logger.INFO, getClass().getName() + " usr: " + forma.getUsr() + " op: " + forma.getOp());
					if(forma.getOp().equals("Masiva")){
						pagosManualesManejador.cargarArchivoCobros(forma.getArchivoCobros().getFileName(), forma.getArchivoCobros().getInputStream(), forma.getUser().getIdUsuario(),forma);
						forma.setCboBancos("");
						forma.setTxtContrato("");
						forma.setTxtFechaPago("");
						forma.setTxtImporte("");
						forma.setCboAbono("");
					}
					else if (forma.getOp().equals("Registrar"))
					{
						pagos.validaGuarda(forma);
					} else if (forma.getOp().equals("Borrar")){
						if (forma.getHdmodif().equals(""))
						{
							//pagos.cargaCombos(forma);
							forma.setMsg("Seleccione el Registro a Borrar...");
						}else {
							pagos.borrarDatos(forma);
						}
					} else if (forma.getOp().equals("Limpiar")){
						pagos.limpiar(forma);
					}else if (forma.getOp().equals("Consultar")){
						RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_PAGOS_MANUALES","CONSULTAR");
						tiempo.start();
						pagos.consultar(forma);
						tiempo.detener();
						tiempo.imprimir();
					}else if (forma.getOp().equals("Cargar")){
						RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_PAGOS_MANUALES","GUARDAR");
						tiempo.start();
						pagos.cargarDatos(forma);
						tiempo.detener();
						tiempo.imprimir();
					}
				}else{
					pagos.cargar(forma);	
				}
				pagos.cargaCombos(forma);
				if (!errores.isEmpty()) 
				{
					saveErrors(request, errores);
					forma.setForward("FALLA");
				}
				
			}  catch (ValidationException e) {
				throw e;
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException("error.general", "cargarArchivoCobros");
			}finally{
				pagos.cargaCombos(forma);
			}
		
		
		request.setAttribute("lstDatos", forma.getOrderList());
		request.setAttribute("cargaCobrosList", archivosManejador.consultarCargaArchivos(Archivos.MASIVO_COBROS, null, null, null));
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		PagosManualesForm forma = (PagosManualesForm) baseForm;		

		forma.setListaTipoPago(catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatTipoPago.class, "idTipoPago", "descripcion", 
				Order.asc("idTipoPago"), true, "idTipoPago",0L,1L,2L,3L,4L,5L,6L,7L,8L,9L,10L,11L,12L,13L,14L));


	}

	public PagosManualesService getPagosManualesManejador() {
		return pagosManualesManejador;
	}

	public void setPagosManualesManejador(
			PagosManualesService pagosManualesManejador) {
		this.pagosManualesManejador = pagosManualesManejador;
	}

	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}
	
	
}
