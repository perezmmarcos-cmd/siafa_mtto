package finanmadrid.dominio.autorizaciones;

import java.util.Date;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.AutorizacionesConstantes.TipoScoring;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.enums.TipoPersonaFisica;
import finanmadrid.persistencia.pojo.CatClavesBanxico;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatFtCatTipoScoring;
import finanmadrid.persistencia.pojo.FmatFtControlScoring;
import finanmadrid.persistencia.pojo.FmatFtEstatusAnalisis;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;

public class CreditoManejador extends SiafaManejador implements CreditoService {
	private static final Log log = LogFactory.getLog(CreditoManejador.class);

	@Override
	public void guardarCreditoBitacora(Long idProsOper, Long tipoModulo, Long tipoAccion) throws FinanMadridException {

//		@SuppressWarnings("unused")
//		List<FmatfTBitCredito> alist = (List<FmatfTBitCredito>) findByProperties(FmatfTBitCredito.class, "prospectoOperaciones.idProsOper = ? ",idProsOper);
//
//		FmatfTBitCredito fmatfTBitCredito = new FmatfTBitCredito();
//		fmatfTBitCredito.setFecha(new Date());
//		fmatfTBitCredito.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
//		fmatfTBitCredito.setFmatfTCatModulosCredito(new FmatfTCatModulosCredito(tipoModulo));
//		fmatfTBitCredito.setFmatfTCatAccionCredito(new FmatfTCatAccionCredito(tipoAccion));
//		insertar(fmatfTBitCredito);
	}
	
