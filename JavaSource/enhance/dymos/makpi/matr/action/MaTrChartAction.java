package enhance.dymos.makpi.matr.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.makpi.matr.dto.MaTrChartDTO;
import enhance.dymos.makpi.matr.form.MaTrChartForm;
import enhance.dymos.makpi.matr.service.MaTrChartService;

/**
 * 교육지표 Action
 * @author  kim21017
 * @version $Id: MaTrChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maTrChart" name="maTrChartForm"
 *                input="/enhance/dymos/makpi/matr/maTrChart.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maTrChart" path="/enhance/dymos/makpi/matr/maTrChart.jsp"
 *                        redirect="false"
 */
public class MaTrChartAction extends AuthAction
{
    /** 목록 조회 */
    public static final int LIST_FIND 			= 1001;
    /** 상세 조회 */
    public static final int DETAIL_FIND 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaTrChartForm maTrChartForm = (MaTrChartForm) form;
        
        switch (maTrChartForm.getStrutsAction())
        {
            case MaTrChartAction.LIST_FIND:
                findList(request, maTrChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaTrChartAction.DETAIL_FIND:
                findDetailList(request, maTrChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default:
                returnActionForward = mapping.findForward("maTrChart");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: MaTrChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maTrChartForm
     * @param response
     * @throws Exception
     */
    private void findList(HttpServletRequest request, MaTrChartForm maTrChartForm, HttpServletResponse response) throws IOException
    {
    	MaTrChartService maTrChartService = (MaTrChartService) getBean("maTrChartService");        

    	MaTrChartDTO maTrChartDTO = maTrChartForm.getMaTrChartDTO();
    	maTrChartDTO.setCompNo(getUser(request).getCompNo());
    	maTrChartDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maTrChartService.findList(maTrChartDTO);

        super.makeJsonResult(resultList, request, response, maTrChartForm.getListId());
	}
    
    /**
     * detailgrid find
     * @author  kim2107
     * @version $Id: MaTrChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maTrChartForm
     * @param response
     * @throws Exception
     */
    private void findDetailList(HttpServletRequest request, MaTrChartForm maTrChartForm, HttpServletResponse response) throws IOException
    {
    	MaTrChartService maTrChartService = (MaTrChartService) getBean("maTrChartService");        

    	MaTrChartDTO maTrChartDTO = maTrChartForm.getMaTrChartDTO();
    	maTrChartDTO.setCompNo(getUser(request).getCompNo());
    	maTrChartDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maTrChartService.findDetailList(maTrChartDTO,getUser(request));

        super.makeJsonResult(resultList, request, response, maTrChartForm.getListId());
	}
}
