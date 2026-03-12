package enhance.ottogi.maeq.mamstr.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.ottogi.maeq.mamstr.dto.MaEqMstrVendorDetailDTO;
import enhance.ottogi.maeq.mamstr.form.MaEqMstrVendorDetailForm;
import enhance.ottogi.maeq.mamstr.service.MaEqMstrVendorDetailService;

/**
 * 설비거래처 상세 action
 * @author  kim21017
 * @version $Id: MaEqMstrVendorDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maEqMstrVendorDetail" name="maEqMstrVendorDetailForm"
 *                input="/enhance/ottogi/maeq/mamstr/maEqMstrVendorDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maEqMstrVendorDetail" path="/enhance/ottogi/maeq/mamstr/maEqMstrVendorDetail.jsp"
 *                        redirect="false"
 */
public class MaEqMstrVendorDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EQ_MSTR_VENDOR_DETAIL_INIT 		= 1001;
    /** 수정 */
    public static final int EQ_MSTR_VENDOR_DETAIL_UPDATE 	= 1002;
    /** 입력 */
    public static final int EQ_MSTR_VENDOR_DETAIL_INPUT 		= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaEqMstrVendorDetailForm maEqMstrVendorDetailForm = (MaEqMstrVendorDetailForm) form;
        switch (maEqMstrVendorDetailForm.getStrutsAction())
        {
            case MaEqMstrVendorDetailAction.EQ_MSTR_VENDOR_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, maEqMstrVendorDetailForm);
                returnActionForward = mapping.findForward("maEqMstrVendorDetail");
                break;
            case MaEqMstrVendorDetailAction.EQ_MSTR_VENDOR_DETAIL_UPDATE:
            	updateDetail(maEqMstrVendorDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaEqMstrVendorDetailAction.EQ_MSTR_VENDOR_DETAIL_INPUT:
            	insertDetail(maEqMstrVendorDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("maEqMstrVendorDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 설비거래처 조회 
     * @author kim2107
     * @version $Id: MaEqMstrVendorDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maEqMstrVendorDetailForm
     */
    private void findDetail(HttpServletRequest request, MaEqMstrVendorDetailForm maEqMstrVendorDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaEqMstrVendorDetailService maEqMstrVendorDetailService = (MaEqMstrVendorDetailService)getBean("maEqMstrVendorDetailService");

    	// 설비Id 구함
        String equipId = maEqMstrVendorDetailForm.getMaEqMstrCommonDTO().getEquipId();
        // 설비거래처id 구함
        String eqVendorId = maEqMstrVendorDetailForm.getMaEqMstrVendorListDTO().getEqVendorId();
        
        // 조회된 상세 부분
        MaEqMstrVendorDetailDTO maEqMstrVendorDetailDTO = maEqMstrVendorDetailService.findDetail(equipId, eqVendorId, getUser(request).getCompNo());
        
        // 조회된 상세  셋팅한다.
        maEqMstrVendorDetailForm.setMaEqMstrVendorDetailDTO(maEqMstrVendorDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: MaEqMstrVendorDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrVendorDetailForm
     * @param request
     */
    private void updateDetail(MaEqMstrVendorDetailForm maEqMstrVendorDetailForm, HttpServletRequest request) throws Exception
    {
    	MaEqMstrVendorDetailService maEqMstrVendorDetailService = (MaEqMstrVendorDetailService) getBean("maEqMstrVendorDetailService");
        
        MaEqMstrVendorDetailDTO maEqMstrVendorDetailDTO = maEqMstrVendorDetailForm.getMaEqMstrVendorDetailDTO();
        MaEqMstrCommonDTO maEqMstrCommonDTO = maEqMstrVendorDetailForm.getMaEqMstrCommonDTO();
        maEqMstrVendorDetailDTO.setEnterBy(getUser(request).getUserId());
        maEqMstrCommonDTO.setCompNo(getUser(request).getCompNo());
        
        maEqMstrVendorDetailService.updateDetail(maEqMstrVendorDetailDTO,maEqMstrCommonDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: MaEqMstrVendorDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrVendorDetailForm
     * @param request
     */
    private void insertDetail(MaEqMstrVendorDetailForm maEqMstrVendorDetailForm, HttpServletRequest request) throws Exception
    {
    	MaEqMstrVendorDetailService maEqMstrVendorDetailService = (MaEqMstrVendorDetailService) getBean("maEqMstrVendorDetailService");
        
        MaEqMstrVendorDetailDTO maEqMstrVendorDetailDTO = maEqMstrVendorDetailForm.getMaEqMstrVendorDetailDTO();
        
        MaEqMstrCommonDTO maEqMstrCommonDTO = maEqMstrVendorDetailForm.getMaEqMstrCommonDTO();
        maEqMstrVendorDetailDTO.setEnterBy(getUser(request).getUserId());
        maEqMstrCommonDTO.setCompNo(getUser(request).getCompNo());
        
        maEqMstrVendorDetailService.insertDetail(maEqMstrVendorDetailDTO, maEqMstrCommonDTO);
        
        setAjaxStatus(request);
    }
}