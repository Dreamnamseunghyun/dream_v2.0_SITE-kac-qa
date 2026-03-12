package enhance.kac.fins.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.fins.dto.WorkFinsExDetailDTO;
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.dto.WorkFinsExListDTO;
import enhance.kac.fins.form.WorkFinsExDetailForm;
import enhance.kac.fins.service.WorkFinsExDetailService;

/**
 * 비행검사 item 상세
 * @author  kim21017
 * @version $Id: WorkFinsExDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/workFinsExDetail" name="workFinsExDetailForm"
 *                input="/enhance/kac/fins/workFinsExDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="workFinsExDetail" path="/enhance/kac/fins/workFinsExDetail.jsp"
 *                        redirect="false"
 */
public class WorkFinsExDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int BUY_ITEM_DETAIL_INIT 		= 1001;
    /** 수정 */
    public static final int BUY_ITEM_DETAIL_UPDATE 		= 1002;
    /** 입력 */
    public static final int BUY_ITEM_DETAIL_INPUT 		= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        WorkFinsExDetailForm workFinsExDetailForm = (WorkFinsExDetailForm) form;
        switch (workFinsExDetailForm.getStrutsAction())
        {
            case WorkFinsExDetailAction.BUY_ITEM_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, workFinsExDetailForm);
                returnActionForward = mapping.findForward("workFinsExDetail");
                break;
            case WorkFinsExDetailAction.BUY_ITEM_DETAIL_UPDATE:
            	updateDetail(workFinsExDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case WorkFinsExDetailAction.BUY_ITEM_DETAIL_INPUT:
            	insertDetail(workFinsExDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("workFinsExDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 비행검사 item 조회
     * @author kim2107
     * @version $Id: WorkFinsExDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workFinsExDetailForm
     */
    private void findDetail(HttpServletRequest request, WorkFinsExDetailForm workFinsExDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	WorkFinsExDetailService workFinsExDetailService = (WorkFinsExDetailService)getBean("workFinsExDetailService");
    	WorkFinsCommonDTO workFinsCommonDTO = workFinsExDetailForm.getWorkFinsCommonDTO();
    	WorkFinsExListDTO workFinsExListDTO = workFinsExDetailForm.getWorkFinsExListDTO();
    	workFinsCommonDTO.setCompNo(getUser(request).getCompNo());
    	workFinsCommonDTO.setUserLang(getUser(request).getLangId());
        // 조회된 상세 부분
        WorkFinsExDetailDTO workFinsExDetailDTO = workFinsExDetailService.findDetail(workFinsExListDTO,workFinsCommonDTO);
        
        // 조회된 상세  셋팅한다.
        workFinsExDetailForm.setWorkFinsExDetailDTO(workFinsExDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: WorkFinsExDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsExDetailForm
     * @param request
     */
    private void updateDetail(WorkFinsExDetailForm workFinsExDetailForm, HttpServletRequest request) throws Exception
    {
    	WorkFinsExDetailService workFinsExDetailService = (WorkFinsExDetailService) getBean("workFinsExDetailService");
        
        WorkFinsExDetailDTO workFinsExDetailDTO = workFinsExDetailForm.getWorkFinsExDetailDTO();
        WorkFinsCommonDTO workFinsCommonDTO = workFinsExDetailForm.getWorkFinsCommonDTO();
    	workFinsCommonDTO.setCompNo(getUser(request).getCompNo());
        
        workFinsExDetailService.updateDetail(workFinsExDetailDTO,workFinsCommonDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: WorkFinsExDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsExDetailForm
     * @param request
     */
    private void insertDetail(WorkFinsExDetailForm workFinsExDetailForm, HttpServletRequest request) throws Exception
    {
    	WorkFinsExDetailService workFinsExDetailService = (WorkFinsExDetailService) getBean("workFinsExDetailService");
        
        WorkFinsExDetailDTO workFinsExDetailDTO = workFinsExDetailForm.getWorkFinsExDetailDTO();
        
        WorkFinsCommonDTO workFinsCommonDTO = workFinsExDetailForm.getWorkFinsCommonDTO();
    	workFinsCommonDTO.setCompNo(getUser(request).getCompNo());
        
        workFinsExDetailService.insertDetail(workFinsExDetailDTO, workFinsCommonDTO);
        
        setAjaxStatus(request);
    }
}