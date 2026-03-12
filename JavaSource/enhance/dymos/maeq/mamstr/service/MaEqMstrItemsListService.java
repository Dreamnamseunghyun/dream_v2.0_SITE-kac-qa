package enhance.dymos.maeq.mamstr.service;

import java.util.List;

import common.bean.User;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.dymos.maeq.mamstr.dto.MaEqMstrItemsListDTO;

/**
 * 설비(악세사리) 목록
 * @author  kim21017
 * @version $Id: MaEqMstrItemsListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MaEqMstrItemsListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: MaEqMstrItemsListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param maEqMstrItemsListDTO
     * @param loginUser
     * @throws Exception
     */
    public List findItemsList(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMstrItemsListDTO maEqMstrItemsListDTO, User loginUser);
    /**
     *  delete
     * @author  kim21017
     * @version $Id: MaEqMstrItemsListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param deleteRows
     * @param compNo
     * @throws Exception
     */
    public int deleteItemsList(String[] deleteRows, String compNo) throws Exception;

}
