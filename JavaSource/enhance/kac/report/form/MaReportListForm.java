package enhance.kac.report.form;

import common.struts.BaseForm;
import enhance.kac.report.dto.MaReportListDTO;

/**
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @struts.form name="maReportListForm"
 */
public class MaReportListForm extends BaseForm
{    
    private MaReportListDTO maReportListDTO=new MaReportListDTO();

    public MaReportListDTO getMaReportListDTO()
    {
        return maReportListDTO;
    }

    public void setMaReportListDTO(MaReportListDTO maReportListDTO)
    {
        this.maReportListDTO = maReportListDTO;
    }
}
