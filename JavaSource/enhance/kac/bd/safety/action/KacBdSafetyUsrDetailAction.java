package enhance.kac.bd.safety.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.bd.safety.dto.KacBdSafetyUsrCommonDTO;
import enhance.kac.bd.safety.dto.KacBdSafetyUsrDetailDTO;
import enhance.kac.bd.safety.form.KacBdSafetyUsrDetailForm;
import enhance.kac.bd.safety.service.KacBdSafetyUsrDetailService;


/**
 * 안전컨설팅 수행자 - 상세 action
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * @struts:action path="/kacBdSafetyUsrDetail" name="kacBdSafetyUsrDetailForm"
 *                input="/enhance/kac/bd/safety/kacBdSafetyUsrDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="kacBdSafetyUsrDetail" path="/enhance/kac/bd/safety/kacBdSafetyUsrDetail.jsp"
 *                        redirect="false"
 */
public class KacBdSafetyUsrDetailAction extends AuthAction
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
        KacBdSafetyUsrDetailForm kacBdSafetyUsrDetailForm = (KacBdSafetyUsrDetailForm) form;
        
        switch (kacBdSafetyUsrDetailForm.getStrutsAction())
        {
            case KacBdSafetyUsrDetailAction.BD_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, kacBdSafetyUsrDetailForm);
                returnActionForward = mapping.findForward("kacBdSafetyUsrDetail");
                break;
            case KacBdSafetyUsrDetailAction.BD_DETAIL_INPUT:
            	insertDetail(kacBdSafetyUsrDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case KacBdSafetyUsrDetailAction.BD_DETAIL_UPDATE:
            	updateDetail(kacBdSafetyUsrDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("kacBdSafetyUsrDetail");
                break;
        }

        return returnActionForward;
    }
    
    

    /**
     * 자재재고 상세 조회
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param kacBdSafetyUsrDetailForm
     */
    private void findDetail(HttpServletRequest request, KacBdSafetyUsrDetailForm kacBdSafetyUsrDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	KacBdSafetyUsrDetailService kacBdSafetyUsrDetailService = (KacBdSafetyUsrDetailService)getBean("kacBdSafetyUsrDetailService");
    	
    	KacBdSafetyUsrCommonDTO kacBdSafetyUsrCommonDTO = kacBdSafetyUsrDetailForm.getKacBdSafetyUsrCommonDTO();
    	
    	kacBdSafetyUsrCommonDTO.setCompNo(getUser(request).getCompNo());
        // 조회된 상세 부분
        KacBdSafetyUsrDetailDTO kacBdSafetyUsrDetailDTO = kacBdSafetyUsrDetailService.findDetail(kacBdSafetyUsrCommonDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        kacBdSafetyUsrDetailForm.setKacBdSafetyUsrDetailDTO(kacBdSafetyUsrDetailDTO);
    }
    /**
     * detail insert
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacBdSafetyUsrDetailForm
     * @param request
     */
    private void insertDetail(KacBdSafetyUsrDetailForm kacBdSafetyUsrDetailForm, HttpServletRequest request) throws Exception
    {
        KacBdSafetyUsrDetailService kacBdSafetyUsrDetailService = (KacBdSafetyUsrDetailService) getBean("kacBdSafetyUsrDetailService");
        
        KacBdSafetyUsrDetailDTO kacBdSafetyUsrDetailDTO = kacBdSafetyUsrDetailForm.getKacBdSafetyUsrDetailDTO();
        
        kacBdSafetyUsrDetailDTO.setEnterBy(getUser(request).getUserId());
        kacBdSafetyUsrDetailDTO.setCompNo(getUser(request).getCompNo());
        
        kacBdSafetyUsrDetailService.insertDetail(kacBdSafetyUsrDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    /**
     * detail update
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacBdSafetyUsrDetailForm
     * @param request
     */
    private void updateDetail(KacBdSafetyUsrDetailForm kacBdSafetyUsrDetailForm, HttpServletRequest request) throws Exception
    {
    	KacBdSafetyUsrDetailService kacBdSafetyUsrDetailService = (KacBdSafetyUsrDetailService) getBean("kacBdSafetyUsrDetailService");
        
    	KacBdSafetyUsrDetailDTO kacBdSafetyUsrDetailDTO = kacBdSafetyUsrDetailForm.getKacBdSafetyUsrDetailDTO();
        
        kacBdSafetyUsrDetailDTO.setEnterBy(getUser(request).getUserId());
        kacBdSafetyUsrDetailDTO.setCompNo(getUser(request).getCompNo());
        
        kacBdSafetyUsrDetailService.updateDetail(kacBdSafetyUsrDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }

    
}