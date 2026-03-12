package enhance.ottogi.maeq.mamstr.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.ottogi.maeq.mamstr.dto.MaEqNotesAppDetailDTO;
import enhance.ottogi.maeq.mamstr.form.MaEqNotesAppDetailForm;
import enhance.ottogi.maeq.mamstr.service.MaEqNotesAppDetailService;

/**
 * 설비기안 상세 action
 * @author  kim21017
 * @version $Id: MaEqNotesAppDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maEqNotesAppDetail" name="maEqNotesAppDetailForm"
 *                input="/enhance/ottogi/maeq/mamstr/maEqNotesAppDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maEqNotesAppDetail" path="/enhance/ottogi/maeq/mamstr/maEqNotesAppDetail.jsp"
 *                        redirect="false"
 */
public class MaEqNotesAppDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EQ_MSTR_APP_DETAIL_INIT 		= 1001;
    /** 수정 */
    public static final int EQ_MSTR_APP_DETAIL_UPDATE 		= 1002;
    /** 입력 */
    public static final int EQ_MSTR_APP_DETAIL_INPUT 		= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaEqNotesAppDetailForm maEqNotesAppDetailForm = (MaEqNotesAppDetailForm) form;
        switch (maEqNotesAppDetailForm.getStrutsAction())
        {
            case MaEqNotesAppDetailAction.EQ_MSTR_APP_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, maEqNotesAppDetailForm);
                returnActionForward = mapping.findForward("maEqNotesAppDetail");
                break;
            case MaEqNotesAppDetailAction.EQ_MSTR_APP_DETAIL_UPDATE:
            	updateDetail(maEqNotesAppDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaEqNotesAppDetailAction.EQ_MSTR_APP_DETAIL_INPUT:
            	insertDetail(maEqNotesAppDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("maEqNotesAppDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 설비기안 조회 
     * @author kim2107
     * @version $Id: MaEqNotesAppDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maEqNotesAppDetailForm
     */
    private void findDetail(HttpServletRequest request, MaEqNotesAppDetailForm maEqNotesAppDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaEqNotesAppDetailService maEqNotesAppDetailService = (MaEqNotesAppDetailService)getBean("maEqNotesAppDetailService");

    	// 설비Id 구함
        String equipId = maEqNotesAppDetailForm.getMaEqMstrCommonDTO().getEquipId();
        // 설비기안id 구함
        String eqAppListId = maEqNotesAppDetailForm.getMaEqNotesAppListDTO().getEqAppListId();
        
        // 조회된 상세 부분
        MaEqNotesAppDetailDTO maEqNotesAppDetailDTO = maEqNotesAppDetailService.findDetail(equipId, eqAppListId, getUser(request).getCompNo());
        
        // 조회된 상세  셋팅한다.
        maEqNotesAppDetailForm.setMaEqNotesAppDetailDTO(maEqNotesAppDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: MaEqNotesAppDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqNotesAppDetailForm
     * @param request
     */
    private void updateDetail(MaEqNotesAppDetailForm maEqNotesAppDetailForm, HttpServletRequest request) throws Exception
    {
    	MaEqNotesAppDetailService maEqNotesAppDetailService = (MaEqNotesAppDetailService) getBean("maEqNotesAppDetailService");
        
        MaEqNotesAppDetailDTO maEqNotesAppDetailDTO = maEqNotesAppDetailForm.getMaEqNotesAppDetailDTO();
        MaEqMstrCommonDTO maEqMstrCommonDTO = maEqNotesAppDetailForm.getMaEqMstrCommonDTO();
        maEqNotesAppDetailDTO.setEnterBy(getUser(request).getUserId());
        maEqMstrCommonDTO.setCompNo(getUser(request).getCompNo());
        
        maEqNotesAppDetailService.updateDetail(maEqNotesAppDetailDTO,maEqMstrCommonDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: MaEqNotesAppDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqNotesAppDetailForm
     * @param request
     */
    private void insertDetail(MaEqNotesAppDetailForm maEqNotesAppDetailForm, HttpServletRequest request) throws Exception
    {
    	MaEqNotesAppDetailService maEqNotesAppDetailService = (MaEqNotesAppDetailService) getBean("maEqNotesAppDetailService");
        
        MaEqNotesAppDetailDTO maEqNotesAppDetailDTO = maEqNotesAppDetailForm.getMaEqNotesAppDetailDTO();
        
        MaEqMstrCommonDTO maEqMstrCommonDTO = maEqNotesAppDetailForm.getMaEqMstrCommonDTO();
        maEqNotesAppDetailDTO.setEnterBy(getUser(request).getUserId());
        maEqMstrCommonDTO.setCompNo(getUser(request).getCompNo());
        
        maEqNotesAppDetailService.insertDetail(maEqNotesAppDetailDTO, maEqMstrCommonDTO);
        
        setAjaxStatus(request);
    }
}