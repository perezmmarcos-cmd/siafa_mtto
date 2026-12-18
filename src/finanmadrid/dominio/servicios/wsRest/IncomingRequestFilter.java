package finanmadrid.dominio.servicios.wsRest;

import java.io.IOException;

import javax.ws.rs.WebApplicationException;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerRequestFilter;
import javax.ws.rs.container.PreMatching;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.Provider;
import javax.ws.rs.ext.ReaderInterceptor;
import javax.ws.rs.ext.ReaderInterceptorContext;

//@PreMatching
@Provider
public class IncomingRequestFilter implements ReaderInterceptor {

	@Override
	public Object aroundReadFrom(ReaderInterceptorContext arg0)
			throws IOException, WebApplicationException {
		// TODO Auto-generated method stub
		return null;
	}

//	@Override
//	public void filter(ContainerRequestContext requestContext) throws IOException {
//
//		String xAuth = requestContext.getHeaderString("x-auth");
//		if(xAuth==null || xAuth.isEmpty()){
//			requestContext.abortWith(Response.status(Response.Status.UNAUTHORIZED).build());
//			System.out.println("Entro al filter");
//			return;
//		}
//	}

}
