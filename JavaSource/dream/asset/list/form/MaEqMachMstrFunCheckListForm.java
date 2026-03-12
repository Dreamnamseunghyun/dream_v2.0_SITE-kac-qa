package dream.asset.list.form;

import common.struts.BaseForm;
import dream.asset.list.dto.MaEqMachMstrFunCheckListDTO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqMstrDetailDTO;

/**
 * 성능확인점검 목록
 * @author  euna0207
 * @version $Id: MaEqMachMstrFunCheckListForm.java,v 1.0 2015/12/01 09:13:09 euna0207 Exp $
 * @since   1.0
 *
 * @struts.form name="maEqMachMstrFunCheckListForm"
 */
public class MaEqMachMstrFunCheckListForm extends BaseForm
{    
    //===============================================================
    private MaEqMstrCommonDTO maEqMstrCommonDTO = new MaEqMstrCommonDTO();
    private MaEqMstrDetailDTO maEqMstrDetailDTO = new MaEqMstrDetailDTO();
    private MaEqMachMstrFunCheckListDTO maEqMachMstrFunCheckListDTO = new MaEqMachMstrFunCheckListDTO();
	
    
	public MaEqMstrDetailDTO getMaEqMstrDetailDTO() {
		return maEqMstrDetailDTO;
	}

	public void setMaEqMstrDetailDTO(MaEqMstrDetailDTO maEqMstrDetailDTO) {
		this.maEqMstrDetailDTO = maEqMstrDetailDTO;
	}

	public MaEqMstrCommonDTO getMaEqMstrCommonDTO() {
		return maEqMstrCommonDTO;
	}

	public void setMaEqMstrCommonDTO(MaEqMstrCommonDTO maEqMstrCommonDTO) {
		this.maEqMstrCommonDTO = maEqMstrCommonDTO;
	}

	public MaEqMachMstrFunCheckListDTO getMaEqMachMstrFunCheckListDTO() {
		return maEqMachMstrFunCheckListDTO;
	}

	public void setMaEqMachMstrFunCheckListDTO(MaEqMachMstrFunCheckListDTO maEqMachMstrFunCheckListDTO) {
		this.maEqMachMstrFunCheckListDTO = maEqMachMstrFunCheckListDTO;
	}
}
