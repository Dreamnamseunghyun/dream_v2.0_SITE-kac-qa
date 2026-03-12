package dream.invt.list.service;

import common.bean.User;
import dream.invt.list.dto.InvtSchedDetailDTO;
import dream.invt.list.dto.InvtSchedListDTO;
import dream.invt.list.dto.InvtCommonDTO;

/**
 * 일정 상세
 * @author  kim210117
 * @version $Id: InvtSchedDetailService.java,v 1.0 2015/12/04 09:08:29 kim210117 Exp $
 * @since   1.0
 */
public interface InvtSchedDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: InvtSchedDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqSpecId
     * @param user
     * @return
     * @throws Exception
     */
    public InvtSchedDetailDTO findDetail(InvtCommonDTO invtCommonDTO, InvtSchedListDTO invtSchedListDTO,User user)throws Exception;
    /**
     * detail update
     * @author kim21017
     * @version $Id: InvtSchedDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtSchedDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(InvtSchedDetailDTO invtSchedDetailDTO,InvtCommonDTO invtCommonDTO) throws Exception;
    /**
     * detail insert
     * @author kim21017
     * @version $Id: InvtSchedDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtSchedDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(InvtSchedDetailDTO invtSchedDetailDTO, InvtCommonDTO invtCommonDTO) throws Exception;
}
