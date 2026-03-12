package dream.asset.list.form;

import common.struts.BaseForm;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqToolMstrWoDetailDTO;
import dream.asset.list.dto.MaEqToolMstrWoListDTO;

/**
 * 측정기기이력
 * @author  euna0207
 * @version $Id: MaEqToolMstrWoDetailForm.java,v 1.0 2015/12/04 09:09:54 euna0207 Exp $
 * @since   1.0
 *
 * @struts.form name="maEqToolMstrWoDetailForm"
 */
public class MaEqToolMstrWoDetailForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private MaEqMstrCommonDTO maEqMstrCommonDTO = new MaEqMstrCommonDTO();
	/** 설비제원(스펙) 목록 DTO  */
    private MaEqToolMstrWoListDTO maEqToolMstrWoListDTO = new MaEqToolMstrWoListDTO();
	/** 설비제원(스펙) 상세 DTO  */
    private MaEqToolMstrWoDetailDTO maEqToolMstrWoDetailDTO = new MaEqToolMstrWoDetailDTO();
    
	public MaEqToolMstrWoListDTO getMaEqToolMstrWoListDTO() {
		return maEqToolMstrWoListDTO;
	}
	public void setMaEqToolMstrWoListDTO(MaEqToolMstrWoListDTO maEqToolMstrWoListDTO) {
		this.maEqToolMstrWoListDTO = maEqToolMstrWoListDTO;
	}
	public MaEqToolMstrWoDetailDTO getMaEqToolMstrWoDetailDTO() {
		return maEqToolMstrWoDetailDTO;
	}
	public void setMaEqToolMstrWoDetailDTO(MaEqToolMstrWoDetailDTO maEqToolMstrWoDetailDTO) {
		this.maEqToolMstrWoDetailDTO = maEqToolMstrWoDetailDTO;
	}
	public MaEqMstrCommonDTO getMaEqMstrCommonDTO() {
		return maEqMstrCommonDTO;
	}
	public void setMaEqMstrCommonDTO(MaEqMstrCommonDTO maEqMstrCommonDTO) {
		this.maEqMstrCommonDTO = maEqMstrCommonDTO;
	}
}
