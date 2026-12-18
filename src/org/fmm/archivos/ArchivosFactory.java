package org.fmm.archivos;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.excel.ArchivoXlsHoja;
import org.fmm.archivos.excel.GeneradorExcel;
import org.fmm.archivos.excel.LectorExcel;
import org.fmm.archivos.texto.ArchivoTxt;
import org.fmm.archivos.texto.LectorTexto;
import org.fmm.dao.SiafaDAO;

import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.dominio.procesos.ProcesosActivosService;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * Fabrica de objetos de tipo Lector
 * 
 * @author MCHAVEZ
 * 
 * @version 1.0.0 2017/05/16 
 * 
 */

@SuppressWarnings({ "unchecked", "rawtypes" })
public class ArchivosFactory {

	private final static Log log = LogFactory.getLog(ArchivosFactory.class);
	
	private SiafaDAO siafaDAO;
	private ArchivosService archivosManejador;
	protected ProcesosActivosService procesosActivosManejador;
	protected FilterService filterService;
	
	/**
	 * 
	 * @return
	 * @throws ArchivoException
	 */
	public GeneradorExcel construirGeneradorExcel() throws ArchivoException {
		try {
			List<ArchivoXlsHoja> lista = consultarArchivosExcel();
			log.info("Construyendo Generador Excel con "+lista.size()+" instancias");
			GeneradorExcel generadorExcel = GeneradorExcel.getInstance(filterService, procesosActivosManejador,lista);		
			return generadorExcel;
			
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al construir Lector Excel Finanmadrid");
		}
	}
	
	
	/**
	 * 
	 * @return
	 * @throws ArchivoException
	 */
	public LectorExcel construirLectorExcel() throws ArchivoException {
		
		try {
			List<ArchivoXlsHoja> lista = consultarArchivosExcel();
			log.info("Construyendo Lector Excel con "+lista.size()+" instancias");
			LectorExcel lectorExcel = new LectorExcel(lista,archivosManejador);		
			return lectorExcel;
			
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al construir Lector Excel Finanmadrid");
		}
	}
	
	/**
	 * 
	 * @return
	 * @throws ArchivoException
	 */
	public LectorTexto construirLectorTexto() throws ArchivoException {
		try {
			List<ArchivoTxt> lista = consultarArchivosTexto();
			log.info("Construyendo Lector Texto con "+lista.size()+" instancias");
			LectorTexto lectorTexto = new LectorTexto(lista,archivosManejador);		
			return lectorTexto;
			
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al construir Lector Texto Finanmadrid");
		}
	}
	
	private List<ArchivoXlsHoja> consultarArchivosExcel(){
		return (List<ArchivoXlsHoja>) siafaDAO.findAll(ArchivoXlsHoja.class);
	}

	private List<ArchivoTxt> consultarArchivosTexto(){
		return (List<ArchivoTxt>) siafaDAO.findAll(ArchivoTxt.class);
	}
	
	public void setSiafaDAO(SiafaDAO siafaDAO) {
		this.siafaDAO = siafaDAO;
	}

	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}

	public void setProcesosActivosManejador(ProcesosActivosService procesosActivosManejador) {
		this.procesosActivosManejador = procesosActivosManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}
