package enhance.kac.edu.user.dto;

import common.bean.BaseDTO;

/**
 * LOV 초기교육완료목록 dto
 * @author  hyosung
 * @version $Id: LovEduUserPlanListDTO.java,v 1.1  hyosung Exp $
 * @since   1.0
 */
public class LovEduUserPlanListDTO extends BaseDTO
{
    /** 교육훈련 ID */
    private String eduUserPlanId    = "";
    /** 교육훈련명 */
    private String eduUserPlanDesc  = "";
    /** 교육훈련기간 */
    private String resultStartDate  = "";
    private String resultEndDate    = "";
    
    public String getEduUserPlanId()
    {
        return eduUserPlanId;
    }
    public void setEduUserPlanId(String eduUserPlanId)
    {
        this.eduUserPlanId = eduUserPlanId;
    }
    public String getEduUserPlanDesc()
    {
        return eduUserPlanDesc;
    }
    public void setEduUserPlanDesc(String eduUserPlanDesc)
    {
        this.eduUserPlanDesc = eduUserPlanDesc;
    }
    public String getResultStartDate()
    {
        return resultStartDate;
    }
    public void setResultStartDate(String resultStartDate)
    {
        this.resultStartDate = resultStartDate;
    }
    public String getResultEndDate()
    {
        return resultEndDate;
    }
    public void setResultEndDate(String resultEndDate)
    {
        this.resultEndDate = resultEndDate;
    }
}
