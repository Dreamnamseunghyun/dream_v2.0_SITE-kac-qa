package dream.work.pm.std.dto;

import common.bean.BaseDTO;

/**
 * 표준 제원 팝업 DTO
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 */
public class LovStdSpecListDTO extends BaseDTO
{
    /** 표준제원 ID */
    private String stdeqspecId       = "";
    /** 설비종류  */
    private String eqctgId       = "";
    
	public String getStdeqspecId() {
		return stdeqspecId;
	}
	public void setStdeqspecId(String stdeqspecId) {
		this.stdeqspecId = stdeqspecId;
	}
	public String getEqctgId() {
		return eqctgId;
	}
	public void setEqctgId(String eqctgId) {
		this.eqctgId = eqctgId;
	}
}
