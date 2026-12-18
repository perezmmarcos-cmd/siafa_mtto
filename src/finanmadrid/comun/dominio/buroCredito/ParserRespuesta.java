package finanmadrid.comun.dominio.buroCredito;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.beanutils.PropertyUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.dominio.buroCredito.autenticacion.elementos.Etiqueta;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementos.SegmentoSalida;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementos.TiposEtiquetaSegmento;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta.ConsultasEfectuadasVO;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta.CuentasVO;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta.DeclaracionesdelConsumidorVO;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta.DomicilioVO;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta.EmpleoVO;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta.HawkAlertHIVO;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta.NombreVO;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta.RespuestaReporteVO;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta.ResumenCuentasVO;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta.ResumendelExpedienteVO;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta.ScoreVO;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AutorizacionesConstantes.CamposRespuesta;
import finanmadrid.constantes.AutorizacionesConstantes.FormaPago;
import finanmadrid.constantes.AutorizacionesConstantes.FrecuenciaPagos;
import finanmadrid.constantes.AutorizacionesConstantes.TiposMonedaBuro;
import finanmadrid.exceptions.ValidationException;

public abstract class ParserRespuesta {
	private static final Log log = LogFactory.getLog(ParserRespuesta.class);
	private static final int LONGITUD_ETIQUETA = 2;
	private static final int LONGITUD_VALOR = 2;
	private static final StringBuffer cadenaRespuesta = new StringBuffer("");

	private static Etiqueta obtenerCampo() {
		Etiqueta etiqueta = new Etiqueta();
		etiqueta.setEtiquetaCampo(obtenerEtiqueta());
		etiqueta.setValor(obtenerValor());
		return etiqueta;
	}

	private static Etiqueta obtenerCampo(int lenght) {
		Etiqueta etiqueta = new Etiqueta();
		etiqueta.setEtiquetaCampo(obtenerEtiqueta());
		etiqueta.setValor(obtenerValor(lenght));
		return etiqueta;
	}

	private static String obtenerEtiqueta() {
		String cadena = new String();
		try {
			cadena = cadenaRespuesta.substring(0, LONGITUD_ETIQUETA);
			truncaCadena(LONGITUD_ETIQUETA);
			return cadena;
		} catch (Exception e) {
			return "";
		}
	}

	private static int obtenerLongitudValor() {
		String cadena = new String();
		try {
			cadena = cadenaRespuesta.substring(0, LONGITUD_ETIQUETA);
			truncaCadena(LONGITUD_VALOR);
			return Integer.parseInt(cadena);
		} catch (Exception e) {
			return 0;
		}
	}

	private static String obtenerValor() {
		int longitudValor = obtenerLongitudValor();
		String cadena = new String();
		try {
			cadena = cadenaRespuesta.substring(0, longitudValor);
			truncaCadena(longitudValor);
			return cadena;
		} catch (Exception e) {
			return "";
		}
	}

	private static String obtenerValor(int lenght) {
		int longitudValor = lenght;
		String cadena = new String();
		try {
			cadena = cadenaRespuesta.substring(0, longitudValor);
			truncaCadena(longitudValor);
			return cadena;
		} catch (Exception e) {
			return "";
		}
	}

	private static void truncaCadena(int caracteres) {
		try {
			cadenaRespuesta.delete(0, caracteres);
		} catch (Exception e) {

		}
	}

