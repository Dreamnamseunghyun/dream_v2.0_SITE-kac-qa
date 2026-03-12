package enhance.kac.edu.mng.prof.service.spring;

import common.bean.User;
import enhance.kac.edu.mng.prof.dao.EduMngProfDetailDAO;
import enhance.kac.edu.mng.prof.dto.EduMngProfCommonDTO;
import enhance.kac.edu.mng.prof.dto.EduMngProfDetailDTO;
import enhance.kac.edu.mng.prof.service.EduMngProfDetailService;

/**
 * 교수목록 - 상세 serviceimpl 
 * @author  hoysung
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="eduMngProfDetailServiceTarget"
 * @spring.txbn id="eduMngProfDetailService"
 * @spring.property name="eduMngProfDetailDAO" ref="eduMngProfDetailDAO"
 * 
 */
public class EduMngProfDetailServiceImpl implements EduMngProfDetailService
{
    
    //교수목록 DAO
    private EduMngProfDetailDAO eduMngProfDetailDAO=null;
    
    public EduMngProfDetailDAO getEduMngProfDetailDAO()
    {
        return eduMngProfDetailDAO;
    }

    public void setEduMngProfDetailDAO(EduMngProfDetailDAO eduMngProfDetailDAO)
    {
        this.eduMngProfDetailDAO = eduMngProfDetailDAO;
    }

    @Override
    public EduMngProfDetailDTO findDetail(EduMngProfCommonDTO eduMngProfCommonDTO, User user) throws Exception
    {
       
        return eduMngProfDetailDAO.findDetail(eduMngProfCommonDTO, user);
    }

    @Override
    public int insertDetail(EduMngProfDetailDTO eduMngProfDetailDTO, User loginUser)
            throws Exception
    {
        if(eduMngProfDetailDTO.getIsCharge() != null && "Y".equals(eduMngProfDetailDTO.getIsCharge()))
        {
            eduMngProfDetailDAO.updateChargeDetail(eduMngProfDetailDTO, loginUser);
        }
        return eduMngProfDetailDAO.insertDetail(eduMngProfDetailDTO, loginUser);
    }

    @Override
    public int updateDetail(EduMngProfDetailDTO eduMngProfDetailDTO, User loginUser)
            throws Exception
    {
        if(eduMngProfDetailDTO.getIsCharge() != null && "Y".equals(eduMngProfDetailDTO.getIsCharge()))
        {
            eduMngProfDetailDAO.updateChargeDetail(eduMngProfDetailDTO, loginUser);
        }
        return eduMngProfDetailDAO.updateDetail(eduMngProfDetailDTO,loginUser);
    }

}
