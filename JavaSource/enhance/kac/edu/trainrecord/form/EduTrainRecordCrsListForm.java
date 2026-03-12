package enhance.kac.edu.trainrecord.form;

import common.struts.BaseForm;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCrsCommonDTO;

/**
 * 교육훈련기록부 - 교육과정 목록 form
 * @author  hyosung
 * @version $Id: EduTrainRecordCrsListForm.java, hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduTrainRecordCrsListForm"
 */
public class EduTrainRecordCrsListForm extends BaseForm
{    
    /** 교육훈련기록부공통DTO*/
    private EduTrainRecordCommonDTO eduTrainRecordCommonDTO=new EduTrainRecordCommonDTO();
    /** 교육훈련기록부DTO*/
    private EduTrainRecordCrsCommonDTO eduTrainRecordCrsCommonDTO =new EduTrainRecordCrsCommonDTO();
    
    public EduTrainRecordCommonDTO getEduTrainRecordCommonDTO()
    {
        return eduTrainRecordCommonDTO;
    }
    public void setEduTrainRecordCommonDTO(EduTrainRecordCommonDTO eduTrainRecordCommonDTO)
    {
        this.eduTrainRecordCommonDTO = eduTrainRecordCommonDTO;
    }
    public EduTrainRecordCrsCommonDTO getEduTrainRecordCrsCommonDTO()
    {
        return eduTrainRecordCrsCommonDTO;
    }
    public void setEduTrainRecordCrsCommonDTO(
            EduTrainRecordCrsCommonDTO eduTrainRecordCrsCommonDTO)
    {
        this.eduTrainRecordCrsCommonDTO = eduTrainRecordCrsCommonDTO;
    }
}
