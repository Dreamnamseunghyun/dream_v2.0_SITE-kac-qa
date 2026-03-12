package dream.pers.appstb.ready.service.spring;

import java.util.List;

import common.bean.User;
import common.util.CommonUtil;
import dream.invt.list.service.InvtPrcDetailService;
import dream.note.dayrpt.dto.MaWoDayRptCommonDTO;
import dream.note.dayrpt.service.MaWoDayRptDetailService;
import dream.note.dayrpt.service.MaWoDayRptPmListService;
import dream.pers.appreq.dto.AppReqDetailDTO;
import dream.pers.appstb.ready.dao.AppReadyListDAO;
import dream.pers.appstb.ready.dto.AppReadyCommonDTO;
import dream.pers.appstb.ready.service.AppReadyListService;
import dream.work.list.service.MaWoResultMstrDetailService;
import enhance.dymos.mawo.madaily.service.MaWoDailyDetailService;
import enhance.kac.edu.course.service.EduCourseManualDetailService;
import enhance.kac.edu.yearplan.service.EduYearPlanHdrDetailService;
import enhance.kac.work.rpt.rinseditrpt.service.KacRptRinsEditRptService;
import enhance.kac.work.rpt.rinseditrptsub.dto.KacRptRinsEditRptSubDTO;
import enhance.kac.work.rpt.rinseditrptsub.service.KacRptRinsEditRptSubService;
import enhance.kac.work.rpt.rinseditrptsubcheck.dto.KacRptRinsEditRptSubCheckDTO;
import enhance.kac.work.rpt.rinseditrptsubcheck.service.KacRptRinsEditRptSubCheckService;
import org.apache.commons.collections.map.ListOrderedMap;

/**
 * 목록
 * @author javaworker
 * @version $Id: AppReadyListServiceImpl.java,v 1.1 2013/08/30 09:12:10 javaworker Exp $
 * @since 1.0
 *
 * @spring.bean id="appReadyListServiceTarget"
 * @spring.txbn id="appReadyListService"
 * @spring.property name="appReadyListDAO" ref="appReadyListDAO"
 * @spring.property name="maWoDailyDetailService" ref="maWoDailyDetailService"
 * @spring.property name="invtPrcDetailService" ref="invtPrcDetailService"
 * @spring.property name="eduCourseManualDetailService" ref="eduCourseManualDetailService"
 * @spring.property name="eduYearPlanHdrDetailService" ref="eduYearPlanHdrDetailService"
 * @spring.property name="maWoDayRptDetailService" ref="maWoDayRptDetailService"
 * @spring.property name="maWoResultMstrDetailService" ref="maWoResultMstrDetailService"
 * @spring.property name="kacRptRinsEditRptService" ref="kacRptRinsEditRptService"
 */
public class AppReadyListServiceImpl implements AppReadyListService
{
    /** 목록DAO */
    private AppReadyListDAO appReadyListDAO = null;

    /** 일일작업일지확인 */
    private MaWoDailyDetailService maWoDailyDetailService = null;

    /** 투자진행확인 */
    private InvtPrcDetailService invtPrcDetailService = null;
    /** 교육훈련과정-교범*/
    private EduCourseManualDetailService eduCourseManualDetailService=null;
    /** 교육훈련계획-교범*/
    private EduYearPlanHdrDetailService eduYearPlanHdrDetailService=null;
    /** 업무일지 */
    private MaWoDayRptDetailService maWoDayRptDetailService=null;
    /** 작업관리 */
    private MaWoResultMstrDetailService maWoResultMstrDetailService = null;

    /** 점검결과수정결재 */
    private KacRptRinsEditRptService kacRptRinsEditRptService = null;

    public KacRptRinsEditRptService getKacRptRinsEditRptService() {
        return kacRptRinsEditRptService;
    }

    public void setKacRptRinsEditRptService(KacRptRinsEditRptService kacRptRinsEditRptService) {
        this.kacRptRinsEditRptService = kacRptRinsEditRptService;
    }

    public MaWoResultMstrDetailService getMaWoResultMstrDetailService() {
        return maWoResultMstrDetailService;
    }

    public void setMaWoResultMstrDetailService(MaWoResultMstrDetailService maWoResultMstrDetailService) {
        this.maWoResultMstrDetailService = maWoResultMstrDetailService;
    }

    public MaWoDayRptDetailService getMaWoDayRptDetailService() {
        return maWoDayRptDetailService;
    }

    public void setMaWoDayRptDetailService(
        MaWoDayRptDetailService maWoDayRptDetailService) {
        this.maWoDayRptDetailService = maWoDayRptDetailService;
    }

