package enhance.daewoong.kpi.oee.monthly.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.daewoong.kpi.oee.monthly.form.DaewoongKpiOeeMonthlyDetailListForm;
import enhance.daewoong.kpi.oee.monthly.service.DaewoongKpiOeeMonthlyDetailListService;

/**
 * 설비효율(월별) 상세
 * @author  ghlee
 * @version $Id:$
 * @since   1.0
 * @struts:action path="/daewoongKpiOeeMonthlyDetailList" name="daewoongKpiOeeMonthlyDetailListForm"
 *                input="/enhance/daewoong/kpi/oee/monthly/daewoongKpiOeeMonthlyDetailList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/daewoongKpiOeeMonthlyChart" name="daewoongKpiOeeMonthlyDetailListForm"
 *                input="/enhance/daewoong/kpi/oee/monthly/daewoongKpiOeeMonthlyChart.jsp" scope="request"
 *                validate="false"               
 * @struts.action-forward name="daewoongKpiOeeMonthlyDetailList" path="/enhance/daewoong/kpi/oee/monthly/daewoongKpiOeeMonthlyDetailList.jsp"
 *                        redirect="false"
 */
public class DaewoongKpiOeeMonthlyDetailListAction extends AuthAction
{
    public static final int OEE_MONTHLY_DETAIL_LIST_FIND 	= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        DaewoongKpiOeeMonthlyDetailListForm daewoongKpiOeeMonthlyDetailListForm = (DaewoongKpiOeeMonthlyDetailListForm) form;
        switch (daewoongKpiOeeMonthlyDetailListForm.getStrutsAction())
        {
            case DaewoongKpiOeeMonthlyDetailListAction.OEE_MONTHLY_DETAIL_LIST_FIND:
                // 페이지 조회
                this.findDetailList(request, response, daewoongKpiOeeMonthlyDetailListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case DaewoongKpiOeeMonthlyDetailListAction.BASE_SET_HEADER:
                super.setHeader(request, response, daewoongKpiOeeMonthlyDetailListForm.getListId(), daewoongKpiOeeMonthlyDetailListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case DaewoongKpiOeeMonthlyDetailListAction.BASE_GRID_EXPORT:
                findDetailList(request,response, daewoongKpiOeeMonthlyDetailListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 조회 
     * @author ghlee
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param daewoongKpiOeeMonthlyDetailListForm
     */
    private void findDetailList(HttpServletRequest request,HttpServletResponse response, DaewoongKpiOeeMonthlyDetailListForm daewoongKpiOeeMonthlyDetailListForm) throws Exception
    {
        DaewoongKpiOeeMonthlyDetailListService daewoongKpiOeeMonthlyDetailListService = (DaewoongKpiOeeMonthlyDetailListService) getBean("daewoongKpiOeeMonthlyDetailListService");
        
        List resultList = daewoongKpiOeeMonthlyDetailListService.findDetailList(daewoongKpiOeeMonthlyDetailListForm, getUser(request));
        super.makeJsonResult(resultList, request, response, daewoongKpiOeeMonthlyDetailListForm.getListId());
    }
    
}