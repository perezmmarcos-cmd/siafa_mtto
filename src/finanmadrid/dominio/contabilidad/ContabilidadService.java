package finanmadrid.dominio.contabilidad;

import java.io.InputStream;
import java.util.List;

import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.constantes.ConstantesContable.ProcesosContables;
import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.dominio.SiafaService;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.AsientosContables;
import finanmadrid.persistencia.pojo.CatGuias;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.SqlCarteraContable2;
import finanmadrid.persistencia.pojo.SqlCuentasContabilidad;

/**
 * 
 * @author amarroqu
 * 
 */
public interface ContabilidadService extends SiafaService {

	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public CatPeriodosContables findActivePeriod()  throws FinanMadridException;

	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public CatPeriodosContables lastActivePeriod()  throws FinanMadridException;

	/**
	 * 
	 * @param tx
	 * @param pattern
	 * @return
	 * @throws FinanMadridException
	 */
	public List<CatGuias> getGuia(Transaccion tx, GuiableOperacion pattern) throws FinanMadridException;

	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public Contabilidad guardarContabilidad() throws FinanMadridException;
	
	/**
	 * 
	 * 
	 * @param idUsuario
	 * @return
	 * @throws FinanMadridException
	 */
	public Contabilidad guardarContabilidad(final Long idUsuario) throws FinanMadridException;

	/**
	 * 
	 * @param guiableList
	 * @param direccionContable
	 * @param transaccionesArray
	 * @throws FinanMadridException
	 */
//	public void ejecutarGeneradorContabilidad(final List<GuiableOperacion> guiableList, final DireccionContable direccionContable, final Long... transaccionesArray) throws FinanMadridException;
	
	/**
	 * 
	 * @param contabilidad
	 * @param guiableList
	 * @param direccionContable
	 * @param transaccionesArray
	 * @throws FinanMadridException
	 */
//	public void ejecutarGeneradorContabilidad(final Contabilidad contabilidad, final List<GuiableOperacion> guiableList, final DireccionContable direccionContable, final Long... transaccionesArray) throws FinanMadridException;
	
	/**
	 * 
	 * @param guiableOperacion
	 * @param direccionContable
	 * @param transaccionesArray
	 * @throws FinanMadridException
	 */
	public void ejecutarGeneradorContabilidad(GuiableOperacion guiableOperacion, final DireccionContable direccionContable, final Long... transaccionesArray) throws FinanMadridException;

	/**
	 * 
	 * @param contabilidad
	 * @param guiableOperacion
	 * @param direccionContable
	 * @param transaccionesArray
	 * @throws FinanMadridException
	 */
	public void ejecutarGeneradorContabilidad(final Contabilidad contabilidad, final GuiableOperacion guiableOperacion, final DireccionContable direccionContable, final Long... transaccionesArray) throws FinanMadridException;
	
	/**
	 * 
	 * @param contabilidad
	 * @param guia
	 * @param guiableOperacion
	 * @param idTipoReferencia
	 * @param direccionContable
	 * @throws FinanMadridException
	 */
	public void ejecutarGeneradorContabilidad(final Contabilidad contabilidad, final GuiableOperacion guiableOperacion, final DireccionContable direccionContable, final List<CatGuias> guia) throws FinanMadridException;


	/**
	 * Regresa un objeto SqlCuentasContabilidad que contiene las cuentas
	 * contbles de capital, interes e IVA de una operación
	 * 
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlCuentasContabilidad consultarCuentasContables(final Long idOper) throws FinanMadridException;

	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlCuentasContabilidad> consultarOperacionesInconsistentes(final Long cveEstatus) throws FinanMadridException;

	/**
	 * 
	 * @param idUsuario
	 * @param idOper
	 * @param procesosContables
	 * @throws FinanMadridException
	 */
	public void ejecutarReverso(final Long idUsuario, final Long idOper,final ProcesosContables... procesosContables) throws FinanMadridException;
	
