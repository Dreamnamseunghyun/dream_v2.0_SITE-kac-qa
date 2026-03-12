package dream.pers.appreq.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.pers.appreq.dto.AppReqPrcCommonDTO;
import dream.pers.appreq.dto.AppReqPrcLineListDTO;
import dream.pers.appreq.form.AppReqPrcLineListForm;
import dream.pers.appreq.service.AppReqPrcLineListService;

/**
 * 결재요청목록 결재선  목록
 * @author  kim21017
 * @version $Id: AppReqPrcLineListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/appReqPrcLineList" name="appReqPrcLineListForm"
 *                input="/dream/pers/appreq/appReqPrcLineList.jsp" scope="request"
 *                validate="false"
 */
public class AppReqPrcLineListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int APP_REQ_PRC_LINE_LIST_FIND 			= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        AppReqPrcLineListForm appReqPrcLineListForm = (AppReqPrcLineListForm) form;
        
        switch (appReqPrcLineListForm.getStrutsAction())
        {
            case AppReqPrcLineListAction.BASE_SET_HEADER:
                super.setHeader(request, response, appReqPrcLineListForm.getListId(), appReqPrcLineListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case AppReqPrcLineListAction.APP_REQ_PRC_LINE_LIST_FIND:
                findList(request, response, appReqPrcLineListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case AppReqPrcLineListAction.BASE_GRID_EXPORT:
            	findList(request,response, appReqPrcLineListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: AppReqPrcLineListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param appReqPrcLineListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, AppReqPrcLineListForm appReqPrcLineListForm) throws Exception
    {
        AppReqPrcLineListService appReqPrcLineListService = (AppReqPrcLineListService) getBean("appReqPrcLineListService");
        AppReqPrcCommonDTO appReqPrcCommonDTO = appReqPrcLineListForm.getAppReqPrcCommonDTO();
        AppReqPrcLineListDTO appReqPrcLineListDTO = appReqPrcLineListForm.getAppReqPrcLineListDTO();
        
        List resultList = appReqPrcLineListService.findList(appReqPrcCommonDTO, appReqPrcLineListDTO, getUser(request));
        
        super.makeJsonResult(resultList, request, response, appReqPrcLineListForm.getListId());
    }
}