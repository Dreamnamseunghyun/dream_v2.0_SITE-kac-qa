package enhance.kac.fins.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.dto.WorkFinsDetailDTO;
import enhance.kac.fins.form.WorkFinsDetailForm;
import enhance.kac.fins.service.WorkFinsDetailService;

/**
 * 비행검사 - 상세 action
 * 
 * @author kim2107
 * @version $Id: WorkFinsDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
 * @since 1.0
 * @struts:action path="/workFinsDetail" name="workFinsDetailForm"
 *                input="/enhance/kac/fins/workFinsDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="workFinsDetail" path="/enhance/kac/fins/workFinsDetail.jsp"
 *                        redirect="false"
 */
public class WorkFinsDetailAction extends AuthAction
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
        WorkFinsDetailForm workFinsDetailForm = (WorkFinsDetailForm) form;
        
        switch (workFinsDetailForm.getStrutsAction())
        {
            case WorkFinsDetailAction.BUY_DETAIL_INIT:
                this.findDetail(request, workFinsDetailForm);
                returnActionForward = mapping.findForward("workFinsDetail");
                break;
            case WorkFinsDetailAction.BUY_DETAIL_UPDATE:
            	updateDetail(workFinsDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case WorkFinsDetailAction.BUY_DETAIL_INPUT:
            	insertDetail(workFinsDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case WorkFinsDetailAction.BUY_DETAIL_CONFIRM:
            	confirmDetail(workFinsDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case WorkFinsDetailAction.BUY_DETAIL_CREATESCHED:
            	createDetail(workFinsDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case WorkFinsDetailAction.BUY_DETAIL_CHECK:
            	checkDetail(workFinsDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("workFinsDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 비행검사 조회
     * @author kim2107
     * @version $Id: WorkFinsDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workFinsDetailForm
     */
    private void findDetail(HttpServletRequest request, WorkFinsDetailForm workFinsDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	WorkFinsDetailService workFinsDetailService = (WorkFinsDetailService)getBean("workFinsDetailService");
    	WorkFinsCommonDTO workFinsCommonDTO = workFinsDetailForm.getWorkFinsCommonDTO();
    	workFinsCommonDTO.setCompNo(getUser(request).getCompNo());
        // 조회된 상세 부분
        WorkFinsDetailDTO workFinsDetailDTO = workFinsDetailService.findDetail(workFinsCommonDTO,getUser(request));
        
        // 조회된 상세  셋팅한다.
        workFinsDetailForm.setWorkFinsDetailDTO(workFinsDetailDTO);
    }
    
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: WorkFinsDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDetailForm
     * @param request
     */
    private void insertDetail(WorkFinsDetailForm workFinsDetailForm, HttpServletRequest request) throws Exception
    {
    	WorkFinsDetailService workFinsDetailService = (WorkFinsDetailService) getBean("workFinsDetailService");
        
        WorkFinsDetailDTO workFinsDetailDTO = workFinsDetailForm.getWorkFinsDetailDTO();
        workFinsDetailDTO.setCompNo(getUser(request).getCompNo());
        
        workFinsDetailService.insertDetail(workFinsDetailDTO);
        
        setAjaxStatus(request);
    }
    
    /**
     * detail update
     * @author  kim21017
     * @version $Id: WorkFinsDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDetailForm
     * @param request
     */
    private void updateDetail(WorkFinsDetailForm workFinsDetailForm, HttpServletRequest request) throws Exception
    {
    	WorkFinsDetailService workFinsDetailService = (WorkFinsDetailService) getBean("workFinsDetailService");
        
        WorkFinsDetailDTO workFinsDetailDTO = workFinsDetailForm.getWorkFinsDetailDTO();
        workFinsDetailDTO.setCompNo(getUser(request).getCompNo());
        
        workFinsDetailService.updateDetail(workFinsDetailDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail confirm
     * @author  kim21017
     * @version $Id: WorkFinsDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDetailForm
     * @param request
     */
    private void confirmDetail(WorkFinsDetailForm workFinsDetailForm, HttpServletRequest request) throws Exception
    {
    	WorkFinsDetailService workFinsDetailService = (WorkFinsDetailService) getBean("workFinsDetailService");
        
        WorkFinsDetailDTO workFinsDetailDTO = workFinsDetailForm.getWorkFinsDetailDTO();
        workFinsDetailDTO.setCompNo(getUser(request).getCompNo());
        
        workFinsDetailService.confirmDetail(workFinsDetailDTO,getUser(request));
        
        setAjaxStatus(request);
    }
    
    /**
     * detail confirm
     * @author  kim21017
     * @version $Id: WorkFinsDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDetailForm
     * @param request
     */
    private void createDetail(WorkFinsDetailForm workFinsDetailForm, HttpServletRequest request) throws Exception
    {
    	WorkFinsDetailService workFinsDetailService = (WorkFinsDetailService) getBean("workFinsDetailService");
        
        WorkFinsDetailDTO workFinsDetailDTO = workFinsDetailForm.getWorkFinsDetailDTO();
        workFinsDetailDTO.setCompNo(getUser(request).getCompNo());
        
        workFinsDetailService.createDetail(workFinsDetailDTO,getUser(request));
        
        setAjaxStatus(request);
    }
    /**
     * qty check
     * @author  kim21017
     * @version $Id: WorkFinsDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDetailForm
     * @param request
     */
    private void checkDetail(WorkFinsDetailForm workFinsDetailForm, HttpServletRequest request) throws Exception
    {
    	WorkFinsDetailService workFinsDetailService = (WorkFinsDetailService) getBean("workFinsDetailService");
        
        WorkFinsDetailDTO workFinsDetailDTO = workFinsDetailForm.getWorkFinsDetailDTO();
        workFinsDetailDTO.setCompNo(getUser(request).getCompNo());
        
        String isValid = workFinsDetailService.checkDetail(workFinsDetailDTO);

        setAjaxDesc(request, isValid);
    }

}