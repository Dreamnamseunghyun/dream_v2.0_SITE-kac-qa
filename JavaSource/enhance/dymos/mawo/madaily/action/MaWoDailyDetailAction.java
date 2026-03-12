package enhance.dymos.mawo.madaily.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.mawo.madaily.dto.MaWoDailyCommonDTO;
import enhance.dymos.mawo.madaily.dto.MaWoDailyDetailDTO;
import enhance.dymos.mawo.madaily.form.MaWoDailyDetailForm;
import enhance.dymos.mawo.madaily.service.MaWoDailyDetailService;

/**
 * 일일작업 - 상세 action
 * 
 * @author kim21017
 * @version $Id:$
 * @since 1.0
 * @struts:action path="/maWoDailyDetail" name="maWoDailyDetailForm"
 *                input="/enhance/dymos/mawo/madaily/maWoDailyDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maWoDailyDetail" path="/enhance/dymos/mawo/madaily/maWoDailyDetail.jsp"
 *                        redirect="false"
 */
public class MaWoDailyDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int WO_DAILY_DETAIL_INIT         = 1001;
    /** 수정 */
    public static final int WO_DAILY_DETAIL_UPDATE       = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaWoDailyDetailForm maWoDailyDetailForm = (MaWoDailyDetailForm) form;
        
        switch (maWoDailyDetailForm.getStrutsAction())
        {
            case MaWoDailyDetailAction.WO_DAILY_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, maWoDailyDetailForm);
                returnActionForward = mapping.findForward("maWoDailyDetail");
                break;
            case MaWoDailyDetailAction.WO_DAILY_DETAIL_UPDATE:
            	updateDetail(maWoDailyDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaWoDailyDetailAction.BASE_ACTION_REPORT:
            	findReport(request, maWoDailyDetailForm);
                returnActionForward = mapping.findForward("pdfViewer");
                break;
            default:
                returnActionForward = mapping.findForward("maWoDailyDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     *  상세 조회
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param maWoDailyDetailForm
     */
    private void findDetail(HttpServletRequest request, MaWoDailyDetailForm maWoDailyDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaWoDailyDetailService maWoDailyDetailService = (MaWoDailyDetailService)getBean("maWoDailyDetailService");
    	
    	MaWoDailyCommonDTO maWoDailyCommonDTO = maWoDailyDetailForm.getMaWoDailyCommonDTO();
    	
        // 조회된 상세 부분
        MaWoDailyDetailDTO maWoDailyDetailDTO = maWoDailyDetailService.findDetail(maWoDailyCommonDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        maWoDailyDetailForm.setMaWoDailyDetailDTO(maWoDailyDetailDTO);
    }
    
    /**
     * detail update
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maWoDailyDetailForm
     * @param request
     */
    private void updateDetail(MaWoDailyDetailForm maWoDailyDetailForm, HttpServletRequest request) throws Exception
    {
    	MaWoDailyDetailService maWoDailyDetailService = (MaWoDailyDetailService) getBean("maWoDailyDetailService");
        
        MaWoDailyDetailDTO maWoDailyDetailDTO = maWoDailyDetailForm.getMaWoDailyDetailDTO();
        
        maWoDailyDetailDTO.setCompNo(getUser(request).getCompNo());
        
        maWoDailyDetailService.updateDetail(maWoDailyDetailDTO);
        
        setAjaxStatus(request);
    }
    /**
     * Report 를 조회한다.
     * @param request
     * @param maWoDailyDetailForm
     */
    private void findReport(HttpServletRequest request, MaWoDailyDetailForm maWoDailyDetailForm)
    {
    	MaWoDailyDetailService maWoDailyDetailService = (MaWoDailyDetailService) getBean("maWoDailyDetailService");
        
        MaWoDailyDetailDTO maWoDailyDetailDTO = maWoDailyDetailForm.getMaWoDailyDetailDTO();
        
        maWoDailyDetailDTO.setCompNo(getUser(request).getCompNo());
        maWoDailyDetailDTO.setUserLang(getUser(request).getLangId());
        
        List reportList = maWoDailyDetailService.getReportView(maWoDailyDetailDTO,getUser(request));

        // 조회한 List 를 form에 셋팅한다.
        if ("140".equals(getUser(request).getCompNo())&&"SLP".equals(getUser(request).getPlant())) {
        	request.setAttribute(REPORT_NAME_ATTRIBUTE, "woDailyList_SLP");
        }else{
        	request.setAttribute(REPORT_NAME_ATTRIBUTE, "woDailyList");
        }
        request.setAttribute(REPORT_MAP_ATTRIBUTE, reportList);
    }
    
    
}