package dream.part.rpt.mawopthist.form;

import common.struts.BaseForm;
import dream.part.rpt.mawopthist.dto.MaWoPtHistCommonDTO;
import dream.part.rpt.mawopthist.dto.MaWoPtHistDetailDTO;

/**
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="maWoPtHistDetailForm"
 */
public class MaWoPtHistDetailForm extends BaseForm
{    
    //===============================================================
    /** 부품사용이력 공통 */
    private MaWoPtHistCommonDTO maWoPtHistCommonDTO = new MaWoPtHistCommonDTO();
    private MaWoPtHistDetailDTO maWoPtHistDetailDTO = new MaWoPtHistDetailDTO();

	public MaWoPtHistCommonDTO getMaWoPtHistCommonDTO() 
	{
		return maWoPtHistCommonDTO;
	}

	public void setMaWoPtHistCommonDTO(MaWoPtHistCommonDTO maWoPtHistCommonDTO) 
	{
		this.maWoPtHistCommonDTO = maWoPtHistCommonDTO;
	}

    public MaWoPtHistDetailDTO getMaWoPtHistDetailDTO()
    {
        return maWoPtHistDetailDTO;
    }

    public void setMaWoPtHistDetailDTO(MaWoPtHistDetailDTO maWoPtHistDetailDTO)
    {
        this.maWoPtHistDetailDTO = maWoPtHistDetailDTO;
    }
}
