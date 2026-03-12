package dream.consult.program.uploaddata.form;

import common.struts.BaseForm;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataCommonDTO;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataDetailDTO;

/**
 * 업로드데이타- 상세 Form
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 *
 * @struts.form name="consultProgramUploadDataDetailForm"
 */
public class ConsultProgramUploadDataDetailForm extends BaseForm
{
    //========================================================================
    /** 화면 공통 */ 
    private ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO = new ConsultProgramUploadDataCommonDTO();
    //========================================================================
    /** 화면 상세 */
    private ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO = new ConsultProgramUploadDataDetailDTO();

    public ConsultProgramUploadDataCommonDTO getConsultProgramUploadDataCommonDTO() {
		return consultProgramUploadDataCommonDTO;
	}

    public void setConsultProgramUploadDataCommonDTO(ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO) {
		this.consultProgramUploadDataCommonDTO = consultProgramUploadDataCommonDTO;
	}

	public ConsultProgramUploadDataDetailDTO getConsultProgramUploadDataDetailDTO() {
		return consultProgramUploadDataDetailDTO;
	}

	public void setConsultProgramUploadDataDetailDTO(ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO) {
		this.consultProgramUploadDataDetailDTO = consultProgramUploadDataDetailDTO;
	}
}
