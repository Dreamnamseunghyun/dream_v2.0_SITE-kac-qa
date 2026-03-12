package common.report.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.ubidcs.report.preview.UbiViewer;

import common.bean.MwareConfig;
import common.report.form.ReportForm;
import common.report.service.ReportService;
import common.struts.AuthAction;
//import dream.pmi.check.service.PmiCheckMngService;
//import dream.pmi.day.service.PmiDayMultiService;
//import dream.pmi.day.service.PmiDaySingleService;
//import dream.pmi.grouprslt.service.PmiGrouprsltListService;

/**
 * Report Designer Common Action
 * @author  javaworker
 * @version $Id: ReportAction.java,v 1.1 2014/03/08 14:29:38 hankyul Exp $
 * @since   1.0
 * @struts:action path="/report" name="reportForm"
 *                input="/report/report.jsp" scope="request"
 *                validate="false"
 * @struts:action path="/ubiReport" name="reportForm"
 *                input="/common/report/ubiReport.jsp" scope="request"
 *                validate="false"
 */
public class ReportAction extends AuthAction
{

    /** 레포트 디자이너 기본 호출 */
    public static final int REPORT_CALL = 1001;
    
    public static final int UBI_REPORT_CALL = 1002;
    
    public static final int UBI_ATTACH_CALL = 1003;
    protected ActionForward run(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        ReportForm reportForm = (ReportForm) form;
        ActionForward returnActionForward = null;
        
        switch (reportForm.getStrutsAction())
        {
            case ReportAction.REPORT_CALL:
                makeReportResult(reportForm);
                returnActionForward = mapping.getInputForward();
                break;
            case ReportAction.UBI_ATTACH_CALL:
                makeAtatchFile(reportForm,request);
                returnActionForward = mapping.getInputForward();
                break;
            default:
            	returnActionForward = mapping.getInputForward();
                break;
        }
        
        return returnActionForward;
    }

    /**
     * 조회 결과 생성 처리
     * @author  javaworker
     * @version $Id: ReportAction.java,v 1.2 2013/12/23 06:34:52 pochul2423 Exp $
     * @since   1.0
     * 
     * @param reportForm
     */
    private void makeReportResult(ReportForm reportForm) throws Exception
    {               
        //점검결과입력
        if ("pmiCheckWorker".equals(reportForm.getReportName()) | "pmiCheckTeam".equals(reportForm.getReportName()))
        {
//        	PmiCheckMngService pmiCheckMngService = (PmiCheckMngService) getBean("pmiCheckMngServiceTarget");
//        	
//        	pmiCheckMngService.makeResultFile(reportForm);
        }
        //일상점검입력
        else if ("pmiDaySingle".equals(reportForm.getReportName()))
        {
//            PmiDaySingleService pmiDaySingleService = (PmiDaySingleService) getBean("pmiDaySingleServiceTarget");
//            
//            pmiDaySingleService.makeResultFile(reportForm);
        }
        //일상점검입력
        else if ("pmiDayMulti".equals(reportForm.getReportName()))
        {
//            PmiDayMultiService pmiDayMultiService = (PmiDayMultiService) getBean("pmiDayMultiServiceTarget");
//            
//            pmiDayMultiService.makeResultFile(reportForm);
        }
        else
        {
            ReportService reportService = (ReportService)getBean("reportServiceTarget");
            
            reportService.makeResultFile(reportForm);
        }
        

        
       
        
    }
    
    /**
     * 조회 결과 생성 처리
     * @author  javaworker
     * @version $Id: ReportAction.java,v 1.2 2013/12/23 06:34:52 pochul2423 Exp $
     * @since   1.0
     * 
     * @param reportForm
     */
    @SuppressWarnings("deprecation")
    private void makeAtatchFile(ReportForm reportForm, HttpServletRequest request) throws Exception
    {
        ReportService reportService = (ReportService)getBean("reportServiceTarget");
        reportService.makeAtatchFile(reportForm);

        
    }
}