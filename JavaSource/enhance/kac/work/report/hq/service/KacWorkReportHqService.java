package enhance.kac.work.report.hq.service;

import java.util.List;

import common.bean.User;
import enhance.kac.work.report.hq.dto.KacWorkReportHqDTO;


/**
 * 근무보고(본사)
 * @author  js.lee
 * @version $Id$
 * @since   1.0
 */
public interface KacWorkReportHqService
{     
    public List findList(KacWorkReportHqDTO kacWorkReportHqDTO, User user);    
    
    public String findTotalCount(KacWorkReportHqDTO kacWorkReportHqDTO, User user) throws Exception;
    
    public int deleteList(String[] deleteRows, User user) throws Exception;
    
    public int insert(KacWorkReportHqDTO kacWorkReportHqDTO, User user) throws Exception;
    
    public int update(KacWorkReportHqDTO kacWorkReportHqDTO, User user) throws Exception;
    
    public String validCheck(KacWorkReportHqDTO kacWorkReportHqDTO, User user) throws Exception;
}
