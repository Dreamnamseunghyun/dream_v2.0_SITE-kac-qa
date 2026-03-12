package enhance.ottogi.madoccntr.maec.dto;

import common.bean.BaseDTO;

/**
 * 동종기계정보 공통 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 * 
 */
public class MaDocCntrEcCommonDTO extends BaseDTO
{
    /** 첨부파일 Object Type id*/
    public static final String OBJECT_TYPE  = "130";
    public static final String DOCCNTR_TYPE = "EC";
    
    /** 회사코드 */
    private String compNo                   = "";
    /** 자료 Id */
    private String docCntrId                = "";
    
    /** Filter-회사코드 */
    private String filterCompNo             = "";
    /** 제목 */
    private String filterDescription        = "";
    /** 등록일자 From  */
    private String filterFromDate           = "";
    /** 등록일자  To */
    private String filterToDate             = "";
    /** 자료번호 */
    private String filterDocCntrNo          = "";
    /** 설비종류 */
    private String filterEqCtgId            = "";
    private String filterEqCtgDesc          = "";
    /** 등록부서Id */
    private String filterDeptId             = "";
    /** 등록부서명 */
    private String filterDeptDesc           = "";
    /** 등록자Id */
    private String filterUserId             = "";
    /** 등록자명 */
    private String filterUserName           = "";
    /** 동종기계정보 타입 */
    private String docCntrType              = "";
    /** 첨부파일 타입 */
    private String objectType              = "";
    
    
    public String getObjectType()
    {
        return objectType;
    }
    public void setObjectType(String objectType)
    {
        this.objectType = objectType;
    }
    public String getDocCntrType()
    {
        return docCntrType;
    }
    public void setDocCntrType(String docCntrType)
    {
        this.docCntrType = docCntrType;
    }
    public String getFilterEqCtgId()
    {
        return filterEqCtgId;
    }
    public void setFilterEqCtgId(String filterEqCtgId)
    {
        this.filterEqCtgId = filterEqCtgId;
    }
    public String getFilterEqCtgDesc()
    {
        return filterEqCtgDesc;
    }
    public void setFilterEqCtgDesc(String filterEqCtgDesc)
    {
        this.filterEqCtgDesc = filterEqCtgDesc;
    }
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
    public String getDocCntrId()
    {
        return docCntrId;
    }
    public void setDocCntrId(String docCntrId)
    {
        this.docCntrId = docCntrId;
    }
    public String getFilterCompNo()
    {
        return filterCompNo;
    }
    public void setFilterCompNo(String filterCompNo)
    {
        this.filterCompNo = filterCompNo;
    }
    public String getFilterDescription()
    {
        return filterDescription;
    }
    public void setFilterDescription(String filterDescription)
    {
        this.filterDescription = filterDescription;
    }
    public String getFilterFromDate()
    {
        return filterFromDate;
    }
    public void setFilterFromDate(String filterFromDate)
    {
        this.filterFromDate = filterFromDate;
    }
    public String getFilterToDate()
    {
        return filterToDate;
    }
    public void setFilterToDate(String filterToDate)
    {
        this.filterToDate = filterToDate;
    }
    public String getFilterDocCntrNo()
    {
        return filterDocCntrNo;
    }
    public void setFilterDocCntrNo(String filterDocCntrNo)
    {
        this.filterDocCntrNo = filterDocCntrNo;
    }
    public String getFilterDeptId()
    {
        return filterDeptId;
    }
    public void setFilterDeptId(String filterDeptId)
    {
        this.filterDeptId = filterDeptId;
    }
    public String getFilterDeptDesc()
    {
        return filterDeptDesc;
    }
    public void setFilterDeptDesc(String filterDeptDesc)
    {
        this.filterDeptDesc = filterDeptDesc;
    }
    public String getFilterUserId()
    {
        return filterUserId;
    }
    public void setFilterUserId(String filterUserId)
    {
        this.filterUserId = filterUserId;
    }
    public String getFilterUserName()
    {
        return filterUserName;
    }
    public void setFilterUserName(String filterUserName)
    {
        this.filterUserName = filterUserName;
    }
    public String getOBJECT_TYPE()
    {
        return OBJECT_TYPE;
    }
    
}
