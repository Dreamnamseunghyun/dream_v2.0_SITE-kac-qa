package dream.org.wrkgrp.dto;

import common.bean.BaseDTO;

/**
 * 작업그룹 - 상세 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 */
public class OrgWrkgrpDetailDTO extends BaseDTO
{
    /**작업그룹ID */
    private String wrkgroupId               ="";
    /** 회사*/
    private String compNo                   ="";
    
    
    /**작업그룹Code*/
    private String wrkGroup                 ="";
    /**작업그룹Id*/
    private String wrkGroupDesc             ="";
    /**전문분야Code*/
    private String wrkspcType               ="";
    /**전문분야명*/
    private String wrkspcTypeDesc           ="";
    /**대상자Id(emp_id`)*/
    private String empwrkspcId              ="";
    /** 대상자이름*/
    private String empwrkspcName            ="";
    /**기술등급Code*/
    private String wrkspcGrade              =""; 
    /**기술등급*/
    private String wrkspcGradeDesc          ="";
    /** 비고 */
    private String remark                   ="";
    public String getWrkgroupId()
    {
        return wrkgroupId;
    }
    public void setWrkgroupId(String wrkgroupId)
    {
        this.wrkgroupId = wrkgroupId;
    }
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
    public String getWrkGroup()
    {
        return wrkGroup;
    }
    public void setWrkGroup(String wrkGroup)
    {
        this.wrkGroup = wrkGroup;
    }
    public String getWrkGroupDesc()
    {
        return wrkGroupDesc;
    }
    public void setWrkGroupDesc(String wrkGroupDesc)
    {
        this.wrkGroupDesc = wrkGroupDesc;
    }
    public String getWrkspcType()
    {
        return wrkspcType;
    }
    public void setWrkspcType(String wrkspcType)
    {
        this.wrkspcType = wrkspcType;
    }
    public String getWrkspcTypeDesc()
    {
        return wrkspcTypeDesc;
    }
    public void setWrkspcTypeDesc(String wrkspcTypeDesc)
    {
        this.wrkspcTypeDesc = wrkspcTypeDesc;
    }
    public String getEmpwrkspcId()
    {
        return empwrkspcId;
    }
    public void setEmpwrkspcId(String empwrkspcId)
    {
        this.empwrkspcId = empwrkspcId;
    }
    public String getEmpwrkspcName()
    {
        return empwrkspcName;
    }
    public void setEmpwrkspcName(String empwrkspcName)
    {
        this.empwrkspcName = empwrkspcName;
    }
    public String getWrkspcGrade()
    {
        return wrkspcGrade;
    }
    public void setWrkspcGrade(String wrkspcGrade)
    {
        this.wrkspcGrade = wrkspcGrade;
    }
    public String getWrkspcGradeDesc()
    {
        return wrkspcGradeDesc;
    }
    public void setWrkspcGradeDesc(String wrkspcGradeDesc)
    {
        this.wrkspcGradeDesc = wrkspcGradeDesc;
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
