package intf.enhance.dymos.erp.mapt.maiss.form;

import common.struts.BaseForm;
import intf.enhance.dymos.erp.mapt.maiss.dto.MaIfPtIssCommonDTO;

/**
 * 목록 form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="maIfPtIssListForm"
 */
public class MaIfPtIssListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private MaIfPtIssCommonDTO maIfPtIssCommonDTO = new MaIfPtIssCommonDTO();

    public MaIfPtIssCommonDTO getMaIfPtIssCommonDTO()
    {
        return maIfPtIssCommonDTO;
    }

    public void setMaIfPtIssCommonDTO(MaIfPtIssCommonDTO maIfPtIssCommonDTO)
    {
        this.maIfPtIssCommonDTO = maIfPtIssCommonDTO;
    }
}
