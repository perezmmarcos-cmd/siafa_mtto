package finanmadrid.actions.comision;

import hildebrando.framework.logging.Logger;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.comision.ComisionBean;
import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.apertura.cotizador.CotizacionesService;
import finanmadrid.dominio.comisionistas.ComisionistasService;
import finanmadrid.dominio.solicitud.DatosUnidadService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.comision.ComisionForm;
import finanmadrid.persistencia.ext.dao.RelComisionistaOperacionesExtDAO;
import finanmadrid.persistencia.pojo.CatComisionistas;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.FmatfTCatTipoComisionista;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.PagoComisiones;
import finanmadrid.persistencia.pojo.RelComisionistaOperaciones;
import finanmadrid.persistencia.pojo.RelComisionistaOperacionesId;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwComisionActual;
import finanmadrid.persistencia.pojo.VwComisionPagado;
import finanmadrid.persistencia.pojo.catalogos.RechazadosHacienda;

/**
 * 
 * 
 * @author jbalderas
 * @author amarroqu
 *
 */
public class ComisionAction extends SiafaBaseAction {

	private RelComisionistaOperacionesExtDAO relCmtaOpDAO = new RelComisionistaOperacionesExtDAO();		
	private ComisionistasService comisionistasManejador;
	private DatosUnidadService datosUnidadManejador;
	private CotizacionesService cotizacionesManejador;

