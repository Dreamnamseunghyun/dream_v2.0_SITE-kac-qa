package enhance.kac.edu.trplan.basic.form;

import common.struts.BaseForm;
import dream.doc.file.dto.MaDocLibCommonDTO;
import enhance.kac.edu.trplan.basic.dto.EduTrplanBasicCommonDTO;
import enhance.kac.edu.trplan.basic.dto.EduTrplanBasicDetailDTO;

/**
 * 초기교육훈련- 상세 Form
 * @author  hyosung
 * @version $Id: EduTrplanBasicDetailForm.java,v 1.0  hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduTrplanBasicDetailForm"
 */
public class EduTrplanBasicDetailForm extends BaseForm
{
    /** 초기교육훈련*/
    private EduTrplanBasicCommonDTO eduTrplanBasicCommonDTO=new EduTrplanBasicCommonDTO();
    /** 초기교육훈련 상세DTO*/
    private EduTrplanBasicDetailDTO eduTrplanBasicDetailDTO=new EduTrplanBasicDetailDTO();
    /** 첨부문서*/
    private MaDocLibCommonDTO maDocLibCommonDTO=new MaDocLibCommonDTO();
    
    public EduTrplanBasicCommonDTO getEduTrplanBasicCommonDTO()
    {
        return eduTrplanBasicCommonDTO;
    }
    public void setEduTrplanBasicCommonDTO(EduTrplanBasicCommonDTO eduTrplanBasicCommonDTO)
    {
        this.eduTrplanBasicCommonDTO = eduTrplanBasicCommonDTO;
    }
    public EduTrplanBasicDetailDTO getEduTrplanBasicDetailDTO()
    {
        return eduTrplanBasicDetailDTO;
    }
    public void setEduTrplanBasicDetailDTO(EduTrplanBasicDetailDTO eduTrplanBasicDetailDTO)
    {
        this.eduTrplanBasicDetailDTO = eduTrplanBasicDetailDTO;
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
