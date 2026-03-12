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
import enhance.kac.edu.course.form.EduCourseManualListForm;
import enhance.kac.edu.course.service.EduCourseManualListService;

/**
 * 교육훈련과정 교범 - 목록 action
 * @author  hyosung
 * @version EduCourseManualListAction.java $Id:$
 * @since   1.0
 * @struts:action path="/eduCourseManualList" name="eduCourseManualListForm"
 *                input="/enhance/kac/edu/course/eduCourseManualList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduCourseManualList" path="/enhance/kac/edu/course/eduCourseManualList.jsp"
 *                        redirect="false"
 */
public class EduCourseManualListAction extends AuthAction
{
    /** 조회 */
    public static final int EDU_LIST_FIND 	= 1001;
    /** 삭제 */
    public static final int EDU_LIST_DELETE = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduCourseManualListForm eduCourseManualListForm=(EduCourseManualListForm) form;
        
        switch (eduCourseManualListForm.getStrutsAction())
        {
            case EduCourseManualListAction.EDU_LIST_FIND:
            	findBdList(request, eduCourseManualListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduCourseManualListAction.BASE_SET_HEADER:
                setHeader(request, response, eduCourseManualListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduCourseManualListAction.BASE_GRID_EXPORT:
            	findBdList(request, eduCourseManualListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case EduCourseManualListAction.EDU_LIST_DELETE:
                deleteKey(request, eduCourseManualListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
          default:
                returnActionForward = mapping.findForward("eduCourseManualList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduCourseManualListForm eduCourseManualListForm) throws IOException
    {
        super.setHeader(request, response, eduCourseManualListForm.getListId(), eduCourseManualListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param request
     * @param eduCourseManualListForm
     * @throws ServiceException 
     * @throws Exception
     */
    private void findBdList(HttpServletRequest request, EduCourseManualListForm eduCourseManualListForm, HttpServletResponse response,boolean excelExport) throws IOException, ServiceException
    {
    	EduCourseManualListService eduCourseManualListService = (EduCourseManualListService) getBean("eduCourseManualListService");        

    	EduCourseCommonDTO eduCourseCommonDTO = eduCourseManualListForm.getEduCourseCommonDTO();
    	eduCourseCommonDTO.setCompNo(getUser(request).getCompNo());
    	eduCourseCommonDTO.setEduManualId(eduCourseManualListForm.getEduCourseManualCommonDTO().getEduManualId());
    	eduCourseCommonDTO.setIsLoadMaxCount("Y".equals(eduCourseManualListForm.getIsLoadMaxCount())?true:false);
    	eduCourseCommonDTO.setFirstRow(eduCourseManualListForm.getFirstRow());
    	eduCourseCommonDTO.setOrderBy(eduCourseManualListForm.getOrderBy());
    	eduCourseCommonDTO.setDirection(eduCourseManualListForm.getDirection());
    	
        //리스트를 조회한다.
        List resultList = eduCourseManualListService.findList(eduCourseCommonDTO,getUser(request));
        
        
        String totalCount = "";
        if(Integer.parseInt(eduCourseManualListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduCourseManualListService.findTotalCount(eduCourseCommonDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduCourseManualListForm.getListId(),eduCourseManualListForm.getCurrentPageId(), eduCourseManualListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
    
    
    
    private void deleteKey(HttpServletRequest request, EduCourseManualListForm eduCourseManualListForm) throws Exception
    {
        EduCourseManualListService eduCourseManualListService = (EduCourseManualListService) getBean("eduCourseManualListService");        
        
        String[] deleteRows = eduCourseManualListForm.getDeleteRows();
        String compNo=getUser(request).getCompNo();
        eduCourseManualListService.deleteKey(deleteRows,compNo);
        
        setAjaxStatus(request);
    }
}
