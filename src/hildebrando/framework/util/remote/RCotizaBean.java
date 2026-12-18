package hildebrando.framework.util.remote;

import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMessage;
import org.apache.struts.action.ActionMessages;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;

import finanmadrid.beans.amortizador.AmortizadorBean;
import finanmadrid.beans.amortizador.PagoBean;
import finanmadrid.beans.solicitud.MultiCotizacionBean;
import finanmadrid.beans.solicitud.MultiCotizacionMurguiaBean;
import finanmadrid.beans.solicitud.TablaCotizacionesBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.contabilidad.ImpuestosService;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.AccesoriosFinanciados;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.DigitoVerificadorNumeracion;
import finanmadrid.dominio.SiafaService;
import finanmadrid.dominio.amortizador.AmortizadorManejador;
import finanmadrid.dominio.apertura.cotizador.CotizadorManejador;
import finanmadrid.dominio.apertura.cotizador.SimuladorService;
import finanmadrid.dominio.catalogos.tarifas.ConsultasTarifasService;
import finanmadrid.dominio.operaciones.AccesoriosFinanService;
import finanmadrid.dominio.operaciones.CalculoDigitoVerificadorManejador;
import finanmadrid.dominio.operacionesFinanmadrid.TarifaService;
import finanmadrid.dominio.operacionesFinanmadrid.VehiculosService;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoBroker;
import finanmadrid.dominio.seguros.SegurosService;
import finanmadrid.dominio.servicios.MultiCotizadorWsMurguiaService;
import finanmadrid.dominio.servicios.MultiCotizadorWsService;
import finanmadrid.dominio.servicios.ServiciosManejador;
import finanmadrid.exceptions.CotizadorException;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.CatAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.CatIva;
import finanmadrid.persistencia.pojo.CatModalidades;
import finanmadrid.persistencia.pojo.CatModelos;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.FmatFTCatModeloBroker;
import finanmadrid.persistencia.pojo.FmatFTCatUsosBroker;
import finanmadrid.persistencia.pojo.FmatfTCatCostoAintegral;
import finanmadrid.persistencia.pojo.FmatfTCatCostoCeroDeducible;
import finanmadrid.persistencia.pojo.FmatfTCatSeguroVidaPlazo;
import finanmadrid.persistencia.pojo.FmatfTRelCarenciaTarifa;
import finanmadrid.persistencia.pojo.FmatfTrelSubprimeTarifa;
import finanmadrid.persistencia.pojo.FmatftMensualidadNivelada;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaVariante;

public class RCotizaBean extends SessionDWR {

	private SiafaService siafaManejador;
	private VehiculosService vehiculosManejador;
	private MultiCotizadorWsService multiCotizadorWsManejador;
	private TarifaService tarifaManejador;
	private MultiCotizadorWsMurguiaService multiCotizadorWsMurguiaManejador;
	private ConsultasTarifasService consultasTarifasManejador;
	protected ImpuestosService impuestosManejador;
	private AccesoriosFinanService accesoriosFinanManejador;
	private SegurosService segurosManejador;
	private SimuladorService simuladorManejador;
	
	public boolean validaDigitoVerificador(String tipoCuenta
			, String cuentaUno, String cuentaDos, String cuentaTres, String cuentaCuatro, String cuentaCinco, String cuentaSeis
			, String cuentaSiete, String cuentaOcho, String cuentaNueve, String cuentaDiez, String cuentaOnce, String cuentaDoce, String cuentaTrece, String cuentaCatorce, String cuentaQuience
			, String cuentaDieciseis, String cuentaDiecisiete, String cuentaDieciocho) {

		Long digitoVerificador = null;
		
		if (!"".equals(tipoCuenta)) {
				if (tipoCuenta != null) {

					if (DigitoVerificadorNumeracion.TARJETA_DEBITO.getId().equals(new Long(tipoCuenta))) {
						digitoVerificador = CalculoDigitoVerificadorManejador.consultarCalculoDigitoVerificador(DigitoVerificadorNumeracion.TARJETA_DEBITO, new Long(cuentaUno), new Long(
								cuentaDos), new Long(cuentaTres), new Long(cuentaCuatro), new Long(cuentaCinco), new Long(cuentaSeis), new Long(
										cuentaSiete), new Long(cuentaOcho), new Long(cuentaNueve), new Long(cuentaDiez), new Long(cuentaOnce), new Long(
												cuentaDoce), new Long(cuentaTrece), new Long(cuentaCatorce), new Long(cuentaQuience), null, null);
	
						if (!digitoVerificador.equals(new Long(cuentaDieciseis))) {
							return true;
							//throw new ValidationException("error.validacion", "La cuenta no tiene el digito verificador correcto.");
						}
	
					} else if (DigitoVerificadorNumeracion.CLABE_INTERBANCARIA.getId().equals(new Long(tipoCuenta))) {
						digitoVerificador = CalculoDigitoVerificadorManejador.consultarCalculoDigitoVerificador(DigitoVerificadorNumeracion.CLABE_INTERBANCARIA, new Long(cuentaUno),
								new Long(cuentaDos), new Long(cuentaTres), new Long(cuentaCuatro), new Long(cuentaCinco), new Long(cuentaSeis),
								new Long(cuentaSiete), new Long(cuentaOcho), new Long(cuentaNueve), new Long(cuentaDiez), new Long(cuentaOnce),
								new Long(cuentaDoce), new Long(cuentaTrece), new Long(cuentaCatorce), new Long(cuentaQuience),
								new Long(cuentaDieciseis), new Long(cuentaDiecisiete));
	
						if (!digitoVerificador.equals(new Long(cuentaDieciocho))) {
							return true;
							//throw new ValidationException("error.validacion", "La cuenta no tiene el digito verificador correcto.");
						}
	
					}
				}
		}
		return true;

	}
	
	@SuppressWarnings("unchecked")
	public String obtenerLeyendaSubprime(Long idProsOper, Long cve_tarifa, Double enganche) {

		String subprime_analsis = "INACTIVO";
		String subprime_comercial = "INACTIVO";
		Double enganchePantalla = enganche;
		Double engancheMinimo = 30.0;
		
		FmatfTrelSubprimeTarifa fmatfTrelSubprimeTarifa;
		try {
			fmatfTrelSubprimeTarifa =(FmatfTrelSubprimeTarifa) siafaManejador.findUniqueByProperties(FmatfTrelSubprimeTarifa.class, "prospectoOperaciones.idProsOper = ?", idProsOper);

			if(fmatfTrelSubprimeTarifa != null){
				subprime_analsis = "ACTIVO";
			}
			List<RelTarifaVariante> relTarifaVariante = (List<RelTarifaVariante>) siafaManejador.findByProperties(RelTarifaVariante.class, "id.cveTarifa = ? and id.catVariantes.idVariante = 4 ",cve_tarifa);
			if(!relTarifaVariante.isEmpty()){
				subprime_comercial = "ACTIVO";
			} 
			
			if("ACTIVO".equals(subprime_analsis) && "ACTIVO".equals(subprime_comercial)){
				
				if(enganchePantalla < engancheMinimo){
					return "MUESTRA_ALERTA";
				}else{
					return "NO_MUESTRA_ALERTA";
				}
				
			}else{
				return "NO_MUESTRA_ALERTA";
			}
		
		} catch (FinanMadridException e) {
			e.printStackTrace();
		}
		return "NO_MUESTRA_ALERTA";

		
		
	}

