package finanmadrid.dominio.regulatorios.cnbv_r04;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0411;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0415;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0417;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0419;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0419_1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0419_6;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0419_7;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0420;
import finanmadrid.persistencia.pojo.reportes.SqlReporte04630468;
import finanmadrid.persistencia.pojo.reportes.SqlReporte04640469;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0465;
import finanmadrid.persistencia.pojo.reportes.SqlReporte04660471;
import finanmadrid.persistencia.pojo.reportes.SqlReporte04670472;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0470;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntE1E2;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntE1E3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntE2E1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntE2E3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntE3E1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntE3E2;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntIntE1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntIntE2;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntIntE3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntNvo;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntReesE1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalE1E2;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalE1E3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalE2E1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalE2E3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalE3E1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalE3E2;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalFallE1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalFallE2;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalFallE3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalLiqE1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalLiqE2;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalLiqE3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalVenE1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalVenE2;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalVenE3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SfE1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SfE2;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SfE3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SiE1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SiE2;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SiE3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte430;
import finanmadrid.persistencia.pojo.reportes.SqlReporte431;
import finanmadrid.persistencia.pojo.reportes.SqlReporte432;
import finanmadrid.persistencia.pojo.reportes.SqlReporte433;
import finanmadrid.persistencia.pojo.reportes.SqlReporte434;
import finanmadrid.persistencia.pojo.reportes.SqlReporte437;
import finanmadrid.persistencia.pojo.reportes.SqlReporte438;
import finanmadrid.persistencia.pojo.reportes.SqlReporte440;
import finanmadrid.persistencia.pojo.reportes.SqlReporte442;
import finanmadrid.persistencia.pojo.reportes.SqlReporte443;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface ConsultasCNBVService {	
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte0411> consultarContenido04411(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte0411> consultarContenido04411Sc(Long idPeriodo) throws FinanMadridException;

	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte0411> consultarContenido04411Sp(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte0411> consultarContenido04411EprcCon(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte0411> consultarContenido04411EprcCom(Long idPeriodo) throws FinanMadridException;	
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte0415> consultarContenido04415(Long idPeriodo, boolean detalle) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte0417> consultarContenido04417(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte0419> consultarContenido04419(Long idPeriodo) throws FinanMadridException;

	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte0419> consultarContenido04419A(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<?> consultarContenido04419T(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte0419_7> consultarContenido044191(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte0419_6> consultarContenido044192(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte0419_1> consultarContenido044193(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte0419> consultarContenido044194(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte0419> consultarContenido044195(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte0419> consultarContenido044196(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte0419> consultarContenido044197(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte0420> consultarContenido04420(Long idPeriodo) throws FinanMadridException;
	
	//420 ETAPA 3 INICIO
	/**
	 * 
	 * @param idPeriodo
	 * @param etapa
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte420424SiE3> consultarContenido04420Si(Long idPeriodo, Long etapa) throws FinanMadridException;	

	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte420424SEntE1E3> consultarContenido04420SE1E3(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte420424SEntE2E3> consultarContenido04420SE2E3(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte420424SEntIntE3> consultarContenido04420SEntIntE3(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte420424SSalLiqE3> consultarContenido04420SSalLiqE3(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte420424SSalFallE3> consultarContenido04420SSalFallE3(Long idPeriodo) throws FinanMadridException;

	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte420424SSalVenE3> consultarContenido04420SSalVenE3(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte420424SSalE3E1> consultarContenido04420SSalE3E1(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte420424SSalE3E2> consultarContenido04420SSalE3E2(Long idPeriodo) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param idPeriodo
	 * @param etapa
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte420424SfE3> consultarContenido04420Sf(Long idPeriodo, Long etapa) throws FinanMadridException;	
	//420 ETAPA 3 FIN
	
	//424 ETAPA 1 INICIO
	/**
	 * 
	 * @param idPeriodo
	 * @param etapa
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte420424SiE1> consultarContenido04420SiE1(Long idPeriodo, Long etapa) throws FinanMadridException;
		
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte420424SEntNvo> consultarContenido04420SEntNvo(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte420424SEntE2E1> consultarContenido04420SE2E1(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte420424SEntE3E1> consultarContenido04420SE3E1(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte420424SEntIntE1> consultarContenido04420SEntIntE1(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte420424SEntReesE1> consultarContenido04420SEntReesE1(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte420424SSalLiqE1> consultarContenido04420SSalLiqE1(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte420424SSalFallE1> consultarContenido04420SSalFallE1(Long idPeriodo) throws FinanMadridException;	

	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte420424SSalVenE1> consultarContenido04420SSalVenE1(Long idPeriodo) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte420424SSalE1E2> consultarContenido04420SSalE1E2(Long idPeriodo) throws FinanMadridException;

	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte420424SSalE1E3> consultarContenido04420SSalE1E3(Long idPeriodo) throws FinanMadridException;	
	
	/**
	 * 
	 * @param idPeriodo
	 * @param etapa
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte420424SfE1> consultarContenido04420SfE1(Long idPeriodo, Long etapa) throws FinanMadridException;	
	//424 ETAPA 1 FIN
	
	//424 ETAPA 2 INICIO
	/**
	 * 
	 * @param idPeriodo
	 * @param etapa
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte420424SiE2> consultarContenido04420SiE2(Long idPeriodo, Long etapa) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte420424SEntE1E2> consultarContenido04420SE1E2(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte420424SEntE3E2> consultarContenido04420SE3E2(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte420424SEntIntE2> consultarContenido04420SEntIntE2(Long idPeriodo) throws FinanMadridException;	
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte420424SSalLiqE2> consultarContenido04420SSalLiqE2(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte420424SSalFallE2> consultarContenido04420SSalFallE2(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte420424SSalVenE2> consultarContenido04420SSalVenE2(Long idPeriodo) throws FinanMadridException;	
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte420424SSalE2E1> consultarContenido04420SSalE2E1(Long idPeriodo) throws FinanMadridException;

	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte420424SSalE2E3> consultarContenido04420SSalE2E3(Long idPeriodo) throws FinanMadridException;	
	
	/**
	 * 
	 * @param idPeriodo
	 * @param etapa
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte420424SfE2> consultarContenido04420SfE2(Long idPeriodo, Long etapa) throws FinanMadridException;
	//424 ETAPA 2 FIN
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte0420> consultarContenido04424(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte442> ejecutarConsultaContenido04442(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte443> consultarContenido04443(Long idPeriodo, final Long idUsuario) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte430> consultarContenido04463(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte431> consultarContenido04464(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte432> consultarContenido04465(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte433> consultarContenido04466(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte434> consultarContenido04467(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte04630468> consultarContenido04468(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte04640469> consultarContenido04469(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte437> consultarContenido04470(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte438> consultarContenido04471(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte04670472> consultarContenido04472(Long idPeriodo) throws FinanMadridException;

	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporte440> consultarContenido04473(Long idPeriodo) throws FinanMadridException;

}
