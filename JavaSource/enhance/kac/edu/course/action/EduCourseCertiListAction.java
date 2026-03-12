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
import enhance.kac.edu.course.form.EduCourseCertiListForm;
import enhance.kac.edu.course.service.EduCourseCertiListService;

/**
 * 교육훈련과정 입교가능 - 목록 action
 * @author  hyosung
 * @version EduCourseCertiListAction.java $Id:$
 * @since   1.0
 * @struts:action path="/eduCourseCertiList" name="eduCourseCertiListForm"
 *                input="/enhance/kac/edu/course/eduCourseCertiList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduCourseCertiList" path="/enhance/kac/edu/course/eduCourseCertiList.jsp"
 *                        redirect="false"
 */
public class EduCourseCertiListAction extends AuthAction
{
    /** 조회 */
    public static final int EDU_LIST_FIND 	= 1001;
    /** 삭제 */
    public static final int EDU_LIST_DELETE = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduCourseCertiListForm eduCourseCertiListForm=(EduCourseCertiListForm) form;
        
        switch (eduCourseCertiListForm.getStrutsAction())
        {
            case EduCourseCertiListAction.EDU_LIST_FIND:
            	findBdList(request, eduCourseCertiListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduCourseCertiListAction.BASE_SET_HEADER:
                setHeader(request, response, eduCourseCertiListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduCourseCertiListAction.BASE_GRID_EXPORT:
            	findBdList(request, eduCourseCertiListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case EduCourseCertiListAction.EDU_LIST_DELETE:
                deleteKey(request, eduCourseCertiListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
          default:
                returnActionForward = mapping.findForward("eduCourseCertiList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduCourseCertiListForm eduCourseCertiListForm) throws IOException
    {
        super.setHeader(request, response, eduCourseCertiListForm.getListId(), eduCourseCertiListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param eduCourseCertiListForm
     * @throws ServiceException 
     * @throws Exception
     */
    private void findBdList(HttpServletRequest request, EduCourseCertiListForm eduCourseCertiListForm, HttpServletResponse response,boolean excelExport) throws IOException, ServiceException
    {
    	EduCourseCertiListService eduCourseCertiListService = (EduCourseCertiListService) getBean("eduCourseCertiListService");        

    	EduCourseCommonDTO eduCourseCommonDTO = eduCourseCertiListForm.getEduCourseCommonDTO();
    	eduCourseCommonDTO.setCompNo(getUser(request).getCompNo());
    	eduCourseCommonDTO.setEduCrsCertId(eduCourseCertiListForm.getEduCourseCertiCommonDTO().getEduCrsCertId());
    	
    	eduCourseCommonDTO.setIsLoadMaxCount("Y".equals(eduCourseCertiListForm.getIsLoadMaxCount())?true:false);
    	eduCourseCommonDTO.setFirstRow(eduCourseCertiListForm.getFirstRow());
    	eduCourseCommonDTO.setOrderBy(eduCourseCertiListForm.getOrderBy());
    	eduCourseCommonDTO.setDirection(eduCourseCertiListForm.getDirection());
    	
        //리스트를 조회한다.
        List resultList = eduCourseCertiListService.findList(eduCourseCommonDTO,getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(eduCourseCertiListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduCourseCertiListService.findTotalCount(eduCourseCommonDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduCourseCertiListForm.getListId(),eduCourseCertiListForm.getCurrentPageId(), eduCourseCertiListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
    
    
    
    private void deleteKey(HttpServletRequest request, EduCourseCertiListForm eduCourseCertiListForm) throws Exception
    {
        EduCourseCertiListService eduCourseCertiListService = (EduCourseCertiListService) getBean("eduCourseCertiListService");        
        
        String[] deleteRows = eduCourseCertiListForm.getDeleteRows();
        String compNo=getUser(request).getCompNo();
        eduCourseCertiListService.deleteKey(deleteRows,compNo);
        
        setAjaxStatus(request);
    }
}
