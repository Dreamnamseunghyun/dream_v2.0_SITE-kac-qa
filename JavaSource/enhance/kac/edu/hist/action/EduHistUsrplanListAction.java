package enhance.kac.edu.hist.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import enhance.kac.edu.hist.dto.EduHistUsrplanListDTO;
import enhance.kac.edu.hist.form.EduHistUsrplanListForm;
import enhance.kac.edu.hist.service.EduHistUsrplanListService;

/**
 * 교육훈련기록 교육 목록
 * @author  kim21017
 * @version $Id: EduHistUsrplanListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/eduHistUsrplanList" name="eduHistUsrplanListForm"
 *                input="/enhance/kac/edu/hist/eduHistUsrplanList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduHistUsrplanList" path="/enhance/kac/edu/hist/eduHistUsrplanList.jsp"
 *                        redirect="false"
 */
public class EduHistUsrplanListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EDU_HIST_USRPLAN_LIST_FIND 		= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduHistUsrplanListForm eduHistUsrplanListForm = (EduHistUsrplanListForm) form;
        
        switch (eduHistUsrplanListForm.getStrutsAction())
        {
        
            case EduHistUsrplanListAction.EDU_HIST_USRPLAN_LIST_FIND:
                findList(request,response, eduHistUsrplanListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduHistUsrplanListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, eduHistUsrplanListForm.getListId(), eduHistUsrplanListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduHistUsrplanListAction.BASE_GRID_EXPORT:
            	findList(request,response, eduHistUsrplanListForm);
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
     * @version $Id: EduHistUsrplanListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param eduHistUsrplanListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request,HttpServletResponse response, EduHistUsrplanListForm eduHistUsrplanListForm) throws Exception
    {
        EduHistUsrplanListService eduHistUsrplanListService = (EduHistUsrplanListService) getBean("eduHistUsrplanListService");
        EduHistCommonDTO eduHistCommonDTO = eduHistUsrplanListForm.getEduHistCommonDTO();
        EduHistUsrplanListDTO eduHistUsrplanListDTO = eduHistUsrplanListForm.getEduHistUsrplanListDTO();
        
        List resultList = eduHistUsrplanListService.findList(eduHistCommonDTO, eduHistUsrplanListDTO, getUser(request));
        super.makeJsonResult(resultList, request, response, eduHistUsrplanListForm.getListId());
    }
}