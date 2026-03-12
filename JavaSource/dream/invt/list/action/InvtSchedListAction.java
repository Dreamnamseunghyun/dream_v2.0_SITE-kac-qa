package dream.invt.list.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.invt.list.dto.InvtSchedListDTO;
import dream.invt.list.dto.InvtCommonDTO;
import dream.invt.list.form.InvtSchedListForm;
import dream.invt.list.service.InvtSchedListService;

/**
 * 감독관 목록
 * @author  kim21017
 * @version $Id: InvtSchedListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/invtSchedList" name="invtSchedListForm"
 *                input="/dream/invt/list/invtSchedList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="invtSchedList" path="/dream/invt/list/invtSchedList.jsp"
 *                        redirect="false"
 */
public class InvtSchedListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int INVTSCHED_LIST_FIND 			= 1001;
    /** 삭제 */
    public static final int INVTSCHED_LIST_DELETE 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        InvtSchedListForm invtSchedListForm = (InvtSchedListForm) form;
        
        switch (invtSchedListForm.getStrutsAction())
        {
            case InvtSchedListAction.INVTSCHED_LIST_FIND:
                findList(request,response, invtSchedListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case InvtSchedListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, invtSchedListForm.getListId(), invtSchedListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case InvtSchedListAction.INVTSCHED_LIST_DELETE:
            	deleteSpecList(request,invtSchedListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case InvtSchedListAction.BASE_GRID_EXPORT:
                findList(request,response, invtSchedListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("invtSchedList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: InvtSchedListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param invtSchedListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request,HttpServletResponse response, InvtSchedListForm invtSchedListForm) throws Exception
    {
        InvtSchedListService invtSchedListService = (InvtSchedListService) getBean("invtSchedListService");
        InvtCommonDTO invtCommonDTO = invtSchedListForm.getInvtCommonDTO();
        InvtSchedListDTO invtSchedListDTO = invtSchedListForm.getInvtSchedListDTO();
        
        List resultList = invtSchedListService.findList(invtCommonDTO, invtSchedListDTO, getUser(request));
        super.makeJsonResult(resultList, request, response, invtSchedListForm.getListId());
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: InvtSchedListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param invtSchedListForm
     * @throws Exception
     */
    private void deleteSpecList(HttpServletRequest request, InvtSchedListForm invtSchedListForm) throws Exception
    {
    	InvtSchedListService invtSchedListService = (InvtSchedListService) getBean("invtSchedListService");
        
    	String[] deleteRows = invtSchedListForm.getDeleteRows();
    
    	invtSchedListService.deleteSpecList(deleteRows, getUser(request).getCompNo());
    	
    	setAjaxStatus(request);
    }
}