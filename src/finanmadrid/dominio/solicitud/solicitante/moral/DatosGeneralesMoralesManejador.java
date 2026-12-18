package finanmadrid.dominio.solicitud.solicitante.moral;

import java.util.List;

import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.domicilios.DomiciliosService;
import finanmadrid.dominio.solicitud.ProspectoService;
import finanmadrid.dominio.telefonos.TelefonosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.solicitud.solicitantes.SolicitantesAccionistasSqlFilter;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.InfJuridica;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.SqlRefComerciales;
import finanmadrid.persistencia.pojo.SqlSolicitantes;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.servicios.FilterService;

public class DatosGeneralesMoralesManejador extends SiafaManejador implements DatosGeneralesMoralesService {
	
	private RefComercialesService refComercialesManejador;
	private FilterService filterService;
	private ProspectoService prospectoManejador;
	private DomiciliosService domicilioManejador;
	private TelefonosService telefonosManejador;
	
	public void setRefComercialesManejador(RefComercialesService refComercialesManejador) {
		this.refComercialesManejador = refComercialesManejador;
	}

	public Morales getMoralByRfc(final String rfc) throws FinanMadridException {
		return (Morales) findUniqueByProperty("rfc", rfc, Morales.class);
	}

	public Morales getMoral(final ProspectoOperaciones prospectoOperacion, final Long idPersona, final TipoAccesorio tipoAccesorio, final Rol rol) throws FinanMadridException {
		Prospecto prospecto = new Prospecto(prospectoOperacion, idPersona, TipoPersona.MORAL.getId(), null, tipoAccesorio.getIdLong(), rol.getIdLong(), SiafaConstantes.ACTIVO);
		List<Prospecto> prospectos = prospectoManejador.findByEntity(prospecto);

		Morales moral = null;
		if (prospectos != null && prospectos.size() > 0) {
			moral = (Morales) findById(prospectos.get(0).getId().getIdAccesorio(), Morales.class);
		}
		return moral;
	}

	@Override
	public InfJuridica getInfJuridica(ProspectoOperaciones prospectoOperacion, Long idPersona, Long idRol) throws FinanMadridException {
		InfJuridica infJuridica = new InfJuridica();

		Prospecto prospecto = new Prospecto(prospectoOperacion, idPersona, TipoPersona.MORAL.getId(), null, TipoAccesorio.INFORMACION_JURIDICA_MORAL.getIdLong(), idRol,
				SiafaConstantes.ACTIVO);
		prospecto = (Prospecto) prospectoManejador.findUniqueByEntity(prospecto);

		infJuridica = (InfJuridica) findById(prospecto.getId().getIdAccesorio(), InfJuridica.class);
		return infJuridica;
	}

	@Override
	public ProspectosFisicos consultarProspectosFisico(final ProspectoOperaciones prospectoOperacion, final Long idPersona, final Long idRol) throws FinanMadridException {
		ProspectosFisicos prospectosFisicos = null;
		try {
			Prospecto prospecto = new Prospecto(prospectoOperacion, idPersona, TipoPersona.FISICA.getId(), null, TipoAccesorio.PROSPECTO_FISICO.getIdLong(), idRol,
					SiafaConstantes.ACTIVO);
			prospecto = (Prospecto) prospectoManejador.findUniqueByEntity(prospecto);
			prospectosFisicos = (ProspectosFisicos) findById(prospecto.getId().getIdAccesorio(), ProspectosFisicos.class);
		} catch (Exception e) {
			throw new FinanMadridException(e.getMessage());
		}

		return prospectosFisicos;
	}

	@Override
	public List<Telefonos> consultarTelefonos(ProspectoOperaciones prospectoOperaciones, Long idPersona, TipoPersona tipoPersona, Long idRol) throws FinanMadridException {
		return telefonosManejador.consultarTelefonos(prospectoOperaciones.getIdProsOper(), idPersona, tipoPersona, idRol);
	}

	@Override
	public List<Domicilios> consultarDomicilios(ProspectoOperaciones prospectoOperaciones, Long idPersona, TipoPersona tipoPersona, Long idRol) throws FinanMadridException {
		return domicilioManejador.consultarDomicilios(prospectoOperaciones, idPersona, tipoPersona, idRol);
	}

	@Override
	public List<SqlRefComerciales> consultarRefComerciales(final Long idProsOper) throws FinanMadridException {
		return refComercialesManejador.consultaRefComerciales(idProsOper);
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<SqlSolicitantes> consultarAccionistas(Long idProsOper) throws FinanMadridException {
		SolicitantesAccionistasSqlFilter sqlFilter = new SolicitantesAccionistasSqlFilter(idProsOper);
		List<SqlSolicitantes> solicitantesList = (List<SqlSolicitantes>) filterService.findBySqlFilter(sqlFilter);
		return solicitantesList;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setProspectoManejador(ProspectoService prospectoManejador) {
		this.prospectoManejador = prospectoManejador;
	}

	public void setDomicilioManejador(DomiciliosService domicilioManejador) {
		this.domicilioManejador = domicilioManejador;
	}

	public void setTelefonosManejador(TelefonosService telefonosManejador) {
		this.telefonosManejador = telefonosManejador;
	}
	
}