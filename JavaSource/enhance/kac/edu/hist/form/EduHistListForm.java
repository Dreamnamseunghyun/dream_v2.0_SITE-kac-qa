package enhance.kac.edu.hist.form;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.collections.ListUtils;

import common.struts.BaseForm;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import dream.org.emp.dto.MaEmpGridDTO;

/**
 * 교육훈련기록 - 목록 form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="eduHistListForm"
 */
public class EduHistListForm extends BaseForm
{    
    //===============================================================
    /** 사원 공통 */
    private EduHistCommonDTO eduHistCommonDTO = new EduHistCommonDTO();
    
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

    public EduHistCommonDTO getEduHistCommonDTO() 
	{
		return eduHistCommonDTO;
	}

	public void setEduHistCommonDTO(EduHistCommonDTO eduHistCommonDTO) 
	{
		this.eduHistCommonDTO = eduHistCommonDTO;
	}
}
