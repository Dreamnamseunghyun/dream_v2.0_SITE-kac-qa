package enhance.dymos.makpi.mabmmonthline.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.makpi.mabmmonthline.dto.MaBmMonthLineChartDTO;
import enhance.dymos.makpi.mabmmonthline.form.MaBmMonthLineChartForm;
import enhance.dymos.makpi.mabmmonthline.service.MaBmMonthLineChartService;

/**
 * 월간BD Action
 * @author  kim21017
 * @version $Id: MaBmMonthLineChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maBmMonthLineChart" name="maBmMonthLineChartForm"
 *                input="/enhance/dymos/makpi/mabmmonthline/maBmMonthLineChart.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maBmMonthLineChart" path="/enhance/dymos/makpi/mabmmonthline/maBmMonthLineChart.jsp"
 *                        redirect="false"
 */
public class MaBmMonthLineChartAction extends AuthAction
{
    /** 월간BD 조회 */
    public static final int PMTREND_LIST_FIND 		= 1001;
    /** 월간BD 차트 조회 */
    public static final int PMTREND_CHART_FIND 		= 1002;
    /** 연간BD 차트 조회 */
    public static final int PMTREND_YEARCHART_FIND  = 1003;
    /** 월간BD Detail 조회 */
    public static final int PMTREND_DETAIL_FIND 	= 1004;
    /** 월간BD 차트 조회 */
    public static final int PMDAILY_CHART_FIND 		= 1005;
    /** 월간BD Detail 조회 */
    public static final int PMTREND_DAILY_FIND 		= 1006;
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaBmMonthLineChartForm maBmMonthLineChartForm = (MaBmMonthLineChartForm) form;
        
