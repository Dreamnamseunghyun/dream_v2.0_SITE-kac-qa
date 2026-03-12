package dream.asset.list.service;

import java.util.List;

import common.bean.User;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqToolMstrCalListDTO;

/**
 * 검교정 이력등록 목록
 * @author  euna0207
 * @version $Id: MaEqToolMstrCalListService.java,v 1.0 2015/12/02 09:12:40 euna0207 Exp $
 * @since   1.0
 */
public interface MaEqToolMstrCalListService
{     
    /**
     *  grid find
     * @author  euna0207
     * @version $Id: MaEqToolMstrCalListService.java,v 1.0 2015/12/02 09:12:40 euna0207 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param maEqToolMstrCalListDTO
     * @param loginUser
     * @throws Exception
     */
    public List findSpecList(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqToolMstrCalListDTO maEqToolMstrCalListDTO, User loginUser);
    /**
     *  delete
     * @author  euna0207
     * @version $Id: MaEqToolMstrCalListService.java,v 1.0 2015/12/02 09:12:40 euna0207 Exp $
     * @since   1.0
     * 
     * @param deleteRows
     * @param compNo
     * @throws Exception
     */
    public int deleteSpecList(String[] deleteRows, String compNo) throws Exception;

}
