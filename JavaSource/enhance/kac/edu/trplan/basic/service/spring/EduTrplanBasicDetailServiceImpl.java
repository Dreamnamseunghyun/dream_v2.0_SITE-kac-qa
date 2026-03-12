package enhance.kac.edu.trplan.basic.service.spring;

import common.bean.User;
import enhance.kac.edu.trplan.basic.dao.EduTrplanBasicDetailDAO;
import enhance.kac.edu.trplan.basic.dto.EduTrplanBasicCommonDTO;
import enhance.kac.edu.trplan.basic.dto.EduTrplanBasicDetailDTO;
import enhance.kac.edu.trplan.basic.service.EduTrplanBasicDetailService;

/**
 * 초기교육훈련 - 상세 serviceimpl 
 * @author  hoysung
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="eduTrplanBasicDetailServiceTarget"
 * @spring.txbn id="eduTrplanBasicDetailService"
 * @spring.property name="eduTrplanBasicDetailDAO" ref="eduTrplanBasicDetailDAO"
 * 
 */
public class EduTrplanBasicDetailServiceImpl implements EduTrplanBasicDetailService
{
    
    //초기교육훈련 DAO
    private EduTrplanBasicDetailDAO eduTrplanBasicDetailDAO=null;
    
    public EduTrplanBasicDetailDAO getEduTrplanBasicDetailDAO()
    {
        return eduTrplanBasicDetailDAO;
    }

    public void setEduTrplanBasicDetailDAO(EduTrplanBasicDetailDAO eduTrplanBasicDetailDAO)
    {
        this.eduTrplanBasicDetailDAO = eduTrplanBasicDetailDAO;
    }

    @Override
    public EduTrplanBasicDetailDTO findDetail(EduTrplanBasicCommonDTO eduTrplanBasicCommonDTO, User user) throws Exception
    {
        return eduTrplanBasicDetailDAO.findDetail(eduTrplanBasicCommonDTO, user);
    }

    @Override
    public int updateDetail(EduTrplanBasicDetailDTO eduTrplanBasicDetailDTO, User loginUser)
            throws Exception
    {
        
        return eduTrplanBasicDetailDAO.updateDetail(eduTrplanBasicDetailDTO,loginUser);
    }

}
