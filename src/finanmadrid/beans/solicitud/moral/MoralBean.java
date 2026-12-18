package finanmadrid.beans.solicitud.moral;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.RefBancarias;
import finanmadrid.persistencia.pojo.SqlConsultaDomicilios;
import finanmadrid.persistencia.pojo.SqlRefComerciales;
import finanmadrid.persistencia.pojo.SqlSolicitantes;
import finanmadrid.persistencia.pojo.Telefonos;

@SuppressWarnings("serial")
public class MoralBean implements ValueObject {
	private Morales moral;
	private InfJuridicaBean infJuridica;
	private ProspectoMoralBean prospectoMoral;
	private InfEconomicaMoralBean infEconMora;
	private List<Telefonos> telefonos;
	private List<SqlConsultaDomicilios> domicilios;
	private List<SqlRefComerciales> referenciasComerciales;
	private List<RefBancarias> referenciasBancarias;
	private List<SqlSolicitantes> accionistasList;

	private InfCapacidadPagoBean capacidaPago;
	
	public List<RefBancarias> getReferenciasBancarias() {
		return referenciasBancarias;
	}

	public void setReferenciasBancarias(List<RefBancarias> referenciasBancarias) {
		this.referenciasBancarias = referenciasBancarias;
	}

	public Morales getMoral() {
		return moral;
	}

	public void setMoral(Morales moral) {
		this.moral = moral;
	}

	public InfJuridicaBean getInfJuridica() {
		return infJuridica;
	}

	public void setInfJuridica(InfJuridicaBean infJuridica) {
		this.infJuridica = infJuridica;
	}

	public ProspectoMoralBean getProspectoMoral() {
		return prospectoMoral;
	}

	public void setProspectoMoral(ProspectoMoralBean prospectoMoral) {
		this.prospectoMoral = prospectoMoral;
	}

	public InfEconomicaMoralBean getInfEconMora() {
		return infEconMora;
	}

	public void setInfEconMora(InfEconomicaMoralBean infEconMora) {
		this.infEconMora = infEconMora;
	}

	public List<Telefonos> getTelefonos() {
		return telefonos;
	}

	public void setTelefonos(List<Telefonos> telefonos) {
		this.telefonos = telefonos;
	}

	public List<SqlConsultaDomicilios> getDomicilios() {
		return domicilios;
	}

	public void setDomicilios(List<SqlConsultaDomicilios> domicilios) {
		this.domicilios = domicilios;
	}

	public List<SqlRefComerciales> getReferenciasComerciales() {
		if (referenciasComerciales == null) {
			referenciasComerciales = new ArrayList<SqlRefComerciales>();
		}
		return referenciasComerciales;
	}

	public void setReferenciasComerciales(List<SqlRefComerciales> referenciasComerciales) {
		this.referenciasComerciales = referenciasComerciales;
	}

	public List<SqlSolicitantes> getAccionistasList() {
		if (accionistasList == null) {
			accionistasList = new ArrayList<SqlSolicitantes>();
		}
		return accionistasList;
	}

	public void setAccionistasList(List<SqlSolicitantes> accionistasList) {
		this.accionistasList = accionistasList;
	}

	public InfCapacidadPagoBean getCapacidaPago() {
		if(this.capacidaPago==null) {
			this.capacidaPago= new InfCapacidadPagoBean();
		}
		return capacidaPago;
	}

	public void setCapacidaPago(InfCapacidadPagoBean capacidaPago) {
		this.capacidaPago = capacidaPago;
	}

}
