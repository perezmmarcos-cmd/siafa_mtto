package finanmadrid.persistencia.ext.pojo;

import finanmadrid.persistencia.pojo.CatProveedores;

public class CatProveedoresExt {
	public String getIdProveedor(CatProveedores prov) {
		if(prov == null || prov.getIdProveedor() == null)
			return "";
		return prov.getIdProveedor().toString();
	}

	public String getNombre(CatProveedores prov) {
		if(prov == null || prov.getNombre() == null)
			return "";
		return prov.getNombre();
	}

	public String getContacto(CatProveedores prov) {
		if(prov == null || prov.getContacto() == null)
			return "";
		return prov.getContacto();
	}

	public String getProvRfc(CatProveedores prov) {
		if(prov == null || prov.getProvRfc() == null)
			return "";
		return prov.getProvRfc();
	}

	public String getEmail(CatProveedores prov) {
		if(prov == null || prov.getEmail() == null)
			return "";
		return prov.getEmail();
	}

	public String getCveTipocuenta(CatProveedores prov) {
		if(prov == null || prov.getCveTipocuenta() == null)
			return "";
		return prov.getCveTipocuenta().toString();
	}

	public String getNumCuenta(CatProveedores prov) {
		if(prov == null || prov.getNumCuenta() == null)
			return "";
		return prov.getNumCuenta();
	}

}
