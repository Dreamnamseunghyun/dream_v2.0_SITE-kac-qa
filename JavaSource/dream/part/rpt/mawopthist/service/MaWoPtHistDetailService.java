package dream.part.rpt.mawopthist.service;

import common.bean.User;
import dream.part.rpt.mawopthist.dto.MaWoPtHistCommonDTO;
import dream.part.rpt.mawopthist.dto.MaWoPtHistDetailDTO;

/**
 * @author 
 * @version $Id:$
 * @since 1.0
 */
public interface MaWoPtHistDetailService
{    
    public MaWoPtHistDetailDTO findDetail(MaWoPtHistCommonDTO maWoPtHistCommonDTO, User user)throws Exception;
}
