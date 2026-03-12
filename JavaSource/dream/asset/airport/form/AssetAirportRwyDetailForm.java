package dream.asset.airport.form;

import common.struts.BaseForm;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportRwyDetailDTO;
import dream.asset.airport.dto.AssetAirportRwyListDTO;
import dream.asset.list.dto.MaEqMstrCommonDTO;

/**
 * 항공등화시설
 * @author  kim2107
 * @version $Id: AssetAirportRwyDetailForm.java,v 1.0 2015/12/04 09:09:54 kim2107 Exp $
 * @since   1.0
 *
 * @struts.form name="assetAirportRwyDetailForm"
 */
public class AssetAirportRwyDetailForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private AssetAirportCommonDTO assetAirportCommonDTO=new AssetAirportCommonDTO();
	/** 항공등화시설 목록 DTO  */
    private AssetAirportRwyListDTO assetAirportRwyListDTO = new AssetAirportRwyListDTO();
	/** 항공등화시설 상세 DTO  */
    private AssetAirportRwyDetailDTO assetAirportRwyDetailDTO = new AssetAirportRwyDetailDTO();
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
    public AssetAirportRwyDetailDTO getAssetAirportRwyDetailDTO()
    {
        return assetAirportRwyDetailDTO;
    }
    public void setAssetAirportRwyDetailDTO(
            AssetAirportRwyDetailDTO assetAirportRwyDetailDTO)
    {
        this.assetAirportRwyDetailDTO = assetAirportRwyDetailDTO;
    }
}
