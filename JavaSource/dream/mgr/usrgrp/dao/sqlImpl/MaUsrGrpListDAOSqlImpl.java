package dream.mgr.usrgrp.dao.sqlImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.mgr.usrgrp.dao.MaUsrGrpListDAO;
import dream.mgr.usrgrp.dto.MaUsrGrpCommonDTO;

/**
 * 권한그룹 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="maUsrGrpListDAOTarget"
 * @spring.txbn id="maUsrGrpListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaUsrGrpListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaUsrGrpListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maUsrGrpCommonDTO
     * @return List
     */
    public List findUsrGrpList(MaUsrGrpCommonDTO maUsrGrpCommonDTO)
    { 
        QuerySqlBuffer query = new QuerySqlBuffer(); 

        query.append("SELECT ''                                       SEQNO,      ");
        query.append("       ''                                       ISDELCHECK, ");
        query.append("       x.comp_no                                COMPNO,     ");
        query.append("       x.usrgrp_id                              USRGRPID,   "); 
        query.append("       x.usrgrp_no                              USRGRPNO,   "); 
        query.append("       x.group_name                             GROUPNAME,  "); 
        query.append("       x.remark                                    "); 
        query.append("FROM   TAUSRGRP x                                  ");
        query.append("WHERE  1=1                                         "); 
        query.append(this.getWhere(maUsrGrpCommonDTO));
        query.append("ORDER by usrgrp_no                                 ");
         
        return getJdbcTemplate().queryForList(query.toString());
    } 
    
    /**
     * Filter 조건
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maUsrGrpCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaUsrGrpCommonDTO maUsrGrpCommonDTO)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.getAndQuery("x.comp_no", maUsrGrpCommonDTO.getFilterCompNo());
        if (!"".equals(maUsrGrpCommonDTO.getUsrGrpId()))
        {
            query.getAndQuery("x.usrgrp_id", maUsrGrpCommonDTO.getUsrGrpId());
            return query.toString();
        }
        query.getLikeQuery("x.group_name", maUsrGrpCommonDTO.getFilterGroupName());
        return query.toString();
    }

    /**
     * 삭제
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maUsrGrpGridDTO
     * @return
     */
    public int deleteUsrGrp(String compNo, String usrGrpId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("DELETE TAUSRGRP                            ");
        query.append("WHERE  comp_no    = ?                      ");
        query.append("  AND  usrgrp_id  = ?                      ");

        Object[] objects = new Object[] {   
                compNo,
                usrGrpId
                };
        
        return this.getJdbcTemplate().update(query.toString(), getObject(objects));                  
    }
    
    /**
     * 메뉴 권한 삭제 
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maUsrGrpGridDTO
     * @return
     */
    public int deleteUsrGrpMenu(String compNo, String usrGrpId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("DELETE TAUSRGRPMENU                         ");
        query.append("WHERE  comp_no    = ?                      ");
        query.append("  AND  usrgrp_id  = ?                      ");
        
        Object[] objects = new Object[] {   
                compNo,
                usrGrpId
        };
        
        return this.getJdbcTemplate().update(query.toString(), getObject(objects));                  
    }
}