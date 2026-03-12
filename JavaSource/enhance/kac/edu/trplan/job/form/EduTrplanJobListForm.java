package enhance.kac.edu.trplan.job.form;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.collections.ListUtils;

import common.struts.BaseForm;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;
import dream.org.emp.dto.MaEmpGridDTO;

/**
 * 직무교육훈련 - 목록 form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="eduTrplanJobListForm"
 */
public class EduTrplanJobListForm extends BaseForm
{    
    //===============================================================
    /** 사원 공통 */
    private EduTrplanJobCommonDTO eduTrplanJobCommonDTO = new EduTrplanJobCommonDTO();
    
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

    public EduTrplanJobCommonDTO getEduTrplanJobCommonDTO() 
	{
		return eduTrplanJobCommonDTO;
	}

	public void setEduTrplanJobCommonDTO(EduTrplanJobCommonDTO eduTrplanJobCommonDTO) 
	{
		this.eduTrplanJobCommonDTO = eduTrplanJobCommonDTO;
	}
}
