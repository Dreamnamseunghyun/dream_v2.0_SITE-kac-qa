package enhance.kac.edu.course.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.rpc.ServiceException;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;
import enhance.kac.edu.course.form.EduCourseListForm;
import enhance.kac.edu.course.service.EduCourseListService;

/**
 * 교육훈련과정 - 목록 action
 * @author  hyosung
 * @version EduCourseListAction.java $Id:$
 * @since   1.0
 * @struts:action path="/eduCourseList" name="eduCourseListForm"
 *                input="/enhance/kac/edu/course/eduCourseList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduCourseList" path="/enhance/kac/edu/course/eduCourseList.jsp"
 *                        redirect="false"
 */
public class EduCourseListAction extends AuthAction
{
    /** 조회 */
    public static final int EDU_LIST_FIND 	= 1001;
    /** 삭제 */
    public static final int EDU_LIST_DELETE = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduCourseListForm eduCourseListForm=(EduCourseListForm) form;
        
        switch (eduCourseListForm.getStrutsAction())
        {
            case EduCourseListAction.EDU_LIST_FIND:
            	findBdList(request, eduCourseListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduCourseListAction.BASE_SET_HEADER:
                setHeader(request, response, eduCourseListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduCourseListAction.BASE_GRID_EXPORT:
            	findBdList(request, eduCourseListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case EduCourseListAction.EDU_LIST_DELETE:
                deleteKey(request, eduCourseListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
          default:
                returnActionForward = mapping.findForward("eduCourseList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduCourseListForm eduCourseListForm) throws IOException
    {
        super.setHeader(request, response, eduCourseListForm.getListId(), eduCourseListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param eduCourseListForm
     * @throws ServiceException 
     * @throws Exception
     */
    private void findBdList(HttpServletRequest request, EduCourseListForm eduCourseListForm, HttpServletResponse response,boolean excelExport) throws IOException, ServiceException
    {
    	EduCourseListService eduCourseListService = (EduCourseListService) getBean("eduCourseListService");        

    	EduCourseCommonDTO eduCourseCommonDTO = eduCourseListForm.getEduCourseCommonDTO();
    	eduCourseCommonDTO.setCompNo(getUser(request).getCompNo());
    	
    	eduCourseCommonDTO.setIsLoadMaxCount("Y".equals(eduCourseListForm.getIsLoadMaxCount())?true:false);
    	eduCourseCommonDTO.setFirstRow(eduCourseListForm.getFirstRow());
    	eduCourseCommonDTO.setOrderBy(eduCourseListForm.getOrderBy());
    	eduCourseCommonDTO.setDirection(eduCourseListForm.getDirection());
    	
        //리스트를 조회한다.
        List resultList = eduCourseListService.findList(eduCourseCommonDTO,getUser(request));
        
        
        String totalCount = "";
        if(Integer.parseInt(eduCourseListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduCourseListService.findTotalCount(eduCourseCommonDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduCourseListForm.getListId(),eduCourseListForm.getCurrentPageId(), eduCourseListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
    
    
    
    private void deleteKey(HttpServletRequest request, EduCourseListForm eduCourseListForm) throws Exception
    {
        EduCourseListService eduCourseListService = (EduCourseListService) getBean("eduCourseListService");        
        
        String[] deleteRows = eduCourseListForm.getDeleteRows();
        String compNo=getUser(request).getCompNo();
        eduCourseListService.deleteKey(deleteRows,compNo);
        
        setAjaxStatus(request);
    }
}
