package dream.part.adj.stktake.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.part.adj.stktake.dto.PartAdjStkTakeCommonDTO;
import dream.part.adj.stktake.dto.PartAdjStkTakeListDTO;
import dream.part.adj.stktake.form.PartAdjStkTakeItemListForm;
import dream.part.adj.stktake.service.PartAdjStkTakeItemListService;

/**
 * 구매신청 item  목록
 * @author  kim21017
 * @version $Id: PartAdjStkTakeItemListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/partAdjStkTakeItemList" name="partAdjStkTakeItemListForm"
 *                input="/dream/part/adj/stktake/partAdjStkTakeItemList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="partAdjStkTakeItemList" path="/dream/part/adj/stktake/partAdjStkTakeItemList.jsp"
 *                        redirect="false"
 */
public class PartAdjStkTakeItemListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int BUY_ITEM_LIST_FIND 			= 1001;
    /** 삭제 */
    public static final int BUY_ITEM_LIST_DELETE 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        PartAdjStkTakeItemListForm partAdjStkTakeItemListForm = (PartAdjStkTakeItemListForm) form;
        
        switch (partAdjStkTakeItemListForm.getStrutsAction())
        {
            case PartAdjStkTakeItemListAction.BASE_SET_HEADER:
                super.setHeader(request, response, partAdjStkTakeItemListForm.getListId(), partAdjStkTakeItemListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case PartAdjStkTakeItemListAction.BUY_ITEM_LIST_FIND:
                findItemList(request, response, partAdjStkTakeItemListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case PartAdjStkTakeItemListAction.BUY_ITEM_LIST_DELETE:
            	deleteItemList(request,partAdjStkTakeItemListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case PartAdjStkTakeItemListAction.BASE_GRID_EXPORT:
            	findItemList(request,response, partAdjStkTakeItemListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("partAdjStkTakeItemList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: PartAdjStkTakeItemListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param partAdjStkTakeItemListForm
     * @throws Exception
     */
    private void findItemList(HttpServletRequest request, HttpServletResponse response, PartAdjStkTakeItemListForm partAdjStkTakeItemListForm) throws Exception
    {
        PartAdjStkTakeItemListService partAdjStkTakeItemListService = (PartAdjStkTakeItemListService) getBean("partAdjStkTakeItemListService");
        PartAdjStkTakeCommonDTO partAdjStkTakeCommonDTO = partAdjStkTakeItemListForm.getPartAdjStkTakeCommonDTO();
        partAdjStkTakeCommonDTO.setCompNo(getUser(request).getCompNo());
        PartAdjStkTakeListDTO partAdjStkTakeListDTO = partAdjStkTakeItemListForm.getPartAdjStkTakeListDTO();
        List resultList = partAdjStkTakeItemListService.findItemList(partAdjStkTakeCommonDTO, partAdjStkTakeListDTO, getUser(request));
        
        super.makeJsonResult(resultList, request, response, partAdjStkTakeItemListForm.getListId());
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: PartAdjStkTakeItemListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param partAdjStkTakeItemListForm
     * @throws Exception
     */
    private void deleteItemList(HttpServletRequest request, PartAdjStkTakeItemListForm partAdjStkTakeItemListForm) throws Exception
    {
    	PartAdjStkTakeItemListService partAdjStkTakeItemListService = (PartAdjStkTakeItemListService) getBean("partAdjStkTakeItemListService");
        
    	partAdjStkTakeItemListService.deleteItemList(partAdjStkTakeItemListForm.getDeleteRows(), partAdjStkTakeItemListForm.getDeleteRowsExt());
    	
    	setAjaxStatus(request);
    }
}