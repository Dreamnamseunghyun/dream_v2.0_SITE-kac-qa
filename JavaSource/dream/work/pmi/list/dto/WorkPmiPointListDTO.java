package dream.work.pmi.list.dto;

import common.bean.BaseDTO;

/**
 * 점검작업 점검 목록 DTO
 * @author  kim21017
 * @version $Id: WorkPmiPointListDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class WorkPmiPointListDTO extends BaseDTO
{
	/** 검사항목 id */
	private String pmInsPointId 	= "";
	/** 검사항목 id */
	private String pmPointId 		= "";
	/** 설비ID */
	private String equipId 			= "";
	/** 선택된 결재종류 */
	private String selectApprType      = "";
	
	private String pmNo             = "";
	
	private String pmPointNo        = "";

	public String getPmNo()
    {
        return pmNo;
    }
    public void setPmNo(String pmNo)
    {
        this.pmNo = pmNo;
    }
    public String getPmPointNo()
    {
        return pmPointNo;
    }
    public void setPmPointNo(String pmPointNo)
    {
        this.pmPointNo = pmPointNo;
    }
    public String getSelectApprType() {
		return selectApprType;
	}
	public void setSelectApprType(String selectApprType) {
		this.selectApprType = selectApprType;
	}
	public String getEquipId() {
		return equipId;
	}
	public void setEquipId(String equipId) {
		this.equipId = equipId;
	}
	public String getPmPointId() {
		return pmPointId;
	}
	public void setPmPointId(String pmPointId) {
		this.pmPointId = pmPointId;
		super.setAuditKey(pmPointId);
	}
	public String getPmInsPointId() {
		return pmInsPointId;
	}
	public void setPmInsPointId(String pmInsPointId) {
		this.pmInsPointId = pmInsPointId;
		super.setAuditKey(pmInsPointId);
	}

}