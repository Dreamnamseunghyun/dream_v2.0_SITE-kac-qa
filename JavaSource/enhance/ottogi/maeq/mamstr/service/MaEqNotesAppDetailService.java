package enhance.ottogi.maeq.mamstr.service;

import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.ottogi.maeq.mamstr.dto.MaEqNotesAppDetailDTO;

/**
 * 설비기안 상세
 * @author  kim210117
 * @version $Id: MaEqNotesAppDetailService.java,v 1.0 2015/12/04 09:08:29 kim210117 Exp $
 * @since   1.0
 */
public interface MaEqNotesAppDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaEqNotesAppDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqAppListId
     * @param compNo
     * @return
     * @throws Exception
     */
    public MaEqNotesAppDetailDTO findDetail(String equipId, String eqAppListId,String compNo)throws Exception;
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaEqNotesAppDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqNotesAppDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(MaEqNotesAppDetailDTO maEqNotesAppDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO) throws Exception;
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaEqNotesAppDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqNotesAppDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(MaEqNotesAppDetailDTO maEqNotesAppDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO) throws Exception;
}
