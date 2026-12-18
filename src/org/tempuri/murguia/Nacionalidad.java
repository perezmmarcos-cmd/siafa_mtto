
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for Nacionalidad.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="Nacionalidad">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="MEXICANO"/>
 *     &lt;enumeration value="EXTRANJERO"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "Nacionalidad")
@XmlEnum
public enum Nacionalidad {

    MEXICANO,
    EXTRANJERO;

    public String value() {
        return name();
    }

    public static Nacionalidad fromValue(String v) {
        return valueOf(v);
    }

}
