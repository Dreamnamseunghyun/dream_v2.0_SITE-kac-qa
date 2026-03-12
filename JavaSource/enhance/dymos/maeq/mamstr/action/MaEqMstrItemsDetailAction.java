package enhance.dymos.maeq.mamstr.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.dymos.maeq.mamstr.dto.MaEqMstrItemsDetailDTO;
import enhance.dymos.maeq.mamstr.form.MaEqMstrItemsDetailForm;
import enhance.dymos.maeq.mamstr.service.MaEqMstrItemsDetailService;

/**
 * 설비(스펙)
 * @author  kim21017
 * @version $Id: MaEqMstrItemsDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maEqMstrItemsDetail" name="maEqMstrItemsDetailForm"
 *                input="/enhance/dymos/maeq/mamstr/maEqMstrItemsDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maEqMstrItemsDetail" path="/enhance/dymos/maeq/mamstr/maEqMstrItemsDetail.jsp"
 *                        redirect="false"
 */
public class MaEqMstrItemsDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EQ_MSTR_ITEMS_DETAIL_INIT 	= 1001;
    /** 수정 */
    public static final int EQ_MSTR_ITEMS_DETAIL_UPDATE 	= 1002;
    /** 입력 */
    public static final int EQ_MSTR_ITEMS_DETAIL_INPUT 	= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaEqMstrItemsDetailForm maEqMstrItemsDetailForm = (MaEqMstrItemsDetailForm) form;
        switch (maEqMstrItemsDetailForm.getStrutsAction())
        {
            case MaEqMstrItemsDetailAction.EQ_MSTR_ITEMS_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, maEqMstrItemsDetailForm);
                returnActionForward = mapping.findForward("maEqMstrItemsDetail");
                break;
            case MaEqMstrItemsDetailAction.EQ_MSTR_ITEMS_DETAIL_UPDATE:
            	updateDetail(maEqMstrItemsDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaEqMstrItemsDetailAction.EQ_MSTR_ITEMS_DETAIL_INPUT:
            	insertDetail(maEqMstrItemsDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("maEqMstrItemsDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 설비 조회 
     * @author kim2107
     * @version $Id: MaEqMstrItemsDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maEqMstrItemsDetailForm
     */
    private void findDetail(HttpServletRequest request, MaEqMstrItemsDetailForm maEqMstrItemsDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaEqMstrItemsDetailService maEqMstrItemsDetailService = (MaEqMstrItemsDetailService)getBean("maEqMstrItemsDetailService");

    	// 설비Id 구함
        String equipId = maEqMstrItemsDetailForm.getMaEqMstrCommonDTO().getEquipId();
        // 악세사리id 구함
        String eqItemsId = maEqMstrItemsDetailForm.getMaEqMstrItemsListDTO().getEqItemsId();
        
        // 조회된 상세 부분
        MaEqMstrItemsDetailDTO maEqMstrItemsDetailDTO = maEqMstrItemsDetailService.findDetail(equipId, eqItemsId, getUser(request));
        
        // 조회된 상세  셋팅한다.
        maEqMstrItemsDetailForm.setMaEqMstrItemsDetailDTO(maEqMstrItemsDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: MaEqMstrItemsDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrItemsDetailForm
     * @param request
     */
    private void updateDetail(MaEqMstrItemsDetailForm maEqMstrItemsDetailForm, HttpServletRequest request) throws Exception
    {
    	MaEqMstrItemsDetailService maEqMstrItemsDetailService = (MaEqMstrItemsDetailService) getBean("maEqMstrItemsDetailService");
        
        MaEqMstrItemsDetailDTO maEqMstrItemsDetailDTO = maEqMstrItemsDetailForm.getMaEqMstrItemsDetailDTO();
        MaEqMstrCommonDTO maEqMstrCommonDTO = maEqMstrItemsDetailForm.getMaEqMstrCommonDTO();
        maEqMstrItemsDetailDTO.setEnterBy(getUser(request).getUserId());
        maEqMstrCommonDTO.setCompNo(getUser(request).getCompNo());
        
        maEqMstrItemsDetailService.updateDetail(maEqMstrItemsDetailDTO,maEqMstrCommonDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: MaEqMstrItemsDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrItemsDetailForm
     * @param request
     */
    private void insertDetail(MaEqMstrItemsDetailForm maEqMstrItemsDetailForm, HttpServletRequest request) throws Exception
    {
    	MaEqMstrItemsDetailService maEqMstrItemsDetailService = (MaEqMstrItemsDetailService) getBean("maEqMstrItemsDetailService");
        
        MaEqMstrItemsDetailDTO maEqMstrItemsDetailDTO = maEqMstrItemsDetailForm.getMaEqMstrItemsDetailDTO();
        
        MaEqMstrCommonDTO maEqMstrCommonDTO = maEqMstrItemsDetailForm.getMaEqMstrCommonDTO();
        maEqMstrItemsDetailDTO.setEnterBy(getUser(request).getUserId());
        maEqMstrCommonDTO.setCompNo(getUser(request).getCompNo());
        
        maEqMstrItemsDetailService.insertDetail(maEqMstrItemsDetailDTO, maEqMstrCommonDTO);
        
        setAjaxStatus(request);
    }
}