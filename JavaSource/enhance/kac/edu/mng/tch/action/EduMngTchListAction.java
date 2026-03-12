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
import dream.work.pm.list.action.MaPmMstrListAction;
import dream.work.pm.list.form.MaPmMstrListForm;
import dream.work.pm.list.service.MaPmMstrListService;
import enhance.kac.edu.mng.tch.dto.EduMngTchCommonDTO;
import enhance.kac.edu.mng.tch.form.EduMngTchListForm;
import enhance.kac.edu.mng.tch.service.EduMngTchListService;

/**
 * 교관관리 - 목록 action
 * @author  hyosung
 * @version EduMngTchListAction.java $Id:$
 * @since   1.0
 * @struts:action path="/eduMngTchList" name="eduMngTchListForm"
 *                input="/enhance/kac/edu/mng/tch/eduMngTchList.jsp" scope="request"
 *                validate="false"
 */
public class EduMngTchListAction extends AuthAction
{
    /** 조회 */
    public static final int EDU_LIST_FIND 	= 1001;
    /** 삭제 */
    public static final int EDU_LIST_DELETE	= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduMngTchListForm eduMngTchListForm=(EduMngTchListForm) form;
        
        switch (eduMngTchListForm.getStrutsAction())
        {
            case EduMngTchListAction.EDU_LIST_FIND:
            	findBdList(request, eduMngTchListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduMngTchListAction.EDU_LIST_DELETE:
            	deleteList(request, eduMngTchListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case EduMngTchListAction.BASE_SET_HEADER:
                setHeader(request, response, eduMngTchListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduMngTchListAction.BASE_GRID_EXPORT:
            	findBdList(request, eduMngTchListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduMngTchListForm eduMngTchListForm) throws IOException
    {
        super.setHeader(request, response, eduMngTchListForm.getListId(), eduMngTchListForm.getCurrentPageId()); 
    }
    
    private void findBdList(HttpServletRequest request, EduMngTchListForm eduMngTchListForm, HttpServletResponse response,boolean excelExport) throws IOException, ServiceException
    {
    	EduMngTchListService eduMngTchListService = (EduMngTchListService) getBean("eduMngTchListService");        

    	EduMngTchCommonDTO eduMngTchCommonDTO = eduMngTchListForm.getEduMngTchCommonDTO();
    	eduMngTchCommonDTO.setCompNo(getUser(request).getCompNo());
    	
    	eduMngTchCommonDTO.setIsLoadMaxCount("Y".equals(eduMngTchListForm.getIsLoadMaxCount())?true:false);
    	eduMngTchCommonDTO.setFirstRow(eduMngTchListForm.getFirstRow());
    	eduMngTchCommonDTO.setOrderBy(eduMngTchListForm.getOrderBy());
    	eduMngTchCommonDTO.setDirection(eduMngTchListForm.getDirection());
    	
        List resultList = eduMngTchListService.findList(eduMngTchCommonDTO,getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(eduMngTchListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduMngTchListService.findTotalCount(eduMngTchCommonDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduMngTchListForm.getListId(),eduMngTchListForm.getCurrentPageId(), eduMngTchListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
    
    /**
     * delete
     * @author  hankyul
     * @version $Id: EduMngTchListAction.java,v 1.2 2015/12/02 01:21:30 hankyul Exp $
     * @since   1.0
     * 
     * @param eduMngTchListForm
     * @param request
     */
    private void deleteList(HttpServletRequest request, EduMngTchListForm eduMngTchListForm) throws Exception
    {
    	EduMngTchListService eduMngTchListService = (EduMngTchListService) getBean("eduMngTchListService");
    	String[] deleteRows = eduMngTchListForm.getDeleteRows();    // sheet 내역
        
    	eduMngTchListService.deleteList(deleteRows,getUser(request).getCompNo());
        
        setAjaxStatus(request);
    }
}
