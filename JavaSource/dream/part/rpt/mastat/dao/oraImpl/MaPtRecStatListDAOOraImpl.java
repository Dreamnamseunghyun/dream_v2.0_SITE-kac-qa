package dream.part.rpt.mastat.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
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
public class MaPtRecStatListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaPtRecStatListDAO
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
        QueryBuffer query = new QueryBuffer();
        String compNo = maPtRecStatCommonDTO.getCompNo();
        
        query.append("SELECT                                                    ");
        query.getDate("x.rec_date", "recDate,");
        query.append("       SFAIDTODESC(x.dept_id, '', 'DEPT', x.comp_no) deptDesc,    ");
        query.append("       y.description              description,    ");
        query.append("       (SELECT                                               ");
        query.append("               pt.description                                 ");
        query.append("         FROM  TAPARTS pt                                     ");
        query.append("         WHERE 1=1                                            ");
        query.append("         AND   pt.comp_no = y.comp_no                         ");
        query.append("         AND   pt.part_id = y.p_part_id                       ");
        query.append("       )              AS parentPart,                           ");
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
        
        return getJdbcTemplate().queryForList(query.toString(maPtRecStatCommonDTO.getIsLoadMaxCount(), maPtRecStatCommonDTO.getFirstRow()));
    }
    
    public String findTotalCount(MaPtRecStatCommonDTO maPtRecStatCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                               ");
        query.append("      count(1)                                       ");
        query.append("FROM   TAPTPRRECLIST x, TAPARTS y                        ");
        query.append("WHERE x.comp_no = y.comp_no                              ");
        query.append("  AND x.part_id = y.part_id                              ");
        query.append("  AND x.prreclist_status = 'C'                           ");
        query.append("  AND x.comp_no = '"+compNo+"'                           ");
        query.getAndQuery("y.part_categ", "SPPT");
        query.append(this.getWhere(maPtRecStatCommonDTO));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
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
        QueryBuffer query = new QueryBuffer();
      
        // 부서
        query.getDeptLevelQuery("x.dept_id", maPtRecStatCommonDTO.getFilterDeptId(), maPtRecStatCommonDTO.getFilterDeptDesc(), maPtRecStatCommonDTO.getCompNo());
        
        //입고일자
        String startDate = maPtRecStatCommonDTO.getFilterRecStartDate();
        String endDate = maPtRecStatCommonDTO.getFilterRecEndDate();
        query.getAndDateQuery("x.rec_date", startDate, endDate);

        return query.toString();
    }
}