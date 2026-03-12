package dream.part.stk.form;

import common.struts.BaseForm;
import dream.part.stk.dto.MaPtStckCommonDTO;
import dream.part.stk.dto.MaPtStckDetailDTO;
import dream.part.stk.dto.PartStkRecListDTO;

/**
 * 현재고 - 재활용 form
 * @author  ssong
 * @version $Id: partStkRecListForm.java,v 1.0 2015/12/01 09:13:09 ssong Exp $
 * @since   1.0
 *
 * @struts.form name="partStkRecListForm"
 */
public class PartStkRecListForm extends BaseForm
{    
	//공통DTO
	private MaPtStckCommonDTO maPtStckCommonDTO= new MaPtStckCommonDTO();
	/**상세 */
	private MaPtStckDetailDTO maPtStckDetailDTO=new MaPtStckDetailDTO();
	//재활용FORM
	private PartStkRecListDTO partStkRecListDTO = new PartStkRecListDTO();

	public PartStkRecListDTO getPartStkRecListDTO() {
		return partStkRecListDTO;
	}

	public void setPartStkRecListDTO(PartStkRecListDTO partStkRecListDTO) {
		this.partStkRecListDTO = partStkRecListDTO;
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
