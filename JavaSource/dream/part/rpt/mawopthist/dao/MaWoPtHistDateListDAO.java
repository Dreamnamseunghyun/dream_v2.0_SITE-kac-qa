package dream.part.rpt.mawopthist.dao;

import java.util.List;

import common.bean.User;
import dream.part.rpt.mawopthist.dto.MaWoPtHistCommonDTO;

/**
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface MaWoPtHistDateListDAO
{
    public List findList(MaWoPtHistCommonDTO maWoPtHistCommonDTO, User loginUser);
    public String findTotalCount(MaWoPtHistCommonDTO maWoPtHistCommonDTO, User user);
}
