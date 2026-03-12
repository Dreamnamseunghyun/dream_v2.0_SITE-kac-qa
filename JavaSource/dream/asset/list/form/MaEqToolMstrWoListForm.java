package dream.asset.list.form;

import common.struts.BaseForm;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqToolMstrWoListDTO;

/**
 * 측정기기이력 목록
 * @author  euna0207
 * @version $Id: MaEqToolMstrWoListForm.java,v 1.0 2015/12/01 09:13:09 euna0207 Exp $
 * @since   1.0
 *
 * @struts.form name="maEqToolMstrWoListForm"
 */
public class MaEqToolMstrWoListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private MaEqMstrCommonDTO maEqMstrCommonDTO = new MaEqMstrCommonDTO();
    /**  설비제원(스펙) 목록  */
    private MaEqToolMstrWoListDTO maEqToolMstrWoListDTO = new MaEqToolMstrWoListDTO();

	public MaEqMstrCommonDTO getMaEqMstrCommonDTO() {
		return maEqMstrCommonDTO;
	}

	public void setMaEqMstrCommonDTO(MaEqMstrCommonDTO maEqMstrCommonDTO) {
		this.maEqMstrCommonDTO = maEqMstrCommonDTO;
	}

	public MaEqToolMstrWoListDTO getMaEqToolMstrWoListDTO() {
		return maEqToolMstrWoListDTO;
	}

	public void setMaEqToolMstrWoListDTO(MaEqToolMstrWoListDTO maEqToolMstrWoListDTO) {
		this.maEqToolMstrWoListDTO = maEqToolMstrWoListDTO;
	}
}
