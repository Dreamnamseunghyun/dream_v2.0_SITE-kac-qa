package enhance.kac.fins.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.fins.dto.WorkFinsEquipDetailDTO;
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.dto.WorkFinsEquipListDTO;
import enhance.kac.fins.form.WorkFinsEquipDetailForm;
import enhance.kac.fins.service.WorkFinsEquipDetailService;

/**
 * 비행검사 item 상세
 * @author  kim21017
 * @version $Id: WorkFinsEquipDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/workFinsEquipDetail" name="workFinsEquipDetailForm"
 *                input="/enhance/kac/fins/workFinsEquipDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="workFinsEquipDetail" path="/enhance/kac/fins/workFinsEquipDetail.jsp"
 *                        redirect="false"
 */
public class WorkFinsEquipDetailAction extends AuthAction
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
        WorkFinsEquipDetailForm workFinsEquipDetailForm = (WorkFinsEquipDetailForm) form;
        switch (workFinsEquipDetailForm.getStrutsAction())
        {
            case WorkFinsEquipDetailAction.BUY_ITEM_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, workFinsEquipDetailForm);
                returnActionForward = mapping.findForward("workFinsEquipDetail");
                break;
            case WorkFinsEquipDetailAction.BUY_ITEM_DETAIL_UPDATE:
            	updateDetail(workFinsEquipDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case WorkFinsEquipDetailAction.BUY_ITEM_DETAIL_INPUT:
            	insertDetail(workFinsEquipDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("workFinsEquipDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 비행검사 item 조회
     * @author kim2107
     * @version $Id: WorkFinsEquipDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param workFinsEquipDetailForm
     */
    private void findDetail(HttpServletRequest request, WorkFinsEquipDetailForm workFinsEquipDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	WorkFinsEquipDetailService workFinsEquipDetailService = (WorkFinsEquipDetailService)getBean("workFinsEquipDetailService");
    	WorkFinsCommonDTO workFinsCommonDTO = workFinsEquipDetailForm.getWorkFinsCommonDTO();
    	WorkFinsEquipListDTO workFinsEquipListDTO = workFinsEquipDetailForm.getWorkFinsEquipListDTO();
    	workFinsCommonDTO.setCompNo(getUser(request).getCompNo());
    	workFinsCommonDTO.setUserLang(getUser(request).getLangId());
        // 조회된 상세 부분
        WorkFinsEquipDetailDTO workFinsEquipDetailDTO = workFinsEquipDetailService.findDetail(workFinsEquipListDTO,workFinsCommonDTO);
        
        // 조회된 상세  셋팅한다.
        workFinsEquipDetailForm.setWorkFinsEquipDetailDTO(workFinsEquipDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: WorkFinsEquipDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsEquipDetailForm
     * @param request
     */
    private void updateDetail(WorkFinsEquipDetailForm workFinsEquipDetailForm, HttpServletRequest request) throws Exception
    {
    	WorkFinsEquipDetailService workFinsEquipDetailService = (WorkFinsEquipDetailService) getBean("workFinsEquipDetailService");
        
        WorkFinsEquipDetailDTO workFinsEquipDetailDTO = workFinsEquipDetailForm.getWorkFinsEquipDetailDTO();
        WorkFinsCommonDTO workFinsCommonDTO = workFinsEquipDetailForm.getWorkFinsCommonDTO();
    	workFinsCommonDTO.setCompNo(getUser(request).getCompNo());
        
        workFinsEquipDetailService.updateDetail(workFinsEquipDetailDTO,workFinsCommonDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: WorkFinsEquipDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsEquipDetailForm
     * @param request
     */
    private void insertDetail(WorkFinsEquipDetailForm workFinsEquipDetailForm, HttpServletRequest request) throws Exception
    {
    	WorkFinsEquipDetailService workFinsEquipDetailService = (WorkFinsEquipDetailService) getBean("workFinsEquipDetailService");
        
        WorkFinsEquipDetailDTO workFinsEquipDetailDTO = workFinsEquipDetailForm.getWorkFinsEquipDetailDTO();
        
        WorkFinsCommonDTO workFinsCommonDTO = workFinsEquipDetailForm.getWorkFinsCommonDTO();
    	workFinsCommonDTO.setCompNo(getUser(request).getCompNo());
        
        workFinsEquipDetailService.insertDetail(workFinsEquipDetailDTO, workFinsCommonDTO);
        
        setAjaxStatus(request);
    }
}