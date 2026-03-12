package dream.req.work.dao;

import common.bean.User;
import dream.req.work.dto.MaWoReqCommonDTO;
import dream.req.work.dto.MaWoReqDetailDTO;

/**
 * 작업요청 - 상세 dao
 * 
 * @author kim21017
 * @version $Id: $
 * @since 1.0
 */
public interface MaWoReqDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maWoReqCommonDTO
     * @param user
     * @return
     */
    public MaWoReqDetailDTO findDetail(MaWoReqCommonDTO maWoReqCommonDTO, User user);
    
    /**
     * detail update
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maWoReqDetailDTO
     * @param user
     * @return
     */
    public int updateDetail(MaWoReqDetailDTO maWoReqDetailDTO, User user);

    public int insertDetail(MaWoReqDetailDTO maWoReqDetailDTO, User user);

    public int updateStatus(MaWoReqDetailDTO maWoReqDetailDTO, User user);
}