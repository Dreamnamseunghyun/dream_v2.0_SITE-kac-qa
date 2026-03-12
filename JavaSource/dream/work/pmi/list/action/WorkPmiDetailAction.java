package dream.work.pmi.list.action;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.bean.User;
import common.struts.AuthAction;
import dream.work.pmi.list.dto.WorkPmiCommonDTO;
import dream.work.pmi.list.dto.WorkPmiDetailDTO;
import dream.work.pmi.list.dto.WorkPmiFInsDetailDTO;
import dream.work.pmi.list.form.WorkPmiDetailForm;
import dream.work.pmi.list.service.WorkPmiDetailService;

/**
 * 점검작업 - 상세 action
 * 
 * @author kim2107
 * @version $Id: WorkPmiDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
 * @since 1.0
 * @struts:action path="/workPmiDetail" name="workPmiDetailForm"
 *                input="/dream/work/pmi/list/workPmiDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/workPmiFInsDetail" name="workPmiDetailForm"
 *                input="/dream/work/pmi/list/fins/workPmiFInsDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/workPmiFRegInsDetail" name="workPmiDetailForm"
 *                input="/dream/work/pmi/list/fins/workPmiFRegInsDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/workPmiFRstInsDetail" name="workPmiDetailForm"
 *                input="/dream/work/pmi/list/fins/workPmiFRstInsDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/workPmiFuncInsDetail" name="workPmiDetailForm"
 *                input="/dream/work/pmi/list/funcins/workPmiFuncInsDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/workPmiRadioInsDetail" name="workPmiDetailForm"
 *                input="/dream/work/pmi/list/radioins/workPmiRadioInsDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/workPmiRInsDetail" name="workPmiDetailForm"
 *                input="/dream/work/pmi/list/rins/workPmiRInsDetail.jsp" scope="request"
 *                validate="false"
 */
public class WorkPmiDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int WORK_PMI_DETAIL_INIT 			= 8001;
    /** 결재에서 조회를 하는경우 */
    public static final int WORK_PMI_DETAIL_INIT_RPT		= 8002;
    /** 수정 */
    public static final int WORK_PMI_DETAIL_UPDATE 			= 6003;
    /** 완료 */
    public static final int WORK_PMI_DETAIL_COMPLETE 		= 6004;
    /** 완료 */
    public static final int WORK_PMI_DETAIL_CHECKPOINT 		= 6005;
    /** 확정취소 */
    public static final int WORK_PMI_DETAIL_CANCEL          = 6006;
    /** 유저 lv, 시설 lv 체크 */
    public static final int EQ_LOC_CHECK                    = 1007;
    /** 점검결과 상태가 결재요청 or 결재 중 or 결재완료 인가 체크 */
    public static final int IS_WORK_RESULT_APPR_STATUS_CHECK                = 1009;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        WorkPmiDetailForm workPmiDetailForm = (WorkPmiDetailForm) form;
        String strutsAction = request.getParameter("strutsAction");
        if(strutsAction!="") workPmiDetailForm.setStrutsAction(Integer.parseInt(strutsAction));
        
