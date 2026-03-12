package dream.invt.list.service;

import java.util.List;

import common.bean.User;
import dream.invt.list.dto.InvtSchedListDTO;
import dream.invt.list.dto.InvtCommonDTO;

/**
 * 일정 목록
 * @author  kim21017
 * @version $Id: InvtSchedListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface InvtSchedListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: InvtSchedListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param invtSchedListDTO
     * @param loginUser
     * @throws Exception
     */
    public List findList(InvtCommonDTO invtCommonDTO, InvtSchedListDTO invtSchedListDTO, User loginUser);
    /**
     *  delete
     * @author  kim21017
     * @version $Id: InvtSchedListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param deleteRows
     * @param compNo
     * @throws Exception
     */
    public int deleteSpecList(String[] deleteRows, String compNo) throws Exception;

}
