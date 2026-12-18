package finanmadrid.persistencia.pojo;

import java.io.Serializable;
@SuppressWarnings("serial")
public class VwEdoCuentaId implements Serializable 
{
	private Contabilidad contabilidad;
	private Long recibo;
	private Long ref;
	
	public VwEdoCuentaId() {
		super();
	}
	public VwEdoCuentaId(Contabilidad contabilidad, Long recibo) {
		super();
		this.contabilidad = contabilidad;
		this.recibo = recibo;
	}
	public VwEdoCuentaId(Contabilidad contabilidad, Long recibo, Long ref) {
		super();
		this.contabilidad = contabilidad;
		this.recibo = recibo;
		this.ref = ref;
	}
	public Contabilidad getContabilidad() {
		return contabilidad;
	}
	public void setContabilidad(Contabilidad contabilidad) {
		this.contabilidad = contabilidad;
	}
	public Long getRecibo() {
		return recibo;
	}
	public void setRecibo(Long recibo) {
		this.recibo = recibo;
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((contabilidad == null) ? 0 : contabilidad.hashCode());
		result = prime * result + ((recibo == null) ? 0 : recibo.hashCode());
		result = prime * result + ((ref == null) ? 0 : ref.hashCode());
		return result;
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		VwEdoCuentaId other = (VwEdoCuentaId) obj;
		if (contabilidad == null) {
			if (other.contabilidad != null)
				return false;
		} else if (!contabilidad.equals(other.contabilidad))
			return false;
		if (recibo == null) {
			if (other.recibo != null)
				return false;
		} else if (!recibo.equals(other.recibo))
			return false;
		if (ref == null) {
			if (other.ref != null)
				return false;
		} else if (!ref.equals(other.ref))
			return false;
		return true;
	}
	public Long getRef() {
		return ref;
	}
	public void setRef(Long ref) {
		this.ref = ref;
	}
}
