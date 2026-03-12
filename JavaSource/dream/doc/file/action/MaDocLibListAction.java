package dream.doc.file.action;


import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import common.struts.AuthAction;
import dream.doc.file.dto.MaDocLibCommonDTO;
import dream.doc.file.form.MaDocLibListForm;
import dream.doc.file.service.MaDocLibListService;

/**
 * 첨부문서 - 목록 action
 * @author  jung7126
 * @version $Id: MaDocLibListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
 * @since   1.0
 * @struts:action path="/maEqDocLibList" name="maDocLibListForm"
 *                input="/dream/asset/list/maEqDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maDocLibList" name="maDocLibListForm"
 *                input="/dream/doc/file/maDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoDocLibList" name="maDocLibListForm"
 *                input="/dream/work/list/maWoDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultPmInsDocLibList" name="maDocLibListForm"
 *                input="/dream/work/list/pmi/maWoResultPmInsDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultPmRprDocLibList" name="maDocLibListForm"
 *                input="/dream/work/list/pmw/maWoResultPmRprDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultPmRplDocLibList" name="maDocLibListForm"
 *                input="/dream/work/list/pmw/maWoResultPmRplDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultPmClnDocLibList" name="maDocLibListForm"
 *                input="/dream/work/list/pmw/maWoResultPmClnDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultPmOilDocLibList" name="maDocLibListForm"
 *                input="/dream/work/list/pmw/maWoResultPmOilDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultBmRprDocLibList" name="maDocLibListForm"
 *                input="/dream/work/list/bm/maWoResultBmRprDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultBmRplDocLibList" name="maDocLibListForm"
 *                input="/dream/work/list/bm/maWoResultBmRplDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultBmOilDocLibList" name="maDocLibListForm"
 *                input="/dream/work/list/bm/maWoResultBmOilDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultCmRprDocLibList" name="maDocLibListForm"
 *                input="/dream/work/list/cm/maWoResultCmRprDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultCmRplDocLibList" name="maDocLibListForm"
 *                input="/dream/work/list/cm/maWoResultCmRplDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultTrEleDocLibList" name="maDocLibListForm"
 *                input="/dream/work/list/maWoResultTrEleDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultPmGmDocLibList" name="maDocLibListForm"
 *                input="/dream/work/list/pmw/maWoResultPmGmDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultPmCalDocLibList" name="maDocLibListForm"
 *                input="/dream/work/list/pmc/maWoResultPmCalDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoMonthDocLibList" name="maDocLibListForm"
 *                input="/dream/work/cal/womonth/maWoMonthDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maPtDocLibList" name="maDocLibListForm"
 *                input="/dream/part/list/maPtDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maQnaDocLibList" name="maDocLibListForm"
 *                input="/dream/req/qna/maQnaDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maQnaAnsDocLibList" name="maDocLibListForm"
 *                input="/dream/req/qna/maQnaAnsDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoReqDocLibList" name="maDocLibListForm"
 *                input="/dream/req/work/maWoReqDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/reqWorkDocLibList" name="maDocLibListForm"
 *                input="/dream/req/work/reqWorkDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/reqWorkResDocLibList" name="maDocLibListForm"
 *                input="/dream/req/work/reqWorkResDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoReqResDocLibList" name="maDocLibListForm"
 *                input="/dream/req/work/maWoReqResDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoDayRptDocLibList" name="maDocLibListForm"
 *                input="/dream/note/dayrpt/maWoDayRptDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maEqMoldDocLibList" name="maDocLibListForm"
 *                input="/dream/asset/list/maEqMoldDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maEqToolDocLibList" name="maDocLibListForm"
 *                input="/dream/asset/list/maEqToolDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maEqBuildingDocLibList" name="maDocLibListForm"
 *                input="/dream/asset/list/maEqBuildingDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maEqVehicleDocLibList" name="maDocLibListForm"
 *                input="/dream/asset/list/maEqVehicleDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maEqUtilityDocLibList" name="maDocLibListForm"
 *                input="/dream/asset/list/maEqUtilityDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maEqPartDocLibList" name="maDocLibListForm"
 *                input="/dream/asset/list/maEqPartDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maPtRepDocLibList" name="maDocLibListForm"
 *                input="/dream/part/rep/maPtRepDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maDocCntrCdDocLibList" name="maDocLibListForm"
 *                input="/dream/doc/data/maDocCntrCdDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maQnaDocLibList" name="maDocLibListForm"
 *                input="/dream/req/qna/maQnaDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maQnaAnsDocLibList" name="maDocLibListForm"
 *                input="/dream/req/qna/maQnaAnsDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maPtBuyReqHdrDocLibList" name="maDocLibListForm"
 *                input="/dream/part/pur/buy/maPtBuyReqHdrDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maPtPurReqDocLibList" name="maDocLibListForm"
 *                input="/dream/part/pur/req/maPtPurReqDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maPttMstrDocLibList" name="maDocLibListForm"
 *                input="/dream/tool/list/maPttMstrDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/partAdjStkTakeDocLibList" name="maDocLibListForm"
 *                input="/dream/part/adj/stktake/partAdjStkTakeDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/rcmFfailDocLibList" name="maDocLibListForm"
 *                input="/dream/rcm/ffail/rcmFfailDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/rcmFmeaDocLibList" name="maDocLibListForm"
 *                input="/dream/rcm/fmea/rcmFmeaDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/rcmPmtaskDocLibList" name="maDocLibListForm"
 *                input="/dream/rcm/pmtask/rcmPmtaskDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/rcmSysDocLibList" name="maDocLibListForm"
 *                input="/dream/rcm/system/rcmSysDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/assBaseDocLibList" name="maDocLibListForm"
 *                input="/dream/ass/base/assBaseDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/invtDocLibList" name="maDocLibListForm"
 *                input="/dream/invt/list/invtDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/invtPrcTpItemDocLibList" name="maDocLibListForm"
 *                input="/dream/invt/prc/invtPrcTpItemDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/invtPrcDocLibList" name="maDocLibListForm"
 *                input="/dream/invt/list/invtPrcDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultGnlCaDocLibList" name="maDocLibListForm"
 *                input="/dream/work/list/pmc/maWoResultGnlCaDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/workPmiDocLibList" name="maDocLibListForm"
 *                input="/dream/work/pmi/list/workPmiDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/workListDocLibList" name="maDocLibListForm"
 *                input="/dream/work/list/workListDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultSclCaDocLibList" name="maDocLibListForm"
 *                input="/dream/work/list/pmc/maWoResultSclCaDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maWoResultPrsCaDocLibList" name="maDocLibListForm"
 *                input="/dream/work/list/pmc/maWoResultPrsCaDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/eduEmpDocLibList" name="maDocLibListForm"
 *                input="/dream/edu/list/eduEmpDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/certEmpDocLibList" name="maDocLibListForm"
 *                input="/dream/cert/list/certEmpDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/orgEmpTrainDocLibList" name="maDocLibListForm"
 *                input="/dream/org/emp/orgEmpTrainDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/orgEmpCertDocLibList" name="maDocLibListForm"
 *                input="/dream/org/emp/orgEmpCertDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/kacBdDocList" name="maDocLibListForm"
 *                input="/enhance/kac/bd/mng/kacBdDocList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maStdDocLibList" name="maDocLibListForm"
 *                input="/dream/work/pm/std/maStdDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maFinsDocLibList" name="maDocLibListForm"
 *                input="/enhance/kac/fins/maFinsDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maEqFreqDocList" name="maDocLibListForm"
 *                input="/enhance/kac/asset/list/maEqFreqDocList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maEqBlockDocList" name="maDocLibListForm"
 *                input="/enhance/kac/asset/list/maEqBlockDocList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/kacBdSafetyDocList" name="maDocLibListForm"
 *                input="/enhance/kac/bd/safety/kacBdSafetyDocList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maMnginsDocLibList" name="maDocLibListForm"
 *                input="/enhance/kac/mngins/maMnginsDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/eduCourseManualDocList" name="maDocLibListForm"
 *                input="/enhance/kac/edu/course/eduCourseManualDocList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/eduYearPlanDocList" name="maDocLibListForm"
 *                input="/enhance/kac/edu/yearplan/eduYearPlanDocList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/eduHistDocLibList" name="maDocLibListForm"
 *                input="/enhance/kac/edu/hist/eduHistDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/eduTrplanBasicDocList" name="maDocLibListForm"
 *                input="/enhance/kac/edu/trplan/basic/eduTrplanBasicDocList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/eduTrplanRoutineDocList" name="maDocLibListForm"
 *                input="/enhance/kac/edu/trplan/routine/eduTrplanRoutineDocList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/eduTrevalJobDocList" name="maDocLibListForm"
 *                input="/enhance/kac/edu/treval/job/eduTrevalJobDocList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/eduTrplanJobDocLibList" name="maDocLibListForm"
 *                input="/enhance/kac/edu/trplan/job/eduTrplanJobDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/eduMngCertDocLibList" name="maDocLibListForm"
 *                input="/enhance/kac/edu/mng/cert/eduMngCertDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/eduMngCertIssueDocLibList" name="maDocLibListForm"
 *                input="/enhance/kac/edu/mng/cert/eduMngCertIssueDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/eduMngCertStopDocLibList" name="maDocLibListForm"
 *                input="/enhance/kac/edu/mng/cert/eduMngCertStopDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/eduMngCertCancelDocLibList" name="maDocLibListForm"
 *                input="/enhance/kac/edu/mng/cert/eduMngCertCancelDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/workMngDocLibList" name="maDocLibListForm"
 *                input="/dream/work/mng/workMngDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/workMngFieldDocLibList" name="maDocLibListForm"
 *                input="/dream/work/mng/workMngFieldDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/workMngErDocLibList" name="maDocLibListForm"
 *                input="/dream/work/mng/workMngErDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/workMngBestDocLibList" name="maDocLibListForm"
 *                input="/dream/work/mng/workMngBestDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/workMngFieldMngDocLibList" name="maDocLibListForm"
 *                input="/dream/work/mng/field/workMngFieldMngDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/radioIntrDocLibList" name="maDocLibListForm"
 *                input="/dream/radio/intr/radioIntrDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maStdWorkDocLibList" name="maDocLibListForm"
 *                input="/dream/work/pm/std/maStdWorkDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maStWrkInsPrcDocLibList" name="maDocLibListForm"
 *                input="/dream/work/pm/std/maStWrkInsPrcDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/maEqItDocLibList" name="maDocLibListForm"
 *                input="/dream/asset/list/maEqItDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/reqQnaMFinsDocLibList" name="maDocLibListForm"
 *                input="/dream/req/qna/reqQnaMFinsDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/reqQnaWFinsDocLibList" name="maDocLibListForm"
 *                input="/dream/req/qna/reqQnaWFinsDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/reqQnaYFinsDocLibList" name="maDocLibListForm"
 *                input="/dream/req/qna/reqQnaYFinsDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/reqQnaMromanDocLibList" name="maDocLibListForm"
 *                input="/dream/req/qna/reqQnaMromanDocLibList.jsp" scope="request"
 *                validate="false"
 * @struts.action-forward name="maDocLibList" path="/dream/doc/file/maDocLibList.jsp"
 *                        redirect="false"
 */
