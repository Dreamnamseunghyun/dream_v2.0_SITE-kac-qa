package enhance.kac.edu.mng.stopcert.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.mng.stopcert.dto.EduMngStopCertCommonDTO;
import enhance.kac.edu.mng.stopcert.form.EduMngStopCertListForm;
import enhance.kac.edu.mng.stopcert.service.EduMngStopCertListService;

/**
 * @author  
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/eduMngStopCertList" name="eduMngStopCertListForm"
 *                input="/enhance/kac/edu/mng/stopcert/eduMngStopCertList.jsp" scope="request"
 *                validate="false"
 */
public class EduMngStopCertListAction extends AuthAction
{
    public static final int EDU_MNG_CERT_LIST_FIND   = 1001;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduMngStopCertListForm eduMngStopCertListForm = (EduMngStopCertListForm) form;
        
        switch (eduMngStopCertListForm.getStrutsAction())
        {
            case EduMngStopCertListAction.BASE_SET_HEADER:
                setHeader(request, response, eduMngStopCertListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduMngStopCertListAction.EDU_MNG_CERT_LIST_FIND:
                findList(request, response, eduMngStopCertListForm, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;      
            case EduMngStopCertListAction.BASE_GRID_EXPORT:
            	findList(request, response, eduMngStopCertListForm, true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduMngStopCertListForm eduMngStopCertListForm) throws IOException
    {
        super.setHeader(request, response, eduMngStopCertListForm.getListId(), eduMngStopCertListForm.getCurrentPageId()); 
    }
    
    private void findList(HttpServletRequest request, HttpServletResponse response, EduMngStopCertListForm eduMngStopCertListForm, boolean excelExport)  throws IOException
    {
    	EduMngStopCertListService eduMngStopCertListService = (EduMngStopCertListService) getBean("eduMngStopCertListService");        
    	EduMngStopCertCommonDTO eduMngStopCertCommonDTO = eduMngStopCertListForm.getEduMngStopCertCommonDTO();
    	eduMngStopCertCommonDTO.setCompNo((getUser(request).getCompNo()));

        eduMngStopCertCommonDTO.setIsLoadMaxCount("Y".equals(eduMngStopCertListForm.getIsLoadMaxCount())?true:false);
        eduMngStopCertCommonDTO.setFirstRow(eduMngStopCertListForm.getFirstRow());
        eduMngStopCertCommonDTO.setOrderBy(eduMngStopCertListForm.getOrderBy());
        eduMngStopCertCommonDTO.setDirection(eduMngStopCertListForm.getDirection());

        List resultList = eduMngStopCertListService.findList(eduMngStopCertCommonDTO, getUser(request));

        String totalCount = "";
        if(Integer.parseInt(eduMngStopCertListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduMngStopCertListService.findTotalCount(eduMngStopCertCommonDTO, getUser(request));
        
        if(excelExport) 
        {
            super.makeGridExport(resultList, request, response,eduMngStopCertListForm.getListId(),eduMngStopCertListForm.getCurrentPageId(), eduMngStopCertListForm.getFileName());
        }
        else 
        {
            super.makeJsonResult(resultList, request, response,totalCount);
        }
    }
}
