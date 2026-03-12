package dream.work.mng.dto;

import common.bean.BaseDTO;

/**
 * 지적사항 상세 dto
 * @author  kim21017
 * @version $Id: WorkMngErDetailDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class WorkMngErDetailDTO extends BaseDTO
{
    /** 회사*/
    private String compNo                   ="";
   /** 지적사항id*/
    private String mnginserId           ="";
    /** 관리검사id*/
    private String mnginslstId          ="";
    /** 관리검사명*/
    private String mnginsDesc           ="";
    /** 공항id*/
    private String aplocId              ="";
    /** 공항명*/
    private String aplocDesc            ="";
    /** 현장id*/
    private String fdlocId              ="";
    /** 현장명*/
    private String fdlocDesc            ="";
    /** 제목*/
    private String description          ="";
    /** 팀장id*/
    private String tleader              ="";
    /** 팀장명*/
    private String tleaderDesc          ="";
    /** 검사관id*/
    private String examiner             ="";
    /** 검사관*/
    private String examinerDesc         ="";
    /** 중요정도id*/
    private String imptGrade            ="";
    /** 중요정도명*/
    private String imptGradeDesc        ="";
    /** 종결여부id*/
    private String mnginserStatus       ="";
    /** 종결여부 */
    private String mnginserStatusDesc   ="";
    /** 부적합사항*/
    private String nonconformity        ="";
    /** 조치(권고)시힝*/
    private String recommend            ="";
    /**조치결과 */
    private String result               ="";
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
    public String getMnginserId()
    {
        return mnginserId;
    }
    public void setMnginserId(String mnginserId)
    {
        this.mnginserId = mnginserId;
    }
    public String getMnginslstId()
    {
        return mnginslstId;
    }
    public void setMnginslstId(String mnginslstId)
    {
        this.mnginslstId = mnginslstId;
    }
    public String getAplocId()
    {
        return aplocId;
    }
    public void setAplocId(String aplocId)
    {
        this.aplocId = aplocId;
    }
    public String getAplocDesc()
    {
        return aplocDesc;
    }
    public void setAplocDesc(String aplocDesc)
    {
        this.aplocDesc = aplocDesc;
    }
    public String getFdlocId()
    {
        return fdlocId;
    }
    public void setFdlocId(String fdlocId)
    {
        this.fdlocId = fdlocId;
    }
    public String getFdlocDesc()
    {
        return fdlocDesc;
    }
    public void setFdlocDesc(String fdlocDesc)
    {
        this.fdlocDesc = fdlocDesc;
    }
    public String getDescription()
    {
        return description;
    }
    public void setDescription(String description)
    {
        this.description = description;
    }
    public String getTleader()
    {
        return tleader;
    }
    public void setTleader(String tleader)
    {
        this.tleader = tleader;
    }
    public String getTleaderDesc()
    {
        return tleaderDesc;
    }
    public void setTleaderDesc(String tleaderDesc)
    {
        this.tleaderDesc = tleaderDesc;
    }
    public String getExaminer()
    {
        return examiner;
    }
    public void setExaminer(String examiner)
    {
        this.examiner = examiner;
    }
    public String getExaminerDesc()
    {
        return examinerDesc;
    }
    public void setExaminerDesc(String examinerDesc)
    {
        this.examinerDesc = examinerDesc;
    }
    public String getImptGrade()
    {
        return imptGrade;
    }
    public void setImptGrade(String imptGrade)
    {
        this.imptGrade = imptGrade;
    }
    public String getImptGradeDesc()
    {
        return imptGradeDesc;
    }
    public void setImptGradeDesc(String imptGradeDesc)
    {
        this.imptGradeDesc = imptGradeDesc;
    }
    public String getMnginserStatus()
    {
        return mnginserStatus;
    }
    public void setMnginserStatus(String mnginserStatus)
    {
        this.mnginserStatus = mnginserStatus;
    }
    public String getMnginserStatusDesc()
    {
        return mnginserStatusDesc;
    }
    public void setMnginserStatusDesc(String mnginserStatusDesc)
    {
        this.mnginserStatusDesc = mnginserStatusDesc;
    }
    public String getNonconformity()
    {
        return nonconformity;
    }
    public void setNonconformity(String nonconformity)
    {
        this.nonconformity = nonconformity;
    }
    public String getRecommend()
    {
        return recommend;
    }
    public void setRecommend(String recommend)
    {
        this.recommend = recommend;
    }
    public String getResult()
    {
        return result;
    }
    public void setResult(String result)
    {
        this.result = result;
    }
    public String getMnginsDesc()
    {
        return mnginsDesc;
    }
    public void setMnginsDesc(String mnginsDesc)
    {
        this.mnginsDesc = mnginsDesc;
    }
   
}