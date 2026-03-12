package enhance.kac.edu.trplan.job.service.spring;

import common.bean.User;
import enhance.kac.edu.trplan.job.dao.EduTrplanJobDetailDAO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobDetailDTO;
import enhance.kac.edu.trplan.job.service.EduTrplanJobDetailService;

/**
 * 직무교육훈련 - 상세 serviceimpl 
 * @author  
 * @version $Id:  $
 * @since   1.0
 * @spring.bean id="eduTrplanJobDetailServiceTarget"
 * @spring.txbn id="eduTrplanJobDetailService"
 * @spring.property name="eduTrplanJobDetailDAO" ref="eduTrplanJobDetailDAO"
 */
public class EduTrplanJobDetailServiceImpl implements EduTrplanJobDetailService
{
    private EduTrplanJobDetailDAO eduTrplanJobDetailDAO = null;
    
    public EduTrplanJobDetailDAO getEduTrplanJobDetailDAO() 
    {
		return eduTrplanJobDetailDAO;
	}

	public void setEduTrplanJobDetailDAO(EduTrplanJobDetailDAO eduTrplanJobDetailDAO) 
	{
		this.eduTrplanJobDetailDAO = eduTrplanJobDetailDAO;
	}

	public EduTrplanJobDetailDTO findDetail(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, User user)throws Exception
    {
        return eduTrplanJobDetailDAO.findDetail(eduTrplanJobCommonDTO, user);
    }
    
	public int insertDetail(EduTrplanJobDetailDTO eduTrplanJobDetailDTO, User user) throws Exception
    {        
	    int resultVal = 0;
        resultVal += eduTrplanJobDetailDAO.insertDetail(eduTrplanJobDetailDTO, user);
        if(eduTrplanJobDetailDTO.getEduCertId() != null && !"".equals(eduTrplanJobDetailDTO.getEduCertId()))
        {
            resultVal += eduTrplanJobDetailDAO.insertCourseDetail(eduTrplanJobDetailDTO, user);
        }
        return resultVal;
    }
	
	public int updateDetail(EduTrplanJobDetailDTO eduTrplanJobDetailDTO, User user) throws Exception
    {        
        return eduTrplanJobDetailDAO.updateDetail(eduTrplanJobDetailDTO, user);
    }
	
	public int compDetail(EduTrplanJobDetailDTO eduTrplanJobDetailDTO, User user) throws Exception
	{        
	    return eduTrplanJobDetailDAO.compDetail(eduTrplanJobDetailDTO, user);
	}

	public int confirmDetail(EduTrplanJobDetailDTO eduTrplanJobDetailDTO, User user) throws Exception
	{        
	    return eduTrplanJobDetailDAO.confirmDetail(eduTrplanJobDetailDTO, user);
	}

	public int rejectDetail(EduTrplanJobDetailDTO eduTrplanJobDetailDTO, User user) throws Exception
	{        
	    return eduTrplanJobDetailDAO.rejectDetail(eduTrplanJobDetailDTO, user);
	}

	public int pracReqDetail(EduTrplanJobDetailDTO eduTrplanJobDetailDTO, User user) throws Exception
	{        
	    int returnVal = 0;
	    returnVal += eduTrplanJobDetailDAO.pracReqDetail(eduTrplanJobDetailDTO, user);
	    returnVal += eduTrplanJobDetailDAO.insertPracDetail(eduTrplanJobDetailDTO, user);
	    return returnVal;
	}
}
