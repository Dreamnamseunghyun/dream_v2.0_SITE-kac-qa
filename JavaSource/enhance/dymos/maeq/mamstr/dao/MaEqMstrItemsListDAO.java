package enhance.dymos.maeq.mamstr.dao;

import java.util.List;

import common.bean.User;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.dymos.maeq.mamstr.dto.MaEqMstrItemsListDTO;

/**
 * 설비(악세사리) 목록 dao
 * @author  kim21017
 * @version $Id: MaEqMstrItemsListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaEqMstrItemsListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaEqMstrItemsListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param maEqMstrItemsListDTO
     * @param loginUser
     * @return List
     */
    public List findItemsList(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMstrItemsListDTO maEqMstrItemsListDTO, User loginUser);
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaEqMstrItemsListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteItemsList(String id, String compNo);
    
   
}