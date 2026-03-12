package enhance.ottogi.mawo.malinepf.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfCommonDTO;
import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfDayDetailDTO;
import enhance.ottogi.mawo.malinepf.form.MaWoLinepfDayDetailForm;
import enhance.ottogi.mawo.malinepf.service.MaWoLinepfDayDetailService;

/**
 * 작업결과 - 작업자
 * @author  kim21017
 * @version $Id: MaWoLinepfDayDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maWoLinepfDayDetail" name="maWoLinepfDayDetailForm"
 *                input="/enhance/ottogi/mawo/malinepf/maWoLinepfDayDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maWoLinepfDayDetail" path="/enhance/ottogi/mawo/malinepf/maWoLinepfDayDetail.jsp"
 *                        redirect="false"
 */
public class MaWoLinepfDayDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int WO_LINEPF_DAY_DETAIL_INIT 	= 1001;
    /** 수정 */
    public static final int WO_LINEPF_DAY_DETAIL_UPDATE 	= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaWoLinepfDayDetailForm maWoLinepfDayDetailForm = (MaWoLinepfDayDetailForm) form;
        switch (maWoLinepfDayDetailForm.getStrutsAction())
        {
            case MaWoLinepfDayDetailAction.WO_LINEPF_DAY_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, maWoLinepfDayDetailForm);
                returnActionForward = mapping.findForward("maWoLinepfDayDetail");
                break;
            case MaWoLinepfDayDetailAction.WO_LINEPF_DAY_DETAIL_UPDATE:
            	updateDetail(maWoLinepfDayDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:
                returnActionForward = mapping.findForward("maWoLinepfDayDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 작업결과-작업자 상세 조회
     * @author kim2107
     * @version $Id: MaWoLinepfDayDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maWoLinepfDayDetailForm
     */
    private void findDetail(HttpServletRequest request, MaWoLinepfDayDetailForm maWoLinepfDayDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaWoLinepfDayDetailService maWoLinepfDayDetailService = (MaWoLinepfDayDetailService)getBean("maWoLinepfDayDetailService");

//    	// 작업결과Id 구함
//        String wkOrId = maWoLinepfDayDetailForm.getMaWoLinepfCommonDTO().getWkOrId();
//        // 넘겨진 작업자id 구함
//        String woCraftId = maWoLinepfDayDetailForm.getMaWoLinepfDayListDTO().getWoCraftId();
        
        // 조회된 상세 부분
        MaWoLinepfDayDetailDTO maWoLinepfDayDetailDTO = maWoLinepfDayDetailService.findDetail(maWoLinepfDayDetailForm.getMaWoLinepfCommonDTO(), getUser(request));
        
        // 조회된 상세  셋팅한다.
        maWoLinepfDayDetailForm.setMaWoLinepfDayDetailDTO(maWoLinepfDayDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: MaWoLinepfDayDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoLinepfDayDetailForm
     * @param request
     */
    private void updateDetail(MaWoLinepfDayDetailForm maWoLinepfDayDetailForm, HttpServletRequest request) throws Exception
    {
    	MaWoLinepfDayDetailService maWoLinepfDayDetailService = (MaWoLinepfDayDetailService) getBean("maWoLinepfDayDetailService");
        
        MaWoLinepfDayDetailDTO maWoLinepfDayDetailDTO = maWoLinepfDayDetailForm.getMaWoLinepfDayDetailDTO();
        MaWoLinepfCommonDTO maWoLinepfCommonDTO = maWoLinepfDayDetailForm.getMaWoLinepfCommonDTO();
        
        maWoLinepfDayDetailDTO.setEnterBy(getUser(request).getUserId());
        maWoLinepfCommonDTO.setCompNo(getUser(request).getCompNo());
        
        maWoLinepfDayDetailService.updateDetail(maWoLinepfDayDetailDTO,maWoLinepfCommonDTO);
        
        setAjaxStatus(request);
    }
}