package finanmadrid.constantes;


/**
 * 
 * @author AMARROQUIN
 *
 */
public class LoginConstantes {
	
	
	public static enum TipoSesion {
		
		ACTIVA(1l,"SESION_ACTIVA")
		, INACTIVA(2l,"SESION_INACTIVA");

		private Long clave;
		private String descripcion;
		
		private TipoSesion(Long clave, String descripcion) {
			this.clave = clave;
			this.descripcion = descripcion;
		}
		
		public Long getClave() {
			return clave;
		}
		public String getDescripcion() {
			return descripcion;
		}
			
	}
	
	public static enum EstatusSesiones {
		SESION_DISPONIBLE(1L,"SESION_DISPONIBLE")
		, SESION_BLOQUEADA(2L,"SESION_BLOQUEADA");
		private Long id;
		private String descripcion;
		
		private EstatusSesiones(Long id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		
		public String getDescripcion() {
			return descripcion;
		}

		public Long getId() {
			return id;
		}
		
		public static EstatusSesiones getEstatusSesionesById(Long id){
			EstatusSesiones numeracionSesiones = null;
			if (id != null){
				for (int i = 0; i < EstatusSesiones.values().length; i++) {
					if (EstatusSesiones.values()[i].getId().equals(id)) {
						numeracionSesiones = EstatusSesiones.values()[i];
						break;
					}
				} 
			}
			return numeracionSesiones;
		}
	}
	
	public static enum TipoSesionesAbiertas {
		UNA_SESION(1L,"UNA_SESION")
		, DOS_SESION(2L,"DOS_SESION");
		private Long id;
		private String descripcion;
		
		private TipoSesionesAbiertas(Long id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		
		public String getDescripcion() {
			return descripcion;
		}

		public Long getId() {
			return id;
		}
		
		public static TipoSesionesAbiertas getTipoSesionesAbiertasById(Long id){
			TipoSesionesAbiertas numeracionTipoSesionesAbiertas = null;
			if (id != null){
				for (int i = 0; i < TipoSesionesAbiertas.values().length; i++) {
					if (TipoSesionesAbiertas.values()[i].getId().equals(id)) {
						numeracionTipoSesionesAbiertas = TipoSesionesAbiertas.values()[i];
						break;
					}
				} 
			}
			return numeracionTipoSesionesAbiertas;
		}
	}
	
	public static enum AccesoLogeo {
		
		  DESBLOQUEADO(1l,"DESBLOQUEADO")
		, BLOQUEADO_POR_INTENTOS(2l,"BLOQUEADO POR INTENTOS")
		, BLOQUEADO_POR_INACTIVIDAD(3l,"BLOQUEADO POR INACTIVIDAD")
		, BLOQUEADO_POR_RESPUESTAS_EQUIVOCADAS(4l,"BLOQUEADO POR RESPUESTAS EQUIVOCADAS");

		private Long clave;
		private String descripcion;
		
		private AccesoLogeo(Long clave, String descripcion) {
			this.clave = clave;
			this.descripcion = descripcion;
		}
		
		public Long getClave() {
			return clave;
		}
		public String getDescripcion() {
			return descripcion;
		}
			
	}
	
	public static enum PrimeraVezLogeo {
		
		USUARIO_NUEVO(0l,"USUARIO_NUEVO")
		, USUARIO_EXISTENTE(1l,"USUARIO_EXISTENTE");

		private Long clave;
		private String descripcion;
		
		private PrimeraVezLogeo(Long clave, String descripcion) {
			this.clave = clave;
			this.descripcion = descripcion;
		}
		
		public Long getClave() {
			return clave;
		}
		public String getDescripcion() {
			return descripcion;
		}
			
	}
	
}
