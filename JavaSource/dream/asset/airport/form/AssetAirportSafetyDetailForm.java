package dream.asset.airport.form;

import common.struts.BaseForm;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportSafetyDetailDTO;
import dream.asset.airport.dto.AssetAirportSafetyListDTO;

/**
 * 항공안전무선시설
 * @author  kim2107
 * @version $Id: AssetAirportSafetyDetailForm.java,v 1.0 2015/12/04 09:09:54 kim2107 Exp $
 * @since   1.0
 *
 * @struts.form name="assetAirportSafetyDetailForm"
 */
public class AssetAirportSafetyDetailForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private AssetAirportCommonDTO assetAirportCommonDTO=new AssetAirportCommonDTO();
	/** 항공안전무선시설 목록 DTO  */
    private AssetAirportSafetyListDTO assetAirportSafetyListDTO = new AssetAirportSafetyListDTO();
	/** 항공안전무선시설 상세 DTO  */
    private AssetAirportSafetyDetailDTO assetAirportSafetyDetailDTO = new AssetAirportSafetyDetailDTO();
    public AssetAirportCommonDTO getAssetAirportCommonDTO()
    {
        return assetAirportCommonDTO;
    }
    public void setAssetAirportCommonDTO(
            AssetAirportCommonDTO assetAirportCommonDTO)
    {
        this.assetAirportCommonDTO = assetAirportCommonDTO;
    }
    public AssetAirportSafetyListDTO getAssetAirportSafetyListDTO()
    {
        return assetAirportSafetyListDTO;
    }
    public void setAssetAirportSafetyListDTO(
            AssetAirportSafetyListDTO assetAirportSafetyListDTO)
    {
        this.assetAirportSafetyListDTO = assetAirportSafetyListDTO;
    }
    public AssetAirportSafetyDetailDTO getAssetAirportSafetyDetailDTO()
    {
        return assetAirportSafetyDetailDTO;
    }
    public void setAssetAirportSafetyDetailDTO(
            AssetAirportSafetyDetailDTO assetAirportSafetyDetailDTO)
    {
        this.assetAirportSafetyDetailDTO = assetAirportSafetyDetailDTO;
    }
}
