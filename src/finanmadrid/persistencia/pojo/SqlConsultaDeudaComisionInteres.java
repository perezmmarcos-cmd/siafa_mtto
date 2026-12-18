package finanmadrid.persistencia.pojo;

public class SqlConsultaDeudaComisionInteres implements java.io.Serializable {

	private SqlConsultaDeudaComisionInteresId id;
	private Long   idProsOper;
	private Double comisionDeuda;
	private Double comisionIvaDeuda;
	private Long   idEstatusCartera;
	private Long   idDetCobro;
	private Long   idTipoCartera;
	
	public SqlConsultaDeudaComisionInteres() {
		super();
	}
	
	public SqlConsultaDeudaComisionInteresId getId() {
		return id;
	}

	public void setId(SqlConsultaDeudaComisionInteresId id) {
		this.id = id;
	}

	public Long getIdEstatusCartera() {
		return idEstatusCartera;
	}

	public Long getIdDetCobro() {
		return idDetCobro;
	}

	public void setIdDetCobro(Long idDetCobro) {
		this.idDetCobro = idDetCobro;
	}

	public void setIdEstatusCartera(Long idEstatusCartera) {
		this.idEstatusCartera = idEstatusCartera;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public Double getComisionDeuda() {
		return comisionDeuda;
	}

	public void setComisionDeuda(Double comisionDeuda) {
		this.comisionDeuda = comisionDeuda;
	}

	public Double getComisionIvaDeuda() {
		return comisionIvaDeuda;
	}

	public void setComisionIvaDeuda(Double comisionIvaDeuda) {
		this.comisionIvaDeuda = comisionIvaDeuda;
	}
	
	public Long getIdTipoCartera() {
		return idTipoCartera;
	}


	public void setIdTipoCartera(Long idTipoCartera) {
		this.idTipoCartera = idTipoCartera;
	}

	
}