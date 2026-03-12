package enhance.kac.bd.safety.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.bd.safety.dto.KacBdSafetyCommonDTO;
import enhance.kac.bd.safety.dto.KacBdSafetyDetailDTO;
import enhance.kac.bd.safety.form.KacBdSafetyDetailForm;
import enhance.kac.bd.safety.service.KacBdSafetyDetailService;


/**
 * 안전컨설팅 - 상세 action
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * @struts:action path="/kacBdSafetyDetail" name="kacBdSafetyDetailForm"
 *                input="/enhance/kac/bd/safety/kacBdSafetyDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="kacBdSafetyDetail" path="/enhance/kac/bd/safety/kacBdSafetyDetail.jsp"
 *                        redirect="false"
 */
public class KacBdSafetyDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int BD_DETAIL_INIT         = 1001;
    /** 저장 */
    public static final int BD_DETAIL_INPUT        = 1002;
    /** 수정 */
    public static final int BD_DETAIL_UPDATE       = 1003;

    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        KacBdSafetyDetailForm kacBdSafetyDetailForm = (KacBdSafetyDetailForm) form;
        
        switch (kacBdSafetyDetailForm.getStrutsAction())
        {
            case KacBdSafetyDetailAction.BD_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, kacBdSafetyDetailForm);
                returnActionForward = mapping.findForward("kacBdSafetyDetail");
                break;
            case KacBdSafetyDetailAction.BD_DETAIL_INPUT:
            	insertDetail(kacBdSafetyDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case KacBdSafetyDetailAction.BD_DETAIL_UPDATE:
            	updateDetail(kacBdSafetyDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("kacBdSafetyDetail");
                break;
        }

        return returnActionForward;
    }
    
    

    /**
     * 안전컨설팅 상세 조회
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param kacBdSafetyDetailForm
     */
    private void findDetail(HttpServletRequest request, KacBdSafetyDetailForm kacBdSafetyDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	KacBdSafetyDetailService kacBdSafetyDetailService = (KacBdSafetyDetailService)getBean("kacBdSafetyDetailService");
    	
    	KacBdSafetyCommonDTO kacBdSafetyCommonDTO = kacBdSafetyDetailForm.getKacBdSafetyCommonDTO();
    	
    	kacBdSafetyCommonDTO.setCompNo(getUser(request).getCompNo());
        // 조회된 상세 부분
        KacBdSafetyDetailDTO kacBdSafetyDetailDTO = kacBdSafetyDetailService.findDetail(kacBdSafetyCommonDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        kacBdSafetyDetailForm.setKacBdSafetyDetailDTO(kacBdSafetyDetailDTO);
    }
    /**
     * detail insert
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacBdSafetyDetailForm
     * @param request
     */
    private void insertDetail(KacBdSafetyDetailForm kacBdSafetyDetailForm, HttpServletRequest request) throws Exception
    {
        KacBdSafetyDetailService kacBdSafetyDetailService = (KacBdSafetyDetailService) getBean("kacBdSafetyDetailService");
        
        KacBdSafetyDetailDTO kacBdSafetyDetailDTO = kacBdSafetyDetailForm.getKacBdSafetyDetailDTO();
        
        kacBdSafetyDetailDTO.setEnterBy(getUser(request).getUserId());
        kacBdSafetyDetailDTO.setCompNo(getUser(request).getCompNo());
        
        kacBdSafetyDetailService.insertDetail(kacBdSafetyDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    /**
     * detail update
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacBdSafetyDetailForm
     * @param request
     */
    private void updateDetail(KacBdSafetyDetailForm kacBdSafetyDetailForm, HttpServletRequest request) throws Exception
    {
    	KacBdSafetyDetailService kacBdSafetyDetailService = (KacBdSafetyDetailService) getBean("kacBdSafetyDetailService");
        
    	KacBdSafetyDetailDTO kacBdSafetyDetailDTO = kacBdSafetyDetailForm.getKacBdSafetyDetailDTO();
        
        kacBdSafetyDetailDTO.setEnterBy(getUser(request).getUserId());
        kacBdSafetyDetailDTO.setCompNo(getUser(request).getCompNo());
        
        kacBdSafetyDetailService.updateDetail(kacBdSafetyDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
 
}