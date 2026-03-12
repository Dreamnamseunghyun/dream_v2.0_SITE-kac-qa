package dream.work.pmi.list.dto;

import common.bean.BaseDTO;

/**
 * 점검결과이력 목록  DTO
 * @author  kim21017
 * @version $Id: WorkPmiRsltHistListDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class WorkPmiRsltHistListDTO extends BaseDTO
{
	/** 검사항목 id */
	private String pmInsPointId 	= "";
	/** 검사항목 id */
	private String pmPointId 		= "";
	/** 검사항목 no */
    private String pmPointNo        = "";
    /** PM no */
    private String pmNo             = "";
	/** 설비ID */
	private String equipId 			= "";
	/** 선택된 결재종류 */
	private String selectApprType   = "";
	/** filter - 시작일자 */
	private String filterStartDate 	= "";
	/** filter - 종료일자 */
	private String filterEndDate 	= "";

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
    public String getFilterStartDate() {
		return filterStartDate;
	}
	public void setFilterStartDate(String filterStartDate) {
		this.filterStartDate = filterStartDate;
	}
	public String getFilterEndDate() {
		return filterEndDate;
	}
	public void setFilterEndDate(String filterEndDate) {
		this.filterEndDate = filterEndDate;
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
	}
	public String getPmInsPointId() {
		return pmInsPointId;
	}
	public void setPmInsPointId(String pmInsPointId) {
		this.pmInsPointId = pmInsPointId;
	}

}