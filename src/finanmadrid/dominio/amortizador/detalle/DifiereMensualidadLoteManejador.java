package finanmadrid.dominio.amortizador.detalle;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.batch.LoteableService;
import org.fmm.archivos.batch.ProcesadorLote;
import org.fmm.archivos.carga.ArchivoCargado;
import org.fmm.archivos.carga.BitacoraCargaArchivo;
import org.fmm.archivos.excel.LectorExcel;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.amortizador.detalle.metodologias.DifiereMensualidadService;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.VwFechaPeriodoConta;
import finanmadrid.persistencia.servicios.FilterService;
import finanmadrid.persistencia.pojo.catalogos.BeneficiadosCOVID19;

/**
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class DifiereMensualidadLoteManejador extends SiafaManejador implements DifiereMensualidadLoteService, LoteableService {
	private static Log log = LogFactory.getLog(DifiereMensualidadLoteManejador.class);
	
	
	private FilterService filterService;
	private DifiereMensualidadService difiereMensualidadManejador;  
	private LectorExcel<BeneficiadosCOVID19> lectorExcel;
	private ArchivosService archivosManejador;
	
	/*
	 * (non-Javadoc)
	 * @see org.fmm.archivos.batch.LoteService#procesarObjecto(java.lang.Object)
	 */
	@Override
	public void procesarObjecto(Long consecutivo, Object... param) throws FinanMadridException {
		BeneficiadosCOVID19 regBeneficiado = (BeneficiadosCOVID19)param[0];
		
		BitacoraCargaArchivo bitacora = (BitacoraCargaArchivo)param[1];
		
		String contrato = regBeneficiado.getContrato();regBeneficiado.getMeses();
		
		Long idOper = null;
		if(contrato.length()>4){
			idOper = new Long(contrato.substring(contrato.length()-5));
		}
		if(idOper!=null){
			Operaciones operacion = new Operaciones(idOper);
			try{
				VwFechaPeriodoConta peridoActivo = (VwFechaPeriodoConta) findByProperty("abierto", "S", VwFechaPeriodoConta.class).get(0);
				if(peridoActivo== null)
					throw new FinanMadridException("error.general","No existe periodo activo");
				if(regBeneficiado.getMeses()==null)
					throw new FinanMadridException("error.general","Contrato " +regBeneficiado.getContrato() + "| el registro no trae numero de meses");
				else if(regBeneficiado.getMeses().trim().length()==0)
					throw new FinanMadridException("error.general","Contrato " +regBeneficiado.getContrato() + "| el registro no trae numero de meses");
				
				difiereMensualidadManejador.guardarFechasDiferidas(operacion, peridoActivo, new Integer(regBeneficiado.getMeses()).intValue());
				bitacora.sumarExito();
			}catch (FinanMadridException e) {
				bitacora.restarExito();
				Exception ex = new Exception("GENERAL - "+e.getArgs()[0]);
				bitacora.agregarMensajeError(ex, "Fila "+ consecutivo);
//				archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);
			}catch (Exception e) {
				bitacora.restarExito();
				Exception ex = new Exception("GENERAL - "+e.getLocalizedMessage());
				bitacora.agregarMensajeError(ex, "Fila "+ consecutivo);
//				archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);
			}
			
		}else {
				System.out.println("");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.BatchAmortizacionDetalleService#generarDetalleHistoricoLote(java.util.Date, java.lang.Long[], java.lang.Long[])
	 */
	@Override
	public void procesarContratos (String nombreArchivo, InputStream contenido, Long idUsuario) throws FinanMadridException {
		log.debug("Procesando generación de detalle...");;
		try {
			RegistroTiempos tiempo = new RegistroTiempos("CAMBIO DE FECHAS CONTRATOS CON BENEFICIO","GUARDAR");
			idUsuario=2686L;
			BitacoraCargaArchivo bitacora = new BitacoraCargaArchivo();
			List<BeneficiadosCOVID19> list = lectorExcel.leerExcel(ArchivosExcelHoja.BENEFICIADOS_COVID, nombreArchivo, contenido, BeneficiadosCOVID19.class, idUsuario, bitacora);
			
			ArchivoCargado 	cargaArchivo = (ArchivoCargado) findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", nombreArchivo);

			if(list.size()>0 && bitacora.getContErrores()<= 0){
				bitacora = new BitacoraCargaArchivo();
				ProcesadorLote.procesar(this, list,bitacora);	
			}
			archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);
			tiempo.imprimir();
		}catch (ArchivoException arExc){
			throw new FinanMadridException("error.general", arExc.getLocalizedMessage());
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al procesar geracion de detalle en tablas de amortizacion.");
		}
	}	
	

	public void setDifiereMensualidadManejador(
			DifiereMensualidadService difiereMensualidadManejador) {
		this.difiereMensualidadManejador = difiereMensualidadManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	public void setLectorExcel(LectorExcel<BeneficiadosCOVID19> lectorExcel) {
		this.lectorExcel = lectorExcel;
	}
	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}



	
}
