package finanmadrid.actions.apertura.cotizador;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.fmm.logger.RegistroTiempos;
import org.hibernate.criterion.Order;

import finanmadrid.beans.apertura.cotizador.AccesorioFinanciableBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.contabilidad.ImpuestosService;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.apertura.cotizador.SimuladorService;
import finanmadrid.dominio.catalogos.tarifas.ConsultasTarifasService;
import finanmadrid.dominio.operaciones.AccesoriosFinanManejador;
import finanmadrid.dominio.operaciones.AccesoriosFinanService;
import finanmadrid.dominio.operacionesFinanmadrid.VehiculosService;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoBroker;
import finanmadrid.dominio.seguros.SegurosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.apertura.cotizador.SimuladorForm;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatIva;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatTiposRamo;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTCatCostoAintegral;
import finanmadrid.persistencia.servicios.CatalogosService;

/**
 * 
 * @author amarroqu - mantenimiento 05.05.2012
 * @author amarroqu - mantenimiento 28.29.2017 - tarifas
 * 
 *
 */
public class SimuladorAction extends Action {

	private SimuladorService simuladorManejador;
	private CatalogosService catalogosService;
	private VehiculosService vehiculosManejador;
	private AccesoriosFinanService accesoriosFinanManejador;
	private ConsultasTarifasService consultasTarifasManejador;
	private ImpuestosService impuestosManejador;
	private SegurosService segurosManejador;
	
