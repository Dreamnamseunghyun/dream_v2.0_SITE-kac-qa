package enhance.kac.work.rpt.rinseditrptsubcheck.action;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.bean.User;
import common.struts.AuthAction;
import common.util.CommonUtil;
import enhance.kac.rpt.rins.edit.kacrptrinsedit.dto.RptRinsEditDTO;
import enhance.kac.rpt.rins.edit.kacrptrinsedit.form.KacRptRinsEditListForm;
import enhance.kac.rpt.rins.edit.kacrptrinsedit.service.KacRptRinsEditListService;
import enhance.kac.work.rpt.rinseditrptsubcheck.dto.KacRptRinsEditRptSubCheckDTO;
import enhance.kac.work.rpt.rinseditrptsubcheck.form.KacRptRinsEditRptSubCheckForm;
import enhance.kac.work.rpt.rinseditrptsubcheck.service.KacRptRinsEditRptSubCheckService;

/**
 * 점검결과수정결재
 * @author  kane9529
 * @version $Id$
 * @since   1.0
 * @struts:action path="/kacRptRinsEditRptSubCheckList" name="kacRptRinsEditRptSubCheckForm"
 *                input="/enhance/kac/work/rpt/rinseditrptsubcheck/kacRptRinsEditRptSubCheckList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/kacRptRinsEditRptSubCheckDetail" name="kacRptRinsEditRptSubCheckForm"
 *                input="/enhance/kac/work/rpt/rinseditrptsubcheck/kacRptRinsEditRptSubCheckDetail.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="kacRptRinsEditRptSubCheckList" path="/enhance/kac/work/rpt/rinseditrptsubcheck/kacRptRinsEditRptSubCheckList.jsp"
 *                        redirect="false"
 * @struts.action-forward name="kacRptRinsEditRptSubCheckDetail" path="/enhance/kac/work/rpt/rinseditrptsubcheck/kacRptRinsEditRptSubCheckDetail.jsp"
 *                        redirect="false"
 */
public class KacRptRinsEditRptSubCheckAction extends AuthAction
{
    /** 목록 조회 */
    public static final int LIST_FIND 		    = 1001;
    /** 삭제 */
    public static final int LIST_DELETE         = 7001;
    /** 상세조회 */
    public static final int DETAIL_INIT         = 8001;
    /** 중복체크 */
    public static final int VALID_CHECK		    = 1002;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        KacRptRinsEditRptSubCheckForm kacRptRinsEditRptSubCheckForm = (KacRptRinsEditRptSubCheckForm) form;
        
        switch (kacRptRinsEditRptSubCheckForm.getStrutsAction())
        {
            case KacRptRinsEditRptSubCheckAction.BASE_SET_HEADER:
                setHeader(request, response, kacRptRinsEditRptSubCheckForm);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacRptRinsEditRptSubCheckAction.LIST_FIND:
            	findList(request, kacRptRinsEditRptSubCheckForm, response, false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case KacRptRinsEditRptSubCheckAction.BASE_GRID_EXPORT:
            	findList(request, kacRptRinsEditRptSubCheckForm, response, true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            case KacRptRinsEditRptSubCheckAction.DETAIL_INIT:
                findDetail(request, response, kacRptRinsEditRptSubCheckForm);
                returnActionForward = mapping.getInputForward();
                break;
            case KacRptRinsEditRptSubCheckAction.VALID_CHECK:
                validCheck(request, response, kacRptRinsEditRptSubCheckForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }

    private void setHeader(HttpServletRequest request, HttpServletResponse response, KacRptRinsEditRptSubCheckForm kacRptRinsEditRptSubCheckForm) throws IOException
    {
        super.setHeader(request, response, kacRptRinsEditRptSubCheckForm.getListId(),kacRptRinsEditRptSubCheckForm.getCurrentPageId()); 
    }
    
    private void findList(HttpServletRequest request, KacRptRinsEditRptSubCheckForm kacRptRinsEditRptSubCheckForm, HttpServletResponse response, boolean excelExport) throws Exception
    {
    	KacRptRinsEditRptSubCheckService kacRptRinsEditRptSubCheckService = (KacRptRinsEditRptSubCheckService) getBean("kacRptRinsEditRptSubCheckService");        

    	KacRptRinsEditRptSubCheckDTO kacRptRinsEditRpDTO = kacRptRinsEditRptSubCheckForm.getKacRptRinsEditRptSubCheckDTO();
    	
    	//Paging
        kacRptRinsEditRpDTO.setIsLoadMaxCount("Y".equals(kacRptRinsEditRptSubCheckForm.getIsLoadMaxCount())?true:false);
        kacRptRinsEditRpDTO.setFirstRow(kacRptRinsEditRptSubCheckForm.getFirstRow());
        kacRptRinsEditRpDTO.setOrderBy(kacRptRinsEditRptSubCheckForm.getOrderBy());
        kacRptRinsEditRpDTO.setDirection(kacRptRinsEditRptSubCheckForm.getDirection());
        
        User user = getUser(request);
        
        //리스트를 조회한다.
        List resultList = kacRptRinsEditRptSubCheckService.findList(kacRptRinsEditRpDTO, user);

        String totalCount = "";
        
        if(Integer.parseInt(kacRptRinsEditRptSubCheckForm.getIsTotalCount()) == 0 && !excelExport) totalCount = kacRptRinsEditRptSubCheckService.findTotalCount(kacRptRinsEditRpDTO,user);
        
        if(excelExport) super.makeGridExport(resultList, request, response,kacRptRinsEditRptSubCheckForm.getListId(),kacRptRinsEditRptSubCheckForm.getCurrentPageId(), kacRptRinsEditRptSubCheckForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
	}

    private void findDetail(HttpServletRequest request, HttpServletResponse response, KacRptRinsEditRptSubCheckForm kacRptRinsEditRptSubCheckForm)throws Exception 
    {   
        // Service 객체 생성
        KacRptRinsEditRptSubCheckService kacRptRinsEditRptSubCheckService = (KacRptRinsEditRptSubCheckService)getBean("kacRptRinsEditRptSubCheckService", request);

        // 조회된 상세 부분
        KacRptRinsEditRptSubCheckDTO kacRptRinsEditRpDTO = (KacRptRinsEditRptSubCheckDTO) CommonUtil.makeDetailFromList(kacRptRinsEditRptSubCheckService.findList(kacRptRinsEditRptSubCheckForm.getKacRptRinsEditRptSubCheckDTO(), getUser(request)), kacRptRinsEditRptSubCheckForm.getKacRptRinsEditRptSubCheckDTO());

        // 조회된 상세  셋팅한다.
        kacRptRinsEditRptSubCheckForm.setKacRptRinsEditRptSubCheckDTO(kacRptRinsEditRpDTO);
    }
    
    private void validCheck(HttpServletRequest request, HttpServletResponse response, KacRptRinsEditRptSubCheckForm kacRptRinsEditRptSubCheckForm) throws Exception
    {
        KacRptRinsEditRptSubCheckService kacRptRinsEditRptSubCheckService = (KacRptRinsEditRptSubCheckService) getBean("kacRptRinsEditRptSubCheckService", request);
        
        KacRptRinsEditRptSubCheckDTO kacRptRinsEditRpDTO = kacRptRinsEditRptSubCheckForm.getKacRptRinsEditRptSubCheckDTO();
        
        String isValid = kacRptRinsEditRptSubCheckService.validCheck(kacRptRinsEditRpDTO, getUser(request));
        
        setAjaxDesc(request, isValid);
    }
}
