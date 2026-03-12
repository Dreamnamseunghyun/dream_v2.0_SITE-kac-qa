package dream.work.mng.dto;

import common.bean.BaseDTO;

/**
 * 수범사례 상세 dto
 * @author  kim21017
 * @version $Id: WorkMngBestDetailDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class WorkMngBestDetailDTO extends BaseDTO
{
    /** 회사*/
    private String compNo           ="";
    /** 관리검사Id*/
    private String mnginslstId       ="";
    /** 수범사례id*/
    private String mnginsbestId     ="";
    /** 공항명id*/
    private String aplocId              ="";
    /** 공항명*/
    private String aplocDesc            ="";
    /** 현장명id*/
    private String fdlocId              ="";
    /** 현장명*/
    private String fdlocDesc            ="";
    /** 제 목 */
    private String description          ="";
    /** 내용*/
    private String contents         ="";
    /** 비고 */
    private String remark               ="";
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
    public String getMnginslstId()
    {
        return mnginslstId;
    }
    public void setMnginslstId(String mnginslstId)
    {
        this.mnginslstId = mnginslstId;
    }
    public String getMnginsbestId()
    {
        return mnginsbestId;
    }
    public void setMnginsbestId(String mnginsbestId)
    {
        this.mnginsbestId = mnginsbestId;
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
    public String getContents()
    {
        return contents;
    }
    public void setContents(String contents)
    {
        this.contents = contents;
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