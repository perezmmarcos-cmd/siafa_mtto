package finanmadrid.beans.apertura.subprime;

import javax.ws.rs.ext.ParamConverter;

public class DocumentosSubprimeParamConverter implements ParamConverter<DatosDocumentosSubprimeBean> {

	@Override
	public DatosDocumentosSubprimeBean fromString(String arg0) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String toString(DatosDocumentosSubprimeBean arg0) {
		// TODO Auto-generated method stub
		return null;
	}
	
	
//    @Override
//    public DatosDocumentosSubprimeBean fromString(String value) {
//        if (value == null || value.isEmpty()) {
//            return null;
//        }
//
//        String[] parts = value.split(",");
////        Long idDocumento = Parser.mkLong(parts[0].split("=")[1]);
//        	String numeroIdentificacion = parts[0].split("=")[1];
////        Date fechaExpiracion = Parser.mkDate(parts[1].split("=")[1]);
//
//        return new DatosDocumentosSubprimeBean(numeroIdentificacion);
//    }

//    @Override
//    public String toString(DatosDocumentosSubprimeBean datosDocumentosSubprimeBean) {
//        if (datosDocumentosSubprimeBean == null) {
//            return null;
//        }
//        return //"idDocumento=" + datosDocumentosSubprimeBean.getIdDocumento();
//        ",numeroIdentificacion=" + datosDocumentosSubprimeBean.getNumeroIdentificacion();
////        + ",fechaExpiracion=" + datosDocumentosSubprimeBean.getFechaExpiracion();
//    }
	
	

}
