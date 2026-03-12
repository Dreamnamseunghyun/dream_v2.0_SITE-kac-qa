/**
 * BODY.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock;

public class BODY  implements java.io.Serializable {
    private java.lang.String BUKRS;

    private java.lang.String WERKS;

    private java.lang.String LGORT;

    private java.lang.String MATNR;

    private java.lang.String MAKTX;

    private java.lang.String GROES;

    private java.lang.String LABST;

    private java.lang.String MEINS;

    private java.lang.String VERPR;

    private java.lang.String PEINH;
    
    /**  *
     * 사업영역 (회사코드) 
     */
    private java.lang.String gsber;

    public BODY() {
    }

    public BODY(
           java.lang.String BUKRS,
           java.lang.String WERKS,
           java.lang.String LGORT,
           java.lang.String MATNR,
           java.lang.String MAKTX,
           java.lang.String GROES,
           java.lang.String LABST,
           java.lang.String MEINS,
           java.lang.String VERPR,
           java.lang.String PEINH) {
           this.BUKRS = BUKRS;
           this.WERKS = WERKS;
           this.LGORT = LGORT;
           this.MATNR = MATNR;
           this.MAKTX = MAKTX;
           this.GROES = GROES;
           this.LABST = LABST;
           this.MEINS = MEINS;
           this.VERPR = VERPR;
           this.PEINH = PEINH;
    }


    /**
     * Gets the BUKRS value for this BODY.
     * 
     * @return BUKRS
     */
    public java.lang.String getBUKRS() {
        return BUKRS;
    }


    /**
     * Sets the BUKRS value for this BODY.
     * 
     * @param BUKRS
     */
    public void setBUKRS(java.lang.String BUKRS) {
        this.BUKRS = BUKRS;
    }


    /**
     * Gets the WERKS value for this BODY.
     * 
     * @return WERKS
     */
    public java.lang.String getWERKS() {
        return WERKS;
    }


    /**
     * Sets the WERKS value for this BODY.
     * 
     * @param WERKS
     */
    public void setWERKS(java.lang.String WERKS) {
        this.WERKS = WERKS;
    }


    /**
     * Gets the LGORT value for this BODY.
     * 
     * @return LGORT
     */
    public java.lang.String getLGORT() {
        return LGORT;
    }


    /**
     * Sets the LGORT value for this BODY.
     * 
     * @param LGORT
     */
    public void setLGORT(java.lang.String LGORT) {
        this.LGORT = LGORT;
    }


    /**
     * Gets the MATNR value for this BODY.
     * 
     * @return MATNR
     */
    public java.lang.String getMATNR() {
        return MATNR;
    }


    /**
     * Sets the MATNR value for this BODY.
     * 
     * @param MATNR
     */
    public void setMATNR(java.lang.String MATNR) {
        this.MATNR = MATNR;
    }


    /**
     * Gets the MAKTX value for this BODY.
     * 
     * @return MAKTX
     */
    public java.lang.String getMAKTX() {
        return MAKTX;
    }


    /**
     * Sets the MAKTX value for this BODY.
     * 
     * @param MAKTX
     */
    public void setMAKTX(java.lang.String MAKTX) {
        this.MAKTX = MAKTX;
    }


    /**
     * Gets the GROES value for this BODY.
     * 
     * @return GROES
     */
    public java.lang.String getGROES() {
        return GROES;
    }


    /**
     * Sets the GROES value for this BODY.
     * 
     * @param GROES
     */
    public void setGROES(java.lang.String GROES) {
        this.GROES = GROES;
    }


    /**
     * Gets the LABST value for this BODY.
     * 
     * @return LABST
     */
    public java.lang.String getLABST() {
        return LABST;
    }


    /**
     * Sets the LABST value for this BODY.
     * 
     * @param LABST
     */
    public void setLABST(java.lang.String LABST) {
        this.LABST = LABST;
    }


    /**
     * Gets the MEINS value for this BODY.
     * 
     * @return MEINS
     */
    public java.lang.String getMEINS() {
        return MEINS;
    }


    /**
     * Sets the MEINS value for this BODY.
     * 
     * @param MEINS
     */
    public void setMEINS(java.lang.String MEINS) {
        this.MEINS = MEINS;
    }


    /**
     * Gets the VERPR value for this BODY.
     * 
     * @return VERPR
     */
    public java.lang.String getVERPR() {
        return VERPR;
    }


    /**
     * Sets the VERPR value for this BODY.
     * 
     * @param VERPR
     */
    public void setVERPR(java.lang.String VERPR) {
        this.VERPR = VERPR;
    }


    /**
     * Gets the PEINH value for this BODY.
     * 
     * @return PEINH
     */
    public java.lang.String getPEINH() {
        return PEINH;
    }


    /**
     * Sets the PEINH value for this BODY.
     * 
     * @param PEINH
     */
    public void setPEINH(java.lang.String PEINH) {
        this.PEINH = PEINH;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof BODY)) return false;
        BODY other = (BODY) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.BUKRS==null && other.getBUKRS()==null) || 
             (this.BUKRS!=null &&
              this.BUKRS.equals(other.getBUKRS()))) &&
            ((this.WERKS==null && other.getWERKS()==null) || 
             (this.WERKS!=null &&
              this.WERKS.equals(other.getWERKS()))) &&
            ((this.LGORT==null && other.getLGORT()==null) || 
             (this.LGORT!=null &&
              this.LGORT.equals(other.getLGORT()))) &&
            ((this.MATNR==null && other.getMATNR()==null) || 
             (this.MATNR!=null &&
              this.MATNR.equals(other.getMATNR()))) &&
            ((this.MAKTX==null && other.getMAKTX()==null) || 
             (this.MAKTX!=null &&
              this.MAKTX.equals(other.getMAKTX()))) &&
            ((this.GROES==null && other.getGROES()==null) || 
             (this.GROES!=null &&
              this.GROES.equals(other.getGROES()))) &&
            ((this.LABST==null && other.getLABST()==null) || 
             (this.LABST!=null &&
              this.LABST.equals(other.getLABST()))) &&
            ((this.MEINS==null && other.getMEINS()==null) || 
             (this.MEINS!=null &&
              this.MEINS.equals(other.getMEINS()))) &&
            ((this.VERPR==null && other.getVERPR()==null) || 
             (this.VERPR!=null &&
              this.VERPR.equals(other.getVERPR()))) &&
            ((this.PEINH==null && other.getPEINH()==null) || 
             (this.PEINH!=null &&
              this.PEINH.equals(other.getPEINH())));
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
        if (getBUKRS() != null) {
            _hashCode += getBUKRS().hashCode();
        }
        if (getWERKS() != null) {
            _hashCode += getWERKS().hashCode();
        }
        if (getLGORT() != null) {
            _hashCode += getLGORT().hashCode();
        }
        if (getMATNR() != null) {
            _hashCode += getMATNR().hashCode();
        }
        if (getMAKTX() != null) {
            _hashCode += getMAKTX().hashCode();
        }
        if (getGROES() != null) {
            _hashCode += getGROES().hashCode();
        }
        if (getLABST() != null) {
            _hashCode += getLABST().hashCode();
        }
        if (getMEINS() != null) {
            _hashCode += getMEINS().hashCode();
        }
        if (getVERPR() != null) {
            _hashCode += getVERPR().hashCode();
        }
        if (getPEINH() != null) {
            _hashCode += getPEINH().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(BODY.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://DYMOS_EAI/Dymos_GMMS/M000/GMMS/StorageStock/Src/adpt/GMMS_WS_StorageStock", "BODY"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("BUKRS");
        elemField.setXmlName(new javax.xml.namespace.QName("", "BUKRS"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("WERKS");
        elemField.setXmlName(new javax.xml.namespace.QName("", "WERKS"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("LGORT");
        elemField.setXmlName(new javax.xml.namespace.QName("", "LGORT"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("MATNR");
        elemField.setXmlName(new javax.xml.namespace.QName("", "MATNR"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("MAKTX");
        elemField.setXmlName(new javax.xml.namespace.QName("", "MAKTX"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("GROES");
        elemField.setXmlName(new javax.xml.namespace.QName("", "GROES"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("LABST");
        elemField.setXmlName(new javax.xml.namespace.QName("", "LABST"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("MEINS");
        elemField.setXmlName(new javax.xml.namespace.QName("", "MEINS"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("VERPR");
        elemField.setXmlName(new javax.xml.namespace.QName("", "VERPR"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("PEINH");
        elemField.setXmlName(new javax.xml.namespace.QName("", "PEINH"));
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
