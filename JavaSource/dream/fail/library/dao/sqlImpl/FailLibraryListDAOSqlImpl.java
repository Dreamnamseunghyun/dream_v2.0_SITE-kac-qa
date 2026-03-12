package dream.fail.library.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.fail.library.dao.FailLibraryListDAO;
import dream.fail.library.dto.FailLibraryCommonDTO;

/**
 * 고장library - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="failLibraryListDAOTarget"
 * @spring.txbn id="failLibraryListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class FailLibraryListDAOSqlImpl extends BaseJdbcDaoSupportSql implements FailLibraryListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param failLibraryCommonDTO
     * @return List
     */
    public List findList(FailLibraryCommonDTO failLibraryCommonDTO, User user)
    { 
        QuerySqlBuffer query = new QuerySqlBuffer();
        String lang = user.getLangId();
       
        query.append("SELECT ''                                       seqNo,       ");
        query.append("       ''                                       isDelCheck,  ");
        query.append("       x.comp_no                                compNo,      ");
        query.append("       x.failure_id                             failureId,   ");
        query.append("       dbo.SFACODE_TO_DESC(x.fail_type, 'FAILURE_TYPE', 'SYS', x.comp_no,'"+user.getLangId()+"') failTypeDesc,    ");
        query.append("       x.failure_no                             failureNo,   ");
        query.append("       x.description                            failureDesc, ");
        query.append("       (SELECT a.key_name                                    ");
        query.append("          FROM TALANG a                                      ");
        query.append("         WHERE a.key_type=x.key_type                         ");
        query.append("           AND a.key_no = x.key_no                           ");
        query.append("           AND a.lang = '"+lang+"')             failName,    ");
        query.append("       x.ord_no                                 ordNo,       ");
        query.append("       x.is_use                                 isUse        ");
        query.append("FROM   TAFAILURE x                                           ");
//    	query.append("WHERE  x.comp_no = '"+failLibraryCommonDTO.getFilterCompNo()+"'");
        query.append(this.getWhere(failLibraryCommonDTO,user));
    	query.append("ORDER  BY x.fail_type, x.ord_no                              ");
        
        return getJdbcTemplate().queryForList(query.toString());
    } 
    
    /**
     * Filter 조건
     * @author  ssong
     * @version $Id: $
     * @since   1.0
     * 
     * @param failLibraryCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(FailLibraryCommonDTO failLibraryCommonDTO, User user)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        String lang = user.getLangId();
        
//        // CommonDTO의 equipNo가 있는경우는 상세에서 수정 되어서 List의 한 Row만을 재조회
//        if (!"".equals(failLibraryCommonDTO.getFailureId()))
//        {
//            query.getAndQuery("x.failure_id", failLibraryCommonDTO.getFailureId());
//            return query.toString();
//        }
//        
//        // 고장구분 
//        query.getUsrCdQuery("x.fail_type", failLibraryCommonDTO.getFilterFailType(), failLibraryCommonDTO.getFilterFailTypeDesc(), "FAILURE_TYPE", failLibraryCommonDTO.getFilterCompNo(), user.getLangId());
//        
//        if(!"".equals(failLibraryCommonDTO.getFilterFailName())&&failLibraryCommonDTO.getFilterFailName()!=null){
//        	query.append("AND x.key_no IN	( SELECT key_no						");
//        	query.append("					FROM TALANG							");
//        	query.append("					WHERE key_type='FAILCODE'			");
//        	query.getStringEqualQuery("lang", lang);
//        	query.getLikeQuery("key_name", failLibraryCommonDTO.getFilterFailName());
//        	query.append("				)									");
//        }
//        query.getLikeQuery("x.description", failLibraryCommonDTO.getFilterFailureDesc());
//        
        return query.toString();
    }

    /**
     * 삭제
     * @author  ssong
     * @version $Id: $
     * @since   1.0
     * 
     * @param compNo
     * @param failureId
     * @return
     */
    public int deleteParts(String compNo, String failureId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("DELETE TAFAILURE                                          ");
        query.append("WHERE  comp_no   = ?                                      ");
        query.append("  AND  failure_id = ?                                     ");      
        
        Object[] objects = new Object[] {   
                compNo,
                failureId
                };
        
        return this.getJdbcTemplate().update(query.toString(), getObject(objects));
    }
}