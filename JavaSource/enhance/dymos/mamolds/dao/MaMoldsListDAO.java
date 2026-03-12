package enhance.dymos.mamolds.dao;

import java.util.List;

import common.bean.User;
import enhance.dymos.mamolds.dto.MaMoldsCommonDTO;

/**
 * 금형관리 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface MaMoldsListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maMoldsCommonDTO
     * @return List
     */
    public List findList(MaMoldsCommonDTO maMoldsCommonDTO, User user);
    public String findTotalCount(MaMoldsCommonDTO maMoldsCommonDTO, User user);
}