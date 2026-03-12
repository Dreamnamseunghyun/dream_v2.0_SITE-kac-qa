package enhance.dymos.maeq.mamstr.dao;

import common.bean.User;

import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.dymos.maeq.mamstr.dto.MaEqMstrItemsDetailDTO;

/**
 * 설비(악세사리) 상세 dao
 * @author  kim21017
 * @version $Id: MaEqMstrItemsDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface MaEqMstrItemsDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaEqMstrItemsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqItemsId
     * @param compNo
     * @return
     */
    public MaEqMstrItemsDetailDTO findDetail(String equipId, String eqItemsId, User loginUser);
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaEqMstrItemsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrItemsDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(MaEqMstrItemsDetailDTO maEqMstrItemsDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaEqMstrItemsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrItemsDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(MaEqMstrItemsDetailDTO maEqMstrItemsDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO);
}