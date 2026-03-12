package dream.work.cal.pmrinsyear.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 비행점검 일정생성 POP DTO
 * @author  kim21017
 * @version $Id: WorkCalPmFInsCreateDTO.java,v 1.0 2015/12/02 09:13:08 kim21017 Exp $
 * @since   1.0
 *
 */
public class WorkCalPmFInsCreateDTO extends BaseDTO
{
	/** 스케쥴 ID */
	private String pmInsSchedId 	= "";
	/** 생성날짜 */
	private String createDate		= "";
	/** 생성 스케쥴 ID */
	private String selectRows		= "";
	/** 작업분류 */
	private String workKind			= "";
	/** 설비ID */
	private String equipId			= "";
	/** 작업분류배열 */
	private String workKindArr		= "";
	
	public String getWorkKindArr() {
		return workKindArr;
	}
	public void setWorkKindArr(String workKindArr) {
		this.workKindArr = workKindArr;
	}
	public String getEquipId() {
		return equipId;
	}
	public void setEquipId(String equipId) {
		this.equipId = equipId;
	}
	public String getWorkKind() {
		return workKind;
	}
	public void setWorkKind(String workKind) {
		this.workKind = workKind;
	}
	public String getSelectRows() {
		return selectRows;
	}
	public void setSelectRows(String selectRows) {
		this.selectRows = selectRows;
	}
	public String getCreateDate() {
		return createDate;
	}
	public void setCreateDate(String createDate) {
		this.createDate = CommonUtil.convertDate(createDate);
	}
	public String getPmInsSchedId() {
		return pmInsSchedId;
	}
	public void setPmInsSchedId(String pmInsSchedId) {
		this.pmInsSchedId = pmInsSchedId;
	}
}
