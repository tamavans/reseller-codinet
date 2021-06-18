
package es.gossan.telefonia.mm.reseller.it.movil.msisdns_consumption;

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
        @XmlElement(required = false, name = "Consumption")
        private Consumption consumption;

        public Consumption getConsumption() {
            return consumption;
        }

        public void setConsumption(Consumption consumption) {
            this.consumption = consumption;
        }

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

    }

    @XmlAccessorType(XmlAccessType.FIELD)
    public static class Consumption {
        @XmlElement(name = "VoiceMobile", required = false)
        protected VoiceMobile voiceMobile;
        @XmlElement(name = "VoiceNational", required = false)
        protected VoiceNational voiceNational;
        @XmlElement(name = "VoiceInternational", required = false)
        protected VoiceInternational voiceInternational;
        @XmlElement(name = "IntelligentNetwork", required = false)
        protected IntelligentNetwork intelligentNetwork;
        @XmlElement(name = "Data", required = false)
        protected Data data;

        public VoiceMobile getVoiceMobile() {
            return voiceMobile;
        }

        public void setVoiceMobile(VoiceMobile voiceMobile) {
            this.voiceMobile = voiceMobile;
        }

        public VoiceNational getVoiceNational() {
            return voiceNational;
        }

        public void setVoiceNational(VoiceNational voiceNational) {
            this.voiceNational = voiceNational;
        }

        public VoiceInternational getVoiceInternational() {
            return voiceInternational;
        }

        public void setVoiceInternational(VoiceInternational voiceInternational) {
            this.voiceInternational = voiceInternational;
        }

        public IntelligentNetwork getIntelligentNetwork() {
            return intelligentNetwork;
        }

        public void setIntelligentNetwork(IntelligentNetwork intelligentNetwork) {
            this.intelligentNetwork = intelligentNetwork;
        }

        public Data getData() {
            return data;
        }

        public void setData(Data data) {
            this.data = data;
        }

    }

    @XmlAccessorType(XmlAccessType.FIELD)
    public static class VoiceMobile {
        @XmlElement(name = "Msisdn", required = false)
        protected List<Msisdn> msisdn;

        public List<Msisdn> getMsisdn() {
            return msisdn;
        }

        public void setMsisdn(List<Msisdn> msisdn) {
            this.msisdn = msisdn;
        }
    }

    @XmlAccessorType(XmlAccessType.FIELD)
    public static class VoiceNational {
        @XmlElement(name = "Msisdn", required = false)
        protected List<Msisdn> msisdn;

        public List<Msisdn> getMsisdn() {
            return msisdn;
        }

        public void setMsisdn(List<Msisdn> msisdn) {
            this.msisdn = msisdn;
        }
    }

    @XmlAccessorType(XmlAccessType.FIELD)
    public static class VoiceInternational {
        @XmlElement(name = "Msisdn", required = false)
        protected List<Msisdn> msisdn;

        public List<Msisdn> getMsisdn() {
            return msisdn;
        }

        public void setMsisdn(List<Msisdn> msisdn) {
            this.msisdn = msisdn;
        }
    }

    @XmlAccessorType(XmlAccessType.FIELD)
    public static class IntelligentNetwork {
        @XmlElement(name = "Msisdn", required = false)
        protected List<Msisdn> msisdn;

        public List<Msisdn> getMsisdn() {
            return msisdn;
        }

        public void setMsisdn(List<Msisdn> msisdn) {
            this.msisdn = msisdn;
        }
    }

    @XmlAccessorType(XmlAccessType.FIELD)
    public static class Data {
        @XmlElement(name = "Msisdn", required = false)
        protected List<Msisdn> msisdn;

        public List<Msisdn> getMsisdn() {
            return msisdn;
        }

        public void setMsisdn(List<Msisdn> msisdn) {
            this.msisdn = msisdn;
        }
    }

    @XmlAccessorType(XmlAccessType.FIELD)
    public static class Msisdn {

        @XmlElement(required = true, name = "Calling_Number")
        protected String callingNumber;
        @XmlElement(required = false, name = "Called_Number")
        protected String calledNumber;
        @XmlElement(required = true, name = "Destination_Details")
        protected String destinationDetails;
        @XmlElement(required = true, name = "Date")
        protected String date;
        @XmlElement(required = true, name = "Hour")
        protected String hour;
        @XmlElement(required = false, name = "Chart_Time_Sec")
        protected String chartTimeSec;
        @XmlElement(required = true, name = "Price")
        protected Double price;
        @XmlElement(required = true, name = "Tariff_Price")
        protected Double tariffPrice;
        @XmlElement(required = false, name = "Data_Down_Link")
        protected Double dataDownLink;
        @XmlElement(required = false, name = "Data_Up_Link")
        protected Double dataUpLink;

        public String getCallingNumber() {
            return callingNumber;
        }

        public void setCallingNumber(String callingNumber) {
            this.callingNumber = callingNumber;
        }

        public String getCalledNumber() {
            return calledNumber;
        }

        public void setCalledNumber(String calledNumber) {
            this.calledNumber = calledNumber;
        }

        public String getDestinationDetails() {
            return destinationDetails;
        }

        public void setDestinationDetails(String destinationDetails) {
            this.destinationDetails = destinationDetails;
        }

        public String getDate() {
            return date;
        }

        public void setDate(String date) {
            this.date = date;
        }

        public String getHour() {
            return hour;
        }

        public void setHour(String hour) {
            this.hour = hour;
        }

        public String getChartTimeSec() {
            return chartTimeSec;
        }

        public void setChartTimeSec(String chartTimeSec) {
            this.chartTimeSec = chartTimeSec;
        }

        public Double getPrice() {
            return price;
        }

        public void setPrice(Double price) {
            this.price = price;
        }

        public Double getTariffPrice() {
            return tariffPrice;
        }

        public void setTariffPrice(Double tariffPrice) {
            this.tariffPrice = tariffPrice;
        }

        public Double getDataDownLink() {
            return dataDownLink;
        }

        public void setDataDownLink(Double dataDownLink) {
            this.dataDownLink = dataDownLink;
        }

        public Double getDataUpLink() {
            return dataUpLink;
        }

        public void setDataUpLink(Double dataUpLink) {
            this.dataUpLink = dataUpLink;
        }

    }

}
