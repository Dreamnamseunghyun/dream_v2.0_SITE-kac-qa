package dream.org.emp.dto;

import common.bean.BaseDTO;

/**
 * 사원별전문분야 item - 상세  DTO
 * @author  hyosung
 * @version $Id: PartAdjStkTakeDetailDTO.java,v 1.1 2015/12/04 09:10:45 hyosung Exp $
 * @since   1.0
 */
public class OrgEmpWrkspcDetailDTO extends BaseDTO
{
	/** 사원별전문분야ID */
	private String empWrkspcId 	       = "";
	/** 사원ID*/
	private String empId               ="";
	/** 전문분야TYPE*/
	private String wrkspcType          ="";
	/** 전문분야명*/
	private String wrkspcTypeDesc      ="";
	/** 전문분야 기술등급*/
	private String wrkspcGrade         ="";
	/** 점누분야 기술등급*/
	private String wrkspcGradeDesc     ="";
	/** 설비종류*/
	private String eqctgId             ="";
	/** 설비종류명*/
	private String eqctgDesc           ="";
	/** 경력*/
	private String careerNum          ="";
    public String getEmpWrkspcId()
    {
        return empWrkspcId;
    }
    public void setEmpWrkspcId(String empWrkspcId)
    {
        this.empWrkspcId = empWrkspcId;
    }
    public String getEmpId()
    {
        return empId;
    }
    public void setEmpId(String empId)
    {
        this.empId = empId;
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
    public String getEqctgId()
    {
        return eqctgId;
    }
    public void setEqctgId(String eqctgId)
    {
        this.eqctgId = eqctgId;
    }
    public String getEqctgDesc()
    {
        return eqctgDesc;
    }
    public void setEqctgDesc(String eqctgDesc)
    {
        this.eqctgDesc = eqctgDesc;
    }
    public String getCareerNum()
    {
        return careerNum;
    }
    public void setCareerNum(String careerNum)
    {
        this.careerNum = careerNum;
    }
  
}