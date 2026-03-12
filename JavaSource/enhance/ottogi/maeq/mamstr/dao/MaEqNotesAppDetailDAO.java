package enhance.ottogi.maeq.mamstr.dao;


import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.ottogi.maeq.mamstr.dto.MaEqNotesAppDetailDTO;

/**
 * 설비기안 상세 dao
 * @author  kim21017
 * @version $Id: MaEqNotesAppDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface MaEqNotesAppDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaEqNotesAppDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqAppListId
     * @param compNo
     * @return
     */
    public MaEqNotesAppDetailDTO findDetail(String equipId, String eqAppListId, String compNo);
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaEqNotesAppDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqNotesAppDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(MaEqNotesAppDetailDTO maEqNotesAppDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaEqNotesAppDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqNotesAppDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(MaEqNotesAppDetailDTO maEqNotesAppDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO);
}