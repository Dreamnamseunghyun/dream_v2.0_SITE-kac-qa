package dream.asset.list.dao;


import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqToolMstrWoDetailDTO;

/**
 * 측정기기이력 상세 dao
 * @author  euna0207
 * @version $Id: MaEqToolMstrWoDetailDAO.java,v 1.0 2015/12/04 08:10:27 euna0207 Exp $
 * @since   1.0
 */
public interface MaEqToolMstrWoDetailDAO
{
    /**
     * detail find
     * @author euna0207
     * @version $Id: MaEqToolMstrWoDetailDAO.java,v 1.0 20155/12/02 08:25:47 euna0207 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param 
     * @param compNo
     * @return
     */
    public MaEqToolMstrWoDetailDTO findDetail(String equipId, String compNo, String eqtoolhistId);
    /**
     * detail update
     * @author euna0207
     * @version $Id: MaEqToolMstrWoDetailDAO.java,v 1.0 20155/12/02 08:25:47 euna0207 Exp $
     * @since   1.0
     * 
     * @param maEqToolMstrWoDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(MaEqToolMstrWoDetailDTO maEqToolMstrWoDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO);
    
    /**
     * detail insert
     * @author euna0207
     * @version $Id: MaEqToolMstrWoDetailDAO.java,v 1.0 20155/12/02 08:25:47 euna0207 Exp $
     * @since   1.0
     * 
     * @param maEqToolMstrWoDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(MaEqToolMstrWoDetailDTO maEqToolMstrWoDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO);
}