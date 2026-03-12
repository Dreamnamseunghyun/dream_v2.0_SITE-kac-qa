package dream.work.pm.list.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 상세 DTO
 * @author  jung7126
 * @version $Id: MaPmMstrDetailDTO.java,v 1.0 2015/12/02 08:44:16 jung7126 Exp $
 * @since   1.0
 *
 */
public class MaPmPlanPopupDTO extends BaseDTO
{
    /** pmid*/
    private String pmId     		="";
    /** date*/
    private String pmDate   		="";
    /** remark*/
    private String remark   		="";
    /** parameter -type */
    private String objectType		="";
    /** parameter -id */
    private String objectId			="";
    /** 비행검사구분코드 */
    private String flyInsType		="";
    /** 비행검사구분명	 */
    private String flyInsTypeDesc	="";
    
    /** 점검형태 */
    private String pmType			="";
    private String pmTypeDesc		="";
    
    public String getPmType() {
		return pmType;
	}
	public void setPmType(String pmType) {
		this.pmType = pmType;
	}
	public String getPmTypeDesc() {
		return pmTypeDesc;
	}
	public void setPmTypeDesc(String pmTypeDesc) {
		this.pmTypeDesc = pmTypeDesc;
	}
	public String getFlyInsType() {
		return flyInsType;
	}
	public void setFlyInsType(String flyInsType) {
		this.flyInsType = flyInsType;
	}
	public String getFlyInsTypeDesc() {
		return flyInsTypeDesc;
	}
	public void setFlyInsTypeDesc(String flyInsTypeDesc) {
		this.flyInsTypeDesc = flyInsTypeDesc;
	}
	public String getPmId()
    {
        return pmId;
    }
    public void setPmId(String pmId)
    {
        this.pmId = pmId;
    }
    public String getPmDate()
    {
        return pmDate;
    }
    public void setPmDate(String pmDate)
    {
        this.pmDate = CommonUtil.convertDate(pmDate);
    }
    public String getRemark()
    {
        return remark;
    }
    public void setRemark(String remark)
    {
        this.remark = remark;
    }
	public String getObjectType() {
		return objectType;
	}
	public void setObjectType(String objectType) {
		this.objectType = objectType;
	}
	public String getObjectId() {
		return objectId;
	}
	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}
}
