package dream.asset.list.dao;

import java.util.List;

import common.bean.User;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqToolMstrCalListDTO;

/**
 * 검교정 이력등록 목록 dao
 * @author  euna0207
 * @version $Id: MaEqToolMstrCalListDAO.java,v 1.0 2015/12/02 09:14:12 euna0207 Exp $
 * @since   1.0
 */
public interface MaEqToolMstrCalListDAO
{
    /**
     * grid find
     * @author  euna0207
     * @version $Id: MaEqToolMstrCalListDAO.java,v 1.0 2015/12/02 09:14:12 euna0207 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param maEqToolMstrCalListDTO
     * @param loginUser
     * @return List
     */
    public List findSpecList(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqToolMstrCalListDTO maEqToolMstrCalListDTO, User loginUser);
    
    /**
     * delete
     * @author euna0207
     * @version $Id: MaEqToolMstrCalListDAO.java,v 1.0 20155/12/02 08:25:47 euna0207 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSpecList(String id, String compNo);
}