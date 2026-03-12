package enhance.kac.fly.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import common.util.CommonUtil;
import enhance.kac.fly.dto.FlightInsResTrendGraphDTO;
import enhance.kac.fly.form.FlightInsResTrendGraphForm;
import enhance.kac.fly.service.FlightInsResTrendGraphService;
import enhance.kac.pmi.trend.action.KacPmiTrendAction;
import enhance.kac.pmi.trend.dto.KacPmiTrendDTO;
import enhance.kac.pmi.trend.service.KacPmiTrendService;

/**
 *
 * @struts:action path="/flightInsResTrendGraphList" name="flightInsResTrendGraphForm"
 *                input="/enhance/kac/fly/flightInsResTrendGraphList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="flightInsResTrendGraphList" path="/enhance/kac/fly/flightInsResTrendGraphList.jsp"
 *                        redirect="false"
 */

public class FlightInsResTrendGraphAction extends AuthAction
{
    
    public static final int FLY_INS_TREND_FIND          = 8001;
    public static final int AXIS_FIND                   = 8002;
    
    @Override
    protected ActionForward run(ActionMapping mapping, ActionForm form,HttpServletRequest request, HttpServletResponse response)throws Exception
    {
        ActionForward returnActionForward = null;
        FlightInsResTrendGraphForm flightInsResTrendGraphForm = (FlightInsResTrendGraphForm) form;
        
        switch (flightInsResTrendGraphForm.getStrutsAction())
        {
            case FlightInsResTrendGraphAction.FLY_INS_TREND_FIND:
                this.findGraph(request, response, flightInsResTrendGraphForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case FlightInsResTrendGraphAction.AXIS_FIND:
                findAxis(request, flightInsResTrendGraphForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default:
                returnActionForward = mapping.findForward("flightInsResTrendGraphList");
                break;
        }
        
        return returnActionForward;
    }

    private void findGraph(HttpServletRequest request, HttpServletResponse response, FlightInsResTrendGraphForm flightInsResTrendGraphForm) throws IOException
    {
        FlightInsResTrendGraphService flightInsResTrendGraphService = (FlightInsResTrendGraphService) getBean("flightInsResTrendGraphService");
        
        FlightInsResTrendGraphDTO flightInsResTrendGraphDTO = flightInsResTrendGraphForm.getFlightInsResTrendGraphDTO();
        
        List resultList = flightInsResTrendGraphService.findGraph(flightInsResTrendGraphDTO, getUser(request));
        
        CommonUtil.makeJsonResult(resultList, request, response, flightInsResTrendGraphForm.getListId());
    }
    
    private void findAxis(HttpServletRequest request,FlightInsResTrendGraphForm flightInsResTrendGraphForm, HttpServletResponse response) throws IOException
    {
        FlightInsResTrendGraphService flightInsResTrendGraphService = (FlightInsResTrendGraphService) getBean("flightInsResTrendGraphService");
        
        FlightInsResTrendGraphDTO flightInsResTrendGraphDTO = flightInsResTrendGraphForm.getFlightInsResTrendGraphDTO();
        //리스트를 조회한다.
        List resultList = flightInsResTrendGraphService.findAxis(flightInsResTrendGraphDTO, getUser(request));

        super.makeJsonResult(resultList, request, response, flightInsResTrendGraphForm.getListId());
        
    }
    
}
