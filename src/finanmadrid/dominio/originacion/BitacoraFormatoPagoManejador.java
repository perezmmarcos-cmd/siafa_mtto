/**
 * 
 */
package finanmadrid.dominio.originacion;

import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTBitacoraFormatopago;
import finanmadrid.persistencia.pojo.FmatfTCatStatusFormatopago;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;

/**
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class BitacoraFormatoPagoManejador extends SiafaManejador implements BitacoraFormatoPagoService {

	/* (non-Javadoc)
	 * @see finanmadrid.dominio.originacion.FormatoPagoService#guardarEstatusPagado(java.lang.Long, java.lang.Long)
	 */
	@Override
	public void guardarEstatusPagado(final Long idProsOper, final Long idUsuario) throws FinanMadridException {
		try {
			
			ProspectoOperaciones solicitud = (ProspectoOperaciones) findById(idProsOper,ProspectoOperaciones.class);
			solicitud.setFmatfTCatStatusFormatopago(new FmatfTCatStatusFormatopago(SiafaConstantes.ESTATUS_SOLICITUD_PA));
			guardar(solicitud);
			
			guardarBitacora(idProsOper, SiafaConstantes.ESTATUS_SOLICITUD_TE, idUsuario);

		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al guardar estatus pagado");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.originacion.FormatoPagoService#guardarBitacora(java.lang.Long, java.lang.Long, java.lang.Long)
	 */
	@Override
	public void guardarBitacora(Long idProsOper, Long estatusAnterior, Long idUsuario) throws FinanMadridException {
		try {
			
			long diffInMillies = 0;	
			FmatfTBitacoraFormatopago bitacoraFormato = new FmatfTBitacoraFormatopago();
			
			List<FmatfTBitacoraFormatopago> fmatfTBitacoraFormatoPago = (List<FmatfTBitacoraFormatopago>) findByProperties(FmatfTBitacoraFormatopago.class, "prospectoOperaciones.idProsOper = ? and fmatfTCatStatusFormatopago.idStatusFormatopago = ?", idProsOper, SiafaConstantes.ESTATUS_SOLICITUD_TE);
			
			if(!fmatfTBitacoraFormatoPago.isEmpty()){
				for(FmatfTBitacoraFormatopago fbp : fmatfTBitacoraFormatoPago) {
					bitacoraFormato = fbp;
				}
				
				bitacoraFormato.setFechaFinal(new Date());
				diffInMillies = bitacoraFormato.getFechaFinal().getTime() - bitacoraFormato.getFechaInicial().getTime();
				diffInMillies = TimeUnit.MINUTES.convert(diffInMillies, TimeUnit.MILLISECONDS);
				bitacoraFormato.setDuracion(Long.toString(diffInMillies));
				
				if(idUsuario != null) {
					List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) findByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? and id.catPerfiles.cvePerfil = ?", idUsuario, new Long(132));
					if(!relUsuarioPerfiles.isEmpty()) {
						bitacoraFormato.setCatUsuarios(new CatUsuarios(idUsuario));
					}
				}
				
				guardar(bitacoraFormato);
			}

		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al guardar estatus pagado");
		}
	}
}
