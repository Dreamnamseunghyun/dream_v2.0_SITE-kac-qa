package dream.mgr.ptt.dao;

import common.bean.User;
import dream.mgr.ptt.dto.MgrPttCommonDTO;
import dream.mgr.ptt.dto.MgrPttSubDetailDTO;

/**
 * 파티션관리 파티션테이블 상세 dao
 * @author  kim21017
 * @version $Id: MgrPttSubDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface MgrPttSubDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MgrPttSubDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param pmId
     * @param pmEquipId
     * @param compNo
     * @return
     */
    public MgrPttSubDetailDTO findDetail(String tablePttSubId, User user);
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: MgrPttSubDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param mgrPttSubDetailDTO
     * @param mgrPttCommonDTO
     * @return
     */
    public int updateDetail(MgrPttSubDetailDTO mgrPttSubDetailDTO, MgrPttCommonDTO mgrPttCommonDTO);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MgrPttSubDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param mgrPttSubDetailDTO
     * @param mgrPttCommonDTO
     * @return
     */
    public int insertDetail(MgrPttSubDetailDTO mgrPttSubDetailDTO, MgrPttCommonDTO mgrPttCommonDTO);
}