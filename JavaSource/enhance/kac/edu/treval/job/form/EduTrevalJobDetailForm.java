package enhance.kac.edu.treval.job.form;

import common.struts.BaseForm;
import dream.doc.file.dto.MaDocLibCommonDTO;
import enhance.kac.edu.treval.job.dto.EduTrevalJobCommonDTO;
import enhance.kac.edu.treval.job.dto.EduTrevalJobDetailDTO;

/**
 * 직무교육훈련실기- 상세 Form
 * @author  hyosung
 * @version $Id: EduTrevalJobDetailForm.java,v 1.0  hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduTrevalJobDetailForm"
 */
public class EduTrevalJobDetailForm extends BaseForm
{
    /** 직무교육훈련실기*/
    private EduTrevalJobCommonDTO eduTrevalJobCommonDTO=new EduTrevalJobCommonDTO();
    /** 직무교육훈련실기 상세DTO*/
    private EduTrevalJobDetailDTO eduTrevalJobDetailDTO=new EduTrevalJobDetailDTO();
    /** 첨부문서 DTO */
    private MaDocLibCommonDTO maDocLibCommonDTO = new MaDocLibCommonDTO();

    public EduTrevalJobCommonDTO getEduTrevalJobCommonDTO()
    {
        return eduTrevalJobCommonDTO;
    }
    public void setEduTrevalJobCommonDTO(EduTrevalJobCommonDTO eduTrevalJobCommonDTO)
    {
        this.eduTrevalJobCommonDTO = eduTrevalJobCommonDTO;
    }
    public EduTrevalJobDetailDTO getEduTrevalJobDetailDTO()
    {
        return eduTrevalJobDetailDTO;
    }
    public void setEduTrevalJobDetailDTO(EduTrevalJobDetailDTO eduTrevalJobDetailDTO)
    {
        this.eduTrevalJobDetailDTO = eduTrevalJobDetailDTO;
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
