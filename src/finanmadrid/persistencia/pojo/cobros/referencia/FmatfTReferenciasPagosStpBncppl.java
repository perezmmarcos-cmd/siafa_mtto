package finanmadrid.persistencia.pojo.cobros.referencia;



/**
 * FmatfTReferenciasPagosStp entity. @author MyEclipse Persistence Tools
 */
public class FmatfTReferenciasPagosStpBncppl implements java.io.Serializable {
	// Fields

		private static final long serialVersionUID = 1767095627377271418L;
		private Long idOper;
		private Integer institucion;
		private Integer plaza;
		private Integer cuenta1;
		private Integer cuenta2;
		private Integer dv;
		private String referencia;
		
    // Constructors

    /** default constructor */
    public FmatfTReferenciasPagosStpBncppl() {
    }

	

	public FmatfTReferenciasPagosStpBncppl(Long idOper, Integer institucion, Integer plaza, Integer cuenta1,
			Integer cuenta2, Integer dv, String referencia) {
		super();
		this.idOper = idOper;
		this.institucion = institucion;
		this.plaza = plaza;
		this.cuenta1 = cuenta1;
		this.cuenta2 = cuenta2;
		this.dv = dv;
		this.referencia = referencia;
	}



	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Integer getInstitucion() {
		return institucion;
	}

	public void setInstitucion(Integer institucion) {
		this.institucion = institucion;
	}

	public Integer getPlaza() {
		return plaza;
	}

	public void setPlaza(Integer plaza) {
		this.plaza = plaza;
	}

	public Integer getCuenta1() {
		return cuenta1;
	}

	public void setCuenta1(Integer cuenta1) {
		this.cuenta1 = cuenta1;
	}

	public Integer getCuenta2() {
		return cuenta2;
	}

	public void setCuenta2(Integer cuenta2) {
		this.cuenta2 = cuenta2;
	}

	public Integer getDv() {
		return dv;
	}

	public void setDv(Integer dv) {
		this.dv = dv;
	}



	public String getReferencia() {
		return referencia;
	}



	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}

    
   
}
