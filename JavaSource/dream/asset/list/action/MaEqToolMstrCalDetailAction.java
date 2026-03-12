package dream.asset.list.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqToolMstrCalDetailDTO;
import dream.asset.list.form.MaEqToolMstrCalDetailForm;
import dream.asset.list.service.MaEqToolMstrCalDetailService;

/**
 * 설비제원(스펙)
 * @author  kim21017
 * @version $Id: MaEqToolMstrCalDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maEqToolMstrCalDetail" name="maEqToolMstrCalDetailForm"
 *                input="/dream/asset/list/maEqToolMstrCalDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maEqToolMstrCalDetail" path="/dream/asset/list/maEqToolMstrCalDetail.jsp"
 *                        redirect="false"
 */
public class MaEqToolMstrCalDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EQ_MSTR_CAL_DETAIL_INIT 	= 1001;
    /** 수정 */
    public static final int EQ_MSTR_CAL_DETAIL_UPDATE 	= 1002;
    /** 입력 */
    public static final int EQ_MSTR_CAL_DETAIL_INPUT 	= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaEqToolMstrCalDetailForm maEqToolMstrCalDetailForm = (MaEqToolMstrCalDetailForm) form;
        switch (maEqToolMstrCalDetailForm.getStrutsAction())
        {
            case MaEqToolMstrCalDetailAction.EQ_MSTR_CAL_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, maEqToolMstrCalDetailForm);
                returnActionForward = mapping.findForward("maEqToolMstrCalDetail");
                break;
            case MaEqToolMstrCalDetailAction.EQ_MSTR_CAL_DETAIL_UPDATE:
            	updateDetail(maEqToolMstrCalDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaEqToolMstrCalDetailAction.EQ_MSTR_CAL_DETAIL_INPUT:
            	insertDetail(maEqToolMstrCalDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("maEqToolMstrCalDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 설비제원 조회 
     * @author kim2107
     * @version $Id: MaEqToolMstrCalDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maEqToolMstrCalDetailForm
     */
    private void findDetail(HttpServletRequest request, MaEqToolMstrCalDetailForm maEqToolMstrCalDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaEqToolMstrCalDetailService maEqToolMstrCalDetailService = (MaEqToolMstrCalDetailService)getBean("maEqToolMstrCalDetailService");

    	// 설비Id 구함
        String equipId = maEqToolMstrCalDetailForm.getMaEqMstrCommonDTO().getEquipId();
        // key 
        String eqtoolhist_id = maEqToolMstrCalDetailForm.getMaEqToolMstrCalListDTO().getEqToolHistId();
        // 조회된 상세 부분
        MaEqToolMstrCalDetailDTO maEqToolMstrCalDetailDTO = maEqToolMstrCalDetailService.findDetail(equipId, getUser(request).getCompNo(), eqtoolhist_id);
        
        // 조회된 상세  셋팅한다.
        maEqToolMstrCalDetailForm.setMaEqToolMstrCalDetailDTO(maEqToolMstrCalDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: MaEqToolMstrCalDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqToolMstrCalDetailForm
     * @param request
     */
    private void updateDetail(MaEqToolMstrCalDetailForm maEqToolMstrCalDetailForm, HttpServletRequest request) throws Exception
    {
    	MaEqToolMstrCalDetailService maEqToolMstrCalDetailService = (MaEqToolMstrCalDetailService) getBean("maEqToolMstrCalDetailService");
        
        MaEqToolMstrCalDetailDTO maEqToolMstrCalDetailDTO = maEqToolMstrCalDetailForm.getMaEqToolMstrCalDetailDTO();
        MaEqMstrCommonDTO maEqMstrCommonDTO = maEqToolMstrCalDetailForm.getMaEqMstrCommonDTO();
        maEqToolMstrCalDetailDTO.setEnterBy(getUser(request).getUserId());
        maEqMstrCommonDTO.setCompNo(getUser(request).getCompNo());
        
        maEqToolMstrCalDetailService.updateDetail(maEqToolMstrCalDetailDTO,maEqMstrCommonDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: MaEqToolMstrCalDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqToolMstrCalDetailForm
     * @param request
     */
    private void insertDetail(MaEqToolMstrCalDetailForm maEqToolMstrCalDetailForm, HttpServletRequest request) throws Exception
    {
    	MaEqToolMstrCalDetailService maEqToolMstrCalDetailService = (MaEqToolMstrCalDetailService) getBean("maEqToolMstrCalDetailService");
        
        MaEqToolMstrCalDetailDTO maEqToolMstrCalDetailDTO = maEqToolMstrCalDetailForm.getMaEqToolMstrCalDetailDTO();
        
        MaEqMstrCommonDTO maEqMstrCommonDTO = maEqToolMstrCalDetailForm.getMaEqMstrCommonDTO();
        maEqToolMstrCalDetailDTO.setEnterBy(getUser(request).getUserId());
        maEqMstrCommonDTO.setCompNo(getUser(request).getCompNo());
        
        maEqToolMstrCalDetailService.insertDetail(maEqToolMstrCalDetailDTO, maEqMstrCommonDTO);
        
        setAjaxStatus(request);
    }
}