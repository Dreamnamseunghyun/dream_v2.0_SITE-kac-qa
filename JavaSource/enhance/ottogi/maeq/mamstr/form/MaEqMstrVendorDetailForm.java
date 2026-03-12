package enhance.ottogi.maeq.mamstr.form;

import common.struts.BaseForm;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.ottogi.maeq.mamstr.dto.MaEqMstrVendorDetailDTO;
import enhance.ottogi.maeq.mamstr.dto.MaEqMstrVendorListDTO;

/**
 * 설비거래처
 * @author  kim2107
 * @version $Id: MaEqMstrVendorDetailForm.java,v 1.0 2015/12/04 09:09:54 kim2107 Exp $
 * @since   1.0
 *
 * @struts.form name="maEqMstrVendorDetailForm"
 */
public class MaEqMstrVendorDetailForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private MaEqMstrCommonDTO maEqMstrCommonDTO = new MaEqMstrCommonDTO();
	/** 설비거래처 목록 DTO  */
    private MaEqMstrVendorListDTO maEqMstrVendorListDTO = new MaEqMstrVendorListDTO();
	/** 설비거래처 상세 DTO  */
    private MaEqMstrVendorDetailDTO maEqMstrVendorDetailDTO = new MaEqMstrVendorDetailDTO();
    
	public MaEqMstrVendorListDTO getMaEqMstrVendorListDTO() {
		return maEqMstrVendorListDTO;
	}
	public void setMaEqMstrVendorListDTO(MaEqMstrVendorListDTO maEqMstrVendorListDTO) {
		this.maEqMstrVendorListDTO = maEqMstrVendorListDTO;
	}
	public MaEqMstrVendorDetailDTO getMaEqMstrVendorDetailDTO() {
		return maEqMstrVendorDetailDTO;
	}
	public void setMaEqMstrVendorDetailDTO(MaEqMstrVendorDetailDTO maEqMstrVendorDetailDTO) {
		this.maEqMstrVendorDetailDTO = maEqMstrVendorDetailDTO;
	}
	public MaEqMstrCommonDTO getMaEqMstrCommonDTO() {
		return maEqMstrCommonDTO;
	}
	public void setMaEqMstrCommonDTO(MaEqMstrCommonDTO maEqMstrCommonDTO) {
		this.maEqMstrCommonDTO = maEqMstrCommonDTO;
	}
}
