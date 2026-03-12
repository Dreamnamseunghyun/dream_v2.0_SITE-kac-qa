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
import enhance.kac.edu.treval.job.dto.EduTrevalJobPracCommonDTO;
import enhance.kac.edu.treval.job.form.EduTrevalJobPracListForm;
import enhance.kac.edu.treval.job.service.EduTrevalJobPracListService;

/**
 * 직무교육훈련실기 - 목록 action
 * @author  hyosung
 * @version EduTrevalJobPracListAction.java $Id:$
 * @since   1.0
 * @struts:action path="/eduTrevalJobPracList" name="eduTrevalJobPracListForm"
 *                input="/enhance/kac/edu/treval/job/eduTrevalJobPracList.jsp" scope="request"
 *                validate="false"
 */
public class EduTrevalJobPracListAction extends AuthAction
{
    public static final int EDU_LIST_FIND 	= 1001;
    public static final int EDU_LIST_DELETE = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduTrevalJobPracListForm eduTrevalJobPracListForm=(EduTrevalJobPracListForm) form;
        
        switch (eduTrevalJobPracListForm.getStrutsAction())
        {
            case EduTrevalJobPracListAction.EDU_LIST_FIND:
            	findList(request, eduTrevalJobPracListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduTrevalJobPracListAction.BASE_SET_HEADER:
                setHeader(request, response, eduTrevalJobPracListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduTrevalJobPracListAction.BASE_GRID_EXPORT:
            	findList(request, eduTrevalJobPracListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case EduTrevalJobPracListAction.EDU_LIST_DELETE:
                deleteKey(request, eduTrevalJobPracListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
          default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduTrevalJobPracListForm eduTrevalJobPracListForm) throws IOException
    {
        super.setHeader(request, response, eduTrevalJobPracListForm.getListId(), eduTrevalJobPracListForm.getCurrentPageId()); 
    }

    private void findList(HttpServletRequest request, EduTrevalJobPracListForm eduTrevalJobPracListForm, HttpServletResponse response,boolean excelExport) throws IOException, ServiceException
    {
    	EduTrevalJobPracListService eduTrevalJobPracListService = (EduTrevalJobPracListService) getBean("eduTrevalJobPracListService");        

    	EduTrevalJobCommonDTO eduTrevalJobCommonDTO = eduTrevalJobPracListForm.getEduTrevalJobCommonDTO();
    	EduTrevalJobPracCommonDTO eduTrevalJobPracCommonDTO = eduTrevalJobPracListForm.getEduTrevalJobPracCommonDTO();
    	
    	eduTrevalJobCommonDTO.setIsLoadMaxCount("Y".equals(eduTrevalJobPracListForm.getIsLoadMaxCount())?true:false);
    	eduTrevalJobCommonDTO.setFirstRow(eduTrevalJobPracListForm.getFirstRow());
    	eduTrevalJobCommonDTO.setOrderBy(eduTrevalJobPracListForm.getOrderBy());
    	eduTrevalJobCommonDTO.setDirection(eduTrevalJobPracListForm.getDirection());
    	
        List resultList = eduTrevalJobPracListService.findList(eduTrevalJobCommonDTO, eduTrevalJobPracCommonDTO, getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(eduTrevalJobPracListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduTrevalJobPracListService.findTotalCount(eduTrevalJobCommonDTO, eduTrevalJobPracCommonDTO, getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduTrevalJobPracListForm.getListId(),eduTrevalJobPracListForm.getCurrentPageId(), eduTrevalJobPracListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
    
    private void deleteKey(HttpServletRequest request, EduTrevalJobPracListForm eduTrevalJobPracListForm) throws Exception
    {
        EduTrevalJobPracListService eduTrevalJobPracListService = (EduTrevalJobPracListService) getBean("eduTrevalJobPracListService");        
        
        String[] deleteRows = eduTrevalJobPracListForm.getDeleteRows();
        String compNo=getUser(request).getCompNo();
        eduTrevalJobPracListService.deleteKey(deleteRows,compNo);
        
        setAjaxStatus(request);
    }
}
