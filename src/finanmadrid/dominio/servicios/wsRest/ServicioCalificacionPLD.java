package finanmadrid.dominio.servicios.wsRest;


import java.util.Date;

import javax.servlet.ServletContext;
import javax.ws.rs.GET;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.Response.Status;

import org.springframework.context.ApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.AperturaConstantes.TipoPersonaSolicitud;
import finanmadrid.constantes.SiafaConstantes.NumeracionClasificacionPld;
import finanmadrid.dominio.pld.WSPldService;
import finanmadrid.dominio.servicios.wsRest.pojo.ClienteRes;
import finanmadrid.dominio.servicios.wsRest.pojo.Respuesta;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatPersonas;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatfTBitPld;
import finanmadrid.persistencia.pojo.FmatfTcatClasificacionRies;
import finanmadrid.persistencia.pojo.FmatfTpldValidacion;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.VwSolicitanteSimple;


@Path("/clientes")
public class ServicioCalificacionPLD {
	private WSPldService wsPldManejador;

	@GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response buscarCliente(@PathParam("id") String idPersonaParam,@Context ServletContext servletContext) {


		
		Long idPersona= new Long(idPersonaParam);
		
		ClienteRes cliente = new ClienteRes();
		ApplicationContext ctx = 
                WebApplicationContextUtils.getWebApplicationContext(servletContext);
		wsPldManejador= (WSPldService) ctx.getBean("wsPldService",WSPldService.class);

		try {
			VwSolicitanteSimple  listaFisicas  = (VwSolicitanteSimple)wsPldManejador.consultarFisicas(idPersona);
			
			if(listaFisicas!=null){
				//cliente.setIdPuc((listaFisicas.getIdPuc()==null?new Integer(0L):new Integer (listaFisicas.getIdPuc())));
				cliente.setPaterno(listaFisicas.getPaterno());
				cliente.setIdPersona(idPersona);
				cliente.setMaterno(listaFisicas.getMaterno());
				cliente.setNombre(listaFisicas.getNombre());
				cliente.setRfc(listaFisicas.getRfc());
				
			}
		} catch (FinanMadridException e) {
			e.printStackTrace();
		}
		
		System.out.println("Entro a metodo  buscarCliente");
        if(cliente.getIdPersona()==null)
        	return Response.status(Response.Status.NOT_FOUND).entity(cliente).build();
        else
        	return Response.status(Response.Status.OK).entity(cliente).build();	
		
    }
    
//    @POST
//    @Path("/post")
//    @Consumes(MediaType.APPLICATION_JSON)
//    public Response createMessage(Product product) {
//        
//        product.setName("sesfs");
//        product.setQty(222);
//        String result = "Restful example : " + product.getName();
//        
//        
//        return Response.status(200).entity(result).build();
//
//    }
	
	
	
	
    @PUT
    @Path("/actualizar/calificacion")
//    @Path("/{id}/{calificacion}")
    @Produces(MediaType.APPLICATION_JSON)
//    public  Response guardaCalificacion(@Context UriInfo info,@Context ServletContext servletContext){
    public  Response guardaCalificacion(@QueryParam("idCliente") Long idCliente ,@QueryParam("calificacion") Long  calificacion, 
    		 @QueryParam("comentarioDictamen") String comentario, @QueryParam("bloqueoPermanente") Boolean permanente, @QueryParam("estadoBiometria") Long biometria, @Context ServletContext servletContext){
//    		@PathParam("id") String idCliente, 
//    									@PathParam("calificacion") String calificacion){
    	
//    	String strIdPersona = info.getQueryParameters().getFirst("idCliente");
//        String calificacion = info.getQueryParameters().getFirst("calificacion");
        
        ClienteRes cliente = new ClienteRes();
        
        if(SiafaConstantes.CERO_LONG.equals(calificacion) && SiafaConstantes.CERO_LONG.equals(biometria) ){
        		cliente.setRespuesta(new Respuesta());
            	cliente.getRespuesta().setDescripcion("calificacion de riesgo y biometria son CERO, no hay datos que guardar");
            	return Response.status(Status.BAD_REQUEST).entity(cliente).build();//400	
        } 
        
        if(calificacion != null){
        	if(calificacion.intValue()!= 0 && calificacion.intValue()!= 1 &&calificacion.intValue()!= 2 &&calificacion.intValue()!= 3){
        		cliente.setRespuesta(new Respuesta());
            	cliente.getRespuesta().setDescripcion("El valor de la calificacion debe ser numerico entre 1 y 3");
            	return Response.status(Status.BAD_REQUEST).entity(cliente).build();//400	
        	}
        	
        } 
        if(idCliente == null){
        	cliente.setRespuesta(new Respuesta());
        	cliente.getRespuesta().setDescripcion("El valor dei identificador de persona debe ser numerico");
        	return Response.status(Status.BAD_REQUEST).entity(cliente).build();//400
        }
        	
        
        if(comentario == null){
        	cliente.setRespuesta(new Respuesta());
        	cliente.getRespuesta().setDescripcion("El valor dei identificador de comentario debe ser cadena");
        	return Response.status(Status.BAD_REQUEST).entity(cliente).build();//400
        }
        
        if(permanente == null){
        	cliente.setRespuesta(new Respuesta());
        	cliente.getRespuesta().setDescripcion("El valor dei identificador de bloqueo permanente debe ser verdadero o falso");
        	return Response.status(Status.BAD_REQUEST).entity(cliente).build();//400
        }

        if(permanente.equals(true)){
            cliente.setBloqueoPermanenteDescripcion("Se confirma el bloqueo permanente");
        }else if(permanente.equals(false)){
            cliente.setBloqueoPermanenteDescripcion("");
        }
        
        if(biometria != null){
        	if(biometria.intValue()!= 0 && biometria.intValue()!= 1 &&biometria.intValue()!= 2 &&biometria.intValue()!= 3){
        		cliente.setRespuesta(new Respuesta());
            	cliente.getRespuesta().setDescripcion("El valor de la biometria debe ser numerico entre 1 y 3");
            	return Response.status(Status.BAD_REQUEST).entity(cliente).build();//400	
        	}
        	
        }
 
        
        try {
        	ApplicationContext ctx =  WebApplicationContextUtils.getWebApplicationContext(servletContext);
    		wsPldManejador= (WSPldService) ctx.getBean("wsPldService",WSPldService.class);

    		if(calificacion != null){
    			if(SiafaConstantes.UNO_LONG.equals(calificacion)){
    				calificacion = NumeracionClasificacionPld.ALTO.getId();
    			}else if(SiafaConstantes.DOS_LONG.equals(calificacion)){
    				calificacion = NumeracionClasificacionPld.MEDIO.getId();
    			}else if(SiafaConstantes.TRES_LONG.equals(calificacion)){
    				calificacion  =NumeracionClasificacionPld.BAJO.getId();
    			}
    		}
    		
        	Long   idPersona =new Long(idCliente); 
        	Long   lCalificacion = new Long(calificacion);
        	String comentarioDicta = new String(comentario);
        	Long   idBiometria = null;
        	if(biometria != null){
        		idBiometria = new Long(biometria);
         	}
        	
        	VwSolicitanteSimple solicitante = (VwSolicitanteSimple) wsPldManejador.consultarFisicas(idPersona);
        	
        	if( (solicitante.getId() != null)  ){
        		if(solicitante.getIdPuc() !=null){
        			if( (solicitante.getId().getIdPersona() !=null && solicitante.getId().getIdProsOper()!=null) ){
        				String respuesta="El cliente se califico como: " +calificacion+ ", con biometria: "+idBiometria ;
            	    	System.out.println(respuesta);
            	    	cliente.setRespuesta(new Respuesta());
                    	cliente.getRespuesta().setDescripcion(respuesta);
            	        cliente.setIdPersona(solicitante.getId().getIdPersona());
            	        cliente.setIdPuc((solicitante.getIdPuc()==null?null:solicitante.getIdPuc().intValue()));
            	        cliente.setNombre(solicitante.getNombre());
            	        cliente.setMaterno(solicitante.getMaterno());
            	        cliente.setPaterno(solicitante.getPaterno());
            	        cliente.setRfc(solicitante.getRfc()); 
        			}else{
        				cliente.setRespuesta(new Respuesta());
                    	cliente.getRespuesta().setDescripcion("El cliente no se encontro");
                    	return Response.status(Status.BAD_REQUEST).entity(cliente).build();//400
        			}
        			
        	        
        	        
        		}else{
            		cliente.setRespuesta(new Respuesta());
                	cliente.getRespuesta().setDescripcion("El cliente no cuenta con IDPUC");
                	return Response.status(Status.BAD_REQUEST).entity(cliente).build();//400
            	}

        	}else{
        		cliente.setRespuesta(new Respuesta());
            	cliente.getRespuesta().setDescripcion("El cliente no se encontro");
            	return Response.status(Status.BAD_REQUEST).entity(cliente).build();//400
        	}
			
        	FmatfTpldValidacion fmatfTpldValidacion = wsPldManejador.consultarPld(solicitante.getId().getIdProsOper());
        	
    		if(fmatfTpldValidacion != null){
    			fmatfTpldValidacion.setFecha(new Date());
    			if(!"".equals(comentarioDicta)){
    				if(comentarioDicta != null){
    	    			fmatfTpldValidacion.setDictamen(comentarioDicta);
        			}
        		}
    			
    			if(!SiafaConstantes.CERO_LONG.equals(lCalificacion)){
    				fmatfTpldValidacion.setFmatfTcatClasificacionRies(new FmatfTcatClasificacionRies());
    				fmatfTpldValidacion.getFmatfTcatClasificacionRies().setIdClasificacion(lCalificacion);
    			}
//    			else{
//    				fmatfTpldValidacion.setFmatfTcatClasificacionRies(new FmatfTcatClasificacionRies());
//    				fmatfTpldValidacion.getFmatfTcatClasificacionRies().setIdClasificacion(SiafaConstantes.TRES_LONG);
//    			}
    			fmatfTpldValidacion.setCatPersonas(new CatPersonas(SiafaConstantes.UNO_LONG));
    			fmatfTpldValidacion.setUsuario("PUC_BUC");
    			fmatfTpldValidacion.setFisicas(new Fisicas(solicitante.getId().getIdPersona()));
    			if(permanente.equals(true)){
    				fmatfTpldValidacion.setBlockP("ACTIVO");
    			}else{
    				fmatfTpldValidacion.setBlockP(null);
    			}
    			if(!SiafaConstantes.CERO_LONG.equals(idBiometria)){
        			fmatfTpldValidacion.setIdBiometria(idBiometria);
    			}else{
    				fmatfTpldValidacion.setIdBiometria(null);
    			}
    			wsPldManejador.guardarPld(fmatfTpldValidacion);	
    		}else{
    			FmatfTpldValidacion fmatfTpldValidacionNuevo = new FmatfTpldValidacion();
    			fmatfTpldValidacionNuevo.setFecha(new Date());
       			if(!"".equals(comentarioDicta)){
    				if(comentarioDicta != null){
    						fmatfTpldValidacionNuevo.setDictamen(comentarioDicta);
    				}
    			}
    			if(!SiafaConstantes.CERO_LONG.equals(lCalificacion)){
    				fmatfTpldValidacionNuevo.setFmatfTcatClasificacionRies(new FmatfTcatClasificacionRies());
    				fmatfTpldValidacionNuevo.getFmatfTcatClasificacionRies().setIdClasificacion(lCalificacion);
    			}
//    			else{
//    				fmatfTpldValidacionNuevo.setFmatfTcatClasificacionRies(new FmatfTcatClasificacionRies());
//    				fmatfTpldValidacionNuevo.getFmatfTcatClasificacionRies().setIdClasificacion(SiafaConstantes.TRES_LONG);
//    			}
    			if(solicitante.getId().getIdProsOper() != null){
    				fmatfTpldValidacionNuevo.setProspectoOperaciones(new ProspectoOperaciones());
    				fmatfTpldValidacionNuevo.getProspectoOperaciones().setIdProsOper(solicitante.getId().getIdProsOper());
    			}
    			fmatfTpldValidacionNuevo.setCatPersonas(new CatPersonas(SiafaConstantes.UNO_LONG));
    			fmatfTpldValidacionNuevo.getCatPersonas().setTipoPersona(TipoPersonaSolicitud.TITULAR.getId());
    			fmatfTpldValidacionNuevo.setUsuario("PUC_BUC");
    			fmatfTpldValidacionNuevo.setIdTipoPerPld(TipoPersonaSolicitud.TITULAR.getId());
    			fmatfTpldValidacionNuevo.setFisicas(new Fisicas(solicitante.getId().getIdPersona()));
      			if(permanente.equals(true)){
      				fmatfTpldValidacionNuevo.setBlockP("ACTIVO");
    			}else{
    				fmatfTpldValidacionNuevo.setBlockP(null);
    			}
    			if(!SiafaConstantes.CERO_LONG.equals(idBiometria)){
    				fmatfTpldValidacionNuevo.setIdBiometria(idBiometria);
      			}else{
      				fmatfTpldValidacionNuevo.setIdBiometria(null);
      			}
    			wsPldManejador.guardarPld(fmatfTpldValidacionNuevo);	
    		}
          
			FmatfTBitPld fmatfTBitPld = new FmatfTBitPld();
			fmatfTBitPld.setCatUsuarios(new CatUsuarios(2686L));
			if(!SiafaConstantes.CERO_LONG.equals(lCalificacion)){
				fmatfTBitPld.setFmatfTcatClasificacionRies(new FmatfTcatClasificacionRies(calificacion));
			}
			fmatfTBitPld.setProspectoOperaciones(new ProspectoOperaciones(solicitante.getId().getIdProsOper()));
			fmatfTBitPld.setFecha(new Date());
   			if(!"".equals(comentarioDicta)){
				if(comentarioDicta != null){
					fmatfTBitPld.setDictamen(comentarioDicta);
				}
			}
			wsPldManejador.guardarBitacoraPld(fmatfTBitPld);	
			
			
    		
		} catch (FinanMadridException e) {
			e.printStackTrace();
		}
        
        if(cliente.getIdPersona() !=null)
        	return Response.status(Status.CREATED).entity(cliente).build();
        else
        	return Response.status(Status.NOT_FOUND).entity(cliente).build();
    }

    
    
    
    
	public void setWsPldManejador(WSPldService wsPldManejador) {
		this.wsPldManejador = wsPldManejador;
	}
    
    
}