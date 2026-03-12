package enhance.dymos.makpi.mabmdailyline.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.makpi.mabmdailyline.dto.MaBmDailyLineChartDTO;
import enhance.dymos.makpi.mabmdailyline.form.MaBmDailyLineChartForm;
import enhance.dymos.makpi.mabmdailyline.service.MaBmDailyLineChartService;

/**
 * 일별BD지표(라인별) Action
 * @author  kim21017
 * @version $Id: MaBmDailyLineChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maBmDailyLineChart" name="maBmDailyLineChartForm"
 *                input="/enhance/dymos/makpi/mabmdailyline/maBmDailyLineChart.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maBmDailyLineChart" path="/enhance/dymos/makpi/mabmdailyline/maBmDailyLineChart.jsp"
 *                        redirect="false"
 */
public class MaBmDailyLineChartAction extends AuthAction
{
    /** line 조회 */
    public static final int LINE_LIST_FIND 			= 1001;
    /** type 조회 */
    public static final int TYPE_LIST_FIND 			= 1002;
    /** top3 조회 */
    public static final int TOP_LIST_FIND 			= 1003;
    /** top3차트조회 */
    public static final int TOP_CHART_FIND 			= 1004;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaBmDailyLineChartForm maBmDailyLineChartForm = (MaBmDailyLineChartForm) form;
        
        switch (maBmDailyLineChartForm.getStrutsAction())
        {
            case MaBmDailyLineChartAction.LINE_LIST_FIND:
                findLineList(request, maBmDailyLineChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaBmDailyLineChartAction.TYPE_LIST_FIND:
                findTypeList(request, maBmDailyLineChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaBmDailyLineChartAction.TOP_LIST_FIND:
                findTopList(request, maBmDailyLineChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaBmDailyLineChartAction.TOP_CHART_FIND:
            	findTopChart(request, maBmDailyLineChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
            	break;
            default:
                returnActionForward = mapping.findForward("maBmDailyLineChart");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * line grid find
     * @author  kim2107
     * @version $Id: MaBmDailyLineChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maBmDailyLineChartForm
     * @param response
     * @throws Exception
     */
    private void findLineList(HttpServletRequest request, MaBmDailyLineChartForm maBmDailyLineChartForm, HttpServletResponse response) throws IOException
    {
    	MaBmDailyLineChartService maBmDailyLineChartService = (MaBmDailyLineChartService) getBean("maBmDailyLineChartService");        

    	MaBmDailyLineChartDTO maBmDailyLineChartDTO = maBmDailyLineChartForm.getMaBmDailyLineChartDTO();
    	maBmDailyLineChartDTO.setCompNo(getUser(request).getCompNo());
    	maBmDailyLineChartDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maBmDailyLineChartService.findLineList(maBmDailyLineChartDTO);

        super.makeJsonResult(resultList, request, response, maBmDailyLineChartForm.getListId());
	}
    
    /**
     * type grid find
     * @author  kim2107
     * @version $Id: MaBmDailyLineChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maBmDailyLineChartForm
     * @param response
     * @throws Exception
     */
    private void findTypeList(HttpServletRequest request, MaBmDailyLineChartForm maBmDailyLineChartForm, HttpServletResponse response) throws IOException
    {
    	MaBmDailyLineChartService maBmDailyLineChartService = (MaBmDailyLineChartService) getBean("maBmDailyLineChartService");        

    	MaBmDailyLineChartDTO maBmDailyLineChartDTO = maBmDailyLineChartForm.getMaBmDailyLineChartDTO();
    	maBmDailyLineChartDTO.setCompNo(getUser(request).getCompNo());
    	maBmDailyLineChartDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maBmDailyLineChartService.findTypeList(maBmDailyLineChartDTO);

        super.makeJsonResult(resultList, request, response, maBmDailyLineChartForm.getListId());
	}
    
    /**
     * top3 grid find
     * @author  kim2107
     * @version $Id: MaBmDailyLineChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maBmDailyLineChartForm
     * @param response
     * @throws Exception
     */
    private void findTopList(HttpServletRequest request, MaBmDailyLineChartForm maBmDailyLineChartForm, HttpServletResponse response) throws IOException
    {
    	MaBmDailyLineChartService maBmDailyLineChartService = (MaBmDailyLineChartService) getBean("maBmDailyLineChartService");        

    	MaBmDailyLineChartDTO maBmDailyLineChartDTO = maBmDailyLineChartForm.getMaBmDailyLineChartDTO();
    	maBmDailyLineChartDTO.setCompNo(getUser(request).getCompNo());
    	maBmDailyLineChartDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maBmDailyLineChartService.findTopList(maBmDailyLineChartDTO);

        super.makeJsonResult(resultList, request, response, maBmDailyLineChartForm.getListId());
	}
    /**
     * top3 chart find
     * @author  kim2107
     * @version $Id: MaBmDailyLineChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maBmDailyLineChartForm
     * @param response
     * @throws Exception
     */
    private void findTopChart(HttpServletRequest request, MaBmDailyLineChartForm maBmDailyLineChartForm, HttpServletResponse response) throws IOException
    {
    	MaBmDailyLineChartService maBmDailyLineChartService = (MaBmDailyLineChartService) getBean("maBmDailyLineChartService");        

    	MaBmDailyLineChartDTO maBmDailyLineChartDTO = maBmDailyLineChartForm.getMaBmDailyLineChartDTO();
    	maBmDailyLineChartDTO.setCompNo(getUser(request).getCompNo());
    	maBmDailyLineChartDTO.setUserLang(getUser(request).getUserId());
        //리스트를 조회한다.
        List resultList = maBmDailyLineChartService.findTopChart(maBmDailyLineChartDTO);

        super.makeJsonResult(resultList, request, response, maBmDailyLineChartForm.getListId());
	}
}
