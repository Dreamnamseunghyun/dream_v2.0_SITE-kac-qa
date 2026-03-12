package enhance.ottogi.mawo.malinepf.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfCommonDTO;
import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfDetailDTO;
import enhance.ottogi.mawo.malinepf.form.MaWoLinepfDetailForm;
import enhance.ottogi.mawo.malinepf.service.MaWoLinepfDetailService;

/**
 * 라인가동내역 - 상세 action
 * 
 * @author kim2107
 * @version $Id: MaWoLinepfDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
 * @since 1.0
 * @struts:action path="/maWoLinepfDetail" name="maWoLinepfDetailForm"
 *                input="/enhance/ottogi/mawo/malinepf/maWoLinepfDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maWoLinepfDetail" path="/enhance/ottogi/mawo/malinepf/maWoLinepfDetail.jsp"
 *                        redirect="false"
 */
public class MaWoLinepfDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int WO_LINEPF_DETAIL_INIT 			= 1001;
    /** 수정 */
    public static final int WO_LINEPF_DETAIL_UPDATE 		= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaWoLinepfDetailForm maWoLinepfDetailForm = (MaWoLinepfDetailForm) form;
        
        switch (maWoLinepfDetailForm.getStrutsAction())
        {
            case MaWoLinepfDetailAction.WO_LINEPF_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, maWoLinepfDetailForm);
                returnActionForward = mapping.findForward("maWoLinepfDetail");
                break;
            case MaWoLinepfDetailAction.WO_LINEPF_DETAIL_UPDATE:
            	updateDetail(maWoLinepfDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("maWoLinepfDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 작업결과 상세 조회
     * @author kim2107
     * @version $Id: MaWoLinepfDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maWoLinepfDetailForm
     */
    private void findDetail(HttpServletRequest request, MaWoLinepfDetailForm maWoLinepfDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaWoLinepfDetailService maWoLinepfDetailService = (MaWoLinepfDetailService)getBean("maWoLinepfDetailService");

    	MaWoLinepfCommonDTO maWoLinepfCommonDTO = maWoLinepfDetailForm.getMaWoLinepfCommonDTO();
    	maWoLinepfCommonDTO.setCompNo(getUser(request).getCompNo());
        // 조회된 상세 부분
        MaWoLinepfDetailDTO maWoLinepfDetailDTO = maWoLinepfDetailService.findDetail(maWoLinepfCommonDTO);
        
        // 조회된 상세  셋팅한다.
        maWoLinepfDetailForm.setMaWoLinepfDetailDTO(maWoLinepfDetailDTO);
    }

    /**
     * detail update
     * @author  kim21017
     * @version $Id: MaWoLinepfDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoLinepfDetailForm
     * @param request
     */
    private void updateDetail(MaWoLinepfDetailForm maWoLinepfDetailForm, HttpServletRequest request) throws Exception
    {
    	MaWoLinepfDetailService maWoLinepfDetailService = (MaWoLinepfDetailService) getBean("maWoLinepfDetailService");
        
        MaWoLinepfDetailDTO maWoLinepfDetailDTO = maWoLinepfDetailForm.getMaWoLinepfDetailDTO();
        
        maWoLinepfDetailDTO.setEnterBy(getUser(request).getUserId());
        maWoLinepfDetailDTO.setCompNo(getUser(request).getCompNo());
        
        maWoLinepfDetailService.updateDetail(maWoLinepfDetailDTO);
        
        setAjaxStatus(request);
    }

}