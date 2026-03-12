package dream.work.pm.std.form;

import common.struts.BaseForm;
import dream.work.pm.std.dto.MaStdPointCommonDTO;
import dream.work.pm.std.dto.WorkPmStdSpecDetailDTO;
import dream.work.pm.std.dto.WorkPmStdSpecListDTO;

/**
 * 설비제원(스펙)
 * @author  kim2107
 * @version $Id: WorkPmStdSpecDetailForm.java,v 1.0 2015/12/04 09:09:54 kim2107 Exp $
 * @since   1.0
 *
 * @struts.form name="workPmStdSpecDetailForm"
 */
public class WorkPmStdSpecDetailForm extends BaseForm
{    
    //===============================================================
	/** 표준항목 공통 */
    private MaStdPointCommonDTO maStdPointCommonDTO = new MaStdPointCommonDTO();
    /**  설비제원(스펙) 목록  */
    private WorkPmStdSpecListDTO workPmStdSpecListDTO = new WorkPmStdSpecListDTO();
	/** 설비제원(스펙) 상세 DTO  */
    private WorkPmStdSpecDetailDTO workPmStdSpecDetailDTO = new WorkPmStdSpecDetailDTO();
    
	public WorkPmStdSpecListDTO getWorkPmStdSpecListDTO() {
		return workPmStdSpecListDTO;
	}
	public void setWorkPmStdSpecListDTO(WorkPmStdSpecListDTO workPmStdSpecListDTO) {
		this.workPmStdSpecListDTO = workPmStdSpecListDTO;
	}
	public WorkPmStdSpecDetailDTO getWorkPmStdSpecDetailDTO() {
		return workPmStdSpecDetailDTO;
	}
	public void setWorkPmStdSpecDetailDTO(WorkPmStdSpecDetailDTO workPmStdSpecDetailDTO) {
		this.workPmStdSpecDetailDTO = workPmStdSpecDetailDTO;
	}
	public MaStdPointCommonDTO getMaStdPointCommonDTO() {
		return maStdPointCommonDTO;
	}
	public void setMaStdPointCommonDTO(MaStdPointCommonDTO maStdPointCommonDTO) {
		this.maStdPointCommonDTO = maStdPointCommonDTO;
	}
	
}
