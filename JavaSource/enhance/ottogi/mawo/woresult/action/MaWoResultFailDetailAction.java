package enhance.ottogi.mawo.woresult.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.work.list.dto.MaWoResultMstrCommonDTO;
import enhance.ottogi.mawo.woresult.dto.MaWoResultFailDetailDTO;
import enhance.ottogi.mawo.woresult.form.MaWoResultFailDetailForm;
import enhance.ottogi.mawo.woresult.service.MaWoResultFailDetailService;

/**
 * 작업결과 - 고장내역
 * @author  kim21017
 * @version $Id: MaWoResultFailDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maWoResultFailDetail" name="maWoResultFailDetailForm"
 *                input="/enhance/ottogi/mawo/woresult/maWoResultFailDetail.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultMonthFailDetail" name="maWoResultFailDetailForm"
 *                input="/enhance/ottogi/mawo/woresult/maWoResultMonthFailDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maWoResultFailDetail" path="/enhance/ottogi/mawo/woresult/maWoResultFailDetail.jsp"
 *                        redirect="false"
 */
public class MaWoResultFailDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int WO_RESULT_FAIL_DETAIL_INIT 		= 1001;
    /** 수정 */
    public static final int WO_RESULT_FAIL_DETAIL_UPDATE 	= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaWoResultFailDetailForm maWoResultFailDetailForm = (MaWoResultFailDetailForm) form;
        String strutsAction = request.getParameter("strutsAction");
        if(strutsAction!="") maWoResultFailDetailForm.setStrutsAction(Integer.parseInt(strutsAction));
        switch (maWoResultFailDetailForm.getStrutsAction())
        {
            case MaWoResultFailDetailAction.WO_RESULT_FAIL_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, maWoResultFailDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case MaWoResultFailDetailAction.WO_RESULT_FAIL_DETAIL_UPDATE:
            	updateDetail(maWoResultFailDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            default:// 페이지 조회
                this.findDetail(request, maWoResultFailDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 작업결과-고장내역 상세 조회
     * @author kim2107
     * @version $Id: MaWoResultFailDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maWoResultFailDetailForm
     */
    private void findDetail(HttpServletRequest request, MaWoResultFailDetailForm maWoResultFailDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	MaWoResultFailDetailService maWoResultFailDetailService = (MaWoResultFailDetailService)getBean("maWoResultFailDetailService");

    	// 작업결과Id 구함
        String wkOrId = maWoResultFailDetailForm.getMaWoResultMstrCommonDTO().getWkOrId();
        // 조회된 상세 부분
        MaWoResultFailDetailDTO maWoResultFailDetailDTO = maWoResultFailDetailService.findDetail(wkOrId, getUser(request).getCompNo(), getUser(request).getUserId());
        
        // 조회된 상세  셋팅한다.
        maWoResultFailDetailForm.setMaWoResultFailDetailDTO(maWoResultFailDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: MaWoResultFailDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultFailDetailForm
     * @param request
     */
    private void updateDetail(MaWoResultFailDetailForm maWoResultFailDetailForm, HttpServletRequest request) throws Exception
    {
    	MaWoResultFailDetailService maWoResultFailDetailService = (MaWoResultFailDetailService) getBean("maWoResultFailDetailService");
        
        MaWoResultFailDetailDTO maWoResultFailDetailDTO = maWoResultFailDetailForm.getMaWoResultFailDetailDTO();
        MaWoResultMstrCommonDTO maWoResultMstrCommonDTO = maWoResultFailDetailForm.getMaWoResultMstrCommonDTO();
        maWoResultFailDetailDTO.setEnterBy(getUser(request).getUserId());
        maWoResultMstrCommonDTO.setCompNo(getUser(request).getCompNo());
        
        maWoResultFailDetailService.updateDetail(maWoResultFailDetailDTO,maWoResultMstrCommonDTO);
        
        setAjaxStatus(request);
    }
}