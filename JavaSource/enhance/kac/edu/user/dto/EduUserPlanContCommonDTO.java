package enhance.kac.edu.user.dto;

import common.bean.BaseDTO;

/**
 * 개인별훈련교과목 CommonDTO
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 */
public class EduUserPlanContCommonDTO extends BaseDTO
{
    /** 훈련계획 ID */
    private String eduUserPlanId            = "";
    /** 훈련교과목 ID */
    private String eduUserPlanContId        = "";
    
    public String getEduUserPlanId()
    {
        return eduUserPlanId;
    }
    public void setEduUserPlanId(String eduUserPlanId)
    {
        this.eduUserPlanId = eduUserPlanId;
    }
    public String getEduUserPlanContId()
    {
        return eduUserPlanContId;
    }
    public void setEduUserPlanContId(String eduUserPlanContId)
    {
        this.eduUserPlanContId = eduUserPlanContId;
    }
}