package dream.work.pm.std.form;

import common.struts.BaseForm;
import dream.work.pm.std.dto.MaStWrkInsPrcListDTO;
import dream.work.pm.std.dto.MaStdPointCommonDTO;
import dream.work.pm.std.dto.MaStdPointDetailDTO;
import dream.work.pm.std.dto.MaStdPointListDTO;

/**
 * 표준항목 리스트 - 목록 form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="maStWrkInsPrcListForm"
 */
public class MaStWrkInsPrcListForm extends BaseForm
{    
    //===============================================================
    /** 표준항목 공통 */
    private MaStdPointCommonDTO maStdPointCommonDTO = new MaStdPointCommonDTO();
    /** 표준항목 */
    private MaStdPointListDTO maStdPointListDTO=new MaStdPointListDTO();
    /** 표준항목 점검절차*/
    private MaStdPointDetailDTO maStdPointDetailDTO=new MaStdPointDetailDTO();
    /** 표준항목  점검절차 리스트 */
    private MaStWrkInsPrcListDTO maStWrkInsPrcListDTO = new MaStWrkInsPrcListDTO();
	public MaStdPointCommonDTO getMaStdPointCommonDTO() {
		return maStdPointCommonDTO;
	}
	public void setMaStdPointCommonDTO(MaStdPointCommonDTO maStdPointCommonDTO) {
		this.maStdPointCommonDTO = maStdPointCommonDTO;
	}
	public MaStdPointListDTO getMaStdPointListDTO() {
		return maStdPointListDTO;
	}
	public void setMaStdPointListDTO(MaStdPointListDTO maStdPointListDTO) {
		this.maStdPointListDTO = maStdPointListDTO;
	}
	public MaStdPointDetailDTO getMaStdPointDetailDTO() {
		return maStdPointDetailDTO;
	}
	public void setMaStdPointDetailDTO(MaStdPointDetailDTO maStdPointDetailDTO) {
		this.maStdPointDetailDTO = maStdPointDetailDTO;
	}
	public MaStWrkInsPrcListDTO getMaStWrkInsPrcListDTO() {
		return maStWrkInsPrcListDTO;
	}
	public void setMaStWrkInsPrcListDTO(MaStWrkInsPrcListDTO maStWrkInsPrcListDTO) {
		this.maStWrkInsPrcListDTO = maStWrkInsPrcListDTO;
	}
    
}
