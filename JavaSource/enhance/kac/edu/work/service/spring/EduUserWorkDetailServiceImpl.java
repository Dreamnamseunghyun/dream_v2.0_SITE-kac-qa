package enhance.kac.edu.work.service.spring;

import common.bean.User;
import enhance.kac.edu.work.dao.EduUserWorkDetailDAO;
import enhance.kac.edu.work.dto.EduUserWorkCommonDTO;
import enhance.kac.edu.work.dto.EduUserWorkDetailDTO;
import enhance.kac.edu.work.service.EduUserWorkDetailService;

/**
 * 개인별근무표 상세 ServiceImpl
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @spring.bean id="eduUserWorkDetailServiceTarget"
 * @spring.txbn id="eduUserWorkDetailService"
 * @spring.property name="eduUserWorkDetailDAO" ref="eduUserWorkDetailDAO"
 */
public class EduUserWorkDetailServiceImpl implements EduUserWorkDetailService
{
    private EduUserWorkDetailDAO eduUserWorkDetailDAO = null;
    
    public EduUserWorkDetailDAO getEduUserWorkDetailDAO()
    {
        return eduUserWorkDetailDAO;
    }

    public void setEduUserWorkDetailDAO(EduUserWorkDetailDAO eduUserWorkDetailDAO)
    {
        this.eduUserWorkDetailDAO = eduUserWorkDetailDAO;
    }

    public EduUserWorkDetailDTO findDetail(EduUserWorkCommonDTO eduUserWorkCommonDTO, User user) throws Exception
    {
        return eduUserWorkDetailDAO.findDetail(eduUserWorkCommonDTO, user);
    }

    public int insertDetail(EduUserWorkDetailDTO eduUserWorkDetailDTO, User loginUser) throws Exception
    {
        int result = 0;

        result = eduUserWorkDetailDAO.insertDetail(eduUserWorkDetailDTO, loginUser);
        
        /** detail insert 이후 해당 data 기반으로 일일근무표 생성 */
        eduUserWorkDetailDAO.makeWorkTable(eduUserWorkDetailDTO, loginUser);
        /** detail insert 이후 해당 일일근무표 data 기반으로 현장내 시설종류별 근무시간 생성 */
        //기존 시설종류별을 일자별로 저장하던 부분을 현장배치 또는 파견시 해당 현장의 시설종류를 레벨에 상관없이 한번 저장하는 것으로 변경함
        //eduUserWorkDetailDAO.makeEduEqPlan(eduUserWorkDetailDTO, loginUser);
        /** detail insert 이후 해당 data 기반으로 시설위치내 모든 시설종류 저장 */
        eduUserWorkDetailDAO.makeEduEqCtg(eduUserWorkDetailDTO, loginUser);
        /** detail insert 이후 해당 data 기반으로 개인별 교육훈련 생성 */
        eduUserWorkDetailDAO.makeEduPlan(eduUserWorkDetailDTO, loginUser);
        /** 다른 현장 및 파견 등록하여 dummy가 된 현장 근무이력(근무일자가 없는=>TADAILYWORKTABLE count=0) 삭제 */
        eduUserWorkDetailDAO.deleteNotUsedWorkTable(eduUserWorkDetailDTO, loginUser);
        /** 다른 현장 및 파견 등록하여 dummy가 된 현장 근무이력(근무일자가 없는=>TAEDUWORKEQCTG count=0) 삭제 */
        eduUserWorkDetailDAO.deleteNotUsedWorkEqctg(eduUserWorkDetailDTO, loginUser);
        
        return result;
    }

    public int moveDetail(EduUserWorkDetailDTO eduUserWorkDetailDTO, User loginUser) throws Exception
    {
        int result = 0;
        result = eduUserWorkDetailDAO.insertDetail(eduUserWorkDetailDTO, loginUser);

        /** detail insert 이후 해당 data 기반으로 파견일일근무표 생성 */
        eduUserWorkDetailDAO.makeWorkTable(eduUserWorkDetailDTO, loginUser);
        /** detail insert 이후 해당 일일근무표 data 기반으로 현장내 시설종류별 근무시간 생성 */
        //기존 시설종류별을 일자별로 저장하던 부분을 현장배치 또는 파견시 해당 현장의 시설종류를 레벨에 상관없이 한번 저장하는 것으로 변경함
        //eduUserWorkDetailDAO.makeEduEqPlan(eduUserWorkDetailDTO, loginUser);
        /** detail insert 이후 해당 data 기반으로 시설위치내 모든 시설종류 저장 */
        eduUserWorkDetailDAO.makeEduEqCtg(eduUserWorkDetailDTO, loginUser);
        /** detail insert 이후 해당 data 기반으로 개인별 교육훈련 생성 */
        eduUserWorkDetailDAO.makeEduPlan(eduUserWorkDetailDTO, loginUser);
        /** 다른 현장 및 파견 등록하여 dummy가 된 현장 근무이력(근무일자가 없는=>TADAILYWORKTABLE count=0) 삭제 */
        eduUserWorkDetailDAO.deleteNotUsedWorkTable(eduUserWorkDetailDTO, loginUser);
        
        return result;
    }

    public int changeDetail(EduUserWorkDetailDTO eduUserWorkDetailDTO, User loginUser) throws Exception
    {
        int result = 0;
        result = eduUserWorkDetailDAO.changeDetail(eduUserWorkDetailDTO, loginUser);
        
        /** detail insert 이후 해당 data 기반으로 파견일일근무표 생성 */
        eduUserWorkDetailDAO.changeWorkTable(eduUserWorkDetailDTO, loginUser);
        /** detail insert 이후 해당 일일근무표 data 기반으로 현장내 시설종류별 근무시간 생성 */
        //기존 시설종류별을 일자별로 저장하던 부분을 현장배치 또는 파견시 해당 현장의 시설종류를 레벨에 상관없이 한번 저장하는 것으로 변경함
        //eduUserWorkDetailDAO.makeEduEqPlan(eduUserWorkDetailDTO, loginUser);
        
        return result;
    }

    public int updateDetail(EduUserWorkDetailDTO eduUserWorkDetailDTO, User loginUser) throws Exception
    {
        return eduUserWorkDetailDAO.updateDetail(eduUserWorkDetailDTO,loginUser);
    }
}
