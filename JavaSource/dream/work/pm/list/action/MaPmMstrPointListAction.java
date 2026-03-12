package dream.work.pm.list.action;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.fins.org.json.JSONObject;

import common.struts.AuthAction;
import common.util.CommonUtil;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;
import dream.work.pm.list.form.MaPmMstrPointListForm;
import dream.work.pm.list.service.MaPmMstrPointListService;

/**
 * 작업결과-검사항목 목록
 * @author  kim21017
 * @version $Id: MaPmMstrPointListAction.java,v 1.0 2015/12/04 09:09:30 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maPmMstrPointList" name="maPmMstrPointListForm"
 *                input="/dream/work/pm/list/maPmMstrPointList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/workPmListPtrlRtPointList" name="maPmMstrPointListForm"
 *                input="/dream/work/pm/list/workPmListPtrlRtPointList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/workPmListFInfoPointList" name="maPmMstrPointListForm"
 *                input="/dream/work/pm/list/workPmListFInfoPointList.jsp" scope="request"
 *                validate="false"
 */
public class MaPmMstrPointListAction extends AuthAction
{
    /** 목록에서 선택후 TAB이동 조회를 하는경우 */
    public static final int PM_MSTR_POINT_LIST_FIND 			= 1001;
    /** 삭제 */
    public static final int PM_MSTR_POINT_LIST_DELETE 			= 1002;
    /** 기술성능기록부 항목 입력 */
    public static final int PM_MSTR_LIST_INPUT 					= 1003;
    /** 입력 */
    public static final int PM_MSTR_POINT_LIST_UPDATECHECK      = 1004;
    /** 표준 Point 입력 */
    public static final int PM_STWRK_MSTR_LIST_INPUT			= 1005;
    /** 순서변경 */
    public static final int EDIT_ROW                            = 1006;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ActionForward returnActionForward = null;
        MaPmMstrPointListForm maPmMstrPointListForm = (MaPmMstrPointListForm) form;
        
