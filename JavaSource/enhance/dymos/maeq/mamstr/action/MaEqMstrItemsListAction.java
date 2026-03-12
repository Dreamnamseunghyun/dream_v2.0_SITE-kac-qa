package enhance.dymos.maeq.mamstr.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.dymos.maeq.mamstr.dto.MaEqMstrItemsListDTO;
import enhance.dymos.maeq.mamstr.form.MaEqMstrItemsListForm;
import enhance.dymos.maeq.mamstr.service.MaEqMstrItemsListService;

/**
 * 설비(악세사리) 목록
 * @author  kim21017
 * @version $Id: MaEqMstrItemsListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maEqMstrItemsList" name="maEqMstrItemsListForm"
 *                input="/enhance/dymos/maeq/mamstr/maEqMstrItemsList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maEqMstrItemsList" path="/enhance/dymos/maeq/mamstr/maEqMstrItemsList.jsp"
 *                        redirect="false"
 */
public class MaEqMstrItemsListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EQ_MSTR_ITEMS_LIST_FIND 			= 1001;
    /** 삭제 */
    public static final int EQ_MSTR_ITEMS_LIST_DELETE 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaEqMstrItemsListForm maEqMstrItemsListForm = (MaEqMstrItemsListForm) form;
        
        switch (maEqMstrItemsListForm.getStrutsAction())
        {
        
            case MaEqMstrItemsListAction.EQ_MSTR_ITEMS_LIST_FIND:
                findItemsList(request,response, maEqMstrItemsListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaEqMstrItemsListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, maEqMstrItemsListForm.getListId(), maEqMstrItemsListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaEqMstrItemsListAction.EQ_MSTR_ITEMS_LIST_DELETE:
            	deleteItemsList(request,maEqMstrItemsListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaEqMstrItemsListAction.BASE_GRID_EXPORT:
            	findItemsList(request,response, maEqMstrItemsListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("maEqMstrItemsList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: MaEqMstrItemsListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maEqMstrItemsListForm
     * @throws Exception
     */
    private void findItemsList(HttpServletRequest request,HttpServletResponse response, MaEqMstrItemsListForm maEqMstrItemsListForm) throws Exception
    {
        MaEqMstrItemsListService maEqMstrItemsListService = (MaEqMstrItemsListService) getBean("maEqMstrItemsListService");
        MaEqMstrCommonDTO maEqMstrCommonDTO = maEqMstrItemsListForm.getMaEqMstrCommonDTO();
        MaEqMstrItemsListDTO maEqMstrItemsListDTO = maEqMstrItemsListForm.getMaEqMstrItemsListDTO();
        
        List resultList = maEqMstrItemsListService.findItemsList(maEqMstrCommonDTO, maEqMstrItemsListDTO, getUser(request));
        super.makeJsonResult(resultList, request, response, maEqMstrItemsListForm.getListId());
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: MaEqMstrItemsListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maEqMstrItemsListForm
     * @throws Exception
     */
    private void deleteItemsList(HttpServletRequest request, MaEqMstrItemsListForm maEqMstrItemsListForm) throws Exception
    {
    	MaEqMstrItemsListService maEqMstrItemsListService = (MaEqMstrItemsListService) getBean("maEqMstrItemsListService");
        
    	String[] deleteRows = maEqMstrItemsListForm.getDeleteRows();
    
    	maEqMstrItemsListService.deleteItemsList(deleteRows, getUser(request).getCompNo());
    	
    	setAjaxStatus(request);
    }
}