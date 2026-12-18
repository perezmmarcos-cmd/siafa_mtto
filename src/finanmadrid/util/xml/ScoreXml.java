package finanmadrid.util.xml;

import java.util.List;

import finanmadrid.util.xml.nodes.AutoXml;
import finanmadrid.util.xml.nodes.PerfilXml;
import finanmadrid.util.xml.nodes.PoliticaNoRevolvingXml;
import finanmadrid.util.xml.nodes.PropuestaXml;

public class ScoreXml {
	
	private String numeroContrato;
	private PoliticaNoRevolvingXml pnr;
	private List<PerfilXml> perfiles;
	private PropuestaXml propuesta;
	private AutoXml auto;
	
	public PoliticaNoRevolvingXml getPnr() {
		return pnr;
	}
	public void setPnr(PoliticaNoRevolvingXml pnr) {
		this.pnr = pnr;
	}
	public List<PerfilXml> getPerfiles() {
		return perfiles;
	}
	public void setPerfiles(List<PerfilXml> perfiles) {
		this.perfiles = perfiles;
	}
	public PropuestaXml getPropuesta() {
		return propuesta;
	}
	public void setPropuesta(PropuestaXml propuesta) {
		this.propuesta = propuesta;
	}
	public AutoXml getAuto() {
		return auto;
	}
	public void setAuto(AutoXml auto) {
		this.auto = auto;
	}
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
}
