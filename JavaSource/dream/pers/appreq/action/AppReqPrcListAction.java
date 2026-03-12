package dream.pers.appreq.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.pers.appreq.dto.AppReqPrcCommonDTO;
import dream.pers.appreq.form.AppReqPrcListForm;
import dream.pers.appreq.service.AppReqPrcListService;

/**
 * 결제요청내역 목록 action
 * @author  kim21017
 * @version $Id: AppReqPrcListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/appReqPrcList" name="appReqPrcListForm"
 *                input="/dream/pers/appreq/appReqPrcList.jsp" scope="request"
 *                validate="false"
 */
public class AppReqPrcListAction extends AuthAction
{
    /** 조회 */
    public static final int APP_REQ_PRC_LIST_FIND 		= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        AppReqPrcListForm appReqPrcListForm = (AppReqPrcListForm) form;
        
        switch (appReqPrcListForm.getStrutsAction())
        {
            case AppReqPrcListAction.APP_REQ_PRC_LIST_FIND:
                findApprList(request, appReqPrcListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case AppReqPrcListAction.BASE_SET_HEADER:
                setHeader(request, response, appReqPrcListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case AppReqPrcListAction.BASE_GRID_EXPORT:
            	findApprList(request, appReqPrcListForm, response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }
        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, AppReqPrcListForm appReqPrcListForm) throws IOException
    {
        super.setHeader(request, response, appReqPrcListForm.getListId(), appReqPrcListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: AppReqPrcListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param appReqPrcListForm
     * @throws IOException 
     * @throws Exception
     */
    private void findApprList(HttpServletRequest request, AppReqPrcListForm appReqPrcListForm, HttpServletResponse response,boolean excelExport) throws IOException 
    {
    	AppReqPrcListService appReqPrcListService = (AppReqPrcListService) getBean("appReqPrcListService");        

    	AppReqPrcCommonDTO appReqPrcCommonDTO = appReqPrcListForm.getAppReqPrcCommonDTO();
    	appReqPrcCommonDTO.setCompNo(getUser(request).getCompNo());
    	appReqPrcCommonDTO.setEnterBy(getUser(request).getEmpId());
    	appReqPrcCommonDTO.setIsLoadMaxCount("Y".equals(appReqPrcListForm.getIsLoadMaxCount())?true:false);
        appReqPrcCommonDTO.setFirstRow(appReqPrcListForm.getFirstRow());
        appReqPrcCommonDTO.setOrderBy(appReqPrcListForm.getOrderBy());
        appReqPrcCommonDTO.setDirection(appReqPrcListForm.getDirection());
        //리스트를 조회한다.
        List resultList = appReqPrcListService.findApprList(appReqPrcCommonDTO, getUser(request));
 
        String totalCount = "";
        if(Integer.parseInt(appReqPrcListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = appReqPrcListService.findTotalCount(appReqPrcCommonDTO,getUser(request));

        if(excelExport) super.makeGridExport(resultList, request, response,appReqPrcListForm.getListId(),appReqPrcListForm.getCurrentPageId(), appReqPrcListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
}
