package enhance.kac.work.rpt.rinseditrptsubcheck.service;

import java.util.List;

import common.bean.User;
import enhance.kac.work.rpt.rinseditrptsubcheck.dto.KacRptRinsEditRptSubCheckDTO;


/**
 * 점검결과수정결재
 * @author  kane9529
 * @version $Id$
 * @since   1.0
 */
public interface KacRptRinsEditRptSubCheckService
{     
    public List findList(KacRptRinsEditRptSubCheckDTO kacRptRinsEditRptSubCheckDTO, User user);    
    
    public String findTotalCount(KacRptRinsEditRptSubCheckDTO kacRptRinsEditRptSubCheckDTO, User user) throws Exception;
    
    public String validCheck(KacRptRinsEditRptSubCheckDTO kacRptRinsEditRptSubCheckDTO, User user) throws Exception;
}
