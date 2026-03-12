package common.report.service;

import common.report.form.ReportForm;


/**
 * Report 결과 조회
 * @author  javaworker
 * @version $Id: ReportService.java,v 1.1 2013/08/30 09:14:49 javaworker Exp $
 * @since   1.0
 *
 */
public interface ReportService
{
    /**
     * Report 결과조회를 한다.
     * @author  javaworker
     * @version $Id: ReportService.java,v 1.1 2013/08/30 09:14:49 javaworker Exp $
     * @since   1.0
     * 
     * @param reportForm
     */
    void makeResultFile(ReportForm reportForm);
    
    /**
     * Report 결과조회를 한다.
     * @author  javaworker
     * @version $Id: ReportService.java,v 1.1 2013/08/30 09:14:49 javaworker Exp $
     * @since   1.0
     * 
     * @param reportForm
     */
    void makeAtatchFile(ReportForm reportForm);
}
