package finanmadrid.persistencia.ext.pojo;

import finanmadrid.persistencia.pojo.RefPersonales;

public class RefPersonalesExt 
{
	private RefPersonales refPerson = null;

	public RefPersonalesExt(RefPersonales refperson){
		this.refPerson=refperson;
	}
	
	public RefPersonalesExt(){
		
	}

	public RefPersonales getRefPerson() {
		return refPerson;
	}

	public void setRefPerson(RefPersonales refPerson) {
		this.refPerson = refPerson;
	}
	
	public String getName()
	{
		String name = "";
		if(refPerson.getPaterno() != null)
			name += refPerson.getPaterno();
		if(refPerson.getMaterno() != null)
			name += " " + refPerson.getMaterno();
		if(refPerson.getNombre() != null)
			name += " " + refPerson.getNombre();
		return name;
	}
	
    public String getParentescos() {
    	if(refPerson == null || refPerson.getCatParentescos() == null){
    		return "";
    	}
        return refPerson.getCatParentescos().getDescripcion();
    }
    
    public String getAniosConocer() {
    	if(refPerson == null || refPerson.getAniosConocer() == null)
    		return "";
        return refPerson.getAniosConocer().toString();
    }

}
