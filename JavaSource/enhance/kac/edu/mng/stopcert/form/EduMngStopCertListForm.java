package enhance.kac.edu.mng.stopcert.form;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.collections.ListUtils;

import common.struts.BaseForm;
import enhance.kac.edu.mng.stopcert.dto.EduMngStopCertCommonDTO;
import dream.org.emp.dto.MaEmpGridDTO;

/**
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="eduMngStopCertListForm"
 */
public class EduMngStopCertListForm extends BaseForm
{    
    //===============================================================
    /** 사원 공통 */
    private EduMngStopCertCommonDTO eduMngStopCertCommonDTO = new EduMngStopCertCommonDTO();
    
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

    public EduMngStopCertCommonDTO getEduMngStopCertCommonDTO() 
	{
		return eduMngStopCertCommonDTO;
	}

	public void setEduMngStopCertCommonDTO(EduMngStopCertCommonDTO eduMngStopCertCommonDTO) 
	{
		this.eduMngStopCertCommonDTO = eduMngStopCertCommonDTO;
	}
}
