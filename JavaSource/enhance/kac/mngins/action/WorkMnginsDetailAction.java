package enhance.kac.mngins.action;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.mngins.dto.WorkMnginsCommonDTO;
import enhance.kac.mngins.dto.WorkMnginsDetailDTO;
import enhance.kac.mngins.form.WorkMnginsDetailForm;
import enhance.kac.mngins.service.WorkMnginsDetailService;

/**
 * 관리검사 - 상세 action
 * 
 * @author kim2107
 * @version $Id: WorkMnginsDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
 * @since 1.0
 * @struts:action path="/workMnginsDetail" name="workMnginsDetailForm"
 *                input="/enhance/kac/mngins/workMnginsDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="workMnginsDetail" path="/enhance/kac/mngins/workMnginsDetail.jsp"
 *                        redirect="false"
 */
public class WorkMnginsDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int BUY_DETAIL_INIT 		= 1001;
    /** 수정 */
    public static final int BUY_DETAIL_UPDATE 		= 1002;
    /** 입력 */
    public static final int BUY_DETAIL_INPUT 		= 1003;
    /** 신청완료 */
    public static final int BUY_DETAIL_CONFIRM		= 1004;
    /** 품목 수량 체크 */
    public static final int BUY_DETAIL_CHECK		= 1005;
    /** 신청완료 */
    public static final int BUY_DETAIL_CREATESCHED	= 1006;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        WorkMnginsDetailForm workMnginsDetailForm = (WorkMnginsDetailForm) form;
        
        switch (workMnginsDetailForm.getStrutsAction())
        {
            case WorkMnginsDetailAction.BUY_DETAIL_INIT:
                this.findDetail(request, workMnginsDetailForm);
                returnActionForward = mapping.findForward("workMnginsDetail");
                break;
            case WorkMnginsDetailAction.BUY_DETAIL_UPDATE:
            	updateDetail(workMnginsDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case WorkMnginsDetailAction.BUY_DETAIL_INPUT:
            	insertDetail(workMnginsDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case WorkMnginsDetailAction.BUY_DETAIL_CONFIRM:
            	confirmDetail(workMnginsDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case WorkMnginsDetailAction.BUY_DETAIL_CREATESCHED:
            	createDetail(workMnginsDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case WorkMnginsDetailAction.BUY_DETAIL_CHECK:
            	checkDetail(workMnginsDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("workMnginsDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 관리검사 조회
     * @author kim2107
     * @version $Id: WorkMnginsDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workMnginsDetailForm
     */
    private void findDetail(HttpServletRequest request, WorkMnginsDetailForm workMnginsDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	WorkMnginsDetailService workMnginsDetailService = (WorkMnginsDetailService)getBean("workMnginsDetailService");
    	WorkMnginsCommonDTO workMnginsCommonDTO = workMnginsDetailForm.getWorkMnginsCommonDTO();
    	workMnginsCommonDTO.setCompNo(getUser(request).getCompNo());
        // 조회된 상세 부분
        WorkMnginsDetailDTO workMnginsDetailDTO = workMnginsDetailService.findDetail(workMnginsCommonDTO,getUser(request));
        
        // 조회된 상세  셋팅한다.
        workMnginsDetailForm.setWorkMnginsDetailDTO(workMnginsDetailDTO);
    }
    
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: WorkMnginsDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailForm
     * @param request
     */
    private void insertDetail(WorkMnginsDetailForm workMnginsDetailForm, HttpServletRequest request) throws Exception
    {
    	WorkMnginsDetailService workMnginsDetailService = (WorkMnginsDetailService) getBean("workMnginsDetailService");
        
        WorkMnginsDetailDTO workMnginsDetailDTO = workMnginsDetailForm.getWorkMnginsDetailDTO();
        workMnginsDetailDTO.setCompNo(getUser(request).getCompNo());
        
        workMnginsDetailService.insertDetail(workMnginsDetailDTO);
        
        setAjaxStatus(request);
    }
    
    /**
     * detail update
     * @author  kim21017
     * @version $Id: WorkMnginsDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailForm
     * @param request
     */
    private void updateDetail(WorkMnginsDetailForm workMnginsDetailForm, HttpServletRequest request) throws Exception
    {
    	WorkMnginsDetailService workMnginsDetailService = (WorkMnginsDetailService) getBean("workMnginsDetailService");
        
        WorkMnginsDetailDTO workMnginsDetailDTO = workMnginsDetailForm.getWorkMnginsDetailDTO();
        workMnginsDetailDTO.setCompNo(getUser(request).getCompNo());
        
        workMnginsDetailService.updateDetail(workMnginsDetailDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail confirm
     * @author  kim21017
     * @version $Id: WorkMnginsDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailForm
     * @param request
     */
    private void confirmDetail(WorkMnginsDetailForm workMnginsDetailForm, HttpServletRequest request) throws Exception
    {
    	WorkMnginsDetailService workMnginsDetailService = (WorkMnginsDetailService) getBean("workMnginsDetailService");
        
        WorkMnginsDetailDTO workMnginsDetailDTO = workMnginsDetailForm.getWorkMnginsDetailDTO();
        workMnginsDetailDTO.setCompNo(getUser(request).getCompNo());
        
        workMnginsDetailService.confirmDetail(workMnginsDetailDTO,getUser(request));
        
        setAjaxStatus(request);
    }
    
    /**
     * detail confirm
     * @author  kim21017
     * @version $Id: WorkMnginsDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailForm
     * @param request
     */
    private void createDetail(WorkMnginsDetailForm workMnginsDetailForm, HttpServletRequest request) throws Exception
    {
    	WorkMnginsDetailService workMnginsDetailService = (WorkMnginsDetailService) getBean("workMnginsDetailService");
        
        WorkMnginsDetailDTO workMnginsDetailDTO = workMnginsDetailForm.getWorkMnginsDetailDTO();
        workMnginsDetailDTO.setCompNo(getUser(request).getCompNo());
        
        workMnginsDetailService.createDetail(workMnginsDetailDTO,getUser(request));
        
        setAjaxStatus(request);
    }
    /**
     * qty check
     * @author  kim21017
     * @version $Id: WorkMnginsDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailForm
     * @param request
     */
    private void checkDetail(WorkMnginsDetailForm workMnginsDetailForm, HttpServletRequest request) throws Exception
    {
    	WorkMnginsDetailService workMnginsDetailService = (WorkMnginsDetailService) getBean("workMnginsDetailService");
        
        WorkMnginsDetailDTO workMnginsDetailDTO = workMnginsDetailForm.getWorkMnginsDetailDTO();
        workMnginsDetailDTO.setCompNo(getUser(request).getCompNo());
        
        String isValid = workMnginsDetailService.checkDetail(workMnginsDetailDTO);

        setAjaxDesc(request, isValid);
    }

}