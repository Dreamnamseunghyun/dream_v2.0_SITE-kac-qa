package dream.asset.list.service;

import java.util.List;

import common.bean.User;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqToolMstrWoListDTO;

/**
 * 측정기기이력 목록
 * @author  euna0207
 * @version $Id: MaEqToolMstrWoListService.java,v 1.0 2015/12/02 09:12:40 euna0207 Exp $
 * @since   1.0
 */
public interface MaEqToolMstrWoListService
{     
    /**
     *  grid find
     * @author  euna0207
     * @version $Id: MaEqToolMstrWoListService.java,v 1.0 2015/12/02 09:12:40 euna0207 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param maEqToolMstrWoListDTO
     * @param loginUser
     * @throws Exception
     */
    public List findSpecList(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqToolMstrWoListDTO maEqToolMstrWoListDTO, User loginUser);
    /**
     *  delete
     * @author  euna0207
     * @version $Id: MaEqToolMstrWoListService.java,v 1.0 2015/12/02 09:12:40 euna0207 Exp $
     * @since   1.0
     * 
     * @param deleteRows
     * @param compNo
     * @throws Exception
     */
    public int deleteSpecList(String[] deleteRows, String compNo) throws Exception;

}
