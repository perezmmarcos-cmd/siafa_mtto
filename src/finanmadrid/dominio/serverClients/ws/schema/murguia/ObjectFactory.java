
package finanmadrid.dominio.serverClients.ws.schema.murguia;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the org.tempuri package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _Poliza_QNAME = new QName("http://tempuri.org/", "poliza");
    private final static QName _ArrayOfCotizacionRespuesta_QNAME = new QName("http://tempuri.org/", "ArrayOfCotizacionRespuesta");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: org.tempuri
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ArrayOfCotizacionRespuesta }
     * 
     */
    public ArrayOfCotizacionRespuesta createArrayOfCotizacionRespuesta() {
        return new ArrayOfCotizacionRespuesta();
    }

    /**
     * Create an instance of {@link Poliza }
     * 
     */
    public Poliza createPoliza() {
        return new Poliza();
    }

    /**
     * Create an instance of {@link AutosEmisionSeguro }
     * 
     */
    public AutosEmisionSeguro createAutosEmisionSeguro() {
        return new AutosEmisionSeguro();
    }

    /**
     * Create an instance of {@link AutosCotizaSeguroResponse }
     * 
     */
    public AutosCotizaSeguroResponse createAutosCotizaSeguroResponse() {
        return new AutosCotizaSeguroResponse();
    }

    /**
     * Create an instance of {@link AutosEmisionSeguroResponse }
     * 
     */
    public AutosEmisionSeguroResponse createAutosEmisionSeguroResponse() {
        return new AutosEmisionSeguroResponse();
    }

    /**
     * Create an instance of {@link AutosConsultaPolizaResponse }
     * 
     */
    public AutosConsultaPolizaResponse createAutosConsultaPolizaResponse() {
        return new AutosConsultaPolizaResponse();
    }

    /**
     * Create an instance of {@link AutosConsultaPoliza }
     * 
     */
    public AutosConsultaPoliza createAutosConsultaPoliza() {
        return new AutosConsultaPoliza();
    }

    /**
     * Create an instance of {@link AutosCotizaSeguro }
     * 
     */
    public AutosCotizaSeguro createAutosCotizaSeguro() {
        return new AutosCotizaSeguro();
    }

    /**
     * Create an instance of {@link Recibo }
     * 
     */
    public Recibo createRecibo() {
        return new Recibo();
    }

    /**
     * Create an instance of {@link ArrayOfRecibo }
     * 
     */
    public ArrayOfRecibo createArrayOfRecibo() {
        return new ArrayOfRecibo();
    }

    /**
     * Create an instance of {@link ArrayOfString }
     * 
     */
    public ArrayOfString createArrayOfString() {
        return new ArrayOfString();
    }

    /**
     * Create an instance of {@link CotizacionRespuesta }
     * 
     */
    public CotizacionRespuesta createCotizacionRespuesta() {
        return new CotizacionRespuesta();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Poliza }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://tempuri.org/", name = "poliza")
    public JAXBElement<Poliza> createPoliza(Poliza value) {
        return new JAXBElement<Poliza>(_Poliza_QNAME, Poliza.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ArrayOfCotizacionRespuesta }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://tempuri.org/", name = "ArrayOfCotizacionRespuesta")
    public JAXBElement<ArrayOfCotizacionRespuesta> createArrayOfCotizacionRespuesta(ArrayOfCotizacionRespuesta value) {
        return new JAXBElement<ArrayOfCotizacionRespuesta>(_ArrayOfCotizacionRespuesta_QNAME, ArrayOfCotizacionRespuesta.class, null, value);
    }

}
