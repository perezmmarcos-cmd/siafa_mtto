/**
 * 
 */
package finanmadrid.dominio.originacion;

import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.ArchivoUtil;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.fmm.sc.ftp.FTPUtil;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.ConstantesContable;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.expedientes.ExpedientesService;
import finanmadrid.dominio.serverClients.ws.ServerClientLocator;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.ext.pojo.VwLayoutPagosProv;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.originacion.OperacionesPagadasSqlFilter;
import finanmadrid.persistencia.filters.originacion.OperacionesPedientesPagoSqlFilter;
import finanmadrid.persistencia.filters.originacion.PagoAgenciasLayoutSqlFilter;
import finanmadrid.persistencia.pojo.ArchivoPago;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlFormatoPago;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * @author AMARROQUIN
 * @since  20190325
 */
@SuppressWarnings("unchecked")
public class PagoOperacionesManejador extends SiafaManejador implements PagoOperacionesService {
	private static final Log log = LogFactory.getLog(PagoOperacionesManejador.class);
	
	private FilterService filterService;
	private ServerClientLocator serverClientLocator;
	private ExpedientesService expedientesManejador;
	private BitacoraFormatoPagoService bitacoraFormatoPagoManejador;
	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.originacion.PagoOperacionesService#consultaOperacionesPendientes(java.lang.Long)
	 */
	@Override
	public SqlFormatoPago consultaOperacionPendiente(final Long idOper) throws FinanMadridException {
		log.debug("Consultando operació a pagar...");
		try {
			SqlFilter sqlFilter = new OperacionesPedientesPagoSqlFilter(idOper);
			sqlFilter.setUniqueOperation(UniqueOperation.single());
			SqlFormatoPago formatoPago = (SqlFormatoPago) filterService.getUniqueResultBySqlFilter(sqlFilter);
			return formatoPago;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consutar operación a pagar");
		}
	}
	
	/* (non-Javadoc)
	 * @see finanmadrid.dominio.originacion.activacion.PagoOperacionesService#consultaOperaciones()
	 */
	@Override
	public List<SqlFormatoPago> consultaOperacionesPendientes(final String contrato, final String cliente, final Long oficina) throws FinanMadridException {
		log.debug("Consultando operaciones a pagar...");
		try {
			SqlFilter sqlFilter = new OperacionesPedientesPagoSqlFilter(contrato, cliente, oficina);
			List<SqlFormatoPago> lista = (List<SqlFormatoPago>) filterService.findBySqlFilter(sqlFilter);
			return lista;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consutar operaciones a pagar");
		}
	}
	
	
	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.originacion.PagoOperacionesService#consultaOperacionesPagadas(java.lang.String, java.lang.String, java.lang.Long)
	 */
	@Override
	public List<SqlFormatoPago> consultaOperacionesPagadas(final String contrato, final String cliente, final Long oficina) throws FinanMadridException {
		log.debug("Consultando operaciones a pagar...");
		try {
			SqlFilter sqlFilter = new OperacionesPagadasSqlFilter(contrato, cliente, oficina);
			List<SqlFormatoPago> lista = (List<SqlFormatoPago>) filterService.findBySqlFilter(sqlFilter);
			return lista;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consutar operaciones a pagar");
		}
	}
	
	/* (non-Javadoc)
	 * @see finanmadrid.dominio.originacion.activacion.PagoOperacionesService#ejecutarRegresoOperacion(java.lang.Long, java.lang.String)
	 */
	@Override
	public void ejecutarRegresoOperacion(Long idProsOper, Long idRechazo, String comentarios) throws FinanMadridException {
		log.debug("Regresando operacion...");
		try {
		
			
			
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al regresar operacion");
		}
	}

