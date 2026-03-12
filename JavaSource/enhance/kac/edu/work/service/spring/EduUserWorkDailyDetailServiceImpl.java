package enhance.kac.edu.work.service.spring;

import common.bean.User;
import enhance.kac.edu.work.dao.EduUserWorkDailyDetailDAO;
import enhance.kac.edu.work.dto.EduUserWorkDailyCommonDTO;
import enhance.kac.edu.work.dto.EduUserWorkDailyDetailDTO;
import enhance.kac.edu.work.service.EduUserWorkDailyDetailService;

/**
 * 개인별근무표일정 상세 ServiceImpl
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @spring.bean id="eduUserWorkDailyDetailServiceTarget"
 * @spring.txbn id="eduUserWorkDailyDetailService"
 * @spring.property name="eduUserWorkDailyDetailDAO" ref="eduUserWorkDailyDetailDAO"
 */
public class EduUserWorkDailyDetailServiceImpl implements EduUserWorkDailyDetailService
{
    private EduUserWorkDailyDetailDAO eduUserWorkDailyDetailDAO = null;
    
    public EduUserWorkDailyDetailDAO getEduUserWorkDailyDetailDAO()
    {
        return eduUserWorkDailyDetailDAO;
    }

    public void setEduUserWorkDailyDetailDAO(EduUserWorkDailyDetailDAO eduUserWorkDailyDetailDAO)
    {
        this.eduUserWorkDailyDetailDAO = eduUserWorkDailyDetailDAO;
    }

    public EduUserWorkDailyDetailDTO findDetail(EduUserWorkDailyCommonDTO eduUserWorkDailyCommonDTO, User user) throws Exception
    {
        return eduUserWorkDailyDetailDAO.findDetail(eduUserWorkDailyCommonDTO, user);
    }

    public int updateDetail(EduUserWorkDailyDetailDTO eduUserWorkDailyDetailDTO, User loginUser) throws Exception
    {
        int result = 0;
        result = eduUserWorkDailyDetailDAO.updateDetail(eduUserWorkDailyDetailDTO,loginUser);
        //시설종류를 한번만 저장하도록 수정하여 사용하지 않음.
//        result += eduUserWorkDailyDetailDAO.updateEqDetail(eduUserWorkDailyDetailDTO,loginUser);
        
        return result;
    }
}
