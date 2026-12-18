package finanmadrid.forms.menu;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.menu.OpcionesMenuBean;
import finanmadrid.forms.BaseForm;

@SuppressWarnings("unchecked")
public class MainForm extends BaseForm 
{
	private static final long serialVersionUID = 1L;	
	private String op = null;
	
	private List listaOpciones = null;

	public List getListaOpciones() {
		return listaOpciones;
	}

	public void setListaOpciones(List listaOpciones) {
		this.listaOpciones = listaOpciones;
	}
	
	public OpcionesMenuBean getOpciones(int index)
	{
		if(listaOpciones == null)
			listaOpciones = new ArrayList();
		if(listaOpciones.size() <= index)
		{	
			for(int i = listaOpciones.size(); i <= index; i++)
				listaOpciones.add(i, new OpcionesMenuBean());	
		}			
		return (OpcionesMenuBean) listaOpciones.get(index);
	}

	public String getOp() {
		return op;
	}

	public void setOp(String op) {
		this.op = op;
	}

}
