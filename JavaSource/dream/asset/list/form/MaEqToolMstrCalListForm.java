package dream.asset.list.form;

import common.struts.BaseForm;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqToolMstrCalListDTO;

/**
 * 검교정 이력등록 목록
 * @author  euna0207
 * @version $Id: MaEqToolMstrCalListForm.java,v 1.0 2015/12/01 09:13:09 euna0207 Exp $
 * @since   1.0
 *
 * @struts.form name="maEqToolMstrCalListForm"
 */
public class MaEqToolMstrCalListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private MaEqMstrCommonDTO maEqMstrCommonDTO = new MaEqMstrCommonDTO();
    /**  설비제원(스펙) 목록  */
    private MaEqToolMstrCalListDTO maEqToolMstrCalListDTO = new MaEqToolMstrCalListDTO();

	public MaEqMstrCommonDTO getMaEqMstrCommonDTO() {
		return maEqMstrCommonDTO;
	}

	public void setMaEqMstrCommonDTO(MaEqMstrCommonDTO maEqMstrCommonDTO) {
		this.maEqMstrCommonDTO = maEqMstrCommonDTO;
	}

	public MaEqToolMstrCalListDTO getMaEqToolMstrCalListDTO() {
		return maEqToolMstrCalListDTO;
	}

	public void setMaEqToolMstrCalListDTO(MaEqToolMstrCalListDTO maEqToolMstrCalListDTO) {
		this.maEqToolMstrCalListDTO = maEqToolMstrCalListDTO;
	}
}
