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
import enhance.kac.edu.course.form.EduCourseEqListForm;
import enhance.kac.edu.course.service.EduCourseEqListService;

/**
 * 교육훈련과정 입교가능 - 목록 action
 * @author  hyosung
 * @version EduCourseEqListAction.java $Id:$
 * @since   1.0
 * @struts:action path="/eduCourseEqList" name="eduCourseEqListForm"
 *                input="/enhance/kac/edu/course/eduCourseEqList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduCourseEqList" path="/enhance/kac/edu/course/eduCourseEqList.jsp"
 *                        redirect="false"
 */
public class EduCourseEqListAction extends AuthAction
{
    /** 조회 */
    public static final int EDU_LIST_FIND 	= 1001;
    /** 삭제 */
    public static final int EDU_LIST_DELETE = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduCourseEqListForm eduCourseEqListForm=(EduCourseEqListForm) form;
        
        switch (eduCourseEqListForm.getStrutsAction())
        {
            case EduCourseEqListAction.EDU_LIST_FIND:
            	findBdList(request, eduCourseEqListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduCourseEqListAction.BASE_SET_HEADER:
                setHeader(request, response, eduCourseEqListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduCourseEqListAction.BASE_GRID_EXPORT:
            	findBdList(request, eduCourseEqListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case EduCourseEqListAction.EDU_LIST_DELETE:
                deleteKey(request, eduCourseEqListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
          default:
                returnActionForward = mapping.findForward("eduCourseEqList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduCourseEqListForm eduCourseEqListForm) throws IOException
    {
        super.setHeader(request, response, eduCourseEqListForm.getListId(), eduCourseEqListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param eduCourseEqListForm
     * @throws ServiceException 
     * @throws Exception
     */
    private void findBdList(HttpServletRequest request, EduCourseEqListForm eduCourseEqListForm, HttpServletResponse response,boolean excelExport) throws IOException, ServiceException
    {
    	EduCourseEqListService eduCourseEqListService = (EduCourseEqListService) getBean("eduCourseEqListService");        

    	EduCourseCommonDTO eduCourseCommonDTO = eduCourseEqListForm.getEduCourseCommonDTO();
    	eduCourseCommonDTO.setCompNo(getUser(request).getCompNo());
    	eduCourseCommonDTO.setEduCrsEqId(eduCourseEqListForm.getEduCourseEqCommonDTO().getEduCrsEqId());
    	
    	eduCourseCommonDTO.setIsLoadMaxCount("Y".equals(eduCourseEqListForm.getIsLoadMaxCount())?true:false);
    	eduCourseCommonDTO.setFirstRow(eduCourseEqListForm.getFirstRow());
    	eduCourseCommonDTO.setOrderBy(eduCourseEqListForm.getOrderBy());
    	eduCourseCommonDTO.setDirection(eduCourseEqListForm.getDirection());
    	
        //리스트를 조회한다.
        List resultList = eduCourseEqListService.findList(eduCourseCommonDTO,getUser(request));
        
        
        String totalCount = "";
        if(Integer.parseInt(eduCourseEqListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduCourseEqListService.findTotalCount(eduCourseCommonDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduCourseEqListForm.getListId(),eduCourseEqListForm.getCurrentPageId(), eduCourseEqListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
    
    
    
    private void deleteKey(HttpServletRequest request, EduCourseEqListForm eduCourseEqListForm) throws Exception
    {
        EduCourseEqListService eduCourseEqListService = (EduCourseEqListService) getBean("eduCourseEqListService");        
        
        String[] deleteRows = eduCourseEqListForm.getDeleteRows();
        String compNo=getUser(request).getCompNo();
        eduCourseEqListService.deleteKey(deleteRows,compNo);
        
        setAjaxStatus(request);
    }
}
