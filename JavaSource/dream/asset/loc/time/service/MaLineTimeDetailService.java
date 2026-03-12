package dream.asset.loc.time.service;

import common.bean.User;
import dream.asset.loc.time.dto.MaLineTimeDetailDTO;

/**
 * 가동시간설정 - 상세 service
 * 
 * @author kim21017
 * @version $Id: MaLineTimeDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since 1.0
 */
public interface MaLineTimeDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaLineTimeDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param eqLocId
     * @param compNo
     * @return
     * @throws Exception
     */
    public MaLineTimeDetailDTO findDetail(String eqLocId, User user)throws Exception;
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaLineTimeDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maLineTimeDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(MaLineTimeDetailDTO maLineTimeDetailDTO) throws Exception;
}
