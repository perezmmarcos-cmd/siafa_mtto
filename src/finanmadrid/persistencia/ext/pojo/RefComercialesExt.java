package finanmadrid.persistencia.ext.pojo;

import finanmadrid.persistencia.pojo.RefComerciales;

public class RefComercialesExt {
	private RefComerciales refComer = null;
	
	public RefComercialesExt(RefComerciales refComer)
	{
		this.refComer = refComer;
	}
	public String getRazonSocial() {
		if(refComer.getRazonSocial() == null)
			return "";
        return refComer.getRazonSocial();
    }
	public String getRelacion()
	{
		if(refComer == null || refComer.getCatRelacionesComerciales() == null || 
			refComer.getCatRelacionesComerciales().getDescripcion() == null)
			return "";
		return refComer.getCatRelacionesComerciales().getDescripcion(); 
	}
}
