package enhance.kac.edu.course.dto;

import common.bean.BaseDTO;

/**
 * 교육훈련과정 목록 dto
 * @author  hyosung
 * @version $Id: EduCourseCommonDTO.java, hyosung Exp $
 * @since   1.0
 */
public class EduCourseCommonDTO extends BaseDTO
{
	/** 회사번호 */
    private String compNo                  ="";
    /** 교육과정ID*/
    private String eduCrsLstId             ="";
    /** 교육과정No*/
    private String eduCrsLstNo             ="";
    /** 교육과정명*/
    private String description             ="";
    /** 교육구분*/
    private String trType                   ="";
    /** 교육구분 명*/
    private String trTypeDesc               ="";
    /** 입교가능교육Id*/
    private String cEduCrsLstId            ="";
    /** 입교가능교육*/
    private String cEduCrsLstDesc          ="";
    /** 교육종류 id*/
    private String eduCrsLstType           ="";  
    /** 교육종류명*/
    private String eduCrsTypeDesc       ="";
    /** 교육기관*/
    private String trainAgency             ="";
    /** 설비종류id*/
    private String eqCtgId                 ="";
    /** 설비종류명*/
    private String eqCtgDesc               ="";
    /** 자격증id*/
    private String certificateId             ="";
    /** 자격증*/
    private String certifi                  ="";
    /** 사용 여부*/
    private String isUse                    ="";
    /** 최신ver 여부*/
    private String isLastVersion            ="";
    /** revision진행상태*/
    private String revisionStatus           ="";
    /** revision 진행상태 명*/
    private String revisionStatusDesc       ="";
    /** Revision번호id*/
    private String revisionHistId               ="";
    /** Revision번호*/
    private String revisionHistNo               ="";
    
    
    /** 교과목ID*/
    private String eduCrsContId             ="";
    /** 입교가능ID*/
    private String eduCrsMapId              ="";
    /** 자격증Id*/
    private String eduCrsCertId            ="";
    /** 설비Id*/
    private String eduCrsEqId               ="";
    /** 교범Id*/
    private String eduManualId              ="";
    
    /** 교육종류 */
    private String eduCourseType            = "";
    
    /** 자격증 ID (filter) */
    private String filterEduCertId          = "";
    /** 자격증 명 (filter) */
    private String filterEduCertDesc        = "";
    
    
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
    public String getEduCrsLstId()
    {
        return eduCrsLstId;
    }
    public void setEduCrsLstId(String eduCrsLstId)
    {
        this.eduCrsLstId = eduCrsLstId;
    }
    
    public String getEduCrsLstNo()
    {
        return eduCrsLstNo;
    }
    public void setEduCrsLstNo(String eduCrsLstNo)
    {
        this.eduCrsLstNo = eduCrsLstNo;
    }
    public String getDescription()
    {
        return description;
    }
    public void setDescription(String description)
    {
        this.description = description;
    }
    public String getTrType()
    {
        return trType;
    }
    public void setTrType(String trType)
    {
        this.trType = trType;
    }
    public String getTrTypeDesc()
    {
        return trTypeDesc;
    }
    public void setTrTypeDesc(String trTypeDesc)
    {
        this.trTypeDesc = trTypeDesc;
    }
    public String getcEduCrsLstId()
    {
        return cEduCrsLstId;
    }
    public void setcEduCrsLstId(String cEduCrsLstId)
    {
        this.cEduCrsLstId = cEduCrsLstId;
    }
    public String getcEduCrsLstDesc()
    {
        return cEduCrsLstDesc;
    }
    public void setcEduCrsLstDesc(String cEduCrsLstDesc)
    {
        this.cEduCrsLstDesc = cEduCrsLstDesc;
    }
    public String getEduCrsLstType()
    {
        return eduCrsLstType;
    }
    public void setEduCrsLstType(String eduCrsLstType)
    {
        this.eduCrsLstType = eduCrsLstType;
    }
   