	// ////////////////////////////////////////////////////
	public String mkComAper(int plazo, int tarifa, double auto,
			Long idProsOper, Long iva) throws FinanMadridException { // REVISAR
																		// METODO!!!
		CotizadorManejador handler2 = new CotizadorManejador();

		if (idProsOper != null) {
			Long idCotizacion = handler2.getIdCotizacion(idProsOper);
			return vehiculosManejador.mkComAper(new Long(plazo), new Long(
					tarifa), auto, idCotizacion)
					+ "";
		} else {
			CatIva ci = (CatIva) vehiculosManejador.findCatIva(iva);
			return vehiculosManejador.mkComAper(new Long(plazo), new Long(
					tarifa), auto, ci.getValor())
					+ "";
		}
	}

	public List<PagoBean> mkExtras() {
		CotizadorManejador handler = new CotizadorManejador();
		handler.getCatalogaError().setErrores(new ActionErrors());
		handler.getCatMensaje().setMensajes(new ActionMessages());
		return handler
				.mkExtra(Parser.mkLong((String) getSession("idProsOper")));
	}

	public String[] mkRangeS(Long tar, String usado, Long modelo)
			throws Exception {
		try {
			String plazos[] = { "", "" };
			CotizadorManejador hand = new CotizadorManejador();
			hand.getCatalogaError().setErrores(new ActionErrors());
			hand.getCatMensaje().setMensajes(new ActionMessages());
			plazos = hand.mkRange(modelo, tar, usado);
			
			if (plazos[0] == null && usado.contains("S")) {
				plazos[0] = "No se definieron plazos máximos en tarifa";
				plazos[1] = "";
			}
			if (plazos[0] == null && usado.contains("N")) {
				plazos[0] = "La tarifa seleccionada no cumple con las condiciones de tipo de auto, año o plazos. Verificar";
				plazos[1] = "";
			}
			return plazos;
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}
	public String[] consultaMontosBeneficia(Long plazo)
			throws Exception {
		try {
			
			FmatfTCatCostoAintegral costoAsistencia = new FmatfTCatCostoAintegral(); 
			
			costoAsistencia = simuladorManejador.buscaAsistIntegral(plazo);
			
			String montos[] = { "", "" };
			
			if(costoAsistencia != null && costoAsistencia.getIdPlazo()!=null ){
				montos[0] = costoAsistencia.getCostoMensualTotal().toString();
				montos[1] = costoAsistencia.getCostoTotalPLazo().toString();	
			}else{
				montos[0] = "No existe tarifa de beneficia para el plazo seleccionado";
				montos[1] = "";
			}
				
			return montos;
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}
	public String[] consultaMontosCeroDeducible(Long plazo, Long tipoAuto)
			throws Exception {
		try {
			String montos[] = { "", "" };
			montos[0] = "No existe tarifa de cero deducible para el plazo seleccionado";
			montos[1] = "";
			
			FmatfTCatCostoCeroDeducible resultado= simuladorManejador.consultaMontosCeroDeducible(plazo, tipoAuto);
				montos[0] = resultado.getCostoTotalPLazo().toString();
				montos[1] = resultado.getCostoTotalPLazo().toString();	
				
			return montos;
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}
	public String[] consultaMontosGarantiaEst()
			throws Exception {
		try {
			String montos[] = { "", "" };
			String resultado = simuladorManejador.buscarCostoAccesorioXId(AperturaConstantes.AccesoriosFinanciados.GARANTIA_ESTETICA.getIdAcc().intValue());
			if("0.0".equals(resultado)) {
				montos[0] = "NO SE ENCUENTRA DEFINIDO MONTO";
				montos[1] ="" ;
			}else{
				montos[0] = "";
				montos[1] =resultado;
			}
				
			return montos;
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}
	public String[] consultamontoPlusKey()
			throws Exception {
		try {
			String montos[] = { "", "" };
			String resultado = simuladorManejador.buscarCostoAccesorioXId(AperturaConstantes.AccesoriosFinanciados.PLUS_KEY.getIdAcc().intValue());
			if("0.0".equals(resultado)) {
				montos[0] = "NO SE ENCUENTRA DEFINIDO MONTO";
				montos[1] ="" ;
			}else{
				montos[0] = "";
				montos[1] =resultado ;
			}
				
			return montos;
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

//	public String[]  consultarMontoSeguroVida() throws Exception {
//		try {
//			String montos[] = { "", "" };
//			CatParametros seguroVida = (CatParametros) siafaManejador.findUniqueByProperty("descripcion", SiafaConstantes.MONTO_SEGURO_VIDA, CatParametros.class);
//			if(seguroVida==null){
//				montos[0] = "NO SE ENCUENTRA DEFINIDO MONTO";
//				montos[1] ="" ;
//			}else{
//				montos[0] = "";
//				montos[1] =seguroVida.getValor() ;
//			}
//				
//			return montos;
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw e;
//		}
//	}
	public String[] consultarMontoSeguroVida(int edad) throws FinanMadridException {
		String solve[] = new String[2];
		String seguroVida ="0.0";
		try {
			int respuesta=simuladorManejador.buscarTipoSegVidaXEdad(new Integer(edad));
			
			if(respuesta == 0) {
				seguroVida =simuladorManejador.consultarMontoSeguroVida();
			}else if(respuesta >0 && respuesta < 99) {
				seguroVida =simuladorManejador.consultarMontoSeguroVidaExcepcion();
			}else if(respuesta == 99) {
				seguroVida = "0.0";//
			}
			solve[0] = String.valueOf(respuesta);
			solve[1] = seguroVida ;
//			strRespuesta = respuesta+","+seguroVida;
			
			if (seguroVida!=null && !"".equals(seguroVida)) {
				return solve;
			}
		} catch (Exception e) {
			System.err.println(e.getMessage());
			System.out.println("Error al consultar Seguro de Vida");
		}
		return solve;
	}
	public String mkPgProv(int prov, int meses) {
		return vehiculosManejador.getMontoDB(new Long(prov), new Long(meses))
				+ "";
	}
	
	public List<ClaveDescripcion> consultarLocalizador(int valor) {
		
		CatAccesoriosFinanciados accesorio= new CatAccesoriosFinanciados(AccesoriosFinanciados.LOCALIZADOR.getIdAcc());
		List<ClaveDescripcion> lista= new ArrayList<ClaveDescripcion>();
		
		for(ClaveDescripcion elemento:accesoriosFinanManejador.consultarValoresLocalizador(accesorio)){
			String array []=elemento.getDescripcion().split(" ");
			Integer plazo = new Integer(array[0]);
			if(valor==60){
				if(plazo==48||plazo==60){
					lista.add(elemento);
				}
			}else if(valor <= plazo.intValue()){
				lista.add(elemento);
				break;
			}
				
		};
		return lista;
	}

	public String[] mkMensual(
			Long idProsOper, 
			int tarifa, 
			int plazo, 
			double mfinan, 
			int iva,
			Double importeSeguroVida,
			Double importeSeguroAuto,
			String tipoPoliza,
			String importeSeguroExterno,
			Boolean seguroGratis,
			Boolean seguroContado,
			Double  importeSeguroAutoSubsecuentes,
			Boolean seguroExternoContado,
			Double derechoPolizaSubsecuentes,
			Double ivaPolizaSubsecuentes,
			Double primaNetaPolizaSubsecuentes
	)
			throws FinanMadridException {
		
		if(importeSeguroAutoSubsecuentes != null) {
			importeSeguroAutoSubsecuentes = Math.floor(importeSeguroAutoSubsecuentes * 100) / 100;
		}
			
		return imkMensual(idProsOper,tarifa, plazo, mfinan, iva, null, importeSeguroVida, importeSeguroAuto, tipoPoliza,importeSeguroExterno,seguroGratis,seguroContado,importeSeguroAutoSubsecuentes,seguroExternoContado,derechoPolizaSubsecuentes,ivaPolizaSubsecuentes,primaNetaPolizaSubsecuentes);
	}

	public String[] mkMensualExt(
			Long idProsOper,
			int tarifa, int plazo, double mfinan, int iva,
			double vz[],
			Double importeSeguroVida,
			Double importeSeguroAuto,
			String tipoPoliza,
			String importeSeguroExterno,
			Boolean seguroGratis,
			Boolean seguroContado,
			Double importeSeguroAutoSubsecuentes,
			Boolean seguroExternoContado,
			Double derechoPolizaSubsecuentes,
			Double ivaPolizaSubsecuentes,
			Double primaNetaPolizaSubsecuentes
			
			) throws FinanMadridException {
		return imkMensual(idProsOper,tarifa, plazo, mfinan, iva, vz, importeSeguroVida, importeSeguroAuto, tipoPoliza,importeSeguroExterno,seguroGratis,seguroContado,importeSeguroAutoSubsecuentes,seguroExternoContado,derechoPolizaSubsecuentes,ivaPolizaSubsecuentes,primaNetaPolizaSubsecuentes);
	}

	
	private String[] imkMensual(
			Long idProsOper, 
			int tarifa, int plazo, double mfinan, int iva,
			double vz[],
			Double importeSeguroVida,
			Double importeSeguroAuto,
			String tipoPoliza,
			String importeSeguroExterno,
			Boolean seguroGratis,
			Boolean seguroContado,
			Double importeSeguroAutoSubsecuentes,
			Boolean seguroExternoContado,
			Double derechoPolizaSubsecuentes,
			Double ivaPolizaSubsecuentes,
			Double primaNetaPolizaSubsecuentes
			
			) throws FinanMadridException {
		String answer[] = new String[3];
		answer[0] = "";
		AmortizadorBean bean = new AmortizadorBean();
		
		
		bean.setIdProsOper(idProsOper);
		
		if(importeSeguroExterno != null){
			String importeSeguroExternoCadena = "";
			importeSeguroExternoCadena =  importeSeguroExterno;
			importeSeguroExternoCadena =  importeSeguroExternoCadena.replace("$", "");
			importeSeguroExternoCadena =  importeSeguroExternoCadena.replace(",", "");
			
			Double importeSeguroExternoDouble = Parser.mkDouble(importeSeguroExternoCadena);
			
			if(importeSeguroExternoDouble > 0.0){
					if(importeSeguroExternoDouble > 0.0 && seguroExternoContado == true){
						bean.setSeguroExternoActivo(false);
						bean.setImporteSeguroExternoDoceMeses((importeSeguroExternoDouble==null?0.0:importeSeguroExternoDouble));
						
					}else if(importeSeguroExternoDouble > 0.0 && seguroExternoContado == false){
						bean.setSeguroExternoActivo(true);
					}
			}
			
		}
		
		if(seguroGratis != null){
			if(seguroGratis.equals(true)){
				bean.setSeguroGratisActivo(true);
			}else if(seguroGratis.equals(false)){
				bean.setSeguroGratisActivo(false);
			}
		}
		
		if(seguroContado != null){
			if(seguroContado.equals(true)){
				bean.setSeguroContadoActivo(true);
			}else if(seguroContado.equals(false)){
				bean.setSeguroContadoActivo(false);
			}
		}
		
		bean.setImporteSeguroVidaDoceMeses(importeSeguroVida);
		bean.setImporteSeguroAutoDoceMeses(importeSeguroAuto);
		bean.setTipoPoliza(tipoPoliza);
		
		bean.setImporteSeguroAutoDoceMesesSubsecuente(0.0);
		
		if("ACTIVO".equals(segurosManejador.consultarApagarAnualNivelado())) {
			
			if(new Double(0.0).equals(importeSeguroAutoSubsecuentes) || importeSeguroAutoSubsecuentes == null) {
				if(idProsOper!=null) {
					
					if(AperturaConstantes.TipoPolizaCotizador.ANUAL_NIVELADO.getDescripcion().equals(tipoPoliza)) {
						FmatftMensualidadNivelada fmatftMensualidadNivelada = (FmatftMensualidadNivelada) siafaManejador.findUniqueByProperties(FmatftMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? ",idProsOper);
						if(fmatftMensualidadNivelada != null) {
							if(fmatftMensualidadNivelada.getMontoSubsecuentes() != null) {
								bean.setImporteSeguroAutoDoceMesesSubsecuente(fmatftMensualidadNivelada.getMontoSubsecuentes());
							}
						}
					}
					
				}
			}else{
				
				Long numeroTablas = (long)(plazo/12);
				Long numeroTablasSinReciboUno = numeroTablas -SiafaConstantes.UNO_LONG;
				
				FmatfTCatSeguroVidaPlazo fmatfTCatSeguroVidaPlazo = (FmatfTCatSeguroVidaPlazo) siafaManejador.findUniqueByProperties(FmatfTCatSeguroVidaPlazo.class, 
								"idPlazo = ? ", (long)plazo);
				
				Double montoTotalVida =  (double)fmatfTCatSeguroVidaPlazo.getPrimaTotal();
				
				if(importeSeguroVida == null) {
					montoTotalVida = 0.0;
				}
				if(new Double(0.0).equals(importeSeguroVida)) {
					montoTotalVida = 0.0;
				}
				
				Double montoTotalAuto =  (importeSeguroAuto==null?0.0:importeSeguroAuto) + ((importeSeguroAutoSubsecuentes==null?0.0:importeSeguroAutoSubsecuentes) * numeroTablasSinReciboUno );
				
				Double montoTotalVidaSinReciboUno =  (importeSeguroVida==null?0.0:importeSeguroVida) * numeroTablasSinReciboUno;
				Double montoTotalAutoSinReciboUno =  ((importeSeguroAutoSubsecuentes==null?0.0:importeSeguroAutoSubsecuentes) * numeroTablasSinReciboUno );
			
				segurosManejador.guardarMensualidadNivelada(idProsOper, importeSeguroAutoSubsecuentes,tipoPoliza,importeSeguroVida,importeSeguroAuto
						,montoTotalVida,montoTotalAuto,montoTotalVidaSinReciboUno,montoTotalAutoSinReciboUno,derechoPolizaSubsecuentes,ivaPolizaSubsecuentes,primaNetaPolizaSubsecuentes);
				bean.setImporteSeguroAutoDoceMesesSubsecuente(importeSeguroAutoSubsecuentes);
			}			
		}
		//bean.setImporteSeguroAutoResiduoMesesSubsecuente(0.0);//en generacion de tabla no existe residuo
		
		
		int plazoCarencia =0;
		double solve[] = vehiculosManejador.iniTarifa(plazo, tarifa, iva);
	 //ELIMINAR COMENTARIOS HASTA REACTIVAR CARENCIA
		FmatfTRelCarenciaTarifa fmatfTRelCarenciaTarifa = 
			(FmatfTRelCarenciaTarifa) siafaManejador.findUniqueByProperties(FmatfTRelCarenciaTarifa.class, "id.catTarifas.cveTarifa = ? ", new Long(tarifa));
		if(fmatfTRelCarenciaTarifa!=null){
			plazoCarencia =fmatfTRelCarenciaTarifa.getId().getFmatfTCatCarenciaPlazo().getIdCarenciaPlazo().intValue();
			bean.setPlazo(plazo-plazoCarencia);
			
		}else{
			bean.setPlazo(plazo);
		}
		
		bean.setMonFinan(mfinan);
		bean.setMensExt(0);
		CotizadorManejador chandler = new CotizadorManejador();
		chandler.getCatalogaError().setErrores(new ActionErrors());
		chandler.getCatMensaje().setMensajes(new ActionMessages());
		
		bean.setTasa(solve[0] / 100);
		bean.setIva(solve[1]);
		AmortizadorManejador handler = new AmortizadorManejador();
		try {
			handler.iniInter(bean);
			if (vz == null) {
				
				handler.genMensual(bean, true,0,0.0);

			} else {
				handler.mkVaria(vz, bean);
				handler.mkVaria(bean);
				handler.genMensualExtra(bean, true,0,0.0);
			}
			handler.mkAmortiza(bean);
		} catch (CotizadorException e) {
			answer[0] = e.getArgs()[0];

		} catch (Exception e) {
			answer[0] = e.getMessage();
		}
		
		answer[1] = bean.getMensExt() + "";
		Double mensualidad = new Double(answer[1]);
		Double comisionInteres = 0.0;
		Double mensualidadTotal = 0.0;
		Long plazoTabla = new Long(bean.getPagos().size());
		
		if(plazoCarencia !=0){
			System.out.println("Tabla amortizacion antes de comision");
			System.out.println("\tRecibo\tinsoluto\tamortiza\tinteres\tiva:");
			int j=1;
			for(PagoBean  element:bean.getPagos()){
				
				System.out.println("\t"+j+"\t"+element.getInsol()+"\t" + element.getAmor() 
						+ "\t" + element.getInter()+ "\t" + element.getIva());
				j++;
			}
				@SuppressWarnings("unused")
				Long i= SiafaConstantes.CERO_LONG;
				
			if(mensualidad.floatValue() > 0.0){
				if(idProsOper != null)
					comisionInteres = tarifaManejador.guardarComisionInteresOrigenInterno
					(		idProsOper, 
							mfinan,
							new Long(plazoCarencia),
							plazoTabla,
							new Date(),
							bean.getTasa(),
							bean.getIva()
					); 
				else
					comisionInteres =tarifaManejador.guardarComisionInteresOrigenExterno
					(		null,
							mfinan,
							new Long(plazoCarencia),
							plazoTabla,
							new Date(),
							bean.getTasa(),
							bean.getIva()
					); 
			}
				
		}
		
		mensualidadTotal = Parser.round6(mensualidad + comisionInteres);
		answer[1] = mensualidadTotal.toString();
		
		
		answer[2]= comisionInteres.toString();
//		answer[3]=new Double(Parser.round6(comisionInteresNeta* plazoTabla*bean.getIva())).toString() ;
		return answer;
	}

	public String mkSCotiza(String cveRamo, String meses, String cveEstado,
			String cveCiudad, String anio, String cveMarca, String cveModelo,
			String cveTipoVehiculo, String fFactureSeg, String importe,
			String usado, String seguroAnual) {
		try {
			CatModelos model = vehiculosManejador.consultarModelo(Parser
					.mkLong(cveModelo), Parser.mkLong(cveRamo), Parser
					.mkLong(cveMarca), Parser.mkLong(anio));
			CatModalidades catModalidad = vehiculosManejador
					.getModalidad(Parser.mkLong(cveTipoVehiculo));
			String modalidad = "";
			if (catModalidad != null) {
				modalidad = catModalidad.getCveModalidad();
			}
			Object vig[] = { new Date(), Parser.mkLong(meses) };
			Date dUsed = Parser.mkDate(fFactureSeg);
			Double monto = Parser.mkDouble(importe);

			ServiciosManejador handler = new ServiciosManejador();
			String result = infoUsuario((CatUsuarios) getSession("ctUsr"));
			return handler.mkCotizador(model, vig, cveEstado, cveCiudad,
					modalidad, cveTipoVehiculo, "401", dUsed, monto, usado,
					result, seguroAnual, Parser.mkLong(meses));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return "";

	}

	public TablaCotizacionesBean mkCotizaLorantExterno(String cveRamo, String meses,
			String cveEstado, String cveCiudad, String anio, String cveMarca,
			String cveModelo, String cveTipoVehiculo, String fFactureSeg,
			String importe, String usado, String cveUso, String iva,
			String saldoInsoluto, String codPost, String isTipoSeguro,
			String nuevoSeminuevo, String tpPerson) throws ValidationException {

		// List<ClaveDescripcion> hand = new ArrayList<ClaveDescripcion>();
		TablaCotizacionesBean tabla = new TablaCotizacionesBean();
		try {
			Long lCveRamo = new Long(cveRamo);
			Long lCveTipoVehi = new Long(cveTipoVehiculo);

			FmatFTCatUsosBroker uso = vehiculosManejador.consultarUso(Long
					.parseLong(cveUso), lCveRamo, lCveTipoVehi,
					TipoBroker.LORANT.getId());

			FmatFTCatModeloBroker modeloBroker = vehiculosManejador
					.consultarModeloBroker(Long.parseLong(cveModelo), Long
							.parseLong(anio));

			Long idTipoUnidad = uso.getId().getIdTipoUnidad();
			Long idUso = uso.getId().getIdUso();
			Long modelo = new Long(anio);// verificar null
			String idDescripcion = modeloBroker.getIdDescripcion();
			Double lImporte = Double.parseDouble(importe);
			Double lSaldoInso = Double.parseDouble(saldoInsoluto);
			// Long lCodPost = new Long(codPost);
			List<MultiCotizacionBean> lista = new ArrayList<MultiCotizacionBean>();

			lista = multiCotizadorWsManejador.consultarMultiCotizacionExt(
					new Integer(meses), lImporte, iva, lSaldoInso,
					idTipoUnidad, idUso, modelo, idDescripcion, Long
							.parseLong(cveEstado), codPost, isTipoSeguro,
					usado, Long.parseLong(tpPerson));

			System.out.println("Datos Mapfre: ");
			System.out
					.println("cveRamo, anio, cveMarca, cveModelo, cveTipoVehiculo");
			System.out.println(cveRamo + "," + anio + "," + cveMarca + ","
					+ cveModelo + "," + cveTipoVehiculo);
			System.out.println("Datos Lorant");
			System.out.println("idTipoUnidad,idUso,modelo,idDescripcion");
			System.out.println(idTipoUnidad + "," + idUso + "," + modelo + ","
					+ idDescripcion);
			List<String> aseguradoras = new ArrayList<String>();
			aseguradoras.add("Aseguradora");
			
			List<String> listaErrores = new ArrayList<String>();
			listaErrores.add("Errores");
			
			for (MultiCotizacionBean dato : lista) {
				aseguradoras.add(dato.getNombreAseguradoraBean());
			}
			List<String> listaPaquetes = new ArrayList<String>();
			listaPaquetes.add("Paquete");
			for (MultiCotizacionBean dato : lista) {
				listaPaquetes.add(dato.getPaqueteAseguradoraBean());
			}

			List<String> listaSegVida = new ArrayList<String>();
			listaSegVida.add("Seguro Vida");
			for (MultiCotizacionBean dato : lista) {
				listaSegVida
						.add(dato.getSeguroVidaAseguradoraBean().toString());
			}
			List<String> listaSegAuto = new ArrayList<String>();
			listaSegAuto.add("Seguro Auto");
			for (MultiCotizacionBean dato : lista) {
				listaSegAuto
						.add(dato.getPrimaTotalAseguradoraBean().toString());
			}
			List<String> listaidCot = new ArrayList<String>();
			listaidCot.add("Impresion");
			for (MultiCotizacionBean dato : lista) {
				listaidCot.add(dato.getIdCotizacionAseguradoraBean().toString());
				listaErrores.add(" ");
			}
			tabla.setAseguradoras(aseguradoras);
			tabla.setPaquetes(listaPaquetes);
			tabla.setSeguroAuto(listaSegAuto);
			tabla.setSeguroVida(listaSegVida);
			tabla.setIdCotizacion(listaidCot);
			tabla.setError(listaErrores);
			return tabla;
		} catch (ValidationException e) {
			List<String> listaError = new ArrayList<String>();
			listaError.add(e.getArgs()[0] + "");
			tabla.setError(listaError);
			return tabla;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return tabla;
	}

	public TablaCotizacionesBean mkSCotizaMurguia(String cveRamo, 
			String meses,
			String cveEstado, 
			String cveCiudad, 
			String anio, 
			String cveMarca,
			String cveModelo, 
			String cveTipoVehiculo, 
			String fFactureSeg,
			String importe, 
			String usado, 
			String cveUso, 
			String iva,
			
			String codPost, 
			String isTipoSeguro,
			String nuevoSeminuevo, 
			String tpPerson,
			String montoSeguroVida, 
			boolean excepcionEdadVida,
			Long aniosRenovacionAnticipada) throws ValidationException {

		TablaCotizacionesBean tabla = new TablaCotizacionesBean();
		
		try {
			Long lCveRamo = new Long(cveRamo);
			Long lCveTipoVehi = new Long(cveTipoVehiculo);

			FmatFTCatUsosBroker uso = vehiculosManejador.consultarUso(Long
					.parseLong(cveUso), lCveRamo, lCveTipoVehi,
					TipoBroker.MURGUIA.getId());

			FmatFTCatModeloBroker modeloBroker = vehiculosManejador
					.consultarModeloBroker(Long.parseLong(cveModelo), Long
							.parseLong(anio));

			Long idTipoUnidad = uso.getId().getIdTipoUnidad();
			Long idUso = uso.getId().getIdUso();
			Long modelo = new Long(anio);// verificar null
			String idDescripcion = modeloBroker.getIdDescripcion();
			Double lImporte = Double.parseDouble(importe);
			
			// Long lCodPost = new Long(codPost);
			List<MultiCotizacionMurguiaBean> lista = new ArrayList<MultiCotizacionMurguiaBean>();

			lista = multiCotizadorWsMurguiaManejador.consultarCotizacionMurguiaExterno(
					new Integer(meses), lImporte, iva, 
					idTipoUnidad, idUso, modelo, idDescripcion, 
					Long.parseLong(cveEstado), codPost, isTipoSeguro,
					usado, Long.parseLong(tpPerson),Long.parseLong(cveMarca),
					lCveRamo,aniosRenovacionAnticipada);
		
			System.out.println("Datos Murguia: ");
			System.out
					.println("cveRamo, anio, cveMarca, cveModelo, cveTipoVehiculo");
			System.out.println(cveRamo + "," + anio + "," + cveMarca + ","
					+ cveModelo + "," + cveTipoVehiculo);
			System.out.println("Datos Lorant");
			System.out.println("idTipoUnidad,idUso,modelo,idDescripcion");
			System.out.println(idTipoUnidad + "," + idUso + "," + modelo + ","
					+ idDescripcion);
			List<String> aseguradoras = new ArrayList<String>();
			aseguradoras.add("Aseguradora");
			List<String> listaPaquetes = new ArrayList<String>();
			listaPaquetes.add("Paquete");
			List<String> listaSegVida = new ArrayList<String>();
			listaSegVida.add("Seguro Vida");
			List<String> listaSegAuto = new ArrayList<String>();
			listaSegAuto.add("Seguro Auto");
			List<String> listaidCot = new ArrayList<String>();
			listaidCot.add("Impresion");
			List<String> listaErrores = new ArrayList<String>();
			listaErrores.add("Errores");
			List<String> listaAutoSubsecuentes= new ArrayList<String>();
			listaAutoSubsecuentes.add("Subsecuentes");
			
			FmatfTCatSeguroVidaPlazo seguroVida = null;
			Long plazoSeguroVida=null;
			Float montoVidaEdad= new Float (montoSeguroVida);
			
			if("MULTIANUAL".equals(isTipoSeguro)){
				plazoSeguroVida = new Long(meses);
			}else if("ANUAL".equals(isTipoSeguro)){
				plazoSeguroVida = new Long(12);
			}else{
				plazoSeguroVida = new Long(12);
			}
//			CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.MONTO_SEGURO_VIDA);
			seguroVida = (FmatfTCatSeguroVidaPlazo)siafaManejador.findById(plazoSeguroVida, FmatfTCatSeguroVidaPlazo.class);
			
			if(excepcionEdadVida) {
				if("MULTIANUAL".equals(isTipoSeguro)){
					//Toma el valor de exceppcion
					seguroVida.setPrimaTotal(seguroVida.getPrimaTotal70mas());
				}else {
					seguroVida.setPrimaTotal( montoVidaEdad);;;
				}
			}
			if(montoVidaEdad ==0.0) {//Si trae cero es porque es mayor a 80 años
				seguroVida.setPrimaTotal( 0.0F);
			}
			
			if(aniosRenovacionAnticipada != null) {
				Float montoVidaAdelantado = seguroVida.getPrimaTotal() * aniosRenovacionAnticipada.floatValue();
				Float montoVidaTotalAdelantado = montoVidaAdelantado + seguroVida.getPrimaTotal();
				seguroVida.setPrimaTotal(montoVidaTotalAdelantado);
			}
			
			for (MultiCotizacionMurguiaBean dato : lista) {

				String error = ("".equals(dato.getExceptionMessage())?dato.getExceptionMessage():dato.getExceptionMessage().replaceAll(",", ""));
				if("".equals(error)){
					//nombre aseguradora
					aseguradoras.add(dato.getCompaniaNombre().replace(",", ""));
					//paquete-plan
					listaPaquetes.add(dato.getPlan());
									
					//seguro de vida
					if("1".equals(tpPerson)){
						if(dato.getPrimaTotal()==0)
							listaSegVida.add("0.0");
						else
							listaSegVida.add(seguroVida.getPrimaTotal().toString());
					}else{
						listaSegVida.add("0.0");	
					}
					//seguro auto
					Double prima = Math.floor(dato.getPrimaTotal() * 100) / 100;
					listaSegAuto.add(prima.toString());
					listaidCot.add(dato.getCotizacionId().toString());
					
					listaAutoSubsecuentes.add((dato.getPrimaTotalSubsecuentes()==null?"0.0":dato.getPrimaTotalSubsecuentes().toString()));
					
					listaErrores.add(" ");
				}/*else{
					
					aseguradoras.add(" ");
					listaPaquetes.add(" ");
					listaSegVida.add("0.0");
					listaSegAuto.add(" ");
					listaidCot.add(" ");
					
					listaErrores.add(dato.getCompaniaNombre().replaceAll(",", "")+":"+error);
				}*/
					
			}
			
			tabla.setAseguradoras(aseguradoras);
			tabla.setPaquetes(listaPaquetes);
			tabla.setSeguroAuto(listaSegAuto);
			tabla.setSeguroVida(listaSegVida);
			tabla.setIdCotizacion(listaidCot);
			tabla.setSeguroAutoSubsecuentes(listaAutoSubsecuentes);
			tabla.setError(listaErrores);
			return tabla;
		} 
		catch (ValidationException e) {
			List<String> listaError = new ArrayList<String>();
			listaError.add(e.getArgs()[0] + "");
			tabla.setError(listaError);
			return tabla;
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		return tabla;
	}

	@SuppressWarnings("unchecked")
	public String[] mkCotiza(String meses, String importe, String seguroAnual) {
		ActionErrors errores = new ActionErrors();
		CotizadorManejador handler = new CotizadorManejador();
		handler.getCatalogaError().setErrores(errores);
		handler.getCatMensaje().setMensajes(new ActionMessages());
		String scar[] = new String[2];
		scar[0] = handler.mkCotizador(Parser.mkLong(meses), Parser
				.mkDouble(importe), Parser
				.mkLong((String) getSession("idProsOper")),
				(CatUsuarios) getSession("ctUsr"), seguroAnual);
		scar[1] = "";
		if (!errores.isEmpty()) {
			Iterator<ActionMessage> erroresIter = errores.get();
			while (erroresIter.hasNext()) {
				ActionMessage error = erroresIter.next();
				switch (error.getValues().length) {
				case 0:
					scar[1] = Mensajes.messages.getMessage("msg.error");
					break;
				case 1:
					scar[1] = Mensajes.messages.getMessage((String) error
							.getKey(), (String) error.getValues()[0]);
					break;
				case 2:
					scar[1] = Mensajes.messages.getMessage((String) error
							.getKey(), (String) error.getValues()[0],
							(String) error.getValues()[1]);
					break;
				default:
					scar[1] = Mensajes.messages.getMessage("msg.error");
					break;
				}

			}
		}
		return scar;
	}

	public TablaCotizacionesBean mkCotizaLorant(String idProsOper, String plazo, String importe, String iva, String saldoInsoluto,
			String tipoSeguro, boolean seguroGratis) throws ValidationException {
		TablaCotizacionesBean tabla = new TablaCotizacionesBean();
		try {
			Double lImporte = Double.parseDouble(importe);
			Double lSaldoInso = Double.parseDouble(saldoInsoluto);

			List<MultiCotizacionBean> lista = multiCotizadorWsManejador.consultarMultiCotizacion(new Long(idProsOper),new Integer(plazo), lImporte, iva, lSaldoInso,tipoSeguro);

			// List<MultiCotizacionBean> lista =
			// multiCotizadorWsManejador.obtenerCotizacion(new Long(idProsOper),
			// new Integer(plazo), lImporte, iva, lSaldoInso,tipoSeguro);
			
			Double prima =0.0;
			System.out.println("Datos Mapfre: ");
			System.out.println("cveRamo, anio, cveMarca, cveModelo, cveTipoVehiculo");
			System.out.println("Datos Lorant");
			System.out.println("idTipoUnidad,idUso,modelo,idDescripcion");
			
			List<String> aseguradoras = new ArrayList<String>();
			List<String> aseguradorasID = new ArrayList<String>();
			
			List<String> listaPaquetes = new ArrayList<String>();
			List<String> listaSegVida = new ArrayList<String>();
			List<String> listaSegAuto = new ArrayList<String>();
			List<String> listaidCot = new ArrayList<String>();
			List<String> listaDerechos = new ArrayList<String>();
			List<String> listaSegAutoPNeta = new ArrayList<String>();
			List<String> listaSegAutoIva = new ArrayList<String>();
			List<String> listaError = new ArrayList<String>();

			aseguradoras.add("Aseguradora");
			aseguradorasID.add("AseguradoraID");
			listaPaquetes.add("Paquete");
			listaSegVida.add("Seguro Vida");
			listaSegAuto.add("Seguro Auto");
			listaidCot.add("Impresion");
			listaDerechos.add("Derechos");
			listaSegAutoPNeta.add("Prima Neta");
			listaSegAutoIva.add("Iva");

			listaError.add("Errores");


			for (MultiCotizacionBean dato : lista) {
				aseguradoras.add(dato.getNombreAseguradoraBean());
				aseguradorasID.add("");//No se tiene el id de aseguradora
				





				listaPaquetes.add(dato.getPaqueteAseguradoraBean());
				




				listaSegVida.add(dato.getSeguroVidaAseguradoraBean().toString());
				




				prima = Math.floor(dato.getPrimaTotalAseguradoraBean() * 100) / 100;
				listaSegAuto.add(dato.getPrimaTotalAseguradoraBean().toString());
				




				listaidCot.add(dato.getIdCotizacionAseguradoraBean().toString());
				listaDerechos.add(dato.getDerechoAseguradoraBean().toString());
				
				listaSegAutoPNeta.add(dato.getPrimaNetaAseguradoraBean().toString());
				listaSegAutoIva.add(dato.getIvaAseguradoraBean().toString());
				
				listaError.add(" ");
			}	
			// TODO Guardar en FMATF_T_SEGUROS_GRATIS, registro de cotización
			Long indicador = null;
			if(seguroGratis){
				indicador = 1L;
			}else{
				indicador = 0L;
			}
			vehiculosManejador.guardarSeguroGratisMontoFecha(new Long(idProsOper),prima,new Date(),Parser.obtenerFechaSumandoMes(Parser.mkDate(Parser.shDate(new Date())),new Long(plazo)),indicador);
			
			tabla.setAseguradoras(aseguradoras);
			tabla.setPaquetes(listaPaquetes);
			tabla.setSeguroAuto(listaSegAuto);
			tabla.setSeguroVida(listaSegVida);
			tabla.setIdCotizacion(listaidCot);
			tabla.setAseguradoraID(aseguradorasID);
			tabla.setDerechos(listaDerechos);
			tabla.setSeguroAutoPNeta(listaSegAutoPNeta);
			tabla.setSeguroAutoIva(listaSegAutoIva);


			tabla.setError(listaError);
			
			return tabla;
		} catch (ValidationException e) {
			List<String> listaError = new ArrayList<String>();
			listaError.add(e.getArgs()[0] + "");
			tabla.setError(listaError);
			return tabla;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return tabla;
	}

	public TablaCotizacionesBean mkCotizaMurguia(String idProsOper,	String plazo, String importe, String iva, 
			String tipoSeguro, boolean seguroGratis, String montoSeguroVida, boolean excepcionEdadVida, Long aniosRenovacionAnticipada ) throws ValidationException {
		TablaCotizacionesBean tabla = new TablaCotizacionesBean();
		try {
			Double lImporte = Double.parseDouble(importe);
			
			List<MultiCotizacionMurguiaBean> lista = (List<MultiCotizacionMurguiaBean>) multiCotizadorWsMurguiaManejador.guardarMultiCotizacionMurguia(
			new Long(idProsOper),new Integer(plazo), lImporte, iva,  tipoSeguro,aniosRenovacionAnticipada);
			
			Double monto =0.0;
			
			List<String> aseguradorasID = new ArrayList<String>();
			aseguradorasID.add("AseguradoraID");
			List<String> aseguradoras = new ArrayList<String>();
			aseguradoras.add("Aseguradora");
			List<String> listaPaquetes = new ArrayList<String>();
			listaPaquetes.add("Paquete");
			List<String> listaSegVida = new ArrayList<String>();
			listaSegVida.add("Seguro Vida");
			List<String> listaSegAuto = new ArrayList<String>();
			listaSegAuto.add("Seguro Auto");
			List<String> listaidCot = new ArrayList<String>();
			listaidCot.add("Impresion");
			List<String> listaErrores = new ArrayList<String>();
			listaErrores.add("Errores");
			List<String> listaAutoSubsecuentes= new ArrayList<String>();
			listaAutoSubsecuentes.add("Subsecuentes");
			List<String> listaDerechoSubsecuentes= new ArrayList<String>();
			listaDerechoSubsecuentes.add("Derecho Subsecuentes");
			List<String> listaIvaSubsecuentes= new ArrayList<String>();
			listaIvaSubsecuentes.add("Iva Subsecuentes");
			List<String> listaPrimaNetaSubsecuentes= new ArrayList<String>();
			listaPrimaNetaSubsecuentes.add("Prima Neta Subsecuentes");
			
			List<String> listaDerechos = new ArrayList<String>();
			List<String> listaSegAutoPNeta = new ArrayList<String>();
			List<String> listaSegAutoIva = new ArrayList<String>();
			
			listaDerechos.add("Derechos");
			listaSegAutoPNeta.add("Prima Neta");
			listaSegAutoIva.add("Iva");

			FmatfTCatSeguroVidaPlazo seguroVida = null;
			Long plazoSeguroVida=null;
			Float montoVidaEdad= new Float (montoSeguroVida);
			
			if("MULTIANUAL".equals(tipoSeguro)){
				plazoSeguroVida = new Long(plazo);
			}else if("ANUAL".equals(tipoSeguro)){
				plazoSeguroVida = new Long(12);
			}else{
				plazoSeguroVida = new Long(12);
			}
			
//			CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.MONTO_SEGURO_VIDA);
			seguroVida = (FmatfTCatSeguroVidaPlazo)siafaManejador.findById(plazoSeguroVida, FmatfTCatSeguroVidaPlazo.class);
			
			if(excepcionEdadVida) {
				if("MULTIANUAL".equals(tipoSeguro)){
					//Toma el valor de exceppcion
					seguroVida.setPrimaTotal(seguroVida.getPrimaTotal70mas());
				}else {
					seguroVida.setPrimaTotal( montoVidaEdad);;;
				}
			}	
			if(montoVidaEdad ==0.0) {//Si trae cero es porque es mayor a 80 años
				seguroVida.setPrimaTotal( 0.0F);
			}
			
			if(aniosRenovacionAnticipada != null) {
				Float montoVidaAdelantado = seguroVida.getPrimaTotal() * aniosRenovacionAnticipada.floatValue();
				Float montoVidaTotalAdelantado = montoVidaAdelantado + seguroVida.getPrimaTotal();
				seguroVida.setPrimaTotal(montoVidaTotalAdelantado);
			}
			
			for (MultiCotizacionMurguiaBean dato : lista) {
				
				//errores
				String error = ("".equals(dato.getExceptionMessage())?dato.getExceptionMessage():dato.getExceptionMessage().replaceAll(",", ""));
				if("".equals(error)){
					//AseguradoraID
					String id = dato.getCompaniaId().substring(2);
 					aseguradorasID.add(id);
					//Aseguradora
					aseguradoras.add(dato.getCompaniaNombre().replace(",", ""));
					//Paquete
					listaPaquetes.add(dato.getPlan());
					//Seguro Vida
					Prospecto prospecto= multiCotizadorWsMurguiaManejador.buscaProspectoMoral(new Long(idProsOper));
					if(prospecto==null){
						if(dato.getPrimaTotal()==null)//||dato.getPrimaTotal()==0)
							listaSegVida.add("0.0");
						else
							listaSegVida.add(seguroVida.getPrimaTotal().toString());	
					}else
						listaSegVida.add("0.0");
					
					//Seguro Auto
					monto = Math.floor(dato.getPrimaTotal() * 100) / 100;
					listaSegAuto.add(monto.toString());
					//IdCotizacion
					listaidCot.add(dato.getCotizacionId().toString());
					
					monto = Math.floor(dato.getDerechoPoliza() * 100) / 100;
					listaDerechos.add(monto.toString());
					
					monto = Math.floor(dato.getPrimaNeta() * 100) / 100;
					listaSegAutoPNeta.add(monto.toString());
					
					monto = Math.floor(dato.getIva() * 100) / 100;
					listaSegAutoIva.add(monto.toString());
					
					listaAutoSubsecuentes.add((dato.getPrimaTotalSubsecuentes()==null?"0.0":dato.getPrimaTotalSubsecuentes().toString()));
					listaDerechoSubsecuentes.add((dato.getDerechoPolizaSubsecuentes()==null?"0.0":dato.getDerechoPolizaSubsecuentes().toString()));
					listaIvaSubsecuentes.add((dato.getIvaSubsecuentes()==null?"0.0":dato.getIvaSubsecuentes().toString()));
					listaPrimaNetaSubsecuentes.add((dato.getPrimaNetaSubsecuentes()==null?"0.0":dato.getPrimaNetaSubsecuentes().toString()));
					
					listaErrores.add(dato.getExceptionMessage());	
				}else{
//					aseguradoras.add(" ");
//					listaPaquetes.add(" ");
//					listaSegVida.add("0.0");
//					listaSegAuto.add(" ");
//					listaidCot.add(" ");
					listaErrores.add(dato.getCompaniaNombre().replaceAll(",", "")+":"+error);
				}
			}
			
//			if(seguroGratis){
//				//Parser.obtenerFechaSumandoMes(Parser.mkDate(Parser.shDate(new Date())),new Long(plazo));
//				vehiculosManejador.guardarSeguroGratisMontoFecha(new Long(idProsOper),prima,new Date(),Parser.obtenerFechaSumandoMes(Parser.mkDate(Parser.shDate(new Date())),new Long(plazo)));
//			}	
			Long indicador = null;
			if(seguroGratis){
				indicador = 1L;
			}else{
				indicador = 0L;
			}
			vehiculosManejador.guardarSeguroGratisMontoFecha(new Long(idProsOper),monto,new Date(),Parser.obtenerFechaSumandoMes(Parser.mkDate(Parser.shDate(new Date())),new Long(plazo)),indicador);
			
			tabla.setAseguradoras(aseguradoras);
			tabla.setPaquetes(listaPaquetes);
			tabla.setSeguroAuto(listaSegAuto);
			tabla.setSeguroVida(listaSegVida);
			tabla.setIdCotizacion(listaidCot);
			tabla.setAseguradoraID(aseguradorasID);
			
			tabla.setDerechos(listaDerechos);
			tabla.setSeguroAutoPNeta(listaSegAutoPNeta);
			tabla.setSeguroAutoIva(listaSegAutoIva);
			
			tabla.setSeguroAutoSubsecuentes(listaAutoSubsecuentes);
			tabla.setDerechoAutoSubsecuentes(listaDerechoSubsecuentes);
			tabla.setIvaAutoSubsecuentes(listaIvaSubsecuentes);
			tabla.setPrimaNetaAutoSubsecuentes(listaPrimaNetaSubsecuentes);
			
			tabla.setError(listaErrores);
			return tabla;
		} catch (ValidationException e) {
			List<String> listaError = new ArrayList<String>();
			listaError.add(e.getArgs()[0] + "");
			tabla.setError(listaError);
			return tabla;
		} catch (Exception e) {
 			e.printStackTrace();
		}
		return tabla;
	}

	/**
	 * cotizador seguro de vida
	 * 
	 * @param fnac
	 * @param mfinan
	 * @param plazo
	 * @return
	 */
	public String mkVCotiza(String fnac, double mfinan, int plazo) {
		CotizadorManejador handler = new CotizadorManejador();
		handler.getCatalogaError().setErrores(new ActionErrors());
		handler.getCatMensaje().setMensajes(new ActionMessages());
		RDatosBean calcula = new RDatosBean();
		// return handler.montoInsLife(new Long(calcula.calcAge(fnac)), new
		// Double(mfinan), new Long(plazo));
		return vehiculosManejador.montoInsLife(new Long(calcula.calcAge(fnac)),
				new Double(mfinan), new Long(plazo));
	}

	/**
	 * cotizador seguro vida solicitud de operacion
	 * 
	 * @param mfinan
	 * @param plazo
	 * @return
	 */
	public String mkVSCotiza(double mfinan, int plazo) {
		CotizadorManejador handler = new CotizadorManejador();
		handler.getCatalogaError().setErrores(new ActionErrors());
		handler.getCatMensaje().setMensajes(new ActionMessages());
		return handler.montoInsLife(new Double(mfinan), Parser
				.mkLong((String) getSession("idProsOper")), new Long(plazo));
	}

	private String[] mkSolve(int size) {
		String solve[] = new String[size];
		for (int i = 0; i < solve.length; i++) {
			solve[i] = "";
		}
		return solve;
	}

	private String[] vEnga(String tarifa, Double per, Double veng, int plazo,
			double vcar) throws FinanMadridException {
		String solve[] = mkSolve(3);
		if (!Parser.isCad(tarifa)) {
			solve[2] = "Verificar tarifa";
			return solve;
		}
		CotizadorManejador handler = new CotizadorManejador();
		handler.getCatalogaError().setErrores(new ActionErrors());
		handler.getCatMensaje().setMensajes(new ActionMessages());

		vehiculosManejador.minEng(Parser.mkLong(tarifa), new Long(plazo), per,
				veng, vcar, solve);
		// handler.minEng(Parser.mkLong(tarifa), new Long(plazo), per, veng,
		// vcar, solve);
		return solve;
	}

	public String[] vperEnga(String tarifa, double per, int plazo, double vcar)
			throws FinanMadridException {
		return vEnga(tarifa, per, null, plazo, vcar);
	}

	public String[] vcashEnga(String tarifa, double veng, int plazo, double vcar)
			throws FinanMadridException {
		return vEnga(tarifa, null, veng, plazo, vcar);
	}

	// MCHAVEZ 12/02/2014
	public List<ClaveDescripcion> mkTarifas(String tipoAuto, int year, int tpPerson) {
		// TarifasManejador handler = new TarifasManejador();
		try {
			
			Long tipoAutoL = 1L;
			if ("N".endsWith(tipoAuto)) {
				tipoAutoL = 2L;
			}
			
			CatUsuarios usuario = (CatUsuarios) getSession("ctUsr");
			return consultasTarifasManejador.consultarTarifasCotizador(tipoAutoL, (long)year, (long)tpPerson, usuario);
//			return tarifaManejador.listTar((CatUsuarios) getSession("ctUsr"), new Long(year), new Long(tpPerson), null);
		} catch (FinanMadridException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return new ArrayList<ClaveDescripcion>();
	}

	// MCHAVEZ 03/07/2019
	public List<ClaveDescripcion> mkTarifasUso(String tipoAuto, int year, int tpPerson, int ramo, int uso) {
		try {
			
			Long tipoAutoL = 1L;
			if ("N".endsWith(tipoAuto)) {
				tipoAutoL = 2L;
			}
			
			CatUsuarios usuario = (CatUsuarios) getSession("ctUsr");
			return consultasTarifasManejador.consultarTarifasCotizador(tipoAutoL, (long)year, (long)tpPerson, null, (long)ramo, (long)uso,usuario);
		} catch (FinanMadridException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return new ArrayList<ClaveDescripcion>();
	}
	
	public String infoUsuario(CatUsuarios catUsuarios) {
		Long id = null;

		if (catUsuarios == null)
			return "3315";

		Long ids = Parser.mkLong(catUsuarios.getUsuario());
		if (ids != null) {
			return ids + "";
		}

		DatosPerNiveles dpn = vehiculosManejador.getDatosFUsr(catUsuarios);
		for (Long iacura : vehiculosManejador.getParamLIds("OFICINA_ACURA")) {
			if (dpn.getCatNivel1() != null) {
				if (dpn.getCatNivel1().getId().getIdNivel1().intValue() != iacura
						.intValue()) {
					return "3315";
				} else {
//					return DataHard.getParamLong("PASS_ACURA") + "";
					return ParametrosSistema.obtenerValorLong(IndiceParametros.PASS_ACURA) + "";
				}
			} else {
				return "3315";
			}

		}

		if (id == null)
			return "3315";
		return id + "";

	}
	public String[] buscarCostoLlanta()
			throws Exception {
		try {
			String montos[] = { "", "" };
			
			String valor=simuladorManejador.buscarCostoAccesorioXId(AperturaConstantes.AccesoriosFinanciados.LLANTA_RIN.getIdAcc().intValue());
			if(!valor.isEmpty()){
				montos[0] = "";
				montos[1] =valor ;
			}else{
				montos[0] = "NO SE ENCUENTRA DEFINIDO MONTO";
				montos[1] ="" ;
			}
				
			
			return montos;
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}
	public String[] buscarCostoFunerario()
			throws Exception {
		try {
			String montos[] = { "", "" };
			
			String valor=simuladorManejador.buscarCostoAccesorioXId(AperturaConstantes.AccesoriosFinanciados.FUNERARIOS.getIdAcc().intValue());
			if(!valor.isEmpty()){
				montos[0] = "";
				montos[1] =valor ;
			}else{
				montos[0] = "NO SE ENCUENTRA DEFINIDO MONTO";
				montos[1] ="" ;
			}
				
			
			return montos;
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}
	public String[] buscarCostoCarCover()
			throws Exception {
		try {
			String montos[] = { "", "" };
			String resultado = simuladorManejador.buscarCostoAccesorioXId(AperturaConstantes.AccesoriosFinanciados.CAR_COVER.getIdAcc().intValue());
			if("0.0".equals(resultado)) {
				montos[0] = "NO SE ENCUENTRA DEFINIDO MONTO";
				montos[1] ="" ;
			}else{
				montos[0] = "";
				montos[1] =resultado;
			}
				
			return montos;
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}
	public void setVehiculosManejador(VehiculosService vehiculosManejador) {
		this.vehiculosManejador = vehiculosManejador;
	}

	public void setTarifaManejador(TarifaService tarifaManejador) {
		this.tarifaManejador = tarifaManejador;
	}

	public void setMultiCotizadorWsManejador(
			MultiCotizadorWsService multiCotizadorWsManejador) {
		this.multiCotizadorWsManejador = multiCotizadorWsManejador;
	}

	public void setMultiCotizadorWsMurguiaManejador(
			MultiCotizadorWsMurguiaService multiCotizadorWsMurguiaManejador) {
		this.multiCotizadorWsMurguiaManejador = multiCotizadorWsMurguiaManejador;
	}

	public void setSiafaManejador(SiafaService siafaManejador) {
		this.siafaManejador = siafaManejador;
	}

	public void setConsultasTarifasManejador(ConsultasTarifasService consultasTarifasManejador) {
		this.consultasTarifasManejador = consultasTarifasManejador;
	}

	public void setImpuestosManejador(ImpuestosService impuestosManejador) {
		this.impuestosManejador = impuestosManejador;
	}
	public void setAccesoriosFinanManejador(
			AccesoriosFinanService accesoriosFinanManejador) {
		this.accesoriosFinanManejador = accesoriosFinanManejador;
	}

	public void setSegurosManejador(SegurosService segurosManejador) {
		this.segurosManejador = segurosManejador;
	}
	public void setSimuladorManejador(SimuladorService simuladorManejador) {
		this.simuladorManejador = simuladorManejador;
	}

	
}
