 package finanmadrid.dominio.procesos.contables;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.constantes.ConstantesContable.TraspasosFallidos;
import finanmadrid.constantes.ConstantesContable.TraspasosLiquidados;
import finanmadrid.constantes.ConstantesContable.TraspasosVencidos;
import finanmadrid.constantes.ConstantesContable.TraspasosVigentes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.SqlCuentasContabilidad;

/**
 * 
 * @author amarroqu
 * 
 */
public class TraspasosContablesManejador extends SiafaManejador implements TraspasosContablesService {
	private static Log log = LogFactory.getLog(TraspasosContablesManejador.class);

	private ContabilidadService contabilidadManejador;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.contables.TraspasosContablesService#ejecutarTraspasoContable(java.lang.Long, java.lang.Long[])
	 */
	@Override
	public void ejecutarTraspasoContable(final Long cveStatus, final Long... idOper) throws FinanMadridException {
		log.debug("Guardando traspaso contable...");
		try {
			if (idOper != null && idOper.length > 0) {
				Contabilidad contabilidad = contabilidadManejador.guardarContabilidad();
				if (TraspasosLiquidados.isLiquidado(cveStatus)) {
					ejecutarTraspasosLiquidados(contabilidad,idOper);
				} else if (TraspasosVencidos.isVencido(cveStatus)) {
					ejecutarTraspasoVencidoVigente(contabilidad, idOper);
				} else if (TraspasosVigentes.isVigente(cveStatus)) {
					ejecutarTraspasoVigenteVencido(contabilidad, idOper);
				} else if (TraspasosFallidos.isFallido(cveStatus)) {
					ejecutarTraspasosContableFallidos(contabilidad,idOper);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("procesos.cambioEstatus.err.ejTraspaso");
		}
	}
	
	@Override
	public void ejecutarTraspasosLiquidados(final Long... idOperArray) throws FinanMadridException {
		try {
			Contabilidad contabilidad = contabilidadManejador.guardarContabilidad();
			ejecutarTraspasosLiquidados(contabilidad, idOperArray);
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException();
		}
	}

	private void ejecutarTraspasosLiquidados(Contabilidad contabilidad, final Long... idOperArray) throws FinanMadridException {
		try {
			if (idOperArray != null && idOperArray.length > 0) {
				for (int i = 0; i < idOperArray.length; i++) {
					SqlCuentasContabilidad sqlCuentasContables = contabilidadManejador.consultarCuentasContables(idOperArray[i]);
					contabilidadManejador.ejecutarGeneradorContabilidad(contabilidad,sqlCuentasContables, DireccionContable.ORDINARIO, Transaccion.AJUSTE_LIQUIDADOS.getId());
				}
			}
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException();
		}
	}
	
	@Override
	public void ejecutarTraspasoVigenteVencido(final Long... idOperArray) throws FinanMadridException {
		try {
			Contabilidad contabilidad = contabilidadManejador.guardarContabilidad();
			ejecutarTraspasoVigenteVencido(contabilidad, idOperArray);
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException();
		}
	}
	
	
	private void ejecutarTraspasoVigenteVencido(Contabilidad contabilidad, final Long... idOperArray) throws FinanMadridException {
		try {
			for (Long idOper : idOperArray) {
				SqlCuentasContabilidad sqlCuentasContables = contabilidadManejador.consultarCuentasContables(idOper);
				contabilidadManejador.ejecutarGeneradorContabilidad(contabilidad, sqlCuentasContables, DireccionContable.ORDINARIO, Transaccion.TRAS_VENNOEX_VIGNOEX.getId(),Transaccion.TRAS_VIGEX_VENEX.getId());
			}
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException();
		}
	}
	
	public void ejecutarTraspasoVigenteVencido(Long idOper, GuiableOperacion guiable) throws FinanMadridException {
		try {
			if (idOper != null) {
				contabilidadManejador.ejecutarGeneradorContabilidad(guiable, DireccionContable.ORDINARIO,  Transaccion.TRAS_VIGNOEX_VENNOEX.getId(),Transaccion.TRAS_VIGEX_VENEX.getId());
			}
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException();
		}
	}
	
	
	@Override
	public void ejecutarTraspasoVencidoVigente(final Long... idOperArray) throws FinanMadridException {
		try {
			Contabilidad contabilidad = contabilidadManejador.guardarContabilidad();
			ejecutarTraspasoVencidoVigente(contabilidad, idOperArray);
		} catch (Exception e) {
			throw new FinanMadridException();
		}
	}
	
	private void ejecutarTraspasoVencidoVigente(final Contabilidad contabilidad, final Long... idOperArray) throws FinanMadridException {
		try {
			for (Long idOper : idOperArray) {
				SqlCuentasContabilidad sqlCuentasContables = contabilidadManejador.consultarCuentasContables(idOper);
				contabilidadManejador.ejecutarGeneradorContabilidad(contabilidad, sqlCuentasContables, DireccionContable.ORDINARIO, Transaccion.TRAS_VIGEX_VENEX.getId(), Transaccion.TRAS_VIGNOEX_VENNOEX.getId());
			}
		} catch (Exception e) {
			throw new FinanMadridException();
		}
	}
	
	public void ejecutarTraspasoVencidoVigente(Long idOper, GuiableOperacion guiable) throws FinanMadridException {
		try {
				contabilidadManejador.ejecutarGeneradorContabilidad(guiable, DireccionContable.ORDINARIO, Transaccion.TRAS_VENNOEX_VIGNOEX.getId(), Transaccion.TRAS_VIGEX_VENEX.getId());
		} catch (Exception e) {
			throw new FinanMadridException();
		}
	}

	public void ejecutarTraspasoVencidoNoExToVencidoExigible(final Long idOper, final GuiableOperacion guiable) throws FinanMadridException {
		try {
				contabilidadManejador.ejecutarGeneradorContabilidad(guiable, DireccionContable.ORDINARIO, Transaccion.TRAS_VIGN_VIGE.getId());		} catch (FinanMadridException e) {
		} catch (Exception e) {
			throw new FinanMadridException();
		}
	}
	
	public void ejecutarTraspasoVigenteNoExToVigenteExigible(final Long idOper, final GuiableOperacion guiable) throws FinanMadridException {
		try {
				contabilidadManejador.ejecutarGeneradorContabilidad(guiable, DireccionContable.ORDINARIO, Transaccion.TRAS_VENNOEX_VENEX.getId());
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException();
		}
	}
	
	@Override
	public void ejecutarTraspasosContableFallidos(final Long... idOperArray) throws FinanMadridException {
		try {
			Contabilidad contabilidad = contabilidadManejador.guardarContabilidad();
			ejecutarTraspasosContableFallidos(contabilidad, idOperArray);
		} catch (Exception e) {
			throw new FinanMadridException();
		}
	}
	
	private void ejecutarTraspasosContableFallidos(final Contabilidad contabilidad, final Long... idOperArray) throws FinanMadridException {
		try {
			for (Long idOper : idOperArray) {
				SqlCuentasContabilidad sqlCuentasContables = contabilidadManejador.consultarCuentasContables(idOper);
				contabilidadManejador.ejecutarGeneradorContabilidad(contabilidad,sqlCuentasContables, DireccionContable.ORDINARIO, Transaccion.AJUSTE_FALLIDOS.getId());	
			}			
		} catch (Exception e) {
			throw new FinanMadridException();
		}
	}

	
	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}

}
