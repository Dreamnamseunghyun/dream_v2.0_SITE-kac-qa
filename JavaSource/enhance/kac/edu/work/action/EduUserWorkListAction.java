package enhance.kac.edu.work.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.rpc.ServiceException;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.work.dto.EduUserWorkCommonDTO;
import enhance.kac.edu.work.form.EduUserWorkListForm;
import enhance.kac.edu.work.service.EduUserWorkListService;

/**
 * 개인별근무표 목록 Action
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @struts:action path="/eduUserWorkList" name="eduUserWorkListForm"
 *                input="/enhance/kac/edu/work/eduUserWorkList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduUserWorkList" path="/enhance/kac/edu/work/eduUserWorkList.jsp"
 *                        redirect="false"
 */
public class EduUserWorkListAction extends AuthAction
{
    public static final int EDU_LIST_FIND 	= 1001;
    public static final int EDU_LIST_DELETE = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduUserWorkListForm eduUserWorkListForm=(EduUserWorkListForm) form;
        
        switch (eduUserWorkListForm.getStrutsAction())
        {
            case EduUserWorkListAction.EDU_LIST_FIND:
                findList(request, eduUserWorkListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduUserWorkListAction.BASE_SET_HEADER:
                setHeader(request, response, eduUserWorkListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduUserWorkListAction.BASE_GRID_EXPORT:
                findList(request, eduUserWorkListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case EduUserWorkListAction.EDU_LIST_DELETE:
                deleteKey(request, eduUserWorkListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
          default:
                returnActionForward = mapping.findForward("eduUserWorkList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduUserWorkListForm eduUserWorkListForm) throws IOException
    {
        super.setHeader(request, response, eduUserWorkListForm.getListId(), eduUserWorkListForm.getCurrentPageId()); 
    }
    
    private void findList(HttpServletRequest request, EduUserWorkListForm eduUserWorkListForm, HttpServletResponse response,boolean excelExport) throws IOException, ServiceException
    {
    	EduUserWorkListService eduUserWorkListService = (EduUserWorkListService) getBean("eduUserWorkListService");        

    	EduUserWorkCommonDTO eduUserWorkCommonDTO = eduUserWorkListForm.getEduUserWorkCommonDTO();
    	eduUserWorkCommonDTO.setCompNo(getUser(request).getCompNo());
    	
    	eduUserWorkCommonDTO.setIsLoadMaxCount("Y".equals(eduUserWorkListForm.getIsLoadMaxCount())?true:false);
    	eduUserWorkCommonDTO.setFirstRow(eduUserWorkListForm.getFirstRow());
    	eduUserWorkCommonDTO.setOrderBy(eduUserWorkListForm.getOrderBy());
    	eduUserWorkCommonDTO.setDirection(eduUserWorkListForm.getDirection());
    	
        List resultList = eduUserWorkListService.findList(eduUserWorkCommonDTO,getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(eduUserWorkListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduUserWorkListService.findTotalCount(eduUserWorkCommonDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduUserWorkListForm.getListId(),eduUserWorkListForm.getCurrentPageId(), eduUserWorkListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
    
    private void deleteKey(HttpServletRequest request, EduUserWorkListForm eduUserWorkListForm) throws Exception
    {
        EduUserWorkListService eduUserWorkListService = (EduUserWorkListService) getBean("eduUserWorkListService");        
        
        String[] deleteRows = eduUserWorkListForm.getDeleteRows();
        String compNo=getUser(request).getCompNo();
        eduUserWorkListService.deleteKey(deleteRows,compNo);
        
        setAjaxStatus(request);
    }
}