//        super.updateAudit(workPmiDetailForm.getWorkPmiDetailDTO().getAuditKey()==""?workPmiDetailForm.getWorkPmiCommonDTO().getAuditKey():workPmiDetailForm.getWorkPmiDetailDTO().getAuditKey(), (Map)request.getAttribute("auditMap"), getUser(request));
        
        switch (workPmiDetailForm.getStrutsAction())
        {
            case WorkPmiDetailAction.WORK_PMI_DETAIL_INIT:
            case WorkPmiDetailAction.WORK_PMI_DETAIL_INIT_RPT:
                // 페이지 조회
                this.findDetail(request, workPmiDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case WorkPmiDetailAction.WORK_PMI_DETAIL_UPDATE:
            	updateDetail(workPmiDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case WorkPmiDetailAction.WORK_PMI_DETAIL_COMPLETE:
            	completeDetail(workPmiDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case WorkPmiDetailAction.WORK_PMI_DETAIL_CHECKPOINT:
            	checkPoint(workPmiDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case WorkPmiDetailAction.WORK_PMI_DETAIL_CANCEL:
                cancelComplete(workPmiDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case WorkPmiDetailAction.EQ_LOC_CHECK:
                checkEqLoc(workPmiDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case WorkPmiDetailAction.IS_WORK_RESULT_APPR_STATUS_CHECK:
                valWorkResultApprStatus(workPmiDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    

    /**
     * 작업결과 상세 조회
     * @author kim2107
     * @version $Id: WorkPmiDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workPmiDetailForm
     */
    private void findDetail(HttpServletRequest request, WorkPmiDetailForm workPmiDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	WorkPmiDetailService workPmiDetailService = (WorkPmiDetailService)getBean("workPmiDetailService");

    	WorkPmiCommonDTO workPmiCommonDTO = workPmiDetailForm.getWorkPmiCommonDTO();
    	User user = getUser(request);
    	
        // 비행검사 수검의 경우 점검항목 탭을 제거하고 항목의 판정결과를 상세화면에 보여준다.
        if("FREGINS".equals(workPmiCommonDTO.getSelectedWorkKindType()))
        {
            workPmiDetailForm.setWorkPmiDetailDTO(workPmiDetailService.findDetailWithPoint(workPmiCommonDTO, user));
            
            WorkPmiFInsDetailDTO workPmiFInsDetailDTO = workPmiDetailService.findFRegInsDetail(workPmiCommonDTO, user);
            workPmiDetailForm.setWorkPmiFInsDetailDTO(workPmiFInsDetailDTO);
        }
        else
        {
            workPmiDetailForm.setWorkPmiDetailDTO(workPmiDetailService.findDetail(workPmiCommonDTO, user));
            
            if("FRSTINS".equals(workPmiCommonDTO.getSelectedWorkKindType()))
            {
                WorkPmiFInsDetailDTO workPmiFInsDetailDTO = workPmiDetailService.findFRstInsDetail(workPmiCommonDTO, user);
                workPmiDetailForm.setWorkPmiFInsDetailDTO(workPmiFInsDetailDTO);
            }
        }
    }
    
    /**
     * detail update
     * @author  kim21017
     * @version $Id: WorkPmiDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmiDetailForm
     * @param request
     */
    private void updateDetail(WorkPmiDetailForm workPmiDetailForm, HttpServletRequest request) throws Exception
    {
    	WorkPmiDetailService workPmiDetailService = (WorkPmiDetailService) getBean("workPmiDetailService");
    	WorkPmiDetailDTO workPmiDetailDTO = workPmiDetailForm.getWorkPmiDetailDTO();
    	WorkPmiFInsDetailDTO workPmiFInsDetailDTO = workPmiDetailForm.getWorkPmiFInsDetailDTO();
    	
        workPmiDetailService.updateDetail(workPmiDetailDTO, getUser(request));
        
        if("FREGINS".equals(workPmiDetailDTO.getWorkKind()))
        {
            workPmiDetailService.updateFRegInsDetail(workPmiDetailDTO, workPmiFInsDetailDTO);
        } 
        else if("FRSTINS".equals(workPmiDetailDTO.getWorkKind()))
        {
            workPmiDetailService.updateFRstInsDetail(workPmiDetailDTO, workPmiFInsDetailDTO);
        }
        
        setAjaxStatus(request);
    }
    
    /**
     * detail complete
     * @author  kim21017
     * @version $Id: WorkPmiDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmiDetailForm
     * @param request
     */
    private void completeDetail(WorkPmiDetailForm workPmiDetailForm, HttpServletRequest request) throws Exception
    {
    	WorkPmiDetailService workPmiDetailService = (WorkPmiDetailService) getBean("workPmiDetailService");
        
    	WorkPmiCommonDTO workPmiCommonDTO = workPmiDetailForm.getWorkPmiCommonDTO();
        WorkPmiDetailDTO workPmiDetailDTO = workPmiDetailForm.getWorkPmiDetailDTO();
        
        workPmiDetailDTO.setEnterBy(getUser(request).getUserId());
        workPmiDetailDTO.setCompNo(getUser(request).getCompNo());
        
        workPmiDetailService.completeDetail(workPmiCommonDTO, workPmiDetailDTO,getUser(request),(Map)request.getAttribute("auditMap"));
        
        setAjaxStatus(request);
    }
    
    private void checkPoint(WorkPmiDetailForm workPmiDetailForm, HttpServletRequest request) throws Exception
    {
    	WorkPmiDetailService workPmiDetailService = (WorkPmiDetailService) getBean("workPmiDetailService");
            	
    	WorkPmiDetailDTO workPmiDetailDTO = workPmiDetailForm.getWorkPmiDetailDTO();
    	
    	String isValid = workPmiDetailService.checkPoint(workPmiDetailDTO,getUser(request));
    	
    	setAjaxDesc(request, isValid);
    }
    
    /**
     * detail cancel(확정 취소)
     * @author  nhkim8548
     * @version $Id: WorkPmiDetailAction.java,v 1.0 2018/10/02 01:21:30 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param workPmiDetailForm
     * @param request
     */
    private void cancelComplete(WorkPmiDetailForm workPmiDetailForm, HttpServletRequest request) throws Exception
    {
        WorkPmiDetailService workPmiDetailService = (WorkPmiDetailService) getBean("workPmiDetailService");
        WorkPmiCommonDTO workPmiCommonDTO = workPmiDetailForm.getWorkPmiCommonDTO();
        WorkPmiDetailDTO workPmiDetailDTO = workPmiDetailForm.getWorkPmiDetailDTO();
        
        workPmiDetailDTO.setEnterBy(getUser(request).getUserId());
        workPmiDetailDTO.setCompNo(getUser(request).getCompNo());
        
        workPmiDetailService.cancelComplete(workPmiCommonDTO, workPmiDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    private void checkEqLoc(WorkPmiDetailForm workPmiDetailForm, HttpServletRequest request) throws Exception
    {
        WorkPmiDetailService workPmiDetailService = (WorkPmiDetailService) getBean("workPmiDetailService");
        
        WorkPmiDetailDTO workPmiDetailDTO = workPmiDetailForm.getWorkPmiDetailDTO();
        
        String isValid = workPmiDetailService.checkEqLoc(workPmiDetailDTO, getUser(request));

        setAjaxDesc(request, isValid);
    }
    
    private void valWorkResultApprStatus(WorkPmiDetailForm workPmiDetailForm,HttpServletRequest request)
    {
        WorkPmiDetailService workPmiDetailService = (WorkPmiDetailService)getBean("workPmiDetailService");   
        
        WorkPmiDetailDTO workPmiDetailDTO = workPmiDetailForm.getWorkPmiDetailDTO();
        
        User user = getUser(request);
        
        String rtnMsg = workPmiDetailService.valWorkResultApprStatus(workPmiDetailDTO, user);
        
        setAjaxDesc(request, rtnMsg);
        
    }
}