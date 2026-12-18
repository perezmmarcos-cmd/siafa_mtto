package org.fmm.logger.impl;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.dao.SiafaDAO;
import org.fmm.logger.LoggerNiveles;
import org.fmm.logger.LoggerNivelesConf;
import org.fmm.logger.LoggerPaquetesConf;
import org.fmm.logger.LoggerProcesosConf;

import finanmadrid.exceptions.FinanMadridException;

/**
 * Fabrica de objetos de tipo Logger
 * 
 * @author AMARROQUIN
 * 
 * @version 1.0.0 
 * @since 2015/10/22 
 * 
 */
@SuppressWarnings("unchecked")
public class LoggerNivelesFactory {
	private final static Log log = LogFactory.getLog(LoggerNivelesFactory.class); 
	
	private SiafaDAO siafaDAO;

	public LoggerNiveles construirLogger() throws FinanMadridException {
		try {
			LoggerNiveles logger = LoggerNiveles.getInstance(consultarNiveles(), consultarPaquetes(), consultarProcesos());		
			return logger;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al construir Logger Finanmadrid");
		}
	}
	
	private List<LoggerNivelesConf> consultarNiveles() throws FinanMadridException {
		List<LoggerNivelesConf> nivelesList = new ArrayList<LoggerNivelesConf>();
		try {
			nivelesList = (List<LoggerNivelesConf>) siafaDAO.findAll(LoggerNivelesConf.class);
		} catch (Exception e) {
			log.warn(e.getLocalizedMessage());
		}
		return nivelesList;
	}
	
	private List<LoggerPaquetesConf> consultarPaquetes() throws FinanMadridException {
		List<LoggerPaquetesConf> paquetesList = new ArrayList<LoggerPaquetesConf>();
		try {
			paquetesList = (List<LoggerPaquetesConf>) siafaDAO.findAll(LoggerPaquetesConf.class);
		} catch (Exception e) {
			log.warn(e.getMessage());
		}
		
		return paquetesList;
	}
	
	private List<LoggerProcesosConf> consultarProcesos() throws FinanMadridException {
		List<LoggerProcesosConf> procesosList = new ArrayList<LoggerProcesosConf>();
		try {
			procesosList = (List<LoggerProcesosConf>) siafaDAO.findAll(LoggerProcesosConf.class);
		} catch (Exception e) {
			log.warn(e.getMessage());
		}
		return procesosList;
		
//		return (List<LoggerProcesosConf>) siafaDAO.findAll(LoggerProcesosConf.class);
	}

	public void setSiafaDAO(SiafaDAO siafaDAO) {
		this.siafaDAO = siafaDAO;
	}
	

}
