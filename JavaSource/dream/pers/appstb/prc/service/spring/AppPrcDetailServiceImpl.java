package dream.pers.appstb.prc.service.spring;

import common.bean.User;
import dream.app.AppObjService;
import dream.pers.appreq.dto.AppReqCommonDTO;
import dream.pers.appstb.prc.dao.AppPrcDetailDAO;
import dream.pers.appstb.prc.dto.AppPrcDetailDTO;
import dream.pers.appstb.prc.service.AppPrcDetailService;

/**
 * 결재문서-상세 
 * @author  javaworker
 * @version $Id: AppPrcDetailServiceImpl.java,v 1.3 2014/03/07 02:40:22 javaworker Exp $
 * @since   1.0
 * @spring.bean id="appPrcDetailServiceTarget"
 * @spring.txbn id="appPrcDetailService"
 * @spring.property name="appObjService" ref="appObjService"
 * @spring.property name="appPrcDetailDAO" ref="appPrcDetailDAO"
 */
public class AppPrcDetailServiceImpl implements AppPrcDetailService
{
    /** 문서처리 */
    private AppObjService appObjService = null;
    /** 결재문서-상세DAO */
    private AppPrcDetailDAO appPrcDetailDAO = null;
    
    public AppPrcDetailDAO getAppPrcDetailDAO()
    {
        return appPrcDetailDAO;
    }
    public void setAppPrcDetailDAO(AppPrcDetailDAO appPrcDetailDAO)
    {
        this.appPrcDetailDAO = appPrcDetailDAO;
    }
    
