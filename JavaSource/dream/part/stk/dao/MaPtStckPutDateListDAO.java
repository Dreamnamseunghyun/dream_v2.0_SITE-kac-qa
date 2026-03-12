package dream.part.stk.dao;

import java.util.List;

import common.bean.User;
import dream.part.stk.dto.MaPtStckDetailDTO;
import dream.part.stk.dto.MaPtStckPutDateListDTO;

/**
 * 현재고 - 예비품 입고일자 DAO
 * @author  euna0207
 * @version $Id:$
 * @since   1.0
 */
public interface MaPtStckPutDateListDAO
{
    /**
     * grid find
     * @author  euna0207
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtStckPutDateListDTO
     * @return List
     */
    public List findRecList(MaPtStckPutDateListDTO maPtStckPutDateListDTO,MaPtStckDetailDTO maPtStckDetailDTO, User user);
    
    public String findTotalCount(MaPtStckPutDateListDTO maPtStckPutDateListDTO,MaPtStckDetailDTO maPtStckDetailDTO, User user);
}