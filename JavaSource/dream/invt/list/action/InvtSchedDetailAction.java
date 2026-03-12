package dream.invt.list.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.invt.list.dto.InvtSchedDetailDTO;
import dream.invt.list.dto.InvtSchedListDTO;
import dream.invt.list.dto.InvtCommonDTO;
import dream.invt.list.form.InvtSchedDetailForm;
import dream.invt.list.service.InvtSchedDetailService;

/**
 * 감독관
 * @author  kim21017
 * @version $Id: InvtSchedDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/invtSchedDetail" name="invtSchedDetailForm"
 *                input="/dream/invt/list/invtSchedDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="invtSchedDetail" path="/dream/invt/list/invtSchedDetail.jsp"
 *                        redirect="false"
 */
public class InvtSchedDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int INVTSCHED_DETAIL_INIT 	= 1001;
    /** 수정 */
    public static final int INVTSCHED_DETAIL_UPDATE 	= 1002;
    /** 입력 */
    public static final int INVTSCHED_DETAIL_INPUT 	= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        InvtSchedDetailForm invtSchedDetailForm = (InvtSchedDetailForm) form;
        switch (invtSchedDetailForm.getStrutsAction())
        {
            case InvtSchedDetailAction.INVTSCHED_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, invtSchedDetailForm);
                returnActionForward = mapping.findForward("invtSchedDetail");
                break;
            case InvtSchedDetailAction.INVTSCHED_DETAIL_UPDATE:
            	updateDetail(invtSchedDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case InvtSchedDetailAction.INVTSCHED_DETAIL_INPUT:
            	insertDetail(invtSchedDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("invtSchedDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 설비제원 조회 
     * @author kim2107
     * @version $Id: InvtSchedDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param invtSchedDetailForm
     */
    private void findDetail(HttpServletRequest request, InvtSchedDetailForm invtSchedDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	InvtSchedDetailService invtSchedDetailService = (InvtSchedDetailService)getBean("invtSchedDetailService");

    	//  공항Id 구함
    	InvtCommonDTO invtCommonDTO = invtSchedDetailForm.getInvtCommonDTO();
        // 항공안전무선시설id 구함
    	InvtSchedListDTO invtSchedListDTO = invtSchedDetailForm.getInvtSchedListDTO();
        
        // 조회된 상세 부분
        InvtSchedDetailDTO invtSchedDetailDTO = invtSchedDetailService.findDetail(invtCommonDTO, invtSchedListDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        invtSchedDetailForm.setInvtSchedDetailDTO(invtSchedDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: InvtSchedDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtSchedDetailForm
     * @param request
     */
    private void updateDetail(InvtSchedDetailForm invtSchedDetailForm, HttpServletRequest request) throws Exception
    {
    	InvtSchedDetailService invtSchedDetailService = (InvtSchedDetailService) getBean("invtSchedDetailService");
        
        InvtSchedDetailDTO invtSchedDetailDTO = invtSchedDetailForm.getInvtSchedDetailDTO();
        
        InvtCommonDTO invtCommonDTO=invtSchedDetailForm.getInvtCommonDTO();
        invtSchedDetailDTO.setEnterBy(getUser(request).getUserId());
        invtCommonDTO.setCompNo(getUser(request).getCompNo());
        
        invtSchedDetailService.updateDetail(invtSchedDetailDTO,invtCommonDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: InvtSchedDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtSchedDetailForm
     * @param request
     */
    private void insertDetail(InvtSchedDetailForm invtSchedDetailForm, HttpServletRequest request) throws Exception
    {
    	InvtSchedDetailService invtSchedDetailService = (InvtSchedDetailService) getBean("invtSchedDetailService");
        
        InvtSchedDetailDTO invtSchedDetailDTO = invtSchedDetailForm.getInvtSchedDetailDTO();
        
        InvtCommonDTO invtCommonDTO=invtSchedDetailForm.getInvtCommonDTO();
        invtSchedDetailDTO.setEnterBy(getUser(request).getUserId());
        invtCommonDTO.setCompNo(getUser(request).getCompNo());
        
        invtSchedDetailService.insertDetail(invtSchedDetailDTO, invtCommonDTO);
        
        setAjaxStatus(request);
    }
}