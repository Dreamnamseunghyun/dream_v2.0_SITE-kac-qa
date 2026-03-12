/**
 * HEADER.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.czech;

public class HEADER  implements java.io.Serializable {
    private java.lang.String i_BUKRS; //회사코드

    private java.lang.String i_WERKS; //플랜트

    private java.lang.String i_LGORT; // 저장위치

    private java.lang.String i_MATNR; //품번

    public HEADER() {
    }

    public HEADER(
           java.lang.String i_BUKRS,
           java.lang.String i_WERKS,
           java.lang.String i_LGORT,
           java.lang.String i_MATNR) {
           this.i_BUKRS = i_BUKRS;
           this.i_WERKS = i_WERKS;
           this.i_LGORT = i_LGORT;
           this.i_MATNR = i_MATNR;
    }


    /**
     * Gets the i_BUKRS value for this HEADER.
     * 
     * @return i_BUKRS
     */
    public java.lang.String getI_BUKRS() {
        return i_BUKRS;
    }


    /**
     * Sets the i_BUKRS value for this HEADER.
     * 
     * @param i_BUKRS
     */
    public void setI_BUKRS(java.lang.String i_BUKRS) {
        this.i_BUKRS = i_BUKRS;
    }


    /**
     * Gets the i_WERKS value for this HEADER.
     * 
     * @return i_WERKS
     */
    public java.lang.String getI_WERKS() {
        return i_WERKS;
    }


    /**
     * Sets the i_WERKS value for this HEADER.
     * 
     * @param i_WERKS
     */
    public void setI_WERKS(java.lang.String i_WERKS) {
        this.i_WERKS = i_WERKS;
    }


    /**
     * Gets the i_LGORT value for this HEADER.
     * 
     * @return i_LGORT
     */
    public java.lang.String getI_LGORT() {
        return i_LGORT;
    }


    /**
     * Sets the i_LGORT value for this HEADER.
     * 
     * @param i_LGORT
     */
    public void setI_LGORT(java.lang.String i_LGORT) {
        this.i_LGORT = i_LGORT;
    }


    /**
     * Gets the i_MATNR value for this HEADER.
     * 
     * @return i_MATNR
     */
    public java.lang.String getI_MATNR() {
        return i_MATNR;
    }


    /**
     * Sets the i_MATNR value for this HEADER.
     * 
     * @param i_MATNR
     */
    public void setI_MATNR(java.lang.String i_MATNR) {
        this.i_MATNR = i_MATNR;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof HEADER)) return false;
        HEADER other = (HEADER) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.i_BUKRS==null && other.getI_BUKRS()==null) || 
             (this.i_BUKRS!=null &&
              this.i_BUKRS.equals(other.getI_BUKRS()))) &&
            ((this.i_WERKS==null && other.getI_WERKS()==null) || 
             (this.i_WERKS!=null &&
              this.i_WERKS.equals(other.getI_WERKS()))) &&
            ((this.i_LGORT==null && other.getI_LGORT()==null) || 
             (this.i_LGORT!=null &&
              this.i_LGORT.equals(other.getI_LGORT()))) &&
            ((this.i_MATNR==null && other.getI_MATNR()==null) || 
             (this.i_MATNR!=null &&
              this.i_MATNR.equals(other.getI_MATNR())));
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
        if (getI_BUKRS() != null) {
            _hashCode += getI_BUKRS().hashCode();
        }
        if (getI_WERKS() != null) {
            _hashCode += getI_WERKS().hashCode();
        }
        if (getI_LGORT() != null) {
            _hashCode += getI_LGORT().hashCode();
        }
        if (getI_MATNR() != null) {
            _hashCode += getI_MATNR().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(HEADER.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://DYMOS_EAI/Dymos_GMMS/D100/GMMS/StorageStock/Src/adpt/GMMS_WS_StorageStock", "HEADER"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("i_BUKRS");
        elemField.setXmlName(new javax.xml.namespace.QName("", "I_BUKRS"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("i_WERKS");
        elemField.setXmlName(new javax.xml.namespace.QName("", "I_WERKS"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("i_LGORT");
        elemField.setXmlName(new javax.xml.namespace.QName("", "I_LGORT"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("i_MATNR");
        elemField.setXmlName(new javax.xml.namespace.QName("", "I_MATNR"));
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
