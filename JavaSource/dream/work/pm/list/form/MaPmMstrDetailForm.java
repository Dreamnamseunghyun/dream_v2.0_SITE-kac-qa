package dream.work.pm.list.form;

import common.struts.BaseForm;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;
import dream.work.pm.list.dto.MaPmMstrDetailDTO;
import dream.work.pm.list.dto.WorkPmListDInsPointDetailDTO;

/**
 * 상세 Form
 * @author  jung7126
 * @version $Id: MaPmMstrDetailForm.java,v 1.0 2015/12/02 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maPmMstrDetailForm"
 */
public class MaPmMstrDetailForm extends BaseForm
{
    //========================================================================
    /** 공통 */ 
    private MaPmMstrCommonDTO maPmMstrCommonDTO = new MaPmMstrCommonDTO();
    //========================================================================
    /** 상세 */
    private MaPmMstrDetailDTO maPmMstrDetailDTO = new MaPmMstrDetailDTO();
    /** 정검탭*/
    private WorkPmListDInsPointDetailDTO workPmListDInsPointDetailDTO = new WorkPmListDInsPointDetailDTO();
    

	public MaPmMstrCommonDTO getMaPmMstrCommonDTO() {
		return maPmMstrCommonDTO;
	}

    public void setMaPmMstrCommonDTO(MaPmMstrCommonDTO maPmMstrCommonDTO) {
		this.maPmMstrCommonDTO = maPmMstrCommonDTO;
	}

	public MaPmMstrDetailDTO getMaPmMstrDetailDTO() {
		return maPmMstrDetailDTO;
	}

	public void setMaPmMstrDetailDTO(MaPmMstrDetailDTO maPmMstrDetailDTO) {
		this.maPmMstrDetailDTO = maPmMstrDetailDTO;
	}

    public WorkPmListDInsPointDetailDTO getWorkPmListDInsPointDetailDTO()
    {
        return workPmListDInsPointDetailDTO;
    }

    public void setWorkPmListDInsPointDetailDTO(
            WorkPmListDInsPointDetailDTO workPmListDInsPointDetailDTO)
    {
        this.workPmListDInsPointDetailDTO = workPmListDInsPointDetailDTO;
    }
	
	
}
