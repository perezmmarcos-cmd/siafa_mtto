package finanmadrid.dominio.tarifas;

/**
 * 
 * @author AMARROQUIN
 *
 */
public enum Facultades {
		
	
		ANULAR_OPERACION(17L)
		, TARIFAS(5L);
		
		private final Long id;

		private Facultades(Long id) {
			this.id = id;
		}

		public Long getId() {
			return id;
		}
		
}