public class MaDocLibListAction extends AuthAction
{
    /** 조회 */
    public static final int DOCLIB_LIST_FIND 		= 1001;
    /** 삭제 */
    public static final int DOCLIB_LIST_DELETE 	    = 1002;
    /** 기존 File(DOC) Link */
    public static final int DOCLIB_LIST_LINK 	    = 1003;
    
    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        ActionForward returnActionForward = null;
        MaDocLibListForm maDocLibListForm = (MaDocLibListForm) form;
        
        switch (maDocLibListForm.getStrutsAction())
        {
            case MaDocLibListAction.DOCLIB_LIST_FIND:
                findMenuList(request, maDocLibListForm,response,false);
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaDocLibListAction.BASE_SET_HEADER:
                super.setHeader(request, response, maDocLibListForm.getListId(),maDocLibListForm.getCurrentPageId()); 
                returnActionForward = mapping.findForward("jsonPage");
                break;
            case MaDocLibListAction.DOCLIB_LIST_DELETE:
            	deleteMenu(request, maDocLibListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case MaDocLibListAction.DOCLIB_LIST_LINK:
            	linkDoc(request, maDocLibListForm);
                returnActionForward = mapping.findForward("ajaxXmlVal");
                break;
            case MaDocLibListAction.BASE_GRID_EXPORT:
            	findMenuList(request, maDocLibListForm,response,true);
                returnActionForward = new ActionForward("/gridExport");
                break;
            default:
                returnActionForward = mapping.getInputForward();
                break;
        }

        return returnActionForward;
    }
    
