package dream.asset.list.form;

import common.struts.BaseForm;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqToolMstrCalDetailDTO;
import dream.asset.list.dto.MaEqToolMstrCalListDTO;

/**
 * 검교정 이력등록
 * @author  euna0207
 * @version $Id: MaEqToolMstrCalDetailForm.java,v 1.0 2015/12/04 09:09:54 euna0207 Exp $
 * @since   1.0
 *
 * @struts.form name="maEqToolMstrCalDetailForm"
 */
public class MaEqToolMstrCalDetailForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private MaEqMstrCommonDTO maEqMstrCommonDTO = new MaEqMstrCommonDTO();
	/** 설비제원(스펙) 목록 DTO  */
    private MaEqToolMstrCalListDTO maEqToolMstrCalListDTO = new MaEqToolMstrCalListDTO();
	/** 설비제원(스펙) 상세 DTO  */
    private MaEqToolMstrCalDetailDTO maEqToolMstrCalDetailDTO = new MaEqToolMstrCalDetailDTO();
    
	public MaEqToolMstrCalListDTO getMaEqToolMstrCalListDTO() {
		return maEqToolMstrCalListDTO;
	}
	public void setMaEqToolMstrCalListDTO(MaEqToolMstrCalListDTO maEqToolMstrCalListDTO) {
		this.maEqToolMstrCalListDTO = maEqToolMstrCalListDTO;
	}
	public MaEqToolMstrCalDetailDTO getMaEqToolMstrCalDetailDTO() {
		return maEqToolMstrCalDetailDTO;
	}
	public void setMaEqToolMstrCalDetailDTO(MaEqToolMstrCalDetailDTO maEqToolMstrCalDetailDTO) {
		this.maEqToolMstrCalDetailDTO = maEqToolMstrCalDetailDTO;
	}
	public MaEqMstrCommonDTO getMaEqMstrCommonDTO() {
		return maEqMstrCommonDTO;
	}
	public void setMaEqMstrCommonDTO(MaEqMstrCommonDTO maEqMstrCommonDTO) {
		this.maEqMstrCommonDTO = maEqMstrCommonDTO;
	}
}
