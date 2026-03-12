package enhance.kac.edu.trainrecord.form;

import common.struts.BaseForm;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordWorkCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordWorkDetailDTO;

/**
 * 교육훈련기록부 - 업무이력 상세 Form
 * @author  hyosung
 * @version $Id: EduTrainRecordWorkDetailForm.java,v 1.0  hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduTrainRecordWorkDetailForm"
 */
public class EduTrainRecordWorkDetailForm extends BaseForm
{
    /** 교육훈련기록부DTO*/
    private EduTrainRecordCommonDTO eduTrainRecordCommonDTO=new EduTrainRecordCommonDTO();
    /** 교육훈련기록부 업무이력 */
    private EduTrainRecordWorkCommonDTO eduTrainRecordWorkCommonDTO=new EduTrainRecordWorkCommonDTO();
    /** 교육훈련기록부 업무이력 상세DTO*/
    private EduTrainRecordWorkDetailDTO eduTrainRecordWorkDetailDTO=new EduTrainRecordWorkDetailDTO();
    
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
    public void setEduTrainRecordWorkCommonDTO(EduTrainRecordWorkCommonDTO eduTrainRecordWorkCommonDTO)
    {
        this.eduTrainRecordWorkCommonDTO = eduTrainRecordWorkCommonDTO;
    }
    public EduTrainRecordWorkDetailDTO getEduTrainRecordWorkDetailDTO()
    {
        return eduTrainRecordWorkDetailDTO;
    }
    public void setEduTrainRecordWorkDetailDTO(EduTrainRecordWorkDetailDTO eduTrainRecordWorkDetailDTO)
    {
        this.eduTrainRecordWorkDetailDTO = eduTrainRecordWorkDetailDTO;
    }
}
