package finanmadrid.dominio.cobranza;

import java.util.ArrayList;
import java.util.List;

import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;

import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.AdminUsrManejador;
import finanmadrid.dominio.AdminUsrService;
import finanmadrid.dominio.tarifas.FacultadesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Cobradores;
import finanmadrid.persistencia.pojo.RelCarteraEmpresa;


@SuppressWarnings("unchecked")
public class CatalogosCobranza extends RulesCarteraManejador implements CatalogosCobranzaService
{
	
	private AdminUsrService adminUsrManejador;
	private FacultadesService facultadesManejador;
	
	private static String facultad_cobradores = "COBRAN_SUPERVISOR";

	public List<NombreValor> mkCatCobraEmp(String idEmpresa) throws FinanMadridException 
	{
		AdminUsrManejador uhandler = new AdminUsrManejador();
		List<NombreValor> cobraEmps = new ArrayList<NombreValor>();
		List<Cobradores> cobras = findCobraActEmp(idEmpresa);
		for (Cobradores cobra : cobras) 
		{
			cobraEmps.add(new NombreValor(Decora.getFullName(uhandler.getDatosFUsr(cobra.getCatUsuarios())), cobra.getIdCobrador() + ""));
		}
		Parser.orderLNV(cobraEmps);
		return cobraEmps;
	}
	/**
	 * 
	 */
	public List<NombreValor> mkCatCobraEmpPerfil(String idEmp,CatUsuarios usuario ) throws FinanMadridException 
	{
        return getEmpresaPerfil( usuario, idEmp);
        
		
	}
	public List<NombreValor> getEmpresaPerfil(CatUsuarios usuario,String idCartera) throws NumberFormatException, FinanMadridException{
		//boolean isSupervisor =ejecutarPerfilesSupervisor(usuario);
		boolean isSupervisor=facultadesManejador.validaFacultades(usuario, 
				facultad_cobradores);
	        if(isSupervisor){
	        	 return mkCatCobraEmp(idCartera);
	        }
	        else{
	        	//AdminUsrManejador uhandler = new AdminUsrManejador();
				List<NombreValor> cobraEmps = new ArrayList<NombreValor>();
				List<Cobradores> cobras = findCobraActEmpPerfil(idCartera, usuario.getIdUsuario());
				for (Cobradores cobra : cobras) 
				{
					cobraEmps.add(new NombreValor(Decora.getFullName(adminUsrManejador.getDatosFUsr(cobra.getCatUsuarios())), cobra.getIdCobrador() + ""));
				}
				Parser.orderLNV(cobraEmps);
				return cobraEmps;
	        }
	}
	/**
	 * 
	 */
	public List<NombreValor> mkCatEmpsCarte(String idCarte) 
	{
		List<NombreValor> cobraEmps = new ArrayList<NombreValor>();
		List<RelCarteraEmpresa> rces = (List<RelCarteraEmpresa>)  findByWhere("id.cartera.idCartera in ("+ idCarte+")", RelCarteraEmpresa.class);
		for (RelCarteraEmpresa rce : rces) 
		{
			cobraEmps.add(new NombreValor(rce.getId().getEmpresasCartera().getNombre(), rce.getId().getEmpresasCartera().getIdEmpresaCartera() + ""));
		}
		Parser.orderLNV(cobraEmps);
		return cobraEmps;
	}
	
	/**
	 * 
	 */
	

	
	
	
	
	
	
	
	@Override
	public List<NombreValor> mkCatEmpsCartePerfil(String idCarte,Long idUsuario) {
		List<NombreValor> cobraEmps = new ArrayList<NombreValor>();
		List<RelCarteraEmpresa> rces = (List<RelCarteraEmpresa>) findByWhere("id.cartera.idCartera in ("+ idCarte+")", RelCarteraEmpresa.class);
		for (RelCarteraEmpresa rce : rces) 
		{
			for(Cobradores cobrador:rce.getId().getEmpresasCartera().getCobradoreses()){
				if(cobrador.getCatUsuarios().getIdUsuario().longValue()==Long.valueOf(idUsuario).longValue()){
					cobraEmps.add(new NombreValor(rce.getId().getEmpresasCartera().getNombre(), rce.getId().getEmpresasCartera().getIdEmpresaCartera() + ""));					
				}
			}					
		}
		Parser.orderLNV(cobraEmps);
		return cobraEmps;
	}
	
	/**
	 * 
	 */
	public List<NombreValor>[] getCatasDB() throws FinanMadridException
	{
		List<NombreValor> catas[] = new List[2];
		CatalogosManejador chandler = new CatalogosManejador();
		catas[0] = chandler.mkEdo();
		catas[1] = chandler.cartesCobra();
		// catas[2] = chandler.empsCobra();
		return catas;
	}
	
	/**
	 * 
	 * @param cobranzaReporteForm
	 * @param catUsuarios
	 * @throws FinanMadridException 
	 */
	public boolean ejecutarPerfilesSupervisor(CatUsuarios catUsuarios) throws FinanMadridException {
		try {
			List<CatPerfiles> catPerfiles = new ArrayList<CatPerfiles>(adminUsrManejador.getPerfilesFromUser(catUsuarios));
			  for(CatPerfiles perfil:  catPerfiles){
//					if (perfil.getCvePerfil().intValue() == SingleCatParametros.getInstance().getPerfilSupervisorCobra().intValue()||
//							perfil.getCvePerfil().intValue() == SingleCatParametros.getInstance().getPerfilGerenteCobranza().intValue()||
//							perfil.getCvePerfil().intValue() == SingleCatParametros.getInstance().getPerfilDirectorCredito().intValue()){
						if (perfil.getCvePerfil().intValue() == ParametrosSistema.obtenerValorInt(IndiceParametros.PERFIL_SUPERV_COBRA).intValue() ||
								perfil.getCvePerfil().intValue() == ParametrosSistema.obtenerValorInt(IndiceParametros.PERFIL_GERENTE_COBRA).intValue() ||
								perfil.getCvePerfil().intValue() == ParametrosSistema.obtenerValorInt(IndiceParametros.PERFIL_DIRECTOR_CREDITO).intValue()
								) {	
						return true;
		        	}
		        }
		return false;
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "al ejecutar periles suspervisor");
		}
	}
	
	public AdminUsrService getAdminUsrManejador() {
		return adminUsrManejador;
	}
	public void setAdminUsrManejador(AdminUsrService adminUsrManejador) {
		this.adminUsrManejador = adminUsrManejador;
	}
	public void setFacultadesManejador(FacultadesService facultadesManejador) {
		this.facultadesManejador = facultadesManejador;
	}
	


}
