package enhance.kac.bd.mng.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 장애보고 상세 dto
 * @author  hyosung
 * @version $Id: KacBdDetailDTO.java,v 1.1 2015/12/04 09:10:45 hyosung Exp $
 * @since   1.0
 */
public class KacBdDetailDTO extends BaseDTO
{
	/**회사NO */
    private String compNo      ="";
    /**장애Id*/
    private String bdlstId      ="";
    /**장애No */
    private String bdlstNo      ="";
    /** 장애발생상태 */
    private String bdlstStatus      ="";
    /**장애발생상태명 */
    private String bdStatusDesc     ="";
    /** 장애설비id*/
    private String equipId          ="";
    /** 장애설비명*/
    private String equipDesc        ="";
    /** 모델*/
    private String model            ="";
    /** 설비위치*/
    private String eqLocId          ="";
    /** 설비위치명*/
    private String eqLocDesc        ="";
    /** 설치일자*/
    private String setupDate        ="";
    /** 운용개시일자*/
    private String runDate        ="";
    //장애일자와 장애일시는 하나로 표현해준다. 
    /** 장애시작일자*/
    private String bdStartDate          ="";
    /** 장애시작시간*/
    private String bdStartTime          ="";
    /** 장애복구일자*/
    private String bdEndDate        ="";
    /** 장애복구시간*/
    private String bdEndTime          ="";
    /** 장애발견상황*/
    private String situation        ="";
    /** 장애내용 및 원인*/
    private String bdCause            ="";
    
    /** 운용중지일자*/
    private String eqStopSDate         ="";
    /** 운용중지시간*/
    private String eqStopSTime         ="";
    /** 운용중지종료일*/
    private String eqStopEDate        ="";
    /** 운용중지종료시*/
    private String eqStopETime          ="";
    
    /** 운용중지시간*/
    private String eqStopTime           ="";
    
    /** 항공고시보요청자*/
    private String notamBy        ="";
    /** 항공고시보요청자Id*/
    private String notamId        ="";
    
    /** NATAM#  */
    private String notamNo          ="";
    
    /** 발행요청일  */
    private String notamReqDate          ="";
    /** 발행요청시간  */
    private String notamReqTime          ="";
    /** 중지발행일  */
    private String notamStopDate          ="";
    /** 중지발행시간  */
    private String notamStopTime          ="";
    /** 복구발행일  */
    private String notamRunDate          ="";
    /** 복구발행시간  */
    private String notamRunTime          ="";
    
    /** 장애기록자Id  */
    private String creId          ="";
    /** 장애기록자  */
    private String creBy          ="";
    /** 부서Id  */
    private String deptId          ="";
    /** 부서  */
    private String deptName          ="";
    /** 검토자 ID */
    private String confirmId          ="";
    /** 검토자  */
    private String confirmBy          ="";
    /** 장애보고종류 */
    private String bdlstType	= "";
    
    private String bdlstTypeDesc	= "";
    /** refId*/
    private String refId            ="";
    /** refType*/
    private String refType          ="";
    /** 장애장치명*/
    private String obstaclesDesc          ="";
    
    
    public String getObstaclesDesc() {
		return obstaclesDesc;
	}
	public void setObstaclesDesc(String obstaclesDesc) {
		this.obstaclesDesc = obstaclesDesc;
	}
	public String getBdlstTypeDesc() {
		return bdlstTypeDesc;
	}
	public void setBdlstTypeDesc(String bdlstTypeDesc) {
		this.bdlstTypeDesc = bdlstTypeDesc;
	}
	public String getBdlstType() {
		return bdlstType;
	}
	public void setBdlstType(String bdlstType) {
		this.bdlstType = bdlstType;
	}
	public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
    public String getBdlstId()
    {
        return bdlstId;
    }
    public void setBdlstId(String bdlstId)
    {
        this.bdlstId = bdlstId;
    }
    public String getBdlstNo()
    {
        return bdlstNo;
    }
    public void setBdlstNo(String bdlstNo)
    {
        this.bdlstNo = bdlstNo;
    }
    public String getBdlstStatus()
    {
        return bdlstStatus;
    }
    
    
    
