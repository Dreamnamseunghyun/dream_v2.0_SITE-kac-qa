package enhance.dymos.makpi.mamonmttr.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.makpi.mamonmttr.dto.MaMonMttrChartDTO;
import enhance.dymos.makpi.mamonmttr.form.MaMonMttrChartForm;
import enhance.dymos.makpi.mamonmttr.service.MaMonMttrChartService;

/**
 * 월간Mttr,Mtbf 지표 Action
 * @author  kim21017
 * @version $Id: MaMonMttrChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maMonMttrChart" name="maMonMttrChartForm"
 *                input="/enhance/dymos/makpi/mamonmttr/maMonMttrChart.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maMonMttrChart" path="/enhance/dymos/makpi/mamonmttr/maMonMttrChart.jsp"
 *                        redirect="false"
 */
public class MaMonMttrChartAction extends AuthAction
{
    /** 조회 */
    public static final int LIST_FIND 				= 1001;
    /** MTTR차트조회 */
    public static final int MTTR_CHART_FIND 		= 1002;
    /** MTBF차트조회 */
    public static final int MTBF_CHART_FIND 		= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaMonMttrChartForm maMonMttrChartForm = (MaMonMttrChartForm) form;
        
        switch (maMonMttrChartForm.getStrutsAction())
        {
            case MaMonMttrChartAction.LIST_FIND:
                findList(request, maMonMttrChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaMonMttrChartAction.MTTR_CHART_FIND:
            	findMttrChart(request, maMonMttrChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
            	break;
            case MaMonMttrChartAction.MTBF_CHART_FIND:
            	findMtbfChart(request, maMonMttrChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
            	break;
            default:
                returnActionForward = mapping.findForward("maMonMttrChart");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: MaMonMttrChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maMonMttrChartForm
     * @param response
     * @throws Exception
     */
    private void findList(HttpServletRequest request, MaMonMttrChartForm maMonMttrChartForm, HttpServletResponse response) throws IOException
    {
    	MaMonMttrChartService maMonMttrChartService = (MaMonMttrChartService) getBean("maMonMttrChartService");        

    	MaMonMttrChartDTO maMonMttrChartDTO = maMonMttrChartForm.getMaMonMttrChartDTO();
    	maMonMttrChartDTO.setCompNo(getUser(request).getCompNo());
    	maMonMttrChartDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maMonMttrChartService.findList(maMonMttrChartDTO);

        super.makeJsonResult(resultList, request, response, maMonMttrChartForm.getListId());
	}
    /**
     * mttr chart find
     * @author  kim2107
     * @version $Id: MaMonMttrChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maMonMttrChartForm
     * @param response
     * @throws Exception
     */
    private void findMttrChart(HttpServletRequest request, MaMonMttrChartForm maMonMttrChartForm, HttpServletResponse response) throws IOException
    {
    	MaMonMttrChartService maMonMttrChartService = (MaMonMttrChartService) getBean("maMonMttrChartService");        

    	MaMonMttrChartDTO maMonMttrChartDTO = maMonMttrChartForm.getMaMonMttrChartDTO();
    	maMonMttrChartDTO.setCompNo(getUser(request).getCompNo());
        //리스트를 조회한다.
        List resultList = maMonMttrChartService.findMttrChart(maMonMttrChartDTO);

        super.makeJsonResult(resultList, request, response, maMonMttrChartForm.getListId());
	}
    /**
     * mtbf chart find
     * @author  kim2107
     * @version $Id: MaMonMttrChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maMonMttrChartForm
     * @param response
     * @throws Exception
     */
    private void findMtbfChart(HttpServletRequest request, MaMonMttrChartForm maMonMttrChartForm, HttpServletResponse response) throws IOException
    {
    	MaMonMttrChartService maMonMttrChartService = (MaMonMttrChartService) getBean("maMonMttrChartService");        

    	MaMonMttrChartDTO maMonMttrChartDTO = maMonMttrChartForm.getMaMonMttrChartDTO();
    	maMonMttrChartDTO.setCompNo(getUser(request).getCompNo());
        //리스트를 조회한다.
        List resultList = maMonMttrChartService.findMtbfChart(maMonMttrChartDTO);

        super.makeJsonResult(resultList, request, response, maMonMttrChartForm.getListId());
	}
}
