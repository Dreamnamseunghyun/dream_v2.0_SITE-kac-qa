package dream.mgr.ptt.dao;

import common.bean.User;
import dream.mgr.ptt.dto.MgrPttCommonDTO;
import dream.mgr.ptt.dto.MgrPttDetailDTO;

/**
 * 파티션관리 - 상세 dao
 * 
 * @author 
 * @version $Id:  $
 * @since 1.0
 */
public interface MgrPttDetailDAO
{
    /**
     * detail find
     * @author 
     * @version $Id: $
     * @since   1.0 
     * 
     * @param empId
     * @return
     */
    public MgrPttDetailDTO findDetail(User user, String id);
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: MgrPttDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param mgrPttDetailDTO
     * @param mgrPttCommonDTO
     * @return
     */
    public int updateDetail(MgrPttDetailDTO mgrPttDetailDTO, MgrPttCommonDTO mgrPttCommonDTO);
    
    /**
     * detail apply
     * @author kim21017
     * @version $Id: MgrPttDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param mgrPttDetailDTO
     * @param mgrPttCommonDTO
     * @return
     */
    public int applyDetail(MgrPttDetailDTO mgrPttDetailDTO, MgrPttCommonDTO mgrPttCommonDTO);
}