package enhance.ottogi.maeq.mamstr.service;

import java.util.List;

import common.bean.User;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.ottogi.maeq.mamstr.dto.MaEqNotesAppListDTO;

/**
 * 설비기안 목록
 * @author  kim21017
 * @version $Id: MaEqNotesAppListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MaEqNotesAppListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: MaEqNotesAppListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param maEqNotesAppListDTO
     * @param loginUser
     * @throws Exception
     */
    public List findEqAppList(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqNotesAppListDTO maEqNotesAppListDTO, User loginUser);
    /**
     *  delete
     * @author  kim21017
     * @version $Id: MaEqNotesAppListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param deleteRows
     * @param compNo
     * @throws Exception
     */
    public int deleteEqAppList(String[] deleteRows, String compNo) throws Exception;

}
