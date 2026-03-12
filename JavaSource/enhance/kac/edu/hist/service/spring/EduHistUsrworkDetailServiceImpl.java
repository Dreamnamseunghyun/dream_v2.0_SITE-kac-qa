package enhance.kac.edu.hist.service.spring;

import common.bean.User;

import enhance.kac.edu.hist.dao.EduHistUsrworkDetailDAO;
import enhance.kac.edu.hist.dto.EduHistUsrworkDetailDTO;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import enhance.kac.edu.hist.service.EduHistUsrworkDetailService;

/**
 * 교육훈련기록 업무이력
 * @author kim21017
 * @version $Id: EduHistUsrworkDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="eduHistUsrworkDetailServiceTarget"
 * @spring.txbn id="eduHistUsrworkDetailService"
 * @spring.property name="eduHistUsrworkDetailDAO" ref="eduHistUsrworkDetailDAO"
 */
public class EduHistUsrworkDetailServiceImpl implements EduHistUsrworkDetailService
{
    private EduHistUsrworkDetailDAO eduHistUsrworkDetailDAO = null;
    
    public EduHistUsrworkDetailDAO getEduHistUsrworkDetailDAO() {
		return eduHistUsrworkDetailDAO;
	}

	public void setEduHistUsrworkDetailDAO(EduHistUsrworkDetailDAO eduHistUsrworkDetailDAO) {
		this.eduHistUsrworkDetailDAO = eduHistUsrworkDetailDAO;
	}

	public EduHistUsrworkDetailDTO findDetail(String eduUsrworkId, User user)throws Exception
    {
        return eduHistUsrworkDetailDAO.findDetail(eduUsrworkId, user);
    }
    
	public int updateDetail(EduHistUsrworkDetailDTO eduHistUsrworkDetailDTO, EduHistCommonDTO eduHistCommonDTO) throws Exception
    {        
        return eduHistUsrworkDetailDAO.updateDetail(eduHistUsrworkDetailDTO, eduHistCommonDTO);
    }
	public int insertDetail(EduHistUsrworkDetailDTO eduHistUsrworkDetailDTO, EduHistCommonDTO eduHistCommonDTO) throws Exception
    {   
		int rtnValue = 0;
		rtnValue += eduHistUsrworkDetailDAO.insertDetail(eduHistUsrworkDetailDTO, eduHistCommonDTO);
		
		rtnValue += eduHistUsrworkDetailDAO.insertUsrplan(eduHistUsrworkDetailDTO, eduHistCommonDTO);
		rtnValue += eduHistUsrworkDetailDAO.insertUsrcert(eduHistUsrworkDetailDTO, eduHistCommonDTO);
		
        return rtnValue;
    }
}
