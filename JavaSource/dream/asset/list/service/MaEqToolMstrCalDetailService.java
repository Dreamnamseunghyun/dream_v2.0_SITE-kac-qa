package dream.asset.list.service;

import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqToolMstrCalDetailDTO;

/**
 * 검교정이력등록 상세
 * @author  euna0207
 * @version $Id: MaEqToolMstrCalDetailService.java,v 1.0 2015/12/04 09:08:29 euna0207 Exp $
 * @since   1.0
 */
public interface MaEqToolMstrCalDetailService
{    
    /**
     * detail find
     * @author euna0207
     * @version $Id: MaEqToolMstrCalDetailService.java,v 1.0 2015/12/02 09:12:40 euna0207 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqSpecId
     * @param compNo
     * @return
     * @throws Exception
     */
    public MaEqToolMstrCalDetailDTO findDetail(String equipId, String compNo, String eqtoolhist_id)throws Exception;
    /**
     * detail update
     * @author euna0207
     * @version $Id: MaEqToolMstrCalDetailService.java,v 1.0 2015/12/02 09:12:40 euna0207 Exp $
     * @since   1.0
     * 
     * @param maEqToolMstrCalDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(MaEqToolMstrCalDetailDTO maEqToolMstrCalDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO) throws Exception;
    /**
     * detail insert
     * @author euna0207
     * @version $Id: MaEqToolMstrCalDetailService.java,v 1.0 2015/12/02 09:12:40 euna0207 Exp $
     * @since   1.0
     * 
     * @param maEqToolMstrCalDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(MaEqToolMstrCalDetailDTO maEqToolMstrCalDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO) throws Exception;
}
