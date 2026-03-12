package dream.work.pm.list.service;

import common.bean.User;
import dream.work.pm.list.dto.MaPmPlanPopupDTO;

/**
 * 상세 service
 * 
 * @author jung7126
 * @version $Id: MaPmMstrDetailService.java,v 1.0 2015/12/02 09:12:40 jung7126 Exp $
 * @since 1.0
 */
public interface MaPmPlanPopupService
{    
   
    public String insertPminsSched(MaPmPlanPopupDTO maPmPlanPopupDTO,User user);
    
}
