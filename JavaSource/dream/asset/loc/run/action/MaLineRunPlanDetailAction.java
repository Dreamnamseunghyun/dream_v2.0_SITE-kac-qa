package dream.asset.loc.run.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.loc.run.dto.MaLineRunPlanDetailDTO;
import dream.asset.loc.run.form.MaLineRunPlanDetailForm;
import dream.asset.loc.run.service.MaLineRunPlanDetailService;

/**
 * 라인가동계획 - 상세 action
 * 
 * @author kim21017
 * @version $Id: $
 * @since 1.0
 * @struts:action path="/maLineRunPlanDetail" name="maLineRunPlanDetailForm"
 *                input="/dream/asset/loc/run/maLineRunPlanDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maLineRunPlanDetail" path="/dream/asset/loc/run/maLineRunPlanDetail.jsp"
 *                        redirect="false"
 */
public class MaLineRunPlanDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int LINE_RUN_PLAN_DETAIL_INIT 		= 1001;
    /** 저장 */
    public static final int LINE_RUN_PLAN_DETAIL_INPUT 	= 1002;
    /** 수정 */
    public static final int LINE_RUN_PLAN_DETAIL_UPDATE 	= 1003;
    /** 중복 체크 */
    public static final int LINE_RUN_PLAN_DETAIL_CHECK 	= 1004;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaLineRunPlanDetailForm maLineRunPlanDetailForm = (MaLineRunPlanDetailForm) form;
        
        switch (maLineRunPlanDetailForm.getStrutsAction())
        {
            case MaLineRunPlanDetailAction.LINE_RUN_PLAN_DETAIL_INIT:
                this.findDetail(request, maLineRunPlanDetailForm);
                returnActionForward = mapping.findForward("maLineRunPlanDetail");
                break;
            case MaLineRunPlanDetailAction.LINE_RUN_PLAN_DETAIL_INPUT:
            	insertDetail(maLineRunPlanDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaLineRunPlanDetailAction.LINE_RUN_PLAN_DETAIL_UPDATE:
            	updateDetail(maLineRunPlanDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaLineRunPlanDetailAction.LINE_RUN_PLAN_DETAIL_CHECK:
                validLineRunPlan(maLineRunPlanDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("maLineRunPlanDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 라인가동계획 상세 조회
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param maLineRunPlanDetailForm
     */
    private void findDetail(HttpServletRequest request, MaLineRunPlanDetailForm maLineRunPlanDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaLineRunPlanDetailService maLineRunPlanDetailService = (MaLineRunPlanDetailService)getBean("maLineRunPlanDetailService");

        // GET Parameter
        String lnWrkTimeId = maLineRunPlanDetailForm.getMaLineRunPlanCommonDTO().getLnWrkTimeId();
        
        // 조회된 상세 부분
        MaLineRunPlanDetailDTO maLineRunPlanDetailDTO = maLineRunPlanDetailService.findDetail(getUser(request).getCompNo(), lnWrkTimeId);
        
        // 조회된 상세  셋팅한다.
        maLineRunPlanDetailForm.setMaLineRunPlanDetailDTO(maLineRunPlanDetailDTO);
    }
    
    /**
     * detail insert
     * @author  
     * @version $Id:  $
     * @since   1.0
     * 
     * @param maLineRunPlanDetailForm
     * @param request
     */
    private void insertDetail(MaLineRunPlanDetailForm maLineRunPlanDetailForm, HttpServletRequest request) throws Exception
    {
        MaLineRunPlanDetailService maLineRunPlanDetailService = (MaLineRunPlanDetailService) getBean("maLineRunPlanDetailService");
        
        MaLineRunPlanDetailDTO maLineRunPlanDetailDTO = maLineRunPlanDetailForm.getMaLineRunPlanDetailDTO();
        
        maLineRunPlanDetailDTO.setCompNo((getUser(request).getCompNo()));
        
        maLineRunPlanDetailService.insertDetail(maLineRunPlanDetailDTO);
        
        setAjaxStatus(request);
    }
    
    /**
     * detail update
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maLineRunPlanDetailForm
     * @param request
     */
    private void updateDetail(MaLineRunPlanDetailForm maLineRunPlanDetailForm, HttpServletRequest request) throws Exception
    {
    	MaLineRunPlanDetailService maLineRunPlanDetailService = (MaLineRunPlanDetailService) getBean("maLineRunPlanDetailService");
        
        MaLineRunPlanDetailDTO maLineRunPlanDetailDTO = maLineRunPlanDetailForm.getMaLineRunPlanDetailDTO();
        
        maLineRunPlanDetailDTO.setCompNo((getUser(request).getCompNo()));
        
        maLineRunPlanDetailService.updateDetail(maLineRunPlanDetailDTO);
        
        setAjaxStatus(request);
    }
    
    /**
     * valid no
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maLineRunPlanDetailForm
     * @param request
     */
    private void validLineRunPlan(MaLineRunPlanDetailForm maLineRunPlanDetailForm, HttpServletRequest request) throws Exception
    {
    	MaLineRunPlanDetailService maLineRunPlanDetailService = (MaLineRunPlanDetailService) getBean("maLineRunPlanDetailService");
        
        MaLineRunPlanDetailDTO maLineRunPlanDetailDTO = maLineRunPlanDetailForm.getMaLineRunPlanDetailDTO();
        
        maLineRunPlanDetailDTO.setCompNo((getUser(request).getCompNo()));
        
        String isValid = maLineRunPlanDetailService.validLineRunPlan(maLineRunPlanDetailDTO);
        
        setAjaxDesc(request, isValid);
    }
    
}