package enhance.kac.edu.user.service.spring;

import common.bean.User;
import enhance.kac.edu.user.dao.EduUserPlanDetailDAO;
import enhance.kac.edu.user.dto.EduUserPlanCommonDTO;
import enhance.kac.edu.user.dto.EduUserPlanDetailDTO;
import enhance.kac.edu.user.service.EduUserPlanDetailService;

/**
 * 개인별훈련계획 상세 ServiceImpl
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @spring.bean id="eduUserPlanDetailServiceTarget"
 * @spring.txbn id="eduUserPlanDetailService"
 * @spring.property name="eduUserPlanDetailDAO" ref="eduUserPlanDetailDAO"
 */
public class EduUserPlanDetailServiceImpl implements EduUserPlanDetailService
{
    private EduUserPlanDetailDAO eduUserPlanDetailDAO = null;
    
    public EduUserPlanDetailDAO getEduUserPlanDetailDAO()
    {
        return eduUserPlanDetailDAO;
    }

    public void setEduUserPlanDetailDAO(EduUserPlanDetailDAO eduUserPlanDetailDAO)
    {
        this.eduUserPlanDetailDAO = eduUserPlanDetailDAO;
    }

    public EduUserPlanDetailDTO findDetail(EduUserPlanCommonDTO eduUserPlanCommonDTO, User user) throws Exception
    {
        return eduUserPlanDetailDAO.findDetail(eduUserPlanCommonDTO, user);
    }

    public int insertDetail(EduUserPlanDetailDTO eduUserPlanDetailDTO, User loginUser) throws Exception
    {
        int returnVal = 0;
        returnVal += eduUserPlanDetailDAO.insertDetail(eduUserPlanDetailDTO, loginUser);
        //정기교육을 EHRD와 연계하여 맵핑한 뒤 해당 교육이 수료종료일이 존재하며 수료완료 상태 일 경우 실행
        if("L".equals(eduUserPlanDetailDTO.getEduCrslstType()) && eduUserPlanDetailDTO.getResultEndDate() != null
                &&"C".equals(eduUserPlanDetailDTO.getEduStatus()) && eduUserPlanDetailDTO.getEhrdSqNo() != null)
        {
            eduUserPlanDetailDAO.eduMDetail(eduUserPlanDetailDTO, loginUser);
        }
        return returnVal;
    }

    public int updateDetail(EduUserPlanDetailDTO eduUserPlanDetailDTO, User loginUser) throws Exception
    {
        int returnVal = 0;
        returnVal += eduUserPlanDetailDAO.updateDetail(eduUserPlanDetailDTO,loginUser);
        //정기교육을 EHRD와 연계하여 맵핑한 뒤 해당 교육이 수료종료일이 존재하며 수료완료 상태 일 경우 실행
        if("L".equals(eduUserPlanDetailDTO.getEduCrslstType()) && eduUserPlanDetailDTO.getResultEndDate() != null
                &&"C".equals(eduUserPlanDetailDTO.getEduStatus()) && eduUserPlanDetailDTO.getEhrdSqNo() != null)
        {
            eduUserPlanDetailDAO.eduMDetail(eduUserPlanDetailDTO, loginUser);
        }
        return returnVal;
    }
}