	@Override
	public void guardarTipoPersonaFisica(Long idPersona,Integer tipoPersonaFisica,Long claveBanxico, Long idProsOper) throws FinanMadridException {
		log.debug("guardarTipoPersonaFisica...");
		try {
			Fisicas fisicas =(Fisicas) findUniqueByProperties(Fisicas.class, "idPersona = ?",  idPersona);
			if (fisicas != null) {
					if(tipoPersonaFisica.equals(TipoPersonaFisica.PF.getId())) {
						fisicas.setActividad(TipoPersonaFisica.PF.getId());
						fisicas.setCatClavesBanxico(null);
					}else if(tipoPersonaFisica.equals(TipoPersonaFisica.PFAE.getId())) {
						fisicas.setActividad(TipoPersonaFisica.PFAE.getId());
						fisicas.setCatClavesBanxico(new CatClavesBanxico(claveBanxico));
					}
					guardar(fisicas);
			}
			
			if(idProsOper != null) {
					 Prospecto prospecto =(Prospecto) findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and statusActivo = 'S' and id.catAccesorios.tipoAccesorio = 8 and id.catRoles.idRol = 8 ",  idProsOper);
					 prospecto.setStatusActivo("N");
					 guardar(prospecto);
			}
			
			if(idProsOper != null) {
				 ProspectoOperaciones prospectoOperaciones =(ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",  idProsOper);
				 prospectoOperaciones.setCatStatusOperacion(new CatStatusOperacion(EstatusOperacion.PARCIAL.getClave()));
				 guardar(prospectoOperaciones);
			}

			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarTipoPersonaFisica");
		}
	}
	
	@Override
	public void guardarTipoScoring(Long idProsOper,Long idTipoScoring) throws FinanMadridException {
		log.debug("guardarTipoPersonaFisica...");
		try {
			
			  if(TipoScoring.SCORING_SUBPRIME_2022_11_01.getClave().equals(idTipoScoring)) {
				  FmatFtControlScoring fmatFtControlScoring = (FmatFtControlScoring) findUniqueByProperties(FmatFtControlScoring.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
				  if(fmatFtControlScoring != null) {
					  eliminar(fmatFtControlScoring);
				  }

			  }else if(TipoScoring.SCORING_SUBPRIME_2024_06_18.getClave().equals(idTipoScoring)) {
				  FmatFtControlScoring fmatFtControlScoring = (FmatFtControlScoring) findUniqueByProperties(FmatFtControlScoring.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
				  if(fmatFtControlScoring != null) {
					  fmatFtControlScoring.setFmatFtCatTipoScoring(new FmatFtCatTipoScoring(idTipoScoring));
					  guardar(fmatFtControlScoring);
				  }else {
					  FmatFtControlScoring fmatFtControlScoringNuevo = new FmatFtControlScoring();
					  fmatFtControlScoringNuevo.setFecha(new Date());
					  fmatFtControlScoringNuevo.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
					  fmatFtControlScoringNuevo.setFmatFtCatTipoScoring(new FmatFtCatTipoScoring(idTipoScoring));
					  guardar(fmatFtControlScoringNuevo);
				  }
			  }
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarTipoScoring");
		}
	}
	
	
	public void guardarMontoMaximoPagosFijosCalculadora(final Double montoMaximo) throws FinanMadridException {
		log.debug("guardarMontoMaximoPagosFijosCalculadora...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_MONTO_MAXIMO_PAGOS_FIJOS);
			catParametros.setValor(montoMaximo.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarMontoMaximoPAgosFijos");
		}
	}
	
	public void guardarHistoricoMopsCalculadora(final Long numeroMops) throws FinanMadridException {
		log.debug("guardarHistoricoMopsCalculadora...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_HISTORICO_MOP);
			catParametros.setValor(numeroMops.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarHistoricoMopsCalculadora");
		}
	}
	
	public void guardarHistoricoMopsCalculadoraPagosFijos(final Long numeroMopsPagosFijos) throws FinanMadridException {
		log.debug("guardarHistoricoMopsCalculadoraPagosFijos...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_HISTORICO_MOP_PAGOS_FIJOS);
			catParametros.setValor(numeroMopsPagosFijos.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarHistoricoMopsCalculadoraPagosFijos");
		}
	}
	
	public void guardarHistoricoMopsCalculadoraPlazoMinimo(final Long plazoMinimo) throws FinanMadridException {
		log.debug("guardarHistoricoMopsCalculadoraPlazoMinimo...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_PLAZO_MINIMO);
			catParametros.setValor(plazoMinimo.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarHistoricoMopsCalculadoraPlazoMinimo");
		}
	}
	
	public void guardarHistoricoMopsCalculadoraPlazoMaximo(final Long plazoMaximo) throws FinanMadridException {
		log.debug("guardarHistoricoMopsCalculadoraPlazoMaximo...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_PLAZO_MAXIMO);
			catParametros.setValor(plazoMaximo.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarHistoricoMopsCalculadoraPlazoMaximo");
		}
	}
	
	public void guardarHistoricoMopsCalculadoraMesesLaboral(final Long mesesLaboral) throws FinanMadridException {
		log.debug("guardarHistoricoMopsCalculadoraMesesLaboral...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_MESES_LABORAL);
			catParametros.setValor(mesesLaboral.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarHistoricoMopsCalculadoraMesesLaboral");
		}
	}
	
	public void guardarHistoricoMopsCalculadoraBcScore(final Long bcScore) throws FinanMadridException {
		log.debug("guardarHistoricoMopsCalculadoraBcScore...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_BC_SCORE);
			catParametros.setValor(bcScore.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarHistoricoMopsCalculadoraBcScore");
		}
	}
	
	public void guardarHistoricoMopsCalculadoraCapacidadPago(final Double capacidadPago) throws FinanMadridException {
		log.debug("guardarHistoricoMopsCalculadoraCapacidadPago...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_CAPACIDAD_DE_PAGO);
			catParametros.setValor(capacidadPago.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarHistoricoMopsCalculadoraCapacidadPago");
		}
	}
	
	public void guardarHistoricoMopsCalculadoraAniosMinimo(final Long aniosMinimo) throws FinanMadridException {
		log.debug("guardarHistoricoMopsCalculadoraAniosMinimo...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_ANIOS_MINIMO);
			catParametros.setValor(aniosMinimo.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarHistoricoMopsCalculadoraAniosMinimo");
		}
	}
	
	public void guardarHistoricoMopsCalculadoraAniosMaximo(final Long aniosMaximo) throws FinanMadridException {
		log.debug("guardarHistoricoMopsCalculadoraAniosMaximo...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_ANIOS_MAXIMO);
			catParametros.setValor(aniosMaximo.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarHistoricoMopsCalculadoraAniosMaximo");
		}
	}
	
	public void guardarHistoricoMopsCalculadoraMesesDomi(final Long mesesDomi) throws FinanMadridException {
		log.debug("guardarHistoricoMopsCalculadoraMesesDomi...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_MESES_DOMICIILIO);
			catParametros.setValor(mesesDomi.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarHistoricoMopsCalculadoraMesesDomi");
		}
	}
	
	
	
	
	
	
	
	public void guardarHistoricoMontoMaximoRule1(final Double montoMaximo) throws FinanMadridException {
		log.debug("guardarHistoricoMontoMaximoRule1...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_MONTO_MAXIMO_RULE_1);
			catParametros.setValor(montoMaximo.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarHistoricoMontoMaximoRule1");
		}
	}
	/*
	public void guardarHistoricoEngancheMinimoRule2(final Double engancheMinimo) throws FinanMadridException {
		log.debug("guardarHistoricoEngancheMinimoRule2...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_ENGANCHE_MINIMO_RULE_2);
			catParametros.setValor(engancheMinimo.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarHistoricoEngancheMinimoRule2");
		}
	}
	
	public void guardarHistoricoMontoFinanciarRule2(final Double montoFinanciar) throws FinanMadridException {
		log.debug("guardarHistoricoMontoFinanciarRule2...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_MONTO_FINANCIAR_RULE_2);
			catParametros.setValor(montoFinanciar.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarHistoricoMontoFinanciarRule2");
		}
	}
	
	public void guardarHistoricoEngancheMinimoRule3(final Double engancheMinimo) throws FinanMadridException {
		log.debug("guardarHistoricoEngancheMinimoRule3...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_ENGANCHE_MINIMO_RULE_3);
			catParametros.setValor(engancheMinimo.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarHistoricoEngancheMinimoRule3");
		}
	}
	
	public void guardarHistoricoMontoFinanciarRule3(final Double montoFinanciar) throws FinanMadridException {
		log.debug("guardarHistoricoMontoFinanciarRule3...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_MONTO_FINANCIAR_RULE_3);
			catParametros.setValor(montoFinanciar.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarHistoricoMontoFinanciarRule3");
		}
	}
	
	public void guardarHistoricoEngancheMinimoRule4(final Double engancheMinimo) throws FinanMadridException {
		log.debug("guardarHistoricoEngancheMinimoRule4...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_ENGANCHE_MINIMO_RULE_4);
			catParametros.setValor(engancheMinimo.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarHistoricoEngancheMinimoRule4");
		}
	}
	
	public void guardarHistoricoMontoFinanciarRule4(final Double montoFinanciar) throws FinanMadridException {
		log.debug("guardarHistoricoMontoFinanciarRule4...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_MONTO_FINANCIAR_RULE_4);
			catParametros.setValor(montoFinanciar.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarHistoricoMontoFinanciarRule4");
		}
	}
	*/
	public void guardarHistoricoEngancheMinimoAval(final Double engancheMinimo) throws FinanMadridException {
		log.debug("guardarHistoricoEngancheMinimoAval...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_ENGANCHE_MINIMO_AVAL);
			catParametros.setValor(engancheMinimo.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarHistoricoEngancheMinimoAval");
		}
	}
	
	public void guardarHistoricoEngancheMinimoRule5(final Double engancheMinimo) throws FinanMadridException {
		log.debug("guardarHistoricoEngancheMinimoRule5...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_ENGANCHE_MINIMO_RULE_5);
			catParametros.setValor(engancheMinimo.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarHistoricoEngancheMinimoRule5");
		}
	}
	
	public void guardarHistoricoMopsCalculadoraMesesLaboralSinBc(final Long mesesLaboral) throws FinanMadridException {
		log.debug("guardarHistoricoMopsCalculadoraMesesLaboralSinBc...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_MESES_LABORAL_SIN_BC);
			catParametros.setValor(mesesLaboral.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarHistoricoMopsCalculadoraMesesLaboralSinBc");
		}
	}
	
	public void guardarHistoricoMopsCalculadoraClienteSubprime(final Long cuantosClientes) throws FinanMadridException {
		log.debug("guardarHistoricoMopsCalculadoraClienteSubprime...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_CLIENTE_SUBPRIME_VIGENTE);
			catParametros.setValor(cuantosClientes.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarHistoricoMopsCalculadoraClienteSubprime");
		}
	}
	
	/*
	public void guardarEngancheMinimoRule6(final Double engancheMinimo) throws FinanMadridException {
		log.debug("guardarEngancheMinimoRule6...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_ENGANCHE_MINIMO_RULE_6);
			catParametros.setValor(engancheMinimo.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarEngancheMinimoRule6");
		}
	}
	
	public void guardarMontoMaximoRule6(final Double montoMaximo) throws FinanMadridException {
		log.debug("guardarMontoMaximoRule6...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_MONTO_MAXIMO_RULE_6);
			catParametros.setValor(montoMaximo.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarMontoMaximoRule6");
		}
	}
	
	public void guardarEngancheMinimoRule7(final Double engancheMinimo) throws FinanMadridException {
		log.debug("guardarEngancheMinimoRule7...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_ENGANCHE_MINIMO_RULE_7);
			catParametros.setValor(engancheMinimo.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarEngancheMinimoRule7");
		}
	}
	
	public void guardarMontoMaximoRule7(final Double montoMaximo) throws FinanMadridException {
		log.debug("guardarMontoMaximoRule7...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_MONTO_MAXIMO_RULE_7);
			catParametros.setValor(montoMaximo.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarMontoMaximoRule7");
		}
	}
	
	public void guardarEngancheMinimoRule8(final Double engancheMinimo) throws FinanMadridException {
		log.debug("guardarEngancheMinimoRule8...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_ENGANCHE_MINIMO_RULE_8);
			catParametros.setValor(engancheMinimo.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarEngancheMinimoRule8");
		}
	}
	
	public void guardarMontoMaximoRule8(final Double montoMaximo) throws FinanMadridException {
		log.debug("guardarMontoMaximoRule8...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_MONTO_MAXIMO_RULE_8);
			catParametros.setValor(montoMaximo.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarMontoMaximoRule8");
		}
	}
	
	public void guardarEngancheMinimoRule9(final Double engancheMinimo) throws FinanMadridException {
		log.debug("guardarEngancheMinimoRule9...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_ENGANCHE_MINIMO_RULE_9);
			catParametros.setValor(engancheMinimo.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarEngancheMinimoRule9");
		}
	}
	
	public void guardarMontoMaximoRule9(final Double montoMaximo) throws FinanMadridException {
		log.debug("guardarMontoMaximoRule9...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_MONTO_MAXIMO_RULE_9);
			catParametros.setValor(montoMaximo.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarMontoMaximoRule9");
		}
	}
	
	public void guardarEngancheMinimoRule10(final Double engancheMinimo) throws FinanMadridException {
		log.debug("guardarEngancheMinimoRule10...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_ENGANCHE_MINIMO_RULE_10);
			catParametros.setValor(engancheMinimo.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarEngancheMinimoRule10");
		}
	}
	*/
	public void calc1AutomotrizHipotecaMopmayora3MontomaximoMayora(final Double montoMaximo) throws FinanMadridException {
		log.debug("calc1AutomotrizHipotecaMopmayora3MontomaximoMayora...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALC_1_AUTOMOTRIZ_HIPOTECA_MOPMAYORA3_MONTOMAXIMO_MAYORA);
			catParametros.setValor(montoMaximo.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error calc1AutomotrizHipotecaMopmayora3MontomaximoMayora");
		}
	}
	
	
	public void calc1RevolvPagosfijosMop97MontomaximoMayora(final Double montoMaximo) throws FinanMadridException {
		log.debug("calc1RevolvPagosfijosMop97MontomaximoMayora...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALC_1_REVOLV_PAGOSFIJOS_MOP97_MONTOMAXIMO_MAYORA);
			catParametros.setValor(montoMaximo.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error calc1RevolvPagosfijosMop97MontomaximoMayora");
		}
	}
	
	public void calc1RevolvPagosfijosMop97MontomaximoMenora(final Double montoMaximo) throws FinanMadridException {
		log.debug("calc1RevolvPagosfijosMop97MontomaximoMenora...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALC_1_REVOLV_PAGOSFIJOS_MOP97_MONTOMAXIMO_MENORA);
			catParametros.setValor(montoMaximo.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error calc1RevolvPagosfijosMop97MontomaximoMenora");
		}
	}
	
	public void calc1RevolvPagosfijosMop96MontomaximoMayora(final Double montoMaximo) throws FinanMadridException {
		log.debug("calc1RevolvPagosfijosMop96MontomaximoMayora...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALC_1_REVOLV_PAGOSFIJOS_MOP96_MONTOMAXIMO_MAYORA);
			catParametros.setValor(montoMaximo.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error calc1RevolvPagosfijosMop96MontomaximoMayora");
		}
	}
	
	public void calc1RevolvPagosfijosMop96MontomaximoMenora(final Double montoMaximo) throws FinanMadridException {
		log.debug("calc1RevolvPagosfijosMop96MontomaximoMenora...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALC_1_REVOLV_PAGOSFIJOS_MOP96_MONTOMAXIMO_MENORA);
			catParametros.setValor(montoMaximo.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error calc1RevolvPagosfijosMop96MontomaximoMenora");
		}
	}
	
	public void calc1RevolvPagosfijosMopmayor3MontomaximoMayora(final Double montoMaximo) throws FinanMadridException {
		log.debug("calc1RevolvPagosfijosMopmayor3MontomaximoMayora...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALC_1_REVOLV_PAGOSFIJOS_MOPMAYOR3_MONTOMAXIMO_MAYORA);
			catParametros.setValor(montoMaximo.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error calc1RevolvPagosfijosMopmayor3MontomaximoMayora");
		}
	}
	
	public void calcSoportePagosFijosPorcentajeEnganche(final Long porcentajeEnganche) throws FinanMadridException {
		log.debug("calcSoportePagosFijosPorcentajeEnganche...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALC_SOPORTE_PAGOS_FIJOS_PORCENTAJE_ENGANCHE);
			catParametros.setValor(porcentajeEnganche.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error calcSoportePagosFijosPorcentajeEnganche");
		}
	}
	
	public void calcValidafinalMesesLaboradosConBcscorecero(final Long mesesLaborados) throws FinanMadridException {
		log.debug("calcValidafinalMesesLaboradosConBcscorecero...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALC_VALIDAFINAL_MESES_LABORADOS_CON_BCSCORECERO);
			catParametros.setValor(mesesLaborados.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error calcValidafinalMesesLaboradosConBcscorecero");
		}
	}
	
	public void calcValidafinalMontofinanciadoMenor(final Double montoFinanciado) throws FinanMadridException {
		log.debug("calcValidafinalMontofinanciadoMenor...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALC_VALIDAFINAL_MONTOFINANCIADO_MENOR);
			catParametros.setValor(montoFinanciado.toString());
			guardar(catParametros);
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error calcValidafinalMontofinanciadoMenor");
		}
	}
	
	public void guardarAnalisisIncompleto(final Long idProsOper) throws FinanMadridException {
		log.debug("guardarAnalisisIncompleto...");
		try {
			FmatFtEstatusAnalisis fmatFtEstatusAnalisis =(FmatFtEstatusAnalisis)findUniqueByProperties(FmatFtEstatusAnalisis.class, "prospectoOperaciones.idProsOper = ?", idProsOper);
			  if(fmatFtEstatusAnalisis != null) {
				  //fmatFtEstatusAnalisis.setFecha(new Date());
				  if(fmatFtEstatusAnalisis.getIncompleto() != null) {
					  fmatFtEstatusAnalisis.setIncompleto(null);
				  }else {
					  fmatFtEstatusAnalisis.setIncompleto("INCOMPLETO");
				  }
				  
				  //fmatFtEstatusAnalisis.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				  guardar(fmatFtEstatusAnalisis);

			  }else {
				  FmatFtEstatusAnalisis fmatFtEstatusAnalisisNuevo = new FmatFtEstatusAnalisis();
				  //fmatFtEstatusAnalisisNuevo.setFecha(new Date());
				  fmatFtEstatusAnalisisNuevo.setIncompleto("INCOMPLETO");
				  fmatFtEstatusAnalisisNuevo.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				  guardar(fmatFtEstatusAnalisisNuevo);
			  }
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarAnalisisIncompleto");
		}
	}

	
}