	/**
	 * 
	 * @param contabilidad
	 * @param asientosContablesList
	 * @throws FinanMadridException
	 */
	public void ejecutarReverso(Contabilidad contabilidad, List<AsientosContables> asientosContablesList) throws FinanMadridException;
	/**
	 * guarda individual asiento normal
	 * @param contabilidad
	 * @param idCuenta
	 * @param tipoReferencia
	 * @param idTransaccion
	 * @param importeDinero
	 * @param naturaleza
	 * @param reciboConta
	 * @param idOper
	 * @param referencia
	 * @param reverso
	 * @param subidentificador
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void guardarAsientoIndividual(Contabilidad contabilidad, String idCuenta, String tipoReferencia, String idTransaccion,
			String importeDinero, String naturaleza, String reciboConta, Long idOper, String referencia,
			String reverso,String subidentificador, Long idUsuario) throws FinanMadridException;
	/**
	 * 
	 * @param idContableEliminar
	 * @param idUsuario
	 * @return
	 * @throws FinanMadridException
	 */
	public String eliminarAsiento(Long idContableEliminar, Long idUsuario) throws FinanMadridException;
	/**
	 * guarda individual asiento para saneamiento fallidos
	 * @param idCuentaSaneaFallidos
	 * @param tipoReferencia
	 * @param importeDinero
	 * @param naturaleza
	 * @param reciboConta
	 * @param referencia
	 * @param reverso
	 * @param idTransaccion
	 * @param idSubidentificador
	 * @param idOper
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void guardarSaneamientoFallidos(Long idCuentaSaneaFallidos,String tipoReferencia
			,String importeDinero,String naturaleza, String reciboConta, String referencia, String reverso,Long idTransaccion, Long idSubidentificador
			,Long idOper,  Long idUsuario) throws FinanMadridException;
	/**
	 * guarda individual asiento para saneamiento vigentes y vencidos
	 * @param idCuentaSaneaFallidos
	 * @param tipoReferencia
	 * @param importeDinero
	 * @param naturaleza
	 * @param reciboConta
	 * @param referencia
	 * @param reverso
	 * @param idTransaccion
	 * @param idSubidentificador
	 * @param idOper
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void guardarSaneamientoVigentesVencidos(Long idCuentaSaneaFallidos,String tipoReferencia
			,String importeDinero,String naturaleza, String reciboConta, String referencia, String reverso,Long idTransaccion, Long idSubidentificador
			,Long idOper,  Long idUsuario) throws FinanMadridException;

	/**
	 * guarda individual asiento para saneamiento liquidados
	 * @param idCuentaSaneaLiquidados
	 * @param tipoReferencia
	 * @param importeDinero
	 * @param naturaleza
	 * @param reciboConta
	 * @param referencia
	 * @param reverso
	 * @param idTransaccion
	 * @param idSubidentificador
	 * @param idOper
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void guardarSaneamientoLiquidados(Long idCuentaSaneaLiquidados,String tipoReferencia
			,String importeDinero,String naturaleza, String reciboConta, String referencia, String reverso,Long idTransaccion, Long idSubidentificador
			,Long idOper,  Long idUsuario) throws FinanMadridException;
	/**
	 * guarda masivo de saneamiento para liquidados
	 * @param idOperElimina
	 * @param idUsuario
	 * @return
	 * @throws FinanMadridException
	 */
	public String eliminarSaneamientoLiquidadosMasivo(String idOperElimina,  Long idUsuario, String cuentasElimina) throws FinanMadridException;
	/**
	 * guarda masivo de saneamiento para fallidos
	 * @param idOperElimina
	 * @param idUsuario
	 * @return
	 * @throws FinanMadridException
	 */
	public String eliminarSaneamientoFallidosMasivo(String idOperElimina,  Long idUsuario, String cuentasElimina) throws FinanMadridException;
	
	/**
	 * guarda masivo de saneamiento para vigentes y vencidos
	 * @param idOperElimina
	 * @param idUsuario
	 * @return
	 * @throws FinanMadridException
	 */
	public String eliminarSaneamientoVigentesVencidosMasivo(String idOperElimina,  Long idUsuario, String cuentasElimina) throws FinanMadridException;
	
	/**
	 * 
	 * @param nombreArchivo
	 * @param contenido
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void guardarVentaCarteraConfiguracionGeneral(String nombreArchivo, InputStream contenido, Long idUsuario) throws FinanMadridException;

	/**
	 * 
	 * @param idPropietario
	 * @param descripcion
	 * @throws FinanMadridException
	 */
	public void guardarPropietarioVentaCartera(final Long idPropietario, final String descripcion)throws FinanMadridException;
	
	/**
	 * 
	 * @param idPropietario
	 * @param descripcion
	 * @throws FinanMadridException
	 */
	public void guardarEditarNombrePropietario(final Long idPropietario, final String descripcion)throws FinanMadridException;
	
	/**
	 * 
	 * @param idPropietario
	 * @throws FinanMadridException
	 */
	public void guardarPropietarioParametros(final Long idPropietario)throws FinanMadridException;
	
	/**
	 * 
	 * @throws FinanMadridException
	 */
	public void guardarReversoVentaCartera()throws FinanMadridException;
	
	/**
	 * 
	 * @throws FinanMadridException
	 */
	public void eliminarCongeladoHistoricoReportesVentaCartera()throws FinanMadridException;
	
	/**
	 * 
	 * @param cuentasContratoList
	 * @param idPeriodo
	 * @param propietario
	 * @throws FinanMadridException
	 */
	public void guardarCongeladoHistoricoReportesVentaCarterafinal(final List<SqlCarteraContable2> cuentasContratoList, final Long idPeriodo, final Long[ ] propietario)throws FinanMadridException;
	
	/**
	 * 
	 * @param idPropietario
	 * @throws FinanMadridException
	 */
	public void eliminarPropietario(final Long idPropietario)throws FinanMadridException;

}
