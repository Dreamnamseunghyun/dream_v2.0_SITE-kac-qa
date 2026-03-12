package dream.asset.list.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqToolMstrWoDetailDTO;
import dream.asset.list.form.MaEqToolMstrWoDetailForm;
import dream.asset.list.service.MaEqToolMstrWoDetailService;

/**
 * 측정기기이력 상세
 * @author  kim21017
 * @version $Id: MaEqToolMstrWoDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maEqToolMstrWoDetail" name="maEqToolMstrWoDetailForm"
 *                input="/dream/asset/list/maEqToolMstrWoDetail.jsp" scope="request"
 *                validate="false"
 */
public class MaEqToolMstrWoDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EQ_MSTR_WO_DETAIL_INIT 		= 1001;
    /** 수정 */
    public static final int EQ_MSTR_WO_DETAIL_UPDATE 	= 1002;
    /** 입력 */
    public static final int EQ_MSTR_WO_DETAIL_INPUT 	= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaEqToolMstrWoDetailForm maEqToolMstrWoDetailForm = (MaEqToolMstrWoDetailForm) form;
        switch (maEqToolMstrWoDetailForm.getStrutsAction())
        {
            case MaEqToolMstrWoDetailAction.EQ_MSTR_WO_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, maEqToolMstrWoDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case MaEqToolMstrWoDetailAction.EQ_MSTR_WO_DETAIL_UPDATE:
            	updateDetail(maEqToolMstrWoDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaEqToolMstrWoDetailAction.EQ_MSTR_WO_DETAIL_INPUT:
            	insertDetail(maEqToolMstrWoDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    private void findDetail(HttpServletRequest request, MaEqToolMstrWoDetailForm maEqToolMstrWoDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaEqToolMstrWoDetailService maEqToolMstrWoDetailService = (MaEqToolMstrWoDetailService)getBean("maEqToolMstrWoDetailService");

    	// 설비Id 구함
        String equipId = maEqToolMstrWoDetailForm.getMaEqMstrCommonDTO().getEquipId();
        // key 
        String eqtoolwohistId = maEqToolMstrWoDetailForm.getMaEqToolMstrWoListDTO().getEqToolWoHistId();
        // 조회된 상세 부분
        MaEqToolMstrWoDetailDTO maEqToolMstrWoDetailDTO = maEqToolMstrWoDetailService.findDetail(equipId, getUser(request).getCompNo(), eqtoolwohistId);
        
        // 조회된 상세  셋팅한다.
        maEqToolMstrWoDetailForm.setMaEqToolMstrWoDetailDTO(maEqToolMstrWoDetailDTO);
    }
   
    private void updateDetail(MaEqToolMstrWoDetailForm maEqToolMstrWoDetailForm, HttpServletRequest request) throws Exception
    {
    	MaEqToolMstrWoDetailService maEqToolMstrWoDetailService = (MaEqToolMstrWoDetailService) getBean("maEqToolMstrWoDetailService");
        
        MaEqToolMstrWoDetailDTO maEqToolMstrWoDetailDTO = maEqToolMstrWoDetailForm.getMaEqToolMstrWoDetailDTO();
        MaEqMstrCommonDTO maEqMstrCommonDTO = maEqToolMstrWoDetailForm.getMaEqMstrCommonDTO();
        maEqToolMstrWoDetailDTO.setEnterBy(getUser(request).getUserId());
        maEqMstrCommonDTO.setCompNo(getUser(request).getCompNo());
        
        maEqToolMstrWoDetailService.updateDetail(maEqToolMstrWoDetailDTO,maEqMstrCommonDTO);
        
        setAjaxStatus(request);
    }
   
    private void insertDetail(MaEqToolMstrWoDetailForm maEqToolMstrWoDetailForm, HttpServletRequest request) throws Exception
    {
    	MaEqToolMstrWoDetailService maEqToolMstrWoDetailService = (MaEqToolMstrWoDetailService) getBean("maEqToolMstrWoDetailService");
        
        MaEqToolMstrWoDetailDTO maEqToolMstrWoDetailDTO = maEqToolMstrWoDetailForm.getMaEqToolMstrWoDetailDTO();
        
        MaEqMstrCommonDTO maEqMstrCommonDTO = maEqToolMstrWoDetailForm.getMaEqMstrCommonDTO();
        maEqToolMstrWoDetailDTO.setEnterBy(getUser(request).getUserId());
        maEqMstrCommonDTO.setCompNo(getUser(request).getCompNo());
        
        maEqToolMstrWoDetailService.insertDetail(maEqToolMstrWoDetailDTO, maEqMstrCommonDTO);
        
        setAjaxStatus(request);
    }
}