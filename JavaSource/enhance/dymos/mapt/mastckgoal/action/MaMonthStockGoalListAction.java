package enhance.dymos.mapt.mastckgoal.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.mapt.mastckgoal.dto.MaMonthStockGoalCommonDTO;
import enhance.dymos.mapt.mastckgoal.form.MaMonthStockGoalListForm;
import enhance.dymos.mapt.mastckgoal.service.MaMonthStockGoalListService;

/**
 * 월별재고목표 - 목록 action
 * @author  kim21017
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/maMonthStockGoalList" name="maMonthStockGoalListForm"
 *                input="/enhance/dymos/mapt/mastckgoal/maMonthStockGoalList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maMonthStockGoalList" path="/enhance/dymos/mapt/mastckgoal/maMonthStockGoalList.jsp"
 *                        redirect="false"
 */
public class MaMonthStockGoalListAction extends AuthAction
{
    /** 조회 */
    public static final int MONTH_STOCK_GOAL_LIST_FIND 		= 1001;
    /** 삭제 */
    public static final int MONTH_STOCK_GOAL_LIST_DELETE 	= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaMonthStockGoalListForm maMonthStockGoalListForm = (MaMonthStockGoalListForm) form;
        
        switch (maMonthStockGoalListForm.getStrutsAction())
        {
            case MaMonthStockGoalListAction.BASE_SET_HEADER:
                setHeader(request, response, maMonthStockGoalListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaMonthStockGoalListAction.MONTH_STOCK_GOAL_LIST_FIND:
                findList(request, response, maMonthStockGoalListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;    
            case MaMonthStockGoalListAction.MONTH_STOCK_GOAL_LIST_DELETE:
            	deleteList(request, maMonthStockGoalListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;       
            case MaMonthStockGoalListAction.BASE_GRID_EXPORT:
            	findList(request, response, maMonthStockGoalListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("maMonthStockGoalList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaMonthStockGoalListForm maMonthStockGoalListForm) throws IOException
    {
        super.setHeader(request, response, maMonthStockGoalListForm.getListId(), maMonthStockGoalListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param maMonthStockGoalListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, MaMonthStockGoalListForm maMonthStockGoalListForm) throws IOException
    {
    	MaMonthStockGoalListService maMonthStockGoalListService = (MaMonthStockGoalListService) getBean("maMonthStockGoalListService");        

    	MaMonthStockGoalCommonDTO maMonthStockGoalCommonDTO = maMonthStockGoalListForm.getMaMonthStockGoalCommonDTO();

    	//comp_no 를 셋팅한다.
    	maMonthStockGoalCommonDTO.setCompNo((getUser(request).getCompNo()));
        
        //리스트를 조회한다.
        List resultList = maMonthStockGoalListService.findList(maMonthStockGoalCommonDTO);

        // 조회한 List 를 form에 셋팅한다.
        super.makeJsonResult(resultList, request, response, maMonthStockGoalListForm.getListId());
    }
    
    /**
     * delete
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param maMonthStockGoalListForm
     * @param request
     */
    private void deleteList(HttpServletRequest request, MaMonthStockGoalListForm maMonthStockGoalListForm) throws Exception
    {
    	MaMonthStockGoalListService maMonthStockGoalListService = (MaMonthStockGoalListService) getBean("maMonthStockGoalListService");        

        String[] deleteRows = maMonthStockGoalListForm.getDeleteRows();          // wcodeId
    	String[] deleteRowsExt = maMonthStockGoalListForm.getDeleteRowsExt();    //yyyymm
        
        maMonthStockGoalListService.deleteList((getUser(request).getCompNo()), deleteRows, deleteRowsExt);
        
        setAjaxStatus(request);
    }
}
