package finanmadrid.dominio.solicitud.solicitante.fisico;

import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.apertura.pfisicas.infLaboral.EmpleoBean;
import finanmadrid.beans.solicitud.fisica.ConyugeBean;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Empleos;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;


public class DatosConyugeManejador extends SiafaManejador implements DatosConyugeService {
	private static Log log = LogFactory.getLog(DatosConyugeManejador.class);
	
	private InformacionEconomicaService informacionEconomicaManejador;
	private SolicitantePFService solicitantePFManejador;
	private DatosLaboralesService datosLaboralesManejador;
	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.fisicas.DatosConyugeService#carga(finanmadrid.persistencia.pojo.ProspectoOperaciones, java.lang.Long)
	 */
	@Override
	public ConyugeBean carga(ProspectoOperaciones prospectoOperacion,Long idPersona) throws FinanMadridException {
		log.debug("Consultando informacion del conyuge");
		try {
			ConyugeBean  conyugeBean = new ConyugeBean();
			conyugeBean.setFisicas(solicitantePFManejador.getFisico(prospectoOperacion.getIdProsOper(), idPersona, TipoAccesorio.CONYUGE, Rol.TITULAR));
			if(conyugeBean.getFisicas()!=null){
				Map<Integer, EmpleoBean> empleos=datosLaboralesManejador.getEmpleo(prospectoOperacion, conyugeBean.getFisicas().getIdPersona(), TipoPersona.FISICA, Rol.CONYUGE.getIdLong());
				EmpleoBean empleoBean=empleos.get(0);
				Empleos empleo=empleoBean.getEmpleo();			
				conyugeBean.setEmpleos(empleo);
				conyugeBean.setProspectosFisicos(solicitantePFManejador.consultarProspectosFisico(prospectoOperacion, conyugeBean.getFisicas().getIdPersona(), Rol.CONYUGE.getIdLong()));
				conyugeBean.setInfEconomicaFisica(informacionEconomicaManejador.consultarInfomacionEconomica(prospectoOperacion, conyugeBean.getFisicas().getIdPersona(), Rol.CONYUGE.getIdLong()));
			}
			return conyugeBean;
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al consultar informacion del conyuge.");
		}
	}
	
	public void setDatosLaboralesManejador(DatosLaboralesService datosLaboralesManejador) {
		this.datosLaboralesManejador = datosLaboralesManejador;
	}
	
	public void setInformacionEconomicaManejador(InformacionEconomicaService informacionEconomicaManejador) {
		this.informacionEconomicaManejador = informacionEconomicaManejador;
	}

	public void setSolicitantePFManejador(SolicitantePFService solicitantePFManejador) {
		this.solicitantePFManejador = solicitantePFManejador;
	}

}
