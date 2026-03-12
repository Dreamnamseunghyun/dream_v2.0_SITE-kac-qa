package dream.work.pm.std.form;

import common.struts.BaseForm;
import dream.work.pm.std.dto.MaStdPointCommonDTO;
import dream.work.pm.std.dto.MaStdWoTypeDetailDTO;
import dream.work.pm.std.dto.MaStdWoTypeListDTO;
import dream.work.pm.std.dto.MaStdWorkListDTO;

/**
 * 표준항목 리스트 - 목록 form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="maStdWorkListForm"
 */
public class MaStdWorkListForm extends BaseForm
{    
    //===============================================================
    /** 표준항목 공통 */
    private MaStdPointCommonDTO maStdPointCommonDTO = new MaStdPointCommonDTO();
    /** 표준항목 */
    private MaStdWoTypeListDTO maStdWoTypeListDTO=new MaStdWoTypeListDTO();
    /** ㅍ표준항목상세*/
    private MaStdWoTypeDetailDTO maStdWoTypeDetailDTO=new MaStdWoTypeDetailDTO();
    /** 표준항목 리스트 */
    private MaStdWorkListDTO maStdWorkListDTO = new MaStdWorkListDTO();
    
    public MaStdPointCommonDTO getMaStdPointCommonDTO() 
	{
		return maStdPointCommonDTO;
	}

	public void setMaStdPointCommonDTO(MaStdPointCommonDTO maStdPointCommonDTO) 
	{
		this.maStdPointCommonDTO = maStdPointCommonDTO;
	}

	public MaStdWorkListDTO getMaStdWorkListDTO() {
		return maStdWorkListDTO;
	}

	public void setMaStdWorkListDTO(MaStdWorkListDTO maStdWorkListDTO) {
		this.maStdWorkListDTO = maStdWorkListDTO;
	}

	public MaStdWoTypeListDTO getMaStdWoTypeListDTO() {
		return maStdWoTypeListDTO;
	}

	public void setMaStdWoTypeListDTO(MaStdWoTypeListDTO maStdWoTypeListDTO) {
		this.maStdWoTypeListDTO = maStdWoTypeListDTO;
	}

	public MaStdWoTypeDetailDTO getMaStdWoTypeDetailDTO() {
		return maStdWoTypeDetailDTO;
	}

	public void setMaStdWoTypeDetailDTO(MaStdWoTypeDetailDTO maStdWoTypeDetailDTO) {
		this.maStdWoTypeDetailDTO = maStdWoTypeDetailDTO;
	}
	
}
