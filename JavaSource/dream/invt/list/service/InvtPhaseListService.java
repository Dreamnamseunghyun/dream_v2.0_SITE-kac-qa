package dream.invt.list.service;

import java.util.List;

import common.bean.User;
import dream.invt.list.dto.InvtCommonDTO;



/**
 * 답변 목록
 * @author  kim21017
 * @version $Id: InvtPhaseListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface InvtPhaseListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: InvtPhaseListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtCommonDTO
     * @param invtPhaseListDTO
     * @throws Exception
     */
    public List findList(InvtCommonDTO invtCommonDTO, User user);
    /**
     *  delete
     * @author  kim21017
     * @version $Id: InvtPhaseListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param strings
     * @param d_id 
     * @throws Exception
     */
    public int deleteList(String[] m_id) throws Exception;

}
