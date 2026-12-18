package finanmadrid.beans.consulta;


public class DocumentumBean implements Comparable<DocumentumBean> {
	  private String id;
	  private String nombre;
	  private String categoria;
	  private String contrato;
	  private String rfc;
	  private String creation_date;
	  private String ordenadorDatos;
	  private String revisado;
	  
	  
	public String getRevisado() {
		return revisado;
	}

	public void setRevisado(String revisado) {
		this.revisado = revisado;
	}

	public String getOrdenadorDatos() {
			return ordenadorDatos;
	  }
	  
	  public void setOrdenadorDatos(String ordenadorDatos) {
			this.ordenadorDatos = ordenadorDatos;
	  }
	  
	  public String getId() {
	   return id;
	  }
	  public void setId(String id) {
	   this.id = id;
	   }
	  public String getNombre() {
	   return nombre;
	   }
	  public void setNombre(String nombre) {
	   this.nombre = nombre;
	   }
	  public String getCategoria() {
	   return categoria;
	   }
	  public void setCategoria(String categoria) {
	   this.categoria = categoria;
	   }
	  public String getContrato() {
	   return contrato;
	   }
	  public void setContrato(String contrato) {
	   this.contrato = contrato;
	   }
	  public String getRfc() {
	   return rfc;
	   }
	  public void setRfc(String rfc) {
	   this.rfc = rfc;
	   }
	  public String getCreation_date() {
	   return creation_date;
	   }
	  public void setCreation_date(String creation_date) {
	   this.creation_date = creation_date;
	   }
	  
		@Override
		public int compareTo(DocumentumBean o) {
			return ordenadorDatos.compareToIgnoreCase(o.getOrdenadorDatos());		}
	}
