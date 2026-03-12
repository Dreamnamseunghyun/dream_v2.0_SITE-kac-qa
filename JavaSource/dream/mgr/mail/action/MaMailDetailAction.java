package dream.mgr.mail.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.mgr.mail.dto.MaMailCommonDTO;
import dream.mgr.mail.dto.MaMailDetailDTO;
import dream.mgr.mail.form.MaMailDetailForm;
import dream.mgr.mail.service.MaMailDetailService;

/**
 * 메일수신자설정 - 상세 action
 * 
 * @author kim2107
 * @version $Id: MaMailDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
 * @since 1.0
 * @struts:action path="/maMailDetail" name="maMailDetailForm"
 *                input="/dream/mgr/mail/maMailDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maMailDetail" path="/dream/mgr/mail/maMailDetail.jsp"
 *                        redirect="false"
 */
public class MaMailDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int MAIL_DETAIL_INIT 		= 1001;
    /** 수정 */
    public static final int MAIL_DETAIL_UPDATE 		= 1002;
    /** 입력 */
    public static final int MAIL_DETAIL_INPUT 		= 1003;
    /** Send Message */
    public static final int MAIL_DETAIL_SEND 		= 1004;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaMailDetailForm maMailDetailForm = (MaMailDetailForm) form;
        
        switch (maMailDetailForm.getStrutsAction())
        {
            case MaMailDetailAction.MAIL_DETAIL_INIT:
                this.findDetail(request, maMailDetailForm);
                returnActionForward = mapping.findForward("maMailDetail");
                break;
            case MaMailDetailAction.MAIL_DETAIL_UPDATE:
            	updateDetail(maMailDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaMailDetailAction.MAIL_DETAIL_INPUT:
            	insertDetail(maMailDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaMailDetailAction.MAIL_DETAIL_SEND:
            	sendMessage(maMailDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("maMailDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 메일수신자설정 상세 조회
     * @author kim2107
     * @version $Id: MaMailDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maMailDetailForm
     */
    private void findDetail(HttpServletRequest request, MaMailDetailForm maMailDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaMailDetailService maMailDetailService = (MaMailDetailService)getBean("maMailDetailService");
    	MaMailCommonDTO maMailCommonDTO = maMailDetailForm.getMaMailCommonDTO();
    	maMailCommonDTO.setCompNo(getUser(request).getCompNo());
    	maMailCommonDTO.setUserLang(getUser(request).getLangId());
        // 조회된 상세 부분
        MaMailDetailDTO maMailDetailDTO = maMailDetailService.findDetail(maMailCommonDTO);
        
        // 조회된 상세  셋팅한다.
        maMailDetailForm.setMaMailDetailDTO(maMailDetailDTO);
    }
    
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: MaMailDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMailDetailForm
     * @param request
     */
    private void insertDetail(MaMailDetailForm maMailDetailForm, HttpServletRequest request) throws Exception
    {
    	MaMailDetailService maMailDetailService = (MaMailDetailService) getBean("maMailDetailService");
        
        MaMailDetailDTO maMailDetailDTO = maMailDetailForm.getMaMailDetailDTO();
        maMailDetailDTO.setCompNo(getUser(request).getCompNo());
        
        maMailDetailService.insertDetail(maMailDetailDTO);
        
        setAjaxStatus(request);
    }
    
    /**
     * detail update
     * @author  kim21017
     * @version $Id: MaMailDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMailDetailForm
     * @param request
     */
    private void updateDetail(MaMailDetailForm maMailDetailForm, HttpServletRequest request) throws Exception
    {
    	MaMailDetailService maMailDetailService = (MaMailDetailService) getBean("maMailDetailService");
        
        MaMailDetailDTO maMailDetailDTO = maMailDetailForm.getMaMailDetailDTO();
        maMailDetailDTO.setCompNo(getUser(request).getCompNo());
        
        maMailDetailService.updateDetail(maMailDetailDTO);
        
        setAjaxStatus(request);
    }
    
    /**
     * Send Message
     * @author  hankyul
     * @version $Id: MaMailDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMailDetailForm
     * @param request
     */
    private void sendMessage(MaMailDetailForm maMailDetailForm, HttpServletRequest request) throws Exception
    {
    	MaMailDetailService maMailDetailService = (MaMailDetailService) getBean("maMailDetailService");
        
        MaMailDetailDTO maMailDetailDTO = maMailDetailForm.getMaMailDetailDTO();
        maMailDetailDTO.setCompNo(getUser(request).getCompNo());
        
        maMailDetailService.sendMessage(maMailDetailDTO);
        
        setAjaxStatus(request);
    }
}