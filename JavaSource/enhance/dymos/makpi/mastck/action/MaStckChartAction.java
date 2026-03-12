package enhance.dymos.makpi.mastck.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.makpi.mastck.dto.MaStckChartDTO;
import enhance.dymos.makpi.mastck.form.MaStckChartForm;
import enhance.dymos.makpi.mastck.service.MaStckChartService;

/**
 * 재고지표 Action
 * @author  kim21017
 * @version $Id: MaStckChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maStckChart" name="maStckChartForm"
 *                input="/enhance/dymos/makpi/mastck/maStckChart.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maStckChart" path="/enhance/dymos/makpi/mastck/maStckChart.jsp"
 *                        redirect="false"
 */
public class MaStckChartAction extends AuthAction
{
    /** 목록 조회 */
    public static final int LIST_FIND 			= 1001;
    /** 차트 조회 */
    public static final int CHART_FIND			= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaStckChartForm maStckChartForm = (MaStckChartForm) form;
        
        switch (maStckChartForm.getStrutsAction())
        {
            case MaStckChartAction.LIST_FIND:
                findList(request, maStckChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaStckChartAction.CHART_FIND:
                findChart(request, maStckChartForm, response);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default:
                returnActionForward = mapping.findForward("maStckChart");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: MaStckChartAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maStckChartForm
     * @param response
     * @throws Exception
     */
    private void findList(HttpServletRequest request, MaStckChartForm maStckChartForm, HttpServletResponse response) throws IOException
    {
    	MaStckChartService maStckChartService = (MaStckChartService) getBean("maStckChartService");        

    	MaStckChartDTO maStckChartDTO = maStckChartForm.getMaStckChartDTO();
    	maStckChartDTO.setCompNo(getUser(request).getCompNo());
    	maStckChartDTO.setUserLang(getUser(request).getLangId());
        //리스트를 조회한다.
        List resultList = maStckChartService.findList(maStckChartDTO);

        super.makeJsonResult(resultList, request, response, maStckChartForm.getListId());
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
    private void findChart(HttpServletRequest request, MaStckChartForm maStckChartForm, HttpServletResponse response) throws IOException
    {
    	MaStckChartService maStckChartService = (MaStckChartService) getBean("maStckChartService");        

    	MaStckChartDTO maStckChartDTO = maStckChartForm.getMaStckChartDTO();
    	maStckChartDTO.setCompNo(getUser(request).getCompNo());
        //리스트를 조회한다.
        List resultList = maStckChartService.findChart(maStckChartDTO);

        super.makeJsonResult(resultList, request, response, maStckChartForm.getListId());
	}
}
