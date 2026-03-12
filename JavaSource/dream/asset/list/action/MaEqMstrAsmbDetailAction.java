package dream.asset.list.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.list.dto.MaEqMstrAsmbDetailDTO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.form.MaEqMstrAsmbDetailForm;
import dream.asset.list.service.MaEqMstrAsmbDetailService;

/**
 * 설비제원(스펙)
 * @author  kim21017
 * @version $Id: MaEqMstrAsmbDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maEqMstrAsmbDetail" name="maEqMstrAsmbDetailForm"
 *                input="/dream/asset/list/maEqMstrAsmbDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maEqMstrAsmbDetail" path="/dream/asset/list/maEqMstrAsmbDetail.jsp"
 *                        redirect="false"
 */
public class MaEqMstrAsmbDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EQ_MSTR_ASMB_DETAIL_INIT 	= 1001;
    /** 수정 */
    public static final int EQ_MSTR_ASMB_DETAIL_UPDATE 	= 1002;
    /** 입력 */
    public static final int EQ_MSTR_ASMB_DETAIL_INPUT 	= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaEqMstrAsmbDetailForm maEqMstrAsmbDetailForm = (MaEqMstrAsmbDetailForm) form;
        switch (maEqMstrAsmbDetailForm.getStrutsAction())
        {
            case MaEqMstrAsmbDetailAction.EQ_MSTR_ASMB_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, maEqMstrAsmbDetailForm);
                returnActionForward = mapping.findForward("maEqMstrAsmbDetail");
                break;
            case MaEqMstrAsmbDetailAction.EQ_MSTR_ASMB_DETAIL_UPDATE:
            	updateDetail(maEqMstrAsmbDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaEqMstrAsmbDetailAction.EQ_MSTR_ASMB_DETAIL_INPUT:
            	insertDetail(maEqMstrAsmbDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("maEqMstrAsmbDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 설비제원 조회 
     * @author kim2107
     * @version $Id: MaEqMstrAsmbDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maEqMstrAsmbDetailForm
     */
    private void findDetail(HttpServletRequest request, MaEqMstrAsmbDetailForm maEqMstrAsmbDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaEqMstrAsmbDetailService maEqMstrAsmbDetailService = (MaEqMstrAsmbDetailService)getBean("maEqMstrAsmbDetailService");

    	// 설비Id 구함
        String equipId = maEqMstrAsmbDetailForm.getMaEqMstrCommonDTO().getEquipId();
        // 제원id 구함
        String eqAsmbId = maEqMstrAsmbDetailForm.getMaEqMstrAsmbListDTO().getEqAsmbId();
        
        // 조회된 상세 부분
        MaEqMstrAsmbDetailDTO maEqMstrAsmbDetailDTO = maEqMstrAsmbDetailService.findDetail(equipId, eqAsmbId, getUser(request).getCompNo());
        
        // 조회된 상세  셋팅한다.
        maEqMstrAsmbDetailForm.setMaEqMstrAsmbDetailDTO(maEqMstrAsmbDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: MaEqMstrAsmbDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrAsmbDetailForm
     * @param request
     */
    private void updateDetail(MaEqMstrAsmbDetailForm maEqMstrAsmbDetailForm, HttpServletRequest request) throws Exception
    {
    	MaEqMstrAsmbDetailService maEqMstrAsmbDetailService = (MaEqMstrAsmbDetailService) getBean("maEqMstrAsmbDetailService");
        
        MaEqMstrAsmbDetailDTO maEqMstrAsmbDetailDTO = maEqMstrAsmbDetailForm.getMaEqMstrAsmbDetailDTO();
        MaEqMstrCommonDTO maEqMstrCommonDTO = maEqMstrAsmbDetailForm.getMaEqMstrCommonDTO();
        maEqMstrAsmbDetailDTO.setEnterBy(getUser(request).getUserId());
        maEqMstrCommonDTO.setCompNo(getUser(request).getCompNo());
        
        maEqMstrAsmbDetailService.updateDetail(maEqMstrAsmbDetailDTO,maEqMstrCommonDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: MaEqMstrAsmbDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrAsmbDetailForm
     * @param request
     */
    private void insertDetail(MaEqMstrAsmbDetailForm maEqMstrAsmbDetailForm, HttpServletRequest request) throws Exception
    {
    	MaEqMstrAsmbDetailService maEqMstrAsmbDetailService = (MaEqMstrAsmbDetailService) getBean("maEqMstrAsmbDetailService");
        
        MaEqMstrAsmbDetailDTO maEqMstrAsmbDetailDTO = maEqMstrAsmbDetailForm.getMaEqMstrAsmbDetailDTO();
        
        MaEqMstrCommonDTO maEqMstrCommonDTO = maEqMstrAsmbDetailForm.getMaEqMstrCommonDTO();
        maEqMstrAsmbDetailDTO.setEnterBy(getUser(request).getUserId());
        maEqMstrCommonDTO.setCompNo(getUser(request).getCompNo());
        
        maEqMstrAsmbDetailService.insertDetail(maEqMstrAsmbDetailDTO, maEqMstrCommonDTO);
        
        setAjaxStatus(request);
    }
}