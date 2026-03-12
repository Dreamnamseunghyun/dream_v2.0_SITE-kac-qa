package enhance.kac.edu.mng.cert.form;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.collections.ListUtils;

import common.struts.BaseForm;
import enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO;
import dream.org.emp.dto.MaEmpGridDTO;

/**
 * 자격증관리 - 목록 form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="eduMngCertListForm"
 */
public class EduMngCertListForm extends BaseForm
{    
    //===============================================================
    /** 사원 공통 */
    private EduMngCertCommonDTO eduMngCertCommonDTO = new EduMngCertCommonDTO();
    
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

    public EduMngCertCommonDTO getEduMngCertCommonDTO() 
	{
		return eduMngCertCommonDTO;
	}

	public void setEduMngCertCommonDTO(EduMngCertCommonDTO eduMngCertCommonDTO) 
	{
		this.eduMngCertCommonDTO = eduMngCertCommonDTO;
	}
}
