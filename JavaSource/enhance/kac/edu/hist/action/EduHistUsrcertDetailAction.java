package enhance.kac.edu.hist.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.hist.dto.EduHistUsrcertDetailDTO;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import enhance.kac.edu.hist.form.EduHistUsrcertDetailForm;
import enhance.kac.edu.hist.service.EduHistUsrcertDetailService;

/**
 * 교육훈련기록 자격
 * @author  kim21017
 * @version $Id: EduHistUsrcertDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/eduHistUsrcertDetail" name="eduHistUsrcertDetailForm"
 *                input="/enhance/kac/edu/hist/eduHistUsrcertDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduHistUsrcertDetail" path="/enhance/kac/edu/hist/eduHistUsrcertDetail.jsp"
 *                        redirect="false"
 */
public class EduHistUsrcertDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EDU_HIST_USRCERT_DETAIL_INIT 		= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduHistUsrcertDetailForm eduHistUsrcertDetailForm = (EduHistUsrcertDetailForm) form;
        switch (eduHistUsrcertDetailForm.getStrutsAction())
        {
            case EduHistUsrcertDetailAction.EDU_HIST_USRCERT_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, eduHistUsrcertDetailForm);
                returnActionForward = mapping.getInputForward();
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
     * @version $Id: EduHistUsrcertDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param eduHistUsrcertDetailForm
     */
    private void findDetail(HttpServletRequest request, EduHistUsrcertDetailForm eduHistUsrcertDetailForm)throws Exception 
    {   
    	EduHistUsrcertDetailService eduHistUsrcertDetailService = (EduHistUsrcertDetailService)getBean("eduHistUsrcertDetailService");

        String eduUsrcertId = eduHistUsrcertDetailForm.getEduHistUsrcertListDTO().getEduUsrcertId();
        
        // 조회된 상세 부분
        EduHistUsrcertDetailDTO eduHistUsrcertDetailDTO = eduHistUsrcertDetailService.findDetail(eduUsrcertId, getUser(request).getCompNo());
        
        // 조회된 상세  셋팅한다.
        eduHistUsrcertDetailForm.setEduHistUsrcertDetailDTO(eduHistUsrcertDetailDTO);
    }
}