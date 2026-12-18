package finanmadrid.constantes;

public class BuroConstantes 
{

	public static enum FormaAutenticacion {
		  EN_LINEA(1L)
		, POR_ORIGINAL(4L);
		
		private final Long id;

		private FormaAutenticacion(Long id) {
			this.id = id;
		}
		
		public Long getId() {
			return id;
		}
		
	}
	public static enum EstatusAutenticacion {
		  AUTENTICADO(1L)
		, NO_AUTENTICADO(2L)
		, NO_HIT(3L)
		, ERROR_RESPUESTA(4L)
		, DATOS_INCOMPLETOS(5L);
		
		private final Long id;

		private EstatusAutenticacion(Long id) {
			this.id = id;
		}
		
		public Long getId() {
			return id;
		}
		
	}


	
}
