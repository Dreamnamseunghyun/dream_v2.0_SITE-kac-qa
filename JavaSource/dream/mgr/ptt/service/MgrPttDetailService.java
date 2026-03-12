package dream.mgr.ptt.service;

import common.bean.User;
import dream.mgr.ptt.dto.MgrPttCommonDTO;
import dream.mgr.ptt.dto.MgrPttDetailDTO;
import dream.mgr.ptt.dto.MgrPttSubDetailDTO;
import dream.mgr.ptt.form.MgrPttDetailForm;

/**
 * 파티션관리 - 상세 service
 * 
 * @author 
 * @version $Id:$
 * @since 1.0
 */
public interface MgrPttDetailService
{    
    /**
     * detail find
     * @author 
     * @version $Id:$
     * @since   1.0
     * 
     * @param compNo
     * @param empId
     * @return
     * @throws Exception
     */
    public MgrPttDetailDTO findDetail(MgrPttDetailForm mgrPttDetailForm, User user)throws Exception;
    /**
     * detail update
     * @author kim21017
     * @version $Id: MgrPttDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param mgrPttDetailDTO
     * @param mgrPttCommonDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(MgrPttDetailDTO mgrPttDetailDTO, MgrPttCommonDTO mgrPttCommonDTO) throws Exception;
    /**
     * detail apply
     * @author kim21017
     * @version $Id: MgrPttDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param mgrPttDetailDTO
     * @param mgrPttCommonDTO
     * @return
     * @throws Exception
     */
    public int applyDetail(MgrPttDetailDTO mgrPttDetailDTO, MgrPttCommonDTO mgrPttCommonDTO) throws Exception;
}
