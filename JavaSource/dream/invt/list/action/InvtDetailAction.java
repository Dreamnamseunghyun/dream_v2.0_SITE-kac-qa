package dream.invt.list.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.invt.list.dto.InvtCommonDTO;
import dream.invt.list.dto.InvtDetailDTO;
import dream.invt.list.form.InvtDetailForm;
import dream.invt.list.service.InvtDetailService;

/**
 * 상세 action
 * 
 * @author kim2107
 * @version $Id: InvtDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
 * @since 1.0
 * @struts:action path="/invtDetail" name="invtDetailForm"
 *                input="/dream/invt/list/invtDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="invtDetail" path="/dream/invt/list/invtDetail.jsp"
 *                        redirect="false"
 */
public class InvtDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int INVT_DETAIL_INIT 		= 1001;
    /** 수정 */
    public static final int INVT_DETAIL_UPDATE 		= 1002;
    /** 입력 */
    public static final int INVT_DETAIL_INPUT 		= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        InvtDetailForm invtDetailForm = (InvtDetailForm) form;
        
        switch (invtDetailForm.getStrutsAction())
        {
            case InvtDetailAction.INVT_DETAIL_INIT:
                this.findDetail(request, invtDetailForm);
                returnActionForward = mapping.findForward("invtDetail");
                break;
            case InvtDetailAction.INVT_DETAIL_UPDATE:
            	updateDetail(invtDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case InvtDetailAction.INVT_DETAIL_INPUT:
            	insertDetail(invtDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("invtDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 질의 상세 조회
     * @author kim2107
     * @version $Id: InvtDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param invtDetailForm
     */
    private void findDetail(HttpServletRequest request, InvtDetailForm invtDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	InvtDetailService invtDetailService = (InvtDetailService)getBean("invtDetailService");
    	InvtCommonDTO invtCommonDTO = invtDetailForm.getInvtCommonDTO();
    	invtCommonDTO.setCompNo(getUser(request).getCompNo());
        // 조회된 상세 부분
        InvtDetailDTO invtDetailDTO = invtDetailService.findDetail(invtCommonDTO, getUser(request));

        // 조회된 상세  셋팅한다.
        invtDetailForm.setInvtDetailDTO(invtDetailDTO);
    }
    
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: InvtDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtDetailForm
     * @param request
     */
    private void insertDetail(InvtDetailForm invtDetailForm, HttpServletRequest request) throws Exception
    {
    	InvtDetailService invtDetailService = (InvtDetailService) getBean("invtDetailService");
        
        InvtDetailDTO invtDetailDTO = invtDetailForm.getInvtDetailDTO();
        invtDetailDTO.setCompNo(getUser(request).getCompNo());
        invtDetailDTO.setCreBy(getUser(request).getEmpId());
        
        invtDetailService.insertDetail(invtDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    /**
     * detail update
     * @author  kim21017
     * @version $Id: InvtDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtDetailForm
     * @param request
     */
    private void updateDetail(InvtDetailForm invtDetailForm, HttpServletRequest request) throws Exception
    {
    	InvtDetailService invtDetailService = (InvtDetailService) getBean("invtDetailService");
        
        InvtDetailDTO invtDetailDTO = invtDetailForm.getInvtDetailDTO();
        invtDetailDTO.setCompNo(getUser(request).getCompNo());
        
        invtDetailService.updateDetail(invtDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
}