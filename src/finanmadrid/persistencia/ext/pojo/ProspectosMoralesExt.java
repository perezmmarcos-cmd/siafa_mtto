package finanmadrid.persistencia.ext.pojo;

import finanmadrid.persistencia.pojo.ProspectosMorales;

public class ProspectosMoralesExt {
	private ProspectosMorales prosMoral = null;

	public ProspectosMoralesExt(ProspectosMorales prosMoral)
	{
		this.prosMoral = prosMoral;
	}
	public ProspectosMorales getProsMoral() {
		return prosMoral;
	}

	public void setProsMoral(ProspectosMorales prosMoral) {
		this.prosMoral = prosMoral;
	}
	
    public String getPaginaWeb() {
    	if(prosMoral.getPaginaWeb() == null)
    		return "";
        return prosMoral.getPaginaWeb();
    }
    
    public String getCorreo() {
    	if(prosMoral.getCorreo()== null)
    		return "";
        return prosMoral.getCorreo();
    }
}
