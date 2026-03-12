package enhance.kac.edu.mng.tool.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.rpc.ServiceException;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.mng.tool.dto.EduMngToolCommonDTO;
import enhance.kac.edu.mng.tool.form.EduMngToolListForm;
import enhance.kac.edu.mng.tool.service.EduMngToolListService;

/**
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @struts:action path="/eduMngToolList" name="eduMngToolListForm"
 *                input="/enhance/kac/edu/mng/tool/eduMngToolList.jsp" scope="request"
 *                validate="false"
 */
public class EduMngToolListAction extends AuthAction
{
    public static final int EDU_LIST_FIND 	= 1001;
    public static final int EDU_LIST_DELETE = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduMngToolListForm eduMngToolListForm=(EduMngToolListForm) form;
        
        switch (eduMngToolListForm.getStrutsAction())
        {
            case EduMngToolListAction.EDU_LIST_FIND:
            	findBdList(request, eduMngToolListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduMngToolListAction.BASE_SET_HEADER:
                setHeader(request, response, eduMngToolListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduMngToolListAction.BASE_GRID_EXPORT:
            	findBdList(request, eduMngToolListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case EduMngToolListAction.EDU_LIST_DELETE:
                deleteKey(request, eduMngToolListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
          default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduMngToolListForm eduMngToolListForm) throws IOException
    {
        super.setHeader(request, response, eduMngToolListForm.getListId(), eduMngToolListForm.getCurrentPageId()); 
    }
    
    private void findBdList(HttpServletRequest request, EduMngToolListForm eduMngToolListForm, HttpServletResponse response,boolean excelExport) throws IOException, ServiceException
    {
    	EduMngToolListService eduMngToolListService = (EduMngToolListService) getBean("eduMngToolListService");        

    	EduMngToolCommonDTO eduMngToolCommonDTO = eduMngToolListForm.getEduMngToolCommonDTO();
    	eduMngToolCommonDTO.setCompNo(getUser(request).getCompNo());
    	
    	eduMngToolCommonDTO.setIsLoadMaxCount("Y".equals(eduMngToolListForm.getIsLoadMaxCount())?true:false);
    	eduMngToolCommonDTO.setFirstRow(eduMngToolListForm.getFirstRow());
    	eduMngToolCommonDTO.setOrderBy(eduMngToolListForm.getOrderBy());
    	eduMngToolCommonDTO.setDirection(eduMngToolListForm.getDirection());
    	
        List resultList = eduMngToolListService.findList(eduMngToolCommonDTO,getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(eduMngToolListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduMngToolListService.findTotalCount(eduMngToolCommonDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduMngToolListForm.getListId(),eduMngToolListForm.getCurrentPageId(), eduMngToolListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
    
    private void deleteKey(HttpServletRequest request, EduMngToolListForm eduMngToolListForm) throws Exception
    {
        EduMngToolListService eduMngToolListService = (EduMngToolListService) getBean("eduMngToolListService");        
        
        String[] deleteRows = eduMngToolListForm.getDeleteRows();
        String compNo=getUser(request).getCompNo();
        eduMngToolListService.deleteKey(deleteRows,compNo);
        
        setAjaxStatus(request);
    }
}
