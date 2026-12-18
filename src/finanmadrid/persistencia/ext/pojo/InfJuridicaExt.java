package finanmadrid.persistencia.ext.pojo;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.InfJuridica;

public class InfJuridicaExt 
{
	//SimpleDateFormat sFormat = new SimpleDateFormat("dd/MM/yyyy");
	  
	private InfJuridica  infJuridica = null;
	public InfJuridicaExt(InfJuridica infJuridica)
	{
		this.infJuridica = infJuridica;
	}
	public String getEscrituraPoderes() {
		if(infJuridica.getEscrituraPoderes()== null)
			return "";
		return infJuridica.getEscrituraPoderes();
	}

	public String getEscrituraPublica() {
		if(infJuridica.getEscrituraPublica()== null)
			return "";
		return infJuridica.getEscrituraPublica();
	}

	public String getFechaEscrituraPoderes() {
		if(infJuridica.getEscrituraPoderes()== null)
			return "";
		return Parser.shDate(infJuridica.getFechaEscrituraPoderes());
	}

	public String getFechaEscrituraPublica() {
		if(infJuridica.getFechaEscrituraPublica() == null)
			return "";
		return Parser.shDate(infJuridica.getFechaEscrituraPublica());
	}

	public String getFolioMercantil() {
		if(infJuridica.getFolioMercantil()== null)
			return "";
		return infJuridica.getFolioMercantil();
	}

	public String getFolioPoderes() {
		if(infJuridica.getFolioPoderes() == null)
			return "";
		return infJuridica.getFolioPoderes();
	}

	public String getNombreNotario() {
		if(infJuridica.getNombreNotario() == null)
			return "";
		return infJuridica.getNombreNotario();
	}

	public String getNombreNotarioPoderes() 
	{
		if(infJuridica.getNombreNotarioPoderes()== null)
			return "";
		return infJuridica.getNombreNotarioPoderes();
	}

	public String getNumNotario() {
		if(infJuridica.getNumNotario() == null)
			return "";
		return infJuridica.getNumNotario();
	}

	public String getNumNotarioPoderes() 
	{
		if(infJuridica.getNumNotarioPoderes()== null)
			return "";
		return infJuridica.getNumNotarioPoderes();
	}

	public String getRepresentanteLegal() 
	{
		if(infJuridica.getRepresentanteLegal()== null)
			return "";
		return infJuridica.getRepresentanteLegal();
	}

	public String getRfcRepresentanteLegal() 
	{
		if(infJuridica.getRfcRepresentanteLegal()== null)
			return "";
		return infJuridica.getRfcRepresentanteLegal();
	}

}
