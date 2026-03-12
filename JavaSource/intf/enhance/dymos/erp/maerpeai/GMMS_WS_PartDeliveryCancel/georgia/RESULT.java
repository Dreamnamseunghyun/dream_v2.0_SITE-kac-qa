/**
 * RESULT.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.georgia;

public class RESULT  implements java.io.Serializable {
    private java.lang.String MJAHR;

    private java.lang.String MBLNR;

    private java.lang.String o_RTNTYP;

    private java.lang.String o_RTNMSG;

    public RESULT() {
    }

    public RESULT(
           java.lang.String MJAHR,
           java.lang.String MBLNR,
           java.lang.String o_RTNTYP,
           java.lang.String o_RTNMSG) {
           this.MJAHR = MJAHR;
           this.MBLNR = MBLNR;
           this.o_RTNTYP = o_RTNTYP;
           this.o_RTNMSG = o_RTNMSG;
    }


    /**
     * Gets the MJAHR value for this RESULT.
     * 
     * @return MJAHR
     */
    public java.lang.String getMJAHR() {
        return MJAHR;
    }


    /**
     * Sets the MJAHR value for this RESULT.
     * 
     * @param MJAHR
     */
    public void setMJAHR(java.lang.String MJAHR) {
        this.MJAHR = MJAHR;
    }


    /**
     * Gets the MBLNR value for this RESULT.
     * 
     * @return MBLNR
     */
    public java.lang.String getMBLNR() {
        return MBLNR;
    }


    /**
     * Sets the MBLNR value for this RESULT.
     * 
     * @param MBLNR
     */
    public void setMBLNR(java.lang.String MBLNR) {
        this.MBLNR = MBLNR;
    }


    /**
     * Gets the o_RTNTYP value for this RESULT.
     * 
     * @return o_RTNTYP
     */
    public java.lang.String getO_RTNTYP() {
        return o_RTNTYP;
    }


    /**
     * Sets the o_RTNTYP value for this RESULT.
     * 
     * @param o_RTNTYP
     */
    public void setO_RTNTYP(java.lang.String o_RTNTYP) {
        this.o_RTNTYP = o_RTNTYP;
    }


    /**
     * Gets the o_RTNMSG value for this RESULT.
     * 
     * @return o_RTNMSG
     */
    public java.lang.String getO_RTNMSG() {
        return o_RTNMSG;
    }


    /**
     * Sets the o_RTNMSG value for this RESULT.
     * 
     * @param o_RTNMSG
     */
    public void setO_RTNMSG(java.lang.String o_RTNMSG) {
        this.o_RTNMSG = o_RTNMSG;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof RESULT)) return false;
        RESULT other = (RESULT) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.MJAHR==null && other.getMJAHR()==null) || 
             (this.MJAHR!=null &&
              this.MJAHR.equals(other.getMJAHR()))) &&
            ((this.MBLNR==null && other.getMBLNR()==null) || 
             (this.MBLNR!=null &&
              this.MBLNR.equals(other.getMBLNR()))) &&
            ((this.o_RTNTYP==null && other.getO_RTNTYP()==null) || 
             (this.o_RTNTYP!=null &&
              this.o_RTNTYP.equals(other.getO_RTNTYP()))) &&
            ((this.o_RTNMSG==null && other.getO_RTNMSG()==null) || 
             (this.o_RTNMSG!=null &&
              this.o_RTNMSG.equals(other.getO_RTNMSG())));
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = 1;
        if (getMJAHR() != null) {
            _hashCode += getMJAHR().hashCode();
        }
        if (getMBLNR() != null) {
            _hashCode += getMBLNR().hashCode();
        }
        if (getO_RTNTYP() != null) {
            _hashCode += getO_RTNTYP().hashCode();
        }
        if (getO_RTNMSG() != null) {
            _hashCode += getO_RTNMSG().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(RESULT.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://DYMOS_EAI/Dymos_GMMS/D400/GMMS/PartDeliveryCancel/Src/adpt/GMMS_WS_PartDeliveryCancel", "RESULT"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("MJAHR");
        elemField.setXmlName(new javax.xml.namespace.QName("", "MJAHR"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("MBLNR");
        elemField.setXmlName(new javax.xml.namespace.QName("", "MBLNR"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("o_RTNTYP");
        elemField.setXmlName(new javax.xml.namespace.QName("", "O_RTNTYP"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("o_RTNMSG");
        elemField.setXmlName(new javax.xml.namespace.QName("", "O_RTNMSG"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
    }

    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

    /**
     * Get Custom Serializer
     */
    public static org.apache.axis.encoding.Serializer getSerializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new  org.apache.axis.encoding.ser.BeanSerializer(
            _javaType, _xmlType, typeDesc);
    }

    /**
     * Get Custom Deserializer
     */
    public static org.apache.axis.encoding.Deserializer getDeserializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new  org.apache.axis.encoding.ser.BeanDeserializer(
            _javaType, _xmlType, typeDesc);
    }

}
