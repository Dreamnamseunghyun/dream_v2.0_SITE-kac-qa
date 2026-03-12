package enhance.dymos.makpi.maeqbd.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.makpi.maeqbd.dto.MaEqBdChartDTO;
import enhance.dymos.makpi.maeqbd.form.MaEqBdChartForm;
import enhance.dymos.makpi.maeqbd.service.MaEqBdChartService;

/**
 * 설비별 BD 현황 지표 Action
 * @author  kim21017
 * @version $Id: MaEqBdChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maEqBdChart" name="maEqBdChartForm"
 *                input="/enhance/dymos/makpi/maeqbd/maEqBdChart.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maEqBdChart" path="/enhance/dymos/makpi/maeqbd/maEqBdChart.jsp"
 *                        redirect="false"
 */
public class MaEqBdChartAction extends AuthAction
{
    /** 조회 */
    public static final int LIST_FIND 				= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaEqBdChartForm maEqBdChartForm = (MaEqBdChartForm) form;
        
        switch (maEqBdChartForm.getStrutsAction())
        {
            case MaEqBdChartAction.BASE_SET_HEADER:
                setHeader(request, response, maEqBdChartForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaEqBdChartAction.LIST_FIND:
                findList(request, maEqBdChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default:
                returnActionForward = mapping.findForward("maEqBdChart");
                break;
        }

        return returnActionForward;
    }
    
    private void setHeader(HttpServletRequest request,HttpServletResponse response, MaEqBdChartForm maEqBdChartForm) throws IOException
    {
        super.setHeader(request, response, maEqBdChartForm.getListId(), maEqBdChartForm.getCurrentPageId()); 
        
    }

    /**
     * grid find
     * @author  kim2107
     * @version $Id: MaEqBdChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maEqBdChartForm
     * @param response
     * @throws Exception
     */
    private void findList(HttpServletRequest request, MaEqBdChartForm maEqBdChartForm, HttpServletResponse response) throws IOException
    {
    	MaEqBdChartService maEqBdChartService = (MaEqBdChartService) getBean("maEqBdChartService");        

    	MaEqBdChartDTO maEqBdChartDTO = maEqBdChartForm.getMaEqBdChartDTO();
    	maEqBdChartDTO.setCompNo(getUser(request).getCompNo());
    	maEqBdChartDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maEqBdChartService.findList(maEqBdChartDTO);

        super.makeJsonResult(resultList, request, response, maEqBdChartForm.getListId());
	}
}
