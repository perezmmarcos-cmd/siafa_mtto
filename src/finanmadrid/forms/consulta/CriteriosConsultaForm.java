package finanmadrid.forms.consulta;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.PersonaBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.Paginador;
import finanmadrid.persistencia.pojo.SqlUsuarioCriteriosConsulta;

public class CriteriosConsultaForm extends BaseForm {
	private static final long serialVersionUID = 1L;

	private PersonaBean personaBean = new PersonaBean();
	private Long cboTipoCliente;
	private String contrato;
	private Long cboStatus;
	
	private Long cboTipoPlan;	
	private Long cboSConfia;
	
	private String fechaInicial;
	private String fechaFin;
	
	private List<ClaveDescripcion> tipoClienteLista = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> tipoEstatusLista = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> tipoPlanLista = new ArrayList<ClaveDescripcion>();

	private List<SqlUsuarioCriteriosConsulta> elementList = new ArrayList<SqlUsuarioCriteriosConsulta>();
	private Paginador paginadorCriterios = new Paginador("d-7689967-p");
	private String idNivel1;

	
	public String getIdNivel1() {
		if(idNivel1==null)
			idNivel1= "";
		return idNivel1;
	}

	public void setIdNivel1(String idNivel1) {
		this.idNivel1 = idNivel1;
	}
	
	public String imprimirParametrosEnConsulta() {
		StringBuilder cadenaParametros = new StringBuilder();
		if (cboTipoPlan != null) {
			cadenaParametros.append("_tipoPlan:" + cboTipoPlan);
		}
		if (cboTipoCliente != null) {
			cadenaParametros.append("_tpCliente:" + cboTipoCliente);
		}
		if (cboStatus != null) {
			cadenaParametros.append("_estatus:" + cboStatus);
		}
		if (StringUtils.isNotEmpty(contrato)) {
			cadenaParametros.append("_contrato:" + contrato);
		}

		if (personaBean != null) {
			if (StringUtils.isNotEmpty(personaBean.getRfc())) {
				cadenaParametros.append("_rfcCli:" + personaBean.getRfc());
			}
			if (StringUtils.isNotEmpty(personaBean.getMaterno())) {
				cadenaParametros.append("_maternoCli:" + personaBean.getMaterno());
			}
			if (StringUtils.isNotEmpty(personaBean.getPaterno())) {
				cadenaParametros.append("_paternoCli:" + personaBean.getPaterno());
			}
			if (StringUtils.isNotEmpty(personaBean.getNombre())) {
				cadenaParametros.append("_nombreCli:" + personaBean.getNombre());
			}
		}
		if (StringUtils.isNotEmpty(fechaFin)) {
			cadenaParametros.append("_fecFin:" + fechaFin);
		}
		if (StringUtils.isNotEmpty(fechaInicial)) {
			cadenaParametros.append("_fecIni:" + fechaInicial);
		}
		return cadenaParametros.toString();
	}
	
	
	public PersonaBean getPersonaBean() {
		return personaBean;
	}
	public void setPersonaBean(PersonaBean personaBean) {
		this.personaBean = personaBean;
	}
	public Long getCboTipoCliente() {
		return cboTipoCliente;
	}
	public void setCboTipoCliente(Long cboTipoCliente) {
		this.cboTipoCliente = cboTipoCliente;
	}
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	public Long getCboStatus() {
		return cboStatus;
	}
	public void setCboStatus(Long cboStatus) {
		this.cboStatus = cboStatus;
	}
	public Long getCboTipoPlan() {
		return cboTipoPlan;
	}
	public void setCboTipoPlan(Long cboTipoPlan) {
		this.cboTipoPlan = cboTipoPlan;
	}
	public Long getCboSConfia() {
		return cboSConfia;
	}
	public void setCboSConfia(Long cboSConfia) {
		this.cboSConfia = cboSConfia;
	}
	public String getFechaInicial() {
		return fechaInicial;
	}
	public void setFechaInicial(String fechaInicial) {
		this.fechaInicial = fechaInicial;
	}
	public String getFechaFin() {
		return fechaFin;
	}
	public void setFechaFin(String fechaFin) {
		this.fechaFin = fechaFin;
	}
	public List<ClaveDescripcion> getTipoClienteLista() {
		return tipoClienteLista;
	}
	public void setTipoClienteLista(List<ClaveDescripcion> tipoClienteLista) {
		this.tipoClienteLista = tipoClienteLista;
	}
	public List<ClaveDescripcion> getTipoEstatusLista() {
		return tipoEstatusLista;
	}
	public void setTipoEstatusLista(List<ClaveDescripcion> tipoEstatusLista) {
		this.tipoEstatusLista = tipoEstatusLista;
	}
	public List<ClaveDescripcion> getTipoPlanLista() {
		return tipoPlanLista;
	}
	public void setTipoPlanLista(List<ClaveDescripcion> tipoPlanLista) {
		this.tipoPlanLista = tipoPlanLista;
	}
	public List<SqlUsuarioCriteriosConsulta> getElementList() {
		return elementList;
	}
	public void setElementList(List<SqlUsuarioCriteriosConsulta> elementList) {
		this.elementList = elementList;
	}
	public Paginador getPaginadorCriterios() {
		return paginadorCriterios;
	}
	public void setPaginadorCriterios(Paginador paginadorCriterios) {
		this.paginadorCriterios = paginadorCriterios;
	}
		
}