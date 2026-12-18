package finanmadrid.dominio.servicios.wsRest;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletContext;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import org.springframework.context.ApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import finanmadrid.dominio.pld.WSPldService;
import finanmadrid.dominio.servicios.wsRest.pojo.ContratosRes;
import finanmadrid.dominio.servicios.wsRest.pojo.EstadoCuentaRes;
import finanmadrid.dominio.servicios.wsRest.pojo.Respuesta;
import finanmadrid.persistencia.pojo.VwConsultaContratos;
import finanmadrid.persistencia.pojo.VwConsultaEstadoCuenta;

@Path("/estadosCuenta")
public class ServicioEstadosDeCuenta {
	private WSPldService wsPldManejador;

	@GET
    @Path("/consultar")
    @Produces(MediaType.APPLICATION_JSON)
    public Response buscarContrato(@QueryParam("rfc") String rfcParam, @Context ServletContext servletContext) {
		
		EstadoCuentaRes estadoCuenta = new EstadoCuentaRes();
		List<EstadoCuentaRes> estadoCuentaPasoDosList = new ArrayList<EstadoCuentaRes>();
		
		ApplicationContext ctx = WebApplicationContextUtils.getWebApplicationContext(servletContext);
		wsPldManejador= (WSPldService) ctx.getBean("wsPldService",WSPldService.class);
		
		List<VwConsultaEstadoCuenta> contratoEdoCuentaPasoUnoList = new ArrayList<VwConsultaEstadoCuenta>();
		try {
			contratoEdoCuentaPasoUnoList = (List<VwConsultaEstadoCuenta>) wsPldManejador.consultarContrato(rfcParam);
			
			if(!contratoEdoCuentaPasoUnoList.isEmpty()) {
				for (VwConsultaEstadoCuenta element : contratoEdoCuentaPasoUnoList) {
					EstadoCuentaRes estadoCuentaFill = new EstadoCuentaRes();
					estadoCuentaFill.setContrato(element.getId().getNumeroContrato());
					estadoCuentaFill.setVehiculo(element.getId().getVehiculo());
					estadoCuentaFill.setRfc(element.getId().getRfc());
					estadoCuentaFill.setNombre(element.getNombre());
					estadoCuentaFill.setIdCliente(element.getIdPersona());
					estadoCuentaFill.setCelular(element.getNumeroCelular());
					estadoCuentaFill.setCorreo(element.getCorreoElectronico());
					estadoCuentaPasoDosList.add(estadoCuentaFill);
				}	
			}
			
			
//			if(contratoEdoCuenta != null)f{
//				estadoCuenta.setContrato(contrato);
//				estadoCuenta.setVehiculo(vehiculo);
//				if(contratoEdoCuenta.getId() != null){
//					estadoCuenta.setRfc(contratoEdoCuenta.getId().getRfc());
//				}else{
//					estadoCuenta.setRfc(rfcParam);
//				}
//				estadoCuenta.setNombre(contratoEdoCuenta.getNombre());
//				estadoCuenta.setIdCliente(contratoEdoCuenta.getIdPersona());
//				estadoCuenta.setCelular(contratoEdoCuenta.getNumeroCelular());
//				estadoCuenta.setCorreo(contratoEdoCuenta.getCorreoElectronico());
//				
//			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		if(estadoCuentaPasoDosList.isEmpty()){
        	estadoCuenta.setRespuesta(new Respuesta());
        	estadoCuenta.getRespuesta().setDescripcion("No se encontraron los datos del cliente");
        	return Response.status(Response.Status.OK).entity(estadoCuenta.getRespuesta().getDescripcion()).build();        	
        
        }else{
        	estadoCuenta.setRespuesta(new Respuesta());
        	estadoCuenta.getRespuesta().setDescripcion("Cliente encontrado");        	
        	return Response.status(Response.Status.OK).entity(estadoCuentaPasoDosList).build();
        }	
		
	}
	
	@GET
    @Path("/{persona}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response buscarContratos(@PathParam("persona") Long personaParam, @Context ServletContext servletContext) {
		Long persona = new Long(personaParam);
		
		ContratosRes contratos = new ContratosRes();
		ApplicationContext ctx = WebApplicationContextUtils.getWebApplicationContext(servletContext);
		wsPldManejador= (WSPldService) ctx.getBean("wsPldService",WSPldService.class);
		
		try {
			List<VwConsultaContratos> lstContratos = (List<VwConsultaContratos>) wsPldManejador.consultarContratos(persona);
			
			if(!lstContratos.isEmpty()){
				contratos.setLstContratos(new ArrayList<VwConsultaContratos>(lstContratos));
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		System.out.println("Entro a método buscarContratos");
        if(contratos.getLstContratos() != null){
        	contratos.setRespuesta(new Respuesta());
        	contratos.getRespuesta().setDescripcion("Contratos encontrados");        	
        	return Response.status(Response.Status.OK).entity(contratos).build();
        	
        }
        else{
        	contratos.setRespuesta(new Respuesta());
        	contratos.getRespuesta().setDescripcion("No se encontraron contratos para el cliente "+persona);
        	return Response.status(Response.Status.NOT_FOUND).entity(contratos).build();
        }
		
	}
	
	public void setWsPldManejador(WSPldService wsPldManejador) {
		this.wsPldManejador = wsPldManejador;
	}
	
}
