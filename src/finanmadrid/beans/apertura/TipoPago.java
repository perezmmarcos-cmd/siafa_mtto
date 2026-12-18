package finanmadrid.beans.apertura;

public enum TipoPago 
{
	FINANCIADO(1), CONTADO(2), TODO(3);
	private int id;
	TipoPago(int id)
	{
		this.id = id;
	}
	public int getId()
	{
		return id;
	}
}
