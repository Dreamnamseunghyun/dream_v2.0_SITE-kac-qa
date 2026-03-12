package enhance.kac.bd.mng.dto;

import common.bean.BaseDTO;

/**
 * 예방설비 상세 DTO
 * @author  jung7126
 * @version $Id: KacBdEquipDetailDTO.java,v 1.1 2015/12/04 09:10:45 jung7126 Exp $
 * @since   1.0
 */
public class KacBdEquipDetailDTO extends BaseDTO
{
	/** 예방작업설비ID */
	private String bdEquipId			= "";
	/** 설비id*/
	private String equipId				= "";
	/** 설비명*/
	private String equipDesc			= "";
	/** 설비위치ID */
	private String eqLocId				= "";
	/** 설비위치명 */
	private String eqLocDesc			= "";
	/** 설비종류ID */
	private String eqCtgId				= "";
	/** 설비종류명 */
	private String eqCtgDesc			= "";
	/** 모델 */
    private String model                = "";
    /** 설치일자 */
    private String setupDate            = "";
    /** 운영개시일자 */
    private String runDate              = "";
	/** 비고 */
	private String remark               = "";
	
	public String getRunDate()
    {
        return runDate;
    }
    public void setRunDate(String runDate)
    {
        this.runDate = runDate;
    }
    public String getModel()
    {
        return model;
    }
    public void setModel(String model)
    {
        this.model = model;
    }
    public String getSetupDate()
    {
        return setupDate;
    }
    public void setSetupDate(String setupDate)
    {
        this.setupDate = setupDate;
    }
    public String getBdEquipId() {
		return bdEquipId;
	}
	public void setBdEquipId(String bdEquipId) {
		this.bdEquipId = bdEquipId;
	}
	public String getEquipId() {
		return equipId;
	}
	public void setEquipId(String equipId) {
		this.equipId = equipId;
	}
	public String getEquipDesc() {
		return equipDesc;
	}
	public void setEquipDesc(String equipDesc) {
		this.equipDesc = equipDesc;
	}
	public String getEqLocId() {
		return eqLocId;
	}
	public void setEqLocId(String eqLocId) {
		this.eqLocId = eqLocId;
	}
	public String getEqLocDesc() {
		return eqLocDesc;
	}
	public void setEqLocDesc(String eqLocDesc) {
		this.eqLocDesc = eqLocDesc;
	}
	public String getEqCtgId() {
		return eqCtgId;
	}
	public void setEqCtgId(String eqCtgId) {
		this.eqCtgId = eqCtgId;
	}
	public String getEqCtgDesc() {
		return eqCtgDesc;
	}
	public void setEqCtgDesc(String eqCtgDesc) {
		this.eqCtgDesc = eqCtgDesc;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	
}