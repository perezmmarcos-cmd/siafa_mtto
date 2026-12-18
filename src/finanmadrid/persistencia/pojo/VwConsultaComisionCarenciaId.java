package finanmadrid.persistencia.pojo;

/**
 * VwRecibosPendientes entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class VwConsultaComisionCarenciaId implements java.io.Serializable {
	
	private Long idProsOper;
	private Short recibo;
	
	
	
	public VwConsultaComisionCarenciaId() {
		super();
		// TODO Auto-generated constructor stub
	}



	public VwConsultaComisionCarenciaId(Long idProsOper, Short recibo) {
		super();
		this.idProsOper = idProsOper;
		this.recibo = recibo;
	}



	public Short getRecibo() {
		return recibo;
	}



	public Long getIdProsOper() {
		return idProsOper;
	}


	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}




	public void setRecibo(Short recibo) {
		this.recibo = recibo;
	}
	
	
}