package dream.doc.data.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.doc.data.dto.MaDocDataSendMailLocDetailDTO;
import dream.doc.data.form.MaDocDataSendMailLocDetailForm;
import dream.doc.data.service.MaDocDataSendMailLocDetailService;

/**
 * 메일발송현장 - 상세 action
 * 
 * @author  nhkim8548
 * @version $Id : MaDocDataSendMailLocDetailAction.java, v1.0 2018/09/30 17:37:00 nhkim8548 Exp $
 * @since   1.0
 * @struts:action path="/maDocDataSendMailLocDetail" name="maDocDataSendMailLocDetailForm"
 *                input="/dream/doc/data/maDocDataSendMailLocDetail.jsp" scope="request"
 *                validate="false"
 */
public class MaDocDataSendMailLocDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int SENDMAIL_LOC_DETAIL_INIT 	= 1001;
    /** 저장 */
    public static final int SENDMAIL_LOC_DETAIL_INPUT     = 1002;
    /** 수정 */
    public static final int SENDMAIL_LOC_DETAIL_UPDATE    = 1003;
        
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaDocDataSendMailLocDetailForm maDocDataSendMailLocDetailForm = (MaDocDataSendMailLocDetailForm) form;
        
        switch (maDocDataSendMailLocDetailForm.getStrutsAction())
        {
            case MaDocDataSendMailLocDetailAction.SENDMAIL_LOC_DETAIL_INIT:
                this.findDetail(request, maDocDataSendMailLocDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case MaDocDataSendMailLocDetailAction.SENDMAIL_LOC_DETAIL_INPUT:
            	insertDetail(maDocDataSendMailLocDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaDocDataSendMailLocDetailAction.SENDMAIL_LOC_DETAIL_UPDATE:
            	updateDetail(maDocDataSendMailLocDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }
        return returnActionForward;
    }
    /**
     * 메일발송현장 상세 조회
     * @author  nhkim8548
     * @version $Id : MaDocDataSendMailLocDetailAction.java, v1.0 2018/09/30 17:37:00 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param   request
     * @param   maDocDataSendMailLocDetailForm
     */
    private void findDetail(HttpServletRequest request, MaDocDataSendMailLocDetailForm maDocDataSendMailLocDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaDocDataSendMailLocDetailService maDocDataSendMailLocDetailService = (MaDocDataSendMailLocDetailService)getBean("maDocDataSendMailLocDetailService");
    	
    	// 조회된 상세 부분
        MaDocDataSendMailLocDetailDTO maDocDataSendMailLocDetailDTO = maDocDataSendMailLocDetailService.findDetail(maDocDataSendMailLocDetailForm.getMaDocDataSendMailLocListDTO(), getUser(request));
        
        // 조회된 상세  셋팅한다.
        maDocDataSendMailLocDetailForm.setMaDocDataSendMailLocDetailDTO(maDocDataSendMailLocDetailDTO);
    }
    /**
     * 메일발송현장 상세 insert
     * @author  nhkim8548
     * @version $Id : MaDocDataSendMailLocDetailAction.java, v1.0 2018/09/30 17:37:00 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param   maDocDataSendMailLocDetailForm
     * @param   request
     */
    private void insertDetail(MaDocDataSendMailLocDetailForm maDocDataSendMailLocDetailForm, HttpServletRequest request) throws Exception
    {
        MaDocDataSendMailLocDetailService maDocDataSendMailLocDetailService = (MaDocDataSendMailLocDetailService) getBean("maDocDataSendMailLocDetailService");
        
        MaDocDataSendMailLocDetailDTO maDocDataSendMailLocDetailDTO = maDocDataSendMailLocDetailForm.getMaDocDataSendMailLocDetailDTO();
        
        maDocDataSendMailLocDetailDTO.setDocCntrId(maDocDataSendMailLocDetailForm.getMaDocCntrCdCommonDTO().getDocCntrId());
        
        maDocDataSendMailLocDetailService.insertDetail(maDocDataSendMailLocDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    /**
     * 메일발송현장 상세 update
     * @author  nhkim8548
     * @version $Id : MaDocDataSendMailLocDetailAction.java, v1.0 2018/09/30 17:37:00 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param   maDocDataSendMailLocDetailForm
     * @param   request
     */
    private void updateDetail(MaDocDataSendMailLocDetailForm maDocDataSendMailLocDetailForm, HttpServletRequest request) throws Exception
    {
    	MaDocDataSendMailLocDetailService maDocDataSendMailLocDetailService = (MaDocDataSendMailLocDetailService) getBean("maDocDataSendMailLocDetailService");
        
        MaDocDataSendMailLocDetailDTO maDocDataSendMailLocDetailDTO = maDocDataSendMailLocDetailForm.getMaDocDataSendMailLocDetailDTO();
        
        maDocDataSendMailLocDetailService.updateDetail(maDocDataSendMailLocDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
}