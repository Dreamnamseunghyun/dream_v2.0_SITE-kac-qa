package enhance.kac.edu.treval.job.dto;

import common.bean.BaseDTO;

/**
 * 직무교육훈련실기 상세 dto
 * @author  hyosung
 * @version $Id: EduTrevalJobPracDetailDTO.java,v 1.1  hyosung Exp $
 * @since   1.0
 */
public class EduTrevalJobPracDetailDTO extends BaseDTO
{
    /** 실기 iD */
    private String eduPracticalId       ="";
    /** 실기계획상세ID*/
    private String eduPracticalListId   ="";
    /** 실기계획상세항목 */
    private String eduPracticalListDesc ="";
    /** 배점*/
    private String listPoints           ="";
    /** 평가점수*/
    private String listScore            ="";
    /** 비고*/
    private String remark               ="";
    
    public String getEduPracticalId()
    {
        return eduPracticalId;
    }
    public void setEduPracticalId(String eduPracticalId)
    {
        this.eduPracticalId = eduPracticalId;
    }
    public String getEduPracticalListId()
    {
        return eduPracticalListId;
    }
    public void setEduPracticalListId(String eduPracticalListId)
    {
        this.eduPracticalListId = eduPracticalListId;
    }
    public String getEduPracticalListDesc()
    {
        return eduPracticalListDesc;
    }
    public void setEduPracticalListDesc(String eduPracticalListDesc)
    {
        this.eduPracticalListDesc = eduPracticalListDesc;
    }
    public String getListPoints()
    {
        return listPoints;
    }
    public void setListPoints(String listPoints)
    {
        this.listPoints = listPoints;
    }
    public String getListScore()
    {
        return listScore;
    }
    public void setListScore(String listScore)
    {
        this.listScore = listScore;
    }
    public String getRemark()
    {
        return remark;
    }
    public void setRemark(String remark)
    {
        this.remark = remark;
    }
}
