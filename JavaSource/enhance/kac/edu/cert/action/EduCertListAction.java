package enhance.kac.edu.cert.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.rpc.ServiceException;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.cert.dto.EduCertCommonDTO;
import enhance.kac.edu.cert.form.EduCertListForm;
import enhance.kac.edu.cert.service.EduCertListService;

/**
 * 자격증마스터 목록 Action
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @struts:action path="/eduCertList" name="eduCertListForm"
 *                input="/enhance/kac/edu/cert/eduCertList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="eduCertList" path="/enhance/kac/edu/cert/eduCertList.jsp"
 *                        redirect="false"
 */
public class EduCertListAction extends AuthAction
{
    public static final int EDU_LIST_FIND 	= 1001;
    public static final int EDU_LIST_DELETE = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduCertListForm eduCertListForm=(EduCertListForm) form;
        
        switch (eduCertListForm.getStrutsAction())
        {
            case EduCertListAction.EDU_LIST_FIND:
                findList(request, eduCertListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduCertListAction.BASE_SET_HEADER:
                setHeader(request, response, eduCertListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduCertListAction.BASE_GRID_EXPORT:
                findList(request, eduCertListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case EduCertListAction.EDU_LIST_DELETE:
                deleteKey(request, eduCertListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
          default:
                returnActionForward = mapping.findForward("eduCertList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduCertListForm eduCertListForm) throws IOException
    {
        super.setHeader(request, response, eduCertListForm.getListId(), eduCertListForm.getCurrentPageId()); 
    }
    
    private void findList(HttpServletRequest request, EduCertListForm eduCertListForm, HttpServletResponse response,boolean excelExport) throws IOException, ServiceException
    {
    	EduCertListService eduCertListService = (EduCertListService) getBean("eduCertListService");        

    	EduCertCommonDTO eduCertCommonDTO = eduCertListForm.getEduCertCommonDTO();
    	eduCertCommonDTO.setCompNo(getUser(request).getCompNo());
    	
    	eduCertCommonDTO.setIsLoadMaxCount("Y".equals(eduCertListForm.getIsLoadMaxCount())?true:false);
    	eduCertCommonDTO.setFirstRow(eduCertListForm.getFirstRow());
    	eduCertCommonDTO.setOrderBy(eduCertListForm.getOrderBy());
    	eduCertCommonDTO.setDirection(eduCertListForm.getDirection());
    	
        List resultList = eduCertListService.findList(eduCertCommonDTO,getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(eduCertListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduCertListService.findTotalCount(eduCertCommonDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduCertListForm.getListId(),eduCertListForm.getCurrentPageId(), eduCertListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
    
    private void deleteKey(HttpServletRequest request, EduCertListForm eduCertListForm) throws Exception
    {
        EduCertListService eduCertListService = (EduCertListService) getBean("eduCertListService");        
        
        String[] deleteRows = eduCertListForm.getDeleteRows();
        String compNo=getUser(request).getCompNo();
        eduCertListService.deleteKey(deleteRows,compNo);
        
        setAjaxStatus(request);
    }
}