	private static List<SegmentoSalida> parsearRespuestaCorrecta(String respuesta) {
		// Asignar cadena de respuesta a variable estatica
		cadenaRespuesta.delete(0, cadenaRespuesta.length());
		cadenaRespuesta.append(respuesta);

		List<SegmentoSalida> segmentos = new ArrayList<SegmentoSalida>();
		int lenghtEtiqueta = 0;

		// Omitir parseo de segmento encabezado (INTL)
		cadenaRespuesta.delete(0, 49);

//		System.out.println("CADENA SIN ENCABEZADO: " + cadenaRespuesta);

		TiposEtiquetaSegmento tipoEtiquetaSegmento;
		String segmentoActual = "";
		String segmentoAnterior = "";
		int ocurrencia = 0;
		int ocurrenciaSegmento;
		Etiqueta etiqueta;
		while (cadenaRespuesta.length() > 0) {
			if (lenghtEtiqueta > 0) {
				etiqueta = obtenerCampo(lenghtEtiqueta + 2);
				lenghtEtiqueta = 0;
			} else {
				etiqueta = obtenerCampo();
			}

			// Codigo para tratamiento de SEGMETOS
			try {
				tipoEtiquetaSegmento = TiposEtiquetaSegmento.valueOf(etiqueta.getEtiquetaCampo());
				segmentoAnterior = segmentoActual;
				segmentoActual = etiqueta.getEtiquetaCampo();
				if (segmentoActual.equals(segmentoAnterior)) {
					if (ocurrencia <= tipoEtiquetaSegmento.totalOcurrencias()) {
						SegmentoSalida segmentoSalida = new SegmentoSalida();
						segmentoSalida.setTipoEtiquetaSegmento(tipoEtiquetaSegmento);
						segmentos.add(segmentoSalida);
						ocurrencia++;
					} else {
						throw new IllegalArgumentException("Etiqueta invalida");
					}
				} else {
					SegmentoSalida segmentoSalida = new SegmentoSalida();
					segmentoSalida.setTipoEtiquetaSegmento(tipoEtiquetaSegmento);
					if (etiqueta.getEtiquetaCampo().equals("CR")) {
						lenghtEtiqueta = Integer.valueOf(etiqueta.getValor());
					}
					segmentos.add(segmentoSalida);
					ocurrencia = 1;
				}
			} catch (IllegalArgumentException e) {
				tipoEtiquetaSegmento = null;
			}

			ocurrenciaSegmento = 0;
			for (SegmentoSalida segmento : segmentos) {
				if (segmentoActual.equals(segmento.getTipoEtiquetaSegmento().etiquetaSegmento())) {
					if (tipoEtiquetaSegmento == TiposEtiquetaSegmento.ES) {
						Etiqueta etiquetaSalida = new Etiqueta();
						etiquetaSalida.setEtiquetaCampo("ES");
						etiquetaSalida.setValor(cadenaRespuesta.toString());
						segmento.getEtiquetasLista().add(etiquetaSalida);
						break;
					} else {
						ocurrenciaSegmento++;
						if (ocurrencia == ocurrenciaSegmento) {
							segmento.setEtiqueta(etiqueta);
							segmento.getEtiquetasLista().add(etiqueta);
							break;
						}
					}
				}
			}

			if (tipoEtiquetaSegmento == TiposEtiquetaSegmento.ES) {
				break;
			}

		}
		log.debug(cadenaRespuesta);
//		System.out.println();
		return segmentos;
	}

