
package es.gossan.telefonia.mm.reseller.it.movil.msisdns_find;

import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

/**
 * <p>
 * Clase Java para anonymous complex type.
 * 
 * <p>
 * El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="return" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;all>
 *                   &lt;element name="transactionId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="activationCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="activateDescription" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="msisdnList">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="Msisdn">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="msisdn" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="refCustomerId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="activateDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="status" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="statusDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="tariffId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="productId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="Iccid" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="Puk" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="typeIccid" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="productProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                             &lt;element name="DataFare">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="MsisdnFare">
 *                                         &lt;complexType>
 *                                           &lt;complexContent>
 *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                               &lt;sequence>
 *                                                 &lt;element name="Id_Fare" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                                 &lt;element name="Fare_Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                               &lt;/sequence>
 *                                             &lt;/restriction>
 *                                           &lt;/complexContent>
 *                                         &lt;/complexType>
 *                                       &lt;/element>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                             &lt;element name="DataBonus">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="MsisdnBonus">
 *                                         &lt;complexType>
 *                                           &lt;complexContent>
 *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                               &lt;sequence>
 *                                                 &lt;element name="Id_Bonus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                                 &lt;element name="Bonus_Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                                 &lt;element name="Bonus_Price" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                                 &lt;element name="Porcentaje" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                                 &lt;element name="idUnicoBonoCompartido" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                               &lt;/sequence>
 *                                             &lt;/restriction>
 *                                           &lt;/complexContent>
 *                                         &lt;/complexType>
 *                                       &lt;/element>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                             &lt;element name="DataBonusAditionals">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="MsisdnBonusAditional">
 *                                         &lt;complexType>
 *                                           &lt;complexContent>
 *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                               &lt;sequence>
 *                                                 &lt;element name="Id_Bonus_Aditional" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                                 &lt;element name="Bonus_Aditional_Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                                 &lt;element name="Bonus_Aditional_Status" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                                 &lt;element name="Bonus_Aditional_Price" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                               &lt;/sequence>
 *                                             &lt;/restriction>
 *                                           &lt;/complexContent>
 *                                         &lt;/complexType>
 *                                       &lt;/element>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                 &lt;/all>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {

})
@XmlRootElement(name = "msisdnsMaintenanceRequestResponse", namespace = "http://xmlns.example.com/unique/default/namespace/1185524255961")
public class MsisdnsMaintenanceRequestResponse {

    @XmlElement(name = "return")
    protected MsisdnsMaintenanceRequestResponse.Return _return;

    /**
     * Obtiene el valor de la propiedad return.
     * 
     * @return possible object is {@link MsisdnsMaintenanceRequestResponse.Return }
     * 
     */
    public MsisdnsMaintenanceRequestResponse.Return getReturn() {
        return _return;
    }

    /**
     * Define el valor de la propiedad return.
     * 
     * @param value
     *            allowed object is {@link MsisdnsMaintenanceRequestResponse.Return }
     * 
     */
    public void setReturn(MsisdnsMaintenanceRequestResponse.Return value) {
        this._return = value;
    }

    /**
     * <p>
     * Clase Java para anonymous complex type.
     * 
     * <p>
     * El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>
     * &lt;complexType>
     *   &lt;complexContent>
     *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       &lt;all>
     *         &lt;element name="transactionId" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="activationCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="activateDescription" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="msisdnList">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="Msisdn">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="msisdn" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="refCustomerId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="activateDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="status" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="statusDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="tariffId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="productId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="Iccid" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="Puk" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="typeIccid" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="productProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                   &lt;element name="DataFare">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="MsisdnFare">
     *                               &lt;complexType>
     *                                 &lt;complexContent>
     *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                     &lt;sequence>
     *                                       &lt;element name="Id_Fare" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                                       &lt;element name="Fare_Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                                     &lt;/sequence>
     *                                   &lt;/restriction>
     *                                 &lt;/complexContent>
     *                               &lt;/complexType>
     *                             &lt;/element>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                   &lt;element name="DataBonus">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="MsisdnBonus">
     *                               &lt;complexType>
     *                                 &lt;complexContent>
     *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                     &lt;sequence>
     *                                       &lt;element name="Id_Bonus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                                       &lt;element name="Bonus_Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                                       &lt;element name="Bonus_Price" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                                       &lt;element name="Porcentaje" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                                       &lt;element name="idUnicoBonoCompartido" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                                     &lt;/sequence>
     *                                   &lt;/restriction>
     *                                 &lt;/complexContent>
     *                               &lt;/complexType>
     *                             &lt;/element>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                   &lt;element name="DataBonusAditionals">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="MsisdnBonusAditional">
     *                               &lt;complexType>
     *                                 &lt;complexContent>
     *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                     &lt;sequence>
     *                                       &lt;element name="Id_Bonus_Aditional" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                                       &lt;element name="Bonus_Aditional_Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                                       &lt;element name="Bonus_Aditional_Status" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                                       &lt;element name="Bonus_Aditional_Price" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                                     &lt;/sequence>
     *                                   &lt;/restriction>
     *                                 &lt;/complexContent>
     *                               &lt;/complexType>
     *                             &lt;/element>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                 &lt;/sequence>
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *       &lt;/all>
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {

    })
    public static class Return {

        @XmlElement(required = true)
        protected String transactionId;
        @XmlElement(required = true)
        protected String activationCode;
        @XmlElement(required = true)
        protected String activateDescription;
        @XmlElement(required = true)
        protected MsisdnsMaintenanceRequestResponse.Return.MsisdnList msisdnList;

        /**
         * Obtiene el valor de la propiedad transactionId.
         * 
         * @return possible object is {@link String }
         * 
         */
        public String getTransactionId() {
            return transactionId;
        }

        /**
         * Define el valor de la propiedad transactionId.
         * 
         * @param value
         *            allowed object is {@link String }
         * 
         */
        public void setTransactionId(String value) {
            this.transactionId = value;
        }

        /**
         * Obtiene el valor de la propiedad activationCode.
         * 
         * @return possible object is {@link String }
         * 
         */
        public String getActivationCode() {
            return activationCode;
        }

        /**
         * Define el valor de la propiedad activationCode.
         * 
         * @param value
         *            allowed object is {@link String }
         * 
         */
        public void setActivationCode(String value) {
            this.activationCode = value;
        }

        /**
         * Obtiene el valor de la propiedad activateDescription.
         * 
         * @return possible object is {@link String }
         * 
         */
        public String getActivateDescription() {
            return activateDescription;
        }

        /**
         * Define el valor de la propiedad activateDescription.
         * 
         * @param value
         *            allowed object is {@link String }
         * 
         */
        public void setActivateDescription(String value) {
            this.activateDescription = value;
        }

        /**
         * Obtiene el valor de la propiedad msisdnList.
         * 
         * @return possible object is {@link MsisdnsMaintenanceRequestResponse.Return.MsisdnList }
         * 
         */
        public MsisdnsMaintenanceRequestResponse.Return.MsisdnList getMsisdnList() {
            return msisdnList;
        }

        /**
         * Define el valor de la propiedad msisdnList.
         * 
         * @param value
         *            allowed object is {@link MsisdnsMaintenanceRequestResponse.Return.MsisdnList }
         * 
         */
        public void setMsisdnList(MsisdnsMaintenanceRequestResponse.Return.MsisdnList value) {
            this.msisdnList = value;
        }

        /**
         * <p>
         * Clase Java para anonymous complex type.
         * 
         * <p>
         * El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
         * 
         * <pre>
         * &lt;complexType>
         *   &lt;complexContent>
         *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *       &lt;sequence>
         *         &lt;element name="Msisdn">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="msisdn" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="refCustomerId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="activateDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="status" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="statusDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="tariffId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="productId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="Iccid" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="Puk" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="typeIccid" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="productProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *         &lt;element name="DataFare">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="MsisdnFare">
         *                     &lt;complexType>
         *                       &lt;complexContent>
         *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                           &lt;sequence>
         *                             &lt;element name="Id_Fare" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                             &lt;element name="Fare_Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                           &lt;/sequence>
         *                         &lt;/restriction>
         *                       &lt;/complexContent>
         *                     &lt;/complexType>
         *                   &lt;/element>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *         &lt;element name="DataBonus">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="MsisdnBonus">
         *                     &lt;complexType>
         *                       &lt;complexContent>
         *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                           &lt;sequence>
         *                             &lt;element name="Id_Bonus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                             &lt;element name="Bonus_Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                             &lt;element name="Bonus_Price" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                             &lt;element name="Porcentaje" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                             &lt;element name="idUnicoBonoCompartido" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                           &lt;/sequence>
         *                         &lt;/restriction>
         *                       &lt;/complexContent>
         *                     &lt;/complexType>
         *                   &lt;/element>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *         &lt;element name="DataBonusAditionals">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="MsisdnBonusAditional">
         *                     &lt;complexType>
         *                       &lt;complexContent>
         *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                           &lt;sequence>
         *                             &lt;element name="Id_Bonus_Aditional" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                             &lt;element name="Bonus_Aditional_Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                             &lt;element name="Bonus_Aditional_Status" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                             &lt;element name="Bonus_Aditional_Price" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                           &lt;/sequence>
         *                         &lt;/restriction>
         *                       &lt;/complexContent>
         *                     &lt;/complexType>
         *                   &lt;/element>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *       &lt;/sequence>
         *     &lt;/restriction>
         *   &lt;/complexContent>
         * &lt;/complexType>
         * </pre>
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "", propOrder = { "msisdn", "dataFare", "dataBonus", "dataBonusAditionals" })
        public static class MsisdnList {

            @XmlElement(name = "Msisdn", required = true)
            protected List<MsisdnsMaintenanceRequestResponse.Return.MsisdnList.Msisdn> msisdn;
            @XmlElement(name = "DataFare", required = true)
            protected List<MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataFare> dataFare;
            @XmlElement(name = "DataBonus", required = true)
            protected List<MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataBonus> dataBonus;
            @XmlElement(name = "DataBonusAditionals", required = true)
            protected List<MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataBonusAditionals> dataBonusAditionals;

            /**
             * Obtiene el valor de la propiedad msisdn.
             * 
             * @return possible object is {@link MsisdnsMaintenanceRequestResponse.Return.MsisdnList.Msisdn }
             * 
             */
            public List<MsisdnsMaintenanceRequestResponse.Return.MsisdnList.Msisdn> getMsisdn() {
                return msisdn;
            }

            /**
             * Define el valor de la propiedad msisdn.
             * 
             * @param value
             *            allowed object is {@link MsisdnsMaintenanceRequestResponse.Return.MsisdnList.Msisdn }
             * 
             */
            public void setMsisdn(List<MsisdnsMaintenanceRequestResponse.Return.MsisdnList.Msisdn> value) {
                this.msisdn = value;
            }

            /**
             * Obtiene el valor de la propiedad dataFare.
             * 
             * @return possible object is {@link MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataFare }
             * 
             */
            public List<MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataFare> getDataFare() {
                return dataFare;
            }

            /**
             * Define el valor de la propiedad dataFare.
             * 
             * @param value
             *            allowed object is {@link MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataFare }
             * 
             */
            public void setDataFare(List<MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataFare> value) {
                this.dataFare = value;
            }

            /**
             * Obtiene el valor de la propiedad dataBonus.
             * 
             * @return possible object is {@link MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataBonus }
             * 
             */
            public List<MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataBonus> getDataBonus() {
                return dataBonus;
            }

            /**
             * Define el valor de la propiedad dataBonus.
             * 
             * @param value
             *            allowed object is {@link MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataBonus }
             * 
             */
            public void setDataBonus(List<MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataBonus> value) {
                this.dataBonus = value;
            }

            /**
             * Obtiene el valor de la propiedad dataBonusAditionals.
             * 
             * @return possible object is {@link MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataBonusAditionals }
             * 
             */
            public List<MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataBonusAditionals> getDataBonusAditionals() {
                return dataBonusAditionals;
            }

            /**
             * Define el valor de la propiedad dataBonusAditionals.
             * 
             * @param value
             *            allowed object is {@link MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataBonusAditionals }
             * 
             */
            public void setDataBonusAditionals(List<MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataBonusAditionals> value) {
                this.dataBonusAditionals = value;
            }

            /**
             * <p>
             * Clase Java para anonymous complex type.
             * 
             * <p>
             * El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
             * 
             * <pre>
             * &lt;complexType>
             *   &lt;complexContent>
             *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *       &lt;sequence>
             *         &lt;element name="MsisdnBonus">
             *           &lt;complexType>
             *             &lt;complexContent>
             *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                 &lt;sequence>
             *                   &lt;element name="Id_Bonus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *                   &lt;element name="Bonus_Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *                   &lt;element name="Bonus_Price" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *                   &lt;element name="Porcentaje" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *                   &lt;element name="idUnicoBonoCompartido" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *                 &lt;/sequence>
             *               &lt;/restriction>
             *             &lt;/complexContent>
             *           &lt;/complexType>
             *         &lt;/element>
             *       &lt;/sequence>
             *     &lt;/restriction>
             *   &lt;/complexContent>
             * &lt;/complexType>
             * </pre>
             * 
             * 
             */
            @XmlAccessorType(XmlAccessType.FIELD)
            @XmlType(name = "", propOrder = { "msisdnBonus" })
            public static class DataBonus {

                @XmlElement(name = "MsisdnBonus", required = true)
                protected List<MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataBonus.MsisdnBonus> msisdnBonus;

                /**
                 * Obtiene el valor de la propiedad msisdnBonus.
                 * 
                 * @return possible object is {@link MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataBonus.MsisdnBonus }
                 * 
                 */
                public List<MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataBonus.MsisdnBonus> getMsisdnBonus() {
                    return msisdnBonus;
                }

                /**
                 * Define el valor de la propiedad msisdnBonus.
                 * 
                 * @param value
                 *            allowed object is {@link MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataBonus.MsisdnBonus }
                 * 
                 */
                public void setMsisdnBonus(List<MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataBonus.MsisdnBonus> value) {
                    this.msisdnBonus = value;
                }

                /**
                 * <p>
                 * Clase Java para anonymous complex type.
                 * 
                 * <p>
                 * El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
                 * 
                 * <pre>
                 * &lt;complexType>
                 *   &lt;complexContent>
                 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *       &lt;sequence>
                 *         &lt;element name="Id_Bonus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
                 *         &lt;element name="Bonus_Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
                 *         &lt;element name="Bonus_Price" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
                 *         &lt;element name="Porcentaje" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
                 *         &lt;element name="idUnicoBonoCompartido" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
                 *       &lt;/sequence>
                 *     &lt;/restriction>
                 *   &lt;/complexContent>
                 * &lt;/complexType>
                 * </pre>
                 * 
                 * 
                 */
                @XmlAccessorType(XmlAccessType.FIELD)
                @XmlType(name = "", propOrder = { "idBonus", "bonusDescription", "bonusPrice", "porcentaje", "idUnicoBonoCompartido" })
                public static class MsisdnBonus {

                    @XmlElement(name = "Id_Bonus")
                    protected String idBonus;
                    @XmlElement(name = "Bonus_Description")
                    protected String bonusDescription;
                    @XmlElement(name = "Bonus_Price")
                    protected String bonusPrice;
                    @XmlElement(name = "Porcentaje")
                    protected String porcentaje;
                    @XmlElement
                    protected String idUnicoBonoCompartido;

                    /**
                     * Obtiene el valor de la propiedad idBonus.
                     * 
                     * @return possible object is {@link String }
                     * 
                     */
                    public String getIdBonus() {
                        return idBonus;
                    }

                    /**
                     * Define el valor de la propiedad idBonus.
                     * 
                     * @param value
                     *            allowed object is {@link String }
                     * 
                     */
                    public void setIdBonus(String value) {
                        this.idBonus = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad bonusDescription.
                     * 
                     * @return possible object is {@link String }
                     * 
                     */
                    public String getBonusDescription() {
                        return bonusDescription;
                    }

                    /**
                     * Define el valor de la propiedad bonusDescription.
                     * 
                     * @param value
                     *            allowed object is {@link String }
                     * 
                     */
                    public void setBonusDescription(String value) {
                        this.bonusDescription = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad bonusPrice.
                     * 
                     * @return possible object is {@link String }
                     * 
                     */
                    public String getBonusPrice() {
                        return bonusPrice;
                    }

                    /**
                     * Define el valor de la propiedad bonusPrice.
                     * 
                     * @param value
                     *            allowed object is {@link String }
                     * 
                     */
                    public void setBonusPrice(String value) {
                        this.bonusPrice = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad porcentaje.
                     * 
                     * @return possible object is {@link String }
                     * 
                     */
                    public String getPorcentaje() {
                        return porcentaje;
                    }

                    /**
                     * Define el valor de la propiedad porcentaje.
                     * 
                     * @param value
                     *            allowed object is {@link String }
                     * 
                     */
                    public void setPorcentaje(String value) {
                        this.porcentaje = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad idUnicoBonoCompartido.
                     * 
                     * @return possible object is {@link String }
                     * 
                     */
                    public String getIdUnicoBonoCompartido() {
                        return idUnicoBonoCompartido;
                    }

                    /**
                     * Define el valor de la propiedad idUnicoBonoCompartido.
                     * 
                     * @param value
                     *            allowed object is {@link String }
                     * 
                     */
                    public void setIdUnicoBonoCompartido(String value) {
                        this.idUnicoBonoCompartido = value;
                    }

                }

            }

            /**
             * <p>
             * Clase Java para anonymous complex type.
             * 
             * <p>
             * El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
             * 
             * <pre>
             * &lt;complexType>
             *   &lt;complexContent>
             *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *       &lt;sequence>
             *         &lt;element name="MsisdnBonusAditional">
             *           &lt;complexType>
             *             &lt;complexContent>
             *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                 &lt;sequence>
             *                   &lt;element name="Id_Bonus_Aditional" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *                   &lt;element name="Bonus_Aditional_Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *                   &lt;element name="Bonus_Aditional_Status" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *                   &lt;element name="Bonus_Aditional_Price" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *                 &lt;/sequence>
             *               &lt;/restriction>
             *             &lt;/complexContent>
             *           &lt;/complexType>
             *         &lt;/element>
             *       &lt;/sequence>
             *     &lt;/restriction>
             *   &lt;/complexContent>
             * &lt;/complexType>
             * </pre>
             * 
             * 
             */
            @XmlAccessorType(XmlAccessType.FIELD)
            @XmlType(name = "", propOrder = { "msisdnBonusAditional" })
            public static class DataBonusAditionals {

                @XmlElement(name = "MsisdnBonusAditional", required = true)
                protected MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataBonusAditionals.MsisdnBonusAditional msisdnBonusAditional;

                /**
                 * Obtiene el valor de la propiedad msisdnBonusAditional.
                 * 
                 * @return possible object is {@link MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataBonusAditionals.MsisdnBonusAditional }
                 * 
                 */
                public MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataBonusAditionals.MsisdnBonusAditional getMsisdnBonusAditional() {
                    return msisdnBonusAditional;
                }

                /**
                 * Define el valor de la propiedad msisdnBonusAditional.
                 * 
                 * @param value
                 *            allowed object is {@link MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataBonusAditionals.MsisdnBonusAditional }
                 * 
                 */
                public void setMsisdnBonusAditional(
                        MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataBonusAditionals.MsisdnBonusAditional value) {
                    this.msisdnBonusAditional = value;
                }

                /**
                 * <p>
                 * Clase Java para anonymous complex type.
                 * 
                 * <p>
                 * El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
                 * 
                 * <pre>
                 * &lt;complexType>
                 *   &lt;complexContent>
                 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *       &lt;sequence>
                 *         &lt;element name="Id_Bonus_Aditional" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
                 *         &lt;element name="Bonus_Aditional_Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
                 *         &lt;element name="Bonus_Aditional_Status" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
                 *         &lt;element name="Bonus_Aditional_Price" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
                 *       &lt;/sequence>
                 *     &lt;/restriction>
                 *   &lt;/complexContent>
                 * &lt;/complexType>
                 * </pre>
                 * 
                 * 
                 */
                @XmlAccessorType(XmlAccessType.FIELD)
                @XmlType(name = "", propOrder = { "idBonusAditional", "bonusAditionalDescription", "bonusAditionalStatus", "bonusAditionalPrice" })
                public static class MsisdnBonusAditional {

                    @XmlElement(name = "Id_Bonus_Aditional")
                    protected String idBonusAditional;
                    @XmlElement(name = "Bonus_Aditional_Description")
                    protected String bonusAditionalDescription;
                    @XmlElement(name = "Bonus_Aditional_Status")
                    protected String bonusAditionalStatus;
                    @XmlElement(name = "Bonus_Aditional_Price")
                    protected String bonusAditionalPrice;

                    /**
                     * Obtiene el valor de la propiedad idBonusAditional.
                     * 
                     * @return possible object is {@link String }
                     * 
                     */
                    public String getIdBonusAditional() {
                        return idBonusAditional;
                    }

                    /**
                     * Define el valor de la propiedad idBonusAditional.
                     * 
                     * @param value
                     *            allowed object is {@link String }
                     * 
                     */
                    public void setIdBonusAditional(String value) {
                        this.idBonusAditional = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad bonusAditionalDescription.
                     * 
                     * @return possible object is {@link String }
                     * 
                     */
                    public String getBonusAditionalDescription() {
                        return bonusAditionalDescription;
                    }

                    /**
                     * Define el valor de la propiedad bonusAditionalDescription.
                     * 
                     * @param value
                     *            allowed object is {@link String }
                     * 
                     */
                    public void setBonusAditionalDescription(String value) {
                        this.bonusAditionalDescription = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad bonusAditionalStatus.
                     * 
                     * @return possible object is {@link String }
                     * 
                     */
                    public String getBonusAditionalStatus() {
                        return bonusAditionalStatus;
                    }

                    /**
                     * Define el valor de la propiedad bonusAditionalStatus.
                     * 
                     * @param value
                     *            allowed object is {@link String }
                     * 
                     */
                    public void setBonusAditionalStatus(String value) {
                        this.bonusAditionalStatus = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad bonusAditionalPrice.
                     * 
                     * @return possible object is {@link String }
                     * 
                     */
                    public String getBonusAditionalPrice() {
                        return bonusAditionalPrice;
                    }

                    /**
                     * Define el valor de la propiedad bonusAditionalPrice.
                     * 
                     * @param value
                     *            allowed object is {@link String }
                     * 
                     */
                    public void setBonusAditionalPrice(String value) {
                        this.bonusAditionalPrice = value;
                    }

                }

            }

            /**
             * <p>
             * Clase Java para anonymous complex type.
             * 
             * <p>
             * El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
             * 
             * <pre>
             * &lt;complexType>
             *   &lt;complexContent>
             *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *       &lt;sequence>
             *         &lt;element name="MsisdnFare">
             *           &lt;complexType>
             *             &lt;complexContent>
             *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                 &lt;sequence>
             *                   &lt;element name="Id_Fare" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *                   &lt;element name="Fare_Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *                 &lt;/sequence>
             *               &lt;/restriction>
             *             &lt;/complexContent>
             *           &lt;/complexType>
             *         &lt;/element>
             *       &lt;/sequence>
             *     &lt;/restriction>
             *   &lt;/complexContent>
             * &lt;/complexType>
             * </pre>
             * 
             * 
             */
            @XmlAccessorType(XmlAccessType.FIELD)
            @XmlType(name = "", propOrder = { "msisdnFare" })
            public static class DataFare {

                @XmlElement(name = "MsisdnFare", required = true)
                protected MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataFare.MsisdnFare msisdnFare;

                /**
                 * Obtiene el valor de la propiedad msisdnFare.
                 * 
                 * @return possible object is {@link MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataFare.MsisdnFare }
                 * 
                 */
                public MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataFare.MsisdnFare getMsisdnFare() {
                    return msisdnFare;
                }

                /**
                 * Define el valor de la propiedad msisdnFare.
                 * 
                 * @param value
                 *            allowed object is {@link MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataFare.MsisdnFare }
                 * 
                 */
                public void setMsisdnFare(MsisdnsMaintenanceRequestResponse.Return.MsisdnList.DataFare.MsisdnFare value) {
                    this.msisdnFare = value;
                }

                /**
                 * <p>
                 * Clase Java para anonymous complex type.
                 * 
                 * <p>
                 * El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
                 * 
                 * <pre>
                 * &lt;complexType>
                 *   &lt;complexContent>
                 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *       &lt;sequence>
                 *         &lt;element name="Id_Fare" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
                 *         &lt;element name="Fare_Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
                 *       &lt;/sequence>
                 *     &lt;/restriction>
                 *   &lt;/complexContent>
                 * &lt;/complexType>
                 * </pre>
                 * 
                 * 
                 */
                @XmlAccessorType(XmlAccessType.FIELD)
                @XmlType(name = "", propOrder = { "idFare", "fareDescription" })
                public static class MsisdnFare {

                    @XmlElement(name = "Id_Fare")
                    protected String idFare;
                    @XmlElement(name = "Fare_Description")
                    protected String fareDescription;

                    /**
                     * Obtiene el valor de la propiedad idFare.
                     * 
                     * @return possible object is {@link String }
                     * 
                     */
                    public String getIdFare() {
                        return idFare;
                    }

                    /**
                     * Define el valor de la propiedad idFare.
                     * 
                     * @param value
                     *            allowed object is {@link String }
                     * 
                     */
                    public void setIdFare(String value) {
                        this.idFare = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad fareDescription.
                     * 
                     * @return possible object is {@link String }
                     * 
                     */
                    public String getFareDescription() {
                        return fareDescription;
                    }

                    /**
                     * Define el valor de la propiedad fareDescription.
                     * 
                     * @param value
                     *            allowed object is {@link String }
                     * 
                     */
                    public void setFareDescription(String value) {
                        this.fareDescription = value;
                    }

                }

            }

            /**
             * <p>
             * Clase Java para anonymous complex type.
             * 
             * <p>
             * El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
             * 
             * <pre>
             * &lt;complexType>
             *   &lt;complexContent>
             *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *       &lt;sequence>
             *         &lt;element name="msisdn" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="refCustomerId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="activateDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="status" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="statusDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="tariffId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="productId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="Iccid" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="Puk" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="typeIccid" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="productProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *       &lt;/sequence>
             *     &lt;/restriction>
             *   &lt;/complexContent>
             * &lt;/complexType>
             * </pre>
             * 
             * 
             */
            @XmlAccessorType(XmlAccessType.FIELD)
            @XmlType(name = "", propOrder = { "msisdn", "refCustomerId", "activateDate", "status", "statusDate", "tariffId", "productId", "iccid",
                    "puk", "typeIccid", "productProfile" })
            public static class Msisdn {

                @XmlElement
                protected String msisdn;
                @XmlElement
                protected String refCustomerId;
                @XmlElement
                protected String activateDate;
                @XmlElement
                protected String status;
                @XmlElement
                protected String statusDate;
                @XmlElement
                protected String tariffId;
                @XmlElement
                protected String productId;
                @XmlElement(name = "Iccid")
                protected String iccid;
                @XmlElement(name = "Puk")
                protected String puk;
                @XmlElement
                protected String typeIccid;
                @XmlElement
                protected String productProfile;

                /**
                 * Obtiene el valor de la propiedad msisdn.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getMsisdn() {
                    return msisdn;
                }

                /**
                 * Define el valor de la propiedad msisdn.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setMsisdn(String value) {
                    this.msisdn = value;
                }

                /**
                 * Obtiene el valor de la propiedad refCustomerId.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getRefCustomerId() {
                    return refCustomerId;
                }

                /**
                 * Define el valor de la propiedad refCustomerId.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setRefCustomerId(String value) {
                    this.refCustomerId = value;
                }

                /**
                 * Obtiene el valor de la propiedad activateDate.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getActivateDate() {
                    return activateDate;
                }

                /**
                 * Define el valor de la propiedad activateDate.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setActivateDate(String value) {
                    this.activateDate = value;
                }

                /**
                 * Obtiene el valor de la propiedad status.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getStatus() {
                    return status;
                }

                /**
                 * Define el valor de la propiedad status.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setStatus(String value) {
                    this.status = value;
                }

                /**
                 * Obtiene el valor de la propiedad statusDate.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getStatusDate() {
                    return statusDate;
                }

                /**
                 * Define el valor de la propiedad statusDate.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setStatusDate(String value) {
                    this.statusDate = value;
                }

                /**
                 * Obtiene el valor de la propiedad tariffId.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getTariffId() {
                    return tariffId;
                }

                /**
                 * Define el valor de la propiedad tariffId.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setTariffId(String value) {
                    this.tariffId = value;
                }

                /**
                 * Obtiene el valor de la propiedad productId.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getProductId() {
                    return productId;
                }

                /**
                 * Define el valor de la propiedad productId.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setProductId(String value) {
                    this.productId = value;
                }

                /**
                 * Obtiene el valor de la propiedad iccid.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getIccid() {
                    return iccid;
                }

                /**
                 * Define el valor de la propiedad iccid.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setIccid(String value) {
                    this.iccid = value;
                }

                /**
                 * Obtiene el valor de la propiedad puk.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getPuk() {
                    return puk;
                }

                /**
                 * Define el valor de la propiedad puk.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setPuk(String value) {
                    this.puk = value;
                }

                /**
                 * Obtiene el valor de la propiedad typeIccid.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getTypeIccid() {
                    return typeIccid;
                }

                /**
                 * Define el valor de la propiedad typeIccid.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setTypeIccid(String value) {
                    this.typeIccid = value;
                }

                /**
                 * Obtiene el valor de la propiedad productProfile.
                 * 
                 * @return possible object is {@link String }
                 * 
                 */
                public String getProductProfile() {
                    return productProfile;
                }

                /**
                 * Define el valor de la propiedad productProfile.
                 * 
                 * @param value
                 *            allowed object is {@link String }
                 * 
                 */
                public void setProductProfile(String value) {
                    this.productProfile = value;
                }

            }

        }

    }

}
