package dream.work.pm.list.form;

import common.struts.BaseForm;
import dream.work.pm.list.dto.MaPmPlanPopupDTO;

/**
 * 상세 Form
 * @author  jung7126
 * @version $Id: MaPmMstrDetailForm.java,v 1.0 2015/12/02 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maPmPlanPopupForm"
 */
public class MaPmPlanPopupForm extends BaseForm
{
    //========================================================================
    /** 공통 */ 
    private MaPmPlanPopupDTO maPmPlanPopupDTO=new MaPmPlanPopupDTO();

    public MaPmPlanPopupDTO getMaPmPlanPopupDTO()
    {
        return maPmPlanPopupDTO;
    }

    public void setMaPmPlanPopupDTO(MaPmPlanPopupDTO maPmPlanPopupDTO)
    {
        this.maPmPlanPopupDTO = maPmPlanPopupDTO;
    }
}
