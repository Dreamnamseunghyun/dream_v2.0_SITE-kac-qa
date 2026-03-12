package dream.mgr.ptt.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.mgr.ptt.form.MgrPttSubListForm;
import dream.mgr.ptt.service.MgrPttSubListService;

/**
 * 파티션관리 파티션테이블 목록
 * @author  kim21017
 * @version $Id: MgrPttSubListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/mgrPttSubList" name="mgrPttSubListForm"
 *                input="/dream/mgr/ptt/mgrPttSubList.jsp" scope="request"
 *                validate="false"
 */
public class MgrPttSubListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int MGR_PTT_SUB_LIST_FIND 		= 1001;
    /** 삭제 */
    public static final int MGR_PTT_SUB_LIST_DELETE		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MgrPttSubListForm mgrPttSubListForm = (MgrPttSubListForm) form;
        
        switch (mgrPttSubListForm.getStrutsAction())
        {
        
            case MgrPttSubListAction.MGR_PTT_SUB_LIST_FIND:
                findList(request,response, mgrPttSubListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MgrPttSubListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, mgrPttSubListForm.getListId(), mgrPttSubListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MgrPttSubListAction.MGR_PTT_SUB_LIST_DELETE:
            	deleteList(request,mgrPttSubListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MgrPttSubListAction.BASE_GRID_EXPORT:
            	findList(request,response, mgrPttSubListForm);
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
     * @version $Id: MgrPttSubListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param mgrPttSubListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request,HttpServletResponse response, MgrPttSubListForm mgrPttSubListForm) throws Exception
    {
        MgrPttSubListService mgrPttSubListService = (MgrPttSubListService) getBean("mgrPttSubListService");
        
        List resultList = mgrPttSubListService.findList(mgrPttSubListForm, getUser(request));
        
        super.makeJsonResult(resultList, request, response, mgrPttSubListForm.getListId());
    }
    
    /**
     * delete
     * @author  kim2107
     * @version $Id: MgrPttSubListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param mgrPttSubListForm
     * @throws Exception
     */
    private void deleteList(HttpServletRequest request, MgrPttSubListForm mgrPttSubListForm) throws Exception
    {
    	MgrPttSubListService mgrPttSubListService = (MgrPttSubListService) getBean("mgrPttSubListService");
        
    	mgrPttSubListService.deleteList(mgrPttSubListForm, getUser(request));
    	
    	setAjaxStatus(request);
    }
}