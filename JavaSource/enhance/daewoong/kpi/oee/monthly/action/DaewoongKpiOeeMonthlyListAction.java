package enhance.daewoong.kpi.oee.monthly.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.daewoong.kpi.oee.monthly.form.DaewoongKpiOeeMonthlyListForm;
import enhance.daewoong.kpi.oee.monthly.service.DaewoongKpiOeeMonthlyListService;

/**
 * 설비효율(월별)
 * @author  ghlee
 * @version $Id:$
 * @since   1.0
 * @struts:action path="/daewoongKpiOeeMonthlyList" name="daewoongKpiOeeMonthlyListForm"
 *                input="/enhance/daewoong/kpi/oee/monthly/daewoongKpiOeeMonthlyList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="daewoongKpiOeeMonthlyList" path="/enhance/daewoong/kpi/oee/monthly/daewoongKpiOeeMonthlyList.jsp"
 *                        redirect="false"
 */
public class DaewoongKpiOeeMonthlyListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int OEE_MONTHLY_LIST_FIND 			= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        DaewoongKpiOeeMonthlyListForm daewoongKpiOeeMonthlyListForm = (DaewoongKpiOeeMonthlyListForm) form;
        
        switch (daewoongKpiOeeMonthlyListForm.getStrutsAction())
        {
        
            case DaewoongKpiOeeMonthlyListAction.OEE_MONTHLY_LIST_FIND:
                findList(request,response, daewoongKpiOeeMonthlyListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case DaewoongKpiOeeMonthlyListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, daewoongKpiOeeMonthlyListForm.getListId(), daewoongKpiOeeMonthlyListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case DaewoongKpiOeeMonthlyListAction.BASE_GRID_EXPORT:
            	findList(request,response, daewoongKpiOeeMonthlyListForm);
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
     * @author  ghlee
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param daewoongKpiOeeMonthlyListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request,HttpServletResponse response, DaewoongKpiOeeMonthlyListForm daewoongKpiOeeMonthlyListForm) throws Exception
    {
        DaewoongKpiOeeMonthlyListService daewoongKpiOeeMonthlyListService = (DaewoongKpiOeeMonthlyListService) getBean("daewoongKpiOeeMonthlyListService");
        
        List resultList = daewoongKpiOeeMonthlyListService.findList(daewoongKpiOeeMonthlyListForm, getUser(request));
        super.makeJsonResult(resultList, request, response, daewoongKpiOeeMonthlyListForm.getListId());
    }
    
}