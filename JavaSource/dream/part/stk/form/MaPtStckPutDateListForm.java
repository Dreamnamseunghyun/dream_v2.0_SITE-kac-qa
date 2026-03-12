package dream.part.stk.form;

import common.struts.BaseForm;
import dream.part.stk.dto.MaPtStckCommonDTO;
import dream.part.stk.dto.MaPtStckDetailDTO;
import dream.part.stk.dto.MaPtStckPutDateListDTO;

/**
 * 현재고 - 예비품 입고일자 form
 * @author  euna0207
 * @version $Id: maPtStckPutDateListForm.java,v 1.0 2015/12/01 09:13:09 euna0207 Exp $
 * @since   1.0
 *
 * @struts.form name="maPtStckPutDateListForm"
 */
public class MaPtStckPutDateListForm extends BaseForm
{    
	//공통DTO
	private MaPtStckCommonDTO maPtStckCommonDTO= new MaPtStckCommonDTO();
	/**상세 */
	private MaPtStckDetailDTO maPtStckDetailDTO=new MaPtStckDetailDTO();
	//재활용FORM
	private MaPtStckPutDateListDTO maPtStckPutDateListDTO = new MaPtStckPutDateListDTO();

	public MaPtStckPutDateListDTO getMaPtStckPutDateListDTO() {
		return maPtStckPutDateListDTO;
	}

	public void setMaPtStckPutDateListDTO(MaPtStckPutDateListDTO maPtStckPutDateListDTO) {
		this.maPtStckPutDateListDTO = maPtStckPutDateListDTO;
	}

	public MaPtStckCommonDTO getMaPtStckCommonDTO() {
		return maPtStckCommonDTO;
	}

	public void setMaPtStckCommonDTO(MaPtStckCommonDTO maPtStckCommonDTO) {
		this.maPtStckCommonDTO = maPtStckCommonDTO;
	}

	public MaPtStckDetailDTO getMaPtStckDetailDTO() {
		return maPtStckDetailDTO;
	}

	public void setMaPtStckDetailDTO(MaPtStckDetailDTO maPtStckDetailDTO) {
		this.maPtStckDetailDTO = maPtStckDetailDTO;
	}
}
