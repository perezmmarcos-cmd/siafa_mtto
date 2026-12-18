package finanmadrid.beans.apertura.solicitud;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.apertura.solicitud.fisica.EmpleoBean;
import finanmadrid.beans.apertura.solicitud.fisica.PersonaBean;
import finanmadrid.beans.apertura.solicitud.fisica.SolicitudFisicaBean;
import finanmadrid.beans.apertura.solicitud.moral.SolicitudMoralBean;
import finanmadrid.beans.solicitud.NivelesBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;

public class SolicitudOperacionBean implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	//private CatUsuarios user;
	private Long idProsOper;
	private String idPerson = "";
	private TipoPersona tipoPersona;
	//private String tipoPersona = "";
	private SolicitudFisicaBean solFisBean = null;
	private SolicitudMoralBean solMorBean = null;
	private PersonaBean deposBean = new PersonaBean();
	private OperaBean operBean = new OperaBean();
	private DomiciliaBean domiciliaBean = new DomiciliaBean();
	private NivelesBean niveles = new NivelesBean(); 
	private List<AvalBean> avales = new ArrayList<AvalBean>();
	
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getIdPerson() {
		return idPerson;
	}
	public void setIdPerson(String idPerson) {
		this.idPerson = idPerson;
	}
	public PersonaBean getDeposBean() {
		return deposBean;
	}
	public void setDeposBean(PersonaBean deposBean) {
		this.deposBean = deposBean;
	}

	public OperaBean getOperBean() {
		return operBean;
	}
	public void setOperBean(OperaBean operBean) {
		this.operBean = operBean;
	}
	public DomiciliaBean getDomiciliaBean() {
		return domiciliaBean;
	}
	public void setDomiciliaBean(DomiciliaBean domiciliaBean) {
		this.domiciliaBean = domiciliaBean;
	}
	public List<AvalBean> getAvales() {
		return avales;
	}
	public void setAvales(List<AvalBean> avales) {
		this.avales = avales;
	}
	public SolicitudFisicaBean getSolFisBean() {
		return solFisBean;
	}
	public void setSolFisBean(SolicitudFisicaBean solFisBean) {
		this.solFisBean = solFisBean;
	}
	public SolicitudMoralBean getSolMorBean() {
		return solMorBean;
	}
	public void setSolMorBean(SolicitudMoralBean solMorBean) {
		this.solMorBean = solMorBean;
	}
	
	public List<String> mkSigns()
	{
		List<String> signs = new ArrayList<String>();
		if(solFisBean != null)
			signs.add("Solicitante \n" + solFisBean.getTitularBean().getFis().getName());
		if(solMorBean != null)
			signs.add("Solicitante \n" + solMorBean.getTitular().getMoral().getRazonsocial());
		for(int i=0; i<avales.size(); i++)
		{
			AvalBean aval = (AvalBean) avales.get(i);
			if(aval.getTp() == 1)
			{
				signs.add("OBLIGADO SOLIDARIO \n" + aval.getFis().getFis().getName());
				continue;
			}
			if(aval.getTp() == 2)
				signs.add("OBLIGADO SOLIDARIO \n" + aval.getMora().getMoral().getRazonsocial());
		}
		return signs;
	}
	public NivelesBean getNiveles() {
		return niveles;
	}
	public void setNiveles(NivelesBean niveles) {
		this.niveles = niveles;
	}
	public String getNacionalidad()
	{
		/*if(getSolFisBean() == null || getSolFisBean().getTitularBean() == null || 
			getSolFisBean().getTitularBean().getPFis() == null ||
			getSolFisBean().getTitularBean().getPFis().getPFis() == null ||
			getSolFisBean().getTitularBean().getPFis().getPFis().getCatNacionalidades() == null || 
			getSolFisBean().getTitularBean().getPFis().getPFis().getCatNacionalidades().getCveNacionalidad() == null)
			return "";
				
		if(getSolFisBean().getTitularBean().getPFis().getPFis().getCatNacionalidades().getCveNacionalidad().intValue() == 1)*/
			return "MEX";
		//return "EXT";
		
	}
	
	public String getEdoCivilSegs()
	{
		if(getSolFisBean() == null || getSolFisBean().getTitularBean() == null || 
			getSolFisBean().getTitularBean().getPFis() == null ||
			getSolFisBean().getTitularBean().getPFis().getPFis() == null ||
			getSolFisBean().getTitularBean().getPFis().getPFis().getCatEstadosCivil() == null || 
			getSolFisBean().getTitularBean().getPFis().getPFis().getCatEstadosCivil().getCveEdoCivil() == null)
			return "";
			

		switch(getSolFisBean().getTitularBean().getPFis().getPFis().getCatEstadosCivil().getCveEdoCivil().intValue())
		{
			case 1: 
			case 6:
				return "S";
			case 2:
			case 3:
				return "C";
			case 4: return "V";
			case 5: return "D";
			case 7: return "U";
				
		};
		return "";
	}
	public int getOcupacion()
	{
		int ocupacion=0;
		if(solFisBean != null && solFisBean.getTitularBean() != null && 
			solFisBean.getTitularBean().getPFis() != null && 
			solFisBean.getTitularBean().getPFis().getPFis() != null&& 
			solFisBean.getTitularBean().getPFis().getPFis().getCatProfesiones() != null&& 
			solFisBean.getTitularBean().getPFis().getPFis().getCatProfesiones().getCveProfesion() != null)
			for(EmpleoBean emp:solFisBean.getTitularBean().getCatEmp()){
				ocupacion=emp.getEmp().getEmp().getIdEmpleo().intValue();
			}
			
			
		return ocupacion;
			
	}

	public String getProfesion()
	{
		if(solFisBean != null && solFisBean.getTitularBean() != null && 
			solFisBean.getTitularBean().getPFis() != null && 
			solFisBean.getTitularBean().getPFis().getPFis() != null&& 
			solFisBean.getTitularBean().getPFis().getPFis().getCatProfesiones() != null&& 
			solFisBean.getTitularBean().getPFis().getPFis().getCatProfesiones().getCveProfesion() != null)
			return solFisBean.getTitularBean().getPFis().getPFis().getCatProfesiones().getCveProfesion() + "";
		return "";
			
	}
	
	public String getEMail()
	{
		if(solFisBean != null && solFisBean.getTitularBean() != null && 
			solFisBean.getTitularBean().getPFis() != null && 
			solFisBean.getTitularBean().getPFis().getCorreo() != null)
			return solFisBean.getTitularBean().getPFis().getCorreo();
		if(solMorBean != null && solMorBean.getTitular()!= null && 
			solMorBean.getTitular().getProsMoral()!= null && 
			solMorBean.getTitular().getProsMoral().getCorreo()!= null)
			return solMorBean.getTitular().getProsMoral().getCorreo();
		return "";

	}
	public TipoPersona getTipoPersona() {
		return tipoPersona;
	}
	public void setTipoPersona(TipoPersona tipoPersona) {
		this.tipoPersona = tipoPersona;
	}
}
