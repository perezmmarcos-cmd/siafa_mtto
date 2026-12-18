package hildebrando.framework.util;

/**
 * <p>Título: </p>
 * <p>Descripción: </p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Empresa: </p>
 * @author Daniel Pulido
 * @version 1.0
 */

public class ConsultaFiltro {
  public ConsultaFiltro() {
  }

  /**
   * <p>Descripción: Genera un filtro para una query en base al RFC y TipoPrescriptor del</p>
   * <p>usuario firmado en sessión.</p>
   * @param pstrRfc rfc del prescriptor, pstrPres tipo de prescriptor.
   * @return String rstrFiltro filtro generado.
   */
  public static String filtro_RfcTipoPres(String pstrRfc, String pstrPres){
    StringBuffer rstrFiltro = new StringBuffer();

    if (pstrPres.equals("F")) {
      rstrFiltro.append(" AND P.TIPO_PRESCRIPTOR='A' ORDER BY  P.PRES_RFC");
    }

    if (pstrPres.equals("G")) {
      rstrFiltro.append(" AND P.TIPO_PRESCRIPTOR = 'A'");
      rstrFiltro.append(" AND P.GES_RFC = '" + pstrRfc + "'");
      rstrFiltro.append(" ORDER BY  P.PRES_RFC");
    }

    if (pstrPres.equals("P")) {
      rstrFiltro.append(" AND P.TIPO_PRESCRIPTOR = 'A'");
      rstrFiltro.append(" AND P.AGT_RFC = '" + pstrRfc + "'");
      rstrFiltro.append(" ORDER BY  P.PRES_RFC");
    }

    if (pstrPres.equals("A")) {
      rstrFiltro.append(" AND P.TIPO_PRESCRIPTOR = 'A'");
      rstrFiltro.append(" AND P.PRES_RFC = '" + pstrRfc + "'");
      rstrFiltro.append(" ORDER BY  P.PRES_RFC");
    }

    return rstrFiltro.toString();
  }
}
