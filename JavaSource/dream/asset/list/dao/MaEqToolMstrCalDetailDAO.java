package dream.asset.list.dao;


import common.bean.User;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqToolMstrCalDetailDTO;

/**
 * 검교정이력등록 상세 dao
 * @author  euna0207
 * @version $Id: MaEqToolMstrCalDetailDAO.java,v 1.0 2015/12/04 08:10:27 euna0207 Exp $
 * @since   1.0
 */
public interface MaEqToolMstrCalDetailDAO
{
    /**
     * detail find
     * @author euna0207
     * @version $Id: MaEqToolMstrCalDetailDAO.java,v 1.0 20155/12/02 08:25:47 euna0207 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param 
     * @param compNo
     * @return
     */
    public MaEqToolMstrCalDetailDTO findDetail(String equipId, String compNo, String eqtoolhist_id);
    /**
     * detail update
     * @author euna0207
     * @version $Id: MaEqToolMstrCalDetailDAO.java,v 1.0 20155/12/02 08:25:47 euna0207 Exp $
     * @since   1.0
     * 
     * @param maEqToolMstrCalDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(MaEqToolMstrCalDetailDTO maEqToolMstrCalDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO);
    
    /**
     * detail insert
     * @author euna0207
     * @version $Id: MaEqToolMstrCalDetailDAO.java,v 1.0 20155/12/02 08:25:47 euna0207 Exp $
     * @since   1.0
     * 
     * @param maEqToolMstrCalDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(MaEqToolMstrCalDetailDTO maEqToolMstrCalDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO);
}