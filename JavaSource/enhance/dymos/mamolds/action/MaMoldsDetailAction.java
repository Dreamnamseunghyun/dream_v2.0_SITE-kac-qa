package enhance.dymos.mamolds.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.mamolds.dto.MaMoldsDetailDTO;
import enhance.dymos.mamolds.form.MaMoldsDetailForm;
import enhance.dymos.mamolds.service.MaMoldsDetailService;

/**
 * 금형관리 - 상세 action
 * 
 * @author 
 * @version $Id: $
 * @since 1.0
 * @struts:action path="/maMoldsDetail" name="maMoldsDetailForm"
 *                input="/enhance/dymos/mamolds/maMoldsDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maMoldsDetail" path="/enhance/dymos/mamolds/maMoldsDetail.jsp"
 *                        redirect="false"
 */
public class MaMoldsDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int MOLDS_DETAIL_INIT 			= 1001;
    /** 저장 */
    public static final int MOLDS_DETAIL_UPDATE 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaMoldsDetailForm maMoldsDetailForm = (MaMoldsDetailForm) form;
        
        switch (maMoldsDetailForm.getStrutsAction())
        {
            case MaMoldsDetailAction.MOLDS_DETAIL_INIT:
                this.findDetail(request, maMoldsDetailForm);
                returnActionForward = mapping.findForward("maMoldsDetail");
                break;
            case MaMoldsDetailAction.MOLDS_DETAIL_UPDATE:
            	updateDetail(maMoldsDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("maMoldsDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 금형관리 상세 조회
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param maMoldsDetailForm
     */
    private void findDetail(HttpServletRequest request, MaMoldsDetailForm maMoldsDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaMoldsDetailService maMoldsDetailService = (MaMoldsDetailService)getBean("maMoldsDetailService");

        String equipId = maMoldsDetailForm.getMaMoldsCommonDTO().getEquipId();
        
        // 조회된 상세 부분
        MaMoldsDetailDTO maMoldsDetailDTO = maMoldsDetailService.findDetail(getUser(request), equipId);
        
        // 조회된 상세  셋팅한다.
        maMoldsDetailForm.setMaMoldsDetailDTO(maMoldsDetailDTO);
    }
    
    /**
     * detail update
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maMoldsDetailForm
     * @param request
     */
    private void updateDetail(MaMoldsDetailForm maMoldsDetailForm, HttpServletRequest request) throws Exception
    {
    	MaMoldsDetailService maMoldsDetailService = (MaMoldsDetailService) getBean("maMoldsDetailService");
        
        MaMoldsDetailDTO maMoldsDetailDTO = maMoldsDetailForm.getMaMoldsDetailDTO();
        
        maMoldsDetailDTO.setCompNo((getUser(request).getCompNo()));
        
        maMoldsDetailService.updateDetail(maMoldsDetailDTO,getUser(request));
        
        setAjaxStatus(request);
    }
    
}