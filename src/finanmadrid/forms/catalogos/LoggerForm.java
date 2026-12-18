package finanmadrid.forms.catalogos;

import java.util.ArrayList;
import java.util.List;

import org.fmm.logger.LoggerNivelesConf;
import org.fmm.logger.LoggerPaquetesConf;
import org.fmm.logger.LoggerProcesosConf;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class LoggerForm extends CatalogosSiafaForm {

	private static final long serialVersionUID = 779256576779520342L;

	private String nombrePaquete;
	private String nombreProceso;
	
	private Long idNivel;
	private Long ultimoNivel;
	private Long idPaquete;
	private Long idProceso;
	
	private LoggerNivelesConf nivel =  new LoggerNivelesConf();
	private LoggerPaquetesConf paquete = new LoggerPaquetesConf();
	private LoggerProcesosConf proceso = new LoggerProcesosConf();

	private List<LoggerNivelesConf> nivelesList = new ArrayList<LoggerNivelesConf>();
	private List<LoggerProcesosConf> procesosList = new ArrayList<LoggerProcesosConf>();
	private List<LoggerPaquetesConf> paquetesList = new ArrayList<LoggerPaquetesConf>();
	
	private boolean guardarExito;


	public String getNombrePaquete() {
		return nombrePaquete;
	}

	public void setNombrePaquete(String nombrePaquete) {
		this.nombrePaquete = nombrePaquete;
	}

	public String getNombreProceso() {
		return nombreProceso;
	}

	public void setNombreProceso(String nombreProceso) {
		this.nombreProceso = nombreProceso;
	}

	public LoggerNivelesConf getNivel() {
		return nivel;
	}

	public void setNivel(LoggerNivelesConf nivel) {
		this.nivel = nivel;
	}

	public LoggerPaquetesConf getPaquete() {
		return paquete;
	}

	public void setPaquete(LoggerPaquetesConf paquete) {
		this.paquete = paquete;
	}

	public List<LoggerProcesosConf> getProcesosList() {
		return procesosList;
	}

	public void setProcesosList(List<LoggerProcesosConf> procesosList) {
		this.procesosList = procesosList;
	}

	public List<LoggerPaquetesConf> getPaquetesList() {
		return paquetesList;
	}

	public void setPaquetesList(List<LoggerPaquetesConf> paquetesList) {
		this.paquetesList = paquetesList;
	}

	public boolean isGuardarExito() {
		return guardarExito;
	}

	public void setGuardarExito(boolean guardarExito) {
		this.guardarExito = guardarExito;
	}

	public Long getIdNivel() {
		return idNivel;
	}

	public void setIdNivel(Long idNivel) {
		this.idNivel = idNivel;
	}

	public Long getIdPaquete() {
		return idPaquete;
	}

	public void setIdPaquete(Long idPaquete) {
		this.idPaquete = idPaquete;
	}

	public Long getIdProceso() {
		return idProceso;
	}

	public void setIdProceso(Long idProceso) {
		this.idProceso = idProceso;
	}

	public List<LoggerNivelesConf> getNivelesList() {
		return nivelesList;
	}

	public void setNivelesList(List<LoggerNivelesConf> nivelesList) {
		this.nivelesList = nivelesList;
	}

	public LoggerProcesosConf getProceso() {
		return proceso;
	}

	public void setProceso(LoggerProcesosConf proceso) {
		this.proceso = proceso;
	}

	public Long getUltimoNivel() {
		return ultimoNivel;
	}

	public void setUltimoNivel(Long ultimoNivel) {
		this.ultimoNivel = ultimoNivel;
	}

}
