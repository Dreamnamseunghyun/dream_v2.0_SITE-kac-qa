package enhance.kac.edu.mng.cert.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO;
import enhance.kac.edu.mng.cert.form.EduMngCertListForm;
import enhance.kac.edu.mng.cert.service.EduMngCertListService;

/**
 * 자격증관리 - 목록 action
 * @author  
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/eduMngCertList" name="eduMngCertListForm"
 *                input="/enhance/kac/edu/mng/cert/eduMngCertList.jsp" scope="request"
 *                validate="false"
 */
public class EduMngCertListAction extends AuthAction
{
    public static final int EDU_MNG_CERT_LIST_FIND   = 1001;
    public static final int LIST_DELETE   = 7001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduMngCertListForm eduMngCertListForm = (EduMngCertListForm) form;
        
        switch (eduMngCertListForm.getStrutsAction())
        {
            case EduMngCertListAction.BASE_SET_HEADER:
                setHeader(request, response, eduMngCertListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;               
            case EduMngCertListAction.LIST_DELETE:
                deleteList(request, eduMngCertListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case EduMngCertListAction.EDU_MNG_CERT_LIST_FIND:
                findList(request, response, eduMngCertListForm, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;   
            case EduMngCertListAction.BASE_GRID_EXPORT:
            	findList(request, response, eduMngCertListForm, true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduMngCertListForm eduMngCertListForm) throws IOException
    {
        super.setHeader(request, response, eduMngCertListForm.getListId(), eduMngCertListForm.getCurrentPageId()); 
    }
    
    private void findList(HttpServletRequest request, HttpServletResponse response, EduMngCertListForm eduMngCertListForm, boolean excelExport)  throws IOException
    {
    	EduMngCertListService eduMngCertListService = (EduMngCertListService) getBean("eduMngCertListService");        
    	EduMngCertCommonDTO eduMngCertCommonDTO = eduMngCertListForm.getEduMngCertCommonDTO();
    	eduMngCertCommonDTO.setCompNo((getUser(request).getCompNo()));

        eduMngCertCommonDTO.setIsLoadMaxCount("Y".equals(eduMngCertListForm.getIsLoadMaxCount())?true:false);
        eduMngCertCommonDTO.setFirstRow(eduMngCertListForm.getFirstRow());
        eduMngCertCommonDTO.setOrderBy(eduMngCertListForm.getOrderBy());
        eduMngCertCommonDTO.setDirection(eduMngCertListForm.getDirection());

        List resultList = eduMngCertListService.findList(eduMngCertCommonDTO, getUser(request));

        String totalCount = "";
        if(Integer.parseInt(eduMngCertListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduMngCertListService.findTotalCount(eduMngCertCommonDTO, getUser(request));
        
        if(excelExport) 
        {
            super.makeGridExport(resultList, request, response,eduMngCertListForm.getListId(),eduMngCertListForm.getCurrentPageId(), eduMngCertListForm.getFileName());
        }
        else 
        {
            super.makeJsonResult(resultList, request, response,totalCount);
        }
    }
    
    private void deleteList(HttpServletRequest request, EduMngCertListForm eduMngCertListForm) throws Exception
    {
    	EduMngCertListService eduMngCertListService = (EduMngCertListService) getBean("eduMngCertListService");        

        String[] deleteRows = eduMngCertListForm.getDeleteRows();    
        
        eduMngCertListService.deleteList(deleteRows, getUser(request));
        
        setAjaxStatus(request);
    }
}
