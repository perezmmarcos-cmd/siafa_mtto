package finanmadrid.persistencia.pojo.cobros;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.fmm.archivos.batch.ObjetoLoteable;
import org.hibernate.annotations.Immutable;

/**
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("serial")
@Entity
@Immutable
public class SqlDatosOperacionCobro implements Serializable, ObjetoLoteable {

	
	private Long  idOper;	
	private Long  idProsOper;
	private Long idEstatusCartera;
	private Long cveStatus;
	private Date fechaFirma;
	
	public SqlDatosOperacionCobro() {
		super();
	}

	public SqlDatosOperacionCobro(Long idOper, Long idProsOper, Long idEstatusCartera, Long cveStatus, Date fechaFirma) {
		super();
		this.idOper = idOper;
		this.idProsOper = idProsOper;
		this.idEstatusCartera = idEstatusCartera;
		this.cveStatus = cveStatus;
		this.fechaFirma = fechaFirma;
	}

	@Id
	@Column(name="id_oper")
	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	@Column(name="id_pros_oper")
	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	@Column(name="id_estatus_cartera")
	public Long getIdEstatusCartera() {
		return idEstatusCartera;
	}

	public void setIdEstatusCartera(Long idEstatusCartera) {
		this.idEstatusCartera = idEstatusCartera;
	}

	@Column(name="cve_status")
	public Long getCveStatus() {
		return cveStatus;
	}

	public void setCveStatus(Long cveStatus) {
		this.cveStatus = cveStatus;
	}

	@Column(name="fecha_firma")
	public Date getFechaFirma() {
		return fechaFirma;
	}

	public void setFechaFirma(Date fechaFirma) {
		this.fechaFirma = fechaFirma;
	}

	@Override
	public String identificador() {		
		return this.idOper.toString();
	}
	
}
