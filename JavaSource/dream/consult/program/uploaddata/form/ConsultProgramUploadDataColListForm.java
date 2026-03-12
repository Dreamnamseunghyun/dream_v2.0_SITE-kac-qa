package dream.consult.program.uploaddata.form;

import common.struts.BaseForm;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataColListDTO;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataCommonDTO;

/**
 * 컬럼 - List Form
 * @author youngjoo38
 * @version $Id$
 * @since 1.0
 * @struts.form name="consultProgramUploadDataColListForm"
 * */
public class ConsultProgramUploadDataColListForm extends BaseForm {
    
    private ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO = new ConsultProgramUploadDataCommonDTO();
    private ConsultProgramUploadDataColListDTO consultProgramUploadDataColListDTO = new ConsultProgramUploadDataColListDTO();

    
    public ConsultProgramUploadDataCommonDTO getConsultProgramUploadDataCommonDTO()
    {
        return consultProgramUploadDataCommonDTO;
    }

    public void setConsultProgramUploadDataCommonDTO(ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO)
    {
        this.consultProgramUploadDataCommonDTO = consultProgramUploadDataCommonDTO;
    }

    public ConsultProgramUploadDataColListDTO getConsultProgramUploadDataColListDTO() {
        return consultProgramUploadDataColListDTO;
    }

    public void setConsultProgramUploadDataColListDTO(ConsultProgramUploadDataColListDTO consultProgramUploadDataColListDTO) {
        this.consultProgramUploadDataColListDTO = consultProgramUploadDataColListDTO;
    }
}