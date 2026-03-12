package enhance.kac.edu.trainrecord.form;

import common.struts.BaseForm;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCertCommonDTO;

/**
 * 교육훈련기록부 - 자격 목록 form
 * @author  hyosung
 * @version $Id: EduTrainRecordCertListForm.java, hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduTrainRecordCertListForm"
 */
public class EduTrainRecordCertListForm extends BaseForm
{    
    /** 교육훈련기록부공통DTO*/
    private EduTrainRecordCommonDTO eduTrainRecordCommonDTO=new EduTrainRecordCommonDTO();
    /** 교육훈련기록부DTO*/
    private EduTrainRecordCertCommonDTO eduTrainRecordCertCommonDTO =new EduTrainRecordCertCommonDTO();
    
    public EduTrainRecordCommonDTO getEduTrainRecordCommonDTO()
    {
        return eduTrainRecordCommonDTO;
    }
    public void setEduTrainRecordCommonDTO(EduTrainRecordCommonDTO eduTrainRecordCommonDTO)
    {
        this.eduTrainRecordCommonDTO = eduTrainRecordCommonDTO;
    }
    public EduTrainRecordCertCommonDTO getEduTrainRecordCertCommonDTO()
    {
        return eduTrainRecordCertCommonDTO;
    }
    public void setEduTrainRecordCertCommonDTO(
            EduTrainRecordCertCommonDTO eduTrainRecordCertCommonDTO)
    {
        this.eduTrainRecordCertCommonDTO = eduTrainRecordCertCommonDTO;
    }
}
