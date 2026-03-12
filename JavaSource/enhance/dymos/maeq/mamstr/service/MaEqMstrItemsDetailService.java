package enhance.dymos.maeq.mamstr.service;

import common.bean.User;

import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.dymos.maeq.mamstr.dto.MaEqMstrItemsDetailDTO;

/**
 * 설비(악세사리) 상세
 * @author  kim210117
 * @version $Id: MaEqMstrItemsDetailService.java,v 1.0 2015/12/04 09:08:29 kim210117 Exp $
 * @since   1.0
 */
public interface MaEqMstrItemsDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaEqMstrItemsDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqItemsId
     * @param compNo
     * @return
     * @throws Exception
     */
    public MaEqMstrItemsDetailDTO findDetail(String equipId, String eqItemsId, User loginUser)throws Exception;
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaEqMstrItemsDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrItemsDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(MaEqMstrItemsDetailDTO maEqMstrItemsDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO) throws Exception;
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaEqMstrItemsDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrItemsDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(MaEqMstrItemsDetailDTO maEqMstrItemsDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO) throws Exception;
}
