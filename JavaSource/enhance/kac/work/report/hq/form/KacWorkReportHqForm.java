package enhance.kac.work.report.hq.form;

import common.struts.BaseForm;
import enhance.kac.work.report.hq.dto.KacWorkReportHqDTO;

/**
 * 근무보고(본사)
 * @author  js.lee
 * @version $Id$
 * @since   1.0
 *
 * @struts.form name="kacWorkReportHqForm"
 */
public class KacWorkReportHqForm extends BaseForm
{    
    //===============================================================
	/** 근무보고(본사) */
    private KacWorkReportHqDTO kacWorkReportHqDTO = new KacWorkReportHqDTO();

    public KacWorkReportHqDTO getKacWorkReportHqDTO()
    {
        return kacWorkReportHqDTO;
    }

    public void setKacWorkReportHqDTO(
            KacWorkReportHqDTO kacWorkReportHqDTO)
    {
        this.kacWorkReportHqDTO = kacWorkReportHqDTO;
    }
}
