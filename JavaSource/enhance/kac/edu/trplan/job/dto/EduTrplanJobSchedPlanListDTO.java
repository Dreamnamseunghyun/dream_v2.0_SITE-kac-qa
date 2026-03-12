package enhance.kac.edu.trplan.job.dto;

import common.bean.BaseDTO;

/**
 * 직무교육훈련 교과목 상세 DTO
 * @author  jung7126
 * @version $Id: WorkPmListEquipDetailDTO.java,v 1.1 2015/12/04 09:10:45 jung7126 Exp $
 * @since   1.0
 */
public class EduTrplanJobSchedPlanListDTO extends BaseDTO
{
    /** 직무교육훈련 교과목 상세 ID */
    private String eduSpecialDetailId   = "";
    /** 직무교육훈련 교과목 ID */
    private String eduSpecialListId     = "";
    /** 직무교육훈련 ID */
    private String eduSpecialId         = "";
    
    public String getEduSpecialDetailId()
    {
        return eduSpecialDetailId;
    }
    public void setEduSpecialDetailId(String eduSpecialDetailId)
    {
        this.eduSpecialDetailId = eduSpecialDetailId;
    }
    public String getEduSpecialListId()
    {
        return eduSpecialListId;
    }
    public void setEduSpecialListId(String eduSpecialListId)
    {
        this.eduSpecialListId = eduSpecialListId;
    }
    public String getEduSpecialId()
    {
        return eduSpecialId;
    }
    public void setEduSpecialId(String eduSpecialId)
    {
        this.eduSpecialId = eduSpecialId;
    }
}
