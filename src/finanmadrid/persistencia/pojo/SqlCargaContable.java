package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlCargaContable implements Serializable
{
	private static final long serialVersionUID = 1L;
	private SqlCargaContableId id;

	public SqlCargaContableId getId() {
		return id;
	}

	public void setId(SqlCargaContableId id) {
		this.id = id;
	}
}
