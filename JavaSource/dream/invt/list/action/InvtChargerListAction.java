package dream.invt.list.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.invt.list.dto.InvtChargerListDTO;
import dream.invt.list.dto.InvtCommonDTO;
import dream.invt.list.form.InvtChargerListForm;
import dream.invt.list.service.InvtChargerListService;

/**
 * 감독관 목록
 * @author  kim21017
 * @version $Id: InvtChargerListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/invtChargerList" name="invtChargerListForm"
 *                input="/dream/invt/list/invtChargerList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="invtChargerList" path="/dream/invt/list/invtChargerList.jsp"
 *                        redirect="false"
 */
public class InvtChargerListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int INVTCHARGER_LIST_FIND 			= 1001;
    /** 삭제 */
    public static final int INVTCHARGER_LIST_DELETE 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        InvtChargerListForm invtChargerListForm = (InvtChargerListForm) form;
        
        switch (invtChargerListForm.getStrutsAction())
        {
            case InvtChargerListAction.INVTCHARGER_LIST_FIND:
                findList(request,response, invtChargerListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case InvtChargerListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, invtChargerListForm.getListId(), invtChargerListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case InvtChargerListAction.INVTCHARGER_LIST_DELETE:
            	deleteSpecList(request,invtChargerListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case InvtChargerListAction.BASE_GRID_EXPORT:
                findList(request,response, invtChargerListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("invtChargerList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: InvtChargerListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param invtChargerListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request,HttpServletResponse response, InvtChargerListForm invtChargerListForm) throws Exception
    {
        InvtChargerListService invtChargerListService = (InvtChargerListService) getBean("invtChargerListService");
        InvtCommonDTO invtCommonDTO = invtChargerListForm.getInvtCommonDTO();
        InvtChargerListDTO invtChargerListDTO = invtChargerListForm.getInvtChargerListDTO();
        
        List resultList = invtChargerListService.findList(invtCommonDTO, invtChargerListDTO, getUser(request));
        super.makeJsonResult(resultList, request, response, invtChargerListForm.getListId());
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: InvtChargerListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param invtChargerListForm
     * @throws Exception
     */
    private void deleteSpecList(HttpServletRequest request, InvtChargerListForm invtChargerListForm) throws Exception
    {
    	InvtChargerListService invtChargerListService = (InvtChargerListService) getBean("invtChargerListService");
        
    	String[] deleteRows = invtChargerListForm.getDeleteRows();
    
    	invtChargerListService.deleteSpecList(deleteRows, getUser(request).getCompNo());
    	
    	setAjaxStatus(request);
    }
}