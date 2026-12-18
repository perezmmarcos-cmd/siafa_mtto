package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlSegurosModeloId implements Serializable, CatModeloIdable
{
	private static final long serialVersionUID = 1L;
	
	private Long cveModelo;
	private CatMarcas catMarcas;
	private Long anio;
	private CatTiposRamo catTiposRamo;
	private Long plazo;
	
	public Long getCveModelo() {
		return cveModelo;
	}
	public void setCveModelo(Long cveModelo) {
		this.cveModelo = cveModelo;
	}
	public CatMarcas getCatMarcas() {
		return catMarcas;
	}
	public void setCatMarcas(CatMarcas catMarcas) {
		this.catMarcas = catMarcas;
	}
	public Long getAnio() {
		return anio;
	}
	public void setAnio(Long anio) {
		this.anio = anio;
	}
	public CatTiposRamo getCatTiposRamo() {
		return catTiposRamo;
	}
	public void setCatTiposRamo(CatTiposRamo catTiposRamo) {
		this.catTiposRamo = catTiposRamo;
	}
	public Long getPlazo() {
		return plazo;
	}
	public void setPlazo(Long plazo) {
		this.plazo = plazo;
	}
	public SqlSegurosModeloId(Long cveModelo, CatMarcas catMarcas, Long anio,
			CatTiposRamo catTiposRamo, Long plazo) {
		super();
		this.cveModelo = cveModelo;
		this.catMarcas = catMarcas;
		this.anio = anio;
		this.catTiposRamo = catTiposRamo;
		this.plazo = plazo;
	}
	public SqlSegurosModeloId() {
		super();
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((anio == null) ? 0 : anio.hashCode());
		result = prime * result
				+ ((catMarcas == null) ? 0 : catMarcas.hashCode());
		result = prime * result
				+ ((catTiposRamo == null) ? 0 : catTiposRamo.hashCode());
		result = prime * result
				+ ((cveModelo == null) ? 0 : cveModelo.hashCode());
		//result = prime * result + ((plazo == null) ? 0 : plazo.hashCode());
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
		SqlSegurosModeloId other = (SqlSegurosModeloId) obj;
		if (anio == null) {
			if (other.anio != null)
				return false;
		} else if (!anio.equals(other.anio))
			return false;
		if (catMarcas == null) {
			if (other.catMarcas != null)
				return false;
		} else if (!catMarcas.equals(other.catMarcas))
			return false;
		if (catTiposRamo == null) {
			if (other.catTiposRamo != null)
				return false;
		} else if (!catTiposRamo.equals(other.catTiposRamo))
			return false;
		if (cveModelo == null) {
			if (other.cveModelo != null)
				return false;
		} else if (!cveModelo.equals(other.cveModelo))
			return false;
		if (plazo == null) {
			if (other.plazo != null)
				return false;
		} else if (!plazo.equals(other.plazo))
			return false;
		return true;
	}

}
