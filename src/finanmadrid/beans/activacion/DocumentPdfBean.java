package finanmadrid.beans.activacion;

public class DocumentPdfBean 
{
	private String name = "";
	private String idOper = "";
	
	public DocumentPdfBean(String name, Long idOper) {
		this.name = name;
		this.idOper = idOper + "";
	}
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	public String getIdOper() {
		return idOper;
	}
	public void setIdOper(String idOper) {
		this.idOper = idOper;
	}
}
