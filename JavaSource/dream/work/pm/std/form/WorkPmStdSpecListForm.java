package dream.work.pm.std.form;

import common.struts.BaseForm;
import dream.work.pm.std.dto.MaStdPointCommonDTO;
import dream.work.pm.std.dto.WorkPmStdSpecListDTO;

/**
 * 설비제원(스펙) 목록
 * @author  kim21017
 * @version $Id: MaEqMstrSpecListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="workPmStdSpecListForm"
 */
public class WorkPmStdSpecListForm extends BaseForm
{    
    //===============================================================
	/** 표준항목 공통 */
    private MaStdPointCommonDTO maStdPointCommonDTO = new MaStdPointCommonDTO();
    /**  설비제원(스펙) 목록  */
    private WorkPmStdSpecListDTO workPmStdSpecListDTO = new WorkPmStdSpecListDTO();
    
	public MaStdPointCommonDTO getMaStdPointCommonDTO() {
		return maStdPointCommonDTO;
	}
	public void setMaStdPointCommonDTO(MaStdPointCommonDTO maStdPointCommonDTO) {
		this.maStdPointCommonDTO = maStdPointCommonDTO;
	}
	public WorkPmStdSpecListDTO getWorkPmStdSpecListDTO() {
		return workPmStdSpecListDTO;
	}
	public void setWorkPmStdSpecListDTO(WorkPmStdSpecListDTO workPmStdSpecListDTO) {
		this.workPmStdSpecListDTO = workPmStdSpecListDTO;
	}

}
