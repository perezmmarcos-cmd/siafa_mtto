package finanmadrid.persistencia.pojo.cobros.referencia;



/**
 * FmatfTReferenciasPagosStp entity. @author MyEclipse Persistence Tools
 */
public class FmatfTReferenciasPagosPanel implements java.io.Serializable {
	// Fields

		private static final long serialVersionUID = 6403779556109421692L;
		private Long idOper;
		private Integer empresaFinsus;
		private String ctaClabe;
		private String contratoLd;
		
    // Constructors

    /** default constructor FMATF_T_REFS_PAGOS_FINSUS*/
    public FmatfTReferenciasPagosPanel() {
    }

	


	public FmatfTReferenciasPagosPanel(Long idOper, Integer empresaFinsus, String ctaClabe, String contratoLd) {
		super();
		this.idOper = idOper;
		this.empresaFinsus = empresaFinsus;
		this.ctaClabe = ctaClabe;
		this.contratoLd = contratoLd;
	}




	public String getCtaClabe() {
		return ctaClabe;
	}

	public void setCtaClabe(String ctaClabe) {
		this.ctaClabe = ctaClabe;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}




	public Integer getEmpresaFinsus() {
		return empresaFinsus;
	}




	public void setEmpresaFinsus(Integer empresaFinsus) {
		this.empresaFinsus = empresaFinsus;
	}




	public String getContratoLd() {
		return contratoLd;
	}




	public void setContratoLd(String contratoLd) {
		this.contratoLd = contratoLd;
	}

	

   
}
