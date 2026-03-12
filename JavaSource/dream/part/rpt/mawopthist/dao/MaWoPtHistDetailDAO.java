package dream.part.rpt.mawopthist.dao;

import common.bean.User;
import dream.part.rpt.mawopthist.dto.MaWoPtHistCommonDTO;
import dream.part.rpt.mawopthist.dto.MaWoPtHistDetailDTO;

/**
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface MaWoPtHistDetailDAO
{
    public MaWoPtHistDetailDTO findDetail(MaWoPtHistCommonDTO maWoPtHistCommonDTO, User user);
}
