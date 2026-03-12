package enhance.dymos.makpi.mayearmttr.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.makpi.mayearmttr.dto.MaYearMttrChartDTO;
import enhance.dymos.makpi.mayearmttr.form.MaYearMttrChartForm;
import enhance.dymos.makpi.mayearmttr.service.MaYearMttrChartService;

/**
 * 연간Mttr,Mtbf지표 Action
 * @author  kim21017
 * @version $Id: MaYearMttrChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maYearMttrChart" name="maYearMttrChartForm"
 *                input="/enhance/dymos/makpi/mayearmttr/maYearMttrChart.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maYearMttrChart" path="/enhance/dymos/makpi/mayearmttr/maYearMttrChart.jsp"
 *                        redirect="false"
 */
public class MaYearMttrChartAction extends AuthAction
{
    /** line 조회 */
    public static final int LINE_LIST_FIND 			= 1001;
    /** mttr 조회 */
    public static final int MTTR_LIST_FIND 			= 1002;
    /** mtbf 조회 */
    public static final int MTBF_LIST_FIND 			= 1003;
    /** MTTR차트조회 */
    public static final int MTTR_CHART_FIND 		= 1004;
    /** MTBF차트조회 */
    public static final int MTBF_CHART_FIND 		= 1005;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaYearMttrChartForm maYearMttrChartForm = (MaYearMttrChartForm) form;
        
        switch (maYearMttrChartForm.getStrutsAction())
        {
            case MaYearMttrChartAction.LINE_LIST_FIND:
                findLineList(request, maYearMttrChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaYearMttrChartAction.MTTR_LIST_FIND:
                findMttrList(request, maYearMttrChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaYearMttrChartAction.MTBF_LIST_FIND:
                findMtbfList(request, maYearMttrChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaYearMttrChartAction.MTTR_CHART_FIND:
            	findMttrChart(request, maYearMttrChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
            	break;
            case MaYearMttrChartAction.MTBF_CHART_FIND:
            	findMtbfChart(request, maYearMttrChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
            	break;
            default:
                returnActionForward = mapping.findForward("maYearMttrChart");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * line grid find
     * @author  kim2107
     * @version $Id: MaYearMttrChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maYearMttrChartForm
     * @param response
     * @throws Exception
     */
    private void findLineList(HttpServletRequest request, MaYearMttrChartForm maYearMttrChartForm, HttpServletResponse response) throws IOException
    {
    	MaYearMttrChartService maYearMttrChartService = (MaYearMttrChartService) getBean("maYearMttrChartService");        

    	MaYearMttrChartDTO maYearMttrChartDTO = maYearMttrChartForm.getMaYearMttrChartDTO();
    	maYearMttrChartDTO.setCompNo(getUser(request).getCompNo());
    	maYearMttrChartDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maYearMttrChartService.findLineList(maYearMttrChartDTO);

        super.makeJsonResult(resultList, request, response, maYearMttrChartForm.getListId());
	}
    
    /**
     * mtbf grid find
     * @author  kim2107
     * @version $Id: MaYearMttrChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maYearMttrChartForm
     * @param response
     * @throws Exception
     */
    private void findMttrList(HttpServletRequest request, MaYearMttrChartForm maYearMttrChartForm, HttpServletResponse response) throws IOException
    {
    	MaYearMttrChartService maYearMttrChartService = (MaYearMttrChartService) getBean("maYearMttrChartService");        

    	MaYearMttrChartDTO maYearMttrChartDTO = maYearMttrChartForm.getMaYearMttrChartDTO();
    	maYearMttrChartDTO.setCompNo(getUser(request).getCompNo());
    	maYearMttrChartDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maYearMttrChartService.findMttrList(maYearMttrChartDTO);

        super.makeJsonResult(resultList, request, response, maYearMttrChartForm.getListId());
	}
    
    /**
     * mtbf grid find
     * @author  kim2107
     * @version $Id: MaYearMttrChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maYearMttrChartForm
     * @param response
     * @throws Exception
     */
    private void findMtbfList(HttpServletRequest request, MaYearMttrChartForm maYearMttrChartForm, HttpServletResponse response) throws IOException
    {
    	MaYearMttrChartService maYearMttrChartService = (MaYearMttrChartService) getBean("maYearMttrChartService");        

    	MaYearMttrChartDTO maYearMttrChartDTO = maYearMttrChartForm.getMaYearMttrChartDTO();
    	maYearMttrChartDTO.setCompNo(getUser(request).getCompNo());
    	maYearMttrChartDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maYearMttrChartService.findMtbfList(maYearMttrChartDTO);

        super.makeJsonResult(resultList, request, response, maYearMttrChartForm.getListId());
	}
    /**
     * mttr chart find
     * @author  kim2107
     * @version $Id: MaYearMttrChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maYearMttrChartForm
     * @param response
     * @throws Exception
     */
    private void findMttrChart(HttpServletRequest request, MaYearMttrChartForm maYearMttrChartForm, HttpServletResponse response) throws IOException
    {
    	MaYearMttrChartService maYearMttrChartService = (MaYearMttrChartService) getBean("maYearMttrChartService");        

    	MaYearMttrChartDTO maYearMttrChartDTO = maYearMttrChartForm.getMaYearMttrChartDTO();
    	maYearMttrChartDTO.setCompNo(getUser(request).getCompNo());
        //리스트를 조회한다.
        List resultList = maYearMttrChartService.findMttrChart(maYearMttrChartDTO);

        super.makeJsonResult(resultList, request, response, maYearMttrChartForm.getListId());
	}
    /**
     * mtbf chart find
     * @author  kim2107
     * @version $Id: MaYearMttrChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maYearMttrChartForm
     * @param response
     * @throws Exception
     */
    private void findMtbfChart(HttpServletRequest request, MaYearMttrChartForm maYearMttrChartForm, HttpServletResponse response) throws IOException
    {
    	MaYearMttrChartService maYearMttrChartService = (MaYearMttrChartService) getBean("maYearMttrChartService");        

    	MaYearMttrChartDTO maYearMttrChartDTO = maYearMttrChartForm.getMaYearMttrChartDTO();
    	maYearMttrChartDTO.setCompNo(getUser(request).getCompNo());
        //리스트를 조회한다.
        List resultList = maYearMttrChartService.findMtbfChart(maYearMttrChartDTO);

        super.makeJsonResult(resultList, request, response, maYearMttrChartForm.getListId());
	}
}
