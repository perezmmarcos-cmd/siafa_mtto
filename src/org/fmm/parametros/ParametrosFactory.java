package org.fmm.parametros;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.dao.SiafaDAO;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatParametros;

/**
 * Fabrica de objetos de tipo Logger
 * 
 * @author AMARROQUIN
 * 
 * @version 1.0.0 
 * @since 2019/04/05 
 * 
 */
@SuppressWarnings("unchecked")
public class ParametrosFactory {
	private final static Log log = LogFactory.getLog(ParametrosFactory.class); 
	
	private SiafaDAO siafaDAO;

	public ParametrosSistema construirParametros() throws FinanMadridException {
		try {
			ParametrosSistema logger = ParametrosSistema.getInstance(consultarCatParametros());		
			return logger;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al construir Logger Finanmadrid");
		}
	}
	
	private List<CatParametros> consultarCatParametros() throws FinanMadridException {
		List<CatParametros> nivelesList = new ArrayList<CatParametros>();
		try {
			nivelesList = (List<CatParametros>) siafaDAO.findAll(CatParametros.class);
		} catch (Exception e) {
			log.warn(e.getLocalizedMessage());
		}
		return nivelesList;
	}
	

	public void setSiafaDAO(SiafaDAO siafaDAO) {
		this.siafaDAO = siafaDAO;
	}
	

}
