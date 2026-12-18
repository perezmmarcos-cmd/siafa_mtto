package finanmadrid.dominio.consultas;

import java.util.List;

import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Beneficiarios;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.InfJuridica;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.VwConsultaAvales;

public class ActualizarRfcCurpManejador extends SiafaManejador implements ActualizarRfcCurpService {

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ActualizarRfcCurpService#guardarCurpAvales(java.lang.Long, java.lang.String)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void guardarCurpAvales(Long idProsOPer,String curp, Long idPersona) throws FinanMadridException {
		
		
		List<Prospecto> prospecto = (List<Prospecto>) findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio in (4,9) and statusActivo = 'S'  and id.idPersona = ? order by id.idPersona desc ", idProsOPer,idPersona);

		
		//List<Prospecto> prospecto = (List<Prospecto>) findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' and id.idPersona = ? "+idProsOPer,idPersona);
		if(!prospecto.isEmpty()){
			for (Prospecto element : prospecto) {
				ProspectosFisicos prospectosFisicos =(ProspectosFisicos)findUniqueByProperties(ProspectosFisicos.class , "idProsFisico = ?", element.getId().getIdAccesorio());
				prospectosFisicos.setCurp(curp);
				guardar(prospectosFisicos);
			}
		}
		
	}

	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ActualizarRfcCurpService#guardarCurp(java.lang.Long, java.lang.String)
	 */
	@Override
	public void guardarCurp(Long idProsOPer,String curp) throws FinanMadridException {
		Prospecto prospecto =(Prospecto)findUniqueByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' ", idProsOPer);
		ProspectosFisicos prospectosFisicos =(ProspectosFisicos)findUniqueByProperties(ProspectosFisicos.class , "idProsFisico = ?", prospecto.getId().getIdAccesorio());
		prospectosFisicos.setCurp(curp);
		guardar(prospectosFisicos);
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ActualizarRfcCurpService#determinarFisicoMoral(java.lang.Long)
	 */
	@Override
	public Long determinarFisicoMoral(Long idProsOPer)throws FinanMadridException{
		try {
			Prospecto prospecto =(Prospecto)findUniqueByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio in (4,9) and statusActivo = 'S' ", idProsOPer);
			return prospecto.getId().getCatAccesorios().getTipoAccesorio();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en determinarFisicoMoral.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ActualizarRfcCurpService#determinarRfcExistenteFisicas(java.lang.Long, java.lang.String)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public Long determinarRfcExistenteFisicas(String rfc)throws FinanMadridException{
		try {
			Long idPersona = 0L;
			List<Fisicas> fisicas =(List<Fisicas>)findByProperties(Fisicas.class , "idPersona != ?", 0L);
			int cont = 0;
			for (Fisicas elemento : fisicas) {
				if(rfc.equals(elemento.getRfc())){
					idPersona = elemento.getIdPersona();
					cont++;
				}
			}
			if(cont>0){
				return idPersona;
			}else{
				return 0L;
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en determinarRfcExistenteFisicas.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ActualizarRfcCurpService#determinarRfcExistenteMorales(java.lang.Long, java.lang.String)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public Long determinarRfcExistenteMorales(String rfc)throws FinanMadridException{
		try {
			Long idPersona = 0L;
			List<Morales> morales =(List<Morales>)findByProperties(Morales.class , "idPersona != ?", 0L);
			int cont = 0;
			for (Morales elemento : morales) {
				if(rfc.equals(elemento.getRfc())){
					idPersona = elemento.getIdPersona();
					cont++;
				}
			}
			if(cont>0){
				return idPersona;
			}else{
				return 0L;
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en determinarRfcExistenteMorales.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ActualizarRfcCurpService#guardarRfcNaturalFisicoMoral(java.lang.Long, java.lang.String)
	 */
	@Override
	public void guardarRfcNaturalFisicoMoral(Long idPersona, Long idProsOPer,String rfc, Long idRol) throws FinanMadridException {
		try {
			String complementoConsulta = "";
			if(new Long (0L).equals(idPersona)){
					complementoConsulta = "";
			}else{
					complementoConsulta = "and id.idPersona = "+idPersona+"";
			}

			Prospecto prospecto =(Prospecto)findUniqueByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = "+idRol+" "+complementoConsulta+" and id.catAccesorios.tipoAccesorio in (4,9) and statusActivo = 'S' ", idProsOPer);

			
			if(new Long(TipoAccesorio.PROSPECTO_FISICO.getId()).equals(prospecto.getId().getCatAccesorios().getTipoAccesorio())){
				Fisicas fisicas =(Fisicas)findUniqueByProperties(Fisicas.class , "idPersona = ?", prospecto.getId().getIdPersona());
				fisicas.setRfc(rfc);
				guardar(fisicas);		
			}else if(new Long(TipoAccesorio.PROSPECTOS_MORALES.getId()).equals(prospecto.getId().getCatAccesorios().getTipoAccesorio())){
				Morales morales =(Morales)findUniqueByProperties(Morales.class , "idPersona = ?", prospecto.getId().getIdPersona());
				morales.setRfc(rfc);
				guardar(morales);		
			}
				if(new Long (1L).equals(idRol)){
					ProspectoOperaciones prospectoOperaciones =(ProspectoOperaciones)findUniqueByProperties(ProspectoOperaciones.class , "idProsOper = ?  ", idProsOPer);
					prospectoOperaciones.setRfc(rfc);
					guardar(prospectoOperaciones);			
				}
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarRfcNaturalFisicoMoral.");
		}

		
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ActualizarRfcCurpService#guardarRfcProspecto(java.lang.Long, java.lang.String)
	 */
	@Override
	public void guardarRfcProspecto(Long idProsOPer,String rfc) throws FinanMadridException{
		try {
			ProspectoOperaciones prospectoOperaciones =(ProspectoOperaciones)findUniqueByProperties(ProspectoOperaciones.class , "idProsOper = ?", idProsOPer);
			prospectoOperaciones.setRfc(rfc);
			guardar(prospectoOperaciones);			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarRfcProspecto.");
		}

	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ActualizarRfcCurpService#obtenerRfc(java.lang.Long)
	 */
	@Override
	public String obtenerRfc(Long idProsOPer) throws FinanMadridException {
		ProspectoOperaciones prospectoOperaciones =(ProspectoOperaciones)findUniqueByProperties(ProspectoOperaciones.class , "idProsOper = ?", idProsOPer);
		if(prospectoOperaciones != null){
			return prospectoOperaciones.getRfc();
		}else{
			return "";	
		}	
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ActualizarRfcCurpService#obtenerCurp(java.lang.Long)
	 */
	@Override
	public String obtenerCurp(Long idProsOPer) throws FinanMadridException {
		Prospecto prospecto =(Prospecto)findUniqueByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' ", idProsOPer);
		if(prospecto!= null){
			ProspectosFisicos prospectosFisicos =(ProspectosFisicos)findUniqueByProperties(ProspectosFisicos.class , "idProsFisico = ?", prospecto.getId().getIdAccesorio());
			return prospectosFisicos.getCurp();
		}else{
			return "";
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ActualizarRfcCurpService#guardarRfcFisicas(java.lang.Long, java.lang.Long, java.lang.String, java.lang.Long, java.util.List, java.lang.Long)
	 */
	public void guardarRfcFisicas(Long idProsOper,Long idPersona,String rfc, Long idPersonaAactualizar,List<Prospecto> listaProspecto, Long idRol) throws FinanMadridException{
		try {

			for (Prospecto prospecto : listaProspecto) {
				prospecto.getId().setIdPersona(idPersona);
				guardar(prospecto);			
			}
			
			Fisicas fisicas =(Fisicas)findUniqueByProperties(Fisicas.class , "idPersona = ?", idPersona);
			fisicas.setRfc(rfc);
			guardar(fisicas);		
	
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarRfcConExistenciaEnFisicas.");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ActualizarRfcCurpService#guardarRfcMorales(java.lang.Long, java.lang.String, java.lang.Long, java.util.List, java.lang.Long)
	 */
	public void guardarRfcMorales(Long idProsOper, String rfc, Long idPersona,List<Prospecto> listaProspecto, Long idRol) throws FinanMadridException{
		try {
			
			for (Prospecto elemento : listaProspecto) {
				elemento.getId().setIdPersona(idPersona);
				guardar(elemento);			
			}
			
			Morales morales =(Morales)findUniqueByProperties(Morales.class , "idPersona = ?", idPersona);
			morales.setRfc(rfc);
			guardar(morales);		
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarRfcConExistenciaEnMorales.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ActualizarRfcCurpService#obtenerListaProspectoAeliminar(java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	public List<Prospecto> obtenerListaProspectoAeliminar(Long idPersonaAactualizar, Long idRol)throws FinanMadridException{
		try {
			List<Prospecto> prospectoLista =(List<Prospecto>)findByProperties(Prospecto.class , "id.idPersona = ? and id.catRoles.idRol = "+idRol+" and statusActivo = 'S' ", idPersonaAactualizar);
			return prospectoLista;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerListaProspectoAeliminar.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ActualizarRfcCurpService#eliminarRfc(java.lang.Long, java.lang.String, java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eliminarRfc(Long idPersona,String rfc, Long idPersonaAactualizar, Long idRol) throws FinanMadridException{
		try {
			List<Prospecto> prospectoLista =(List<Prospecto>)findByProperties(Prospecto.class , "id.idPersona = ? and id.catRoles.idRol = "+idRol+" and statusActivo = 'S' ", idPersonaAactualizar);
			for (Prospecto prospecto : prospectoLista) {
				
				eliminar(prospecto);			
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarRfcConExistenciaEnFisicas.");
		}
	}
	/*
	 * 	(non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ActualizarRfcCurpService#consultarIdPersonaActualizarFisicas(java.lang.Long)
	 */
	public Long consultarIdPersonaActualizarFisicas(Long idProsOper)throws FinanMadridException{
		try {
			Prospecto idPersonaAmodificar =(Prospecto)findUniqueByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' ", idProsOper);
			return idPersonaAmodificar.getId().getIdPersona();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarRfcAactualizarFisicas.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ActualizarRfcCurpService#consultarIdPersonaActualizarMorales(java.lang.Long)
	 */
	public Long consultarIdPersonaActualizarMorales(Long idProsOper, Long idRol)throws FinanMadridException{
		try {
			Prospecto idPersonaAmodificar =(Prospecto)findUniqueByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = ? and id.catAccesorios.tipoAccesorio = 9 and statusActivo = 'S' ", idProsOper, idRol);
			return idPersonaAmodificar.getId().getIdPersona();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarRfcAactualizarMorales.");
		}
	}

	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ActualizarRfcCurpService#obtenerObligadoSolidario(java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	public List<VwConsultaAvales> obtenerObligadoSolidario(Long idProsOper)throws FinanMadridException{
		try {
			List<VwConsultaAvales> avalesList =(List<VwConsultaAvales>)findByProperties(VwConsultaAvales.class , "id.idProsOper = ? and id.statusActivo = 'S' order by id.idPersona asc  ", idProsOper);
			return avalesList;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerObligadoSolidario.");
		}
		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ActualizarRfcCurpService#determinarFisicoMoralAval(java.lang.Long, java.lang.Long)
	 */
	public Long determinarFisicoMoralAval(Long idProsOPer, Long idPersona)throws FinanMadridException{
		try {
			Prospecto prospecto =(Prospecto)findUniqueByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio in (4,9) and statusActivo = 'S' and id.idPersona = ? ", idProsOPer,idPersona);
			return prospecto.getId().getCatAccesorios().getTipoAccesorio();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en determinarFisicoMoralAval.");
		}
	}
	
	public void guardarBeneficiario(Long idBeneficiario, String rfc)throws FinanMadridException{
		try {
			Beneficiarios beneficiarios =(Beneficiarios)findUniqueByProperties(Beneficiarios.class , "idBeneficiario = ? ", idBeneficiario);
			beneficiarios.setRfc(rfc);
			guardar(beneficiarios);
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarBeneficiario.");
		}
	}
	
	@SuppressWarnings("unchecked")
	public List<Beneficiarios> consultarBeneficiario(Long idProsOper)throws FinanMadridException{
		try {
			Long beneficiario1 =0L,beneficiario2 =0L;
			int cont=0;
			List<Prospecto> prospecto =(List<Prospecto>)findByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 19 and statusActivo = 'S' ", idProsOper);
				
			for (Prospecto elem : prospecto) {
				if(cont ==0){
					beneficiario1 = elem.getId().getIdAccesorio();
					cont++;
				}
				if(cont ==2){
					beneficiario2 = elem.getId().getIdAccesorio();
				}
				cont++;
				elem.getId().getIdAccesorio();
			}
			
			
			List<Beneficiarios> beneficiarios =(List<Beneficiarios>)findByProperties(Beneficiarios.class , "idBeneficiario = ? or idBeneficiario = ? ", beneficiario1,beneficiario2);
			return beneficiarios;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarBeneficiario.");
		}
	}
	
	
	/*¨
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ActualizarRfcCurpService#guardarRepresentanteLegal(java.lang.Long, java.lang.String)
	 */
	public void guardarRepresentanteLegal(Long idProsOper, String rfc)throws FinanMadridException{
		try {
			Prospecto prospecto =(Prospecto)findUniqueByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 12 and statusActivo = 'S' ", idProsOper);
			InfJuridica infJuridica =(InfJuridica)findUniqueByProperties(InfJuridica.class , "idInfJuridica = ? ", prospecto.getId().getIdAccesorio());
			infJuridica.setRfcRepresentanteLegal(rfc);
			guardar(infJuridica);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarRepresentanteLegal.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ActualizarRfcCurpService#consultarRepresentanteLegal(java.lang.Long)
	 */
	public InfJuridica consultarRepresentanteLegal(Long idProsOper)throws FinanMadridException{
		try {
			Prospecto prospecto =(Prospecto)findUniqueByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 12 and statusActivo = 'S' ", idProsOper);
			InfJuridica infJuridica =(InfJuridica)findUniqueByProperties(InfJuridica.class , "idInfJuridica = ? ", prospecto.getId().getIdAccesorio());
			return infJuridica;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarRepresentanteLegal.");
		}
	}
	

}