	public static RespuestaReporteVO parsea(String respuesta) throws ValidationException{
		RespuestaReporteVO vo = new RespuestaReporteVO();
		int cont = 0;
		
		try {
			if (respuesta.startsWith("INTL")) {
				List<SegmentoSalida> segmentos = parsearRespuestaCorrecta(respuesta);
				for (SegmentoSalida segmento : segmentos) {
					
					
					switch (TiposEtiquetaSegmento.valueOf(segmento.getTipoEtiquetaSegmento().etiquetaSegmento())) {
					case PN:
						NombreVO nombre = new NombreVO();
						for (Etiqueta etiqueta : segmento.getEtiquetasLista()) {
							ParserRespuesta.setPropiedad(nombre, segmento.getTipoEtiquetaSegmento().etiquetaSegmento(), etiqueta);
						}
						vo.setNombre(nombre);
						break;
					case PA:
						DomicilioVO domicilio = new DomicilioVO();
						for (Etiqueta etiqueta : segmento.getEtiquetasLista()) {
							ParserRespuesta.setPropiedad(domicilio, segmento.getTipoEtiquetaSegmento().etiquetaSegmento(), etiqueta);
						}
						vo.getDirecciones().add(domicilio);
						break;
					case PE:
						EmpleoVO empleo = new EmpleoVO();
						for (Etiqueta etiqueta : segmento.getEtiquetasLista()) {
							ParserRespuesta.setPropiedad(empleo, segmento.getTipoEtiquetaSegmento().etiquetaSegmento(), etiqueta);
						}
						vo.getEmpleos().add(empleo);
						break;
					case TL:
						CuentasVO cuenta = new CuentasVO();
						for (Etiqueta etiqueta : segmento.getEtiquetasLista()) {
							ParserRespuesta.setPropiedad(cuenta, segmento.getTipoEtiquetaSegmento().etiquetaSegmento(), etiqueta);
						}
						vo.getCuentas().add(cuenta);
						break;
					case IQ:
						ConsultasEfectuadasVO consultasEfectuadas = new ConsultasEfectuadasVO();
						for (Etiqueta etiqueta : segmento.getEtiquetasLista()) {
							ParserRespuesta.setPropiedad(consultasEfectuadas, segmento.getTipoEtiquetaSegmento().etiquetaSegmento(), etiqueta);
						}
						vo.getConsultas().add(consultasEfectuadas);
						break;
					case RS:
						ResumendelExpedienteVO resumen = new ResumendelExpedienteVO();
						for (Etiqueta etiqueta : segmento.getEtiquetasLista()) {
							ParserRespuesta.setPropiedad(resumen, segmento.getTipoEtiquetaSegmento().etiquetaSegmento(), etiqueta);
						}
						vo.getResumenes().add(resumen);
						break;
					case HI:
						HawkAlertHIVO hawkAlertHIVO = new HawkAlertHIVO();
						for (Etiqueta etiqueta : segmento.getEtiquetasLista()) {
							ParserRespuesta.setPropiedad(hawkAlertHIVO, segmento.getTipoEtiquetaSegmento().etiquetaSegmento(), etiqueta);
						}
						vo.getHawkAlerHI().add(hawkAlertHIVO);
						break;
					case HR:
						HawkAlertHIVO hawkAlertHIVO2 = new HawkAlertHIVO();
						for (Etiqueta etiqueta : segmento.getEtiquetasLista()) {
							ParserRespuesta.setPropiedad(hawkAlertHIVO2, segmento.getTipoEtiquetaSegmento().etiquetaSegmento(), etiqueta);
						}
						vo.getHawkAlerHI().add(hawkAlertHIVO2);
						break;
					case CR:
						DeclaracionesdelConsumidorVO declaracion = new DeclaracionesdelConsumidorVO();
						for (Etiqueta etiqueta : segmento.getEtiquetasLista()) {
							ParserRespuesta.setPropiedad(declaracion, segmento.getTipoEtiquetaSegmento().etiquetaSegmento(), etiqueta);
						}
						vo.setDeclaracion(declaracion);
						break;
					case SC:
						ScoreVO score = new ScoreVO();
						for (Etiqueta etiqueta : segmento.getEtiquetasLista()) {
							if(etiqueta.getEtiquetaCampo() != null){
								if(etiqueta.getEtiquetaCampo().length() > 0){
							
									int codigo =ParserRespuesta.setPropiedad(score, segmento.getTipoEtiquetaSegmento().etiquetaSegmento(), etiqueta);
									//vo.getScores().add(score);
									if(codigo == 1){
										cont++;
									}
									if(cont==1000){
										System.out.println("CADENA_REPETIDA_BC_SCORE "+respuesta);
									}
									
								}else{
									throw new ValidationException("error.validacion","Etiqueta Score Vacia: "+respuesta);
								}	
							}else{
								throw new ValidationException("error.validacion","Etiqueta Score Vacia: "+respuesta);
								
							}


							
							
						}
						vo.getScores().add(score);
						break; 
					case ES:
						for (Etiqueta etiqueta : segmento.getEtiquetasLista()) {
							if (etiqueta.getEtiquetaCampo().equals("ES")) {
								vo.setNumeroControlBuro(obtenerDato(etiqueta.getValor()));
							}
						}
						break;
					default:
						System.out.println("No existe el segmento");
						break;
					}
				}

				// Formar historico de pagos
				for (CuentasVO cuenta : vo.getCuentas()) {
					ParserRespuesta.calculoDeCamposHistorico(cuenta);
				}

				// Formar resumen de cuentas
				vo.setResumenCuentasPesos(getResumenesCuentas(vo.getCuentas(), TiposMonedaBuro.MX));
				vo.setResumenCuentasDolares(getResumenesCuentas(vo.getCuentas(), TiposMonedaBuro.US));
				vo.setResumenCuentasUnidadesInversion(getResumenesCuentas(vo.getCuentas(), TiposMonedaBuro.UD));

			} else if (respuesta.contains("NO AUTENTICADO")) {
				System.out.println("Persona no autenticada");
			} else if (respuesta.startsWith("ERRR")) {
				System.out.println("Error en consulta a buro.");
			}
			
			
		} catch (ValidationException e) {
			throw e;
		}
	
		return vo;
	}
	
	/**
	 * 
	 * @param segmento
	 * @return
	 */
	private static String obtenerDato(String segmento) {
		int longitud = Parser.mkInteger(segmento.substring(2, 4)); 
		return segmento.substring(4, 4 + longitud);
	}
	

