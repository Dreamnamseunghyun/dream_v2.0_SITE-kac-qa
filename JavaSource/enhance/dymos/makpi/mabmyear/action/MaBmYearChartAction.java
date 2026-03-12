package enhance.dymos.makpi.mabmyear.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.makpi.mabmyear.dto.MaBmYearChartDTO;
import enhance.dymos.makpi.mabmyear.form.MaBmYearChartForm;
import enhance.dymos.makpi.mabmyear.service.MaBmYearChartService;

/**
 * 예방점검경향분석 Action
 * @author  kim21017
 * @version $Id: MaBmYearChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maBmYearChart" name="maBmYearChartForm"
 *                input="/enhance/dymos/makpi/mabmyear/maBmYearChart.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maBmYearChart" path="/enhance/dymos/makpi/mabmyear/maBmYearChart.jsp"
 *                        redirect="false"
 */
public class MaBmYearChartAction extends AuthAction
{
    /** BD Time 조회 */
    public static final int PMTREND_LIST_FIND 		= 1001;
    /** 예방점검경향분석 차트 조회 */
    public static final int PMTREND_CHART_FIND 		= 1002;
    /** BD Rate 조회 */
    public static final int BMRATE_LIST_FIND 		= 1003;
    

    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaBmYearChartForm maBmYearChartForm = (MaBmYearChartForm) form;
        
        switch (maBmYearChartForm.getStrutsAction())
        {
            case MaBmYearChartAction.PMTREND_LIST_FIND:
            	findPmList(request, maBmYearChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaBmYearChartAction.BMRATE_LIST_FIND:
            	findRateList(request, maBmYearChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaBmYearChartAction.PMTREND_CHART_FIND:
                findPmChart(request, maBmYearChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaBmYearChartAction.BASE_SET_HEADER:
                setHeader(request, response, maBmYearChartForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default:
                returnActionForward = mapping.findForward("maBmYearChart");
                break;
        }

        return returnActionForward;
    }
    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaBmYearChartForm maBmYearChartForm) throws IOException
    {
        super.setHeader(request, response, maBmYearChartForm.getListId(), maBmYearChartForm.getCurrentPageId()); 
    }
    /**
     * BD Time Grid find
     * @author  kim2107
     * @version $Id: MaBmYearChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maBmYearChartForm
     * @param response
     * @throws Exception
     */
    private void findPmList(HttpServletRequest request, MaBmYearChartForm maBmYearChartForm, HttpServletResponse response) throws IOException
    {
    	MaBmYearChartService maBmYearChartService = (MaBmYearChartService) getBean("maBmYearChartService");        

    	MaBmYearChartDTO maBmYearChartDTO = maBmYearChartForm.getMaBmYearChartDTO();
    	maBmYearChartDTO.setCompNo(getUser(request).getCompNo());
    	maBmYearChartDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maBmYearChartService.findPmList(maBmYearChartDTO);

        super.makeJsonResult(resultList, request, response, maBmYearChartForm.getListId());
	}
    
    /**
     * BD Time Grid find
     * @author  kim2107
     * @version $Id: MaBmYearChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maBmYearChartForm
     * @param response
     * @throws Exception
     */
    private void findRateList(HttpServletRequest request, MaBmYearChartForm maBmYearChartForm, HttpServletResponse response) throws IOException
    {
    	MaBmYearChartService maBmYearChartService = (MaBmYearChartService) getBean("maBmYearChartService");        

    	MaBmYearChartDTO maBmYearChartDTO = maBmYearChartForm.getMaBmYearChartDTO();
    	maBmYearChartDTO.setCompNo(getUser(request).getCompNo());
    	maBmYearChartDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maBmYearChartService.findRateList(maBmYearChartDTO);

        super.makeJsonResult(resultList, request, response, maBmYearChartForm.getListId());
	}
    /**
     * 예방점검경향분석 차트 find
     * @author  kim2107
     * @version $Id: MaBmYearChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maBmYearChartForm
     * @param response
     * @throws Exception
     */
    private void findPmChart(HttpServletRequest request, MaBmYearChartForm maBmYearChartForm, HttpServletResponse response) throws IOException
    {
    	MaBmYearChartService maBmYearChartService = (MaBmYearChartService) getBean("maBmYearChartService");

    	MaBmYearChartDTO maBmYearChartDTO = maBmYearChartForm.getMaBmYearChartDTO();
    	maBmYearChartDTO.setCompNo(getUser(request).getCompNo());
    	maBmYearChartDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maBmYearChartService.findPmChart(maBmYearChartDTO);

        super.makeJsonResult(resultList, request, response, maBmYearChartForm.getListId());
	}
}