    public String getEduCrsTypeDesc()
    {
        return eduCrsTypeDesc;
    }
    public void setEduCrsTypeDesc(String eduCrsTypeDesc)
    {
        this.eduCrsTypeDesc = eduCrsTypeDesc;
    }
    public String getTrainAgency()
    {
        return trainAgency;
    }
    public void setTrainAgency(String trainAgency)
    {
        this.trainAgency = trainAgency;
    }
    public String getEqCtgId()
    {
        return eqCtgId;
    }
    public void setEqCtgId(String eqCtgId)
    {
        this.eqCtgId = eqCtgId;
    }
    public String getEqCtgDesc()
    {
        return eqCtgDesc;
    }
    public void setEqCtgDesc(String eqCtgDesc)
    {
        this.eqCtgDesc = eqCtgDesc;
    }
    public String getCertificateId()
    {
        return certificateId;
    }
    public void setCertificateId(String certificateId)
    {
        this.certificateId = certificateId;
    }
    public String getCertifi()
    {
        return certifi;
    }
    public void setCertifi(String certifi)
    {
        this.certifi = certifi;
    }
    public String getEduCrsMapId()
    {
        return eduCrsMapId;
    }
    public void setEduCrsMapId(String eduCrsMapId)
    {
        this.eduCrsMapId = eduCrsMapId;
    }
    public String getEduCrsCertId()
    {
        return eduCrsCertId;
    }
    public void setEduCrsCertId(String eduCrsCertId)
    {
        this.eduCrsCertId = eduCrsCertId;
    }
    public String getEduCrsEqId()
    {
        return eduCrsEqId;
    }
    public void setEduCrsEqId(String eduCrsEqId)
    {
        this.eduCrsEqId = eduCrsEqId;
    }
    public String getEduManualId()
    {
        return eduManualId;
    }
    public void setEduManualId(String eduManualId)
    {
        this.eduManualId = eduManualId;
    }
    public String getEduCrsContId()
    {
        return eduCrsContId;
    }
    public void setEduCrsContId(String eduCrsContId)
    {
        this.eduCrsContId = eduCrsContId;
    }
    public String getIsLastVersion()
    {
        return isLastVersion;
    }
    public void setIsLastVersion(String isLastVersion)
    {
        this.isLastVersion = isLastVersion;
    }
    public String getRevisionStatus()
    {
        return revisionStatus;
    }
    public void setRevisionStatus(String revisionStatus)
    {
        this.revisionStatus = revisionStatus;
    }
    public String getRevisionStatusDesc()
    {
        return revisionStatusDesc;
    }
    public void setRevisionStatusDesc(String revisionStatusDesc)
    {
        this.revisionStatusDesc = revisionStatusDesc;
    }
    public String getRevisionHistId()
    {
        return revisionHistId;
    }
    public void setRevisionHistId(String revisionHistId)
    {
        this.revisionHistId = revisionHistId;
    }
    public String getRevisionHistNo()
    {
        return revisionHistNo;
    }
    public void setRevisionHistNo(String revisionHistNo)
    {
        this.revisionHistNo = revisionHistNo;
    }
    public String getIsUse()
    {
        return isUse;
    }
    public void setIsUse(String isUse)
    {
        this.isUse = isUse;
    }
    public String getEduCourseType()
    {
        return eduCourseType;
    }
    public void setEduCourseType(String eduCourseType)
    {
        this.eduCourseType = eduCourseType;
    }
    public String getFilterEduCertId()
    {
        return filterEduCertId;
    }
    public void setFilterEduCertId(String filterEduCertId)
    {
        this.filterEduCertId = filterEduCertId;
    }
    public String getFilterEduCertDesc()
    {
        return filterEduCertDesc;
    }
    public void setFilterEduCertDesc(String filterEduCertDesc)
    {
        this.filterEduCertDesc = filterEduCertDesc;
    }

}