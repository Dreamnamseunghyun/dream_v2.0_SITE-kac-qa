package enhance.kac.bd.mng.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.bd.mng.dto.KacBdCommonDTO;
import enhance.kac.bd.mng.dto.KacBdDetailDTO;
import enhance.kac.bd.mng.dto.KacBdEquipDetailDTO;
import enhance.kac.bd.mng.form.KacBdEquipDetailForm;
import enhance.kac.bd.mng.service.KacBdEquipDetailService;

/**
 * 예방설비
 * @author  kim21017
 * @version $Id: KacBdEquipDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/kacBdEquipDetail" name="kacBdEquipDetailForm"
 *                input="/enhance/kac/bd/mng/kacBdEquipDetail.jsp" scope="request"
 *                validate="false"
 */
public class KacBdEquipDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int BD_EQ_DETAIL_INIT 		= 1001;
    /** 수정 */
    public static final int BD_EQ_DETAIL_UPDATE 	= 1002;
    /** 입력 */
    public static final int BD_EQ_DETAIL_INPUT 	    = 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        KacBdEquipDetailForm kacBdEquipDetailForm = (KacBdEquipDetailForm) form;
        switch (kacBdEquipDetailForm.getStrutsAction())
        {
            case KacBdEquipDetailAction.BD_EQ_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, kacBdEquipDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case KacBdEquipDetailAction.BD_EQ_DETAIL_UPDATE:
            	updateDetail(kacBdEquipDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case KacBdEquipDetailAction.BD_EQ_DETAIL_INPUT:
            	insertDetail(kacBdEquipDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 상세 조회
     * @author kim2107
     * @version $Id: KacBdEquipDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param kacBdEquipDetailForm
     */
    private void findDetail(HttpServletRequest request, KacBdEquipDetailForm kacBdEquipDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	KacBdEquipDetailService kacBdEquipDetailService = (KacBdEquipDetailService)getBean("kacBdEquipDetailService");
    	KacBdCommonDTO kacBdCommonDTO = kacBdEquipDetailForm.getKacBdCommonDTO();
    	KacBdDetailDTO kacBdDetailDTO = kacBdEquipDetailForm.getKacBdDetailDTO();
    	
        // 조회된 상세 부분
        KacBdEquipDetailDTO kacBdEquipDetailDTO = kacBdEquipDetailService.findDetail(kacBdCommonDTO, kacBdDetailDTO, getUser(request));
        // 조회된 상세  셋팅한다.
        kacBdEquipDetailForm.setKacBdEquipDetailDTO(kacBdEquipDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: KacBdEquipDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param kacBdEquipDetailForm
     * @param request
     */
    private void updateDetail(KacBdEquipDetailForm kacBdEquipDetailForm, HttpServletRequest request) throws Exception
    {
    	KacBdEquipDetailService kacBdEquipDetailService = (KacBdEquipDetailService) getBean("kacBdEquipDetailService");
        
        KacBdEquipDetailDTO kacBdEquipDetailDTO = kacBdEquipDetailForm.getKacBdEquipDetailDTO();
        KacBdCommonDTO kacBdCommonDTO = kacBdEquipDetailForm.getKacBdCommonDTO();
        kacBdEquipDetailDTO.setEnterBy(getUser(request).getUserId());
        kacBdCommonDTO.setCompNo(getUser(request).getCompNo());
        KacBdDetailDTO kacBdDetailDTO = kacBdEquipDetailForm.getKacBdDetailDTO();
        
        kacBdEquipDetailService.updateDetail(kacBdEquipDetailDTO, kacBdCommonDTO, kacBdDetailDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: KacBdEquipDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param kacBdEquipDetailForm
     * @param request
     */
    private void insertDetail(KacBdEquipDetailForm kacBdEquipDetailForm, HttpServletRequest request) throws Exception
    {
    	KacBdEquipDetailService kacBdEquipDetailService = (KacBdEquipDetailService) getBean("kacBdEquipDetailService");
        
        KacBdEquipDetailDTO kacBdEquipDetailDTO = kacBdEquipDetailForm.getKacBdEquipDetailDTO();
        
        KacBdCommonDTO kacBdCommonDTO = kacBdEquipDetailForm.getKacBdCommonDTO();
        kacBdEquipDetailDTO.setEnterBy(getUser(request).getUserId());
        kacBdCommonDTO.setCompNo(getUser(request).getCompNo());
        KacBdDetailDTO kacBdDetailDTO = kacBdEquipDetailForm.getKacBdDetailDTO();
        
        kacBdEquipDetailService.insertDetail(kacBdEquipDetailDTO, kacBdCommonDTO, kacBdDetailDTO);
        
        setAjaxStatus(request);
    }
}