package dream.part.stk.dao;

import java.util.List;

import common.bean.User;
import dream.part.stk.dto.MaPtStckDetailDTO;
import dream.part.stk.dto.PartStkRecListDTO;

/**
 * 현재고 - 재활용DAO
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface PartStkRecListDAO
{
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param partStkRecListDTO
     * @return List
     */
    public List findRecList(PartStkRecListDTO partStkRecListDTO,MaPtStckDetailDTO maPtStckDetailDTO, User user);
    
    public String findTotalCount(PartStkRecListDTO partStkRecListDTO,MaPtStckDetailDTO maPtStckDetailDTO, User user);
}