    private void linkDoc(HttpServletRequest request, MaDocLibListForm maDocLibListForm) 
    {
    	MaDocLibListService maDocLibListService = (MaDocLibListService) getBean("maDocLibListService");        

    	MaDocLibCommonDTO maDocLibCommonDTO = maDocLibListForm.getMaDocLibCommonDTO();
        
        maDocLibListService.linkList(maDocLibCommonDTO, getUser(request));
        
        setAjaxStatus(request);
	}

	/**
     * grid find
     * @author  kim2107
     * @version $Id: MaDocLibListAction.java,v 1.0 2015/12/02 09:10:21 kim21017 Exp $
     * @since   1.0
     * 
     * @param request
     * @param maDocLibListForm
     * @throws Exception
     */
    private void findMenuList(HttpServletRequest request, MaDocLibListForm maDocLibListForm, HttpServletResponse response,boolean excelExport) throws IOException
    {
    	MaDocLibListService maDocLibListService = (MaDocLibListService) getBean("maDocLibListService");        

    	MaDocLibCommonDTO maDocLibCommonDTO = maDocLibListForm.getMaDocLibCommonDTO();
    	maDocLibCommonDTO.setCompNo(getUser(request).getCompNo());
    	
    	maDocLibCommonDTO.setIsLoadMaxCount("Y".equals(maDocLibListForm.getIsLoadMaxCount())?true:false);
        maDocLibCommonDTO.setFirstRow(maDocLibListForm.getFirstRow());
        maDocLibCommonDTO.setOrderBy(maDocLibListForm.getOrderBy());
        maDocLibCommonDTO.setDirection(maDocLibListForm.getDirection());
        //리스트를 조회한다.
        List resultList = maDocLibListService.findList(maDocLibCommonDTO,getUser(request));

        String totalCount = "";
        if(Integer.parseInt(maDocLibListForm.getIsTotalCount()) == 0 && !excelExport) totalCount = maDocLibListService.findTotalCount(maDocLibCommonDTO,getUser(request));

        if(excelExport) super.makeGridExport(resultList, request, response,maDocLibListForm.getListId(),maDocLibListForm.getCurrentPageId(), maDocLibListForm.getFileName());
        else super.makeJsonResult(resultList, request, response, totalCount);
    }
    
    /**
     * delete
     * @author  kim21017
     * @version $Id: MaDocLibListAction.java,v 1.2 2015/12/02 01:21:30 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPgMngListForm
     * @param request
     */
    private void deleteMenu(HttpServletRequest request, MaDocLibListForm maDocLibListForm) throws Exception
    {
    	MaDocLibListService maDocLibListService = (MaDocLibListService) getBean("maDocLibListService");        

    	String[] deleteRows = maDocLibListForm.getDeleteRows();
    	MaDocLibCommonDTO maDocLibCommonDTO = maDocLibListForm.getMaDocLibCommonDTO();
        
        maDocLibListService.deleteList(deleteRows, maDocLibCommonDTO, getUser(request));
        
        setAjaxStatus(request);
    }
}
