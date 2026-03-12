package dream.part.rpt.mawopthist.service;

import java.util.List;

import common.bean.User;
import dream.part.rpt.mawopthist.dto.MaWoPtHistCommonDTO;

/**
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface MaWoPtHistDateListService
{     
    public List findList(MaWoPtHistCommonDTO maWoPtHistCommonDTO, User loginUser);    
    public String findTotalCount(MaWoPtHistCommonDTO maWoPtHistCommonDTO, User loginUser);
}
