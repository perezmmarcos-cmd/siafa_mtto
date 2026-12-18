package finanmadrid.forms.cobranza;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.cobranza.PerfilCobraBean;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.SqlCobrers;


public class PerfilCobraForm extends BaseForm
{
	private static final long serialVersionUID = 1L;
	private PerfilCobraBean wrap;
	
	private String txtNombre;
	private String txtPaterno;
	private String txtMaterno;
	//private String cboEmpresa;
	//private String rperfil;
	
	private List<SqlCobrers> datos;
	private List<NombreValor> empres;
	private List<CatPerfiles> perfiles;
	
	public SqlCobrers getDato(int index)
	{
		if(datos == null)
			datos = new ArrayList<SqlCobrers>();
		if(datos.size() <= index)
		{	
			for(int i = datos.size(); i <= index; i++)
			{
				SqlCobrers cobra = new SqlCobrers();
				cobra.setDatosPerNiveles(new DatosPerNiveles());
				cobra.setCatUsuarios(new CatUsuarios());
				datos.add(i, cobra);
			}
		}			
		return datos.get(index);
	}

	public List<SqlCobrers> getDatos() {
		return datos;
	}

	public void setDatos(List<SqlCobrers> datos) {
		this.datos = datos;
	}
	
	public List<CatPerfiles> getPerfiles() {
		if(perfiles == null)
			return new ArrayList<CatPerfiles>();
		return perfiles;
	}

	public void setPerfiles(List<CatPerfiles> perfiles) {
		this.perfiles = perfiles;
	}

	public List<NombreValor> getEmpres() {
		if(empres == null)
			return new ArrayList<NombreValor>();
		return empres;
	}

	public void setEmpres(List<NombreValor> empres) {
		this.empres = empres;
	}

	public String getTxtPaterno() {
		return txtPaterno;
	}

	public void setTxtPaterno(String txtPaterno) {
		this.txtPaterno = txtPaterno;
	}

	public String getTxtMaterno() {
		return txtMaterno;
	}

	public void setTxtMaterno(String txtMaterno) {
		this.txtMaterno = txtMaterno;
	}
	
	public String getTxtNombre() {
		return txtNombre;
	}

	public void setTxtNombre(String txtNombre) {
		this.txtNombre = txtNombre;
	}

	public PerfilCobraBean getWrap() {
		return wrap;
	}

	public void setWrap(PerfilCobraBean wrap) {
		this.wrap = wrap;
	}

}
