package enhance.dymos.makpi.mabmmonth.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.makpi.mabmmonth.dto.MaBmMonthChartDTO;
import enhance.dymos.makpi.mabmmonth.form.MaBmMonthChartForm;
import enhance.dymos.makpi.mabmmonth.service.MaBmMonthChartService;

/**
 * 월간BD Action
 * @author  kim21017
 * @version $Id: MaBmMonthChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maBmMonthChart" name="maBmMonthChartForm"
 *                input="/enhance/dymos/makpi/mabmmonth/maBmMonthChart.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maBmMonthChart" path="/enhance/dymos/makpi/mabmmonth/maBmMonthChart.jsp"
 *                        redirect="false"
 */
public class MaBmMonthChartAction extends AuthAction
{
    /** 월간BD 조회 */
    public static final int PMTREND_LIST_FIND 		= 1001;
    /** 월간BD 차트 조회 */
    public static final int PMTREND_CHART_FIND 		= 1002;
    /** 연간BD 차트 조회 */
    public static final int PMTREND_YEARCHART_FIND  = 1003;
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaBmMonthChartForm maBmMonthChartForm = (MaBmMonthChartForm) form;
        
        switch (maBmMonthChartForm.getStrutsAction())
        {
            case MaBmMonthChartAction.PMTREND_LIST_FIND:
            	findPmList(request, maBmMonthChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaBmMonthChartAction.PMTREND_CHART_FIND:
                findPmChart(request, maBmMonthChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaBmMonthChartAction.PMTREND_YEARCHART_FIND:
                findYearChart(request, maBmMonthChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaBmMonthChartAction.BASE_SET_HEADER:
                setHeader(request, response, maBmMonthChartForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default:
                returnActionForward = mapping.findForward("maBmMonthChart");
                break;
        }

        return returnActionForward;
    }
    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaBmMonthChartForm maBmMonthChartForm) throws IOException
    {
        super.setHeader(request, response, maBmMonthChartForm.getListId(), maBmMonthChartForm.getCurrentPageId()); 
    }
    /**
     * 월간BD 그리드 find
     * @author  kim2107
     * @version $Id: MaBmMonthChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maBmMonthChartForm
     * @param response
     * @throws Exception
     */
    private void findPmList(HttpServletRequest request, MaBmMonthChartForm maBmMonthChartForm, HttpServletResponse response) throws IOException
    {
    	MaBmMonthChartService maBmMonthChartService = (MaBmMonthChartService) getBean("maBmMonthChartService");        

    	MaBmMonthChartDTO maBmMonthChartDTO = maBmMonthChartForm.getMaBmMonthChartDTO();
    	maBmMonthChartDTO.setCompNo(getUser(request).getCompNo());
    	maBmMonthChartDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maBmMonthChartService.findPmList(maBmMonthChartDTO);

        super.makeJsonResult(resultList, request, response, maBmMonthChartForm.getListId());
	}
    
    /**
     * 월간BD 차트 find
     * @author  kim2107
     * @version $Id: MaBmMonthChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maBmMonthChartForm
     * @param response
     * @throws Exception
     */
    private void findPmChart(HttpServletRequest request, MaBmMonthChartForm maBmMonthChartForm, HttpServletResponse response) throws IOException
    {
    	MaBmMonthChartService maBmMonthChartService = (MaBmMonthChartService) getBean("maBmMonthChartService");

    	MaBmMonthChartDTO maBmMonthChartDTO = maBmMonthChartForm.getMaBmMonthChartDTO();
    	maBmMonthChartDTO.setCompNo(getUser(request).getCompNo());
    	maBmMonthChartDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maBmMonthChartService.findPmChart(maBmMonthChartDTO);

        super.makeJsonResult(resultList, request, response, maBmMonthChartForm.getListId());
	}
    
    /**
     * 연간BD 차트 find
     * @author  kim2107
     * @version $Id: MaBmMonthChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maBmMonthChartForm
     * @param response
     * @throws Exception
     */
    private void findYearChart(HttpServletRequest request, MaBmMonthChartForm maBmMonthChartForm, HttpServletResponse response) throws IOException
    {
    	MaBmMonthChartService maBmMonthChartService = (MaBmMonthChartService) getBean("maBmMonthChartService");

    	MaBmMonthChartDTO maBmMonthChartDTO = maBmMonthChartForm.getMaBmMonthChartDTO();
    	maBmMonthChartDTO.setCompNo(getUser(request).getCompNo());
    	maBmMonthChartDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maBmMonthChartService.findYearChart(maBmMonthChartDTO);

        super.makeJsonResult(resultList, request, response, maBmMonthChartForm.getListId());
	}
}
