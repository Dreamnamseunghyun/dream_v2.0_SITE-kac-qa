package dream.work.pmi.func.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.comm.revision.form.CommRevForm;
import dream.comm.revision.service.CommRevService;
import dream.work.pmi.func.dto.WorkPmiFuncUserCommonDTO;
import dream.work.pmi.func.dto.WorkPmiFuncUserDetailDTO;
import dream.work.pmi.func.form.WorkPmiFuncUserDetailForm;
import dream.work.pmi.func.service.WorkPmiFuncUserDetailService;

/**
 * WorkPmiFuncUser Page - Detail Action
 * 
 * @author hyosung
 * @version $Id: WorkPmiFuncUserDetailAction.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 * @struts:action path="/workPmiFuncUserDetail" name="workPmiFuncUserDetailForm"
 *                input="/dream/work/pmi/func/workPmiFuncUserDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="workPmiFuncUserDetail" path="/dream/work/pmi/func/workPmiFuncUserDetail.jsp"
 *                        redirect="false"
 */
public class WorkPmiFuncUserDetailAction extends AuthAction
{

    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int DETAIL_INIT 		= 1001;
    /** 저장 */
    public static final int DETAIL_INPUT 		= 1002;
    /** 수정 */
    public static final int DETAIL_UPDATE 		= 1003;
    /** 시설위치 조회 */
    public static final int VAL_EQLOC 			= 2001;

    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        WorkPmiFuncUserDetailForm workPmiFuncUserDetailForm = (WorkPmiFuncUserDetailForm) form;
        
        switch (workPmiFuncUserDetailForm.getStrutsAction())
        {
            case WorkPmiFuncUserDetailAction.DETAIL_INIT:
                this.findDetail(request, response, workPmiFuncUserDetailForm);
                returnActionForward = mapping.findForward("workPmiFuncUserDetail");
                break;
            case WorkPmiFuncUserDetailAction.DETAIL_INPUT:
            	insertDetail(request, response, workPmiFuncUserDetailForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case WorkPmiFuncUserDetailAction.DETAIL_UPDATE:
            	updateDetail(request, response, workPmiFuncUserDetailForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case WorkPmiFuncUserDetailAction.VAL_EQLOC:
            	valEqloc(request, response, workPmiFuncUserDetailForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    /**
     * FIND DETAIL
     * @param request
     * @param response
     * @param workPmiFuncUserDetailForm
     * @throws Exception
     */
    private void findDetail(HttpServletRequest request, HttpServletResponse response, WorkPmiFuncUserDetailForm workPmiFuncUserDetailForm) throws Exception 
    {   
    	WorkPmiFuncUserDetailService workPmiFuncUserDetailService = (WorkPmiFuncUserDetailService)getBean("workPmiFuncUserDetailService");
    	
    	WorkPmiFuncUserCommonDTO workPmiFuncUserCommonDTO = workPmiFuncUserDetailForm.getWorkPmiFuncUserCommonDTO(); 
    	workPmiFuncUserCommonDTO.setCompNo(getUser(request).getCompNo());
    	
    	WorkPmiFuncUserDetailDTO workPmiFuncUserDetailDTO = workPmiFuncUserDetailService.findWorkPmiFuncUserDetail(workPmiFuncUserCommonDTO, getUser(request));
    	workPmiFuncUserDetailForm.setWorkPmiFuncUserDetailDTO(workPmiFuncUserDetailDTO);
    }

    /**
     * INSERT DETAIL
     * @param request
     * @param response
     * @param workPmiFuncUserDetailForm
     * @throws Exception
     */
    private void insertDetail(HttpServletRequest request, HttpServletResponse response, WorkPmiFuncUserDetailForm workPmiFuncUserDetailForm) throws Exception
    {
    	WorkPmiFuncUserDetailService workPmiFuncUserDetailService = (WorkPmiFuncUserDetailService)getBean("workPmiFuncUserDetailService");
    	WorkPmiFuncUserDetailDTO  workPmiFuncUserDetailDTO = workPmiFuncUserDetailForm.getWorkPmiFuncUserDetailDTO(); 
    	workPmiFuncUserDetailDTO.setCompNo(getUser(request).getCompNo());
    	
    	workPmiFuncUserDetailService.insertWorkPmiFuncUserDetail(workPmiFuncUserDetailDTO,  getUser(request));
        setAjaxStatus(request);
    }

    /**
     * UPDATE DETAIL
     * @param request
     * @param response
     * @param workPmiFuncUserDetailForm
     * @throws Exception
     */
    private void updateDetail(HttpServletRequest request, HttpServletResponse response, WorkPmiFuncUserDetailForm workPmiFuncUserDetailForm) throws Exception
    {
    	WorkPmiFuncUserDetailService workPmiFuncUserDetailService = (WorkPmiFuncUserDetailService)getBean("workPmiFuncUserDetailService");
    	WorkPmiFuncUserDetailDTO  workPmiFuncUserDetailDTO = workPmiFuncUserDetailForm.getWorkPmiFuncUserDetailDTO();
    	workPmiFuncUserDetailDTO.setCompNo(getUser(request).getCompNo());
    	
    	workPmiFuncUserDetailService.updateWorkPmiFuncUserDetail(workPmiFuncUserDetailDTO,  getUser(request));
        
        setAjaxStatus(request);
    }

    private void valEqloc(HttpServletRequest request, HttpServletResponse response, WorkPmiFuncUserDetailForm workPmiFuncUserDetailForm) throws Exception
    {
    	WorkPmiFuncUserDetailService workPmiFuncUserDetailService = (WorkPmiFuncUserDetailService)getBean("workPmiFuncUserDetailService");
        
    	String[][] isValid = workPmiFuncUserDetailService.valEqloc(workPmiFuncUserDetailForm, getUser(request));
    	
    	setAjaxValues(request, isValid);
    }
}