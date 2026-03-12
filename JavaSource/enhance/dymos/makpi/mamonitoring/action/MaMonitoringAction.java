package enhance.dymos.makpi.mamonitoring.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import common.struts.SuperAuthAction;
import dream.work.cal.womonth.action.MaWoMonthWoListAction;
import dream.work.cal.womonth.form.MaWoMonthWoListForm;
import enhance.dymos.makpi.mamonitoring.action.MaMonitoringAction;
import enhance.dymos.makpi.mamonitoring.dto.MaMonitoringCommonDTO;
import enhance.dymos.makpi.mamonitoring.form.MaMonitoringForm;
import enhance.dymos.makpi.mamonitoring.service.MaMonitoringService;

/**
 * 체코 레포트  action
 * 
 * @author kim2107
 * @version $Id: MaMonitoringAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
 * @since 1.0
 * @struts:action path="/maMonitoring" name="maMonitoringForm"
 *                input="/enhance/dymos/makpi/mamonitoring/maMonitoring.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maMonitorPopup" name="maMonitoringForm"
 *                input="/enhance/dymos/makpi/mamonitoring/maMonitorPopup.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maMonitoring" path="/enhance/dymos/makpi/mamonitoring/maMonitoring.jsp"
 *                        redirect="false"
 * @struts.action-forward name="maMonitorPopup2" path="/enhance/dymos/makpi/mamonitoring/maMonitorPopup2.jsp"
 *                        redirect="false"
 * @struts.action-forward name="maMonitorPopup" path="/enhance/dymos/makpi/mamonitoring/maMonitorPopup.jsp"
 *                        redirect="false"
 * @struts.action-forward name="maMonitorPopup3" path="/enhance/dymos/makpi/mamonitoring/maMonitorPopup3.jsp"
 *                        redirect="false"
* @struts.action-forward name="maMonitorPopup4" path="/enhance/dymos/makpi/mamonitoring/maMonitorPopup4.jsp"
 *                        redirect="false"
 */
public class MaMonitoringAction extends SuperAuthAction
{
    
	/** 월간BD 조회 */
    public static final int PMTREND_LIST_FIND 		= 1001;
    /** 월간BD 차트 조회 */
    public static final int PMTREND_CHART_FIND 		= 1002;
    /** 연간BD 차트 조회 */
    public static final int PMTREND_YEARCHART_FIND  = 1003;
    /** 월간BD Detail 조회 */
    public static final int PMTREND_DETAIL_FIND 	= 1004;
    /** 월간BD Detail 조회 */
    public static final int PMTREND_DETAIL_POPUP 	= 1016;
    /**  조회 */
    public static final int PMTREND_DETAIL_POPUP2 	= 1005;
    /** 조회 */
    public static final int LIST_FIND 				= 1006;
    /** MTTR차트조회 */
    public static final int MTTR_CHART_FIND 		= 1007;
    /** MTBF차트조회 */
    public static final int MTBF_CHART_FIND 		= 1008;
    /** 월간BD Detail 조회 */
    public static final int PMTREND_DETAIL_POPUP3 	= 1009;
    
    //Monitoring3
    /** 조회 */
    public static final int LIST_FIND3 				= 1010;
    /** MTTR차트조회 */
    public static final int DINSP_CHART_FIND 		= 1011;
    /** 조회 */
    public static final int PMW_FIND 				= 1012;
    /** MTTR차트조회 */
    public static final int PMW_CHART_FIND 	        = 1013;
    //Monitoring4
    /** 조회 */
    public static final int PMTREND_DETAIL_POPUP4 	= 1015;
    /** 캘린더조회 */
    public static final int MONTH_WO_FIND 	        = 1014;
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaMonitoringForm maMonitoringForm = (MaMonitoringForm) form;
        
