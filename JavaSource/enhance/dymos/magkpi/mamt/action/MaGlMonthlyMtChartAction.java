package enhance.dymos.magkpi.mamt.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.magkpi.mamt.dto.MaGlMonthlyMtChartDTO;
import enhance.dymos.magkpi.mamt.form.MaGlMonthlyMtChartForm;
import enhance.dymos.magkpi.mamt.service.MaGlMonthlyMtChartService;

/**
 * 글로벌 설비작업현황 Action
 * @author  kim21017
 * @version $Id: MaGlMonthlyMtChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maGlMonthlyMtChart" name="maGlMonthlyMtChartForm"
 *                input="/enhance/dymos/magkpi/mamt/maGlMonthlyMtChart.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maGlMonthlyMtChart" path="/enhance/dymos/magkpi/mamt/maGlMonthlyMtChart.jsp"
 *                        redirect="false"
 */
public class MaGlMonthlyMtChartAction extends AuthAction
{
    /** 조회 */
    public static final int LIST_FIND 		= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaGlMonthlyMtChartForm maGlMonthlyMtChartForm = (MaGlMonthlyMtChartForm) form;
        
        switch (maGlMonthlyMtChartForm.getStrutsAction())
        {
            case MaGlMonthlyMtChartAction.LIST_FIND:
                findList(request, maGlMonthlyMtChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default:
                returnActionForward = mapping.findForward("maGlMonthlyMtChart");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: MaGlMonthlyMtChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maGlMonthlyMtChartForm
     * @param response
     * @throws Exception
     */
    private void findList(HttpServletRequest request, MaGlMonthlyMtChartForm maGlMonthlyMtChartForm, HttpServletResponse response) throws IOException
    {
    	MaGlMonthlyMtChartService maGlMonthlyMtChartService = (MaGlMonthlyMtChartService) getBean("maGlMonthlyMtChartService");        

    	MaGlMonthlyMtChartDTO maGlMonthlyMtChartDTO = maGlMonthlyMtChartForm.getMaGlMonthlyMtChartDTO();
        //리스트를 조회한다.
        List resultList = maGlMonthlyMtChartService.findList(maGlMonthlyMtChartDTO,getUser(request));

        super.makeJsonResult(resultList, request, response, maGlMonthlyMtChartForm.getListId());
	}
    
}
