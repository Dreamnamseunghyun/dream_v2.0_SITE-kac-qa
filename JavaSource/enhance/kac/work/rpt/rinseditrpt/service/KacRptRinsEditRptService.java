package enhance.kac.work.rpt.rinseditrpt.service;

import java.util.List;

import common.bean.User;
import dream.pers.appreq.dto.AppReqDetailDTO;
import enhance.kac.work.rpt.rinseditrpt.dto.KacRptRinsEditRptDTO;


/**
 * 점검결과수정결재
 * @author  kane9529
 * @version $Id$
 * @since   1.0
 */
public interface KacRptRinsEditRptService
{     
    public List findList(KacRptRinsEditRptDTO kacRptRinsEditRptDTO, User user);    
    
    public String findTotalCount(KacRptRinsEditRptDTO kacRptRinsEditRptDTO, User user) throws Exception;
    
    public int deleteList(String[] deleteRows, User user) throws Exception;
    
    public int insert(KacRptRinsEditRptDTO kacRptRinsEditRptDTO, User user) throws Exception;
    
    public int update(KacRptRinsEditRptDTO kacRptRinsEditRptDTO, User user) throws Exception;
    
    public String validCheck(KacRptRinsEditRptDTO kacRptRinsEditRptDTO, User user) throws Exception;
    
    public void appProcess(AppReqDetailDTO appReqDetailDTO,User user);
}
