package enhance.dymos.maeq.mamstr.form;

import common.struts.BaseForm;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.dymos.maeq.mamstr.dto.MaEqMstrItemsListDTO;

/**
 * 설비(악세사리) 목록
 * @author  kim21017
 * @version $Id: MaEqMstrItemsListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maEqMstrItemsListForm"
 */
public class MaEqMstrItemsListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private MaEqMstrCommonDTO maEqMstrCommonDTO = new MaEqMstrCommonDTO();
    /**  설비(악세사리) 목록  */
    private MaEqMstrItemsListDTO maEqMstrItemsListDTO = new MaEqMstrItemsListDTO();
	

	public MaEqMstrCommonDTO getMaEqMstrCommonDTO() {
		return maEqMstrCommonDTO;
	}

	public void setMaEqMstrCommonDTO(MaEqMstrCommonDTO maEqMstrCommonDTO) {
		this.maEqMstrCommonDTO = maEqMstrCommonDTO;
	}

	public MaEqMstrItemsListDTO getMaEqMstrItemsListDTO() {
		return maEqMstrItemsListDTO;
	}

	public void setMaEqMstrItemsListDTO(MaEqMstrItemsListDTO maEqMstrItemsListDTO) {
		this.maEqMstrItemsListDTO = maEqMstrItemsListDTO;
	}
}