    public EduYearPlanHdrDetailService getEduYearPlanHdrDetailService()
    {
        return eduYearPlanHdrDetailService;
    }

    public void setEduYearPlanHdrDetailService(
        EduYearPlanHdrDetailService eduYearPlanHdrDetailService)
    {
        this.eduYearPlanHdrDetailService = eduYearPlanHdrDetailService;
    }

    public InvtPrcDetailService getInvtPrcDetailService()
    {
        return invtPrcDetailService;
    }

    public void setInvtPrcDetailService(InvtPrcDetailService invtPrcDetailService)
    {
        this.invtPrcDetailService = invtPrcDetailService;
    }

    public MaWoDailyDetailService getMaWoDailyDetailService()
    {
        return maWoDailyDetailService;
    }

    public void setMaWoDailyDetailService(
        MaWoDailyDetailService maWoDailyDetailService)
    {
        this.maWoDailyDetailService = maWoDailyDetailService;
    }

    public EduCourseManualDetailService getEduCourseManualDetailService()
    {
        return eduCourseManualDetailService;
    }

    public void setEduCourseManualDetailService(
        EduCourseManualDetailService eduCourseManualDetailService)
    {
        this.eduCourseManualDetailService = eduCourseManualDetailService;
    }

    public AppReadyListDAO getAppReadyListDAO()
    {
        return appReadyListDAO;
    }

    public void setAppReadyListDAO(AppReadyListDAO appReadyListDAO)
    {
        this.appReadyListDAO = appReadyListDAO;
    }

