package enhance.kac.edu.mng.prof.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.rpc.ServiceException;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.mng.prof.dto.EduMngProfCommonDTO;
import enhance.kac.edu.mng.prof.form.EduMngProfListForm;
import enhance.kac.edu.mng.prof.service.EduMngProfListService;

/**
 * 교수목록 - 목록 action
 * @author  hyosung
 * @version EduMngProfListAction.java $Id:$
 * @since   1.0
 * @struts:action path="/eduMngProfList" name="eduMngProfListForm"
 *                input="/enhance/kac/edu/mng/prof/eduMngProfList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduMngProfList" path="/enhance/kac/edu/mng/prof/eduMngProfList.jsp"
 *                        redirect="false"
 */
public class EduMngProfListAction extends AuthAction
{
    /** 조회 */
    public static final int EDU_LIST_FIND 	= 1001;
    /** 삭제 */
    public static final int EDU_LIST_DELETE = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduMngProfListForm eduMngProfListForm=(EduMngProfListForm) form;
        
        switch (eduMngProfListForm.getStrutsAction())
        {
            case EduMngProfListAction.EDU_LIST_FIND:
            	findBdList(request, eduMngProfListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduMngProfListAction.BASE_SET_HEADER:
                setHeader(request, response, eduMngProfListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduMngProfListAction.BASE_GRID_EXPORT:
            	findBdList(request, eduMngProfListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case EduMngProfListAction.EDU_LIST_DELETE:
                deleteKey(request, eduMngProfListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
          default:
                returnActionForward = mapping.findForward("eduMngProfList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduMngProfListForm eduMngProfListForm) throws IOException
    {
        super.setHeader(request, response, eduMngProfListForm.getListId(), eduMngProfListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param eduMngProfListForm
     * @throws ServiceException 
     * @throws Exception
     */
    private void findBdList(HttpServletRequest request, EduMngProfListForm eduMngProfListForm, HttpServletResponse response,boolean excelExport) throws IOException, ServiceException
    {
    	EduMngProfListService eduMngProfListService = (EduMngProfListService) getBean("eduMngProfListService");        

    	EduMngProfCommonDTO eduMngProfCommonDTO = eduMngProfListForm.getEduMngProfCommonDTO();
    	eduMngProfCommonDTO.setCompNo(getUser(request).getCompNo());
    	
    	eduMngProfCommonDTO.setIsLoadMaxCount("Y".equals(eduMngProfListForm.getIsLoadMaxCount())?true:false);
    	eduMngProfCommonDTO.setFirstRow(eduMngProfListForm.getFirstRow());
    	eduMngProfCommonDTO.setOrderBy(eduMngProfListForm.getOrderBy());
    	eduMngProfCommonDTO.setDirection(eduMngProfListForm.getDirection());
    	
        //리스트를 조회한다.
        List resultList = eduMngProfListService.findList(eduMngProfCommonDTO,getUser(request));
        
        
        String totalCount = "";
        if(Integer.parseInt(eduMngProfListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduMngProfListService.findTotalCount(eduMngProfCommonDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduMngProfListForm.getListId(),eduMngProfListForm.getCurrentPageId(), eduMngProfListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
    
    
    
    private void deleteKey(HttpServletRequest request, EduMngProfListForm eduMngProfListForm) throws Exception
    {
        EduMngProfListService eduMngProfListService = (EduMngProfListService) getBean("eduMngProfListService");        
        
        String[] deleteRows = eduMngProfListForm.getDeleteRows();
        String compNo=getUser(request).getCompNo();
        eduMngProfListService.deleteKey(deleteRows,compNo);
        
        setAjaxStatus(request);
    }
}
