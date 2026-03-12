package enhance.kac.fins.rslt.action;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.fins.rslt.dto.KacFInsRsltInputDetailDTO;
import enhance.kac.fins.rslt.form.KacFInsRsltInputDetailForm;
import enhance.kac.fins.rslt.service.KacFInsRsltInputDetailService;

/**
 * 비행검사결과입력 - 상세 action
 * @author  gnhan
 * @version $Id: KacFInsRsltInputDetailAction.java,v 1.0 2024/12/04 09:26:18 gnhan Exp $
 * @since   1.0
 * 
 * @struts:action path="/kacFInsRsltInputDetail" name="kacFInsRsltInputDetailForm"
 *                input="/enhance/kac/fins/rslt/input/kacFInsRsltInputDetail.jsp" scope="request"
 *                validate="false"
 *                
 * @struts.action-forward name="kacFInsRsltInputDetail" 
 *                path="/enhance/kac/fins/rslt/input/kacFInsRsltInputDetail.jsp"
 *                redirect="false"
 */

public class KacFInsRsltInputDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int DETAIL_INIT         = 1001;
    /** 생성 */
    public static final int DETAIL_INPUT       = 5001;
    /** 수정 */
    public static final int DETAIL_UPDATE      = 6001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        KacFInsRsltInputDetailForm kacFInsRsltInputDetailForm = (KacFInsRsltInputDetailForm) form;
        switch (kacFInsRsltInputDetailForm.getStrutsAction())
        {
            case KacFInsRsltInputDetailAction.DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, kacFInsRsltInputDetailForm);
                returnActionForward = mapping.findForward("kacFInsRsltInputDetail");
                break;
            case KacFInsRsltInputDetailAction.DETAIL_INPUT:
                insertDetail(kacFInsRsltInputDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case KacFInsRsltInputDetailAction.DETAIL_UPDATE:
                updateDetail(kacFInsRsltInputDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.findForward("kacFInsRsltInputDetail");
                break;
        }

        return returnActionForward;
    }
    
    private void findDetail(HttpServletRequest request, KacFInsRsltInputDetailForm kacFInsRsltInputDetailForm) throws Exception
    {
        // Service 객체 생성
        KacFInsRsltInputDetailService kacFInsRsltInputDetailService = (KacFInsRsltInputDetailService) getBean("kacFInsRsltInputDetailService");
        
        // 조회된 상세 부분
        KacFInsRsltInputDetailDTO kacFInsRsltInputDetailDTO = kacFInsRsltInputDetailService.findDetail(kacFInsRsltInputDetailForm.getKacFInsRsltCommonDTO(), getUser(request));
        
        // 조회된 상세  셋팅한다.
        kacFInsRsltInputDetailForm.setKacFInsRsltInputDetailDTO(kacFInsRsltInputDetailDTO);
    }
    
    private void insertDetail(KacFInsRsltInputDetailForm kacFInsRsltInputDetailForm, HttpServletRequest request) throws Exception
    {
        KacFInsRsltInputDetailService kacFInsRsltInputDetailService = (KacFInsRsltInputDetailService) getBean("kacFInsRsltInputDetailService");
        
        KacFInsRsltInputDetailDTO kacFInsRsltInputDetailDTO = kacFInsRsltInputDetailForm.getKacFInsRsltInputDetailDTO();
        kacFInsRsltInputDetailService.insertDetail(kacFInsRsltInputDetailDTO, getUser(request));
        setAjaxStatus(request);
    }
    
    private void updateDetail(KacFInsRsltInputDetailForm kacFInsRsltInputDetailForm, HttpServletRequest request) throws Exception
    {
        KacFInsRsltInputDetailService kacFInsRsltInputDetailService = (KacFInsRsltInputDetailService) getBean("kacFInsRsltInputDetailService");
        
        KacFInsRsltInputDetailDTO kacFInsRsltInputDetailDTO = kacFInsRsltInputDetailForm.getKacFInsRsltInputDetailDTO();
        kacFInsRsltInputDetailService.updateDetail(kacFInsRsltInputDetailDTO, getUser(request));
        setAjaxStatus(request);
    }
}
