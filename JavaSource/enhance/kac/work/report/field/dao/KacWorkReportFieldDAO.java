package enhance.kac.work.report.field.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.work.report.field.dto.KacWorkReportFieldDTO;


/**
 * 근무보고(현장) DAO
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 */
public interface KacWorkReportFieldDAO
{
    /**
     * grid find
     * @author  youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param kacWorkReportFieldDTO
     * @return List
     */
    public List findList(KacWorkReportFieldDTO kacWorkReportFieldDTO, User user);
    public String findTotalCount(KacWorkReportFieldDTO kacWorkReportFieldDTO, User user) throws Exception;
    public int deleteList(String id, User user) throws Exception;
    
    public int insertDetail(KacWorkReportFieldDTO kacWorkReportFieldDTO, User user) throws Exception;
    public int updateDetail(KacWorkReportFieldDTO kacWorkReportFieldDTO, User user) throws Exception;
}