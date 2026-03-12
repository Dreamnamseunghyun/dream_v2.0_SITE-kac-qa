package enhance.kac.edu.mng.tch.service.spring;

import common.bean.User;
import enhance.kac.edu.mng.tch.dao.EduMngTchInfoDetailDAO;
import enhance.kac.edu.mng.tch.dto.EduMngTchInfoCommonDTO;
import enhance.kac.edu.mng.tch.dto.EduMngTchInfoDetailDTO;
import enhance.kac.edu.mng.tch.service.EduMngTchInfoDetailService;

/**
 * 교관관리 - 상세 serviceimpl 
 * @author  hoysung
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="eduMngTchInfoDetailServiceTarget"
 * @spring.txbn id="eduMngTchInfoDetailService"
 * @spring.property name="eduMngTchInfoDetailDAO" ref="eduMngTchInfoDetailDAO"
 * 
 */
public class EduMngTchInfoDetailServiceImpl implements EduMngTchInfoDetailService
{
    private EduMngTchInfoDetailDAO eduMngTchInfoDetailDAO=null;
    
    public EduMngTchInfoDetailDAO getEduMngTchInfoDetailDAO()
    {
        return eduMngTchInfoDetailDAO;
    }

    public void setEduMngTchInfoDetailDAO(EduMngTchInfoDetailDAO eduMngTchInfoDetailDAO)
    {
        this.eduMngTchInfoDetailDAO = eduMngTchInfoDetailDAO;
    }

    public EduMngTchInfoDetailDTO findDetail(EduMngTchInfoCommonDTO eduMngTchInfoCommonDTO, User user) throws Exception
    {
        return eduMngTchInfoDetailDAO.findDetail(eduMngTchInfoCommonDTO, user);
    }

    public int insertDetail(EduMngTchInfoDetailDTO eduMngTchInfoDetailDTO, User loginUser)
            throws Exception
    {
        return eduMngTchInfoDetailDAO.insertDetail(eduMngTchInfoDetailDTO, loginUser);
    }

    public int updateDetail(EduMngTchInfoDetailDTO eduMngTchInfoDetailDTO, User loginUser)
            throws Exception
    {
        return eduMngTchInfoDetailDAO.updateDetail(eduMngTchInfoDetailDTO,loginUser);
    }
}
