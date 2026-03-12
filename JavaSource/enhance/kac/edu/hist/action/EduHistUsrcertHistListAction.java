package enhance.kac.edu.hist.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.hist.dto.EduHistUsrcertHistListDTO;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import enhance.kac.edu.hist.form.EduHistUsrcertHistListForm;
import enhance.kac.edu.hist.service.EduHistUsrcertHistListService;

/**
 * 자격 발급이력  목록
 * @author  kim21017
 * @version $Id: EduHistUsrcertHistListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/eduHistUsrcertHistList" name="eduHistUsrcertHistListForm"
 *                input="/enhance/kac/edu/hist/eduHistUsrcertHistList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduHistUsrcertHistList" path="/enhance/kac/edu/hist/eduHistUsrcertHistList.jsp"
 *                        redirect="false"
 */
public class EduHistUsrcertHistListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EDU_HIST_CERT_HIST_LIST_FIND 			= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduHistUsrcertHistListForm eduHistUsrcertHistListForm = (EduHistUsrcertHistListForm) form;
        
        switch (eduHistUsrcertHistListForm.getStrutsAction())
        {
            case EduHistUsrcertHistListAction.BASE_SET_HEADER:
                super.setHeader(request, response, eduHistUsrcertHistListForm.getListId(), eduHistUsrcertHistListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduHistUsrcertHistListAction.EDU_HIST_CERT_HIST_LIST_FIND:
                findList(request, response, eduHistUsrcertHistListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduHistUsrcertHistListAction.BASE_GRID_EXPORT:
            	findList(request,response, eduHistUsrcertHistListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("eduHistUsrcertHistList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: EduHistUsrcertHistListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param eduHistUsrcertHistListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, EduHistUsrcertHistListForm eduHistUsrcertHistListForm) throws Exception
    {
        EduHistUsrcertHistListService eduHistUsrcertHistListService = (EduHistUsrcertHistListService) getBean("eduHistUsrcertHistListService");
        
        EduHistCommonDTO eduHistCommonDTO = eduHistUsrcertHistListForm.getEduHistCommonDTO();
        
        EduHistUsrcertHistListDTO eduHistUsrcertHistListDTO = eduHistUsrcertHistListForm.getEduHistUsrcertHistListDTO();
        
        List resultList = eduHistUsrcertHistListService.findList(eduHistCommonDTO, eduHistUsrcertHistListDTO, getUser(request));
        
        super.makeJsonResult(resultList, request, response, eduHistUsrcertHistListForm.getListId());
    }
}