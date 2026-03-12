package dream.mgr.exldata.dao;

import java.util.List;

import common.bean.User;
import common.exception.SqlIgnoreException;
import dream.mgr.exldata.dto.MgrExldataCommonDTO;

/**
 * Excel Data Upload - List DAO
 * @author ghlee
 * @version $Id:$
 * @since 1.0
 *
 */
public interface MgrExldataListDAO
{
	/**
	 * FIND LIST
	 * @param mgrExldataCommonDTO
	 * @param user
	 * @return
	 * @throws Exception
	 */
    public List findExldataList(MgrExldataCommonDTO mgrExldataCommonDTO, User user) throws Exception;
    
    /**
     * DELETE LIST
     * @param id
     * @param user
     * @return
     * @throws Exception
     */
    public int deleteExldataList(String table, String id, User user) throws Exception;
    /**
	 * FIND LIST COUNT
	 * @param mgrExldataCommonDTO
	 * @param user
	 * @return
	 * @throws Exception
	 */
    public String findTotalCount(MgrExldataCommonDTO mgrExldataCommonDTO, User user) throws Exception;
    
    public List findExcelColList(MgrExldataCommonDTO mgrExldataCommonDTO, User user) throws Exception;
    
    public List getDummyHeader(MgrExldataCommonDTO mgrExldataCommonDTO, User user) throws Exception;

    public List findExcelHeader(MgrExldataCommonDTO mgrExldataCommonDTO, User user) throws Exception;
    
    public String findPgmName(MgrExldataCommonDTO mgrExldataCommonDTO, User user) throws Exception;
    
    public void uploadData(String pgmName, User user) throws SqlIgnoreException;
    
}