package enhance.kac.edu.hist.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import enhance.kac.edu.hist.dto.EduHistUsrworkListDTO;
import enhance.kac.edu.hist.form.EduHistUsrworkListForm;
import enhance.kac.edu.hist.service.EduHistUsrworkListService;

/**
 * 교육훈련기록 업무이력 목록
 * @author  kim21017
 * @version $Id: EduHistUsrworkListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/eduHistUsrworkList" name="eduHistUsrworkListForm"
 *                input="/enhance/kac/edu/hist/eduHistUsrworkList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduHistUsrworkList" path="/enhance/kac/edu/hist/eduHistUsrworkList.jsp"
 *                        redirect="false"
 */
public class EduHistUsrworkListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EDU_HIST_USRWORK_LIST_FIND 		= 1001;
    /** 삭제 */
    public static final int EDU_HIST_USRWORK_LIST_DELETE 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduHistUsrworkListForm eduHistUsrworkListForm = (EduHistUsrworkListForm) form;
        
        switch (eduHistUsrworkListForm.getStrutsAction())
        {
        
            case EduHistUsrworkListAction.EDU_HIST_USRWORK_LIST_FIND:
                findList(request,response, eduHistUsrworkListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduHistUsrworkListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, eduHistUsrworkListForm.getListId(), eduHistUsrworkListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduHistUsrworkListAction.EDU_HIST_USRWORK_LIST_DELETE:
            	deleteList(request,eduHistUsrworkListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case EduHistUsrworkListAction.BASE_GRID_EXPORT:
            	findList(request,response, eduHistUsrworkListForm);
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
     * @version $Id: EduHistUsrworkListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param eduHistUsrworkListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request,HttpServletResponse response, EduHistUsrworkListForm eduHistUsrworkListForm) throws Exception
    {
        EduHistUsrworkListService eduHistUsrworkListService = (EduHistUsrworkListService) getBean("eduHistUsrworkListService");
        EduHistCommonDTO eduHistCommonDTO = eduHistUsrworkListForm.getEduHistCommonDTO();
        EduHistUsrworkListDTO eduHistUsrworkListDTO = eduHistUsrworkListForm.getEduHistUsrworkListDTO();
        
        List resultList = eduHistUsrworkListService.findList(eduHistCommonDTO, eduHistUsrworkListDTO, getUser(request));
        super.makeJsonResult(resultList, request, response, eduHistUsrworkListForm.getListId());
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: EduHistUsrworkListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param eduHistUsrworkListForm
     * @throws Exception
     */
    private void deleteList(HttpServletRequest request, EduHistUsrworkListForm eduHistUsrworkListForm) throws Exception
    {
    	EduHistUsrworkListService eduHistUsrworkListService = (EduHistUsrworkListService) getBean("eduHistUsrworkListService");
        
    	eduHistUsrworkListService.deleteList(eduHistUsrworkListForm, getUser(request));
    	
    	setAjaxStatus(request);
    }
}