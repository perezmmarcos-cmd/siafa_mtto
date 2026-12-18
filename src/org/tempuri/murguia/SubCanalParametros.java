
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for SubCanalParametros complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="SubCanalParametros">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="IDGrupo" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="IDSGrupo" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="IDEjecut" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="IDVend" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SubCanalParametros", propOrder = {
    "idGrupo",
    "idsGrupo",
    "idEjecut",
    "idVend"
})
public class SubCanalParametros {

    @XmlElement(name = "IDGrupo")
    protected int idGrupo;
    @XmlElement(name = "IDSGrupo")
    protected int idsGrupo;
    @XmlElement(name = "IDEjecut")
    protected int idEjecut;
    @XmlElement(name = "IDVend")
    protected int idVend;

    /**
     * Gets the value of the idGrupo property.
     * 
     */
    public int getIDGrupo() {
        return idGrupo;
    }

    /**
     * Sets the value of the idGrupo property.
     * 
     */
    public void setIDGrupo(int value) {
        this.idGrupo = value;
    }

    /**
     * Gets the value of the idsGrupo property.
     * 
     */
    public int getIDSGrupo() {
        return idsGrupo;
    }

    /**
     * Sets the value of the idsGrupo property.
     * 
     */
    public void setIDSGrupo(int value) {
        this.idsGrupo = value;
    }

    /**
     * Gets the value of the idEjecut property.
     * 
     */
    public int getIDEjecut() {
        return idEjecut;
    }

    /**
     * Sets the value of the idEjecut property.
     * 
     */
    public void setIDEjecut(int value) {
        this.idEjecut = value;
    }

    /**
     * Gets the value of the idVend property.
     * 
     */
    public int getIDVend() {
        return idVend;
    }

    /**
     * Sets the value of the idVend property.
     * 
     */
    public void setIDVend(int value) {
        this.idVend = value;
    }

}
