package enhance.dymos.makpi.mamonitoring.form;

import common.struts.BaseForm;
import enhance.dymos.makpi.mamonitoring.dto.MaMonitoringCommonDTO;

/**
 * 체코 레포트 form
 * @author  kim21017
 * @version $Id: MaMonitoringForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maMonitoringForm"
 */
public class MaMonitoringForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private MaMonitoringCommonDTO maMonitoringCommonDTO = new MaMonitoringCommonDTO();

	public MaMonitoringCommonDTO getMaMonitoringCommonDTO() {
		return maMonitoringCommonDTO;
	}

	public void setMaMonitoringCommonDTO(MaMonitoringCommonDTO maMonitoringCommonDTO) {
		this.maMonitoringCommonDTO = maMonitoringCommonDTO;
	}
    
}
