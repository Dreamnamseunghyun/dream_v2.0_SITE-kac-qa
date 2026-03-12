package enhance.kac.edu.user.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.rpc.ServiceException;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.user.dto.EduUserPlanCommonDTO;
import enhance.kac.edu.user.form.EduUserPlanContListForm;
import enhance.kac.edu.user.service.EduUserPlanContListService;

/**
 * 개인별훈련교과목 목록 Action
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @struts:action path="/eduUserPlanContList" name="eduUserPlanContListForm"
 *                input="/enhance/kac/edu/user/eduUserPlanContList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduUserPlanContList" path="/enhance/kac/edu/user/eduUserPlanContList.jsp"
 *                        redirect="false"
 */
public class EduUserPlanContListAction extends AuthAction
{
    public static final int EDU_LIST_FIND 	= 1001;
    public static final int EDU_LIST_DELETE = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduUserPlanContListForm eduUserPlanContListForm=(EduUserPlanContListForm) form;
        
        switch (eduUserPlanContListForm.getStrutsAction())
        {
            case EduUserPlanContListAction.EDU_LIST_FIND:
                findList(request, eduUserPlanContListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduUserPlanContListAction.BASE_SET_HEADER:
                setHeader(request, response, eduUserPlanContListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduUserPlanContListAction.BASE_GRID_EXPORT:
                findList(request, eduUserPlanContListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case EduUserPlanContListAction.EDU_LIST_DELETE:
                deleteKey(request, eduUserPlanContListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
          default:
                returnActionForward = mapping.findForward("eduUserPlanContList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduUserPlanContListForm eduUserPlanContListForm) throws IOException
    {
        super.setHeader(request, response, eduUserPlanContListForm.getListId(), eduUserPlanContListForm.getCurrentPageId()); 
    }
    
    private void findList(HttpServletRequest request, EduUserPlanContListForm eduUserPlanContListForm, HttpServletResponse response,boolean excelExport) throws IOException, ServiceException
    {
    	EduUserPlanContListService eduUserPlanContListService = (EduUserPlanContListService) getBean("eduUserPlanContListService");        

    	EduUserPlanCommonDTO eduUserPlanCommonDTO = eduUserPlanContListForm.getEduUserPlanCommonDTO();
    	eduUserPlanCommonDTO.setCompNo(getUser(request).getCompNo());
    	
    	eduUserPlanCommonDTO.setIsLoadMaxCount("Y".equals(eduUserPlanContListForm.getIsLoadMaxCount())?true:false);
    	eduUserPlanCommonDTO.setFirstRow(eduUserPlanContListForm.getFirstRow());
    	eduUserPlanCommonDTO.setOrderBy(eduUserPlanContListForm.getOrderBy());
    	eduUserPlanCommonDTO.setDirection(eduUserPlanContListForm.getDirection());
    	
        List resultList = eduUserPlanContListService.findList(eduUserPlanCommonDTO,getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(eduUserPlanContListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduUserPlanContListService.findTotalCount(eduUserPlanCommonDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduUserPlanContListForm.getListId(),eduUserPlanContListForm.getCurrentPageId(), eduUserPlanContListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
    
    private void deleteKey(HttpServletRequest request, EduUserPlanContListForm eduUserPlanContListForm) throws Exception
    {
        EduUserPlanContListService eduUserPlanContListService = (EduUserPlanContListService) getBean("eduUserPlanContListService");        
        
        String[] deleteRows = eduUserPlanContListForm.getDeleteRows();
        String compNo=getUser(request).getCompNo();
        eduUserPlanContListService.deleteKey(deleteRows,compNo);
        
        setAjaxStatus(request);
    }
}