    public String getBdStatusDesc()
    {
        return bdStatusDesc;
    }
    public void setBdStatusDesc(String bdStatusDesc)
    {
        this.bdStatusDesc = bdStatusDesc;
    }
    public void setBdlstStatus(String bdlstStatus)
    {
        this.bdlstStatus = bdlstStatus;
    }
    public String getEquipId()
    {
        return equipId;
    }
    public void setEquipId(String equipId)
    {
        this.equipId = equipId;
    }
    public String getEquipDesc()
    {
        return equipDesc;
    }
    public void setEquipDesc(String equipDesc)
    {
        this.equipDesc = equipDesc;
    }
    public String getModel()
    {
        return model;
    }
    public void setModel(String model)
    {
        this.model = model;
    }
    public String getEqLocId()
    {
        return eqLocId;
    }
    public void setEqLocId(String eqLocId)
    {
        this.eqLocId = eqLocId;
    }
    public String getEqLocDesc()
    {
        return eqLocDesc;
    }
    public void setEqLocDesc(String eqLocDesc)
    {
        this.eqLocDesc = eqLocDesc;
    }
    public String getSetupDate()
    {
        return setupDate;
    }
    public void setSetupDate(String setupDate)
    {
        this.setupDate = CommonUtil.convertDate(setupDate);
    }
    
    
    public String getRunDate()
    {
        return runDate;
    }
    public void setRunDate(String runDate)
    {
        this.runDate = CommonUtil.convertDate(runDate);
    }
    public String getBdStartDate()
    {
        return bdStartDate;
    }
    public void setBdStartDate(String bdStartDate)
    {
        this.bdStartDate = CommonUtil.convertDate(bdStartDate);
    }
    public String getBdStartTime()
    {
        return bdStartTime;
    }
    public void setBdStartTime(String bdStartTime)
    {
        this.bdStartTime = CommonUtil.convertTime(bdStartTime);
    }
    public String getBdEndDate()
    {
        return bdEndDate;
    }
    public void setBdEndDate(String bdEndDate)
    {
        this.bdEndDate = CommonUtil.convertDate(bdEndDate);
    }
    public String getBdEndTime()
    {
        return bdEndTime;
    }
    public void setBdEndTime(String bdEndTime)
    {
        this.bdEndTime = CommonUtil.convertTime(bdEndTime);
    }
    public String getSituation()
    {
        return situation;
    }
    public void setSituation(String situation)
    {
        this.situation = situation;
    }
    public String getBdCause()
    {
        return bdCause;
    }
    public void setBdCause(String bdCause)
    {
        this.bdCause = bdCause;
    }
    public String getEqStopSDate()
    {
        return eqStopSDate;
    }
    public void setEqStopSDate(String eqStopSDate)
    {
        this.eqStopSDate = CommonUtil.convertDate(eqStopSDate);
    }
    public String getEqStopSTime()
    {
        return eqStopSTime;
    }
    public void setEqStopSTime(String eqStopSTime)
    {
        this.eqStopSTime = CommonUtil.convertTime(eqStopSTime);
    }
    public String getEqStopEDate()
    {
        return eqStopEDate;
    }
    public void setEqStopEDate(String eqStopEDate)
    {
        this.eqStopEDate = CommonUtil.convertDate(eqStopEDate);
    }
    public String getEqStopETime()
    {
        return eqStopETime;
    }
    public void setEqStopETime(String eqStopETime)
    {
        this.eqStopETime = CommonUtil.convertTime(eqStopETime);
    }
    public String getEqStopTime()
    {
        return eqStopTime;
    }
    public void setEqStopTime(String eqStopTime)
    {
        this.eqStopTime = CommonUtil.convertMoney(eqStopTime);
    }
    public String getNotamBy()
    {
        return notamBy;
    }
    public void setNotamBy(String notamBy)
    {
        this.notamBy = notamBy;
    }
    public String getNotamId()
    {
        return notamId;
    }
    public void setNotamId(String notamId)
    {
        this.notamId = notamId;
    }
   
    public String getNotamNo()
    {
        return notamNo;
    }
    public void setNotamNo(String notamNo)
    {
        this.notamNo = notamNo;
    }
    public String getNotamReqDate()
    {
        return notamReqDate;
    }
    public void setNotamReqDate(String notamReqDate)
    {
        this.notamReqDate = CommonUtil.convertDate(notamReqDate);
    }
    public String getNotamReqTime()
    {
        return notamReqTime;
    }
    public void setNotamReqTime(String notamReqTime)
    {
        this.notamReqTime = CommonUtil.convertTime(notamReqTime);
    }
    public String getNotamStopDate()
    {
        return notamStopDate;
    }
    public void setNotamStopDate(String notamStopDate)
    {
        this.notamStopDate = CommonUtil.convertDate(notamStopDate);
    }
    public String getNotamStopTime()
    {
        return notamStopTime;
    }
    public void setNotamStopTime(String notamStopTime)
    {
        this.notamStopTime = CommonUtil.convertTime(notamStopTime);
    }
    public String getNotamRunDate()
    {
        return notamRunDate;
    }
    public void setNotamRunDate(String notamRunDate)
    {
        this.notamRunDate = CommonUtil.convertDate(notamRunDate);
    }
    public String getNotamRunTime()
    {
        return notamRunTime;
    }
    public void setNotamRunTime(String notamRunTime)
    {
        this.notamRunTime = CommonUtil.convertTime(notamRunTime);
    }
    public String getCreId()
    {
        return creId;
    }
    public void setCreId(String creId)
    {
        this.creId = creId;
    }
    public String getCreBy()
    {
        return creBy;
    }
    public void setCreBy(String creBy)
    {
        this.creBy = creBy;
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
    public String getConfirmBy()
    {
        return confirmBy;
    }
    public void setConfirmBy(String confirmBy)
    {
        this.confirmBy = confirmBy;
    }
    public String getConfirmId()
    {
        return confirmId;
    }
    public void setConfirmId(String confirmId)
    {
        this.confirmId = confirmId;
    }
    public String getRefId()
    {
        return refId;
    }
    public void setRefId(String refId)
    {
        this.refId = refId;
    }
    public String getRefType()
    {
        return refType;
    }
    public void setRefType(String refType)
    {
        this.refType = refType;
    }
}