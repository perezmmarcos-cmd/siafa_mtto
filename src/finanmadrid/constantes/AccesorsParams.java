package finanmadrid.constantes;

public class AccesorsParams {
	//Comisiones
	public static enum Comisiones 
	{
		COM_CEDIDA (0),
		COM_APER(1);
		private int id;
		private Comisiones(int id)
		{
			this.id = id;
		}
		
		public int getId()
		{
			return id;
		}
	};	
}
