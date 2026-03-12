package dream.asset.list.form;

import common.struts.BaseForm;
import dream.asset.list.dto.AssetListSerialListDTO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.AssetListSerialDetailDTO;

/**
 * 장착품
 * @author  kim2107
 * @version $Id: AssetListSerialDetailForm.java,v 1.0 2015/12/04 09:09:54 kim2107 Exp $
 * @since   1.0
 *
 * @struts.form name="assetListSerialDetailForm"
 */
public class AssetListSerialDetailForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private MaEqMstrCommonDTO maEqMstrCommonDTO = new MaEqMstrCommonDTO();
	/** 장착품 목록 DTO  */
    private AssetListSerialListDTO AssetListSerialListDTO = new AssetListSerialListDTO();
	/** 장착품 상세 DTO  */
    private AssetListSerialDetailDTO assetListSerialDetailDTO = new AssetListSerialDetailDTO();
    
	public AssetListSerialListDTO getAssetListSerialListDTO() {
		return AssetListSerialListDTO;
	}
	public void setAssetListSerialListDTO(
			AssetListSerialListDTO assetListSerialListDTO) {
		AssetListSerialListDTO = assetListSerialListDTO;
	}
	public AssetListSerialDetailDTO getAssetListSerialDetailDTO() {
		return assetListSerialDetailDTO;
	}
	public void setAssetListSerialDetailDTO(AssetListSerialDetailDTO assetListSerialDetailDTO) {
		this.assetListSerialDetailDTO = assetListSerialDetailDTO;
	}
	public MaEqMstrCommonDTO getMaEqMstrCommonDTO() {
		return maEqMstrCommonDTO;
	}
	public void setMaEqMstrCommonDTO(MaEqMstrCommonDTO maEqMstrCommonDTO) {
		this.maEqMstrCommonDTO = maEqMstrCommonDTO;
	}
}
