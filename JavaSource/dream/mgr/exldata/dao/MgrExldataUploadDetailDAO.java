package dream.mgr.exldata.dao;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.exception.SqlIgnoreException;
import common.spring.BaseJdbcDaoSupportIntf;
import dream.mgr.exldata.dto.MgrExldataUploadDetailDTO;

/**
 * 엑셀업로드 - 상세 dao
 * 
 * @author ghlee
 * @version $Id:$
 * @since 1.0
 */
public interface MgrExldataUploadDetailDAO extends BaseJdbcDaoSupportIntf
{
    /**
     * detail insert
     * @author ghlee
     * @version $Id:$
     * @param mgrExldataUploadCommonDTO 
     * @since   1.0
     * 
     * @param mgrExldataUploadDetailDTO
     * @return
     */
    public int insertDetail(MgrExldataUploadDetailDTO mgrExldataUploadDetailDTO, User user);

    /**
     * detail update
     * @author ghlee
     * @version $Id:$
     * @since   1.0
     * 
     * @param mgrExldataUploadDetailDTO
     * @return
     */
    public int updateDetail(Object id, User user);
    
    public List getIds(MgrExldataUploadDetailDTO mgrExldataUploadDetailDTO, User user);

    public List getExcelTableCol(String excelTabId);
    
    public int insertExcelData(String tableName, Map headMap, Map valueMap, User user) throws SqlIgnoreException;

    public int deleteData(String tableName, User user);
}