package enhance.kac.edu.trainrecord.form;

import common.struts.BaseForm;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCertCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCertDetailDTO;

/**
 * 교육훈련기록부 - 자격 상세 Form
 * @author  hyosung
 * @version $Id: EduTrainRecordCertDetailForm.java,v 1.0  hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduTrainRecordCertDetailForm"
 */
public class EduTrainRecordCertDetailForm extends BaseForm
{
    /** 교육훈련기록부DTO*/
    private EduTrainRecordCommonDTO eduTrainRecordCommonDTO=new EduTrainRecordCommonDTO();
    /** 교육훈련기록부 자격 */
    private EduTrainRecordCertCommonDTO eduTrainRecordCertCommonDTO=new EduTrainRecordCertCommonDTO();
    /** 교육훈련기록부 자격 상세DTO*/
    private EduTrainRecordCertDetailDTO eduTrainRecordCertDetailDTO=new EduTrainRecordCertDetailDTO();
    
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
    public void setEduTrainRecordCertCommonDTO(EduTrainRecordCertCommonDTO eduTrainRecordCertCommonDTO)
    {
        this.eduTrainRecordCertCommonDTO = eduTrainRecordCertCommonDTO;
    }
    public EduTrainRecordCertDetailDTO getEduTrainRecordCertDetailDTO()
    {
        return eduTrainRecordCertDetailDTO;
    }
    public void setEduTrainRecordCertDetailDTO(EduTrainRecordCertDetailDTO eduTrainRecordCertDetailDTO)
    {
        this.eduTrainRecordCertDetailDTO = eduTrainRecordCertDetailDTO;
    }
}
