package finanmadrid.dominio.autorizaciones.passwordBuro;

import java.util.Date;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes.ParametrosBD;
import finanmadrid.dominio.autorizaciones.AutorizacionesManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatParametros;

public class PasswordBuroManejador extends AutorizacionesManejador implements PasswordBuroService {

	@Override
	public void guardarPasswordBuro(final CatParametros passwordParam, final String nuevaContrasenia) throws FinanMadridException {
		try {
			passwordParam.setValor(nuevaContrasenia);
			guardar(passwordParam);
			CatParametros passwordFechaParam = (CatParametros) findById(ParametrosBD.BURO_PASSWORD_FECHA.getId(), CatParametros.class);
			passwordFechaParam.setValor(Parser.mkSFDate(new Date(), "yyyy-MM-dd"));
			guardar(passwordFechaParam);
		} catch (Exception e) {
			throw new FinanMadridException("error.general",e.getMessage());
		}
	}
}
