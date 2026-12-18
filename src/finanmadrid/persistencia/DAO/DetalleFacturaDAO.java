package finanmadrid.persistencia.DAO;

import java.util.List;

import finanmadrid.forms.procesos.factura.ReporteEnvioFacturas;
import finanmadrid.persistencia.pojo.ConsultaFactura;
import finanmadrid.persistencia.pojo.VwMontoFinanciado;


/**
 * 
 * @author jesusechn
 *
 */
public interface DetalleFacturaDAO {
	
	/**
	 * 
	 * @return
	 */
	public  List<?> findByContrato(String contrato,String idTipoFactura,String claseFactura,boolean fechaEmision);
	
	/**
	 * 
	 * @param idTipoFactura
	 * @param claseFactura
	 * @return
	 */
	public List<?> consultaEmisionFactura(String idTipoFactura,String claseFactura);
	
	/**
	 * 
	 * @param contrato
	 * @param fechaIni
	 * @param fechaFin
	 * @param tipoFac
	 * @param envioFactura
	 * @return
	 */
//	public List<DetFactura> getCorreo(String contrato,String fechaIni,String fechaFin,String fechaIniCobro,String fechaFinCobro,Long tipoFac,Long envioFactura,Long index,boolean paginado);
	
	
//	public Long getCountCorreo(String contrato,String fechaIni,String fechaFin,String fechaIniCobro,String fechaFinCobro,Long tipoFactura,Long envioFactura);
	/**
	 * 
	 * @param contrato
	 * @param cliente
	 * @return
	 */
	public List<ReporteEnvioFacturas> getEnviados(String contrato,String cliente);
	/**
	 * 
	 * @param periodo
	 * @return
	 */
	public List<ConsultaFactura>  getNumeroMaxReciboTablaAmortizacion();
	/**
	 * 
	 * @param idOper
	 * @return
	 */
	//public List<SqlAmortizaciones>  getVWTablaAmortizacion(Long idOper);
	/**
	 * 
	 * @param idOper
	 * @return
	 */
	public VwMontoFinanciado getMontoCredito(Long idOper);
	/**
	 * @author MCHAVEZ
	 * @param periodo
	 * @param propietario
	 * return List<ConsultaFactura>
	 * 
	 */
	public List<ConsultaFactura>  getFacturasSinCat(Long periodo, Long propietario);
}