	public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException,FinanMadridException {
		SimuladorForm forma = (SimuladorForm) form;
		forma.setForward(SiafaConstantes.EXITO);

		HttpSession session = request.getSession();
		forma.setUser((CatUsuarios) session.getAttribute("ctUsr"));
		forma.setRadBroker(TipoBroker.MURGUIA.getId().toString());
		forma.setTipoPersona("1");
		
		forma.setApagarAnualNivelado(segurosManejador.consultarApagarAnualNivelado());

		
		try {
			RegistroTiempos tiempo = new RegistroTiempos("COTIZADOR_EXTERNO","CONSULTAR");
			llenaCombos(forma);
			CatParametros aplicaFusionSeguroVida = (CatParametros) accesoriosFinanManejador.findUniqueByProperty("descripcion", "FUSION_VIDA_FUNERARIO", CatParametros.class);
			if (forma.getListAccFinan() == null) {
				//forma.setListAccFinan(simuladorManejador.mkAccFinan());
				forma.setListAccFinan(accesoriosFinanManejador.consultaAccFinan());// consulta y carga los accesorios en la forma
				
				for (AccesorioFinanciableBean acc : forma.getListAccFinan()) {
					if (AperturaConstantes.AccesoriosFinanciados.GARANTIA_ESTETICA.getIdAcc().intValue() == 
							acc.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().intValue()) {
						String montoGarantia = simuladorManejador.buscarCostoAccesorioXId(AperturaConstantes.AccesoriosFinanciados.GARANTIA_ESTETICA.getIdAcc().intValue());
						if(montoGarantia!=null){
							acc.setMonto(montoGarantia);
//								forma.getListAccFinan().get(9).setMonto(montoGarantia);
						}
					}
					if (AperturaConstantes.AccesoriosFinanciados.PLUS_KEY.getIdAcc().intValue() == 
							acc.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().intValue()) {
						//Plus key
						String monto = simuladorManejador.buscarCostoAccesorioXId(AperturaConstantes.AccesoriosFinanciados.PLUS_KEY.getIdAcc().intValue());
						if(monto!=null){
							acc.setMonto(monto);
//								forma.getListAccFinan().get(10).setMonto(monto);
						}
					}	
					if (AperturaConstantes.AccesoriosFinanciados.LLANTA_RIN.getIdAcc().intValue() == 
							acc.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().intValue()) {
						String montoLlanta = simuladorManejador.buscarCostoAccesorioXId(AperturaConstantes.AccesoriosFinanciados.LLANTA_RIN.getIdAcc().intValue());
						if(montoLlanta!=null){
							acc.setMonto(montoLlanta);
//								forma.getListAccFinan().get(12).setMonto(montoLlanta);
						}
					}
//					if (AperturaConstantes.AccesoriosFinanciados.FUNERARIOS.getIdAcc().intValue() == 
//							acc.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().intValue()) {
//						//funerario 
//						String montoFunerario = simuladorManejador.buscarCostoAccesorioXId(AperturaConstantes.AccesoriosFinanciados.FUNERARIOS.getIdAcc().intValue());
//						if(montoFunerario!=null){
//							acc.setMonto(montoFunerario);
////								forma.getListAccFinan().get(13).setMonto(montoFunerario);
//						}
//					}
					if (AperturaConstantes.AccesoriosFinanciados.CAR_COVER.getIdAcc().intValue() == 
							acc.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().intValue()) {
						String carCover = simuladorManejador.buscarCostoAccesorioXId(AperturaConstantes.AccesoriosFinanciados.CAR_COVER.getIdAcc().intValue());
						if(carCover!=null){
							acc.setMonto(carCover);
//								forma.getListAccFinan().get(14).setMonto(carCover);
						}
					}
				}
			}
			if (forma.getTipoPersona().equals("1")) {
				forma.setMontoSeguroVida(simuladorManejador.consultarMontoSeguroVida());
			}else {
				forma.setMontoSeguroVida("0.0");
			}
			
			if (forma.getOp() != null) {
				if (Mensajes.messages.getMessage("Accion.preBan").equals(forma.getOp())) {
					simuladorManejador.prexBank(forma);
				}
				else if (Mensajes.messages.getMessage("Accion.Engper").equals(forma.getOp()) && !"-1".equals(forma.getTarifas())) {
					simuladorManejador.calEngPer(forma);
				}
				else if (Mensajes.messages.getMessage("Accion.Engmon").equals(forma.getOp()) && !"-1".equals(forma.getTarifas())) {
					simuladorManejador.calEngMon(forma);
				}
				else if (Mensajes.messages.getMessage("Accion.tar").equals(forma.getOp())) {
					if (Parser.intStr(forma.getTarifas()) > 0)
						simuladorManejador.chgSetVaria(forma);
				}
				else if (Mensajes.messages.getMessage("Accion.rsExt").equals(forma.getOp())) {
					simuladorManejador.rsExtPay(forma);
				}
				simuladorManejador.setSimula(forma);
			}
			
			Long tipoPersona = Parser.mkLong(forma.getTipoPersona());
			List<CatIva> catalogoIVA = impuestosManejador.consultarCatalogoIVAActivo(new Date(),tipoPersona);
			List<ClaveDescripcion> listaIVA = new ArrayList<ClaveDescripcion>();
			for (CatIva catIva : catalogoIVA) {
				listaIVA.add(new ClaveDescripcion(catIva.getCveIva(), catIva.getValor().toString()));
			}
			
			forma.setListaIva(listaIVA);
			forma.setListaTarifas(consultasTarifasManejador.consultarTarifasCotizador(forma.getCboTipoVehiculo(), forma.getCboAnio(), Parser.mkLong(forma.getTipoPersona()), new CatUsuarios(forma.getUser().getIdUsuario())));

			if(forma.getMeses()==null)
				forma.setMontoBeneficiaMensual("$0.00");
			else{
				Long plazo = new Long(forma.getMeses()); 
				forma.setMontoBeneficiaMensual(consultaMontosBeneficia(plazo,forma.getListAccFinan()));
				if(forma.getModelo()!= null && !forma.getModelo().equals("") &&
						forma.getTarifas()!= null && !forma.getTarifas().equals("") &&
						forma.getTxtUsado()!=null && !forma.getTxtUsado().equals("")){
					String plazos[] = { "", "" };
					plazos = simuladorManejador.mkRange(new Long(forma.getModelo()), new Long(forma.getTarifas()), forma.getTxtUsado());
					forma.setIniPlazo(plazos[0]);
					forma.setFinPlazo(plazos[1]);
				}
			}
			
			forma.setUrlCotiza(vehiculosManejador.consultaURLImpresion());
			forma.setOp("");

			forma.setMontoSeguroVida(simuladorManejador.consultarMontoSeguroVida());
			//aplica para pesonas fisicas
			if (forma.getTipoPersona().equals("1")) {
				AccesorioFinanciableBean accVida=getAccesorioFinanBean( forma.getListAccFinan(), AperturaConstantes.AccesoriosFinanciados.SEGURO_VIDA.getIdAcc().intValue()) ;
				accVida.setMonto(simuladorManejador.consultarMontoSeguroVida());
				
				String montoFunerario = simuladorManejador.buscarCostoAccesorioXId(AperturaConstantes.AccesoriosFinanciados.FUNERARIOS.getIdAcc().intValue());
				if(montoFunerario!=null){
					AccesorioFinanciableBean accFunera=getAccesorioFinanBean( forma.getListAccFinan(), AperturaConstantes.AccesoriosFinanciados.FUNERARIOS.getIdAcc().intValue()) ;
					accFunera.setMonto(montoFunerario);
					forma.setTxtMontoAsistFuneraria(montoFunerario);
					
					if(aplicaFusionSeguroVida!=null && "ACTIVO".equals(aplicaFusionSeguroVida.getValor() )){
						forma.setBanSeguroVidaIntegrado(true);
						
						Double montoIntegrado = new Double(forma.getMontoSeguroVida()) + new Double(accFunera.getMonto());
						forma.setTxtMontoSeguroVidaIntegrado(montoIntegrado.toString());
					}
					
				}
			}
			
			forma.setHabilita(simuladorManejador.buscarHabilita());
			tiempo.imprimir();
		} catch (Exception e) {
			SiafaHandlerException.handler(e, forma);
		}
		
		return mapping.findForward(forma.getForward());
	}
	protected AccesorioFinanciableBean getAccesorioFinanBean(List<AccesorioFinanciableBean> accs, int tp) {
		for (AccesorioFinanciableBean acc : accs) {
			if (tp == acc.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().intValue())
				return acc;
		}
		return null;
	}
	private void llenaCombos(SimuladorForm forma) throws FinanMadridException {
		try {	
			List<ClaveDescripcion> list = null;
			if (forma.getUser() == null) {
				list = catalogosService.getCatalogoComoClaveDescripcion(CatTiposRamo.class, "cveRamo", "descripcion", false, "cveRamo", 403l);
				forma.setListaRamo(list);

			} else {
				list = vehiculosManejador.consultarCatalogoRamos(forma.getUser());
				forma.setListaRamo(list);

			}
						
			forma.setListaEstado(catalogosService.getCatalogoComoClaveDescripcion(CatEstados.class, "cveEstado", "descripcion", Order.asc("descripcion")));
		} catch (Exception e) {
			throw new FinanMadridException();
		}
	}
	public String consultaMontosBeneficia(Long plazo, List <AccesorioFinanciableBean> lista)
			throws Exception {
		
		try {
			FmatfTCatCostoAintegral costoAsistencia = new FmatfTCatCostoAintegral();
			String costo= "0.0";
			for (AccesorioFinanciableBean element : lista) {
				if(new Long(9L).equals(element.getCatAccesoriosFinanciados().getIdAccesorioFinanciado())){
					if(obtenerSaldos(element.getMonto()) > 0){
						costoAsistencia = simuladorManejador.buscaAsistIntegral(plazo);
						if(costoAsistencia !=null)
							costo= costoAsistencia.getCostoMensualTotal().toString();
					}
				}
			}
			return costo ;
		} catch (Exception e) {
			throw e;
		}
	}
	/**
	 * 
	 * @param importeInicial
	 * @return
	 * @throws FinanMadridException
	 */
	private Double obtenerSaldos(String importeInicial)throws FinanMadridException{
		try {
			String importe = "";
			importe = importeInicial.replace('$',' ').replace(',',' ').trim();
			importe = importe.replace(" ","");
			Double importeDouble = new Double(importe);
			return importeDouble;
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	
	public void setSimuladorManejador(SimuladorService simuladorManejador) {
		this.simuladorManejador = simuladorManejador;
	}

	public void setCatalogosService(CatalogosService catalogosService) {
		this.catalogosService = catalogosService;
	}

	public void setVehiculosManejador(VehiculosService vehiculosManejador) {
		this.vehiculosManejador = vehiculosManejador;
	}


	public void setAccesoriosFinanManejador(AccesoriosFinanManejador accesoriosFinanManejador) {
		this.accesoriosFinanManejador = accesoriosFinanManejador;
	}

	public void setConsultasTarifasManejador(ConsultasTarifasService consultasTarifasManejador) {
		this.consultasTarifasManejador = consultasTarifasManejador;
	}

	public void setImpuestosManejador(ImpuestosService impuestosManejador) {
		this.impuestosManejador = impuestosManejador;
	}
	
	public void setSegurosManejador(SegurosService segurosManejador) {
		this.segurosManejador = segurosManejador;
	}


}
