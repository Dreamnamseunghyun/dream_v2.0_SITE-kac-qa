package dream.asset.loc.time.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.asset.loc.time.dto.MaLineTimeDetailDTO;
import dream.asset.loc.time.form.MaLineTimeDetailForm;
import dream.asset.loc.time.service.MaLineTimeDetailService;

/**
 * 가동시간설정 - 상세
 * 
 * @author kim2107
 * @version $Id: MaLineTimeDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
 * @since 1.0
 * @struts:action path="/maLineTimeDetail" name="maLineTimeDetailForm"
 *                input="/dream/asset/loc/time/maLineTimeDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maLineTimeDetail" path="/dream/asset/loc/time/maLineTimeDetail.jsp"
 *                        redirect="false"
 */
public class MaLineTimeDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int LINE_DETAIL_INIT 			= 1001;
    /** 수정 */
    public static final int LINE_DETAIL_UPDATE 			= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaLineTimeDetailForm maLineTimeDetailForm = (MaLineTimeDetailForm) form;
        
        switch (maLineTimeDetailForm.getStrutsAction())
        {
            case MaLineTimeDetailAction.LINE_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, maLineTimeDetailForm);
                returnActionForward = mapping.findForward("maLineTimeDetail");
                break;
            case MaLineTimeDetailAction.LINE_DETAIL_UPDATE:
            	updateDetail(maLineTimeDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("maLineTimeDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 설비위치 상세 조회
     * @author kim2107
     * @version $Id: MaLineTimeDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maLineTimeDetailForm
     */
    private void findDetail(HttpServletRequest request, MaLineTimeDetailForm maLineTimeDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaLineTimeDetailService maLineTimeDetailService = (MaLineTimeDetailService)getBean("maLineTimeDetailService");

        // 위치분류ID
        String eqLocId = maLineTimeDetailForm.getMaLineTimeCommonDTO().getEqLocId();
        // 조회된 상세 부분
        MaLineTimeDetailDTO maLineTimeDetailDTO = maLineTimeDetailService.findDetail(eqLocId,getUser(request));
        // 조회된 상세  셋팅한다.
        maLineTimeDetailForm.setMaLineTimeDetailDTO(maLineTimeDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: MaLineTimeDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maLineTimeDetailForm
     * @param request
     */
    private void updateDetail(MaLineTimeDetailForm maLineTimeDetailForm, HttpServletRequest request) throws Exception
    {
    	MaLineTimeDetailService maLineTimeDetailService = (MaLineTimeDetailService) getBean("maLineTimeDetailService");
        
        MaLineTimeDetailDTO maLineTimeDetailDTO = maLineTimeDetailForm.getMaLineTimeDetailDTO();
        
        maLineTimeDetailDTO.setEnterBy(getUser(request).getUserId());
        maLineTimeDetailDTO.setCompNo(getUser(request).getCompNo());
        
        maLineTimeDetailService.updateDetail(maLineTimeDetailDTO);
        
        setAjaxStatus(request);
    }
}