        switch (maBmMonthLineChartForm.getStrutsAction())
        {
            case MaBmMonthLineChartAction.PMTREND_LIST_FIND:
            	findPmList(request, maBmMonthLineChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaBmMonthLineChartAction.PMTREND_CHART_FIND:
                findPmChart(request, maBmMonthLineChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaBmMonthLineChartAction.PMTREND_YEARCHART_FIND:
                findYearChart(request, maBmMonthLineChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaBmMonthLineChartAction.BASE_SET_HEADER:
                setHeader(request, response, maBmMonthLineChartForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaBmMonthLineChartAction.PMTREND_DETAIL_FIND:
            	findDetailList(request, maBmMonthLineChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaBmMonthLineChartAction.PMDAILY_CHART_FIND:
                findDailyChart(request, maBmMonthLineChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaBmMonthLineChartAction.PMTREND_DAILY_FIND:
            	findDailyList(request, maBmMonthLineChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default:
                returnActionForward = mapping.findForward("maBmMonthLineChart");
                break;
        }

        return returnActionForward;
    }
    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaBmMonthLineChartForm maBmMonthLineChartForm) throws IOException
    {
        super.setHeader(request, response, maBmMonthLineChartForm.getListId(), maBmMonthLineChartForm.getCurrentPageId()); 
    }
    /**
     * 월간BD 그리드 find
     * @author  kim2107
     * @version $Id: MaBmMonthLineChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maBmMonthLineChartForm
     * @param response
     * @throws Exception
     */
    private void findPmList(HttpServletRequest request, MaBmMonthLineChartForm maBmMonthLineChartForm, HttpServletResponse response) throws IOException
    {
    	MaBmMonthLineChartService maBmMonthLineChartService = (MaBmMonthLineChartService) getBean("maBmMonthLineChartService");        

    	MaBmMonthLineChartDTO maBmMonthLineChartDTO = maBmMonthLineChartForm.getMaBmMonthLineChartDTO();
    	maBmMonthLineChartDTO.setCompNo(getUser(request).getCompNo());
    	maBmMonthLineChartDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maBmMonthLineChartService.findPmList(maBmMonthLineChartDTO);

        super.makeJsonResult(resultList, request, response, maBmMonthLineChartForm.getListId());
	}
    
    /**
     * 월간BD 차트 find
     * @author  kim2107
     * @version $Id: MaBmMonthLineChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maBmMonthLineChartForm
     * @param response
     * @throws Exception
     */
    private void findPmChart(HttpServletRequest request, MaBmMonthLineChartForm maBmMonthLineChartForm, HttpServletResponse response) throws IOException
    {
    	MaBmMonthLineChartService maBmMonthLineChartService = (MaBmMonthLineChartService) getBean("maBmMonthLineChartService");

    	MaBmMonthLineChartDTO maBmMonthLineChartDTO = maBmMonthLineChartForm.getMaBmMonthLineChartDTO();
    	maBmMonthLineChartDTO.setCompNo(getUser(request).getCompNo());
    	maBmMonthLineChartDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maBmMonthLineChartService.findPmChart(maBmMonthLineChartDTO);

        super.makeJsonResult(resultList, request, response, maBmMonthLineChartForm.getListId());
	}
    
    /**
     * 월간BD 차트 find
     * @author  kim2107
     * @version $Id: MaBmMonthLineChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maBmMonthLineChartForm
     * @param response
     * @throws Exception
     */
    private void findDailyChart(HttpServletRequest request, MaBmMonthLineChartForm maBmMonthLineChartForm, HttpServletResponse response) throws IOException
    {
    	MaBmMonthLineChartService maBmMonthLineChartService = (MaBmMonthLineChartService) getBean("maBmMonthLineChartService");

    	MaBmMonthLineChartDTO maBmMonthLineChartDTO = maBmMonthLineChartForm.getMaBmMonthLineChartDTO();
    	maBmMonthLineChartDTO.setCompNo(getUser(request).getCompNo());
    	maBmMonthLineChartDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maBmMonthLineChartService.findDailyChart(maBmMonthLineChartDTO);

        super.makeJsonResult(resultList, request, response, maBmMonthLineChartForm.getListId());
	}
    
    /**
     * 연간BD 차트 find
     * @author  kim2107
     * @version $Id: MaBmMonthLineChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maBmMonthLineChartForm
     * @param response
     * @throws Exception
     */
    private void findYearChart(HttpServletRequest request, MaBmMonthLineChartForm maBmMonthLineChartForm, HttpServletResponse response) throws IOException
    {
    	MaBmMonthLineChartService maBmMonthLineChartService = (MaBmMonthLineChartService) getBean("maBmMonthLineChartService");

    	MaBmMonthLineChartDTO maBmMonthLineChartDTO = maBmMonthLineChartForm.getMaBmMonthLineChartDTO();
    	maBmMonthLineChartDTO.setCompNo(getUser(request).getCompNo());
    	maBmMonthLineChartDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maBmMonthLineChartService.findYearChart(maBmMonthLineChartDTO);

        super.makeJsonResult(resultList, request, response, maBmMonthLineChartForm.getListId());
	}
    
    /**
     * 월간BD 그리드 find
     * @author  kim2107
     * @version $Id: MaBmMonthLineChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maBmMonthLineChartForm
     * @param response
     * @throws Exception
     */
    private void findDetailList(HttpServletRequest request, MaBmMonthLineChartForm maBmMonthLineChartForm, HttpServletResponse response) throws IOException
    {
    	MaBmMonthLineChartService maBmMonthLineChartService = (MaBmMonthLineChartService) getBean("maBmMonthLineChartService");        

    	MaBmMonthLineChartDTO maBmMonthLineChartDTO = maBmMonthLineChartForm.getMaBmMonthLineChartDTO();
    	maBmMonthLineChartDTO.setCompNo(getUser(request).getCompNo());
    	maBmMonthLineChartDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maBmMonthLineChartService.findDetailList(maBmMonthLineChartDTO);

        super.makeJsonResult(resultList, request, response, maBmMonthLineChartForm.getListId());
	}
    /**
     * 월간BD 그리드 find
     * @author  kim2107
     * @version $Id: MaBmMonthLineChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maBmMonthLineChartForm
     * @param response
     * @throws Exception
     */
    private void findDailyList(HttpServletRequest request, MaBmMonthLineChartForm maBmMonthLineChartForm, HttpServletResponse response) throws IOException
    {
    	MaBmMonthLineChartService maBmMonthLineChartService = (MaBmMonthLineChartService) getBean("maBmMonthLineChartService");        

    	MaBmMonthLineChartDTO maBmMonthLineChartDTO = maBmMonthLineChartForm.getMaBmMonthLineChartDTO();
    	maBmMonthLineChartDTO.setCompNo(getUser(request).getCompNo());
    	maBmMonthLineChartDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maBmMonthLineChartService.findDailyList(maBmMonthLineChartDTO);

        super.makeJsonResult(resultList, request, response, maBmMonthLineChartForm.getListId());
	}
}
