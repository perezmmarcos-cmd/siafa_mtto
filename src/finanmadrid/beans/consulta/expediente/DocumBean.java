package finanmadrid.beans.consulta.expediente;

import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.VwClientesProspecto;

public class DocumBean 
{
	private Operaciones opera;
	private VwClientesProspecto client;
	private String documOpera;
	
	public Operaciones getOpera() {
		return opera;
	}
	public void setOpera(Operaciones opera) {
		this.opera = opera;
	}
	public VwClientesProspecto getClient() {
		return client;
	}
	public void setClient(VwClientesProspecto client) {
		this.client = client;
	}
	public String getDocumOpera() {
		return documOpera;
	}
	public void setDocumOpera(String documOpera) {
		this.documOpera = documOpera;
	}
}
