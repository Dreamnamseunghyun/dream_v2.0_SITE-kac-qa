package dream.org.wrkgrp.dto;

import common.bean.BaseDTO;

/**
 * 전문분야 대상자 LOV DTO
 * @author  hyosung
 * @version $Id: LovWrkgrpListDTO.java,v 1.1 2016/01/18 09:12:12 hyosung Exp $
 * @since   1.0
 */
public class LovWrkgrpListDTO extends BaseDTO
{
    /** 회사*/
    private String compNo                   ="";
    /** 대상자Id */
    private String empId                    ="";
    /** 대장자명*/
    private String empwrkspcName            ="";
    /** 전문분야*/
    private String wrkspcType               ="";
    /** 전문분야명*/
    private String wrkspcTypeDesc           ="";
    /** 기술등급*/
    private String wrkspcGrade              ="";
    /** 기술등급*/
    private String wrkspcGradeDesc          ="";
    /** 근무여뷰*/
    private String isJoin					="";
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
    public String getEmpId()
    {
        return empId;
    }
    public void setEmpId(String empId)
    {
        this.empId = empId;
    }
    public String getEmpwrkspcName()
    {
        return empwrkspcName;
    }
    public void setEmpwrkspcName(String empwrkspcName)
    {
        this.empwrkspcName = empwrkspcName;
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
	public String getIsJoin() {
		return isJoin;
	}
	public void setIsJoin(String isJoin) {
		this.isJoin = isJoin;
	}
}
