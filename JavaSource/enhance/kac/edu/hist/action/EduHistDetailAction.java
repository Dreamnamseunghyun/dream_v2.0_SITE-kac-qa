package enhance.kac.edu.hist.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.hist.dto.EduHistDetailDTO;
import enhance.kac.edu.hist.form.EduHistDetailForm;
import enhance.kac.edu.hist.service.EduHistDetailService;

/**
 * 교육훈련기록 - 상세 action
 * 
 * @author 
 * @version $Id: $
 * @since 1.0
 * @struts:action path="/eduHistDetail" name="eduHistDetailForm"
 *                input="/enhance/kac/edu/hist/eduHistDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduHistDetail" path="/enhance/kac/edu/hist/eduHistDetail.jsp"
 *                        redirect="false"
 */
public class EduHistDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EDU_HIST_DETAIL_INIT 		= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduHistDetailForm eduHistDetailForm = (EduHistDetailForm) form;
        
        switch (eduHistDetailForm.getStrutsAction())
        {
            case EduHistDetailAction.EDU_HIST_DETAIL_INIT:
                this.findDetail(request, eduHistDetailForm);
                returnActionForward = mapping.findForward("eduHistDetail");
                break;
            default:
                returnActionForward = mapping.findForward("eduHistDetail");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * 사원 상세 조회
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param eduHistDetailForm
     */
    private void findDetail(HttpServletRequest request, EduHistDetailForm eduHistDetailForm)throws Exception 
    {   
        // Service 객체 생성
    	EduHistDetailService eduHistDetailService = (EduHistDetailService)getBean("eduHistDetailService");

        // 조회된 상세 부분
        EduHistDetailDTO eduHistDetailDTO = eduHistDetailService.findDetail(eduHistDetailForm, getUser(request));
        
        // 조회된 상세  셋팅한다.
        eduHistDetailForm.setEduHistDetailDTO(eduHistDetailDTO);
    }
}