        switch (maMonitoringForm.getStrutsAction())
        {
        case MaMonitoringAction.PMTREND_LIST_FIND:
        	findPmList(request, maMonitoringForm, response);
            returnActionForward = mapping.findForward("jsonPage");
            break;
        case MaMonitoringAction.PMTREND_CHART_FIND:
            findPmChart(request, maMonitoringForm, response);
            returnActionForward = mapping.findForward("jsonPage");
            break;
        case MaMonitoringAction.PMTREND_YEARCHART_FIND:
            findYearChart(request, maMonitoringForm, response);
            returnActionForward = mapping.findForward("jsonPage");
            break;
        case MaMonitoringAction.PMTREND_DETAIL_FIND:
        	findDetailList(request, maMonitoringForm, response);
            returnActionForward = mapping.findForward("jsonPage");
            break;
        case MaMonitoringAction.BASE_SET_HEADER:
            setHeader(request, response, maMonitoringForm);
            returnActionForward = mapping.findForward("jsonPage");
            break;
        case MaMonitoringAction.PMTREND_DETAIL_POPUP:
            returnActionForward = mapping.findForward("maMonitorPopup");
            break;
        case MaMonitoringAction.PMTREND_DETAIL_POPUP2:
            returnActionForward = mapping.findForward("maMonitorPopup2");
            break;
        case MaMonitoringAction.PMTREND_DETAIL_POPUP3:
            returnActionForward = mapping.findForward("maMonitorPopup3");
            break;
        case MaMonitoringAction.PMTREND_DETAIL_POPUP4:
            returnActionForward = mapping.findForward("maMonitorPopup4");
            break;
        case MaMonitoringAction.LIST_FIND:
            findList(request, maMonitoringForm, response);
            returnActionForward = mapping.findForward("jsonPage");
            break;
        case MaMonitoringAction.LIST_FIND3:
            findList3(request, maMonitoringForm, response);
            returnActionForward = mapping.findForward("jsonPage");
            break;
        case MaMonitoringAction.PMW_FIND:
            findPmwList(request, maMonitoringForm, response);
            returnActionForward = mapping.findForward("jsonPage");
            break;
        case MaMonitoringAction.MTTR_CHART_FIND:
        	findMttrChart(request, maMonitoringForm, response);
            returnActionForward = mapping.findForward("jsonPage");
        	break;
        case MaMonitoringAction.MTBF_CHART_FIND:
        	findMtbfChart(request, maMonitoringForm, response);
            returnActionForward = mapping.findForward("jsonPage");
        	break;
        case MaMonitoringAction.DINSP_CHART_FIND:
        	findDinspChart(request, maMonitoringForm, response);
            returnActionForward = mapping.findForward("jsonPage");
        	break;
        case MaMonitoringAction.PMW_CHART_FIND:
        	findPmwChart(request, maMonitoringForm, response);
            returnActionForward = mapping.findForward("jsonPage");
        	break;
        case MaMonitoringAction.MONTH_WO_FIND:
        	findSchedule(request,maMonitoringForm,response);
            returnActionForward = mapping.findForward("ajaxXmlVal");
            break;
        	default:
        		returnActionForward = mapping.getInputForward();
            break;
        }
        return returnActionForward;
    }
    private void setHeader(HttpServletRequest request, HttpServletResponse response, MaMonitoringForm maMonitoringForm) throws IOException
    {
        super.setHeader(request, response, maMonitoringForm.getListId(), maMonitoringForm.getCurrentPageId()); 
    }
    /**
     * 월간BD 그리드 find
     * @author  kim2107
     * @version $Id: MaMonitoringAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maMonitoringForm
     * @param response
     * @throws Exception
     */
    private void findPmList(HttpServletRequest request, MaMonitoringForm maMonitoringForm, HttpServletResponse response) throws IOException
    {
    	MaMonitoringService maMonitoringService = (MaMonitoringService) getBean("maMonitoringService");        

    	MaMonitoringCommonDTO maMonitoringCommonDTO = maMonitoringForm.getMaMonitoringCommonDTO();
    	maMonitoringCommonDTO.setCompNo(getUser(request).getCompNo());
    	maMonitoringCommonDTO.setUserLang(getUser(request).getLangId());
    	maMonitoringCommonDTO.setFilterPlantId(getUser(request).getPlant());
    	
        //리스트를 조회한다.
        List resultList = maMonitoringService.findPmList(maMonitoringCommonDTO);
        super.makeJsonResult(resultList, request, response, maMonitoringForm.getListId());
	}
    
    /**
     * 월간BD 차트 find
     * @author  kim2107
     * @version $Id: MaMonitoringAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maMonitoringForm
     * @param response
     * @throws Exception
     */
    private void findPmChart(HttpServletRequest request, MaMonitoringForm maMonitoringForm, HttpServletResponse response) throws IOException
    {
    	MaMonitoringService maMonitoringService = (MaMonitoringService) getBean("maMonitoringService");

    	MaMonitoringCommonDTO maMonitoringCommonDTO = maMonitoringForm.getMaMonitoringCommonDTO();
    	maMonitoringCommonDTO.setCompNo(getUser(request).getCompNo());
    	maMonitoringCommonDTO.setUserLang(getUser(request).getLangId());
    	maMonitoringCommonDTO.setFilterPlantId(getUser(request).getPlant());
    	
        //리스트를 조회한다.
        List resultList = maMonitoringService.findPmChart(maMonitoringCommonDTO);

        super.makeJsonResult(resultList, request, response, maMonitoringForm.getListId());
	}
    
    /**
     * 연간BD 차트 find
     * @author  kim2107
     * @version $Id: MaMonitoringAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maMonitoringForm
     * @param response
     * @throws Exception
     */
    private void findYearChart(HttpServletRequest request, MaMonitoringForm maMonitoringForm, HttpServletResponse response) throws IOException
    {
    	MaMonitoringService maMonitoringService = (MaMonitoringService) getBean("maMonitoringService");

    	MaMonitoringCommonDTO maMonitoringCommonDTO = maMonitoringForm.getMaMonitoringCommonDTO();
    	maMonitoringCommonDTO.setCompNo(getUser(request).getCompNo());
    	maMonitoringCommonDTO.setUserLang(getUser(request).getLangId());
    	maMonitoringCommonDTO.setFilterPlantId(getUser(request).getPlant());

        //리스트를 조회한다.
        List resultList = maMonitoringService.findYearChart(maMonitoringCommonDTO);

        super.makeJsonResult(resultList, request, response, maMonitoringForm.getListId());
	}
    /**
     * 월간BD 그리드 find
     * @author  kim2107
     * @version $Id: MaMonitoringAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maMonitoringForm
     * @param response
     * @throws Exception
     */
    private void findDetailList(HttpServletRequest request, MaMonitoringForm maMonitoringForm, HttpServletResponse response) throws IOException
    {
    	MaMonitoringService maMonitoringService = (MaMonitoringService) getBean("maMonitoringService");        

    	MaMonitoringCommonDTO maMonitoringCommonDTO = maMonitoringForm.getMaMonitoringCommonDTO();
    	maMonitoringCommonDTO.setCompNo(getUser(request).getCompNo());
    	maMonitoringCommonDTO.setUserLang(getUser(request).getLangId());
    	
        //리스트를 조회한다.
        List resultList = maMonitoringService.findDetailList(maMonitoringCommonDTO);

        super.makeJsonResult(resultList, request, response, maMonitoringForm.getListId());
	}
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: MaMonitoringAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maMonitoringForm
     * @param response
     * @throws Exception
     */
    private void findList(HttpServletRequest request, MaMonitoringForm maMonitoringForm, HttpServletResponse response) throws IOException
    {
    	MaMonitoringService maMonitoringService = (MaMonitoringService) getBean("maMonitoringService");        

    	MaMonitoringCommonDTO maMonitoringCommonDTO = maMonitoringForm.getMaMonitoringCommonDTO();
    	maMonitoringCommonDTO.setCompNo(getUser(request).getCompNo());
    	maMonitoringCommonDTO.setUserLang(getUser(request).getLangId());
    	maMonitoringCommonDTO.setFilterPlantId(getUser(request).getPlant());
    	
        //리스트를 조회한다.
        List resultList = maMonitoringService.findList(maMonitoringCommonDTO);

        super.makeJsonResult(resultList, request, response, maMonitoringForm.getListId());
	}
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: MaMonitoringAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maMonitoringForm
     * @param response
     * @throws Exception
     */
    private void findList3(HttpServletRequest request, MaMonitoringForm maMonitoringForm, HttpServletResponse response) throws Exception
    {
    	MaMonitoringService maMonitoringService = (MaMonitoringService) getBean("maMonitoringService");        

    	MaMonitoringCommonDTO maMonitoringCommonDTO = maMonitoringForm.getMaMonitoringCommonDTO();
    	maMonitoringCommonDTO.setCompNo(getUser(request).getCompNo());
    	maMonitoringCommonDTO.setUserLang(getUser(request).getLangId());
    	maMonitoringCommonDTO.setFilterPlantId(getUser(request).getPlant());
    	
        //리스트를 조회한다.
        List resultList = maMonitoringService.findList3(maMonitoringCommonDTO);

        super.makeJsonResult(resultList, request, response, maMonitoringForm.getListId());
	}
    /**
     * grid find
     * @author  kim2107
     * @version $Id: MaMonitoringAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maMonitoringForm
     * @param response
     * @throws Exception
     */
    private void findPmwList(HttpServletRequest request, MaMonitoringForm maMonitoringForm, HttpServletResponse response) throws Exception
    {
    	MaMonitoringService maMonitoringService = (MaMonitoringService) getBean("maMonitoringService");        

    	MaMonitoringCommonDTO maMonitoringCommonDTO = maMonitoringForm.getMaMonitoringCommonDTO();
    	maMonitoringCommonDTO.setCompNo(getUser(request).getCompNo());
    	maMonitoringCommonDTO.setUserLang(getUser(request).getLangId());
    	maMonitoringCommonDTO.setFilterPlantId(getUser(request).getPlant());
    	
        //리스트를 조회한다.
        List resultList = maMonitoringService.findPmwList(maMonitoringCommonDTO);

        super.makeJsonResult(resultList, request, response, maMonitoringForm.getListId());
	}
    /**
     * mttr chart find
     * @author  kim2107
     * @version $Id: MaMonitoringAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maMonitoringForm
     * @param response
     * @throws Exception
     */
    private void findMttrChart(HttpServletRequest request, MaMonitoringForm maMonitoringForm, HttpServletResponse response) throws IOException
    {
    	MaMonitoringService maMonitoringService = (MaMonitoringService) getBean("maMonitoringService");        

    	MaMonitoringCommonDTO maMonitoringCommonDTO = maMonitoringForm.getMaMonitoringCommonDTO();
    	maMonitoringCommonDTO.setCompNo(getUser(request).getCompNo());
    	maMonitoringCommonDTO.setUserLang(getUser(request).getLangId());
    	maMonitoringCommonDTO.setFilterPlantId(getUser(request).getPlant());
    	
        //리스트를 조회한다.
        List resultList = maMonitoringService.findMttrChart(maMonitoringCommonDTO);

        super.makeJsonResult(resultList, request, response, maMonitoringForm.getListId());
	}
    /**
     * mtbf chart find
     * @author  kim2107
     * @version $Id: MaMonitoringAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maMonitoringForm
     * @param response
     * @throws Exception
     */
    private void findMtbfChart(HttpServletRequest request, MaMonitoringForm maMonitoringForm, HttpServletResponse response) throws IOException
    {
    	MaMonitoringService maMonitoringService = (MaMonitoringService) getBean("maMonitoringService");        

    	MaMonitoringCommonDTO maMonitoringCommonDTO = maMonitoringForm.getMaMonitoringCommonDTO();
    	maMonitoringCommonDTO.setCompNo(getUser(request).getCompNo());
    	maMonitoringCommonDTO.setUserLang(getUser(request).getLangId());
    	maMonitoringCommonDTO.setFilterPlantId(getUser(request).getPlant());
    	
        //리스트를 조회한다.
        List resultList = maMonitoringService.findMtbfChart(maMonitoringCommonDTO);

        super.makeJsonResult(resultList, request, response, maMonitoringForm.getListId());
	}
    
    /**
     * mtbf chart find
     * @author  kim2107
     * @version $Id: MaMonitoringAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maMonitoringForm
     * @param response
     * @throws Exception
     */
    private void findDinspChart(HttpServletRequest request, MaMonitoringForm maMonitoringForm, HttpServletResponse response) throws Exception
    {
    	MaMonitoringService maMonitoringService = (MaMonitoringService) getBean("maMonitoringService");        

    	MaMonitoringCommonDTO maMonitoringCommonDTO = maMonitoringForm.getMaMonitoringCommonDTO();
    	maMonitoringCommonDTO.setCompNo(getUser(request).getCompNo());
    	maMonitoringCommonDTO.setUserLang(getUser(request).getLangId());
    	maMonitoringCommonDTO.setFilterPlantId(getUser(request).getPlant());
    	
        //리스트를 조회한다.
        List resultList = maMonitoringService.findDinspChart(maMonitoringCommonDTO);

        super.makeJsonResult(resultList, request, response, maMonitoringForm.getListId());
	}
    
    /**
     * mtbf chart find
     * @author  kim2107
     * @version $Id: MaMonitoringAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maMonitoringForm
     * @param response
     * @throws Exception
     */
    private void findPmwChart(HttpServletRequest request, MaMonitoringForm maMonitoringForm, HttpServletResponse response) throws Exception
    {
    	MaMonitoringService maMonitoringService = (MaMonitoringService) getBean("maMonitoringService");        

    	MaMonitoringCommonDTO maMonitoringCommonDTO = maMonitoringForm.getMaMonitoringCommonDTO();
    	maMonitoringCommonDTO.setCompNo(getUser(request).getCompNo());
    	maMonitoringCommonDTO.setUserLang(getUser(request).getLangId());
    	maMonitoringCommonDTO.setFilterPlantId(getUser(request).getPlant());
    	
        //리스트를 조회한다.
        List resultList = maMonitoringService.findPmwChart(maMonitoringCommonDTO);

        super.makeJsonResult(resultList, request, response, maMonitoringForm.getListId());
	}
    
    /**
     * schedule find
     * @author  kim2107
     * @version $Id: MaWoMonthWoListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maMonitoringForm
     * @param response
     * @throws Exception
     */
    private void findSchedule(HttpServletRequest request, MaMonitoringForm maMonitoringForm, HttpServletResponse response) throws IOException
    {
    	MaMonitoringService maMonitoringService = (MaMonitoringService) getBean("maMonitoringService");        

    	MaMonitoringCommonDTO maMonitoringCommonDTO = maMonitoringForm.getMaMonitoringCommonDTO();
    	maMonitoringCommonDTO.setCompNo(getUser(request).getCompNo());
        //리스트를 조회한다.
        String[][] resultList = maMonitoringService.findSchedule(maMonitoringCommonDTO);

        setAjaxData(request, resultList);
	}
}