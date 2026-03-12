package dream.consult.program.help.form;

import common.struts.BaseForm;
import dream.consult.program.help.dto.MaHelpCommonDTO;
import dream.consult.program.help.dto.MaHelpDetailDTO;

/**
 * 상세 Form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="maHelpDetailForm"
 */
public class MaHelpDetailForm extends BaseForm
{
    //========================================================================
    /** 공통 */ 
    private MaHelpCommonDTO maHelpCommonDTO = new MaHelpCommonDTO();
    //========================================================================
    /** 상세 */
    private MaHelpDetailDTO maHelpDetailDTO = new MaHelpDetailDTO();

	public MaHelpCommonDTO getMaHelpCommonDTO() 
	{
		return maHelpCommonDTO;
	}

	public void setMaHelpCommonDTO(MaHelpCommonDTO maHelpCommonDTO) 
	{
		this.maHelpCommonDTO = maHelpCommonDTO;
	}

	public MaHelpDetailDTO getMaHelpDetailDTO() 
	{
		return maHelpDetailDTO;
	}

	public void setMaHelpDetailDTO(MaHelpDetailDTO maHelpDetailDTO) 
	{
		this.maHelpDetailDTO = maHelpDetailDTO;
	}

}
