package finanmadrid.dominio.catalogos;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.domicilios.DomiciliosService;
import finanmadrid.dominio.telefonos.TelefonosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.filters.catalogos.ComisionistasCriteriaFilter;
import finanmadrid.persistencia.pojo.CatBancos;
import finanmadrid.persistencia.pojo.CatComisionistas;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.RelComisionistaDomicilios;
import finanmadrid.persistencia.pojo.RelComisionistaTelefonos;
import finanmadrid.persistencia.pojo.SqlDomicilios;
import finanmadrid.persistencia.pojo.SqlTelefonos;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author AMARROQUIN
 * @version 29/07/2015 - Reingenieria
 */
public class CatComisionistasManejador extends SiafaManejador implements CatComisionistasService {
	private static final Log log = LogFactory.getLog(CatComisionistasManejador.class);

	private FilterService filterService;
	private DomiciliosService domiciliosManejador;
	private TelefonosService telefonosManejador;
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.CatComisionistasService#buscaBanco(java.lang.Long)
	 */
	@Override
	public String[] consultarBanco(Long idBanco) throws FinanMadridException {
		log.debug("Consultando Banco...");
		try {
			String[] cuenta = new String[3];
			if (idBanco != null) {
				CatBancos catBancos = (CatBancos) findById(idBanco,CatBancos.class);
				if (catBancos != null){
					cuenta[0] = catBancos.getCveBanco().substring(0,1);
					cuenta[1] = catBancos.getCveBanco().substring(1,2);
					cuenta[2] = catBancos.getCveBanco().substring(2,3);
				}
			}
			return cuenta;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al consutar banco");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.CatComisionistasService#consultarComisionista(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public List<CatComisionistas> consultarComisionista(String nombre, String paterno, String materno, String rfc, String numCuenta, Long idEstado, Long tipoPersona, Long idTipoComisionista) throws FinanMadridException {
		log.debug("Consultando comisionistas...");
		try {
			CriteriaFilter criteriaFilter = new ComisionistasCriteriaFilter(rfc, nombre, paterno, materno, numCuenta,idEstado
					,tipoPersona
					, idTipoComisionista);
			List<CatComisionistas> comisionistasList = (List<CatComisionistas>) filterService.findByCriteriaFilter(criteriaFilter);
			return comisionistasList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al consultar comisionistas");
		}
	}
	
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.CatComisionistasService#guardarDatos(finanmadrid.persistencia.pojo.CatComisionistas, finanmadrid.persistencia.pojo.SqlDomicilios, finanmadrid.persistencia.pojo.SqlTelefonos)
	 */
	@Override
	public void guardarDatos(CatComisionistas catComisionistas,SqlDomicilios domiciliosBean,SqlTelefonos telefonoBean) throws FinanMadridException, ValidationException {
		log.debug("Guardando datos del comisionista...");
 		try {
 			
 			if (catComisionistas.getNumCuenta().length() != 18) {
 				throw new ValidationException("error.validacion","Verificar el número de cuenta, debe ser de 18 Digitos");
 			}
 			
 			guardar(catComisionistas);

 			Domicilios domicilio = domiciliosManejador.guardarDomicilio(domiciliosBean);
 			RelComisionistaDomicilios relComDom = new RelComisionistaDomicilios(catComisionistas,domicilio);
 			guardar(relComDom);

 			Telefonos telefono = telefonosManejador.guardarTelefono(telefonoBean);
 			RelComisionistaTelefonos relComTel = new RelComisionistaTelefonos(catComisionistas, telefono); 			
 			guardar(relComTel);
 			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al guardar comisionista");
		} 
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.CatComisionistasService#eliminarComisionista(finanmadrid.persistencia.pojo.CatComisionistas)
	 */
	@Override
	public void eliminarComisionista(CatComisionistas comisionista) throws FinanMadridException {
		log.debug("Eliminando comisionista...");
		try {

			RelComisionistaDomicilios relComisionistaDomicilios  = (RelComisionistaDomicilios) findUniqueByProperty("id.catComisionistas.idComisionista", comisionista.getIdComisionista(), RelComisionistaDomicilios.class);
			Domicilios domicilio = relComisionistaDomicilios.getId().getDomicilios();
			
			eliminar(relComisionistaDomicilios);
			eliminar(domicilio);
			
			RelComisionistaTelefonos relComisionistaTelefonos = (RelComisionistaTelefonos) findUniqueByProperty("id.catComisionistas.idComisionista", comisionista.getIdComisionista(), RelComisionistaTelefonos.class);
			Telefonos telefono = relComisionistaTelefonos.getId().getTelefonos();
			
			eliminar(relComisionistaTelefonos);
			eliminar(telefono);
			
			eliminar(comisionista);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al eliminar comisionista.");
		}

	}


	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setDomiciliosManejador(DomiciliosService domiciliosManejador) {
		this.domiciliosManejador = domiciliosManejador;
	}
	
}
