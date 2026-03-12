package enhance.kac.edu.trainrecord.form;

import common.struts.BaseForm;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordCommonDTO;
import enhance.kac.edu.trainrecord.dto.EduTrainRecordDetailDTO;

/**
 * 교육훈련기록부- 상세 Form
 * @author  hyosung
 * @version $Id: EduTrainRecordDetailForm.java,v 1.0  hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduTrainRecordDetailForm"
 */
public class EduTrainRecordDetailForm extends BaseForm
{
    private EduTrainRecordCommonDTO eduTrainRecordCommonDTO=new EduTrainRecordCommonDTO(); 
    private EduTrainRecordDetailDTO eduTrainRecordDetailDTO=new  EduTrainRecordDetailDTO();

    public EduTrainRecordCommonDTO getEduTrainRecordCommonDTO()
    {
        return eduTrainRecordCommonDTO;
    }
    public void setEduTrainRecordCommonDTO(EduTrainRecordCommonDTO eduTrainRecordCommonDTO)
    {
        this.eduTrainRecordCommonDTO = eduTrainRecordCommonDTO;
    }
    public EduTrainRecordDetailDTO getEduTrainRecordDetailDTO()
    {
        return eduTrainRecordDetailDTO;
    }
    public void setEduTrainRecordDetailDTO(EduTrainRecordDetailDTO eduTrainRecordDetailDTO)
    {
        this.eduTrainRecordDetailDTO = eduTrainRecordDetailDTO;
    }
}
