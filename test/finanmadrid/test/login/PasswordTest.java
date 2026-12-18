package finanmadrid.test.login;

import hildebrando.framework.security.CadenaB64;

import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

public class PasswordTest extends AbstractDependencyInjectionSpringContextTests{

//	private AutorizacionesService autorizacionesManejador = (AutorizacionesService) getApplicationContext().getBean("autorizacionesManejador");
	
	@Test
	public void testObtenerPassword() throws Exception {
		CadenaB64 cifrado = new CadenaB64();
		String usuario = "SOPORTEPRO";
//		CatUsuarios catUsuarios = (CatUsuarios) autorizacionesManejador.findUniqueByProperty("usuario",usuario, CatUsuarios.class);
		String password = "U0lBRkEuMDQ=";
		String password2 = "SIAFA.04";

//		password = catUsuarios.getPassword();
		System.out.println("Usuario: " + usuario +" - Password: " + cifrado.descifra(password));
		System.out.println("Usuario: " + usuario +" - Password: " + cifrado.cifra(password2));
	}
	
	
//	@Test
//	public void testCodificarPassword() throws Exception{
//		CadenaB64 cifrado = new CadenaB64();
//		String pass = "AZEUGLEH";
//		System.out.println("Password: " + pass +" - Cifrado: " + cifrado.cifra(pass));
//	}
	
	@Override
	protected String[] getConfigLocations() {
		return new String[] { "/applicationContext-db.xml" };
	}

}
