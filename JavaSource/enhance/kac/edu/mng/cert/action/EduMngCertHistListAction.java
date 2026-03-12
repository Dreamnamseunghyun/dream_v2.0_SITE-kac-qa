package enhance.kac.edu.mng.cert.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO;
import enhance.kac.edu.mng.cert.form.EduMngCertHistListForm;
import enhance.kac.edu.mng.cert.service.EduMngCertHistListService;

/**
 * 자격증관리 이력 목록
 * @author  kim21017
 * @version $Id: EduMngCertHistListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/eduMngCertHistList" name="eduMngCertHistListForm"
 *                input="/enhance/kac/edu/mng/cert/eduMngCertHistList.jsp" scope="request"
 *                validate="false"
 */
public class EduMngCertHistListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int EDU_MNG_CERT_HIST_LIST_FIND 		= 1001;
    /** 삭제 */
    public static final int LIST_DELETE                         = 7001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        EduMngCertHistListForm eduMngCertHistListForm = (EduMngCertHistListForm) form;
        
        switch (eduMngCertHistListForm.getStrutsAction())
        {
        
            case EduMngCertHistListAction.EDU_MNG_CERT_HIST_LIST_FIND:
                findList(request,response, eduMngCertHistListForm, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduMngCertHistListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, eduMngCertHistListForm.getListId(), eduMngCertHistListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduMngCertHistListAction.BASE_GRID_EXPORT:
            	findList(request,response, eduMngCertHistListForm, true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case EduMngCertListAction.LIST_DELETE:
                deleteList(request, eduMngCertHistListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    private void findList(HttpServletRequest request,HttpServletResponse response, EduMngCertHistListForm eduMngCertHistListForm, boolean excelExport) throws Exception
    {
        EduMngCertHistListService eduMngCertHistListService = (EduMngCertHistListService) getBean("eduMngCertHistListService");
        EduMngCertCommonDTO eduMngCertCommonDTO = eduMngCertHistListForm.getEduMngCertCommonDTO();
        eduMngCertCommonDTO.setCompNo((getUser(request).getCompNo()));
        
        List resultList = eduMngCertHistListService.findList(eduMngCertCommonDTO, getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(eduMngCertHistListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduMngCertHistListService.findTotalCount(eduMngCertCommonDTO, getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduMngCertHistListForm.getListId(),eduMngCertHistListForm.getCurrentPageId(), eduMngCertHistListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
    
    private void deleteList(HttpServletRequest request, EduMngCertHistListForm eduMngCertHistListForm) throws Exception
    {
        EduMngCertHistListService eduMngCertHistListService = (EduMngCertHistListService) getBean("eduMngCertHistListService");
        
        eduMngCertHistListService.deleteList(eduMngCertHistListForm.getDeleteRows(), getUser(request));
        
        setAjaxStatus(request);
    }
}
