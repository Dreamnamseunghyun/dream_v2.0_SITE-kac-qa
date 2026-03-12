package enhance.kac.edu.trplan.routine.form;

import common.struts.BaseForm;
import dream.doc.file.dto.MaDocLibCommonDTO;
import enhance.kac.edu.trplan.routine.dto.EduTrplanRoutineCommonDTO;
import enhance.kac.edu.trplan.routine.dto.EduTrplanRoutineDetailDTO;

/**
 * 정기교육훈련- 상세 Form
 * @author  hyosung
 * @version $Id: EduTrplanRoutineDetailForm.java,v 1.0  hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduTrplanRoutineDetailForm"
 */
public class EduTrplanRoutineDetailForm extends BaseForm
{
    /** 정기교육훈련*/
    private EduTrplanRoutineCommonDTO eduTrplanRoutineCommonDTO=new EduTrplanRoutineCommonDTO();
    /** 정기교육훈련 상세DTO*/
    private EduTrplanRoutineDetailDTO eduTrplanRoutineDetailDTO=new EduTrplanRoutineDetailDTO();
    /** 첨부문서*/
    private MaDocLibCommonDTO maDocLibCommonDTO=new MaDocLibCommonDTO();
    
    public EduTrplanRoutineCommonDTO getEduTrplanRoutineCommonDTO()
    {
        return eduTrplanRoutineCommonDTO;
    }
    public void setEduTrplanRoutineCommonDTO(EduTrplanRoutineCommonDTO eduTrplanRoutineCommonDTO)
    {
        this.eduTrplanRoutineCommonDTO = eduTrplanRoutineCommonDTO;
    }
    public EduTrplanRoutineDetailDTO getEduTrplanRoutineDetailDTO()
    {
        return eduTrplanRoutineDetailDTO;
    }
    public void setEduTrplanRoutineDetailDTO(EduTrplanRoutineDetailDTO eduTrplanRoutineDetailDTO)
    {
        this.eduTrplanRoutineDetailDTO = eduTrplanRoutineDetailDTO;
    }
    public MaDocLibCommonDTO getMaDocLibCommonDTO()
    {
        return maDocLibCommonDTO;
    }
    public void setMaDocLibCommonDTO(MaDocLibCommonDTO maDocLibCommonDTO)
    {
        this.maDocLibCommonDTO = maDocLibCommonDTO;
    }
    
   
}