	/* (non-Javadoc)
	 * @see finanmadrid.dominio.originacion.activacion.PagoOperacionesService#generarLayoutPago(java.lang.Long[])
	 */
	@Override
	public void generarLayoutPagoBancomer(Long... idProsOper) throws FinanMadridException {
		log.debug("Generando layout de pago...");
		try {
			String patron = "dd-MM-yyyy";
			SimpleDateFormat formato = new SimpleDateFormat(patron);
			
			List<VwLayoutPagosProv> pagosBancomer = consultaOperacionesPagoAgencias("BBVA",idProsOper);
			if (!pagosBancomer.isEmpty()) {
				
				String nombreArchivo = formato.format(new Date())+"PagoProveedorBBVA";
				StringBuilder registro = new StringBuilder(LayoutTxtPagoProveedores.generarLayoutBancomer(pagosBancomer));
				String pathParam = ParametrosSistema.obtenerValor(IndiceParametros.PATH_ARCHIVOS_PAGOS_PROVEEDORES);
				ArchivoUtil.generarArchivoTxt(pathParam, nombreArchivo, registro);

//				FTPUtil.enviarArchivoFTP(SingleCatParametros.getPathDirectorioPagoProveedores(), formato.format(new Date())+nombreArchivo, 1);
				
				InputStream input = null;
				try {
					input = ArchivoUtil.obtenerInputStream(pathParam, nombreArchivo+ ".txt");
					FTPUtil.enviarArchivoFTP(pathParam, nombreArchivo, 1);			
					//FtpSClient ftpServiceClient = (FtpSClient) serverClientLocator.getService(Servicios.PAGO_PROVEEDOR, TipoServicio.FTP,ProveedorServicio.CIBANCO);
					//ftpServiceClient.enviarArchivo("Proveedores", nombreArchivo+ ".txt", input);
					
//					SftpSClient ftpServiceClient = (SftpSClient) serverClientLocator.getService(Servicios.PAGO_PROVEEDOR, TipoServicio.SFTP, ProveedorServicio.CIBANCO);
//					ftpServiceClient.enviarArchivo("Proveedores", nombreArchivo+ ".txt", input);
					
					
				} finally {
					if (input != null) {
						input.close();
					}
				}
			}
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar layout de pago");
		}

	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.originacion.PagoOperacionesService#generarLayoutPagoInterbancario(java.lang.Long[])
	 */
	@Override
	public void generarLayoutPagoInterbancario(Long... idProsOper) throws FinanMadridException {
		log.debug("Generando layout de pago Interbancario...");
		try {
			String patron = "dd-MM-yyyy";
			SimpleDateFormat formato = new SimpleDateFormat(patron);
			
			List<VwLayoutPagosProv> pagosInterbancario = consultaOperacionesPagoAgencias("INTER",idProsOper);
			if (!pagosInterbancario.isEmpty()){
				String nombreArchivo = formato.format(new Date())+"PagoProveedorInterbancario_Localizador_Diario";
				
				StringBuilder registro = new StringBuilder(LayoutTxtPagoProveedores.generarLayoutInterbancario(pagosInterbancario));
				String pathParam = ParametrosSistema.obtenerValor(IndiceParametros.PATH_ARCHIVOS_PAGOS_PROVEEDORES);
				ArchivoUtil.generarArchivoTxt(pathParam, nombreArchivo, registro);
//				FTPUtil.enviarArchivoFTP(SingleCatParametros.getPathDirectorioPagoProveedores(), formato.format(new Date())+nombreArchivo, 1);
				
				InputStream input = null;
				try {
					input = ArchivoUtil.obtenerInputStream(pathParam, nombreArchivo+ ".txt");
					FTPUtil.enviarArchivoFTP(pathParam, nombreArchivo, 1);					
					//FtpSClient ftpServiceClient = (FtpSClient) serverClientLocator.getService(Servicios.PAGO_PROVEEDOR, ProveedorServicio.CIBANCO);
					//ftpServiceClient.enviarArchivo("Proveedores", nombreArchivo+ ".txt", input);
				} finally {
					if (input != null) {
						input.close();
					}
				}
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar layout de pago Interbancario");
		}

	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.originacion.PagoOperacionesService#generarLayoutPagoInterbancario(java.lang.Long[])
	 */
	@Override
	public void generarLayoutPagoCibInterbancario(Long... idProsOper) throws FinanMadridException {
		log.debug("Generando layout de pago Interbancario...");
		try {
			String patron = "dd-MM-yyyy";
			SimpleDateFormat formato = new SimpleDateFormat(patron);
			
			List<VwLayoutPagosProv> pagosInterbancario = consultaOperacionesPagoAgencias("CIB",idProsOper);
			if (!pagosInterbancario.isEmpty()){
//				String nombreArchivo = formato.format(new Date())+"PagoProveedorInterbancario_Localizador_Diario";
				
				String nombreArchivo = "O_1000038268";
				
				StringBuilder registro = new StringBuilder(LayoutTxtPagoProveedores.generaRegistrosCibancoInter(pagosInterbancario));
				String pathParam = ParametrosSistema.obtenerValor(IndiceParametros.PATH_ARCHIVOS_PAGOS_PROVEEDORES);
//				ArchivoUtil.generarArchivoTxt(pathParam, nombreArchivo, registro);
				ArchivoUtil.generarArchivoCsv(pathParam, nombreArchivo, registro);
//				FTPUtil.enviarArchivoFTP(SingleCatParametros.getPathDirectorioPagoProveedores(), formato.format(new Date())+nombreArchivo, 1);
				
				InputStream input = null;
				try {
					input = ArchivoUtil.obtenerInputStream(pathParam, nombreArchivo+ ".csv");
					FTPUtil.enviarArchivoFTPCsv(pathParam, nombreArchivo, 1);					
					//FtpSClient ftpServiceClient = (FtpSClient) serverClientLocator.getService(Servicios.PAGO_PROVEEDOR, ProveedorServicio.CIBANCO);
					//ftpServiceClient.enviarArchivo("Proveedores", nombreArchivo+ ".txt", input);
				} finally {
					if (input != null) {
						input.close();
					}
				}
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar layout de pago Interbancario");
		}

	}
	/**
	 * 
	 * @param nombreArchivo
	 * @param usuario
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void guardarPago(String directorio, String nombreArchivo, final CatUsuarios usuario) throws FinanMadridException, ValidationException {
		try {
			
			InputStream ios = ArchivoUtil.obtenerInputStream(directorio, nombreArchivo);
			int tamanio = ArchivoUtil.obtenerTamanioArchivo(ios);
			
			String nombreSinExtencion = ArchivoUtil.removeExtension(nombreArchivo);
			
			Long idOper = Parser.mkLong(nombreSinExtencion);
			
			if (idOper == null) {
				throw new ValidationException("El nombre del archivo no corresponde con el estandar #####.pdf ");
			}
		    
			guardarPago(idOper, nombreArchivo, ios, tamanio, usuario);
		
		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;
		} catch (ArchivoException e) {
			throw new FinanMadridException(e,"error.general",e.getMessage());
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al guardar comprobante de pago " + nombreArchivo);
		}
		
	}
	
	
	/* (non-Javadoc)
	 * @see finanmadrid.dominio.originacion.activacion.PagoOperacionesService#guardarPago(java.lang.Long, java.lang.String, java.io.InputStream)
	 */
	@Override
	public void guardarPago(Long idOper, String nombreArchivo, InputStream inputStream, final int tamanioArchivo, final CatUsuarios usuario) throws FinanMadridException, ValidationException {
		log.debug("Guardando pago de operación "+idOper+"...");
		try {
			
			if(StringUtils.isBlank(nombreArchivo)) {
				throw new ValidationException("error.validacion", "Nombre de archivo vacio");
			}
			
			if(Parser.validarNombreArchivo(nombreArchivo)) {
				throw new ValidationException("error.validacion", "Nombre de archivo con caracteres invalidos");
			}
			
			if(idOper == null) {
				throw new ValidationException("msgErr.noAllData");
			}
			
		    String numeroContrato = (String) findUniqueByProperty(UniqueOperation.max("numeroContrato"), "idOper", idOper, Operaciones.class);
		    
		    if (StringUtils.isBlank(numeroContrato)) {
				throw new ValidationException("error.validacion", "No se encontró contrato con folio "+idOper);
			}
			
			Long idProsOper = (Long) findUniqueByProperty(UniqueOperation.max("prospectoOperaciones.idProsOper"), "idOper", idOper, Operaciones.class);
			Long cveStatus = (Long) findUniqueByProperty(UniqueOperation.max("prospectoOperaciones.idProsOper"), "idOper", idOper, ProspectoOperaciones.class);
			
			if(!EstatusOperacion.IMPRESO.getClave().equals(cveStatus)) {
				throw new ValidationException("msg.noStatus");
			}
			
			bitacoraFormatoPagoManejador.guardarEstatusPagado(idProsOper, usuario.getIdUsuario());
			
			try {
				
//				ArchivoUtil.escribirArchivo(DOWNLOAD_LOCATION, oper.getNumeroContrato() + ".pdf", file);
				
				// Llena el bean con el nombre y la ruta del archivo
				ArchivoPago beanArchivo = new ArchivoPago();
				beanArchivo.setIdOper(idOper);
				beanArchivo.setIdProsOper(idProsOper);
				beanArchivo.setArchivo(numeroContrato + ".pdf" );
				beanArchivo.setRuta(ParametrosSistema.obtenerValor(IndiceParametros.DOWNLOAD_LOCATION));
				guardar(beanArchivo);
				
//				expedientesManejador.guardarExpediente(client.getIdProsOper()+"", client.getRfc(), nombreArchivo, file, AperturaConstantes.CATEGORIA_DOCUMENTO_L, usuario, tamanioArchivo);
			
			} finally {
				if (inputStream != null) {
					inputStream.close();
				}
			}

		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al guardar pago de operacion " + idOper);
		} 
		
	}
	
	
	private List<VwLayoutPagosProv> consultaOperacionesPagoAgencias(String origen, Long... idProsOper) throws FinanMadridException {
		log.debug("Consultando operaciones para paga agencias.");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesContable.LOCALIZADOR_OPERA_INDIVIDUAL);

			SqlFilter sqlFilter =  new PagoAgenciasLayoutSqlFilter(origen,idProsOper,catParametros.getValor());
			return  (List<VwLayoutPagosProv>) filterService.findBySqlFilter(sqlFilter );
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "al consultar operaciones para pago angencias.," + e.getMessage());
		}
	}
	

	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
	public void setServerClientLocator(ServerClientLocator serverClientLocator) {
		this.serverClientLocator = serverClientLocator;
	}

	public void setExpedientesManejador(ExpedientesService expedientesManejador) {
		this.expedientesManejador = expedientesManejador;
	}

	public void setBitacoraFormatoPagoManejador(BitacoraFormatoPagoService bitacoraFormatoPagoManejador) {
		this.bitacoraFormatoPagoManejador = bitacoraFormatoPagoManejador;
	}

}
