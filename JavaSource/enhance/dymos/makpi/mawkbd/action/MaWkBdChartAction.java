package enhance.dymos.makpi.mawkbd.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.makpi.mawkbd.dto.MaWkBdChartDTO;
import enhance.dymos.makpi.mawkbd.form.MaWkBdChartForm;
import enhance.dymos.makpi.mawkbd.service.MaWkBdChartService;

/**
 * 설비별 BD 현황 지표 Action
 * @author  kim21017
 * @version $Id: MaWkBdChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maWkBdChart" name="maWkBdChartForm"
 *                input="/enhance/dymos/makpi/mawkbd/maWkBdChart.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maWkBdChart" path="/enhance/dymos/makpi/mawkbd/maWkBdChart.jsp"
 *                        redirect="false"
 */
public class MaWkBdChartAction extends AuthAction
{
    /** 조회 */
    public static final int LIST_FIND 				= 1001;
    public static final int CHART_FIND              = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaWkBdChartForm maWkBdChartForm = (MaWkBdChartForm) form;
        
        switch (maWkBdChartForm.getStrutsAction())
        {
            case MaWkBdChartAction.LIST_FIND:
                findList(request, maWkBdChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaWkBdChartAction.CHART_FIND:
                findChartList(request, maWkBdChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default:
                returnActionForward = mapping.findForward("maWkBdChart");
                break;
        }

        return returnActionForward;
    }

    private void findChartList(HttpServletRequest request,  MaWkBdChartForm maWkBdChartForm, HttpServletResponse response) throws IOException
    {
        MaWkBdChartService maWkBdChartService = (MaWkBdChartService) getBean("maWkBdChartService");        

        MaWkBdChartDTO maWkBdChartDTO = maWkBdChartForm.getMaWkBdChartDTO();
        maWkBdChartDTO.setCompNo(getUser(request).getCompNo());
        maWkBdChartDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maWkBdChartService.findChartList(maWkBdChartDTO);

        super.makeJsonResult(resultList, request, response, maWkBdChartForm.getListId());
    }

    /**
     * grid find
     * @author  kim2107
     * @version $Id: MaWkBdChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maWkBdChartForm
     * @param response
     * @throws Exception
     */
    private void findList(HttpServletRequest request, MaWkBdChartForm maWkBdChartForm, HttpServletResponse response) throws IOException
    {
    	MaWkBdChartService maWkBdChartService = (MaWkBdChartService) getBean("maWkBdChartService");        

    	MaWkBdChartDTO maWkBdChartDTO = maWkBdChartForm.getMaWkBdChartDTO();
    	maWkBdChartDTO.setCompNo(getUser(request).getCompNo());
    	maWkBdChartDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maWkBdChartService.findList(maWkBdChartDTO);

        super.makeJsonResult(resultList, request, response, maWkBdChartForm.getListId());
	}
}
