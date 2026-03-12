package dream.work.pm.list.form;

import common.struts.BaseForm;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;
import dream.work.pm.list.dto.MaPmMstrPointDetailDTO;
import dream.work.pm.list.dto.WorkPmListFinfoDetailDTO;

/**
 * 검사항목
 * @author  jung7126
 * @version $Id: MaPmMstrPointDetailForm.java,v 1.0 2015/12/04 09:09:54 jung7126 Exp $
 * @since   1.0
 *
 * @struts.form name="maPmMstrPointDetailForm"
 */
public class MaPmMstrPointDetailForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private MaPmMstrCommonDTO maPmMstrCommonDTO = new MaPmMstrCommonDTO();
	/** 검사항목 상세 DTO  */
    private MaPmMstrPointDetailDTO maPmMstrPointDetailDTO = new MaPmMstrPointDetailDTO();
    /** 성능점검일지 DTO */
    private WorkPmListFinfoDetailDTO  workPmListFinfoDetailDTO = new WorkPmListFinfoDetailDTO();

    
	public WorkPmListFinfoDetailDTO getWorkPmListFinfoDetailDTO() {
		return workPmListFinfoDetailDTO;
	}
	public void setWorkPmListFinfoDetailDTO(WorkPmListFinfoDetailDTO workPmListFinfoDetailDTO) {
		this.workPmListFinfoDetailDTO = workPmListFinfoDetailDTO;
	}
	public MaPmMstrPointDetailDTO getMaPmMstrPointDetailDTO() {
		return maPmMstrPointDetailDTO;
	}
	public void setMaPmMstrPointDetailDTO(MaPmMstrPointDetailDTO maPmMstrPointDetailDTO) {
		this.maPmMstrPointDetailDTO = maPmMstrPointDetailDTO;
	}
    public MaPmMstrCommonDTO getMaPmMstrCommonDTO()
    {
        return maPmMstrCommonDTO;
    }
    public void setMaPmMstrCommonDTO(MaPmMstrCommonDTO maPmMstrCommonDTO)
    {
        this.maPmMstrCommonDTO = maPmMstrCommonDTO;
    }

	
}
