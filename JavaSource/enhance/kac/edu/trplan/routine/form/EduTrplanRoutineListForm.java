package enhance.kac.edu.trplan.routine.form;

import common.struts.BaseForm;
import enhance.kac.edu.trplan.routine.dto.EduTrplanRoutineCommonDTO;

/**
 * 정기교육훈련- 목록 form
 * @author  hyosung
 * @version $Id: EduTrplanRoutineListForm.java, hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduTrplanRoutineListForm"
 */
public class EduTrplanRoutineListForm extends BaseForm
{    
    /** 정기교육훈련*/
    private EduTrplanRoutineCommonDTO eduTrplanRoutineCommonDTO=new EduTrplanRoutineCommonDTO();
   
    public EduTrplanRoutineCommonDTO getEduTrplanRoutineCommonDTO()
    {
        return eduTrplanRoutineCommonDTO;
    }
    public void setEduTrplanRoutineCommonDTO(EduTrplanRoutineCommonDTO eduTrplanRoutineCommonDTO)
    {
        this.eduTrplanRoutineCommonDTO = eduTrplanRoutineCommonDTO;
    }

}
