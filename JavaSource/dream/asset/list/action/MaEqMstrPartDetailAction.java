package dream.asset.list.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqMstrPartDetailDTO;
import dream.asset.list.form.MaEqMstrPartDetailForm;
import dream.asset.list.service.MaEqMstrPartDetailService;

/**
 * 구성자재
 * @author  kim21017
 * @version $Id: MaEqMstrPartDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maEqMstrPartDetail" name="maEqMstrPartDetailForm"
 *                input="/dream/asset/list/maEqMstrPartDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maEqMstrPartDetail" path="/dream/asset/list/maEqMstrPartDetail.jsp"
 *                        redirect="false"
 */
public class MaEqMstrPartDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EQ_MSTR_PART_DETAIL_INIT 	= 1001;
    /** 수정 */
    public static final int EQ_MSTR_PART_DETAIL_UPDATE 	= 1002;
    /** 입력 */
    public static final int EQ_MSTR_PART_DETAIL_INPUT 	= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaEqMstrPartDetailForm maEqMstrPartDetailForm = (MaEqMstrPartDetailForm) form;
        switch (maEqMstrPartDetailForm.getStrutsAction())
        {
            case MaEqMstrPartDetailAction.EQ_MSTR_PART_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, maEqMstrPartDetailForm);
                returnActionForward = mapping.findForward("maEqMstrPartDetail");
                break;
            case MaEqMstrPartDetailAction.EQ_MSTR_PART_DETAIL_UPDATE:
            	updateDetail(maEqMstrPartDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaEqMstrPartDetailAction.EQ_MSTR_PART_DETAIL_INPUT:
            	insertDetail(maEqMstrPartDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("maEqMstrPartDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 구성자재 조회 
     * @author kim2107
     * @version $Id: MaEqMstrPartDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maEqMstrPartDetailForm
     */
    private void findDetail(HttpServletRequest request, MaEqMstrPartDetailForm maEqMstrPartDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaEqMstrPartDetailService maEqMstrPartDetailService = (MaEqMstrPartDetailService)getBean("maEqMstrPartDetailService");

    	// 설비Id 구함
        String equipId = maEqMstrPartDetailForm.getMaEqMstrCommonDTO().getEquipId();
        // 설비자재id 구함
        String eqPartId = maEqMstrPartDetailForm.getMaEqMstrPartListDTO().getEqPartId();
        
        // 조회된 상세 부분
        MaEqMstrPartDetailDTO maEqMstrPartDetailDTO = maEqMstrPartDetailService.findDetail(equipId, eqPartId, getUser(request));
        
        // 조회된 상세  셋팅한다.
        maEqMstrPartDetailForm.setMaEqMstrPartDetailDTO(maEqMstrPartDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: MaEqMstrPartDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrPartDetailForm
     * @param request
     */
    private void updateDetail(MaEqMstrPartDetailForm maEqMstrPartDetailForm, HttpServletRequest request) throws Exception
    {
    	MaEqMstrPartDetailService maEqMstrPartDetailService = (MaEqMstrPartDetailService) getBean("maEqMstrPartDetailService");
        
        MaEqMstrPartDetailDTO maEqMstrPartDetailDTO = maEqMstrPartDetailForm.getMaEqMstrPartDetailDTO();
        MaEqMstrCommonDTO maEqMstrCommonDTO = maEqMstrPartDetailForm.getMaEqMstrCommonDTO();
        maEqMstrPartDetailDTO.setEnterBy(getUser(request).getUserId());
        maEqMstrCommonDTO.setCompNo(getUser(request).getCompNo());
        
        maEqMstrPartDetailService.updateDetail(maEqMstrPartDetailDTO,maEqMstrCommonDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: MaEqMstrPartDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrPartDetailForm
     * @param request
     */
    private void insertDetail(MaEqMstrPartDetailForm maEqMstrPartDetailForm, HttpServletRequest request) throws Exception
    {
    	MaEqMstrPartDetailService maEqMstrPartDetailService = (MaEqMstrPartDetailService) getBean("maEqMstrPartDetailService");
        
        MaEqMstrPartDetailDTO maEqMstrPartDetailDTO = maEqMstrPartDetailForm.getMaEqMstrPartDetailDTO();
        
        MaEqMstrCommonDTO maEqMstrCommonDTO = maEqMstrPartDetailForm.getMaEqMstrCommonDTO();
        maEqMstrPartDetailDTO.setEnterBy(getUser(request).getUserId());
        maEqMstrCommonDTO.setCompNo(getUser(request).getCompNo());
        
        maEqMstrPartDetailService.insertDetail(maEqMstrPartDetailDTO, maEqMstrCommonDTO);
        
        setAjaxStatus(request);
    }
}