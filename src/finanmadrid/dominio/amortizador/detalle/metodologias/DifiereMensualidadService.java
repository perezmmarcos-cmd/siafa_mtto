package finanmadrid.dominio.amortizador.detalle.metodologias;

import java.io.InputStream;
import java.util.Date;
import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.SqlDatosOperacion;
import finanmadrid.persistencia.pojo.VwFechaPeriodoConta;
import finanmadrid.persistencia.pojo.amortizacion.SqlReciboDetalle;
import finanmadrid.persistencia.pojo.amortizacion.SqlReciboIncremento;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface DifiereMensualidadService {

	
//	void guardarFechasDiferidasV2(Operaciones operacion, VwFechaPeriodoConta peridoActivo,int meses) throws FinanMadridException;
	
	public Long procesarContratos (String nombreArchivo, InputStream contenido, Long idUsuario) throws FinanMadridException;
	void guardarFechasDiferidas(Operaciones operacion,VwFechaPeriodoConta peridoActivo, int meses) throws FinanMadridException;
	public String verificarFechasDiferidas(Long operacion) throws FinanMadridException ;
	public void ejecutarDatos( Long idOper,int recibo, int meses, boolean ajustaCont) throws FinanMadridException ;
	public SqlDatosOperacion  consultarCapitalCobrado(Long idOPer,Long recibo)throws FinanMadridException ;
	public SqlReciboIncremento consultaIncrementosSeguros(Long idOper, Long numeroRecibo) throws FinanMadridException ;
}

