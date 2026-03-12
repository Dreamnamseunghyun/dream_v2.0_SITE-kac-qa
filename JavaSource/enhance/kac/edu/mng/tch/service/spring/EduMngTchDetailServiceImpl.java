package enhance.kac.edu.mng.tch.service.spring;

import common.bean.User;
import enhance.kac.edu.mng.tch.dao.EduMngTchDetailDAO;
import enhance.kac.edu.mng.tch.dto.EduMngTchCommonDTO;
import enhance.kac.edu.mng.tch.dto.EduMngTchDetailDTO;
import enhance.kac.edu.mng.tch.service.EduMngTchDetailService;

/**
 * 교관관리 - 상세 serviceimpl 
 * @author  hoysung
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="eduMngTchDetailServiceTarget"
 * @spring.txbn id="eduMngTchDetailService"
 * @spring.property name="eduMngTchDetailDAO" ref="eduMngTchDetailDAO"
 * 
 */
public class EduMngTchDetailServiceImpl implements EduMngTchDetailService
{
    //교관관리 DAO
    private EduMngTchDetailDAO eduMngTchDetailDAO=null;
    
    public EduMngTchDetailDAO getEduMngTchDetailDAO()
    {
        return eduMngTchDetailDAO;
    }

    public void setEduMngTchDetailDAO(EduMngTchDetailDAO eduMngTchDetailDAO)
    {
        this.eduMngTchDetailDAO = eduMngTchDetailDAO;
    }

    public EduMngTchDetailDTO findDetail(EduMngTchCommonDTO eduMngTchCommonDTO, User user) throws Exception
    {
        return eduMngTchDetailDAO.findDetail(eduMngTchCommonDTO, user);
    }

    public int insertDetail(EduMngTchDetailDTO eduMngTchDetailDTO,
            User loginUser)
    {
        return eduMngTchDetailDAO.insertDetail(eduMngTchDetailDTO, loginUser);
    }

    public int updateDetail(EduMngTchDetailDTO eduMngTchDetailDTO, User user)
    {
        return eduMngTchDetailDAO.updateDetail(eduMngTchDetailDTO, user);
    }
}
