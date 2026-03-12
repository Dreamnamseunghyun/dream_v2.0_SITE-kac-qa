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
import enhance.kac.edu.course.form.EduCourseContListForm;
import enhance.kac.edu.course.service.EduCourseContListService;

/**
 * 교육훈련과정 교과목 - 목록 action
 * @author  hyosung
 * @version EduCourseContListAction.java $Id:$
 * @since   1.0
 * @struts:action path="/eduCourseContList" name="eduCourseContListForm"
 *                input="/enhance/kac/edu/course/eduCourseContList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduCourseContList" path="/enhance/kac/edu/course/eduCourseContList.jsp"
 *                        redirect="false"
 */
public class EduCourseContListAction extends AuthAction
{
    /** 조회 */
    public static final int EDU_LIST_FIND 	= 1001;
    /** 삭제 */
    public static final int EDU_LIST_DELETE = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduCourseContListForm eduCourseContListForm=(EduCourseContListForm) form;
        
        switch (eduCourseContListForm.getStrutsAction())
        {
            case EduCourseContListAction.EDU_LIST_FIND:
            	findBdList(request, eduCourseContListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduCourseContListAction.BASE_SET_HEADER:
                setHeader(request, response, eduCourseContListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduCourseContListAction.BASE_GRID_EXPORT:
            	findBdList(request, eduCourseContListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case EduCourseContListAction.EDU_LIST_DELETE:
                deleteKey(request, eduCourseContListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
          default:
                returnActionForward = mapping.findForward("eduCourseContList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduCourseContListForm eduCourseContListForm) throws IOException
    {
        super.setHeader(request, response, eduCourseContListForm.getListId(), eduCourseContListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param eduCourseContListForm
     * @throws ServiceException 
     * @throws Exception
     */
    private void findBdList(HttpServletRequest request, EduCourseContListForm eduCourseContListForm, HttpServletResponse response,boolean excelExport) throws IOException, ServiceException
    {
    	EduCourseContListService eduCourseContListService = (EduCourseContListService) getBean("eduCourseContListService");        

    	EduCourseCommonDTO eduCourseCommonDTO = eduCourseContListForm.getEduCourseCommonDTO();
    	eduCourseCommonDTO.setCompNo(getUser(request).getCompNo());
    	eduCourseCommonDTO.setEduCrsContId(eduCourseContListForm.getEduCourseContCommonDTO().getEduCrsContId());
    	
    	eduCourseCommonDTO.setIsLoadMaxCount("Y".equals(eduCourseContListForm.getIsLoadMaxCount())?true:false);
    	eduCourseCommonDTO.setFirstRow(eduCourseContListForm.getFirstRow());
    	eduCourseCommonDTO.setOrderBy(eduCourseContListForm.getOrderBy());
    	eduCourseCommonDTO.setDirection(eduCourseContListForm.getDirection());
    	
        //리스트를 조회한다.
        List resultList = eduCourseContListService.findList(eduCourseCommonDTO,getUser(request));
        
        
        String totalCount = "";
        if(Integer.parseInt(eduCourseContListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduCourseContListService.findTotalCount(eduCourseCommonDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduCourseContListForm.getListId(),eduCourseContListForm.getCurrentPageId(), eduCourseContListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
    
    
    
    private void deleteKey(HttpServletRequest request, EduCourseContListForm eduCourseContListForm) throws Exception
    {
        EduCourseContListService eduCourseContListService = (EduCourseContListService) getBean("eduCourseContListService");        
        
        String[] deleteRows = eduCourseContListForm.getDeleteRows();
        String compNo=getUser(request).getCompNo();
        eduCourseContListService.deleteKey(deleteRows,compNo);
        
        setAjaxStatus(request);
    }
}
