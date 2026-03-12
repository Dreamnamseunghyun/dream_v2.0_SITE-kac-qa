package dream.pers.appreq.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.pers.appreq.dto.AppReqPrcCommonDTO;
import dream.pers.appreq.dto.AppReqPrcDetailDTO;
import dream.pers.appreq.form.AppReqPrcDetailForm;
import dream.pers.appreq.service.AppReqPrcDetailService;

/**
 * 결제요청내역 상세 action
 * 
 * @author kim2107
 * @version $Id: AppReqPrcDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
 * @since 1.0
 * @struts:action path="/appReqPrcDetail" name="appReqPrcDetailForm"
 *                input="/dream/pers/appreq/appReqPrcDetail.jsp" scope="request"
 *                validate="false"
 */
public class AppReqPrcDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int APP_REQ_PRC_DETAIL_INIT 		= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        AppReqPrcDetailForm appReqPrcDetailForm = (AppReqPrcDetailForm) form;
        
        switch (appReqPrcDetailForm.getStrutsAction())
        {
            case AppReqPrcDetailAction.APP_REQ_PRC_DETAIL_INIT:
                findDetail(request, appReqPrcDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 질의 상세 조회
     * @author kim2107
     * @version $Id: AppReqPrcDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param appReqPrcDetailForm
     */
    private void findDetail(HttpServletRequest request, AppReqPrcDetailForm appReqPrcDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	AppReqPrcDetailService appReqPrcDetailService = (AppReqPrcDetailService)getBean("appReqPrcDetailService");
    	AppReqPrcCommonDTO appReqPrcCommonDTO = appReqPrcDetailForm.getAppReqPrcCommonDTO();
    	appReqPrcCommonDTO.setCompNo(getUser(request).getCompNo());
        // 조회된 상세 부분
        AppReqPrcDetailDTO appReqPrcDetailDTO = appReqPrcDetailService.findDetail(appReqPrcCommonDTO, getUser(request));
        
        // 조회된 상세  셋팅한다.
        appReqPrcDetailForm.setAppReqPrcDetailDTO(appReqPrcDetailDTO);
    }
}