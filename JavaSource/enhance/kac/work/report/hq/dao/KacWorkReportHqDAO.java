package enhance.kac.work.report.hq.dao;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.work.report.hq.dto.KacWorkReportHqDTO;


/**
 * 근무보고(본사)
 * @author  js.lee
 * @version $Id$
 * @since   1.0
 */
public interface KacWorkReportHqDAO extends BaseJdbcDaoSupportIntf
{
    public List find(KacWorkReportHqDTO kacWorkReportHqDTO, User user);
    
    public String findTotalCount(KacWorkReportHqDTO kacWorkReportHqDTO, User user) throws Exception;
    
    public int delete(String id, User user) throws Exception;
    
    public int insert(KacWorkReportHqDTO kacWorkReportHqDTO, User user) throws Exception;
    
    public int update(KacWorkReportHqDTO kacWorkReportHqDTO, User user) throws Exception;
}