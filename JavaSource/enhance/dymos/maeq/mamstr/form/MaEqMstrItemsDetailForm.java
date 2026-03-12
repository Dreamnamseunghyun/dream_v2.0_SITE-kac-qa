package enhance.dymos.maeq.mamstr.form;

import common.struts.BaseForm;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.dymos.maeq.mamstr.dto.MaEqMstrItemsDetailDTO;
import enhance.dymos.maeq.mamstr.dto.MaEqMstrItemsListDTO;

/**
 * 설비(악세사리)
 * @author  kim2107
 * @version $Id: MaEqMstrItemsDetailForm.java,v 1.0 2015/12/04 09:09:54 kim2107 Exp $
 * @since   1.0
 *
 * @struts.form name="maEqMstrItemsDetailForm"
 */
public class MaEqMstrItemsDetailForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private MaEqMstrCommonDTO maEqMstrCommonDTO = new MaEqMstrCommonDTO();
	/** 설비(악세사리) 목록 DTO  */
    private MaEqMstrItemsListDTO maEqMstrItemsListDTO = new MaEqMstrItemsListDTO();
	/** 설비(악세사리) 상세 DTO  */
    private MaEqMstrItemsDetailDTO maEqMstrItemsDetailDTO = new MaEqMstrItemsDetailDTO();
    
	public MaEqMstrItemsListDTO getMaEqMstrItemsListDTO() {
		return maEqMstrItemsListDTO;
	}
	public void setMaEqMstrItemsListDTO(MaEqMstrItemsListDTO maEqMstrItemsListDTO) {
		this.maEqMstrItemsListDTO = maEqMstrItemsListDTO;
	}
	public MaEqMstrItemsDetailDTO getMaEqMstrItemsDetailDTO() {
		return maEqMstrItemsDetailDTO;
	}
	public void setMaEqMstrItemsDetailDTO(MaEqMstrItemsDetailDTO maEqMstrItemsDetailDTO) {
		this.maEqMstrItemsDetailDTO = maEqMstrItemsDetailDTO;
	}
	public MaEqMstrCommonDTO getMaEqMstrCommonDTO() {
		return maEqMstrCommonDTO;
	}
	public void setMaEqMstrCommonDTO(MaEqMstrCommonDTO maEqMstrCommonDTO) {
		this.maEqMstrCommonDTO = maEqMstrCommonDTO;
	}
}
