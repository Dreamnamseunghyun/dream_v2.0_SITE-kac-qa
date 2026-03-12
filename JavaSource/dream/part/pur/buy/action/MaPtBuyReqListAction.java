package dream.part.pur.buy.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.part.pur.buy.dto.MaPtBuyReqHdrCommonDTO;
import dream.part.pur.buy.dto.MaPtBuyReqListDTO;
import dream.part.pur.buy.form.MaPtBuyReqListForm;
import dream.part.pur.buy.service.MaPtBuyReqListService;

/**
 * 구매신청 item  목록
 * @author  kim21017
 * @version $Id: MaPtBuyReqListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maPtBuyReqList" name="maPtBuyReqListForm"
 *                input="/dream/part/pur/buy/maPtBuyReqList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maPtBuyReqList" path="/dream/part/pur/buy/maPtBuyReqList.jsp"
 *                        redirect="false"
 */
public class MaPtBuyReqListAction extends AuthAction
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
        MaPtBuyReqListForm maPtBuyReqListForm = (MaPtBuyReqListForm) form;
        
        switch (maPtBuyReqListForm.getStrutsAction())
        {
            case MaPtBuyReqHdrListAction.BASE_SET_HEADER:
                super.setHeader(request, response, maPtBuyReqListForm.getListId(), maPtBuyReqListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaPtBuyReqListAction.BUY_ITEM_LIST_FIND:
                findItemList(request, response, maPtBuyReqListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaPtBuyReqListAction.BUY_ITEM_LIST_DELETE:
            	deleteItemList(request,maPtBuyReqListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaPtBuyReqListAction.BASE_GRID_EXPORT:
            	findItemList(request,response, maPtBuyReqListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("maPtBuyReqList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: MaPtBuyReqListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maPtBuyReqListForm
     * @throws Exception
     */
    private void findItemList(HttpServletRequest request, HttpServletResponse response, MaPtBuyReqListForm maPtBuyReqListForm) throws Exception
    {
        MaPtBuyReqListService maPtBuyReqListService = (MaPtBuyReqListService) getBean("maPtBuyReqListService");
        MaPtBuyReqHdrCommonDTO maPtBuyReqHdrCommonDTO = maPtBuyReqListForm.getMaPtBuyReqHdrCommonDTO();
        maPtBuyReqHdrCommonDTO.setCompNo(getUser(request).getCompNo());
        MaPtBuyReqListDTO maPtBuyReqListDTO = maPtBuyReqListForm.getMaPtBuyReqListDTO();
        List resultList = maPtBuyReqListService.findItemList(maPtBuyReqHdrCommonDTO, maPtBuyReqListDTO);
        
        super.makeJsonResult(resultList, request, response, maPtBuyReqListForm.getListId());
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: MaPtBuyReqListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maPtBuyReqListForm
     * @throws Exception
     */
    private void deleteItemList(HttpServletRequest request, MaPtBuyReqListForm maPtBuyReqListForm) throws Exception
    {
    	MaPtBuyReqListService maPtBuyReqListService = (MaPtBuyReqListService) getBean("maPtBuyReqListService");
        
    	maPtBuyReqListService.deleteItemList(maPtBuyReqListForm.getDeleteRows(), maPtBuyReqListForm.getDeleteRowsExt());
    	
    	setAjaxStatus(request);
    }
}