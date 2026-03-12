package dream.work.mng.field.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.work.mng.dto.WorkMngFieldDetailDTO;
import dream.work.mng.field.dto.WorkMngFieldMngCommonDTO;
import dream.work.mng.field.form.WorkMngFieldMngDetailForm;
import dream.work.mng.field.service.WorkMngFieldMngDetailService;

/**
 * WorkMng Page - Detail Action
 * 
 * @author hyosung
 * @version $Id: WorkMngFieldMngDetailAction.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 * @struts:action path="/workMngFieldMngDetail" name="workMngFieldMngDetailForm"
 *                input="/dream/work/mng/field/workMngFieldMngDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="workMngFieldMngDetail" path="/dream/work/mng/field/workMngFieldMngDetail.jsp"
 *                        redirect="false"
 */
public class WorkMngFieldMngDetailAction extends AuthAction
{

    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int DETAIL_INIT 		= 1001;
    /** 수정 */
    public static final int DETAIL_UPDATE 		= 1003;
   
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        WorkMngFieldMngDetailForm workMngFieldMngDetailForm = (WorkMngFieldMngDetailForm) form;
        
        switch (workMngFieldMngDetailForm.getStrutsAction())
        {
            case WorkMngFieldMngDetailAction.DETAIL_INIT:
                this.findDetail(request, response, workMngFieldMngDetailForm);
                returnActionForward = mapping.findForward("workMngFieldMngDetail");
                break;
           case WorkMngFieldMngDetailAction.DETAIL_UPDATE:
            	updateDetail(request, response, workMngFieldMngDetailForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
           default:
                returnActionForward = mapping.findForward("workMngFieldMngDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * FIND DETAIL
     * @param request
     * @param response
     * @param workMngFieldMngDetailForm
     * @throws Exception
     */
    private void findDetail(HttpServletRequest request, HttpServletResponse response, WorkMngFieldMngDetailForm workMngFieldMngDetailForm) throws Exception 
    {   
    	WorkMngFieldMngDetailService workMngFieldMngDetailService = (WorkMngFieldMngDetailService)getBean("workMngFieldMngDetailService");
    	
    	WorkMngFieldMngCommonDTO workMngFieldMngCommonDTO = workMngFieldMngDetailForm.getWorkMngFieldMngCommonDTO(); 
    	workMngFieldMngCommonDTO.setCompNo(getUser(request).getCompNo());
    	
    	WorkMngFieldDetailDTO workMngFieldDetailDTO = workMngFieldMngDetailService.findWorkMngFieldMngDetail(workMngFieldMngCommonDTO, getUser(request));
    	workMngFieldMngDetailForm.setWorkMngFieldDetailDTO(workMngFieldDetailDTO);
    }
    /**
     * UPDATE DETAIL
     * @param request
     * @param response
     * @param workMngFieldMngDetailForm
     * @throws Exception
     */
    private void updateDetail(HttpServletRequest request, HttpServletResponse response, WorkMngFieldMngDetailForm workMngFieldMngDetailForm) throws Exception
    {
    	WorkMngFieldMngDetailService workMngFieldMngDetailService = (WorkMngFieldMngDetailService)getBean("workMngFieldMngDetailService");
    	WorkMngFieldDetailDTO workMngFieldDetailDTO = workMngFieldMngDetailForm.getWorkMngFieldDetailDTO();
    	workMngFieldDetailDTO.setCompNo(getUser(request).getCompNo());
    	
    	workMngFieldMngDetailService.updateWorkMngFieldMngDetail(workMngFieldDetailDTO,  getUser(request));
        
        setAjaxStatus(request);
    }
}