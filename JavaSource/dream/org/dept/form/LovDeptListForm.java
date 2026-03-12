package dream.org.dept.form;

import common.struts.BaseForm;
import dream.comm.form.MaFinderAcForm;
import dream.org.dept.dto.LovDeptListDTO;

/**
 * 부서팝업 Form
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 *
 * @struts.form name="lovDeptListForm"
 */
public class LovDeptListForm extends MaFinderAcForm
{
    /** 부서팝업 DTO */
    private LovDeptListDTO lovDeptListDTO = new LovDeptListDTO();

	public LovDeptListDTO getLovDeptListDTO() 
	{
		return lovDeptListDTO;
	}

	public void setLovDeptListDTO(LovDeptListDTO lovDeptListDTO) 
	{
		this.lovDeptListDTO = lovDeptListDTO;
	}
}
