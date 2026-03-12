package dream.org.emp.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.org.emp.dto.MaEmpCommonDTO;
import dream.org.emp.dto.OrgEmpWrkspcListDTO;
import dream.org.emp.form.OrgEmpWrkspcListForm;
import dream.org.emp.service.OrgEmpWrkspcListService;

/**
 * 사원별전문분야   목록
 * @author  hyosung
 * @version $Id: OrgEmpWrkspcListAction.java,v 1.0 2015/12/04 09:09:30 hyosung Exp $
 * @since   1.0
 * @struts:action path="/orgEmpWrkspcList" name="orgEmpWrkspcListForm"
 *                input="/dream/org/emp/orgEmpWrkspcList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="orgEmpWrkspcList" path="/dream/org/emp/orgEmpWrkspcList.jsp"
 *                        redirect="false"
 */
public class OrgEmpWrkspcListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int WRKSPC_LIST_FIND 			= 1001;
    /** 삭제 */
    public static final int WRKSPC_LIST_DELETE 		= 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        OrgEmpWrkspcListForm orgEmpWrkspcListForm = (OrgEmpWrkspcListForm) form;
        
        switch (orgEmpWrkspcListForm.getStrutsAction())
        {
            case OrgEmpWrkspcListAction.BASE_SET_HEADER:
                super.setHeader(request, response, orgEmpWrkspcListForm.getListId(), orgEmpWrkspcListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case OrgEmpWrkspcListAction.WRKSPC_LIST_FIND:
                findList(request, response, orgEmpWrkspcListForm,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case OrgEmpWrkspcListAction.WRKSPC_LIST_DELETE:
            	deleteList(request,orgEmpWrkspcListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case OrgEmpWrkspcListAction.BASE_GRID_EXPORT:
            	findList(request,response, orgEmpWrkspcListForm,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.findForward("orgEmpWrkspcList");
                break;
        }

        return returnActionForward;
    }
    
    /**
     * grid find
     * @author  kim2107
     * @version $Id: OrgEmpWrkspcListAction.java,v 1.0 2015/12/02 09:10:21 hyosung Exp $
     * @since   1.0
     * 
     * @param request
     * @param orgEmpWrkspcListForm
     * @throws Exception
     */
    private void findList(HttpServletRequest request, HttpServletResponse response, OrgEmpWrkspcListForm orgEmpWrkspcListForm,boolean excelExport) throws Exception
    {
        OrgEmpWrkspcListService orgEmpWrkspcListService = (OrgEmpWrkspcListService) getBean("orgEmpWrkspcListService");
        OrgEmpWrkspcListDTO orgEmpWrkspcListDTO  = orgEmpWrkspcListForm.getOrgEmpWrkspcListDTO();
        MaEmpCommonDTO maEmpCommonDTO = orgEmpWrkspcListForm.getMaEmpCommonDTO();
        maEmpCommonDTO.setCompNo(getUser(request).getCompNo());
        
        
        maEmpCommonDTO.setIsLoadMaxCount("Y".equals(orgEmpWrkspcListForm.getIsLoadMaxCount())?true:false);
        maEmpCommonDTO.setFirstRow(orgEmpWrkspcListForm.getFirstRow());
        maEmpCommonDTO.setOrderBy(orgEmpWrkspcListForm.getOrderBy());
        maEmpCommonDTO.setDirection(orgEmpWrkspcListForm.getDirection());
        
        List resultList = orgEmpWrkspcListService.findList(maEmpCommonDTO, orgEmpWrkspcListDTO,getUser(request));
        
        String totalCount = "";
        if(Integer.parseInt(orgEmpWrkspcListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = orgEmpWrkspcListService.findTotalCount(maEmpCommonDTO,  orgEmpWrkspcListDTO,getUser(request));

        if(excelExport) super.makeGridExport(resultList, request, response,orgEmpWrkspcListForm.getListId(),orgEmpWrkspcListForm.getCurrentPageId(), orgEmpWrkspcListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
    /**
     * delete
     * @author  kim2107
     * @version $Id: OrgEmpWrkspcListAction.java,v 1.0 2015/12/02 09:10:21 hyosung Exp $
     * @since   1.0
     * 
     * @param request
     * @param orgEmpWrkspcListForm
     * @throws Exception
     */
    private void deleteList(HttpServletRequest request, OrgEmpWrkspcListForm orgEmpWrkspcListForm) throws Exception
    {
    	OrgEmpWrkspcListService orgEmpWrkspcListService = (OrgEmpWrkspcListService) getBean("orgEmpWrkspcListService");
        
    	orgEmpWrkspcListService.deleteList(orgEmpWrkspcListForm.getDeleteRows(), orgEmpWrkspcListForm.getDeleteRowsExt());
    	
    	setAjaxStatus(request);
    }
}