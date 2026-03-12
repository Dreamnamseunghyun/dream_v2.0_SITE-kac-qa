package dream.pers.appln.service;

import java.util.List;

import dream.pers.appln.dto.MaAppLineCommonDTO;
import dream.pers.appln.dto.MaAppLineUsrListDTO;

/**
 * 목록
 * @author  kim21017
 * @version $Id: MaAppLineUsrListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MaAppLineUsrListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: MaAppLineUsrListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maAppLineCommonDTO
     * @param maAppLineUsrListDTO
     * @throws Exception
     */
    public List findAnsList(MaAppLineCommonDTO maAppLineCommonDTO, MaAppLineUsrListDTO maAppLineUsrListDTO);
    /**
     *  delete
     * @author  kim21017
     * @version $Id: MaAppLineUsrListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param strings
     * @param d_id 
     * @throws Exception
     */
    public int deleteAnsList(String[] m_id, String[] d_id) throws Exception;

}
