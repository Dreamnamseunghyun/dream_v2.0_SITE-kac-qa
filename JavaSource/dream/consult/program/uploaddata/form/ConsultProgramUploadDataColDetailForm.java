package dream.consult.program.uploaddata.form;

import common.struts.BaseForm;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataColDetailDTO;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataColListDTO;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataCommonDTO;

/**
 * 컬럼 - Detail Form
 * @author youngjoo38
 * @version $Id$
 * @since 1.0
 * @struts.form name="consultProgramUploadDataColDetailForm"
 */
public class ConsultProgramUploadDataColDetailForm extends BaseForm
{
	private ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO = new ConsultProgramUploadDataCommonDTO();
	private ConsultProgramUploadDataColListDTO consultProgramUploadDataColListDTO = new ConsultProgramUploadDataColListDTO();
	private ConsultProgramUploadDataColDetailDTO consultProgramUploadDataColDetailDTO = new ConsultProgramUploadDataColDetailDTO();
	
	public ConsultProgramUploadDataCommonDTO getConsultProgramUploadDataCommonDTO() {
		return consultProgramUploadDataCommonDTO;
	}
	public void setConsultProgramUploadDataCommonDTO(ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO) {
		this.consultProgramUploadDataCommonDTO = consultProgramUploadDataCommonDTO;
	}
	public ConsultProgramUploadDataColListDTO getConsultProgramUploadDataColListDTO() {
		return consultProgramUploadDataColListDTO;
	}
	public void setConsultProgramUploadDataColListDTO(ConsultProgramUploadDataColListDTO consultProgramUploadDataColListDTO) {
		this.consultProgramUploadDataColListDTO = consultProgramUploadDataColListDTO;
	}
	public ConsultProgramUploadDataColDetailDTO getConsultProgramUploadDataColDetailDTO() {
		return consultProgramUploadDataColDetailDTO;
	}
	public void setConsultProgramUploadDataColDetailDTO(ConsultProgramUploadDataColDetailDTO consultProgramUploadDataColDetailDTO) {
		this.consultProgramUploadDataColDetailDTO = consultProgramUploadDataColDetailDTO;
	}
}
