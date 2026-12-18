package finanmadrid.beans.solicitud.fisica;

import java.util.List;
import java.util.Map;

import finanmadrid.beans.apertura.pfisicas.datosGenerales.ProspectoFisicoBean;
import finanmadrid.beans.apertura.pfisicas.infLaboral.EmpleoBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.Empleos;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.InfEconomicaFisica;
import finanmadrid.persistencia.pojo.RefBancarias;
import finanmadrid.persistencia.pojo.SqlConsultaDomicilios;
import finanmadrid.persistencia.pojo.SqlRefPersonales;
import finanmadrid.persistencia.pojo.Telefonos;

/**
 * 
 * @author
 *
 */
public class FisicaBean 
{
	private static final long serialVersionUID = 1L;
	private Fisicas fisica = null;
	private ConyugeBean conyugeBean= null;
	private ProspectoFisicoBean prospectoFisicoBean;
	private List<Telefonos> telefonos;
	private List<SqlConsultaDomicilios> domicilios;
	private List<SqlRefPersonales> referenciasPersonales;
	private List<RefBancarias> referenciasBancarias;
	private  Map<Integer, EmpleoBean> empleos;
	private InfEconomicaFisica infEconomicaFisica;
	private Empleos empleoss;
	private String edad;
	
	public ConyugeBean getConyugeBean() {
		return conyugeBean;
	}

	public void setConyugeBean(ConyugeBean conyugeBean) {
		this.conyugeBean = conyugeBean;
	}

	public String getEdad() {
		edad = String.valueOf(Parser.calcularEdad(fisica.getFechaNacimiento())) + " años";
		return edad;
	}
	
	public InfEconomicaFisica getInfEconomicaFisica() {
		if (infEconomicaFisica == null){
			infEconomicaFisica = new InfEconomicaFisica();
		}
		return infEconomicaFisica;
	}

	public void setInfEconomicaFisica(InfEconomicaFisica infEconomicaFisica) {
		this.infEconomicaFisica = infEconomicaFisica;
	}

	public List<SqlRefPersonales> getReferenciasPersonales() {
		return referenciasPersonales;
	}

	public void setReferenciasPersonales(
			List<SqlRefPersonales> referenciasPersonales) {
		this.referenciasPersonales = referenciasPersonales;
	}

	public List<SqlConsultaDomicilios> getDomicilios() {
		return domicilios;
	}

	public void setDomicilios(List<SqlConsultaDomicilios> domicilios) {
		this.domicilios = domicilios;
	}

	public List<Telefonos> getTelefonos() {
		return telefonos;
	}

	public void setTelefonos(List<Telefonos> telefonos) {
		this.telefonos = telefonos;
	}

	public ProspectoFisicoBean getProspectoFisicoBean() {
		return prospectoFisicoBean;
	}

	public void setProspectoFisicoBean(ProspectoFisicoBean prospectoFisicoBean) {
		this.prospectoFisicoBean = prospectoFisicoBean;
	}

	public Fisicas getFisica() {
		return fisica;
	}

	public void setFisica(Fisicas fisica) {
		this.fisica = fisica;
	}

	public List<RefBancarias> getReferenciasBancarias() {
		return referenciasBancarias;
	}

	public void setReferenciasBancarias(List<RefBancarias> referenciasBancarias) {
		this.referenciasBancarias = referenciasBancarias;
	}

	public Map<Integer, EmpleoBean> getEmpleos() {
		return empleos;
	}

	public void setEmpleos(Map<Integer, EmpleoBean> empleos) {
		this.empleos = empleos;
	}

	public void setEdad(String edad) {
		this.edad = edad;
	}

	public Empleos getEmpleoss() {
		return empleoss;
	}

	public void setEmpleoss(Empleos empleoss) {
		this.empleoss = empleoss;
	}

	
}
