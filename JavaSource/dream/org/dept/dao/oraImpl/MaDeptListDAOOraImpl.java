package dream.org.dept.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.org.dept.dao.MaDeptListDAO;
import dream.org.dept.dto.MaDeptCommonDTO;

/**
 * 보전부서 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="maDeptListDAOTarget"
 * @spring.txbn id="maDeptListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaDeptListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaDeptListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maDeptCommonDTO
     * @return List
     */
    public List findDeptList(MaDeptCommonDTO maDeptCommonDTO, User user)
    { 
        QueryBuffer query = new QueryBuffer();
       
        query.append("SELECT x.dept_id                              id,         ");
        query.append("       ''                                     seqNo,      ");
        query.append("       ''                                     isDelCheck, ");
        query.append("       x.comp_no                              compNo,     ");
        query.append("       x.dept_id                              deptId,     ");
        query.append("       x.dept_no                              deptNo,     ");
        query.append("       x.description                          description,");
        query.append("       x.p_dept_id                            pdeptId,    ");
        query.append("       SFAIDTODESC(x.p_dept_id, '', 'DEPT', x.comp_no)     pdeptDesc, "); 
        query.append("       (select count(*)                                            ");
        query.append("        from taequipment a                                        ");
        query.append("        where a.comp_no = x.comp_no                               ");
        query.append("            and a.eq_status in ('R','S') --run , standby          ");  // RUN[가동중], STANDBY[예비설비]
        query.append("            and a.dept_id = x.dept_id) as eqCnt,                 ");
        query.append("       x.ord_no                               ordNo,      ");
        query.append("       SFACODE_TO_DESC(x.is_use, 'IS_USE', 'SYS', x.comp_no,'"+user.getLangId()+"') isUse ,    ");
        query.append("       MIN(LEVEL) OVER(ORDER BY ord_no)    AS minLvl,    ");
        query.append("       LEVEL                                              ");
        query.append("FROM   TADEPT x                                           ");
    	query.append("WHERE  1=1                                                 ");
    	query.getStringEqualQuery("x.comp_no", maDeptCommonDTO.getCompNo());
    	query.append(this.getWhere(maDeptCommonDTO, user));
        query.append("START WITH p_dept_id = '0'                                ");
        query.append("CONNECT BY PRIOR dept_id = p_dept_id                      ");
//        query.append("ORDER SIBLINGS BY dept_no                                 ");
        
        return getJdbcTemplate().queryForList(query.toString());
    } 
    
    /**
     * Filter 조건
     * @author  ssong
     * @version $Id: $
     * @since   1.0
     * 
     * @param maDeptCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaDeptCommonDTO maDeptCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        query.getLikeQuery("x.dept_no", maDeptCommonDTO.getFilterDeptNo());
        query.getLikeQuery("x.description", maDeptCommonDTO.getFilterDescription());
        
        // 사용여부 
        query.getSysCdQuery("x.is_use", maDeptCommonDTO.getFilterIsUse(), maDeptCommonDTO.getFilterIsUseDesc(), "IS_USE", maDeptCommonDTO.getFilterCompNo(),user.getLangId());
        
        if(!"".equals(maDeptCommonDTO.getFilterPdeptId()))
        {
            query.getAndQuery("x.p_dept_id", maDeptCommonDTO.getFilterPdeptId());
        }
        else if(!"".equals(maDeptCommonDTO.getFilterPdeptDesc()))
        {
            query.append("AND x.p_dept_id IN (SELECT a.dept_id              ");
            query.append("                    FROM   TADEPT a               ");
            query.append("                    WHERE  1=1                    ");
            query.getLikeQuery("a.description", maDeptCommonDTO.getFilterPdeptDesc());
            query.append("                    )                             ");
        }
        
        return query.toString();
    }

    /**
     * 삭제
     * @author  ssong
     * @version $Id: $
     * @since   1.0
     * 
     * @param compNo
     * @param deptId
     * @return
     */
    public int deleteDept(String compNo, String deptId)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("DELETE TADEPT          ");
        query.append("WHERE  comp_no  = ?    ");
        query.append("  AND  dept_id  = ?    ");      
        
        Object[] objects = new Object[] {   
                compNo,
                deptId
                };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
}