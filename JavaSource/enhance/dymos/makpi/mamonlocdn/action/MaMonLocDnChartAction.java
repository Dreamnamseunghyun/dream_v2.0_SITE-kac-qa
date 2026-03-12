package enhance.dymos.makpi.mamonlocdn.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.makpi.mamonlocdn.dto.MaMonLocDnChartDTO;
import enhance.dymos.makpi.mamonlocdn.form.MaMonLocDnChartForm;
import enhance.dymos.makpi.mamonlocdn.service.MaMonLocDnChartService;

/**
 * 설비작업현황 Action
 * @author  kim21017
 * @version $Id: MaMonLocDnChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maMonLocDnChart" name="maMonLocDnChartForm"
 *                input="/enhance/dymos/makpi/mamonlocdn/maMonLocDnChart.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maMonLocDnChart" path="/enhance/dymos/makpi/mamonlocdn/maMonLocDnChart.jsp"
 *                        redirect="false"
 */
public class MaMonLocDnChartAction extends AuthAction
{
    /** 조회 */
    public static final int LIST_FIND 		= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaMonLocDnChartForm maMonLocDnChartForm = (MaMonLocDnChartForm) form;
        
        switch (maMonLocDnChartForm.getStrutsAction())
        {
            case MaMonLocDnChartAction.LIST_FIND:
                findList(request, maMonLocDnChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default:
                returnActionForward = mapping.findForward("maMonLocDnChart");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: MaMonLocDnChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maMonLocDnChartForm
     * @param response
     * @throws Exception
     */
    private void findList(HttpServletRequest request, MaMonLocDnChartForm maMonLocDnChartForm, HttpServletResponse response) throws IOException
    {
    	MaMonLocDnChartService maMonLocDnChartService = (MaMonLocDnChartService) getBean("maMonLocDnChartService");        

    	MaMonLocDnChartDTO maMonLocDnChartDTO = maMonLocDnChartForm.getMaMonLocDnChartDTO();
    	maMonLocDnChartDTO.setCompNo(getUser(request).getCompNo());
    	maMonLocDnChartDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maMonLocDnChartService.findList(maMonLocDnChartDTO,getUser(request));

        super.makeJsonResult(resultList, request, response, maMonLocDnChartForm.getListId());
	}
    
}
