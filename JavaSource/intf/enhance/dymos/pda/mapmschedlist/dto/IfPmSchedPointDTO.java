package intf.enhance.dymos.pda.mapmschedlist.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 예방점검 DTO
 * @author  kim21017
 * @version $Id: IfPmSchedCommonDTO.java,v 1.0 2015/12/02 09:13:08 kim21017 Exp $
 * @since   1.0
 * 
 */
public class IfPmSchedPointDTO extends BaseDTO
{
    /** 회사코드 */
	private String compNo  = "";
	/** 점검결과ID */
	private String woPointId   = "";
	/** 점검수치값 */
    private String resultValue  = "";
    /** 점검판정값 */
    private String pmPointRsltStatus    = "";
    /** 비고 */
    private String remark       = "";
    /** 점검자사번 */
    private String empNo        = "";
    /** 스캔일자 */
    private String scanDate     = "";
    /** 스캔시간 */
    private String scanTime     = "";
    /** 점검일자 */
    private String actualDate   = "";
    /** 점검시간 */
    private String actualTime   = "";
    
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
    public String getWoPointId()
    {
        return woPointId;
    }
    public void setWoPointId(String woPointId)
    {
        this.woPointId = woPointId;
    }
    public String getResultValue()
    {
        return resultValue;
    }
    public void setResultValue(String resultValue)
    {
        this.resultValue = resultValue;
    }
    public String getPmPointRsltStatus()
    {
        return pmPointRsltStatus;
    }
    public void setPmPointRsltStatus(String pmPointRsltStatus)
    {
        this.pmPointRsltStatus = pmPointRsltStatus;
    }
    public String getRemark()
    {
        return remark;
    }
    public void setRemark(String remark)
    {
        this.remark = remark;
    }
    public String getEmpNo()
    {
        return empNo;
    }
    public void setEmpNo(String empNo)
    {
        this.empNo = empNo;
    }
    public String getScanDate()
    {
        return scanDate;
    }
    public void setScanDate(String scanDate)
    {
        this.scanDate = scanDate;
    }
    public String getScanTime()
    {
        return scanTime;
    }
    public void setScanTime(String scanTime)
    {
        this.scanTime = scanTime;
    }
    public String getActualDate()
    {
        return actualDate;
    }
    public void setActualDate(String actualDate)
    {
        this.actualDate = actualDate;
    }
    public String getActualTime()
    {
        return actualTime;
    }
    public void setActualTime(String actualTime)
    {
        this.actualTime = actualTime;
    }
    
}
