package enhance.daewoong.kpi.oee.daily.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.daewoong.kpi.oee.daily.form.DaewoongKpiOeeDailyListForm;
import enhance.daewoong.kpi.oee.daily.service.DaewoongKpiOeeDailyListService;

/**
 * 설비효율(일별)
 * @author  ghlee
 * @version $Id:$
 * @since   1.0
 * @struts:action path="/daewoongKpiOeeDailyList" name="daewoongKpiOeeDailyListForm"
 *                input="/enhance/daewoong/kpi/oee/daily/daewoongKpiOeeDailyList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="daewoongKpiOeeDailyList" path="/enhance/daewoong/kpi/oee/daily/daewoongKpiOeeDailyList.jsp"
 *                        redirect="false"
 */
public class DaewoongKpiOeeDailyListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int OEE_DAILY_LIST_FIND 			= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        DaewoongKpiOeeDailyListForm daewoongKpiOeeDailyListForm = (DaewoongKpiOeeDailyListForm) form;
        
        switch (daewoongKpiOeeDailyListForm.getStrutsAction())
        {
        
            case DaewoongKpiOeeDailyListAction.OEE_DAILY_LIST_FIND:
                findList(request,response, daewoongKpiOeeDailyListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case DaewoongKpiOeeDailyListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, daewoongKpiOeeDailyListForm.getListId(), daewoongKpiOeeDailyListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case DaewoongKpiOeeDailyListAction.BASE_GRID_EXPORT:
            	findList(request,response, daewoongKpiOeeDailyListForm);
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
     * @param daewoongKpiOeeDailyListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request,HttpServletResponse response, DaewoongKpiOeeDailyListForm daewoongKpiOeeDailyListForm) throws Exception
    {
        DaewoongKpiOeeDailyListService daewoongKpiOeeDailyListService = (DaewoongKpiOeeDailyListService) getBean("daewoongKpiOeeDailyListService");
        
        List resultList = daewoongKpiOeeDailyListService.findList(daewoongKpiOeeDailyListForm, getUser(request));
        super.makeJsonResult(resultList, request, response, daewoongKpiOeeDailyListForm.getListId());
    }
    
}