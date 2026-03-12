package dream.invt.list.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.invt.list.dto.InvtCommonDTO;
import dream.invt.list.form.InvtPhaseListForm;
import dream.invt.list.service.InvtPhaseListService;


/**
 * 목록
 * @author  kim21017
 * @version $Id: InvtPhaseListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/invtPhaseList" name="invtPhaseListForm"
 *                input="/dream/invt/list/invtPhaseList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="invtPhaseList" path="/dream/invt/list/invtPhaseList.jsp"
 *                        redirect="false"
 */
public class InvtPhaseListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int INVT_PHASE_LIST_FIND 		= 1001;
    /** 삭제 */
    public static final int INVT_PHASE_LIST_DELETE 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        InvtPhaseListForm invtPhaseListForm = (InvtPhaseListForm) form;
        
        switch (invtPhaseListForm.getStrutsAction())
        {
            case InvtListAction.BASE_SET_HEADER:
                super.setHeader(request, response, invtPhaseListForm.getListId(), invtPhaseListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case InvtPhaseListAction.INVT_PHASE_LIST_FIND:
                findList(request, response, invtPhaseListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case InvtPhaseListAction.INVT_PHASE_LIST_DELETE:
            	deleteList(request,invtPhaseListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case InvtPhaseListAction.BASE_GRID_EXPORT:
            	findList(request,response, invtPhaseListForm);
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
     * @version $Id: InvtPhaseListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param invtPhaseListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, InvtPhaseListForm invtPhaseListForm) throws Exception
    {
        InvtPhaseListService invtPhaseListService = (InvtPhaseListService) getBean("invtPhaseListService");
        InvtCommonDTO invtCommonDTO = invtPhaseListForm.getInvtCommonDTO();
        invtCommonDTO.setCompNo(getUser(request).getCompNo());

        List resultList = invtPhaseListService.findList(invtCommonDTO, getUser(request));
        
        super.makeJsonResult(resultList, request, response, invtPhaseListForm.getListId());
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: InvtPhaseListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param invtPhaseListForm
     * @throws Exception
     */
    private void deleteList(HttpServletRequest request, InvtPhaseListForm invtPhaseListForm) throws Exception
    {
    	InvtPhaseListService invtPhaseListService = (InvtPhaseListService) getBean("invtPhaseListService");
        
    	invtPhaseListService.deleteList(invtPhaseListForm.getDeleteRows());
    	
    	setAjaxStatus(request);
    }
}