package dream.asset.airport.form;

import common.struts.BaseForm;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportRwyListDTO;

/**
 * 항공등화시설 목록
 * @author  kim21017
 * @version $Id: AssetAirportRwyListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="assetAirportRwyListForm"
 */
public class AssetAirportRwyListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private AssetAirportCommonDTO assetAirportCommonDTO=new AssetAirportCommonDTO();
    /**  항공등화시설 목록  */
    private AssetAirportRwyListDTO assetAirportRwyListDTO =new AssetAirportRwyListDTO();
    public AssetAirportCommonDTO getAssetAirportCommonDTO()
    {
        return assetAirportCommonDTO;
    }
    public void setAssetAirportCommonDTO(
            AssetAirportCommonDTO assetAirportCommonDTO)
    {
        this.assetAirportCommonDTO = assetAirportCommonDTO;
    }
    public AssetAirportRwyListDTO getAssetAirportRwyListDTO()
    {
        return assetAirportRwyListDTO;
    }
    public void setAssetAirportRwyListDTO(
            AssetAirportRwyListDTO assetAirportRwyListDTO)
    {
        this.assetAirportRwyListDTO = assetAirportRwyListDTO;
    }
    
}