	private static int setPropiedad(Object objeto, String segmento, Etiqueta etiqueta) {
		int respuesta =0;
		try {
			
			if (PropertyUtils.getPropertyType(objeto, CamposRespuesta.valueOf(segmento + etiqueta.getEtiquetaCampo()).propiedad()).equals(Date.class)) {
				PropertyUtils.setProperty(objeto, CamposRespuesta.valueOf(segmento + etiqueta.getEtiquetaCampo()).propiedad(), Parser.mkDate(etiqueta.getValor(), "ddMMyyyy"));
			} else if (PropertyUtils.getPropertyType(objeto, CamposRespuesta.valueOf(segmento + etiqueta.getEtiquetaCampo()).propiedad()).equals(Integer.class)) {
				PropertyUtils.setProperty(objeto, CamposRespuesta.valueOf(segmento + etiqueta.getEtiquetaCampo()).propiedad(), Parser.mkInteger(etiqueta.getValor()));
			} else {
				PropertyUtils.setProperty(objeto, CamposRespuesta.valueOf(segmento + etiqueta.getEtiquetaCampo()).propiedad(), etiqueta.getValor());
			}
			return respuesta;
			
		} catch (Exception e) {
			log.warn("Warning; parseando respuesta de buró; SEGMENTO: " + segmento + ", ETIQUETA: " + etiqueta.getEtiquetaCampo() + ", VALOR: " + etiqueta.getValor());
			return 1;
		}
	}

	/**
	 * 
	 * @param cuentas
	 * @param tipoMoneda
	 * @return
	 */
	private static List<ResumenCuentasVO> getResumenesCuentas(List<CuentasVO> cuentas, TiposMonedaBuro tipoMoneda) {

		Map<FormaPago, ResumenCuentasVO> cuentasMop = new HashMap<FormaPago, ResumenCuentasVO>();
		ResumenCuentasVO resumenTotal = new ResumenCuentasVO("Tot:");
		for (CuentasVO cuenta : cuentas) {
			if (tipoMoneda.getSimbolos().contains(cuenta.getClaveMoneda())) {
					
				FormaPago formaPago = FormaPago.getByDescripcion(cuenta.getFormadePagoMOPActual());								
				if (formaPago != null) {
					ResumenCuentasVO resumenCuenta = cuentasMop.get(formaPago);
					if (resumenCuenta == null) {
						resumenCuenta = new ResumenCuentasVO(formaPago.getClave());
						cuentasMop.put(formaPago, resumenCuenta);
					}					
					if (cuenta.getFechadeCierre() == null) {
						resumenCuenta.addNumeroDeCuentasAbiertas(1);
						resumenTotal.addNumeroDeCuentasAbiertas(1);
						
						resumenCuenta.addLimiteDeCuentasAbiertas(toInt(cuenta.getLimitedeCredito()));
						resumenTotal.addLimiteDeCuentasAbiertas(toInt(cuenta.getLimitedeCredito()));
						
						resumenCuenta.addMaximoDeCuentasAbiertas(toInt(cuenta.getCreditoMaximo()));
						resumenTotal.addMaximoDeCuentasAbiertas(toInt(cuenta.getCreditoMaximo()));
						
						resumenCuenta.addSaldoActualDeCuentasAbiertas(toInt(cuenta.getSaldoActual()));
						resumenTotal.addSaldoActualDeCuentasAbiertas(toInt(cuenta.getSaldoActual()));
						
						resumenCuenta.addMontoDeCuentasAbiertas(toInt(cuenta.getSaldoVencido()));
						resumenTotal.addMontoDeCuentasAbiertas(toInt(cuenta.getSaldoVencido()));
						
						
						Double factor = FrecuenciaPagos.getFactor(cuenta.getIdFrecuenciadePagos());
						Integer montoAPagar = toInt(cuenta.getMontoaPagar());
						if (factor != null) {
							montoAPagar = Long.valueOf(Math.round(montoAPagar *  factor)).intValue();
						} 
						
						resumenCuenta.addPagoARealizarDeCuentasAbiertas(montoAPagar);
						resumenTotal.addPagoARealizarDeCuentasAbiertas(montoAPagar);
						
					} else {
						resumenCuenta.addNumeroDeCuentasCerradas(1);
						resumenTotal.addNumeroDeCuentasCerradas(1);
						
						resumenCuenta.addLimiteDeCuentasCerradas(toInt(cuenta.getLimitedeCredito()));
						resumenTotal.addLimiteDeCuentasCerradas(toInt(cuenta.getLimitedeCredito()));
						
						resumenCuenta.addMaximoDeCuentasCerradas(toInt(cuenta.getCreditoMaximo()));
						resumenTotal.addMaximoDeCuentasCerradas(toInt(cuenta.getCreditoMaximo()));
						
						resumenCuenta.addSaldoActualDeCuentasCerradas(toInt(cuenta.getSaldoActual()));
						resumenTotal.addSaldoActualDeCuentasCerradas(toInt(cuenta.getSaldoActual()));
						
						resumenCuenta.addMontoDeCuentasCerradas(toInt(cuenta.getSaldoVencido()));
						resumenTotal.addMontoDeCuentasCerradas(toInt(cuenta.getSaldoVencido()));
						
					}
				}
			}
		}
		
		List<ResumenCuentasVO> resumenList = null;
		
		if (!cuentasMop.isEmpty()) {
			resumenList = new ArrayList<ResumenCuentasVO>(cuentasMop.values());				
			resumenList.add(resumenTotal);
		}
		
		return resumenList;
	}
	

