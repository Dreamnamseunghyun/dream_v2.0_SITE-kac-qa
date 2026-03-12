package enhance.kac.edu.mng.eqtype.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.rpc.ServiceException;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.mng.eqtype.dto.EduMngEqTypeCommonDTO;
import enhance.kac.edu.mng.eqtype.form.EduMngEqTypeListForm;
import enhance.kac.edu.mng.eqtype.service.EduMngEqTypeListService;

/**
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @struts:action path="/eduMngEqTypeList" name="eduMngEqTypeListForm"
 *                input="/enhance/kac/edu/mng/eqtype/eduMngEqTypeList.jsp" scope="request"
 *                validate="false"
 */
public class EduMngEqTypeListAction extends AuthAction
{
    public static final int EDU_LIST_FIND 	= 1001;
    public static final int EDU_LIST_DELETE = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduMngEqTypeListForm eduMngEqTypeListForm=(EduMngEqTypeListForm) form;
        
        switch (eduMngEqTypeListForm.getStrutsAction())
        {
            case EduMngEqTypeListAction.EDU_LIST_FIND:
            	findBdList(request, eduMngEqTypeListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduMngEqTypeListAction.BASE_SET_HEADER:
                setHeader(request, response, eduMngEqTypeListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduMngEqTypeListAction.BASE_GRID_EXPORT:
            	findBdList(request, eduMngEqTypeListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case EduMngEqTypeListAction.EDU_LIST_DELETE:
                deleteKey(request, eduMngEqTypeListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
          default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduMngEqTypeListForm eduMngEqTypeListForm) throws IOException
    {
        super.setHeader(request, response, eduMngEqTypeListForm.getListId(), eduMngEqTypeListForm.getCurrentPageId()); 
    }
    
    private void findBdList(HttpServletRequest request, EduMngEqTypeListForm eduMngEqTypeListForm, HttpServletResponse response,boolean excelExport) throws IOException, ServiceException
    {
    	EduMngEqTypeListService eduMngEqTypeListService = (EduMngEqTypeListService) getBean("eduMngEqTypeListService");        

    	EduMngEqTypeCommonDTO eduMngEqTypeCommonDTO = eduMngEqTypeListForm.getEduMngEqTypeCommonDTO();
    	eduMngEqTypeCommonDTO.setCompNo(getUser(request).getCompNo());
    	
    	eduMngEqTypeCommonDTO.setIsLoadMaxCount("Y".equals(eduMngEqTypeListForm.getIsLoadMaxCount())?true:false);
    	eduMngEqTypeCommonDTO.setFirstRow(eduMngEqTypeListForm.getFirstRow());
    	eduMngEqTypeCommonDTO.setOrderBy(eduMngEqTypeListForm.getOrderBy());
    	eduMngEqTypeCommonDTO.setDirection(eduMngEqTypeListForm.getDirection());
    	
        List resultList = eduMngEqTypeListService.findList(eduMngEqTypeCommonDTO,getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(eduMngEqTypeListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduMngEqTypeListService.findTotalCount(eduMngEqTypeCommonDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduMngEqTypeListForm.getListId(),eduMngEqTypeListForm.getCurrentPageId(), eduMngEqTypeListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
    
    private void deleteKey(HttpServletRequest request, EduMngEqTypeListForm eduMngEqTypeListForm) throws Exception
    {
        EduMngEqTypeListService eduMngEqTypeListService = (EduMngEqTypeListService) getBean("eduMngEqTypeListService");        
        
        String[] deleteRows = eduMngEqTypeListForm.getDeleteRows();
        String compNo=getUser(request).getCompNo();
        eduMngEqTypeListService.deleteKey(deleteRows,compNo);
        
        setAjaxStatus(request);
    }
}
