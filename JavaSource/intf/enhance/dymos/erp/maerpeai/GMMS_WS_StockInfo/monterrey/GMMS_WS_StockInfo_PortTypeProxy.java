package intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.monterrey;

public class GMMS_WS_StockInfo_PortTypeProxy implements intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.monterrey.GMMS_WS_StockInfo_PortType {
  private String _endpoint = null;
  private intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.monterrey.GMMS_WS_StockInfo_PortType gMMS_WS_StockInfo_PortType = null;
  
  public GMMS_WS_StockInfo_PortTypeProxy() {
    _initGMMS_WS_StockInfo_PortTypeProxy();
  }
  
  public GMMS_WS_StockInfo_PortTypeProxy(String endpoint) {
    _endpoint = endpoint;
    _initGMMS_WS_StockInfo_PortTypeProxy();
  }
  
  private void _initGMMS_WS_StockInfo_PortTypeProxy() {
    try {
      gMMS_WS_StockInfo_PortType = (new intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.monterrey.Dymos_GMMSD430GMMSStockInfoSrcAdptGMMS_WS_StockInfoLocator()).getDymos_GMMS_D430_GMMS_StockInfo_Src_adpt_GMMS_WS_StockInfo_Port();
      if (gMMS_WS_StockInfo_PortType != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)gMMS_WS_StockInfo_PortType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)gMMS_WS_StockInfo_PortType)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (gMMS_WS_StockInfo_PortType != null)
      ((javax.xml.rpc.Stub)gMMS_WS_StockInfo_PortType)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.monterrey.GMMS_WS_StockInfo_PortType getGMMS_WS_StockInfo_PortType() {
    if (gMMS_WS_StockInfo_PortType == null)
      _initGMMS_WS_StockInfo_PortTypeProxy();
    return gMMS_WS_StockInfo_PortType;
  }
  
  public void GMMS_StockInfo(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.monterrey.HEADER HEADER, intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.monterrey.holders.BODYArrayHolder BODY, intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.monterrey.holders.RESULTHolder RESULT) throws java.rmi.RemoteException{
    if (gMMS_WS_StockInfo_PortType == null)
      _initGMMS_WS_StockInfo_PortTypeProxy();
    gMMS_WS_StockInfo_PortType.GMMS_StockInfo(HEADER, BODY, RESULT);
  }
  
  
}