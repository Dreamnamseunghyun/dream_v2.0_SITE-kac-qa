package enhance.kac.edu.treval.job.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.rpc.ServiceException;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.treval.job.dto.EduTrevalJobCommonDTO;
import enhance.kac.edu.treval.job.form.EduTrevalJobListForm;
import enhance.kac.edu.treval.job.service.EduTrevalJobListService;

/**
 * 직무교육훈련실기 - 목록 action
 * @author  hyosung
 * @version EduTrevalJobListAction.java $Id:$
 * @since   1.0
 * @struts:action path="/eduTrevalJobList" name="eduTrevalJobListForm"
 *                input="/enhance/kac/edu/treval/job/eduTrevalJobList.jsp" scope="request"
 *                validate="false"
 */
public class EduTrevalJobListAction extends AuthAction
{
    /** 조회 */
    public static final int EDU_LIST_FIND 	= 1001;
    /** 삭제 */
    public static final int EDU_LIST_DELETE = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduTrevalJobListForm eduTrevalJobListForm=(EduTrevalJobListForm) form;
        
        switch (eduTrevalJobListForm.getStrutsAction())
        {
            case EduTrevalJobListAction.EDU_LIST_FIND:
            	findList(request, eduTrevalJobListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduTrevalJobListAction.BASE_SET_HEADER:
                setHeader(request, response, eduTrevalJobListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduTrevalJobListAction.BASE_GRID_EXPORT:
            	findList(request, eduTrevalJobListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case EduTrevalJobListAction.EDU_LIST_DELETE:
                deleteKey(request, eduTrevalJobListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
          default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduTrevalJobListForm eduTrevalJobListForm) throws IOException
    {
        super.setHeader(request, response, eduTrevalJobListForm.getListId(), eduTrevalJobListForm.getCurrentPageId()); 
    }
    
    private void findList(HttpServletRequest request, EduTrevalJobListForm eduTrevalJobListForm, HttpServletResponse response,boolean excelExport) throws IOException, ServiceException
    {
    	EduTrevalJobListService eduTrevalJobListService = (EduTrevalJobListService) getBean("eduTrevalJobListService");        

    	EduTrevalJobCommonDTO eduTrevalJobCommonDTO = eduTrevalJobListForm.getEduTrevalJobCommonDTO();
    	eduTrevalJobCommonDTO.setCompNo(getUser(request).getCompNo());
    	
    	eduTrevalJobCommonDTO.setIsLoadMaxCount("Y".equals(eduTrevalJobListForm.getIsLoadMaxCount())?true:false);
    	eduTrevalJobCommonDTO.setFirstRow(eduTrevalJobListForm.getFirstRow());
    	eduTrevalJobCommonDTO.setOrderBy(eduTrevalJobListForm.getOrderBy());
    	eduTrevalJobCommonDTO.setDirection(eduTrevalJobListForm.getDirection());
    	
        List resultList = eduTrevalJobListService.findList(eduTrevalJobCommonDTO,getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(eduTrevalJobListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduTrevalJobListService.findTotalCount(eduTrevalJobCommonDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduTrevalJobListForm.getListId(),eduTrevalJobListForm.getCurrentPageId(), eduTrevalJobListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
    
    private void deleteKey(HttpServletRequest request, EduTrevalJobListForm eduTrevalJobListForm) throws Exception
    {
        EduTrevalJobListService eduTrevalJobListService = (EduTrevalJobListService) getBean("eduTrevalJobListService");        
        
        String[] deleteRows = eduTrevalJobListForm.getDeleteRows();
        String compNo=getUser(request).getCompNo();
        eduTrevalJobListService.deleteKey(deleteRows,compNo);
        
        setAjaxStatus(request);
    }
}
