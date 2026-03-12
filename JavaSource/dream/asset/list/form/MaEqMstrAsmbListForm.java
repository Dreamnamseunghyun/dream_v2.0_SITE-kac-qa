package dream.asset.list.form;

import common.struts.BaseForm;
import dream.asset.list.dto.MaEqMstrAsmbListDTO;
import dream.asset.list.dto.MaEqMstrCommonDTO;

/**
 * 설비부위 목록
 * @author  kim21017
 * @version $Id: MaEqMstrAsmbListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maEqMstrAsmbListForm"
 */
public class MaEqMstrAsmbListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private MaEqMstrCommonDTO maEqMstrCommonDTO = new MaEqMstrCommonDTO();
    /**  설비부위 목록  */
    private MaEqMstrAsmbListDTO maEqMstrAsmbListDTO = new MaEqMstrAsmbListDTO();
	

	public MaEqMstrCommonDTO getMaEqMstrCommonDTO() {
		return maEqMstrCommonDTO;
	}

	public void setMaEqMstrCommonDTO(MaEqMstrCommonDTO maEqMstrCommonDTO) {
		this.maEqMstrCommonDTO = maEqMstrCommonDTO;
	}

	public MaEqMstrAsmbListDTO getMaEqMstrAsmbListDTO() {
		return maEqMstrAsmbListDTO;
	}

	public void setMaEqMstrAsmbListDTO(MaEqMstrAsmbListDTO maEqMstrAsmbListDTO) {
		this.maEqMstrAsmbListDTO = maEqMstrAsmbListDTO;
	}
}
