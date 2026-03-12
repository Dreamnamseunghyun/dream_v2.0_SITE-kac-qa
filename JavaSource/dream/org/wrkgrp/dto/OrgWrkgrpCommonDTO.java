package dream.org.wrkgrp.dto;

import common.bean.BaseDTO;

/**
 * 작업그룹 공통 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 * 
 */
public class OrgWrkgrpCommonDTO extends BaseDTO
{
	
	/**작업그룹ID */
    private String wrkgroupId               ="";
    /** 회사*/
    private String compNo                   ="";
    
    
    /**필터 - 작업그룹Code*/
    private String filterWrkGroup           ="";
    /**필터 - 작업그룹Id*/
    private String filterWrkGroupDesc       ="";
    /** 필터-전문분야Code*/
    private String filterWrkspcType               ="";
    /** 필터-전문분야명*/
    private String filterWrkspcTypeDesc           ="";
    /** 필터- 대상자Id*/
    private String filterEmpwrkspcId              ="";
    /** 필터- 대상자이름*/
    private String filterEmpwrkspcName            ="";
    /** 필터- 기술등급Code*/
    private String filterWrkspcGrade              =""; 
    /** 필터- 기술등급*/
    private String filterWrkspcGradeDesc          ="";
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
    public String getFilterWrkGroup()
    {
        return filterWrkGroup;
    }
    public void setFilterWrkGroup(String filterWrkGroup)
    {
        this.filterWrkGroup = filterWrkGroup;
    }
    public String getFilterWrkGroupDesc()
    {
        return filterWrkGroupDesc;
    }
    public void setFilterWrkGroupDesc(String filterWrkGroupDesc)
    {
        this.filterWrkGroupDesc = filterWrkGroupDesc;
    }
    public String getFilterWrkspcType()
    {
        return filterWrkspcType;
    }
    public void setFilterWrkspcType(String filterWrkspcType)
    {
        this.filterWrkspcType = filterWrkspcType;
    }
    public String getFilterWrkspcTypeDesc()
    {
        return filterWrkspcTypeDesc;
    }
    public void setFilterWrkspcTypeDesc(String filterWrkspcTypeDesc)
    {
        this.filterWrkspcTypeDesc = filterWrkspcTypeDesc;
    }
    public String getFilterEmpwrkspcId()
    {
        return filterEmpwrkspcId;
    }
    public void setFilterEmpwrkspcId(String filterEmpwrkspcId)
    {
        this.filterEmpwrkspcId = filterEmpwrkspcId;
    }
    public String getFilterEmpwrkspcName()
    {
        return filterEmpwrkspcName;
    }
    public void setFilterEmpwrkspcName(String filterEmpwrkspcName)
    {
        this.filterEmpwrkspcName = filterEmpwrkspcName;
    }
    public String getFilterWrkspcGrade()
    {
        return filterWrkspcGrade;
    }
    public void setFilterWrkspcGrade(String filterWrkspcGrade)
    {
        this.filterWrkspcGrade = filterWrkspcGrade;
    }
    public String getFilterWrkspcGradeDesc()
    {
        return filterWrkspcGradeDesc;
    }
    public void setFilterWrkspcGradeDesc(String filterWrkspcGradeDesc)
    {
        this.filterWrkspcGradeDesc = filterWrkspcGradeDesc;
    }
}
