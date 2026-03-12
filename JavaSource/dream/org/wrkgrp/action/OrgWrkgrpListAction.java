package dream.org.wrkgrp.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.org.wrkgrp.dto.OrgWrkgrpCommonDTO;
import dream.org.wrkgrp.form.OrgWrkgrpListForm;
import dream.org.wrkgrp.service.OrgWrkgrpListService;

/**
 * 작업그룹 - 목록 action
 * @author  kim21017
 * @version $Id: $
 * @since   1.0
 * @struts:action path="/orgWrkgrpList" name="orgWrkgrpListForm"
 *                input="/dream/org/wrkgrp/orgWrkgrpList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="orgWrkgrpList" path="/dream/org/wrkgrp/orgWrkgrpList.jsp"
 *                        redirect="false"
 */
public class OrgWrkgrpListAction extends AuthAction
{
    /** 조회 */
    public static final int WKCTR_LIST_FIND   = 1001;
    /** 삭제 */
    public static final int WKCTR_LIST_DELETE = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        OrgWrkgrpListForm orgWrkgrpListForm = (OrgWrkgrpListForm) form;
        
        switch (orgWrkgrpListForm.getStrutsAction())
        {
            case OrgWrkgrpListAction.BASE_SET_HEADER:
                setHeader(request, response, orgWrkgrpListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case OrgWrkgrpListAction.WKCTR_LIST_FIND:
                findList(request, response, orgWrkgrpListForm,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;    
            case OrgWrkgrpListAction.WKCTR_LIST_DELETE:
            	deleteList(request, orgWrkgrpListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;       
            case OrgWrkgrpListAction.BASE_GRID_EXPORT:
            	findList(request, response, orgWrkgrpListForm,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("orgWrkgrpList");
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, OrgWrkgrpListForm orgWrkgrpListForm) throws IOException
    {
        super.setHeader(request, response, orgWrkgrpListForm.getListId(), orgWrkgrpListForm.getCurrentPageId()); 
    }
    
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param orgWrkgrpListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, OrgWrkgrpListForm orgWrkgrpListForm,boolean excelExport) throws IOException
    {
    	OrgWrkgrpListService orgWrkgrpListService = (OrgWrkgrpListService) getBean("orgWrkgrpListService");        

    	OrgWrkgrpCommonDTO orgWrkgrpCommonDTO = orgWrkgrpListForm.getOrgWrkgrpCommonDTO();
    	orgWrkgrpCommonDTO.setCompNo(getUser(request).getCompNo());
    	
    	orgWrkgrpCommonDTO.setIsLoadMaxCount("Y".equals(orgWrkgrpListForm.getIsLoadMaxCount())?true:false);
        orgWrkgrpCommonDTO.setFirstRow(orgWrkgrpListForm.getFirstRow());
        orgWrkgrpCommonDTO.setOrderBy(orgWrkgrpListForm.getOrderBy());
        orgWrkgrpCommonDTO.setDirection(orgWrkgrpListForm.getDirection());
    	
        //리스트를 조회한다.
        List resultList = orgWrkgrpListService.findWkCtrList(orgWrkgrpCommonDTO,getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(orgWrkgrpListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = orgWrkgrpListService.findTotalCount(orgWrkgrpCommonDTO,getUser(request));

        if(excelExport) super.makeGridExport(resultList, request, response,orgWrkgrpListForm.getListId(),orgWrkgrpListForm.getCurrentPageId(), orgWrkgrpListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
    
    /**
     * delete
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param orgWrkgrpListForm
     * @param request
     */
    private void deleteList(HttpServletRequest request, OrgWrkgrpListForm orgWrkgrpListForm) throws Exception
    {
    	OrgWrkgrpListService orgWrkgrpListService = (OrgWrkgrpListService) getBean("orgWrkgrpListService");        

        String[] deleteRows = orgWrkgrpListForm.getDeleteRows();    // sheet 내역
        
        orgWrkgrpListService.deleteList((getUser(request).getCompNo()), deleteRows);
        
        setAjaxStatus(request);
    }
}
