package dream.mgr.exldata.dao;

import java.util.List;

import common.bean.User;
import dream.mgr.exldata.dto.MgrExldataCommonDTO;
import dream.mgr.exldata.dto.MgrExldataDetailDTO;

/**
 * Excel Data Upload - Detail DAO
 * @author ghlee
 * @version $Id:$
 * @since 1.0
 *
 */
public interface MgrExldataDetailDAO
{
    /**
     * FIND DETAIL
     * @param mgrExldataCommonDTO
     * @param user
     * @return
     * @throws Exception
     */
    public List findExldataDetail(MgrExldataCommonDTO mgrExldataCommonDTO, User user) throws Exception;
    
    /**
     * INSERT DETAIL
     * @param mgrExldataDetailDTO
     * @param user
     * @return
     * @throws Exception
     */
    public int insertExldataDetail(MgrExldataDetailDTO mgrExldataDetailDTO, User user) throws Exception;
    
    /**
     * UPDATE DETAIL
     * @param mgrExldataDetailDTO
     * @param user
     * @return
     * @throws Exception
     */
    public int updateExldataDetail(MgrExldataDetailDTO mgrExldataDetailDTO, User user) throws Exception;

    public int updateUpdDate(String excelTabId, User user) throws Exception;

    public void uploadExldataDetail(MgrExldataDetailDTO mgrExldataDetailDTO, User user) throws Exception;
    
}