	@Override
	protected void preOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}

	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		ComisionForm forma = (ComisionForm) form;
		boolean respuestaAsignacionComisionista= false;
		if (forma.getOp() != null) {
			Logger.log(Logger.INFO, getClass().getName() + " user: " + forma.getUsr() + " op: " + forma.getOp());
			if (forma.getOp().equals("consultarCom")) {
				forma.setLsComisionistas(comisionistasManejador.consultarComisionistas(forma.getTxtNombreCmta(), forma.getTxtPaternoCmta(), forma.getTxtMaternoCmta(), forma.getTxtRfcCmta()));
			} else if (forma.getOp().equals("limpiarCom")) {
				limpiarCmta(forma, true);
			} else if (forma.getOp().equals("asignar")) {
				respuestaAsignacionComisionista =comisionistasManejador.guardarRelacionComisionistaOperacion(Long.valueOf(forma.getIdOper()), Long.valueOf(forma.getIdComisionista()));
				limpiarCmta(forma, true);
			} else if (forma.getOp().equals("eliminarCmta")) {
				comisionistasManejador.eliminarRelacionComisionistaOperacion(Long.valueOf(forma.getIdOper()), Long.valueOf(forma.getIdComisionista()));
				limpiarCmta(forma, true);
			} else if (forma.getOp().equals("asignarComision")) {
				
				if(forma.getIdComisionista() != null){
					if(!"".equals(forma.getIdComisionista())){
						CatComisionistas catComis = (CatComisionistas) siafaManejador.findUniqueByProperties(CatComisionistas.class, "idComisionista = ? ", new Long(forma.getIdComisionista()));
						if(catComis!= null){
							if(catComis.getComRfc()!= null){
								RechazadosHacienda noAutorizado = (RechazadosHacienda) siafaManejador.findUniqueByProperties(RechazadosHacienda.class, "rfc = ? and catStatusUsuario.cveStatusUsuario = ? ", catComis.getComRfc().trim(),1L);
									if (noAutorizado != null) {
										throw new ValidationException("error.validacion","El comisionista con RFC "+catComis.getComRfc()+" se encuentra en la lista de NO AUTORIZADOS por la Secretaría de Hacienda.");
									}				
							}
						}							
					}
				}
				
				Double comision = Double.valueOf(Parser.strQuitaComas(forma.getComisionBean(Integer.valueOf(forma.getIdLst())).getAsignada()));
			comisionistasManejador.guardarComisionAsignada(Long.valueOf(forma.getIdOper()), Long.valueOf(forma.getIdComisionista()), comision);
				
				limpiarCmta(forma, true);
			} else if (forma.getOp().equals("pagarComision")) {
				
				if(forma.getIdComisionista() != null){
					if(!"".equals(forma.getIdComisionista())){
						CatComisionistas catComis = (CatComisionistas) siafaManejador.findUniqueByProperties(CatComisionistas.class, "idComisionista = ? ", new Long(forma.getIdComisionista()));
						if(catComis!= null){
							if(catComis.getComRfc()!= null){
								RechazadosHacienda noAutorizado = (RechazadosHacienda) siafaManejador.findUniqueByProperties(RechazadosHacienda.class, "rfc = ? and catStatusUsuario.cveStatusUsuario = ? ", catComis.getComRfc().trim(),1L);
									if (noAutorizado != null) {
										throw new ValidationException("error.validacion","El comisionista con RFC "+catComis.getComRfc()+" se encuentra en la lista de NO AUTORIZADOS por la Secretaría de Hacienda.");
									}				
							}
						}							
					}
				}
				Double pago = Double.valueOf(Parser.strQuitaComas(forma.getComisionBean(Integer.valueOf(forma.getIdLst())).getPagar()));
				comisionistasManejador.guardarPagoComision(Long.valueOf(forma.getIdOper()), Long.valueOf(forma.getIdComisionista()), pago);
				System.out.print("PAGAR--> " + forma.getOrderList().get(Integer.valueOf(forma.getIdLst())).getPagar());
				limpiarCmta(forma, true);
			} else if (forma.getOp().equals("muestraCmta")) {
				limpiarCmta(forma, true);
			} else if (forma.getOp().equals("muestraPagos")) {
				if(Str.esVacio(forma.getIdComisionista())){
					forma.setLstConsultaPago(comisionistasManejador.consultarPagosComisionista(Long.valueOf(forma.getIdOper())));
				}else{	
					forma.setLstConsultaPago(comisionistasManejador.consultarPagosComisionista(Long.valueOf(forma.getIdOper()), Long.valueOf(forma.getIdComisionista())));
				}
			} else if (forma.getOp().equals("CancelarPago")) {
				comisionistasManejador.eliminarPago(Long.valueOf(forma.getIdPagoCom()));
				
			}
		}
		cargaDatos(forma);
		if(respuestaAsignacionComisionista) {
			throw new ValidationException("error.validacion","El comisionista ya esta asignado");
		}
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}

	@SuppressWarnings("unchecked")
	public void cargaDatos(ComisionForm forma) throws FinanMadridException{
		try {
			Double totalComision = 0.0;
			Long idOper = Parser.mkLong(forma.getIdOper());
			Operaciones operacion = (Operaciones) siafaManejador.findById(idOper, Operaciones.class);
			forma.setTxtContrato(operacion.getNumeroContrato());
			VwClientesProspecto cliente = (VwClientesProspecto) siafaManejador.findById(operacion.getProspectoOperaciones().getIdProsOper(), VwClientesProspecto.class);				
			forma.setTxtNombre(Decora.getFullName(cliente));
			
			VwComisionActual vwComisionActual = (VwComisionActual) siafaManejador.findById(idOper, VwComisionActual.class);
			if (vwComisionActual != null){
				forma.setTxtComisionAct(Parser.toFmtMoneda(vwComisionActual.getComisionActual()));
			}
						
			forma.setTxtComisionIni(Parser.toFmtMoneda(operacion.getComisionCedida()));
			
			VwComisionPagado vwComisionPagado = (VwComisionPagado) siafaManejador.findById(idOper, VwComisionPagado.class);
			if (vwComisionPagado != null){
				forma.setTxtComisionPagada(Parser.toFmtMoneda(vwComisionPagado.getImportePagado()));	
			}
			
			Double importePago = 0.0;;
			List<PagoComisiones> pagoComisioneslist = (List<PagoComisiones>) siafaManejador.findByProperties(PagoComisiones.class, "relComisionistaOperaciones.id.operaciones.idOper = ? and relComisionistaOperaciones.id.catComisionistas.fmatfTCatTipoComisionista.idTipoComisionista in (1,3,4) and aux = 1 ", idOper);
			if(!pagoComisioneslist.isEmpty()){
				for (PagoComisiones element : pagoComisioneslist) {
					importePago = importePago + element.getImportePago();
				}
			}
			forma.setPagadaComision(importePago);	
			
//			VwComisionPagadoComisionista comisionistaPagado = (VwComisionPagadoComisionista) siafaManejador.findById(idOper, VwComisionPagadoComisionista.class);
//			if (comisionistaPagado != null){
//				forma.setPagadaComision(comisionistaPagado.getImportePagado());	
//			}
			
			forma.setFinanciamientos(datosUnidadManejador.consultaFinanciamientos(operacion.getProspectoOperaciones().getIdProsOper()));
			forma.setTotalFinanciado(datosUnidadManejador.totalFinanciado(operacion.getProspectoOperaciones().getIdProsOper()));
			
			if(forma.getFinanciamientos() != null && forma.getFinanciamientos().size() > 0){
				Date cambioCalculoComision = Parser.mkDate("24/10/2019"); //Saul solicito validacion por fecha
				if(operacion.getFechaActivacion().compareTo(cambioCalculoComision)>0 )
				{
					for (ResidenciaMovtosCotizacion movtosCotiz : forma.getFinanciamientos()) {
						if(movtosCotiz.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getIdAccesorioFinanciado().equals(1L) || //auto
						   movtosCotiz.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getIdAccesorioFinanciado().equals(7L)){	//Accesorios
							totalComision += movtosCotiz.getMonto();
						}
						
					}
				}else{
					for (ResidenciaMovtosCotizacion movtosCotiz : forma.getFinanciamientos()) {
						if(movtosCotiz.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getIdAccesorioFinanciado().equals(1L) || //auto
						   movtosCotiz.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getIdAccesorioFinanciado().equals(5L) || //localiza
						   movtosCotiz.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getIdAccesorioFinanciado().equals(6L) || //Garant
						   movtosCotiz.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getIdAccesorioFinanciado().equals(7L)){	//Accesorios
							totalComision += movtosCotiz.getMonto();
						}
						
					}
				}
				forma.setTotalComision(totalComision);
			}
			
			Cotizaciones cotizacion = cotizacionesManejador.consultaCotizacion(operacion.getProspectoOperaciones().getIdProsOper());
			forma.setTxtTarifa(cotizacion.getCondicionesTarifa().getCatTarifas().getNombre());
			forma.setTasa(cotizacion.getCondicionesTarifa().getTasaBase());
			forma.setValorTarifa(cotizacion.getCondicionesTarifa().getComisionPrescriptor());
			forma.setFinalComision(Parser.redondear((cotizacion.getCondicionesTarifa().getComisionPrescriptor()/100)*totalComision));
			
			consultaRelCmtas(Long.valueOf(forma.getIdOper()),forma);
			
			
			
			forma.setLstHoraIni(SiafaConstantes.llenaHoraMinutos(24));
			forma.setLstHoraFin(SiafaConstantes.llenaHoraMinutos(24));
			forma.setLstMinIni(SiafaConstantes.llenaHoraMinutos(60));
			forma.setLstMinFin(SiafaConstantes.llenaHoraMinutos(60));
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("msg.error.arg","Al cargar los datos de la pantalla");
		}
		
	}

	public void limpiarCmta(ComisionForm forma, boolean full) {
		forma.setTxtNombreCmta("");
		forma.setTxtPaternoCmta("");
		forma.setTxtMaternoCmta("");
		forma.setTxtRfcCmta("");
		forma.setIdComisionista("");
		forma.setIdPagoCom("");
		if (full)
			forma.setLsComisionistas(null);
	}

	public void consultaRelCmtas(long idOper, ComisionForm forma)  throws FinanMadridException {
		
		forma.setOrderList(new ArrayList<ComisionBean>());
		List<RelComisionistaOperaciones> lstRelCmtas = relCmtaOpDAO.find(llenaFindRelCmtaOp(idOper));
		int i = 0;
		for (RelComisionistaOperaciones lstRelCmta : lstRelCmtas) {
			ComisionBean comisionBean = vaciaDatosConsulta(lstRelCmta, forma);
			comisionBean.setRegistroPar(i % 2 == 0 ? "2" : "1");
			forma.getOrderList().add(comisionBean);
			i++;
		}
	}
	
	private ComisionBean vaciaDatosConsulta(RelComisionistaOperaciones lstRelCmta, ComisionForm forma)  throws FinanMadridException {
		
		try {
			ComisionBean comisionBean = new ComisionBean();
			comisionBean.setNombreCmta(Decora.getFullName(lstRelCmta.getId().getCatComisionistas()));
			Double impAsignado = comisionistasManejador.consultarComisionAsignada(lstRelCmta.getId().getOperaciones().getIdOper(), lstRelCmta.getId().getCatComisionistas().getIdComisionista());
			comisionBean.setAsignada(Parser.toMoneda(impAsignado));
			comisionBean.setFechaAsignacion(Parser.shDate(lstRelCmta.getFechaAsignacion()));		
			Double impPagado = comisionistasManejador.consultarComisionPagada(lstRelCmta.getId().getOperaciones().getIdOper(), lstRelCmta.getId().getCatComisionistas().getIdComisionista());
			comisionBean.setPagada(Parser.toMoneda(impPagado));
			comisionBean.setPendiente(Parser.toMoneda(Parser.redondear(impAsignado - impPagado, 2)));
			comisionBean.setPagar(Parser.toMoneda(0D));
			comisionBean.setIdComisionista(lstRelCmta.getId().getCatComisionistas().getIdComisionista().toString());
			comisionBean.setFormaPago("Transferencia");
			
			String dato= comisionistasManejador.consultarTipoComisionista(lstRelCmta.getFechaAsignacion(),lstRelCmta.getId().getCatComisionistas().getIdComisionista()) ;
			if("".equals(dato)) {
				comisionBean.setTipoCmta(lstRelCmta.getId().getCatComisionistas().getFmatfTCatTipoComisionista().getDescripcion());	
			}else {
				comisionBean.setTipoCmta(dato);
			}
			return comisionBean;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("msg.error.arg","Al cargar los datos de la pantalla");
		}
	}
	
	private RelComisionistaOperaciones llenaFindRelCmtaOp(final Long idOper) {
		RelComisionistaOperaciones relCmtaOp = new RelComisionistaOperaciones();
		if (idOper != null) {
			relCmtaOp.setId(new RelComisionistaOperacionesId());
			relCmtaOp.getId().setOperaciones(new Operaciones(idOper));
			relCmtaOp.setActivo(SiafaConstantes.ACTIVO);
		} 
		return relCmtaOp;
	}
	
	public void setDatosUnidadManejador(DatosUnidadService datosUnidadManejador) {
		this.datosUnidadManejador = datosUnidadManejador;
	}

	public void setCotizacionesManejador(CotizacionesService cotizacionesManejador) {
		this.cotizacionesManejador = cotizacionesManejador;
	}

	public void setComisionistasManejador(ComisionistasService comisionistasManejador) {
		this.comisionistasManejador = comisionistasManejador;
	}
	
}
