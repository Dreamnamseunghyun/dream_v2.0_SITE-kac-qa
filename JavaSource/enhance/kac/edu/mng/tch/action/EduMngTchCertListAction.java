package enhance.kac.edu.mng.tch.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.rpc.ServiceException;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import enhance.kac.edu.mng.tch.dto.EduMngTchCertCommonDTO;
import enhance.kac.edu.mng.tch.dto.EduMngTchCommonDTO;
import enhance.kac.edu.mng.tch.form.EduMngTchCertListForm;
import enhance.kac.edu.mng.tch.service.EduMngTchCertListService;

/**
 * 교관관리 - 목록 action
 * @author  hyosung
 * @version EduMngTchCertListAction.java $Id:$
 * @since   1.0
 * @struts:action path="/eduMngTchCertList" name="eduMngTchCertListForm"
 *                input="/enhance/kac/edu/mng/tch/eduMngTchCertList.jsp" scope="request"
 *                validate="false"
 */
public class EduMngTchCertListAction extends AuthAction
{
    /** 조회 */
    public static final int EDU_LIST_FIND 	= 1001;
    /** 삭제 */
    public static final int EDU_LIST_DELETE = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduMngTchCertListForm eduMngTchCertListForm=(EduMngTchCertListForm) form;
        
        switch (eduMngTchCertListForm.getStrutsAction())
        {
            case EduMngTchCertListAction.EDU_LIST_FIND:
            	findBdList(request, eduMngTchCertListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduMngTchCertListAction.BASE_SET_HEADER:
                setHeader(request, response, eduMngTchCertListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduMngTchCertListAction.BASE_GRID_EXPORT:
            	findBdList(request, eduMngTchCertListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
          default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduMngTchCertListForm eduMngTchCertListForm) throws IOException
    {
        super.setHeader(request, response, eduMngTchCertListForm.getListId(), eduMngTchCertListForm.getCurrentPageId()); 
    }
    
    private void findBdList(HttpServletRequest request, EduMngTchCertListForm eduMngTchCertListForm, HttpServletResponse response,boolean excelExport) throws IOException, ServiceException
    {
    	EduMngTchCertListService eduMngTchCertListService = (EduMngTchCertListService) getBean("eduMngTchCertListService");        

    	EduMngTchCertCommonDTO eduMngTchCertCommonDTO = eduMngTchCertListForm.getEduMngTchCertCommonDTO();
    	EduMngTchCommonDTO eduMngTchCommonDTO = eduMngTchCertListForm.getEduMngTchCommonDTO();
    	
    	eduMngTchCertCommonDTO.setIsLoadMaxCount("Y".equals(eduMngTchCertListForm.getIsLoadMaxCount())?true:false);
    	eduMngTchCertCommonDTO.setFirstRow(eduMngTchCertListForm.getFirstRow());
    	eduMngTchCertCommonDTO.setOrderBy(eduMngTchCertListForm.getOrderBy());
    	eduMngTchCertCommonDTO.setDirection(eduMngTchCertListForm.getDirection());
    	
        List resultList = eduMngTchCertListService.findList(eduMngTchCommonDTO, eduMngTchCertCommonDTO,getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(eduMngTchCertListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduMngTchCertListService.findTotalCount(eduMngTchCommonDTO, eduMngTchCertCommonDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduMngTchCertListForm.getListId(),eduMngTchCertListForm.getCurrentPageId(), eduMngTchCertListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
}
