package enhance.kac.edu.trainrecord.form;

import common.struts.BaseForm;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCrsCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCrsDetailDTO;

/**
 * 교육훈련기록부 - 교육과정 상세 Form
 * @author  hyosung
 * @version $Id: EduTrainRecordCrsDetailForm.java,v 1.0  hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduTrainRecordCrsDetailForm"
 */
public class EduTrainRecordCrsDetailForm extends BaseForm
{
    /** 교육훈련기록부DTO*/
    private EduTrainRecordCommonDTO eduTrainRecordCommonDTO=new EduTrainRecordCommonDTO();
    /** 교육훈련기록부 교육과정 */
    private EduTrainRecordCrsCommonDTO eduTrainRecordCrsCommonDTO=new EduTrainRecordCrsCommonDTO();
    /** 교육훈련기록부 교육과정 상세DTO*/
    private EduTrainRecordCrsDetailDTO eduTrainRecordCrsDetailDTO=new EduTrainRecordCrsDetailDTO();
    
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
    public void setEduTrainRecordCrsCommonDTO(EduTrainRecordCrsCommonDTO eduTrainRecordCrsCommonDTO)
    {
        this.eduTrainRecordCrsCommonDTO = eduTrainRecordCrsCommonDTO;
    }
    public EduTrainRecordCrsDetailDTO getEduTrainRecordCrsDetailDTO()
    {
        return eduTrainRecordCrsDetailDTO;
    }
    public void setEduTrainRecordCrsDetailDTO(EduTrainRecordCrsDetailDTO eduTrainRecordCrsDetailDTO)
    {
        this.eduTrainRecordCrsDetailDTO = eduTrainRecordCrsDetailDTO;
    }
}
