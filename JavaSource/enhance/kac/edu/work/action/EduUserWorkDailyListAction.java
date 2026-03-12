package enhance.kac.edu.work.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.rpc.ServiceException;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.work.dto.EduUserWorkCommonDTO;
import enhance.kac.edu.work.form.EduUserWorkDailyListForm;
import enhance.kac.edu.work.service.EduUserWorkDailyListService;

/**
 * 개인별근무표일정 목록 Action
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @struts:action path="/eduUserWorkDailyList" name="eduUserWorkDailyListForm"
 *                input="/enhance/kac/edu/work/eduUserWorkDailyList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduUserWorkDailyList" path="/enhance/kac/edu/work/eduUserWorkDailyList.jsp"
 *                        redirect="false"
 */
public class EduUserWorkDailyListAction extends AuthAction
{
    public static final int EDU_LIST_FIND 	= 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduUserWorkDailyListForm eduUserWorkDailyListForm=(EduUserWorkDailyListForm) form;
        
        switch (eduUserWorkDailyListForm.getStrutsAction())
        {
            case EduUserWorkDailyListAction.EDU_LIST_FIND:
                findList(request, eduUserWorkDailyListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduUserWorkDailyListAction.BASE_SET_HEADER:
                setHeader(request, response, eduUserWorkDailyListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduUserWorkDailyListAction.BASE_GRID_EXPORT:
                findList(request, eduUserWorkDailyListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
          default:
                returnActionForward = mapping.findForward("eduUserWorkDailyList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduUserWorkDailyListForm eduUserWorkDailyListForm) throws IOException
    {
        super.setHeader(request, response, eduUserWorkDailyListForm.getListId(), eduUserWorkDailyListForm.getCurrentPageId()); 
    }
    
    private void findList(HttpServletRequest request, EduUserWorkDailyListForm eduUserWorkDailyListForm, HttpServletResponse response,boolean excelExport) throws IOException, ServiceException
    {
    	EduUserWorkDailyListService eduUserWorkDailyListService = (EduUserWorkDailyListService) getBean("eduUserWorkDailyListService");        

    	EduUserWorkCommonDTO eduUserWorkCommonDTO = eduUserWorkDailyListForm.getEduUserWorkCommonDTO();
    	eduUserWorkCommonDTO.setCompNo(getUser(request).getCompNo());
    	
    	eduUserWorkCommonDTO.setIsLoadMaxCount("Y".equals(eduUserWorkDailyListForm.getIsLoadMaxCount())?true:false);
    	eduUserWorkCommonDTO.setFirstRow(eduUserWorkDailyListForm.getFirstRow());
    	eduUserWorkCommonDTO.setOrderBy(eduUserWorkDailyListForm.getOrderBy());
    	eduUserWorkCommonDTO.setDirection(eduUserWorkDailyListForm.getDirection());
    	
        List resultList = eduUserWorkDailyListService.findList(eduUserWorkCommonDTO,getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(eduUserWorkDailyListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduUserWorkDailyListService.findTotalCount(eduUserWorkCommonDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduUserWorkDailyListForm.getListId(),eduUserWorkDailyListForm.getCurrentPageId(), eduUserWorkDailyListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
}
