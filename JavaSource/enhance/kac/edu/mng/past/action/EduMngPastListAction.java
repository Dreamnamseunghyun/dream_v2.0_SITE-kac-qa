package enhance.kac.edu.mng.past.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.rpc.ServiceException;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.mng.past.dto.EduMngPastCommonDTO;
import enhance.kac.edu.mng.past.form.EduMngPastListForm;
import enhance.kac.edu.mng.past.service.EduMngPastListService;

/**
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @struts:action path="/eduMngPastList" name="eduMngPastListForm"
 *                input="/enhance/kac/edu/mng/past/eduMngPastList.jsp" scope="request"
 *                validate="false"
 */
public class EduMngPastListAction extends AuthAction
{
    public static final int EDU_LIST_FIND 	= 1001;
    public static final int EDU_LIST_DELETE = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduMngPastListForm eduMngPastListForm=(EduMngPastListForm) form;
        
        switch (eduMngPastListForm.getStrutsAction())
        {
            case EduMngPastListAction.EDU_LIST_FIND:
            	findBdList(request, eduMngPastListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduMngPastListAction.BASE_SET_HEADER:
                setHeader(request, response, eduMngPastListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduMngPastListAction.BASE_GRID_EXPORT:
            	findBdList(request, eduMngPastListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case EduMngPastListAction.EDU_LIST_DELETE:
                deleteKey(request, eduMngPastListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
          default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduMngPastListForm eduMngPastListForm) throws IOException
    {
        super.setHeader(request, response, eduMngPastListForm.getListId(), eduMngPastListForm.getCurrentPageId()); 
    }
    
    private void findBdList(HttpServletRequest request, EduMngPastListForm eduMngPastListForm, HttpServletResponse response,boolean excelExport) throws IOException, ServiceException
    {
    	EduMngPastListService eduMngPastListService = (EduMngPastListService) getBean("eduMngPastListService");        

    	EduMngPastCommonDTO eduMngPastCommonDTO = eduMngPastListForm.getEduMngPastCommonDTO();
    	eduMngPastCommonDTO.setCompNo(getUser(request).getCompNo());
    	
    	eduMngPastCommonDTO.setIsLoadMaxCount("Y".equals(eduMngPastListForm.getIsLoadMaxCount())?true:false);
    	eduMngPastCommonDTO.setFirstRow(eduMngPastListForm.getFirstRow());
    	eduMngPastCommonDTO.setOrderBy(eduMngPastListForm.getOrderBy());
    	eduMngPastCommonDTO.setDirection(eduMngPastListForm.getDirection());
    	
        List resultList = eduMngPastListService.findList(eduMngPastCommonDTO,getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(eduMngPastListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduMngPastListService.findTotalCount(eduMngPastCommonDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduMngPastListForm.getListId(),eduMngPastListForm.getCurrentPageId(), eduMngPastListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
    
    private void deleteKey(HttpServletRequest request, EduMngPastListForm eduMngPastListForm) throws Exception
    {
        EduMngPastListService eduMngPastListService = (EduMngPastListService) getBean("eduMngPastListService");        
        
        String[] deleteRows = eduMngPastListForm.getDeleteRows();
        String compNo=getUser(request).getCompNo();
        eduMngPastListService.deleteKey(deleteRows,compNo);
        
        setAjaxStatus(request);
    }
}
