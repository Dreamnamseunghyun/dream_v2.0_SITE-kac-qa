package dream.part.stk.service;

import java.util.List;

import common.bean.User;
import dream.part.stk.dto.MaPtStckCommonDTO;

/**
 * 예비품현재고 - 부품세부목록 service
 * @author  kim21017
 * @version $Id: MaPtStckChargListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MaPtStckChargListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: MaPtStckChargListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maPtStckChargCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findChargList(MaPtStckCommonDTO maPtStckCommonDTO, User loginUser);
    
    public String findTotalCount(MaPtStckCommonDTO maPtStckCommonDTO, User loginUser);    
}
