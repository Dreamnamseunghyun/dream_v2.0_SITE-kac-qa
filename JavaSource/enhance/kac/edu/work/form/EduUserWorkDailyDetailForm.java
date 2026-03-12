package enhance.kac.edu.work.form;

import common.struts.BaseForm;
import enhance.kac.edu.work.dto.EduUserWorkCommonDTO;
import enhance.kac.edu.work.dto.EduUserWorkDailyCommonDTO;
import enhance.kac.edu.work.dto.EduUserWorkDailyDetailDTO;

/**
 * 개인별근무표일정 상세 Form
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @struts.form name="eduUserWorkDailyDetailForm"
 */
public class EduUserWorkDailyDetailForm extends BaseForm
{
    private EduUserWorkCommonDTO eduUserWorkCommonDTO = new EduUserWorkCommonDTO();
    private EduUserWorkDailyCommonDTO eduUserWorkDailyCommonDTO = new EduUserWorkDailyCommonDTO();
    private EduUserWorkDailyDetailDTO eduUserWorkDailyDetailDTO = new EduUserWorkDailyDetailDTO();
    
    public EduUserWorkCommonDTO getEduUserWorkCommonDTO()
    {
        return eduUserWorkCommonDTO;
    }
    public void setEduUserWorkCommonDTO(EduUserWorkCommonDTO eduUserWorkCommonDTO)
    {
        this.eduUserWorkCommonDTO = eduUserWorkCommonDTO;
    }
    public EduUserWorkDailyCommonDTO getEduUserWorkDailyCommonDTO()
    {
        return eduUserWorkDailyCommonDTO;
    }
    public void setEduUserWorkDailyCommonDTO(EduUserWorkDailyCommonDTO eduUserWorkDailyCommonDTO)
    {
        this.eduUserWorkDailyCommonDTO = eduUserWorkDailyCommonDTO;
    }
    public EduUserWorkDailyDetailDTO getEduUserWorkDailyDetailDTO()
    {
        return eduUserWorkDailyDetailDTO;
    }
    public void setEduUserWorkDailyDetailDTO(EduUserWorkDailyDetailDTO eduUserWorkDailyDetailDTO)
    {
        this.eduUserWorkDailyDetailDTO = eduUserWorkDailyDetailDTO;
    }
}
