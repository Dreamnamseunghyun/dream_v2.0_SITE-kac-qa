package dream.part.stk.dao;

import java.util.List;

import common.bean.User;
import dream.part.stk.dto.MaPtStckCommonDTO;

/**
 * 예비품현재고 - 부품세부목록 dao
 * @author  kim21017
 * @version $Id: MaPtStckChargListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaPtStckChargListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaPtStckChargListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPtStckChargCommonDTO
     * @return List
     */
    public List findChargList(MaPtStckCommonDTO maPtStckCommonDTO, User loginUser);
    
    public String findTotalCount(MaPtStckCommonDTO maPtStckCommonDTO, User loginUser);
}