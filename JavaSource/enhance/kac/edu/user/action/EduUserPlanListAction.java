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
import enhance.kac.edu.user.form.EduUserPlanListForm;
import enhance.kac.edu.user.service.EduUserPlanListService;

/**
 * 개인별훈련계획 목록 Action
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @struts:action path="/eduUserPlanList" name="eduUserPlanListForm"
 *                input="/enhance/kac/edu/user/eduUserPlanList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduUserPlanList" path="/enhance/kac/edu/user/eduUserPlanList.jsp"
 *                        redirect="false"
 */
public class EduUserPlanListAction extends AuthAction
{
    public static final int EDU_LIST_FIND 	= 1001;
    public static final int EDU_LIST_DELETE = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduUserPlanListForm eduUserPlanListForm=(EduUserPlanListForm) form;
        
        switch (eduUserPlanListForm.getStrutsAction())
        {
            case EduUserPlanListAction.EDU_LIST_FIND:
                findList(request, eduUserPlanListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduUserPlanListAction.BASE_SET_HEADER:
                setHeader(request, response, eduUserPlanListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduUserPlanListAction.BASE_GRID_EXPORT:
                findList(request, eduUserPlanListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case EduUserPlanListAction.EDU_LIST_DELETE:
                deleteKey(request, eduUserPlanListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
          default:
                returnActionForward = mapping.findForward("eduUserPlanList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduUserPlanListForm eduUserPlanListForm) throws IOException
    {
        super.setHeader(request, response, eduUserPlanListForm.getListId(), eduUserPlanListForm.getCurrentPageId()); 
    }
    
    private void findList(HttpServletRequest request, EduUserPlanListForm eduUserPlanListForm, HttpServletResponse response,boolean excelExport) throws IOException, ServiceException
    {
    	EduUserPlanListService eduUserPlanListService = (EduUserPlanListService) getBean("eduUserPlanListService");        

    	EduUserPlanCommonDTO eduUserPlanCommonDTO = eduUserPlanListForm.getEduUserPlanCommonDTO();
    	eduUserPlanCommonDTO.setCompNo(getUser(request).getCompNo());
    	
    	eduUserPlanCommonDTO.setIsLoadMaxCount("Y".equals(eduUserPlanListForm.getIsLoadMaxCount())?true:false);
    	eduUserPlanCommonDTO.setFirstRow(eduUserPlanListForm.getFirstRow());
    	eduUserPlanCommonDTO.setOrderBy(eduUserPlanListForm.getOrderBy());
    	eduUserPlanCommonDTO.setDirection(eduUserPlanListForm.getDirection());
    	
        List resultList = eduUserPlanListService.findList(eduUserPlanCommonDTO,getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(eduUserPlanListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduUserPlanListService.findTotalCount(eduUserPlanCommonDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduUserPlanListForm.getListId(),eduUserPlanListForm.getCurrentPageId(), eduUserPlanListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
    
    private void deleteKey(HttpServletRequest request, EduUserPlanListForm eduUserPlanListForm) throws Exception
    {
        EduUserPlanListService eduUserPlanListService = (EduUserPlanListService) getBean("eduUserPlanListService");        
        
        String[] deleteRows = eduUserPlanListForm.getDeleteRows();
        String compNo=getUser(request).getCompNo();
        eduUserPlanListService.deleteKey(deleteRows,compNo);
        
        setAjaxStatus(request);
    }
}
