package finanmadrid.persistencia.pojo.pucBuc;

import java.util.List;

public class ResultDatosAltaCliente implements java.io.Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 6020255934916840677L;
	/**
	 * 
	 */
	
	String	numPersona;
	Boolean	riesgo;
	String gradoRiesgo;
	List <DomicilioPUC> domicilios;
	EmpleoPUC empleo;
	List <TerceroPUC> terceros;
	public String getNumPersona() {
		return numPersona;
	}
	public void setNumPersona(String numPersona) {
		this.numPersona = numPersona;
	}
	public Boolean getRiesgo() {
		return riesgo;
	}
	public void setRiesgo(Boolean riesgo) {
		this.riesgo = riesgo;
	}
	public List<DomicilioPUC> getDomicilios() {
		return domicilios;
	}
	public void setDomicilios(List<DomicilioPUC> domicilios) {
		this.domicilios = domicilios;
	}
	public EmpleoPUC getEmpleo() {
		return empleo;
	}
	public void setEmpleo(EmpleoPUC empleo) {
		this.empleo = empleo;
	}
	public List<TerceroPUC> getTerceros() {
		return terceros;
	}
	public void setTerceros(List<TerceroPUC> terceros) {
		this.terceros = terceros;
	}
	
	
	public String getGradoRiesgo() {
		return gradoRiesgo;
	}
	public void setGradoRiesgo(String gradoRiesgo) {
		this.gradoRiesgo = gradoRiesgo;
	}
	@Override
	public String toString() {
		return "ResultDatosAltaCliente ["
				+ (numPersona != null ? "numPersona=" + numPersona + ", " : "")
				+ (riesgo != null ? "riesgo=" + riesgo + ", " : "")
				+ (gradoRiesgo != null ? "gradoRiesgo=" + gradoRiesgo + ", "
						: "")
				+ (domicilios != null ? "domicilios=" + domicilios + ", " : "")
				+ (empleo != null ? "empleo=" + empleo + ", " : "")
				+ (terceros != null ? "terceros=" + terceros : "") + "]";
	}
	
	
	
	
	
	
}

