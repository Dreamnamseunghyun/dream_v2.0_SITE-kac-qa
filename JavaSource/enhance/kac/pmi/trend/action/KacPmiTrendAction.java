package enhance.kac.pmi.trend.action;


import java.io.IOException;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.pmi.trend.dto.KacPmiTrendDTO;
import enhance.kac.pmi.trend.form.KacPmiTrendForm;
import enhance.kac.pmi.trend.service.KacPmiTrendService;


/**
 * 최근3개년점검결과추이 - action
 * @author nhkim8548
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/kacPmiTrendList" name="kacPmiTrendForm"
 *                input="/enhance/kac/pmi/trend/kacPmiTrendList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="kacPmiTrendList" path="/enhance/kac/pmi/trend/kacPmiTrendList.jsp"
 *                        redirect="false"
 */
public class KacPmiTrendAction extends AuthAction
{
	/** 조회 */
    public static final int PMI_TREND_CHART_FIND 	      = 8001;
    /** Fusion Chart X 라인 값(날짜) 조회 */
    public static final int PMI_TREND_LINEXAXIS_FIND      = 8002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        KacPmiTrendForm kacPmiTrendForm = (KacPmiTrendForm) form;

        super.updateAudit(kacPmiTrendForm.getKacPmiTrendDTO().getAuditKey(), (Map)request.getAttribute("auditMap"), getUser(request));

        switch (kacPmiTrendForm.getStrutsAction())
        {
        	case KacPmiTrendAction.PMI_TREND_CHART_FIND:
        		 findList(request, kacPmiTrendForm, response);
        		 returnActionForward = mapping.findForward("jsonPage");
        		 break;
        	case KacPmiTrendAction.PMI_TREND_LINEXAXIS_FIND:
                findLineXAxis(request, kacPmiTrendForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacPmiTrendAction.BASE_SET_HEADER:
                setHeader(request, response, kacPmiTrendForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }
        return returnActionForward;
    }
    
	private void setHeader(HttpServletRequest request, HttpServletResponse response, KacPmiTrendForm kacPmiTrendForm) throws IOException 
    {
        super.setHeader(request, response, kacPmiTrendForm.getListId(),kacPmiTrendForm.getCurrentPageId()); 
    }
    
    private void findList(HttpServletRequest request, KacPmiTrendForm kacPmiTrendForm, HttpServletResponse response) throws Exception
    {
        KacPmiTrendService kacPmiTrendService = (KacPmiTrendService) getBean("kacPmiTrendService");    

        KacPmiTrendDTO kacPmiTrendDTO = kacPmiTrendForm.getKacPmiTrendDTO();
        //리스트를 조회한다.
        List resultList = kacPmiTrendService.findPmiTrendChart(kacPmiTrendDTO, getUser(request));

        super.makeJsonResult(resultList, request, response, kacPmiTrendForm.getListId());
	}
    
    private void findLineXAxis(HttpServletRequest request, KacPmiTrendForm kacPmiTrendForm, HttpServletResponse response) throws Exception
    {
        KacPmiTrendService kacPmiTrendService = (KacPmiTrendService) getBean("kacPmiTrendService");    

        KacPmiTrendDTO kacPmiTrendDTO = kacPmiTrendForm.getKacPmiTrendDTO();
        //리스트를 조회한다.
        List resultList = kacPmiTrendService.findLineXAxis(kacPmiTrendDTO, getUser(request));

        super.makeJsonResult(resultList, request, response, kacPmiTrendForm.getListId());
    }
}
