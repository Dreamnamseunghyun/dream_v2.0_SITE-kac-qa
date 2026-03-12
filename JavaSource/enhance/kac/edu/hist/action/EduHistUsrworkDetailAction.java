package enhance.kac.edu.hist.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.hist.dto.EduHistUsrworkDetailDTO;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import enhance.kac.edu.hist.form.EduHistUsrworkDetailForm;
import enhance.kac.edu.hist.service.EduHistUsrworkDetailService;

/**
 * 교육훈련기록 업무이력 - 상세
 * @author  kim21017
 * @version $Id: EduHistUsrworkDetailAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/eduHistUsrworkDetail" name="eduHistUsrworkDetailForm"
 *                input="/enhance/kac/edu/hist/eduHistUsrworkDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduHistUsrworkDetail" path="/enhance/kac/edu/hist/eduHistUsrworkDetail.jsp"
 *                        redirect="false"
 */
public class EduHistUsrworkDetailAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EDU_HIST_USRWORK_DETAIL_INIT 	= 1001;
    /** 수정 */
    public static final int EDU_HIST_USRWORK_DETAIL_UPDATE 	= 1002;
    /** 입력 */
    public static final int EDU_HIST_USRWORK_DETAIL_INPUT 	= 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduHistUsrworkDetailForm eduHistUsrworkDetailForm = (EduHistUsrworkDetailForm) form;
        switch (eduHistUsrworkDetailForm.getStrutsAction())
        {
            case EduHistUsrworkDetailAction.EDU_HIST_USRWORK_DETAIL_INIT:
                // 페이지 조회
                this.findDetail(request, eduHistUsrworkDetailForm);
                returnActionForward = mapping.getInputForward();
                break;
            case EduHistUsrworkDetailAction.EDU_HIST_USRWORK_DETAIL_UPDATE:
            	updateDetail(eduHistUsrworkDetailForm, request);
                returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduHistUsrworkDetailAction.EDU_HIST_USRWORK_DETAIL_INPUT:
            	insertDetail(eduHistUsrworkDetailForm, request);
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
     * @version $Id: EduHistUsrworkDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param eduHistUsrworkDetailForm
     */
    private void findDetail(HttpServletRequest request, EduHistUsrworkDetailForm eduHistUsrworkDetailForm)throws Exception 
    {   
    	EduHistUsrworkDetailService eduHistUsrworkDetailService = (EduHistUsrworkDetailService)getBean("eduHistUsrworkDetailService");

        String eduUsrworkId = eduHistUsrworkDetailForm.getEduHistUsrworkListDTO().getEduUsrworkId();
        
        // 조회된 상세 부분
        EduHistUsrworkDetailDTO eduHistUsrworkDetailDTO = eduHistUsrworkDetailService.findDetail(eduUsrworkId, getUser(request));
        
        // 조회된 상세  셋팅한다.
        eduHistUsrworkDetailForm.setEduHistUsrworkDetailDTO(eduHistUsrworkDetailDTO);
    }
    /**
     * detail update
     * @author  kim21017
     * @version $Id: EduHistUsrworkDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param eduHistUsrworkDetailForm
     * @param request
     */
    private void updateDetail(EduHistUsrworkDetailForm eduHistUsrworkDetailForm, HttpServletRequest request) throws Exception
    {
    	EduHistUsrworkDetailService eduHistUsrworkDetailService = (EduHistUsrworkDetailService) getBean("eduHistUsrworkDetailService");
        
        EduHistUsrworkDetailDTO eduHistUsrworkDetailDTO = eduHistUsrworkDetailForm.getEduHistUsrworkDetailDTO();
        EduHistCommonDTO eduHistCommonDTO = eduHistUsrworkDetailForm.getEduHistCommonDTO();
        eduHistUsrworkDetailDTO.setEnterBy(getUser(request).getUserId());
        eduHistCommonDTO.setCompNo(getUser(request).getCompNo());
        
        eduHistUsrworkDetailService.updateDetail(eduHistUsrworkDetailDTO,eduHistCommonDTO);
        
        setAjaxStatus(request);
    }
    /**
     * detail insert
     * @author  kim21017
     * @version $Id: EduHistUsrworkDetailAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param eduHistUsrworkDetailForm
     * @param request
     */
    private void insertDetail(EduHistUsrworkDetailForm eduHistUsrworkDetailForm, HttpServletRequest request) throws Exception
    {
    	EduHistUsrworkDetailService eduHistUsrworkDetailService = (EduHistUsrworkDetailService) getBean("eduHistUsrworkDetailService");
        
        EduHistUsrworkDetailDTO eduHistUsrworkDetailDTO = eduHistUsrworkDetailForm.getEduHistUsrworkDetailDTO();
        
        EduHistCommonDTO maPmMstrMstrCommonDTO = eduHistUsrworkDetailForm.getEduHistCommonDTO();
        eduHistUsrworkDetailDTO.setEnterBy(getUser(request).getUserId());
        maPmMstrMstrCommonDTO.setCompNo(getUser(request).getCompNo());
        
        eduHistUsrworkDetailService.insertDetail(eduHistUsrworkDetailDTO, maPmMstrMstrCommonDTO);
        
        setAjaxStatus(request);
    }
}