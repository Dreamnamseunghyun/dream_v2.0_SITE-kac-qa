package enhance.kac.work.rpt.rinseditrptsubcheck.dao;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.work.rpt.rinseditrptsubcheck.dto.KacRptRinsEditRptSubCheckDTO;


/**
 * 점검결과수정결재
 * @author  kane9529
 * @version $Id$
 * @since   1.0
 */
public interface KacRptRinsEditRptSubCheckDAO extends BaseJdbcDaoSupportIntf
{
    public List find(KacRptRinsEditRptSubCheckDTO kacRptRinsEditRptSubCheckDTO, User user);
    
    public String findTotalCount(KacRptRinsEditRptSubCheckDTO kacRptRinsEditRptSubCheckDTO, User user) throws Exception;
}