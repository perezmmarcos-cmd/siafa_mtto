package finanmadrid.persistencia.pojo;

import hildebrando.framework.util.jsonNodes.ModelJsonable;

import java.io.Serializable;

public class SqlSegurosModelo implements Serializable, ModelJsonable
{
	private static final long serialVersionUID = 1L;
	private SqlSegurosModeloId id;
	private CatTipoVehiculo catTipoVehiculo;
	private Double seguro;
	
	public CatTipoVehiculo getCatTipoVehiculo() {
		return catTipoVehiculo;
	}
	public void setCatTipoVehiculo(CatTipoVehiculo catTipoVehiculo) {
		this.catTipoVehiculo = catTipoVehiculo;
	}
	public Double getSeguro() {
		return seguro;
	}
	public void setSeguro(Double seguro) {
		this.seguro = seguro;
	}
	public SqlSegurosModelo() {
		super();
	}
	public SqlSegurosModeloId getId() {
		return id;
	}
	public void setId(SqlSegurosModeloId id) {
		this.id = id;
	}
	public SqlSegurosModelo(SqlSegurosModeloId id,
			CatTipoVehiculo catTipoVehiculo, Double seguro) {
		super();
		this.id = id;
		this.catTipoVehiculo = catTipoVehiculo;
		this.seguro = seguro;
	}
}
