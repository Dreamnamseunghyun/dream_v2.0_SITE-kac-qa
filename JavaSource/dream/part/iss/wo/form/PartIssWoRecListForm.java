package dream.part.iss.wo.form;

import common.struts.BaseForm;
import dream.part.iss.wo.dto.MaPtIssCommonDTO;
import dream.part.iss.wo.dto.MaPtIssDetailDTO;
import dream.part.iss.wo.dto.PartIssWoRecListDTO;

/**
 * 자재출고확정 - 목록 form
 * @author  ssong
 * @version $Id: partIssWoRecListForm.java,v 1.0 2015/12/01 09:13:09 ssong Exp $
 * @since   1.0
 *
 * @struts.form name="partIssWoRecListForm"
 */
public class PartIssWoRecListForm extends BaseForm
{    

	private PartIssWoRecListDTO partIssWoRecListDTO = new PartIssWoRecListDTO();

    /** 자재출고확정 공통 */
    private MaPtIssCommonDTO maPtIssCommonDTO =new MaPtIssCommonDTO();
    
    
    
    public MaPtIssCommonDTO getMaPtIssCommonDTO()
    {
        return maPtIssCommonDTO;
    }

    public void setMaPtIssCommonDTO(MaPtIssCommonDTO maPtIssCommonDTO)
    {
        this.maPtIssCommonDTO = maPtIssCommonDTO;
    }


    public PartIssWoRecListDTO getPartIssWoRecListDTO()
    {
        return partIssWoRecListDTO;
    }

    public void setPartIssWoRecListDTO(PartIssWoRecListDTO partIssWoRecListDTO)
    {
        this.partIssWoRecListDTO = partIssWoRecListDTO;
    }
    
	
}
