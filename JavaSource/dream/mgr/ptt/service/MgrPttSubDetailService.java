package dream.mgr.ptt.service;

import common.bean.User;
import dream.mgr.ptt.dto.MgrPttCommonDTO;
import dream.mgr.ptt.dto.MgrPttSubDetailDTO;

/**
 * 파티션관리 파티션테이블 상세
 * @author  kim21017
 * @version $Id: MgrPttSubDetailService.java,v 1.0 2015/12/04 09:08:29 kim21017 Exp $
 * @since   1.0
 */
public interface MgrPttSubDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: MgrPttSubDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param pmId
     * @param pmPartId
     * @param compNo
     * @return
     * @throws Exception
     */
    public MgrPttSubDetailDTO findDetail(String tablePttSubId, User user)throws Exception;
    /**
     * detail update
     * @author kim21017
     * @version $Id: MgrPttSubDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param mgrPttSubDetailDTO
     * @param mgrPttCommonDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(MgrPttSubDetailDTO mgrPttSubDetailDTO, MgrPttCommonDTO mgrPttCommonDTO) throws Exception;
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MgrPttSubDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param mgrPttSubDetailDTO
     * @param mgrPttCommonDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(MgrPttSubDetailDTO mgrPttSubDetailDTO, MgrPttCommonDTO mgrPttCommonDTO) throws Exception;
    
}
