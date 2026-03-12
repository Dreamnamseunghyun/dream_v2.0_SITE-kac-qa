package enhance.dymos.makpi.maiv.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.makpi.maiv.dto.MaIvChartDTO;
import enhance.dymos.makpi.maiv.form.MaIvChartForm;
import enhance.dymos.makpi.maiv.service.MaIvChartService;

/**
 * 교육지표 Action
 * @author  kim21017
 * @version $Id: MaIvChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maIvChart" name="maIvChartForm"
 *                input="/enhance/dymos/makpi/maiv/maIvChart.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maIvChart" path="/enhance/dymos/makpi/maiv/maIvChart.jsp"
 *                        redirect="false"
 */
public class MaIvChartAction extends AuthAction
{
    /** 목록 조회 */
    public static final int LIST_FIND 			= 1001;
    /** 상세 조회 */
    public static final int DETAIL_FIND 		= 1002;
    /** 차트 조회 */
    public static final int CHART_FIND			= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaIvChartForm maIvChartForm = (MaIvChartForm) form;
        
        switch (maIvChartForm.getStrutsAction())
        {
            case MaIvChartAction.LIST_FIND:
                findList(request, maIvChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaIvChartAction.DETAIL_FIND:
                findDetailList(request, maIvChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaIvChartAction.CHART_FIND:
                findChart(request, maIvChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default:
                returnActionForward = mapping.findForward("maIvChart");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: MaIvChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maIvChartForm
     * @param response
     * @throws Exception
     */
    private void findList(HttpServletRequest request, MaIvChartForm maIvChartForm, HttpServletResponse response) throws IOException
    {
    	MaIvChartService maIvChartService = (MaIvChartService) getBean("maIvChartService");        

    	MaIvChartDTO maIvChartDTO = maIvChartForm.getMaIvChartDTO();
    	maIvChartDTO.setCompNo(getUser(request).getCompNo());
    	maIvChartDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maIvChartService.findList(maIvChartDTO);

        super.makeJsonResult(resultList, request, response, maIvChartForm.getListId());
	}
    
    /**
     * detailgrid find
     * @author  kim2107
     * @version $Id: MaIvChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maIvChartForm
     * @param response
     * @throws Exception
     */
    private void findDetailList(HttpServletRequest request, MaIvChartForm maIvChartForm, HttpServletResponse response) throws IOException
    {
    	MaIvChartService maIvChartService = (MaIvChartService) getBean("maIvChartService");        

    	MaIvChartDTO maIvChartDTO = maIvChartForm.getMaIvChartDTO();
    	maIvChartDTO.setCompNo(getUser(request).getCompNo());
    	maIvChartDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maIvChartService.findDetailList(maIvChartDTO);

        super.makeJsonResult(resultList, request, response, maIvChartForm.getListId());
	}
    /**
     * chart find
     * @author  kim2107
     * @version $Id: MaMonMttrChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maMonMttrChartForm
     * @param response
     * @throws Exception
     */
    private void findChart(HttpServletRequest request, MaIvChartForm maIvChartForm, HttpServletResponse response) throws IOException
    {
    	MaIvChartService maIvChartService = (MaIvChartService) getBean("maIvChartService");        

    	MaIvChartDTO maIvChartDTO = maIvChartForm.getMaIvChartDTO();
    	maIvChartDTO.setCompNo(getUser(request).getCompNo());
        //리스트를 조회한다.
        List resultList = maIvChartService.findChart(maIvChartDTO);

        super.makeJsonResult(resultList, request, response, maIvChartForm.getListId());
	}
}
