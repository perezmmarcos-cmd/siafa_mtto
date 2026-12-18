package finanmadrid.beans.apertura.subprime;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

import javax.ws.rs.ext.ParamConverter;
import javax.ws.rs.ext.ParamConverterProvider;
import javax.ws.rs.ext.Provider;

@Provider
public class DocumentosSubprimeParamConverterProvider implements ParamConverterProvider {

	@Override
	public <T> ParamConverter<T> getConverter(Class<T> arg0, Type arg1, Annotation[] arg2) {
		// TODO Auto-generated method stub
		return null;
	}
	
//    @SuppressWarnings("unchecked")
//	@Override
//    public <T> ParamConverter<T> getConverter(Class<T> rawType, java.lang.reflect.Type genericType, java.lang.annotation.Annotation[] annotations) {
//        if (rawType.equals(DatosDocumentosSubprimeBean.class)) {
//            return (ParamConverter<T>) new DocumentosSubprimeParamConverter();
//        }
//        return null;
//    }
	
	

}
