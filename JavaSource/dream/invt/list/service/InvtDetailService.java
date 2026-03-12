package dream.invt.list.service;

import common.bean.User;
import dream.invt.list.dto.InvtCommonDTO;
import dream.invt.list.dto.InvtDetailDTO;

/**
 * 상세 service
 * 
 * @author kim21017
 * @version $Id: InvtDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since 1.0
 */
public interface InvtDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: InvtDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtCommonDTO
     * @return
     * @throws Exception
     */
    public InvtDetailDTO findDetail(InvtCommonDTO invtCommonDTO, User user)throws Exception;

    /**
     * detail insert
     * @author kim21017
     * @version $Id: InvtDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtDetailDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(InvtDetailDTO invtDetailDTO, User user) throws Exception;
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: InvtDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(InvtDetailDTO invtDetailDTO, User user) throws Exception;
}
