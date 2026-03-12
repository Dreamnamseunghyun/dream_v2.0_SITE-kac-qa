package dream.consult.program.uploaddata.form;

import common.struts.BaseForm;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataCommonDTO;

/**
 * 업로드데이타 - 목록 form
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 *
 * @struts.form name="consultProgramUploadDataListForm"
 */
public class ConsultProgramUploadDataListForm extends BaseForm
{    
    //===============================================================
    /** 화면 공통 */
    private ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO = new ConsultProgramUploadDataCommonDTO();
    
	public ConsultProgramUploadDataCommonDTO getConsultProgramUploadDataCommonDTO() {
		return consultProgramUploadDataCommonDTO;
	}

	public void setConsultProgramUploadDataCommonDTO(ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO) {
		this.consultProgramUploadDataCommonDTO = consultProgramUploadDataCommonDTO;
	}
}
