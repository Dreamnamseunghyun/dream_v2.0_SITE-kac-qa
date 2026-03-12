package dream.asset.airport.form;

import common.struts.BaseForm;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportDetailDTO;
import dream.doc.file.dto.MaDocLibCommonDTO;

/**
 * 공항현황- 상세 Form
 * @author  kim21017
 * @version $Id: AssetAirportDetailForm.java,v 1.0 2015/12/02 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="assetAirportDetailForm"
 */
public class AssetAirportDetailForm extends BaseForm
{
    //========================================================================
    /** 설비위치 공통 */ 
    private AssetAirportCommonDTO assetAirportCommonDTO = new AssetAirportCommonDTO();
    //========================================================================
    /** 설비위치 상세 */
    private AssetAirportDetailDTO assetAirportDetailDTO = new AssetAirportDetailDTO();
    /** 첨부문서 DTO */
    private MaDocLibCommonDTO maDocLibCommonDTO = new MaDocLibCommonDTO();
    
	public MaDocLibCommonDTO getMaDocLibCommonDTO() {
		return maDocLibCommonDTO;
	}

	public void setMaDocLibCommonDTO(MaDocLibCommonDTO maDocLibCommonDTO) {
		this.maDocLibCommonDTO = maDocLibCommonDTO;
	}

	public AssetAirportCommonDTO getAssetAirportCommonDTO() {
		return assetAirportCommonDTO;
	}

	public void setAssetAirportCommonDTO(AssetAirportCommonDTO assetAirportCommonDTO) {
		this.assetAirportCommonDTO = assetAirportCommonDTO;
	}

	public AssetAirportDetailDTO getAssetAirportDetailDTO() {
		return assetAirportDetailDTO;
	}

	public void setAssetAirportDetailDTO(AssetAirportDetailDTO assetAirportDetailDTO) {
		this.assetAirportDetailDTO = assetAirportDetailDTO;
	}

}
