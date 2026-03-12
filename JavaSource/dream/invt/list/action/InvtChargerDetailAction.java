package dream.invt.list.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.invt.list.dto.InvtChargerDetailDTO;
import dream.invt.list.dto.InvtChargerListDTO;
import dream.invt.list.dto.InvtCommonDTO;
import dream.invt.list.form.InvtChargerDetailForm;
import dream.invt.list.service.InvtChargerDetailService;

/**
 * 감독관
 * @author  kim21017
 * @version $Id: InvtChargerDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/invtChargerDetail" name="invtChargerDetailForm"
 *                input="/dream/invt/list/invtChargerDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="invtChargerDetail" path="/dream/invt/list/invtChargerDetail.jsp"
 *                        redirect="false"
 */
public class InvtChargerDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int INVTCHARGER_DETAIL_INIT 	= 1001;
    /** 수정 */
    public static final int INVTCHARGER_DETAIL_UPDATE 	= 1002;
    /** 입력 */
    public static final int INVTCHARGER_DETAIL_INPUT 	= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        InvtChargerDetailForm invtChargerDetailForm = (InvtChargerDetailForm) form;
        switch (invtChargerDetailForm.getStrutsAction())
        {
            case InvtChargerDetailAction.INVTCHARGER_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, invtChargerDetailForm);
                returnActionForward = mapping.findForward("invtChargerDetail");
                break;
            case InvtChargerDetailAction.INVTCHARGER_DETAIL_UPDATE:
            	updateDetail(invtChargerDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case InvtChargerDetailAction.INVTCHARGER_DETAIL_INPUT:
            	insertDetail(invtChargerDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("invtChargerDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 설비제원 조회 
     * @author kim2107
     * @version $Id: InvtChargerDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param invtChargerDetailForm
     */
    private void findDetail(HttpServletRequest request, InvtChargerDetailForm invtChargerDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	InvtChargerDetailService invtChargerDetailService = (InvtChargerDetailService)getBean("invtChargerDetailService");

    	//  공항Id 구함
    	InvtCommonDTO invtCommonDTO = invtChargerDetailForm.getInvtCommonDTO();
        // 항공안전무선시설id 구함
    	InvtChargerListDTO invtChargerListDTO = invtChargerDetailForm.getInvtChargerListDTO();
        
        // 조회된 상세 부분
        InvtChargerDetailDTO invtChargerDetailDTO = invtChargerDetailService.findDetail(invtCommonDTO, invtChargerListDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        invtChargerDetailForm.setInvtChargerDetailDTO(invtChargerDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: InvtChargerDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtChargerDetailForm
     * @param request
     */
    private void updateDetail(InvtChargerDetailForm invtChargerDetailForm, HttpServletRequest request) throws Exception
    {
    	InvtChargerDetailService invtChargerDetailService = (InvtChargerDetailService) getBean("invtChargerDetailService");
        
        InvtChargerDetailDTO invtChargerDetailDTO = invtChargerDetailForm.getInvtChargerDetailDTO();
        
        InvtCommonDTO invtCommonDTO=invtChargerDetailForm.getInvtCommonDTO();
        invtChargerDetailDTO.setEnterBy(getUser(request).getUserId());
        invtCommonDTO.setCompNo(getUser(request).getCompNo());
        
        invtChargerDetailService.updateDetail(invtChargerDetailDTO,invtCommonDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: InvtChargerDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtChargerDetailForm
     * @param request
     */
    private void insertDetail(InvtChargerDetailForm invtChargerDetailForm, HttpServletRequest request) throws Exception
    {
    	InvtChargerDetailService invtChargerDetailService = (InvtChargerDetailService) getBean("invtChargerDetailService");
        
        InvtChargerDetailDTO invtChargerDetailDTO = invtChargerDetailForm.getInvtChargerDetailDTO();
        
        InvtCommonDTO invtCommonDTO=invtChargerDetailForm.getInvtCommonDTO();
        invtChargerDetailDTO.setEnterBy(getUser(request).getUserId());
        invtCommonDTO.setCompNo(getUser(request).getCompNo());
        
        invtChargerDetailService.insertDetail(invtChargerDetailDTO, invtCommonDTO);
        
        setAjaxStatus(request);
    }
}