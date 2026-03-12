package enhance.kac.edu.trainrecord.form;

import common.struts.BaseForm;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCommonDTO;

/**
 * 교육훈련기록부- 목록 form
 * 
 * @author hyosung
 * @version $Id: EduTrainRecordListForm.java, hyosung Exp $
 * @since 1.0
 * @struts.form name="eduTrainRecordListForm"
 */
public class EduTrainRecordListForm  extends BaseForm
{
    /** 교육훈련기록부 공통 DTO */
    private EduTrainRecordCommonDTO eduTrainRecordCommonDTO = new EduTrainRecordCommonDTO();

    public EduTrainRecordCommonDTO getEduTrainRecordCommonDTO()
    {
        return eduTrainRecordCommonDTO;
    }

    public void setEduTrainRecordCommonDTO(EduTrainRecordCommonDTO eduTrainRecordCommonDTO)
    {
        this.eduTrainRecordCommonDTO = eduTrainRecordCommonDTO;
    }
}
