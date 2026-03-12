package enhance.kac.work.rpt.rinseditrptsub.service;

import java.util.List;

import common.bean.User;
import enhance.kac.work.rpt.rinseditrptsub.dto.KacRptRinsEditRptSubDTO;


/**
 * 점검결과수정결재
 * @author  kane9529
 * @version $Id$
 * @since   1.0
 */
public interface KacRptRinsEditRptSubService
{     
    public List findList(KacRptRinsEditRptSubDTO kacRptRinsEditRptSubDTO, User user);    
    
    public String findTotalCount(KacRptRinsEditRptSubDTO kacRptRinsEditRptSubDTO, User user) throws Exception;
    
    public int deleteList(String[] deleteRows,KacRptRinsEditRptSubDTO kacRptRinsEditRptSubDTO, User user) throws Exception;
    
    public String validCheck(KacRptRinsEditRptSubDTO kacRptRinsEditRptSubDTO, User user) throws Exception;
}
