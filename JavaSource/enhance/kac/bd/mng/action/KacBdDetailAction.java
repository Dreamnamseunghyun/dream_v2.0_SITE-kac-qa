package enhance.kac.bd.mng.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.bd.mng.dto.KacBdCommonDTO;
import enhance.kac.bd.mng.dto.KacBdDetailDTO;
import enhance.kac.bd.mng.form.KacBdDetailForm;
import enhance.kac.bd.mng.service.KacBdDetailService;


/**
 * 장애보고 - 상세 action
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 * @struts:action path="/kacBdDetail" name="kacBdDetailForm"
 *                input="/enhance/kac/bd/mng/kacBdDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="kacBdDetail" path="/enhance/kac/bd/mng/kacBdDetail.jsp"
 *                        redirect="false"
 */
public class KacBdDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int BD_DETAIL_INIT         = 1001;
    /** 저장 */
    public static final int BD_DETAIL_INPUT        = 1002;
    /** 수정 */
    public static final int BD_DETAIL_UPDATE       = 1003;
    /** 완료 */
    public static final int BD_STATUS_UPDATE       = 1004;

    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        KacBdDetailForm kacBdDetailForm = (KacBdDetailForm) form;
        
        switch (kacBdDetailForm.getStrutsAction())
        {
            case KacBdDetailAction.BD_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, kacBdDetailForm);
                returnActionForward = mapping.findForward("kacBdDetail");
                break;
            case KacBdDetailAction.BD_DETAIL_INPUT:
            	insertDetail(kacBdDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case KacBdDetailAction.BD_DETAIL_UPDATE:
            	updateDetail(kacBdDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case KacBdDetailAction.BD_STATUS_UPDATE:
                bdStatusUpdate(kacBdDetailForm,request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.findForward("kacBdDetail");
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
     * @param kacBdDetailForm
     */
    private void findDetail(HttpServletRequest request, KacBdDetailForm kacBdDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	KacBdDetailService kacBdDetailService = (KacBdDetailService)getBean("kacBdDetailService");
    	
    	KacBdCommonDTO kacBdCommonDTO = kacBdDetailForm.getKacBdCommonDTO();
    	
    	kacBdCommonDTO.setCompNo(getUser(request).getCompNo());
        // 조회된 상세 부분
        KacBdDetailDTO kacBdDetailDTO = kacBdDetailService.findDetail(kacBdCommonDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        kacBdDetailForm.setKacBdDetailDTO(kacBdDetailDTO);
    }
    /**
     * detail insert
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacBdDetailForm
     * @param request
     */
    private void insertDetail(KacBdDetailForm kacBdDetailForm, HttpServletRequest request) throws Exception
    {
        KacBdDetailService kacBdDetailService = (KacBdDetailService) getBean("kacBdDetailService");
        
        KacBdDetailDTO kacBdDetailDTO = kacBdDetailForm.getKacBdDetailDTO();
        
        kacBdDetailDTO.setEnterBy(getUser(request).getUserId());
        kacBdDetailDTO.setCompNo(getUser(request).getCompNo());
        
        kacBdDetailService.insertDetail(kacBdDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    /**
     * detail update
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacBdDetailForm
     * @param request
     */
    private void updateDetail(KacBdDetailForm kacBdDetailForm, HttpServletRequest request) throws Exception
    {
    	KacBdDetailService kacBdDetailService = (KacBdDetailService) getBean("kacBdDetailService");
        
    	KacBdDetailDTO kacBdDetailDTO = kacBdDetailForm.getKacBdDetailDTO();
        
        kacBdDetailDTO.setEnterBy(getUser(request).getUserId());
        kacBdDetailDTO.setCompNo(getUser(request).getCompNo());
        
        kacBdDetailService.updateDetail(kacBdDetailDTO, getUser(request));
        
        setAjaxStatus(request);
    }
    
    
    /**
     * status update
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacBdDetailForm
     * @param request
     */
    private void bdStatusUpdate(KacBdDetailForm kacBdDetailForm, HttpServletRequest request) throws Exception
    {
        KacBdDetailService kacBdDetailService = (KacBdDetailService) getBean("kacBdDetailService");
        
        KacBdDetailDTO kacBdDetailDTO = kacBdDetailForm.getKacBdDetailDTO();
        
        kacBdDetailDTO.setEnterBy(getUser(request).getUserId());
        kacBdDetailDTO.setCompNo(getUser(request).getCompNo());
        //완료를 누르면 완료 누른사람의 회원Id가 들어옴
        kacBdDetailDTO.setConfirmId(getUser(request).getEmpId());
        
        int isVal=kacBdDetailService.bdStatusUpdate(kacBdDetailDTO);
        
        setAjaxDesc(request, isVal);
    }

   
    
    
}