	private static CuentasVO calculoDeCamposHistorico(CuentasVO cuenta) {
		int iMes;
		int iAnio;
		int iInicioSegmento;
		int iFinalSegmento;

		Date dFechaUno;
		Calendar cal;

		String sHistoricoPagos;
		String sMesesHistoricoPagos;

		sHistoricoPagos = cuenta.getHistoricodePagos();
		if (sHistoricoPagos == null) {
			return cuenta;
		}

		if (cuenta.getFechaRecientedelHistoricodePagos() != null) {
			dFechaUno = cuenta.getFechaRecientedelHistoricodePagos();
		} else {
			dFechaUno = new Date();
		}

		cal = Calendar.getInstance();

		cal.setTime(dFechaUno);
		iMes = cal.get(Calendar.MONTH);
		iAnio = cal.get(Calendar.YEAR);

		sMesesHistoricoPagos = "DNOSAJJMAMFE";

		if (iMes == 11)
			sMesesHistoricoPagos = sMesesHistoricoPagos + sMesesHistoricoPagos;
		else {
			sMesesHistoricoPagos = sMesesHistoricoPagos.substring(11 - iMes, sMesesHistoricoPagos.length()) + sMesesHistoricoPagos + sMesesHistoricoPagos.substring(0, 11 - iMes);
		}

		iInicioSegmento = 0;

		iFinalSegmento = (iMes + 1) < sHistoricoPagos.length() ? (iMes + 1) : sHistoricoPagos.length();
		cuenta.setHistoricoPagosUno(sHistoricoPagos.substring(iInicioSegmento, iFinalSegmento));
		cuenta.setMesesUnoHistoricoPagos(sMesesHistoricoPagos.substring(iInicioSegmento, iFinalSegmento));
		cuenta.setAnioUnoHistoricoPagos(String.valueOf(iAnio));

		iInicioSegmento = iFinalSegmento;
		iFinalSegmento = (iFinalSegmento + 12) < sHistoricoPagos.length() ? (iFinalSegmento + 12) : sHistoricoPagos.length();
		cuenta.setHistoricoPagosDos(sHistoricoPagos.substring(iInicioSegmento, iFinalSegmento));
		cuenta.setMesesDosHistoricoPagos(sMesesHistoricoPagos.substring(iInicioSegmento, iFinalSegmento));
		cuenta.setAnioDosHistoricoPagos(String.valueOf(iAnio - 1));

		if (iFinalSegmento != 24) {
			iInicioSegmento = iFinalSegmento;
			iFinalSegmento = sHistoricoPagos.length();
			cuenta.setHistoricoPagosTres(sHistoricoPagos.substring(iInicioSegmento, iFinalSegmento));
			cuenta.setMesesTresHistoricoPagos(sMesesHistoricoPagos.substring(iInicioSegmento, iFinalSegmento));
			cuenta.setAnioTresHistoricoPagos(String.valueOf(iAnio - 2));
		} else {
			cuenta.setHistoricoPagosTres("");
			cuenta.setMesesTresHistoricoPagos("");
			cuenta.setAnioTresHistoricoPagos(String.valueOf(iAnio - 2));
		}

		return cuenta;
	}

	private static int toInt(String num) {
		if (num == null || num.trim().equals(""))
			return 0;
		try {
			String strNumero = num.replace('+', ' ').trim();
			strNumero = strNumero.replace('-', ' ').trim();
			return Integer.parseInt(strNumero);
		} catch (Exception e) {
			return 0;
		}

	}
}
