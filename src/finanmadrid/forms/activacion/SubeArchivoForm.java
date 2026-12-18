package finanmadrid.forms.activacion;

import org.apache.struts.upload.FormFile;

import finanmadrid.forms.BaseForm;

public class SubeArchivoForm extends BaseForm
{
  /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private FormFile archivo;

  /**
   *  Regresa: El nombre del archivo 
   */
  public FormFile getArchivo() {
    return archivo;
  }
  /**
   *  Modifica: El nombre del archivo
   */
  public void setArchivo(FormFile archivo) {
    this.archivo = archivo;
  }
}


