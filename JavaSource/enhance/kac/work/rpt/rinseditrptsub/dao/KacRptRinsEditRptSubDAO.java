package enhance.kac.work.rpt.rinseditrptsub.dao;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.work.rpt.rinseditrptsub.dto.KacRptRinsEditRptSubDTO;


/**
 * 점검결과수정결재
 * @author  kane9529
 * @version $Id$
 * @since   1.0
 */
public interface KacRptRinsEditRptSubDAO extends BaseJdbcDaoSupportIntf
{
    public List find(KacRptRinsEditRptSubDTO kacRptRinsEditRptSubDTO, User user);
    
    public String findTotalCount(KacRptRinsEditRptSubDTO kacRptRinsEditRptSubDTO, User user) throws Exception;
    
    public int delete(String id, User user) throws Exception;
}