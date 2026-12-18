
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for TipoPersona.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="TipoPersona">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="MORAL"/>
 *     &lt;enumeration value="FISICA"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "TipoPersona")
@XmlEnum
public enum TipoPersona {

    MORAL,
    FISICA;

    public String value() {
        return name();
    }

    public static TipoPersona fromValue(String v) {
        return valueOf(v);
    }

}
