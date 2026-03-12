package dream.part.list.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.part.list.dao.MaPtMstrUsedDeptListDAO;
import dream.part.list.dto.MaPtMstrCommonDTO;
import dream.part.list.dto.MaPtMstrUsedDeptListDTO;

/**
 * 부품사용부서 목록 dao
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maPtMstrUsedDeptListDAOTarget"
 * @spring.txbn id="maPtMstrUsedDeptListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPtMstrUsedDeptListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaPtMstrUsedDeptListDAO
{
    /**
     * grid find
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtMstrCommonDTO
     * @param loginUser
     * @return List
     */
    public List findList(MaPtMstrCommonDTO maPtMstrCommonDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT											        ");
        query.append("       ''                             seqNo,		        ");
        query.append("       ''                             isDelCheck,         ");
        query.append("       x.comp_no                      compNo,	            ");
        query.append("       x.ptuseddept_id                ptUsedDeptId,       ");
        query.append("       x.part_id                      partId,             ");
        query.append("       x.dept_id                      deptId,             ");
        query.append("       y.dept_no                      deptNo,             ");
        query.append("       dbo.SFAIDTODESC(x.dept_id, '', 'DEPT', x.comp_no) deptDesc "); 
        query.append("FROM   TAPTUSEDDEPT x, TADEPT y                           ");
        query.append("WHERE  x.comp_no = y.comp_no                              ");
        query.append("  AND  x.dept_id = y.dept_id                              ");
        query.append(this.getWhere(maPtMstrCommonDTO,loginUser));
        query.append("ORDER BY x.ptuseddept_id                                  ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param compNo
     * @param eqPartId
     * @return
     */
    public int deleteList(MaPtMstrUsedDeptListDTO maPtMstrUsedDeptListDTO, User loginUser)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("DELETE FROM TAPTUSEDDEPT                                   ");
    	query.append("WHERE  comp_no       = '"+loginUser.getCompNo()+"'         ");
    	query.append("  AND  ptuseddept_id = '"+maPtMstrUsedDeptListDTO.getPtUsedDeptId()+"' ");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(MaPtMstrCommonDTO maPtMstrCommonDTO, User loginUser)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	query.getAndQuery("x.part_id", maPtMstrCommonDTO.getPartId());
    	query.getAndQuery("x.comp_no", loginUser.getCompNo());
    	if (!"".equals(maPtMstrCommonDTO.getPtUsedDeptId()))
        {
            query.getAndQuery("x.ptuseddept_id", maPtMstrCommonDTO.getPtUsedDeptId());
            return query.toString();
        }
    	
    	return query.toString();
    }
    
}