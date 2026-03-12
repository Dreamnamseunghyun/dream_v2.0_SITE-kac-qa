package enhance.kac.edu.hist.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import enhance.kac.edu.hist.dto.EduHistUsrcertListDTO;
import enhance.kac.edu.hist.form.EduHistUsrcertListForm;
import enhance.kac.edu.hist.service.EduHistUsrcertListService;

/**
 * 교육훈련기록 자격 목록
 * @author  kim21017
 * @version $Id: EduHistUsrcertListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/eduHistUsrcertList" name="eduHistUsrcertListForm"
 *                input="/enhance/kac/edu/hist/eduHistUsrcertList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduHistUsrcertList" path="/enhance/kac/edu/hist/eduHistUsrcertList.jsp"
 *                        redirect="false"
 */
public class EduHistUsrcertListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EDU_HIST_USRCERT_LIST_FIND 		= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduHistUsrcertListForm eduHistUsrcertListForm = (EduHistUsrcertListForm) form;
        
        switch (eduHistUsrcertListForm.getStrutsAction())
        {
        
            case EduHistUsrcertListAction.EDU_HIST_USRCERT_LIST_FIND:
                findList(request,response, eduHistUsrcertListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduHistUsrcertListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, eduHistUsrcertListForm.getListId(), eduHistUsrcertListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduHistUsrcertListAction.BASE_GRID_EXPORT:
            	findList(request,response, eduHistUsrcertListForm);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: EduHistUsrcertListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param eduHistUsrcertListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request,HttpServletResponse response, EduHistUsrcertListForm eduHistUsrcertListForm) throws Exception
    {
        EduHistUsrcertListService eduHistUsrcertListService = (EduHistUsrcertListService) getBean("eduHistUsrcertListService");
        EduHistCommonDTO eduHistCommonDTO = eduHistUsrcertListForm.getEduHistCommonDTO();
        EduHistUsrcertListDTO eduHistUsrcertListDTO = eduHistUsrcertListForm.getEduHistUsrcertListDTO();
        
        List resultList = eduHistUsrcertListService.findList(eduHistCommonDTO, eduHistUsrcertListDTO, getUser(request));
        super.makeJsonResult(resultList, request, response, eduHistUsrcertListForm.getListId());
    }
}