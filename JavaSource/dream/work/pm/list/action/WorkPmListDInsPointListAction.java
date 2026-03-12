package dream.work.pm.list.action;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.fins.org.json.JSONObject;

import common.bean.User;
import common.struts.AuthAction;
import common.util.CommonUtil;
import dream.pers.priv.pgm.action.PersPrivUsrFieldListAction;
import dream.pers.priv.pgm.service.PersPrivUsrFieldListService;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;
import dream.work.pm.list.form.WorkPmListDInsPointListForm;
import dream.work.pm.list.service.WorkPmListDInsPointListService;

/**
 * WorkPmListDInsPoint Page - List Action
 * 
 * @author youngjoo38
 * @version $Id: WorkPmListDInsPointListAction.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * @struts:action path="/workPmListDInsPointList" name="workPmListDInsPointListForm"
 *                input="/dream/work/pm/list/ins/workPmListDInsPointList.jsp" scope="request"
 *                validate="false"
 */
public class WorkPmListDInsPointListAction extends AuthAction
{
    
  //일반 페이지 적용시 AuthAction 으로 변경해야합니다.
    /** 조회 */
    public static final int LIST_FIND       = 1001;
    /** 삭제 */
    public static final int LIST_DELETE     = 1002;
    /** 입력 */
    public static final int LIST_INPUT     	= 1003;    
    /** 순서변경 */
    public static final int EDIT_ROW        = 1004;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        WorkPmListDInsPointListForm workPmListDInsPointListForm = (WorkPmListDInsPointListForm) form;
        
        switch (workPmListDInsPointListForm.getStrutsAction())
        {
            case WorkPmListDInsPointListAction.BASE_SET_HEADER:
                setHeader(request, response, workPmListDInsPointListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case WorkPmListDInsPointListAction.LIST_FIND:
                findList(request, response, workPmListDInsPointListForm,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;    
            case WorkPmListDInsPointListAction.LIST_DELETE:
                deleteList(request, workPmListDInsPointListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;       
            case WorkPmListDInsPointListAction.BASE_GRID_EXPORT:
                findList(request, response, workPmListDInsPointListForm,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case WorkPmListDInsPointListAction.LIST_INPUT:
            	inputList(request,workPmListDInsPointListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            //순서변경
            case WorkPmListDInsPointListAction.EDIT_ROW:
                editListRow(request, response, workPmListDInsPointListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            default:
            	returnActionForward = mapping.getInputForward();
                break;
        }
        return returnActionForward;    
}
    


    private void setHeader(HttpServletRequest request, HttpServletResponse response, WorkPmListDInsPointListForm workPmListDInsPointListForm) throws IOException
    {
        super.setHeader(request, response, workPmListDInsPointListForm.getListId(), workPmListDInsPointListForm.getCurrentPageId()); 
    }
   
    /**
     * FIND LIST
     * @author  youngjoo38
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param response
     * @param workPmListDInsPointListForm
     */
    
    private void findList(HttpServletRequest request, HttpServletResponse response, WorkPmListDInsPointListForm workPmListDInsPointListForm, boolean excelExport) throws Exception
    {
        WorkPmListDInsPointListService workPmListDInsPointListService = (WorkPmListDInsPointListService) getBean("workPmListDInsPointListService");
        MaPmMstrCommonDTO maPmMstrCommonDTO = workPmListDInsPointListForm.getMaPmMstrCommonDTO();
      
        //Paging
        maPmMstrCommonDTO.setIsLoadMaxCount("Y".equals(workPmListDInsPointListForm.getIsLoadMaxCount())?true:false);
        maPmMstrCommonDTO.setFirstRow(workPmListDInsPointListForm.getFirstRow());
        maPmMstrCommonDTO.setOrderBy(workPmListDInsPointListForm.getOrderBy());
        maPmMstrCommonDTO.setDirection(workPmListDInsPointListForm.getDirection());
        
        User user = getUser(request);
        List resultList = workPmListDInsPointListService.findList(maPmMstrCommonDTO, user);
        
        //Paging
        String totalCount = "";
        
        if(Integer.parseInt(workPmListDInsPointListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = workPmListDInsPointListService.findTotalCount(maPmMstrCommonDTO,user);
        
        if(excelExport) super.makeGridExport(resultList, request, response,workPmListDInsPointListForm.getListId(),workPmListDInsPointListForm.getCurrentPageId(), workPmListDInsPointListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
    
    /**
     * DELETE LIST
     * @author  youngjoo38
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param workPmListDInsPointListForm
     */
    private void deleteList(HttpServletRequest request, WorkPmListDInsPointListForm workPmListDInsPointListForm) throws Exception
    {
        WorkPmListDInsPointListService workPmListDInsPointListService = (WorkPmListDInsPointListService) getBean("workPmListDInsPointListService");
        String[] deleteRows = workPmListDInsPointListForm.getDeleteRows();
        
        User user = getUser(request);
        workPmListDInsPointListService.deleteList(deleteRows, user);
        setAjaxStatus(request);
    }
    
    /**
     * input
     * @author  kim2107
     * @version $Id: $
     * @since   1.0
     * 
     * @param request
     * @param workPmListDInsPointListForm
     * @throws Exception
     */
    private void inputList(HttpServletRequest request, WorkPmListDInsPointListForm workPmListDInsPointListForm) throws Exception
    {
    	WorkPmListDInsPointListService workPmListDInsPointListService = (WorkPmListDInsPointListService) getBean("workPmListDInsPointListService");
    	
        MaPmMstrCommonDTO maPmMstrCommonDTO = workPmListDInsPointListForm.getMaPmMstrCommonDTO();
        maPmMstrCommonDTO.setCompNo(getUser(request).getCompNo());
        
        workPmListDInsPointListService.inputFinfoList(maPmMstrCommonDTO);
        
    	setAjaxStatus(request);
    }
    //순서변경
    private void editListRow(HttpServletRequest request,HttpServletResponse response,WorkPmListDInsPointListForm workPmListDInsPointListForm) throws Exception
    {
        WorkPmListDInsPointListService workPmListDInsPointListService = (WorkPmListDInsPointListService) getBean("workPmListDInsPointListService");
        List<Map> gridList = CommonUtil.setGridMap(request);

        workPmListDInsPointListService.editListRow(gridList, getUser(request));
        
        JSONObject jsonObj = new JSONObject();
        jsonObj.put("status", "ok");
        response.getWriter().print(jsonObj.toString());
    }
}