        switch (maPmMstrPointListForm.getStrutsAction())
        {
        
            case MaPmMstrPointListAction.PM_MSTR_POINT_LIST_FIND:
                findPointList(request,response, maPmMstrPointListForm, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaPmMstrPointListAction.BASE_SET_HEADER:
            	super.setHeader(request, response, maPmMstrPointListForm.getListId(), maPmMstrPointListForm.getCurrentPageId());
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaPmMstrPointListAction.PM_MSTR_POINT_LIST_DELETE:
            	deletePointList(request,maPmMstrPointListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaPmMstrPointListAction.PM_MSTR_POINT_LIST_UPDATECHECK:
                updatePointList(request,maPmMstrPointListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case MaPmMstrPointListAction.PM_MSTR_LIST_INPUT:
            	inputList(request,maPmMstrPointListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            case MaPmMstrPointListAction.PM_STWRK_MSTR_LIST_INPUT:
            	inputStwrkList(request,maPmMstrPointListForm);
            	returnActionForward = mapping.findForward("ajaxXmlVal");
            	break;
            //순서변경
            case MaPmMstrPointListAction.EDIT_ROW:
                editListRow(request, response, maPmMstrPointListForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaPmMstrListAction.BASE_GRID_EXPORT:
                findPointList(request,response, maPmMstrPointListForm,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    

    private void inputStwrkList(HttpServletRequest request, MaPmMstrPointListForm maPmMstrPointListForm) 
    {
    	MaPmMstrPointListService maPmMstrPointListService = (MaPmMstrPointListService) getBean("maPmMstrPointListService");
    	
        MaPmMstrCommonDTO maPmMstrCommonDTO = maPmMstrPointListForm.getMaPmMstrCommonDTO();
        maPmMstrCommonDTO.setCompNo(getUser(request).getCompNo());
        
        maPmMstrPointListService.inputList(maPmMstrCommonDTO);
        
    	setAjaxStatus(request);
	}

	/**
     * grid find
     * @author  jung7126
     * @version $Id: MaPmMstrPointListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maPmMstrPointListForm
     * @throws Exception
     */
    private void findPointList(HttpServletRequest request,HttpServletResponse response, MaPmMstrPointListForm maPmMstrPointListForm, boolean excelExport) throws Exception
    {
        MaPmMstrPointListService maPmMstrPointListService = (MaPmMstrPointListService) getBean("maPmMstrPointListService");
        MaPmMstrCommonDTO maPmMstrCommonDTO = maPmMstrPointListForm.getMaPmMstrCommonDTO();

        //Paging
        maPmMstrCommonDTO.setIsLoadMaxCount("Y".equals(maPmMstrPointListForm.getIsLoadMaxCount())?true:false);
        maPmMstrCommonDTO.setFirstRow(maPmMstrPointListForm.getFirstRow());
        maPmMstrCommonDTO.setOrderBy(maPmMstrPointListForm.getOrderBy());
        maPmMstrCommonDTO.setDirection(maPmMstrPointListForm.getDirection());
        
        List resultList = maPmMstrPointListService.findPointList(maPmMstrCommonDTO, getUser(request));

        //Paging
        String totalCount = "";

        if(Integer.parseInt(maPmMstrPointListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = maPmMstrPointListService.findTotalCount(maPmMstrCommonDTO,getUser(request));

        if(excelExport) super.makeGridExport(resultList, request, response,maPmMstrPointListForm.getListId(),maPmMstrPointListForm.getCurrentPageId(), maPmMstrPointListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
    /**
     * delete
     * @author  jung7126
     * @version $Id: MaPmMstrPointListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maPmMstrPointListForm
     * @throws Exception
     */
    private void deletePointList(HttpServletRequest request, MaPmMstrPointListForm maPmMstrPointListForm) throws Exception
    {
    	MaPmMstrPointListService maPmMstrPointListService = (MaPmMstrPointListService) getBean("maPmMstrPointListService");
        
    	String[] deleteRows = maPmMstrPointListForm.getDeleteRows();
    
    	maPmMstrPointListService.deletePointList(deleteRows, getUser(request).getCompNo());
    	
    	setAjaxStatus(request);
    }
    
    /**
     * delete
     * @author  jung7126
     * @version $Id: MaPmMstrPointListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maPmMstrPointListForm
     * @throws Exception
     */
    private void updatePointList(HttpServletRequest request, MaPmMstrPointListForm maPmMstrPointListForm) throws Exception
    {
        MaPmMstrPointListService maPmMstrPointListService = (MaPmMstrPointListService) getBean("maPmMstrPointListService");
        
        MaPmMstrCommonDTO maPmMstrCommonDTO = maPmMstrPointListForm.getMaPmMstrCommonDTO();
    
        maPmMstrPointListService.updatePointList(maPmMstrCommonDTO, getUser(request).getCompNo());
        
        setAjaxStatus(request);
    }
    /**
     * 기술성능기록부 항목을 일반 Mstrr
     * @author  kim2107
     * @version $Id: RcmSysEqListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param rcmSysEqListForm
     * @throws Exception
     */
    private void inputList(HttpServletRequest request, MaPmMstrPointListForm maPmMstrPointListForm) throws Exception
    {
    	MaPmMstrPointListService maPmMstrPointListService = (MaPmMstrPointListService) getBean("maPmMstrPointListService");
    	
        MaPmMstrCommonDTO maPmMstrCommonDTO = maPmMstrPointListForm.getMaPmMstrCommonDTO();
        maPmMstrCommonDTO.setCompNo(getUser(request).getCompNo());
        
        maPmMstrPointListService.inputFinfoList(maPmMstrCommonDTO);
        
    	setAjaxStatus(request);
    }
    
    private void editListRow(HttpServletRequest request,HttpServletResponse response,MaPmMstrPointListForm maPmMstrPointListForm) throws Exception
    {
        MaPmMstrPointListService maPmMstrPointListService = (MaPmMstrPointListService) getBean("maPmMstrPointListService");
        List<Map> gridList = CommonUtil.setGridMap(request);
        
        
        String pmId = maPmMstrPointListForm.getMaPmMstrCommonDTO().getPmId();

        maPmMstrPointListService.editListRow(gridList, pmId, getUser(request));
        
        JSONObject jsonObj = new JSONObject();
        jsonObj.put("status", "ok");
        response.getWriter().print(jsonObj.toString());
        
    }
}