  /*  @Override
    public void appProcess(AppPrcDetailDTO appPrcDetailDTO)
    {
        String wfStatus = appPrcDetailDTO.getWfStatus();
        
        // 결재처리(승인/반려) 대한 처리
        appPrcDetailDTO.setWfAction("C");   // 결재처리
        appPrcDetailDAO.setAppFlow(appPrcDetailDTO);
        
        // 승인
        if ("C".equals(wfStatus))
        {
            // 문서를 결재중으로 처리
            appPrcDetailDTO.setAppStatus("APP02");  // 결재중
            appPrcDetailDAO.setAppDocStatus(appPrcDetailDTO);
            
            String seqNo = appPrcDetailDAO.getAppSeqNo(appPrcDetailDTO);
            
            // 현재 seqNo 의 결재처리가 모두 완료되었는지 체크
            if (appPrcDetailDAO.checkAppSeqNo(appPrcDetailDTO.getAppDocNo(), seqNo)) return;
            
            
             * 다음 결재자의 seqNo, appType 조회
             *   - 다음 결재자가 없다면 결재완료 처리(결재문서:결재상태 승인 으로 변경)
             *   - 통보[NT] : 통보 후 다시 호출
             *   - 결재[AP]/합의[GR] : 다음 결재 대상으로 체크(seqNo로 처리:합의 인경우 대상이 여러명)
             
            nextAppProcess(appPrcDetailDTO, seqNo);
        }
        // 반려
        else if ("D".equals(wfStatus))
        {
            
             * T2APP_FLOW 테이블 에서 
             *   - 현재 결재 순번 대기 상태로함(현재 결재자 제외) 
             *   - 최초의 기안자에게 통보 처리한다.
             *   - 결재문서 상태를 반려로 한다.
             *   - 마스터 문서에 반려되었음을 호출
             
            
            // 현재 결재 순번포함(합의) 다음  결재자 들을 모두 대기 상태로함(반려자 제외) 
            appPrcDetailDAO.setDappWfStatus(appPrcDetailDTO);
            
            // 결재문서 반려(완료)처리
            appPrcDetailDTO.setAppStatus("APP04");  // 반려
            completeApp(appPrcDetailDTO);            
        }
    }
    
    *//**
     * 다음 결재자의 seqNo, appType 조회
     *   - 다음 결재자가 없다면 결재완료 처리(결재문서:결재상태 승인 으로 변경)
     *   - 통보[NT] : 통보 후 다시 호출
     *   - 결재[AP]/합의[GR] : 다음 결재 대상으로 체크(seqNo로 처리:합의 인경우 대상이 여러명)
     * @author  javaworker
     * @version $Id: AppPrcDetailServiceImpl.java,v 1.3 2014/03/07 02:40:22 javaworker Exp $
     * @since   1.0
     * 
     * @param appPrcDetailDTO
     * @param seqNo 
     *//*
    private void nextAppProcess(AppPrcDetailDTO appPrcDetailDTO, String _seqNo)
    {
        String[] appInfo = appPrcDetailDAO.getNextAppInfo(appPrcDetailDTO, _seqNo);
        
        // 다음 결재자가 없다면 결재완료
        if (appInfo == null || appInfo.length == 0)
        {
            // 결재문서 완료처리
            appPrcDetailDTO.setAppStatus("APP03");  // 승인
            completeApp(appPrcDetailDTO);
            return;
        }
        
        // 결재승인
        String seqNo   = appInfo[0];
        String appType = appInfo[1];
        
        // 결재대상 표시
        appPrcDetailDTO.setWfAction("P");   // 결재대상
        appPrcDetailDAO.setAppFlowTarget(appPrcDetailDTO.getAppDocNo(), seqNo, "P");
        
        // 통보인경우 다음 seqNo에게 결재 처리 대상 표시
        if ("NT".equals(appType))
        {
            nextAppProcess(appPrcDetailDTO, seqNo);
        }
    }
    
    public void completeApp(AppPrcDetailDTO appPrcDetailDTO)
    { 
        // 완료시 최초 기안자에게 승인/반려 통보(취소는 제외:요청자만 취소 가능하므로 통보 필요없음)
        if (!"APP05".equals(appPrcDetailDTO.getAppStatus()))
        {
            appPrcDetailDAO.insertNotApp(appPrcDetailDTO);
        }
        
        appPrcDetailDAO.setAppDocStatus(appPrcDetailDTO);
        
        // 각 문서 모듈 완료 처리 호출
        String[] objectNoArray = appPrcDetailDAO.findObjectNo(appPrcDetailDTO);
        
        AppObjDTO appObjDTO = new AppObjDTO();
        
        String wfType = appPrcDetailDTO.getWfType();
        String enterBy = appPrcDetailDTO.getEnterBy();
        
        for (int i=0;i<objectNoArray.length;i++)
        {
            appObjDTO.setWfType(wfType);
            appObjDTO.setEnterBy(enterBy);
            appObjDTO.setObjectNo(objectNoArray[i]);
            appObjDTO.setWfStatus(appPrcDetailDTO.getWfStatus());  // 승인완료
            
            appObjService.callService(appObjDTO);
        }
    }*/
    
    public AppObjService getAppObjService()
    {
        return appObjService;
    }
    public void setAppObjService(AppObjService appObjService)
    {
        this.appObjService = appObjService;
    }

    public void insertDetail(AppPrcDetailDTO appPrcDetailDTO, User user)
    {
        appPrcDetailDAO.insertDetail(appPrcDetailDTO);
    }

    public void updateDetail(AppPrcDetailDTO appPrcDetailDTO, User user)
    {
        appPrcDetailDAO.updateDetail(appPrcDetailDTO);
    }

    public AppPrcDetailDTO findDetail(AppReqCommonDTO appReqCommonDTO)
    {
        // TODO Auto-generated method stub
        return appPrcDetailDAO.findDetail(appReqCommonDTO);
    }
    
	public String checkSeqNum(AppReqCommonDTO appReqCommonDTO, AppPrcDetailDTO appPrcDetailDTO, User user) 
	{
		return appPrcDetailDAO.checkSeqNum(appReqCommonDTO, appPrcDetailDTO);
	}
	
	public String apprSeqFind(AppReqCommonDTO appReqCommonDTO, User user)
	{
		return appPrcDetailDAO.apprSeqFind(appReqCommonDTO, user);
	}
}