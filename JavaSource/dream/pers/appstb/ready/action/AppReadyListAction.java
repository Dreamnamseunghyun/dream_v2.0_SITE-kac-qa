package dream.pers.appstb.ready.action;

import static common.util.CommonUtil.*;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.invt.list.action.InvtListAction;
import dream.pers.appstb.ready.dto.AppReadyCommonDTO;
import dream.pers.appstb.ready.form.AppReadyListForm;
import dream.pers.appstb.ready.service.AppReadyListService;

/**
 * 결재문서 - 목록 
 * @author  javaworker
 * @version $Id: AppReadyListAction.java,v 1.1 2013/08/30 09:11:16 javaworker Exp $
 * @since   1.0
 * @struts:action path="/appReadyList" name="appReadyListForm"
 *                input="/dream/pers/appstb/ready/appReadyList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/appReadyPopup" name="appReadyListForm"
 *                input="/dream/pers/appstb/ready/appReadyPopup.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="appReadyList" path="/dream/pers/appstb/ready/appReadyList.jsp"
 *                        redirect="false"
 */
public class AppReadyListAction extends AuthAction
{
    /** 조회 */
    public static final int APP_PRC_FIND   = 1001;
    /** 삭제 */
    public static final int APP_PRC_DELETE = 1002;
    
    /** 결제처리 */
    public static final int APP_READY_ACTION = 1003;
    /** 반려처리 */
    public static final int APP_READY_REJECT = 1004;

    public static final int APP_CHECK_BDPOINT = 1005;

    /** 결재처리상태(시스템처리상태) 수정 */
    public static final int UPDATE_PROC_STATUS = 6001;

    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        AppReadyListForm appReadyListForm = (AppReadyListForm) form;
        
        switch (appReadyListForm.getStrutsAction())
        {
            case AppReadyListAction.APP_PRC_DELETE:
                deleteLine(request, appReadyListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case AppReadyListAction.APP_READY_ACTION:
                approveLine(request, appReadyListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case AppReadyListAction.APP_READY_REJECT:
                rejectLine(request, appReadyListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case AppReadyListAction.APP_CHECK_BDPOINT:
                checkBdPoint(request, appReadyListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case AppReadyListAction.APP_PRC_FIND:
                findMasterList(request, appReadyListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case AppReadyListAction.BASE_SET_HEADER:
                super.setHeader(request, response, appReadyListForm.getListId(), appReadyListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case InvtListAction.BASE_GRID_EXPORT:
                findMasterList(request, appReadyListForm, response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case AppReadyListAction.UPDATE_PROC_STATUS:
                updateProcStatus(request, appReadyListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }
        
        return returnActionForward;
    }
    
    /**
     * 반려처리
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param appReadyListForm
     */
    private void rejectLine(HttpServletRequest request, AppReadyListForm appReadyListForm)
    {
        AppReadyListService appReadyListService = (AppReadyListService) getBean("appReadyListService");
        String[] apprusrIds = appReadyListForm.getDeleteRows();    // sheet 내역
        String[] apprlistIds = appReadyListForm.getDeleteRowsExt();

        appReadyListService.rejectLine(apprusrIds,apprlistIds,getUser(request), appReadyListForm.getAppReadyCommonDTO());
        
        setAjaxStatus(request);
    }

    private void checkBdPoint(HttpServletRequest request, AppReadyListForm appReadyListForm)
    {
        AppReadyListService appReadyListService = (AppReadyListService) getBean("appReadyListService");

        String rtnMsg = appReadyListService.checkBdPoint(appReadyListForm.getAppReadyCommonDTO(), getUser(request));

        setAjaxDesc(request, rtnMsg);
    }

    /**
     * 결제처리
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param appReadyListForm
     */
    private void approveLine(HttpServletRequest request, AppReadyListForm appReadyListForm)
    {
        AppReadyListService appReadyListService = (AppReadyListService) getBean("appReadyListService");
        String[] apprusrIds = appReadyListForm.getDeleteRows();    // sheet 내역
        String[] apprlistIds = appReadyListForm.getDeleteRowsExt();

        appReadyListService.approveLine(apprusrIds,apprlistIds,getUser(request), appReadyListForm.getAppReadyCommonDTO());
        
        setAjaxStatus(request);
    }

    private void deleteLine(HttpServletRequest request, AppReadyListForm appReadyListForm)
    {
        AppReadyListService appReadyListService = (AppReadyListService) getBean("appReadyListService");        
        String[] deleteRows = appReadyListForm.getDeleteRows();    // sheet 내역
        
        appReadyListService.deleteLine(deleteRows,getUser(request).getCompNo());
        
        setAjaxStatus(request);
    }

    /**
     * grid find
     * @author  javaworker
     * @version $Id: AppReadyListAction.java,v 1.1 2013/08/30 09:11:16 javaworker Exp $
     * @since   1.0
     * 
     * @param request
     * @param appReadyListForm
     * @throws IOException 
     * @throws Exception
     */
    private void findMasterList(HttpServletRequest request, AppReadyListForm appReadyListForm, HttpServletResponse response,boolean excelExport) throws IOException 
    {
        AppReadyListService appReadyListService = (AppReadyListService) getBean("appReadyListService");        

        AppReadyCommonDTO appReadyCommonDTO = appReadyListForm.getAppReadyCommonDTO();
        appReadyCommonDTO.setCompNo(getUser(request).getCompNo());
        appReadyCommonDTO.setIsLoadMaxCount("Y".equals(appReadyListForm.getIsLoadMaxCount())?true:false);
        appReadyCommonDTO.setFirstRow(appReadyListForm.getFirstRow());
        appReadyCommonDTO.setOrderBy(appReadyListForm.getOrderBy());
        appReadyCommonDTO.setDirection(appReadyListForm.getDirection());
        // 마스터 리스트를 조회한다.
        List resultList = appReadyListService.findAppReadyList(appReadyCommonDTO, getUser(request));
        
        // 조회한 List 를 form에 셋팅한다.
        String totalCount = "";
        if(Integer.parseInt(appReadyListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = appReadyListService.findTotalCount(appReadyCommonDTO,getUser(request));

        if(excelExport) super.makeGridExport(resultList, request, response,appReadyListForm.getListId(),appReadyListForm.getCurrentPageId(), appReadyListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }

    private void updateProcStatus(HttpServletRequest request, AppReadyListForm appReadyListForm)
    {
        AppReadyListService appReadyListService = (AppReadyListService) getBean("appReadyListService");
        AppReadyCommonDTO appReadyCommonDTO = appReadyListForm.getAppReadyCommonDTO();

        appReadyListService.updateZapprProcStatus(appReadyListForm.getDeleteRowsExt(), appReadyCommonDTO, getUser(request));

        setAjaxStatus(request);
    }

}