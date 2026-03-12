package enhance.ottogi.maeq.mamstr.form;

import common.struts.BaseForm;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.ottogi.maeq.mamstr.dto.MaEqMstrVendorListDTO;

/**
 * 설비거래처 목록
 * @author  kim21017
 * @version $Id: MaEqMstrVendorListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maEqMstrVendorListForm"
 */
public class MaEqMstrVendorListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private MaEqMstrCommonDTO maEqMstrCommonDTO = new MaEqMstrCommonDTO();
    /**  설비거래처 목록  */
    private MaEqMstrVendorListDTO maEqMstrVendorListDTO = new MaEqMstrVendorListDTO();
	

	public MaEqMstrCommonDTO getMaEqMstrCommonDTO() {
		return maEqMstrCommonDTO;
	}

	public void setMaEqMstrCommonDTO(MaEqMstrCommonDTO maEqMstrCommonDTO) {
		this.maEqMstrCommonDTO = maEqMstrCommonDTO;
	}
				
	public MaEqMstrVendorListDTO getMaEqMstrVendorListDTO() {
		return maEqMstrVendorListDTO;
	}

	public void setMaEqMstrVendorListDTO(MaEqMstrVendorListDTO maEqMstrVendorListDTO) {
		this.maEqMstrVendorListDTO = maEqMstrVendorListDTO;
	}
}
