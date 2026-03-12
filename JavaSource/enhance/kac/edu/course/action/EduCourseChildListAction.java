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
import enhance.kac.edu.course.dto.EduCourseChildCommonDTO;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;
import enhance.kac.edu.course.form.EduCourseChildListForm;
import enhance.kac.edu.course.service.EduCourseChildListService;

/**
 * 교육훈련과정 입교가능 - 목록 action
 * @author  hyosung
 * @version EduCourseChildListAction.java $Id:$
 * @since   1.0
 * @struts:action path="/eduCourseChildList" name="eduCourseChildListForm"
 *                input="/enhance/kac/edu/course/eduCourseChildList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduCourseChildList" path="/enhance/kac/edu/course/eduCourseChildList.jsp"
 *                        redirect="false"
 */
public class EduCourseChildListAction extends AuthAction
{
    /** 조회 */
    public static final int EDU_LIST_FIND 	= 1001;
    /** 삭제 */
    public static final int EDU_LIST_DELETE = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduCourseChildListForm eduCourseChildListForm=(EduCourseChildListForm) form;
        
        switch (eduCourseChildListForm.getStrutsAction())
        {
            case EduCourseChildListAction.EDU_LIST_FIND:
            	findBdList(request, eduCourseChildListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduCourseChildListAction.BASE_SET_HEADER:
                setHeader(request, response, eduCourseChildListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduCourseChildListAction.BASE_GRID_EXPORT:
            	findBdList(request, eduCourseChildListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case EduCourseChildListAction.EDU_LIST_DELETE:
                deleteKey(request, eduCourseChildListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
          default:
                returnActionForward = mapping.findForward("eduCourseChildList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduCourseChildListForm eduCourseChildListForm) throws IOException
    {
        super.setHeader(request, response, eduCourseChildListForm.getListId(), eduCourseChildListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param eduCourseChildListForm
     * @throws ServiceException 
     * @throws Exception
     */
    private void findBdList(HttpServletRequest request, EduCourseChildListForm eduCourseChildListForm, HttpServletResponse response,boolean excelExport) throws IOException, ServiceException
    {
    	EduCourseChildListService eduCourseChildListService = (EduCourseChildListService) getBean("eduCourseChildListService");        

    	EduCourseCommonDTO eduCourseCommonDTO = eduCourseChildListForm.getEduCourseCommonDTO();
    	eduCourseCommonDTO.setCompNo(getUser(request).getCompNo());
    	eduCourseCommonDTO.setEduCrsMapId(eduCourseChildListForm.getEduCourseChildCommonDTO().getEduCrsMapId());
    	
    	eduCourseCommonDTO.setIsLoadMaxCount("Y".equals(eduCourseChildListForm.getIsLoadMaxCount())?true:false);
    	eduCourseCommonDTO.setFirstRow(eduCourseChildListForm.getFirstRow());
    	eduCourseCommonDTO.setOrderBy(eduCourseChildListForm.getOrderBy());
    	eduCourseCommonDTO.setDirection(eduCourseChildListForm.getDirection());
    	
        //리스트를 조회한다.
        List resultList = eduCourseChildListService.findList(eduCourseCommonDTO,getUser(request));
        
        
        String totalCount = "";
        if(Integer.parseInt(eduCourseChildListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduCourseChildListService.findTotalCount(eduCourseCommonDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduCourseChildListForm.getListId(),eduCourseChildListForm.getCurrentPageId(), eduCourseChildListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
    
    
    
    private void deleteKey(HttpServletRequest request, EduCourseChildListForm eduCourseChildListForm) throws Exception
    {
        EduCourseChildListService eduCourseChildListService = (EduCourseChildListService) getBean("eduCourseChildListService");        
        
        String[] deleteRows = eduCourseChildListForm.getDeleteRows();
        String compNo=getUser(request).getCompNo();
        eduCourseChildListService.deleteKey(deleteRows,compNo);
        
        setAjaxStatus(request);
    }
}
