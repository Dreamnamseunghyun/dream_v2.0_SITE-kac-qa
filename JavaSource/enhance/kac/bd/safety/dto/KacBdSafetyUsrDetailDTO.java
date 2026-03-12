package enhance.kac.bd.safety.dto;

import common.bean.BaseDTO;

/**
 * 안전컨설팅 상세 dto
 * @author  hyosung
 * @version $Id: KacBdDetailDTO.java,v 1.1  hyosung Exp $
 * @since   1.0
 */
public class KacBdSafetyUsrDetailDTO extends BaseDTO
{
	/**회사NO */
    private String compNo                     ="";
    /** 안전컨설팅수행자ID*/
    private String safeConsltUsrId            ="";
    
    /**안전컨설팅id*/
    private String safeConsltId               ="";
    /**안전컨설팅No*/
    private String safeConsltNo               ="";
    /**  성명id  */
    private String attempId                     ="";
    /**  성명*/
    private  String attempDesc                  ="";
    /**  부서Id*/
    private  String deptId                      ="";
    /** 부서명 */
    private String deptName                     ="";
    /** 비고*/
    private String remark                       ="";
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
    public String getSafeConsltUsrId()
    {
        return safeConsltUsrId;
    }
    public void setSafeConsltUsrId(String safeConsltUsrId)
    {
        this.safeConsltUsrId = safeConsltUsrId;
    }
    public String getSafeConsltId()
    {
        return safeConsltId;
    }
    public void setSafeConsltId(String safeConsltId)
    {
        this.safeConsltId = safeConsltId;
    }
    public String getSafeConsltNo()
    {
        return safeConsltNo;
    }
    public void setSafeConsltNo(String safeConsltNo)
    {
        this.safeConsltNo = safeConsltNo;
    }
    public String getAttempId()
    {
        return attempId;
    }
    public void setAttempId(String attempId)
    {
        this.attempId = attempId;
    }
    public String getAttempDesc()
    {
        return attempDesc;
    }
    public void setAttempDesc(String attempDesc)
    {
        this.attempDesc = attempDesc;
    }
    public String getDeptId()
    {
        return deptId;
    }
    public void setDeptId(String deptId)
    {
        this.deptId = deptId;
    }
    public String getDeptName()
    {
        return deptName;
    }
    public void setDeptName(String deptName)
    {
        this.deptName = deptName;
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
