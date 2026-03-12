package enhance.kac.work.report.field.form;

import common.struts.BaseForm;
import enhance.kac.work.report.field.dto.KacWorkReportFieldDTO;

/**
 * 근무보고(현장)
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 *
 * @struts.form name="kacWorkReportFieldForm"
 */
public class KacWorkReportFieldForm extends BaseForm
{    
    //===============================================================
	/** 근무보고(현장) */
    private KacWorkReportFieldDTO kacWorkReportFieldDTO = new KacWorkReportFieldDTO();

    public KacWorkReportFieldDTO getKacWorkReportFieldDTO()
    {
        return kacWorkReportFieldDTO;
    }

    public void setKacWorkReportFieldDTO(
            KacWorkReportFieldDTO kacWorkReportFieldDTO)
    {
        this.kacWorkReportFieldDTO = kacWorkReportFieldDTO;
    }
}
