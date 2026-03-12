package enhance.dymos.makpi.mamonlocdn.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.dymos.makpi.mamonlocdn.dto.MaMonLocDnChartDTO;
import enhance.dymos.makpi.mamonlocdn.dto.MaMonLocDnDetailDTO;
import enhance.dymos.makpi.mamonlocdn.form.MaMonLocDnDetailForm;
import enhance.dymos.makpi.mamonlocdn.service.MaMonLocDnDetailService;

/**
 * 월간보전지표 - 상세 action
 * 
 * @author kim2107
 * @version $Id: MaMonLocDnDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
 * @since 1.0
 * @struts:action path="/maMonLocDnDetail" name="maMonLocDnDetailForm"
 *                input="/enhance/dymos/makpi/mamonlocdn/maMonLocDnDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maMonLocDnDetail" path="/enhance/dymos/makpi/mamonlocdn/maMonLocDnDetail.jsp"
 *                        redirect="false"
 */
public class MaMonLocDnDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int DETAIL_INIT 		= 1001;
    /** 수정 */
    public static final int DETAIL_UPDATE 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaMonLocDnDetailForm maMonLocDnDetailForm = (MaMonLocDnDetailForm) form;
        
        switch (maMonLocDnDetailForm.getStrutsAction())
        {
            case MaMonLocDnDetailAction.DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, maMonLocDnDetailForm);
                returnActionForward = mapping.findForward("maMonLocDnDetail");
                break;
            case MaMonLocDnDetailAction.DETAIL_UPDATE:
            	updateDetail(maMonLocDnDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("maMonLocDnDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 월간보전지표 상세 조회
     * @author kim2107
     * @version $Id: MaMonLocDnDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maMonLocDnDetailForm
     */
    private void findDetail(HttpServletRequest request, MaMonLocDnDetailForm maMonLocDnDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaMonLocDnDetailService maMonLocDnDetailService = (MaMonLocDnDetailService)getBean("maMonLocDnDetailService");
    	MaMonLocDnChartDTO maMonLocDnChartDTO = maMonLocDnDetailForm.getMaMonLocDnChartDTO();
        
        // 조회된 상세 부분
        MaMonLocDnDetailDTO maMonLocDnDetailDTO = maMonLocDnDetailService.findDetail(maMonLocDnChartDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        maMonLocDnDetailForm.setMaMonLocDnDetailDTO(maMonLocDnDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: MaMonLocDnDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonLocDnDetailForm
     * @param request
     */
    private void updateDetail(MaMonLocDnDetailForm maMonLocDnDetailForm, HttpServletRequest request) throws Exception
    {
    	MaMonLocDnDetailService maMonLocDnDetailService = (MaMonLocDnDetailService) getBean("maMonLocDnDetailService");
        
        MaMonLocDnDetailDTO maMonLocDnDetailDTO = maMonLocDnDetailForm.getMaMonLocDnDetailDTO();
        
        maMonLocDnDetailDTO.setEnterBy(getUser(request).getUserId());
        
        maMonLocDnDetailService.updateDetail(maMonLocDnDetailDTO, getUser(request));

        setAjaxStatus(request);
    }
    
}