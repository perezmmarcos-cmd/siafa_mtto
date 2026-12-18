package finanmadrid.actions.procesos.cobros;

import hildebrando.framework.logging.Logger;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionErrors;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.dominio.cobros.GeneraDomisService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.procesos.cobros.GeneraDomiciliadoForm;

public class GeneraDomiciliadoAction extends SiafaBaseAction {
	
	private GeneraDomisService generaDomiciliadoManejador; 

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		GeneraDomiciliadoForm forma = (GeneraDomiciliadoForm) baseForm;
		forma.setMuestraGenerar("S");
	}

	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		String forward = "NOSES";

		GeneraDomiciliadoForm forma = (GeneraDomiciliadoForm) baseForm;

		try {

			if (session.getAttribute("ctUsr") == null) {
				System.out.println("Enviar error de usuario");
			}
			forward = "EXITO";

			if (forma.getOp() != null) {
				Logger.log(Logger.INFO, GeneraDomiciliadoAction.class.getName()
						+ " user: " + forma.getUsr() + " op " + forma.getOp());
				if (forma.getOp().equals("Limpiar")) {
					generaDomiciliadoManejador.limpiar(forma);
				} else if (forma.getOp().equals("Consultar")) {
					Logger.log(Logger.INFO,
							GeneraDomiciliadoAction.class.getName()
									+ "-- BEGIN Consultar Domiciliados --");
					RegistroTiempos tiempo = new RegistroTiempos(
							"PROCESOS_GENERACION_DOMICILIADO", "GUARDAR");
					tiempo.start();

					generaDomiciliadoManejador.consultar(forma);
					if (forma.getLstBancosDomicilia().size() != 0) {
						List<NombreValor> lista = forma.getLstBancosDomicilia();
						for (NombreValor dato : lista) {
							if ("CIBANCO INGRESOS".equals(dato.getNombre())) {
								forma.setCboBancosDomicilia(dato.getValor());
							}
						}
					}

					tiempo.detener();
					tiempo.imprimir();
					;

				} else if (forma.getOp().equals("Generar")) {
					Logger.log(Logger.INFO, GeneraDomiciliadoAction.class.getName() + "-- BEGIN Generar Domiciliados Banco: " + forma.getCboBancosDomicilia());
					RegistroTiempos tiempo = new RegistroTiempos( "PROCESOS_GENERACION_DOMICILIADO", "CONSULTAR");
					tiempo.start();
					generaDomiciliadoManejador.consultar(forma);

					if (forma.getCboBancosDomicilia() != null
							&& !forma.getCboBancosDomicilia().equals("")) {
						if (forma.getCboBancosDomicilia().equals("45")) // Scotiabank
							generaDomiciliadoManejador.generaArchivoBanco(forma);
						else if (forma.getCboBancosDomicilia().equals("2")) // Banamex
							generaDomiciliadoManejador.generaArchivo2(forma);// generaArchivo(bean);
						else if(forma.getCboBancosDomicilia().equals("76")) {//CECOBAN
							generaDomiciliadoManejador.generaArchivoCECOBAN(forma);
						}
						Logger.log(Logger.INFO,getClass().getName() +"-Genero archivo dom:" + forma.getArchivo());
					} else {
						forma.setMsg("Falta seleccionar formato de banco");
						System.out.println("");
					}
					tiempo.detener();
					tiempo.imprimir();
				} else if (forma.getOp().equals("ConsGenera")) {
					Logger.log(Logger.INFO,GeneraDomiciliadoAction.class.getName() + "-- BEGIN Generar Domiciliados Banco: " + forma.getCboBancosDomicilia());
					RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_GENERACION_DOMICILIADO", "CONSGENERA");
					tiempo.start();
					generaDomiciliadoManejador.consultar(forma);

					if (forma.getCboBancosDomicilia() != null
							&& !forma.getCboBancosDomicilia().equals("")) {
						if (forma.getCboBancosDomicilia().equals("45")) { // Scotiabank
							generaDomiciliadoManejador.generaArchivoBanco(forma);
						}
						else if (forma.getCboBancosDomicilia().equals("2")) { // Banamex
							generaDomiciliadoManejador.generaArchivo2(forma);// generaArchivo(bean);
						}
						else if(forma.getCboBancosDomicilia().equals("76")) {//CECOBAN
							generaDomiciliadoManejador.generaArchivoCECOBAN(forma);
						}
						Logger.log(Logger.INFO,getClass().getName()+"-Genero archivo:" + forma.getArchivo());
					} else {
						forma.setMsg("Falta seleccionar formato de banco");
						System.out.println("");
					}
					tiempo.detener();
					tiempo.imprimir();
				}
			} else {
				generaDomiciliadoManejador.cargar(forma);
				if (forma.getCboBancosDomicilia() == null
						&& !"".equals(forma.getCboBancosDomicilia())) {
					if (forma.getLstBancosDomicilia().size() != 0) {
						List<NombreValor> lista = forma.getLstBancosDomicilia();
						for (NombreValor dato : lista) {
							if ("BANAMEX".equals(dato.getNombre())) {
								forma.setCboBancosDomicilia(dato.getValor());
							}
						}
					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			ActionErrors errores = (ActionErrors) generaDomiciliadoManejador
					.getCatalogaError().getErrores();
			SiafaHandlerException.handler(e, errores);
		}

		forma.setForward(forward);
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
//		}
	}

	public void setGeneraDomiciliadoManejador(
			GeneraDomisService generaDomiciliadoManejador) {
		this.generaDomiciliadoManejador = generaDomiciliadoManejador;
	}

}