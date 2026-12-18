package finanmadrid.persistencia.pojo;

/**
 * 
 * @author amarroqu
 */
public class VwSolicitanteFisico implements java.io.Serializable {
	
	private static final long serialVersionUID = 7400284486101932190L;
	
	private VwSolicitanteFisicoId id;
	private ProspectoOperaciones prospectoOperacion;
	private ProspectosFisicos prospectoFisico;
	private Domicilios domicilio;
	private InfEconomicaFisica infEconomica;
	private Empleos empleo;
	private Empleos empleoAnterior;
	private RefPersonales relacionConTitular;
	private BurosAutenticados burosAutenticados;
	
 	public ProspectoOperaciones getProspectoOperacion() {
		return prospectoOperacion;
	}
	public void setProspectoOperacion(ProspectoOperaciones prospectoOperacion) {
		this.prospectoOperacion = prospectoOperacion;
	}
	public BurosAutenticados getBurosAutenticados() {
		return burosAutenticados;
	}
	public void setBurosAutenticados(BurosAutenticados burosAutenticados) {
		this.burosAutenticados = burosAutenticados;
	}
	public Domicilios getDomicilio() {
		return domicilio;
	}
	public void setDomicilio(Domicilios domicilio) {
		this.domicilio = domicilio;
	}
	public InfEconomicaFisica getInfEconomica() {
		return infEconomica;
	}
	public void setInfEconomica(InfEconomicaFisica infEconomica) {
		this.infEconomica = infEconomica;
	}
	public Empleos getEmpleo() {
		return empleo;
	}
	public void setEmpleo(Empleos empleo) {
		this.empleo = empleo;
	}
	public Empleos getEmpleoAnterior() {
		return empleoAnterior;
	}
	public void setEmpleoAnterior(Empleos empleoAnterior) {
		this.empleoAnterior = empleoAnterior;
	}
	public VwSolicitanteFisicoId getId() {
		return id;
	}
	public void setId(VwSolicitanteFisicoId id) {
		this.id = id;
	}
	public ProspectosFisicos getProspectoFisico() {
		return prospectoFisico;
	}
	public void setProspectoFisico(ProspectosFisicos prospectoFisico) {
		this.prospectoFisico = prospectoFisico;
	}
	public RefPersonales getRelacionConTitular() {
		return relacionConTitular;
	}
	public void setRelacionConTitular(RefPersonales relacionConTitular) {
		this.relacionConTitular = relacionConTitular;
	}
}
