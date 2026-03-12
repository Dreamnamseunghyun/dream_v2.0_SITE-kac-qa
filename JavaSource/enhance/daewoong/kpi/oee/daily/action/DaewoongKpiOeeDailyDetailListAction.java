package enhance.daewoong.kpi.oee.daily.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.daewoong.kpi.oee.daily.form.DaewoongKpiOeeDailyDetailListForm;
import enhance.daewoong.kpi.oee.daily.service.DaewoongKpiOeeDailyDetailListService;

/**
 * 설비효율(일별) 상세
 * @author  ghlee
 * @version $Id:$
 * @since   1.0
 * @struts:action path="/daewoongKpiOeeDailyDetailList" name="daewoongKpiOeeDailyDetailListForm"
 *                input="/enhance/daewoong/kpi/oee/daily/daewoongKpiOeeDailyDetailList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/daewoongKpiOeeDailyChart" name="daewoongKpiOeeDailyDetailListForm"
 *                input="/enhance/daewoong/kpi/oee/daily/daewoongKpiOeeDailyChart.jsp" scope="request"
 *                validate="false"               
 * @struts.action-forward name="daewoongKpiOeeDailyDetailList" path="/enhance/daewoong/kpi/oee/daily/daewoongKpiOeeDailyDetailList.jsp"
 *                        redirect="false"
 */
public class DaewoongKpiOeeDailyDetailListAction extends AuthAction
{
    public static final int OEE_DAILY_DETAIL_LIST_FIND 	= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        DaewoongKpiOeeDailyDetailListForm daewoongKpiOeeDailyDetailListForm = (DaewoongKpiOeeDailyDetailListForm) form;
        switch (daewoongKpiOeeDailyDetailListForm.getStrutsAction())
        {
            case DaewoongKpiOeeDailyDetailListAction.OEE_DAILY_DETAIL_LIST_FIND:
                // 페이지 조회
                this.findDetailList(request, response, daewoongKpiOeeDailyDetailListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case DaewoongKpiOeeDailyDetailListAction.BASE_SET_HEADER:
                super.setHeader(request, response, daewoongKpiOeeDailyDetailListForm.getListId(), daewoongKpiOeeDailyDetailListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case DaewoongKpiOeeDailyDetailListAction.BASE_GRID_EXPORT:
                findDetailList(request,response, daewoongKpiOeeDailyDetailListForm);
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
     * @param daewoongKpiOeeDailyDetailListForm
     */
    private void findDetailList(HttpServletRequest request,HttpServletResponse response, DaewoongKpiOeeDailyDetailListForm daewoongKpiOeeDailyDetailListForm) throws Exception
    {
        DaewoongKpiOeeDailyDetailListService daewoongKpiOeeDailyDetailListService = (DaewoongKpiOeeDailyDetailListService) getBean("daewoongKpiOeeDailyDetailListService");
        
        List resultList = daewoongKpiOeeDailyDetailListService.findDetailList(daewoongKpiOeeDailyDetailListForm, getUser(request));
        super.makeJsonResult(resultList, request, response, daewoongKpiOeeDailyDetailListForm.getListId());
    }
    
}