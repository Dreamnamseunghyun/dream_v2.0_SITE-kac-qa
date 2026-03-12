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
import enhance.kac.edu.mng.tch.dto.EduMngTchCommonDTO;
import enhance.kac.edu.mng.tch.dto.EduMngTchInfoCommonDTO;
import enhance.kac.edu.mng.tch.form.EduMngTchInfoListForm;
import enhance.kac.edu.mng.tch.service.EduMngTchInfoListService;

/**
 * 교관관리 - 목록 action
 * @author  hyosung
 * @version EduMngTchInfoListAction.java $Id:$
 * @since   1.0
 * @struts:action path="/eduMngTchInfoList" name="eduMngTchInfoListForm"
 *                input="/enhance/kac/edu/mng/tch/eduMngTchInfoList.jsp" scope="request"
 *                validate="false"
 */
public class EduMngTchInfoListAction extends AuthAction
{
    /** 조회 */
    public static final int EDU_LIST_FIND 	= 1001;
    /** 삭제 */
    public static final int EDU_LIST_DELETE = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        EduMngTchInfoListForm eduMngTchInfoListForm=(EduMngTchInfoListForm) form;
        
        switch (eduMngTchInfoListForm.getStrutsAction())
        {
            case EduMngTchInfoListAction.EDU_LIST_FIND:
            	findBdList(request, eduMngTchInfoListForm, response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduMngTchInfoListAction.BASE_SET_HEADER:
                setHeader(request, response, eduMngTchInfoListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case EduMngTchInfoListAction.BASE_GRID_EXPORT:
            	findBdList(request, eduMngTchInfoListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case EduMngTchInfoListAction.EDU_LIST_DELETE:
                deleteKey(request, eduMngTchInfoListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
          default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, EduMngTchInfoListForm eduMngTchInfoListForm) throws IOException
    {
        super.setHeader(request, response, eduMngTchInfoListForm.getListId(), eduMngTchInfoListForm.getCurrentPageId()); 
    }
    
    private void findBdList(HttpServletRequest request, EduMngTchInfoListForm eduMngTchInfoListForm, HttpServletResponse response,boolean excelExport) throws IOException, ServiceException
    {
    	EduMngTchInfoListService eduMngTchInfoListService = (EduMngTchInfoListService) getBean("eduMngTchInfoListService");        

    	EduMngTchInfoCommonDTO eduMngTchInfoCommonDTO = eduMngTchInfoListForm.getEduMngTchInfoCommonDTO();
    	EduMngTchCommonDTO eduMngTchCommonDTO = eduMngTchInfoListForm.getEduMngTchCommonDTO();
    	
    	eduMngTchInfoCommonDTO.setIsLoadMaxCount("Y".equals(eduMngTchInfoListForm.getIsLoadMaxCount())?true:false);
    	eduMngTchInfoCommonDTO.setFirstRow(eduMngTchInfoListForm.getFirstRow());
    	eduMngTchInfoCommonDTO.setOrderBy(eduMngTchInfoListForm.getOrderBy());
    	eduMngTchInfoCommonDTO.setDirection(eduMngTchInfoListForm.getDirection());
    	
        List resultList = eduMngTchInfoListService.findList(eduMngTchCommonDTO, eduMngTchInfoCommonDTO,getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(eduMngTchInfoListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = eduMngTchInfoListService.findTotalCount(eduMngTchCommonDTO, eduMngTchInfoCommonDTO,getUser(request));
        
        if(excelExport) super.makeGridExport(resultList, request, response,eduMngTchInfoListForm.getListId(),eduMngTchInfoListForm.getCurrentPageId(), eduMngTchInfoListForm.getFileName());
        else super.makeJsonResult(resultList, request, response,totalCount);
    }
    
    private void deleteKey(HttpServletRequest request, EduMngTchInfoListForm eduMngTchInfoListForm) throws Exception
    {
        EduMngTchInfoListService eduMngTchInfoListService = (EduMngTchInfoListService) getBean("eduMngTchInfoListService");        
        
        String[] deleteRows = eduMngTchInfoListForm.getDeleteRows();
        String compNo=getUser(request).getCompNo();
        eduMngTchInfoListService.deleteKey(deleteRows,compNo);
        
        setAjaxStatus(request);
    }
}
