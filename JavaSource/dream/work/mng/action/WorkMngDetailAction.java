package dream.work.mng.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.dto.WorkMngDetailDTO;
import dream.work.mng.form.WorkMngDetailForm;
import dream.work.mng.service.WorkMngDetailService;

/**
 * WorkMng Page - Detail Action
 * 
 * @author hyosung
 * @version $Id: WorkMngDetailAction.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 * @struts:action path="/workMngDetail" name="workMngDetailForm"
 *                input="/dream/work/mng/workMngDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="workMngDetail" path="/dream/work/mng/workMngDetail.jsp"
 *                        redirect="false"
 */
public class WorkMngDetailAction extends AuthAction
{

    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int DETAIL_INIT 		= 1001;
    /** 저장 */
    public static final int DETAIL_INPUT 		= 1002;
    /** 수정 */
    public static final int DETAIL_UPDATE 		= 1003;
    /** 현장생성*/
    public static final int INSERT_FIELD        = 1004;
    /** 일정생성*/
    public static final int PLAN_CREATE         = 1005;
    /** 현장생성유무*/
    public static final int CHECK_VAL           = 1006;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        WorkMngDetailForm workMngDetailForm = (WorkMngDetailForm) form;
        
        switch (workMngDetailForm.getStrutsAction())
        {
            case WorkMngDetailAction.DETAIL_INIT:
                this.findDetail(request, response, workMngDetailForm);
                returnActionForward = mapping.findForward("workMngDetail");
                break;
            case WorkMngDetailAction.DETAIL_INPUT:
            	insertDetail(request, response, workMngDetailForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case WorkMngDetailAction.DETAIL_UPDATE:
            	updateDetail(request, response, workMngDetailForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case WorkMngDetailAction.INSERT_FIELD:
                insertField(request, response, workMngDetailForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case WorkMngDetailAction.PLAN_CREATE:
                planCreate(request, response, workMngDetailForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case WorkMngDetailAction.CHECK_VAL:
                validCheck(workMngDetailForm,request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.findForward("workMngDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * FIND DETAIL
     * @param request
     * @param response
     * @param workMngDetailForm
     * @throws Exception
     */
    private void findDetail(HttpServletRequest request, HttpServletResponse response, WorkMngDetailForm workMngDetailForm) throws Exception 
    {   
    	WorkMngDetailService workMngDetailService = (WorkMngDetailService)getBean("workMngDetailService");
    	
    	WorkMngCommonDTO workMngCommonDTO = workMngDetailForm.getWorkMngCommonDTO(); 
    	workMngCommonDTO.setCompNo(getUser(request).getCompNo());
    	
    	WorkMngDetailDTO workMngDetailDTO = workMngDetailService.findWorkMngDetail(workMngCommonDTO, getUser(request));
    	workMngDetailForm.setWorkMngDetailDTO(workMngDetailDTO);
    }

    /**
     * INSERT DETAIL
     * @param request
     * @param response
     * @param workMngDetailForm
     * @throws Exception
     */
    private void insertDetail(HttpServletRequest request, HttpServletResponse response, WorkMngDetailForm workMngDetailForm) throws Exception
    {
    	WorkMngDetailService workMngDetailService = (WorkMngDetailService)getBean("workMngDetailService");
    	WorkMngDetailDTO  workMngDetailDTO = workMngDetailForm.getWorkMngDetailDTO(); 
    	workMngDetailDTO.setCompNo(getUser(request).getCompNo());
    	
    	workMngDetailService.insertWorkMngDetail(workMngDetailDTO,  getUser(request));
        setAjaxStatus(request);
    }

    /**
     * UPDATE DETAIL
     * @param request
     * @param response
     * @param workMngDetailForm
     * @throws Exception
     */
    private void updateDetail(HttpServletRequest request, HttpServletResponse response, WorkMngDetailForm workMngDetailForm) throws Exception
    {
    	WorkMngDetailService workMngDetailService = (WorkMngDetailService)getBean("workMngDetailService");
    	WorkMngDetailDTO  workMngDetailDTO = workMngDetailForm.getWorkMngDetailDTO();
    	workMngDetailDTO.setCompNo(getUser(request).getCompNo());
    	
    	workMngDetailService.updateWorkMngDetail(workMngDetailDTO,  getUser(request));
        
        setAjaxStatus(request);
    }

    /**
     * INSERT FIELD
     * @param request
     * @param response
     * @param workMngDetailForm
     * @throws Exception
     */
    private void insertField(HttpServletRequest request, HttpServletResponse response, WorkMngDetailForm workMngDetailForm) throws Exception
    {
        WorkMngDetailService workMngDetailService = (WorkMngDetailService)getBean("workMngDetailService");
        WorkMngDetailDTO  workMngDetailDTO = workMngDetailForm.getWorkMngDetailDTO(); 
        workMngDetailDTO.setCompNo(getUser(request).getCompNo());
        
        workMngDetailService.fieldCreate(workMngDetailDTO,  getUser(request));
        setAjaxStatus(request);
    }
    
    /**
     * INSERT FIELD
     * @param request
     * @param response
     * @param workMngDetailForm
     * @throws Exception
     */
    private void planCreate(HttpServletRequest request, HttpServletResponse response, WorkMngDetailForm workMngDetailForm) throws Exception
    {
        WorkMngDetailService workMngDetailService = (WorkMngDetailService)getBean("workMngDetailService");
        WorkMngDetailDTO  workMngDetailDTO = workMngDetailForm.getWorkMngDetailDTO(); 
        workMngDetailDTO.setCompNo(getUser(request).getCompNo());
        
        workMngDetailService.planCreate(workMngDetailDTO,  getUser(request));
        setAjaxStatus(request);
    }
    
    
    
    private void validCheck( WorkMngDetailForm workMngDetailForm, HttpServletRequest request) throws Exception
    {
        WorkMngDetailService workMngDetailService = (WorkMngDetailService) getBean("workMngDetailService");
        WorkMngDetailDTO  workMngDetailDTO = workMngDetailForm.getWorkMngDetailDTO(); 
        workMngDetailDTO.setCompNo(getUser(request).getCompNo());
        String isValid = workMngDetailService.validCheck(workMngDetailDTO, getUser(request));
        setAjaxDesc(request, isValid);
    }
}