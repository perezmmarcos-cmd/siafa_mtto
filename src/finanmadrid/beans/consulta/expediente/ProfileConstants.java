package finanmadrid.beans.consulta.expediente;


public class ProfileConstants {
	/**
	 * enum referencia
	 * @see tabla FMATF_T_MVTOS_EDO_CTA
	 */
	public enum Movtos
	{
		NO_MOVTO((byte)0),
		ALTA((byte)1),
		FACTURA((byte)2),
		COBRO((byte)3);
		
		private Byte id;
		
		private Movtos(Byte id)
		{
			this.id = id;
		}
		public 	Byte getId()
		{
			return id;
		}
		
		public static Movtos getMovtoId(Byte id)
		{
			for(Movtos mv : Movtos.values())
			{
				if(mv.getId().intValue() == id.intValue())
					return mv;
			}
			return NO_MOVTO;
		}
	}

}
