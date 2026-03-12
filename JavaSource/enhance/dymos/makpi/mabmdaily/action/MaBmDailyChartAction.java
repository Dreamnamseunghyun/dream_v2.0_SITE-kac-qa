package enhance.dymos.makpi.mabmdaily.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.makpi.mabmdaily.dto.MaBmDailyChartDTO;
import enhance.dymos.makpi.mabmdaily.form.MaBmDailyChartForm;
import enhance.dymos.makpi.mabmdaily.service.MaBmDailyChartService;

/**
 * 일별 BD 지표 Action
 * @author  kim21017
 * @version $Id: MaBmDailyChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maBmDailyChart" name="maBmDailyChartForm"
 *                input="/enhance/dymos/makpi/mabmdaily/maBmDailyChart.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maBmDailyChart" path="/enhance/dymos/makpi/mabmdaily/maBmDailyChart.jsp"
 *                        redirect="false"
 */
public class MaBmDailyChartAction extends AuthAction
{
    /** type 조회 */
    public static final int TYPE_LIST_FIND 			= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaBmDailyChartForm maBmDailyChartForm = (MaBmDailyChartForm) form;
        
        switch (maBmDailyChartForm.getStrutsAction())
        {
            case MaBmDailyChartAction.TYPE_LIST_FIND:
                findTypeList(request, maBmDailyChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default:
                returnActionForward = mapping.findForward("maBmDailyChart");
                break;
        }

        return returnActionForward;
    }
    
    
    /**
     * type grid find
     * @author  kim2107
     * @version $Id: MaBmDailyChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maBmDailyChartForm
     * @param response
     * @throws Exception
     */
    private void findTypeList(HttpServletRequest request, MaBmDailyChartForm maBmDailyChartForm, HttpServletResponse response) throws IOException
    {
    	MaBmDailyChartService maBmDailyChartService = (MaBmDailyChartService) getBean("maBmDailyChartService");        

    	MaBmDailyChartDTO maBmDailyChartDTO = maBmDailyChartForm.getMaBmDailyChartDTO();
    	maBmDailyChartDTO.setCompNo(getUser(request).getCompNo());
    	maBmDailyChartDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maBmDailyChartService.findTypeList(maBmDailyChartDTO);

        super.makeJsonResult(resultList, request, response, maBmDailyChartForm.getListId());
	}
}
