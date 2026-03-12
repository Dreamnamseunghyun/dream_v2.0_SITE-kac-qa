package enhance.kac.edu.trainrecord.form;

import common.struts.BaseForm;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordWorkCommonDTO;

/**
 * 교육훈련기록부 - 업무이력 목록 form
 * @author  hyosung
 * @version $Id: EduTrainRecordWorkListForm.java, hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduTrainRecordWorkListForm"
 */
public class EduTrainRecordWorkListForm extends BaseForm
{    
    /** 교육훈련기록부공통DTO*/
    private EduTrainRecordCommonDTO eduTrainRecordCommonDTO=new EduTrainRecordCommonDTO();
    /** 교육훈련기록부DTO*/
    private EduTrainRecordWorkCommonDTO eduTrainRecordWorkCommonDTO =new EduTrainRecordWorkCommonDTO();
    
    public EduTrainRecordCommonDTO getEduTrainRecordCommonDTO()
    {
        return eduTrainRecordCommonDTO;
    }
    public void setEduTrainRecordCommonDTO(EduTrainRecordCommonDTO eduTrainRecordCommonDTO)
    {
        this.eduTrainRecordCommonDTO = eduTrainRecordCommonDTO;
    }
    public EduTrainRecordWorkCommonDTO getEduTrainRecordWorkCommonDTO()
    {
        return eduTrainRecordWorkCommonDTO;
    }
    public void setEduTrainRecordWorkCommonDTO(
            EduTrainRecordWorkCommonDTO eduTrainRecordWorkCommonDTO)
    {
        this.eduTrainRecordWorkCommonDTO = eduTrainRecordWorkCommonDTO;
    }
}
