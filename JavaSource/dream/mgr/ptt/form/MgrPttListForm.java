package dream.mgr.ptt.form;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.collections.ListUtils;

import common.struts.BaseForm;
import dream.mgr.ptt.dto.MgrPttCommonDTO;
import dream.org.emp.dto.MaEmpGridDTO;

/**
 * 파티션관리 - 목록 form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="mgrPttListForm"
 */
public class MgrPttListForm extends BaseForm
{    
    //===============================================================
    /** 사원 공통 */
    private MgrPttCommonDTO mgrPttCommonDTO = new MgrPttCommonDTO();
    
    /** 그리드 DTO */
    private List maEmpGridDTOList =  ListUtils.lazyList(new ArrayList(), getDtoFactory(MaEmpGridDTO.class));

	public List getMaEmpGridDTOList()
    {
        return maEmpGridDTOList;
    }

    public void setMaEmpGridDTOList(List maEmpGridDTOList)
    {
        this.maEmpGridDTOList = maEmpGridDTOList;
    }

    public MgrPttCommonDTO getMgrPttCommonDTO() 
	{
		return mgrPttCommonDTO;
	}

	public void setMgrPttCommonDTO(MgrPttCommonDTO mgrPttCommonDTO) 
	{
		this.mgrPttCommonDTO = mgrPttCommonDTO;
	}
}
