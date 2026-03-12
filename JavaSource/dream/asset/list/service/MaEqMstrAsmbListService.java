package dream.asset.list.service;

import java.util.List;

import common.bean.User;
import dream.asset.list.dto.MaEqMstrAsmbListDTO;
import dream.asset.list.dto.MaEqMstrCommonDTO;

/**
 * 설비부위 목록
 * @author  kim21017
 * @version $Id: MaEqMstrAsmbListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MaEqMstrAsmbListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: MaEqMstrAsmbListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param maEqMstrAsmbListDTO
     * @param loginUser
     * @throws Exception
     */
    public List findAsmbList(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMstrAsmbListDTO maEqMstrAsmbListDTO, User loginUser);
    /**
     *  delete
     * @author  kim21017
     * @version $Id: MaEqMstrAsmbListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param deleteRows
     * @param compNo
     * @throws Exception
     */
    public int deleteAsmbList(String[] deleteRows, String compNo) throws Exception;

}
