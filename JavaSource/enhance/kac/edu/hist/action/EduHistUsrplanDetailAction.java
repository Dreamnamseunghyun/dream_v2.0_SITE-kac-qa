package enhance.kac.edu.hist.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import enhance.kac.edu.hist.dto.EduHistUsrplanDetailDTO;
import enhance.kac.edu.hist.form.EduHistUsrplanDetailForm;
import enhance.kac.edu.hist.service.EduHistUsrplanDetailService;

/**
 * 교육훈련기록 교육
 * @author  kim21017
 * @version $Id: EduHistUsrplanDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/eduHistUsrplanDetail" name="eduHistUsrplanDetailForm"
 *                input="/enhance/kac/edu/hist/eduHistUsrplanDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduHistUsrplanDetail" path="/enhance/kac/edu/hist/eduHistUsrplanDetail.jsp"
 *                        redirect="false"
 */
public class EduHistUsrplanDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EDU_HIST_USRPLAN_DETAIL_INIT 		= 1001;
    /** 수정 */
    public static final int EDU_HIST_USRPLAN_DETAIL_UPDATE 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduHistUsrplanDetailForm eduHistUsrplanDetailForm = (EduHistUsrplanDetailForm) form;
        switch (eduHistUsrplanDetailForm.getStrutsAction())
        {
            case EduHistUsrplanDetailAction.EDU_HIST_USRPLAN_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, eduHistUsrplanDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case EduHistUsrplanDetailAction.EDU_HIST_USRPLAN_DETAIL_UPDATE:
                // 페이지 조회
                this.updateDetail(request, eduHistUsrplanDetailForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 상세 조회
     * @author kim2107
     * @version $Id: EduHistUsrplanDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param eduHistUsrplanDetailForm
     */
    private void findDetail(HttpServletRequest request, EduHistUsrplanDetailForm eduHistUsrplanDetailForm)throws Exception 
    {   
    	EduHistUsrplanDetailService eduHistUsrplanDetailService = (EduHistUsrplanDetailService)getBean("eduHistUsrplanDetailService");

        String eduUsrplanId = eduHistUsrplanDetailForm.getEduHistUsrplanListDTO().getEduUsrplanId();
        
        // 조회된 상세 부분
        EduHistUsrplanDetailDTO eduHistUsrplanDetailDTO = eduHistUsrplanDetailService.findDetail(eduUsrplanId, getUser(request));
        
        // 조회된 상세  셋팅한다.
        eduHistUsrplanDetailForm.setEduHistUsrplanDetailDTO(eduHistUsrplanDetailDTO);
    }
    
    /**
     * 수정
     * @author kim2107
     * @version $Id: EduHistUsrplanDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param eduHistUsrplanDetailForm
     */
    private void updateDetail(HttpServletRequest request, EduHistUsrplanDetailForm eduHistUsrplanDetailForm)throws Exception 
    {   
    	EduHistUsrplanDetailService eduHistUsrplanDetailService = (EduHistUsrplanDetailService)getBean("eduHistUsrplanDetailService");

    	EduHistUsrplanDetailDTO eduHistUsrplanDetailDTO = eduHistUsrplanDetailForm.getEduHistUsrplanDetailDTO();
        EduHistCommonDTO eduHistCommonDTO = eduHistUsrplanDetailForm.getEduHistCommonDTO();
        
        eduHistUsrplanDetailDTO.setEnterBy(getUser(request).getUserId());
        eduHistCommonDTO.setCompNo(getUser(request).getCompNo());
        
        // 조회된 상세 부분
        eduHistUsrplanDetailService.updateDetail(eduHistUsrplanDetailDTO,eduHistCommonDTO);
        
        setAjaxStatus(request);
    }
}