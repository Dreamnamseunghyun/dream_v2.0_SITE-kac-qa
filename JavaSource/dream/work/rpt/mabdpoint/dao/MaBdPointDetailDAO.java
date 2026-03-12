package dream.work.rpt.mabdpoint.dao;

import common.bean.User;
import dream.work.rpt.mabdpoint.dto.MaBdPointCommonDTO;
import dream.work.rpt.mabdpoint.dto.MaBdPointDetailDTO;

/**
 * 이상점검조치 - 상세 dao
 * 
 * @author kim21017
 * @version $Id: $
 * @since 1.0
 */
public interface MaBdPointDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maBdPointCommonDTO
     * @param loginUser
     * @return
     */
    public MaBdPointDetailDTO findInsDetail(MaBdPointCommonDTO maBdPointCommonDTO, User loginUser);
    public MaBdPointDetailDTO findPInsDetail(MaBdPointCommonDTO maBdPointCommonDTO, User loginUser);
    public MaBdPointDetailDTO findRInsDetail(MaBdPointCommonDTO maBdPointCommonDTO, User loginUser);
    public MaBdPointDetailDTO findDInsDetail(MaBdPointCommonDTO maBdPointCommonDTO, User loginUser);
    public String selectPmiType(MaBdPointCommonDTO maBdPointCommonDTO, User loginUser);
    
    /**
     * detail update
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maBdPointDetailDTO
     * @return
     */
    public int updateDetail(MaBdPointDetailDTO maBdPointDetailDTO);

    public int updateNgDetail(MaBdPointDetailDTO maBdPointDetailDTO);
}