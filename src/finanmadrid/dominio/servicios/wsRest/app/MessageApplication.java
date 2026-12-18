package finanmadrid.dominio.servicios.wsRest.app;

import java.util.HashSet;
import java.util.Set;
import javax.ws.rs.core.Application;
import finanmadrid.dominio.servicios.wsRest.*;

public class MessageApplication extends Application {

	public Set<Class<?>> getClasses(){
		
		HashSet<Class<?>> set =new HashSet<Class<?>>();
		set.add(ServicioClienteSubprime.class);
		set.add(ServicioCalificacionPLD.class);
		set.add(IncomingRequestFilter.class);
		set.add(ServicioEstadosDeCuenta.class);
		
		return set;
	}
	//    private Set<Object> singletons = new HashSet<Object>();

//    public MessageApplication() {
////    	singletons.add(new JsonWriter ());
//        singletons.add(new ServicioCalificacionPLD());
//    }
//
//    @Override
//    public Set<Object> getSingletons() {
//        return singletons;
//    }
}
