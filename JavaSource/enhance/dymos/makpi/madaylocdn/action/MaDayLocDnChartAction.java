package enhance.dymos.makpi.madaylocdn.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.makpi.madaylocdn.dto.MaDayLocDnChartDTO;
import enhance.dymos.makpi.madaylocdn.form.MaDayLocDnChartForm;
import enhance.dymos.makpi.madaylocdn.service.MaDayLocDnChartService;

/**
 * 설비작업현황 Action
 * @author  kim21017
 * @version $Id: MaDayLocDnChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maDayLocDnChart" name="maDayLocDnChartForm"
 *                input="/enhance/dymos/makpi/madaylocdn/maDayLocDnChart.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maDayLocDnChart" path="/enhance/dymos/makpi/madaylocdn/maDayLocDnChart.jsp"
 *                        redirect="false"
 */
public class MaDayLocDnChartAction extends AuthAction
{
    /** 라인별 조회 */
    public static final int LN_LIST_FIND 		= 1001;
    /** 설비종류별 조회 */
    public static final int EQ_LIST_FIND 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaDayLocDnChartForm maDayLocDnChartForm = (MaDayLocDnChartForm) form;
        
        switch (maDayLocDnChartForm.getStrutsAction())
        {
            case MaDayLocDnChartAction.LN_LIST_FIND:
                findLnList(request, maDayLocDnChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaDayLocDnChartAction.EQ_LIST_FIND:
                findEqList(request, maDayLocDnChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default:
                returnActionForward = mapping.findForward("maDayLocDnChart");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * lngrid find
     * @author  kim2107
     * @version $Id: MaDayLocDnChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maDayLocDnChartForm
     * @param response
     * @throws Exception
     */
    private void findLnList(HttpServletRequest request, MaDayLocDnChartForm maDayLocDnChartForm, HttpServletResponse response) throws IOException
    {
    	MaDayLocDnChartService maDayLocDnChartService = (MaDayLocDnChartService) getBean("maDayLocDnChartService");        

    	MaDayLocDnChartDTO maDayLocDnChartDTO = maDayLocDnChartForm.getMaDayLocDnChartDTO();
    	maDayLocDnChartDTO.setCompNo(getUser(request).getCompNo());
    	maDayLocDnChartDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maDayLocDnChartService.findLnList(maDayLocDnChartDTO);

        super.makeJsonResult(resultList, request, response, maDayLocDnChartForm.getListId());
	}
    
    /**
     * eqgrid find
     * @author  kim2107
     * @version $Id: MaDayLocDnChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maDayLocDnChartForm
     * @param response
     * @throws Exception
     */
    private void findEqList(HttpServletRequest request, MaDayLocDnChartForm maDayLocDnChartForm, HttpServletResponse response) throws IOException
    {
    	MaDayLocDnChartService maDayLocDnChartService = (MaDayLocDnChartService) getBean("maDayLocDnChartService");        

    	MaDayLocDnChartDTO maDayLocDnChartDTO = maDayLocDnChartForm.getMaDayLocDnChartDTO();
    	maDayLocDnChartDTO.setCompNo(getUser(request).getCompNo());
    	maDayLocDnChartDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maDayLocDnChartService.findEqList(maDayLocDnChartDTO);

        super.makeJsonResult(resultList, request, response, maDayLocDnChartForm.getListId());
	}
}
