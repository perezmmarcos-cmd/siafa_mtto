package finanmadrid.dominio.expedientes;

import java.util.Date;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTBitExpedienteGuardado;
import finanmadrid.persistencia.pojo.FmatfTCatExpedientes;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;

public class ExpedientesBitActividadManejador extends SiafaManejador implements ExpedientesBitActividadService {

	@Override
	public void consultarProcesosActivos() throws FinanMadridException {
		// TODO Auto-generated method stub

	}

	@Override
	public void ejecutarEliminacionMasiva(Date fechaRegistro) throws FinanMadridException {
		// TODO Auto-generated method stub

	}

	@Override
	public void guardarFinalRegistro(Long idBitacora) throws FinanMadridException {
		try {
			FmatfTBitExpedienteGuardado fmatfTBitExpedienteGuardado = (FmatfTBitExpedienteGuardado) findUniqueByProperties(FmatfTBitExpedienteGuardado.class, "idBitExpGuardado =  ?   ",
					idBitacora);
			fmatfTBitExpedienteGuardado.setFecha(new Date());
			guardar(fmatfTBitExpedienteGuardado);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarFinalRegistro.");
		}
	}

	@Override
	public Long guardarInicioRegistro(Long contrato, Long idCatExpediente, String nombreExpediente, Integer tamanioExpediente, Long idUsuario) throws FinanMadridException {
		try {

//			Long ultimoNivel = getMaxID(FmatfTBitExpedienteGuardado.class, "idBitExpGuardado");
			double tamanio = tamanioExpediente;
			tamanio = tamanio / 1048576;

			FmatfTCatExpedientes catExpedientes = (FmatfTCatExpedientes) findById(idCatExpediente, FmatfTCatExpedientes.class);

			FmatfTBitExpedienteGuardado fmatfTBitExpedienteGuardado = new FmatfTBitExpedienteGuardado();
//			fmatfTBitExpedienteGuardado.setIdBitExpGuardado(ultimoNivel);
			fmatfTBitExpedienteGuardado.setProspectoOperaciones(new ProspectoOperaciones());
			fmatfTBitExpedienteGuardado.getProspectoOperaciones().setIdProsOper(contrato);
			fmatfTBitExpedienteGuardado.setCategoria(catExpedientes.getCategoria());
			fmatfTBitExpedienteGuardado.setTamanioArchivo(tamanio);
			fmatfTBitExpedienteGuardado.setCatUsuarios(new CatUsuarios());
			fmatfTBitExpedienteGuardado.getCatUsuarios().setIdUsuario(idUsuario);
			fmatfTBitExpedienteGuardado.setNombreArchivo(nombreExpediente);
			fmatfTBitExpedienteGuardado.setFecha(new Date());
			guardar(fmatfTBitExpedienteGuardado);
			return fmatfTBitExpedienteGuardado.getIdBitExpGuardado();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarInicioRegistro.");
		}
	}


}
