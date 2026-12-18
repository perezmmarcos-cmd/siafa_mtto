package finanmadrid.dominio.autorizaciones.detalleSolicitud;

import org.apache.commons.lang.StringUtils;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class CalificarIndicePerfil {
	
	
	public static int obtieneIndice(Long cvePerfil) throws FinanMadridException, ValidationException {
		try {
			int indice = -1;
			
			String parametrosArray[] =
				{
					ParametrosSistema.obtenerValor(IndiceParametros.PERF_OP_ANALISTA)
					, ParametrosSistema.obtenerValor(IndiceParametros.PERF_OP_ASESOR_EXT)
					, ParametrosSistema.obtenerValor(IndiceParametros.PERF_OP_ASESOR_FMM)
					, ParametrosSistema.obtenerValor(IndiceParametros.PERF_OP_COORD_COMERCIAL)
					, ParametrosSistema.obtenerValor(IndiceParametros.PERF_OP_DIRECTOR_COMERCIAL)
					, ParametrosSistema.obtenerValor(IndiceParametros.PERF_OP_DIRECTOR_CREDITO)
					, ParametrosSistema.obtenerValor(IndiceParametros.PERF_OP_DIRECTOR_GENERAL)
					, ParametrosSistema.obtenerValor(IndiceParametros.PERF_OP_GERENTE_CREDITO)
					, ParametrosSistema.obtenerValor(IndiceParametros.PERF_OP_SUPERVISOR_CREDITO)
					, ParametrosSistema.obtenerValor(IndiceParametros.PERF_OP_MESA_CONTROL)
					
				};
			
			if (parametrosArray == null || parametrosArray.length <= 0) {
				throw new ValidationException("error.validacion","No existen perfiles configurados para autorización de solicitudes");
			}
			
			for (String parametro: parametrosArray) {
				
				if (StringUtils.isEmpty(parametro)) {
					throw new ValidationException("error.validacion","Error en la configuracion de parametro, valor vacío");
				}
				
				String[] parametroSeparado  =	parametro.split(",");
				if (parametroSeparado == null || parametroSeparado.length != 3) {
					throw new ValidationException("error.validacion","Error en la configuracion de parametro, no cumple con el formato obligatorio  'cvePerfil,descripcion,indice' ");
				}
					
				String cvePerfilString = parametroSeparado[0];
				if (StringUtils.isEmpty(cvePerfilString)){
					throw new ValidationException("error.validacion","Error en la configuracion de parametro, cvePerfil vacío");
				}

				Long cvePerfilParam = null;
				try {
					cvePerfilParam  = Long.valueOf(cvePerfilString);	
				} catch (NumberFormatException e) {
					throw new FinanMadridException(e,"error.general","Error en la configuracion de parametro, cvePerfil no es de tipo númerico");		
				}
				
				if (cvePerfilParam == null){
					throw new ValidationException("error.validacion","Error en la configuracion de parametro, cvePerfil vacío");
				}
				
				if (cvePerfilParam.equals(cvePerfil)) {
					
					String indiceString = parametroSeparado[2];
					
					if (StringUtils.isEmpty(indiceString)) {
						throw new ValidationException("error.validacion","Error en la configuracion de parametro, indice vacío");
					}	
					
					try {
						indice = Integer.valueOf(indiceString);
					} catch (NumberFormatException e) {
						throw new FinanMadridException(e,"error.general","Error en la configuracion de parametro, cveindice no es de tipo númerico");		
					}
					break;
					
				}
			}
			
			return indice;

		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al obtener indice de perfil autorizado para calificar solicitudes");
		}
	}
	
	
}
