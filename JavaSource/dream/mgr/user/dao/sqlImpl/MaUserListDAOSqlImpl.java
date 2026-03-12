package dream.mgr.user.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.CommonUtil;
import common.util.QuerySqlBuffer;
import dream.mgr.user.dao.MaUserListDAO;
import dream.mgr.user.dto.MaUserCommonDTO;
import dream.mgr.user.dto.MaUserListDTO;

/**
 * 사용자 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="maUserListDAOTarget"
 * @spring.txbn id="maUserListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaUserListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaUserListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maUserCommonDTO
     * @param user
     * @return List
     */
    public List findUserList(MaUserCommonDTO maUserCommonDTO, User loginUser)
    { 
        QuerySqlBuffer query = new QuerySqlBuffer(); 
       
        query.append("SELECT ''                                     seqNo,      ");
        query.append("       ''                                     isDelCheck, ");
        query.append("       x.comp_no                              compNo,     ");
        query.append("       x.user_id                              userId,     ");
        query.append("       dbo.SFAIDTODESC(x.usrgrp_id, '', 'USRGRP', x.comp_no)  groupName,  "); 
        query.append("       x.user_no                              userNo,     "); 
        query.append("       x.user_name                            userName,   "); 
        query.append("       dbo.SFAIDTODESC(y.dept_id, '', 'DEPT', x.comp_no)      deptDesc,   "); 
        query.append("       y.emp_name                             empName,    "); 
        query.append("       dbo.SFACODE_TO_DESC(x.is_use, 'IS_USE', 'SYS', x.comp_no,'"+loginUser.getLangId()+"') isUse,      ");
        query.append("       dbo.SFACODE_TO_DESC(x.eqctg_type, 'EQCTG_TYPE', 'SYS', x.comp_no,'"+loginUser.getLangId()+"') mngEqCtgTypeDesc      ");
        query.append("FROM   TAUSER x LEFT OUTER JOIN TAEMP y                                   ");
        query.append("ON  x.emp_id  = y.emp_id                                  "); 
        query.append(this.getWhere(maUserCommonDTO,loginUser));
        query.append("ORDER by user_no                       			        ");
         
        return getJdbcTemplate().queryForList(query.toString());
    } 
    
    public int updateUsers(Map map)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("UPDATE TAUSER SET             ");
        query.append("       password        = ?    ");
        query.append("WHERE  1 = 1     ");
        query.append("  AND  user_id        = ?     ");
        
        Object[] objects = new Object[] {
        		CommonUtil.aesEncodeString(String.valueOf(map.get("userNo"))),
                String.valueOf(map.get("userId"))
        };
        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * Filter 조건
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maUserCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaUserCommonDTO maUserCommonDTO, User user)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        query.getAndQuery("x.comp_no", maUserCommonDTO.getFilterCompNo()); 
        if (!"".equals(maUserCommonDTO.getUserId()))
        {
            query.getAndQuery("x.user_id", maUserCommonDTO.getUserId());
            return query.toString();
        }
        
        // 권한 
        if(!"".equals(maUserCommonDTO.getFilterUsrGrpId()))
        {
            query.getAndQuery("x.usrgrp_id", maUserCommonDTO.getFilterUsrGrpId());
        }
        else if(!"".equals(maUserCommonDTO.getFilterUsrGrpName()))
        {
            query.append("AND x.usrgrp_id IN (SELECT a.usrgrp_id                ");
            query.append("                    FROM   TAUSRGRP a                 ");
            query.append("                    WHERE  1=1                        ");
            query.getLikeQuery("a.group_name", maUserCommonDTO.getFilterUsrGrpName());
            query.append("                    )                                 ");
        }

        // 계정명
        query.getLikeQuery("x.user_name",  maUserCommonDTO.getFilterUserName());
        
        // 부서
        query.getDeptLevelQuery("y.dept_id", maUserCommonDTO.getFilterDeptId(), maUserCommonDTO.getFilterDeptDesc(), maUserCommonDTO.getFilterCompNo());
        //관리 설비우형
        query.getSysCdQuery("x.eqctg_type", maUserCommonDTO.getFilterEqCtgTypeId(), maUserCommonDTO.getFilterEqCtgTypeDesc(), "EQCTG_TYPE", maUserCommonDTO.getFilterCompNo(),user.getLangId());
        // 로그인계정
        query.getLikeQuery("x.user_no",  maUserCommonDTO.getFilterUserNo());

        return query.toString();
    }
    
    /**
     * 사용자 삭제
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param compNo
     * @param userId
     * @return
     */
    public int deleteUser(MaUserListDTO maUserListDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("DELETE TAUSER                            ");
        query.append("WHERE  comp_no  = ?                      ");
        query.append("  AND  user_id  = ?                      ");

        Object[] objects = new Object[] {   
                loginUser.getCompNo(),
                maUserListDTO.getUserId()
                };
        
        return this.getJdbcTemplate().update(query.toString(), getObject(objects));
    }

	@Override
	public String findTotalCount(MaUserCommonDTO maUserCommonDTO, User user) {
		// TODO Auto-generated method stub
		return null;
	}
}