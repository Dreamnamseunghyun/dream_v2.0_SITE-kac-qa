package intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slp;

public class GMMS_WS_PartDeliveryHist_PortTypeProxy implements intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slp.GMMS_WS_PartDeliveryHist_PortType {
  private String _endpoint = null;
  private intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slp.GMMS_WS_PartDeliveryHist_PortType gMMS_WS_PartDeliveryHist_PortType = null;
  
  public GMMS_WS_PartDeliveryHist_PortTypeProxy() {
    _initGMMS_WS_PartDeliveryHist_PortTypeProxy();
  }
  
  public GMMS_WS_PartDeliveryHist_PortTypeProxy(String endpoint) {
    _endpoint = endpoint;
    _initGMMS_WS_PartDeliveryHist_PortTypeProxy();
  }
  
  private void _initGMMS_WS_PartDeliveryHist_PortTypeProxy() {
    try {
      gMMS_WS_PartDeliveryHist_PortType = (new intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slp.Dymos_GMMSD420GMMSPartDeliveryHistSrcAdptGMMS_WS_PartDeliveryHistLocator()).getDymos_GMMS_D420_GMMS_PartDeliveryHist_Src_adpt_GMMS_WS_PartDeliveryHist_Port();
      if (gMMS_WS_PartDeliveryHist_PortType != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)gMMS_WS_PartDeliveryHist_PortType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)gMMS_WS_PartDeliveryHist_PortType)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (gMMS_WS_PartDeliveryHist_PortType != null)
      ((javax.xml.rpc.Stub)gMMS_WS_PartDeliveryHist_PortType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slp.GMMS_WS_PartDeliveryHist_PortType getGMMS_WS_PartDeliveryHist_PortType() {
    if (gMMS_WS_PartDeliveryHist_PortType == null)
      _initGMMS_WS_PartDeliveryHist_PortTypeProxy();
    return gMMS_WS_PartDeliveryHist_PortType;
  }
  
  public void GMMS_PartDeliveryHist(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slp.HEADER[] HEADER, intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slp.holders.BODYArrayHolder BODY, intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slp.holders.RESULTHolder RESULT) throws java.rmi.RemoteException{
    if (gMMS_WS_PartDeliveryHist_PortType == null)
      _initGMMS_WS_PartDeliveryHist_PortTypeProxy();
    gMMS_WS_PartDeliveryHist_PortType.GMMS_PartDeliveryHist(HEADER, BODY, RESULT);
  }
  
  
}