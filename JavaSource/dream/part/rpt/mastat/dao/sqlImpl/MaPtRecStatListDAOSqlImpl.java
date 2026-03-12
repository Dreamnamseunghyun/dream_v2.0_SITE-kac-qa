package dream.part.rpt.mastat.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.part.rpt.mastat.dao.MaPtRecStatListDAO;
import dream.part.rpt.mastat.dto.MaPtRecStatCommonDTO;

/**
 * 자재입고내역 - 목록 dao
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maPtRecStatListDAOTarget"
 * @spring.txbn id="maPtRecStatListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPtRecStatListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaPtRecStatListDAO
{
    /**
     * grid find
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtRecStatCommonDTO
     * @return List
     */
    public List findList(MaPtRecStatCommonDTO maPtRecStatCommonDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = maPtRecStatCommonDTO.getCompNo();
        
        query.append("SELECT                                                    ");
        query.getDate("x.rec_date", "recDate,");
        query.append("       dbo.SFAIDTODESC(x.dept_id, '', 'DEPT', x.comp_no) deptDesc,    ");
        query.append("       y.description              description,    ");
        query.append("       y.pt_size                  ptSize,         ");
        query.append("       y.maker                    maker,          ");
        query.append("       x.rec_qty                  recQty,         ");
        query.append("       x.unit_price               unitPrice,      ");
        query.append("       x.tot_price                totPrice        ");
        query.append("FROM   TAPTPRRECLIST x, TAPARTS y                        ");
        query.append("WHERE x.comp_no = y.comp_no                              ");
        query.append("  AND x.part_id = y.part_id                              ");
        query.append("  AND x.prreclist_status = 'C'                           ");
        query.append("  AND x.comp_no = '"+compNo+"'                           ");
        query.getAndQuery("y.part_categ", "SPPT");
        query.append(this.getWhere(maPtRecStatCommonDTO));
        query.append("ORDER BY x.rec_date DESC                                 ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtRecStatCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaPtRecStatCommonDTO maPtRecStatCommonDTO)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
      
        // 부서
        query.getDeptLevelQuery("x.dept_id", maPtRecStatCommonDTO.getFilterDeptId(), maPtRecStatCommonDTO.getFilterDeptDesc(), maPtRecStatCommonDTO.getCompNo());
        
        //입고일자
        String startDate = maPtRecStatCommonDTO.getFilterRecStartDate();
        String endDate = maPtRecStatCommonDTO.getFilterRecEndDate();
        query.getAndDateQuery("x.rec_date", startDate, endDate);

        return query.toString();
    }

    /* (non-Javadoc)
     * @see dream.part.rpt.mastat.dao.MaPtRecStatListDAO#findTotalCount(dream.part.rpt.mastat.dto.MaPtRecStatCommonDTO, common.bean.User)
     */
    @Override
    public String findTotalCount(MaPtRecStatCommonDTO maPtRecStatCommonDTO,
            User user)
    {
        // TODO Auto-generated method stub
        return null;
    }
}