    public List findAppReadyList(AppReadyCommonDTO appReadyCommonDTO, User user)
    {
        return appReadyListDAO.findList(appReadyCommonDTO, user);
    }
    public String findTotalCount(AppReadyCommonDTO appReadyCommonDTO, User user)
    {
        return appReadyListDAO.findTotalCount(appReadyCommonDTO, user);
    }
    public int deleteLine(String[] deleteRows, String compNo)
    {
        int result = 0;
        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + appReadyListDAO.deleteLine(id,compNo);
            }
        return result;
    }

    public int approveLine(String[] apprusrIds, String[] apprlistIds, User user, AppReadyCommonDTO appReadyCommonDTO)
    {
        int result = 0;
        if(!apprusrIds.equals(null))
        {
            for(String apprusrId : apprusrIds)
            {
                //apprusr_action : C (처리완료) , apprusr_status : C (승인)
                result = result + appReadyListDAO.approveLine(apprusrId,user.getCompNo(), "C", "C", appReadyCommonDTO);
            }
            for(String apprlistId : apprlistIds)
            {
                int rstCnt = 0;
                //apprusr_action : P
                rstCnt =  appReadyListDAO.updateLine(apprlistId,user.getCompNo());

                if(rstCnt == 0)
                {
                    //appr_status :C (결재완료)
                    appReadyListDAO.updateList(apprlistId,user.getCompNo(), "C");
                }
                else
                {
                    //appr_status : P (결재진행)
                    appReadyListDAO.updateList(apprlistId,user.getCompNo(), "P");
                }

                AppReqDetailDTO appReqDetailDTO = appReadyListDAO.findListDetail(apprlistId, user);
                apprProcess(appReqDetailDTO, user);
            }
        }

        return result;
    }

    public int rejectLine(String[] apprusrIds, String[] apprlistIds, User loginUser, AppReadyCommonDTO appReadyCommonDTO)
    {
        int result = 0;
        if(!apprusrIds.equals(null))
        {
            for(String apprusrId : apprusrIds)
            {
                //apprusr_action : C (처리완료) , apprusr_status : D (반려)
                result = result + appReadyListDAO.approveLine(apprusrId,loginUser.getCompNo(), "C", "D", appReadyCommonDTO);
            }
            for(String apprlistId : apprlistIds)
            {
                //appr_status : D (결재반려)
                appReadyListDAO.updateList(apprlistId,loginUser.getCompNo(), "D");

                AppReqDetailDTO appReqDetailDTO = appReadyListDAO.findListDetail(apprlistId,loginUser);
                apprProcess(appReqDetailDTO, loginUser);
            }
        }
        return result;
    }

    public String checkBdPoint(AppReadyCommonDTO appReadyCommonDTO, User user)
    {
        String rtnMsg = "-1";

        // 정기점검업무일지(성능점검일지 결재)
        // 성능확인점검업무일지(성능확인점검 결재)
        if("WRKDAYRPT".equals(appReadyCommonDTO.getSelectedApprType())
            || "WRKFUNCDAY".equals(appReadyCommonDTO.getSelectedApprType())) {
            MaWoDayRptPmListService maWoDayRptPmListService = (MaWoDayRptPmListService) CommonUtil.getBean("maWoDayRptPmListService", user);
            MaWoDayRptCommonDTO maWoDayRptCommonDTO = new MaWoDayRptCommonDTO();
            maWoDayRptCommonDTO.setWrkDayRptId(appReadyCommonDTO.getSelectedObjId());
            List<ListOrderedMap> findList = maWoDayRptPmListService.findList(maWoDayRptCommonDTO, user);

            for (ListOrderedMap map : findList) {
                String pmPointRsltStatus = String.valueOf(map.get("pmPointRsltStatus"));

                if ("BD".equals(pmPointRsltStatus)) {
                    rtnMsg = "이상인 점검결과가 존재합니다. 그래도 결재하시겠습니까?";
                    break;
                }
            }
        }
        // 점검결과수정결재(성능점검결과수정 결재)
        else if ("INSUPDRPT".equals(appReadyCommonDTO.getSelectedApprType())) {
            KacRptRinsEditRptSubService kacRptRinsEditRptSubService = (KacRptRinsEditRptSubService) CommonUtil.getBean("kacRptRinsEditRptSubService", user);
            KacRptRinsEditRptSubDTO kacRptRinsEditRptSubDTO = new KacRptRinsEditRptSubDTO();
            kacRptRinsEditRptSubDTO.setZinsupdrptId(appReadyCommonDTO.getSelectedObjId());
            List<ListOrderedMap> findList = kacRptRinsEditRptSubService.findList(kacRptRinsEditRptSubDTO, user);

            for (ListOrderedMap map : findList) {
                String zpmlinslistId = String.valueOf(map.get("zpmlinslistId"));
                KacRptRinsEditRptSubCheckService kacRptRinsEditRptSubCheckService = (KacRptRinsEditRptSubCheckService) CommonUtil.getBean("kacRptRinsEditRptSubCheckService", user);
                KacRptRinsEditRptSubCheckDTO kacRptRinsEditRptSubCheckDTO = new KacRptRinsEditRptSubCheckDTO();
                kacRptRinsEditRptSubCheckDTO.setZpmlinslistId(zpmlinslistId);
                List<ListOrderedMap> findPointList = kacRptRinsEditRptSubCheckService.findList(kacRptRinsEditRptSubCheckDTO, user);

                for(ListOrderedMap pointMap : findPointList) {
                    String pmPointRsltStatus = (String) pointMap.get("pmPointRsltStatus");

                    if ("BD".equals(pmPointRsltStatus)) {
                        return rtnMsg = "이상인 점검결과가 존재합니다. 그래도 결재하시겠습니까?";
                    }
                }
            }
        }

        return rtnMsg;
    }

    public void apprProcess(AppReqDetailDTO appReqDetailDTO, User user)
    {
        /*
         * APPR_TYPE 결재타입
         * WRKDAYRPT 	: 성능점검결재
         * WRKRDAY 		: 무선국검사
         * WRKFDAY 		: 비행검사
         * WRKFUNCDAY 	: 성능확인점검
         * EDUMANUAL	: 교육훈련과정 - 교범
         * INVTPRC		: 투자진행
         * WODAY		: 일일작업
         * WOPRPL		: 수리/교체작업(계획)
         * WORRPL		: 수리/교체작업(진행)
         * WOPESP		: 운용중지작업(계획)
         * WORESP		: 운용중지작업(진행)
         * WOPBSP		: 운영중작업(계획)
         * WORBSP		: 운영중작업(진행)
         * WOPETC		: 기타작업(계획)
         * WORETC		: 기타작업(진행)
         * INSUPDRPT    : 성능점검결과수정결재
         * */
        String apprType = appReqDetailDTO.getApprType();

        if("WODAY".equals(apprType))
        {
            maWoDailyDetailService.appProcess(appReqDetailDTO);
        }
        else if("INVTPRC".equals(apprType))
        {
            invtPrcDetailService.appProcess(appReqDetailDTO);
        }
        else if("EDUMANUAL".equals(apprType))
        {
            eduCourseManualDetailService.appProcess(appReqDetailDTO);
        }
        else if("EDUYEAR".equals(apprType))
        {
            eduYearPlanHdrDetailService.appProcess(appReqDetailDTO);
        }
        else if("WOPRPL".equals(apprType))
        {
            maWoResultMstrDetailService.appProcess(appReqDetailDTO);
        }
        else if("WORRPL".equals(apprType))
        {
            maWoResultMstrDetailService.appProcess(appReqDetailDTO);
        }
        else if("WOPESP".equals(apprType))
        {
            maWoResultMstrDetailService.appProcess(appReqDetailDTO);
        }
        else if("WORESP".equals(apprType))
        {
            maWoResultMstrDetailService.appProcess(appReqDetailDTO);
        }
        else if("WOPBSP".equals(apprType))
        {
            maWoResultMstrDetailService.appProcess(appReqDetailDTO);
        }
        else if("WORBSP".equals(apprType))
        {
            maWoResultMstrDetailService.appProcess(appReqDetailDTO);
        }
        else if("WOPETC".equals(apprType))
        {
            maWoResultMstrDetailService.appProcess(appReqDetailDTO);
        }
        else if("WORETC".equals(apprType))
        {
            maWoResultMstrDetailService.appProcess(appReqDetailDTO);
        }
        else if("INSUPDRPT".equals(apprType))
        {
            kacRptRinsEditRptService.appProcess(appReqDetailDTO,user);
        }
        else
        //        if("WRKFDAY".equals(apprType) || "WRKDAYRPT".equals(apprType))
        {
            maWoDayRptDetailService.appProcess(appReqDetailDTO, user);
        }
    }

    public void withdrawProcess(AppReqDetailDTO appReqDetailDTO, User user)
    {
        /*
         * APPR_TYPE 결재타입
         * WRKDAYRPT 	: 성능점검결재
         * WRKRDAY 		: 무선국검사
         * WRKFDAY 		: 비행검사
         * WRKFUNCDAY 	: 성능확인점검
         * EDUMANUAL	: 교육훈련과정 - 교범
         * INVTPRC		: 투자진행
         * WODAY		: 일일작업
         * WOPRPL		: 수리/교체작업(계획)
         * WORRPL		: 수리/교체작업(진행)
         * WOPESP		: 운용중지작업(계획)
         * WORESP		: 운용중지작업(진행)
         * WOPBSP		: 운영중작업(계획)
         * WORBSP		: 운영중작업(진행)
         * WOPETC		: 기타작업(계획)
         * WORETC		: 기타작업(진행)
         * */
        String apprType = appReqDetailDTO.getApprType();

        if("WODAY".equals(apprType))
        {
            maWoDailyDetailService.withdrawProcess(appReqDetailDTO);
        }
        //        else if("INVTPRC".equals(apprType))
        //        {
        //            invtPrcDetailService.withdrawProcess(appReqDetailDTO);
        //        }
        //        else if("EDUMANUAL".equals(apprType))
        //        {
        //            eduCourseManualDetailService.withdrawProcess(appReqDetailDTO);
        //        }
        //        else if("EDUYEAR".equals(apprType))
        //        {
        //            eduYearPlanHdrDetailService.withdrawProcess(appReqDetailDTO);
        //        }
        else if("WOPRPL".equals(apprType))
        {
            maWoResultMstrDetailService.appProcess(appReqDetailDTO);
        }
        else if("WORRPL".equals(apprType))
        {
            maWoResultMstrDetailService.appProcess(appReqDetailDTO);
        }
        else if("WOPESP".equals(apprType))
        {
            maWoResultMstrDetailService.appProcess(appReqDetailDTO);
        }
        else if("WORESP".equals(apprType))
        {
            maWoResultMstrDetailService.appProcess(appReqDetailDTO);
        }
        else if("WOPBSP".equals(apprType))
        {
            maWoResultMstrDetailService.appProcess(appReqDetailDTO);
        }
        else if("WORBSP".equals(apprType))
        {
            maWoResultMstrDetailService.appProcess(appReqDetailDTO);
        }
        else if("WOPETC".equals(apprType))
        {
            maWoResultMstrDetailService.appProcess(appReqDetailDTO);
        }
        else if("WORETC".equals(apprType))
        {
            maWoResultMstrDetailService.appProcess(appReqDetailDTO);
        }
        else if("INSUPDRPT".equals(apprType))
        {
            kacRptRinsEditRptService.appProcess(appReqDetailDTO,user);
        }
        else
        //   if("WRKFDAY".equals(apprType) || "WRKDAYRPT".equals(apprType))
        {
            maWoDayRptDetailService.withdrawProcess(appReqDetailDTO, user);
        }
    }

    @Override
    public void updateZapprProcStatus(String[] apprlistIds, AppReadyCommonDTO appReadyCommonDTO, User user) {
        for (String apprlistId : apprlistIds) {
            appReadyCommonDTO.setApprlistId(apprlistId);
            appReadyListDAO.updateZapprProcStatus(appReadyCommonDTO, user);
        }
    }

}