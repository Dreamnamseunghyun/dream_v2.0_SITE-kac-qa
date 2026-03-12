package enhance.kac.work.report.field.service;

import java.util.List;

import common.bean.User;
import enhance.kac.work.report.field.dto.KacWorkReportFieldDTO;


/**
 * 근무보고(현장) service
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 */
public interface KacWorkReportFieldService
{     
    public List findList(KacWorkReportFieldDTO kacWorkReportFieldDTO, User user);    
    public String findTotalCount(KacWorkReportFieldDTO kacWorkReportFieldDTO, User user) throws Exception;
    public int deleteList(String[] deleteRows, User user) throws Exception;
    
    public String validCheck(KacWorkReportFieldDTO kacWorkReportFieldDTO, User user) throws Exception;
    public int insertDetail(KacWorkReportFieldDTO kacWorkReportFieldDTO, User user) throws Exception;
    public int updateDetail(KacWorkReportFieldDTO kacWorkReportFieldDTO, User user) throws Exception;
}
