package dream.part.adj.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.part.adj.dao.MaPtFcRecListDAO;
import dream.part.adj.dto.MaPtFcRecCommonDTO;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;

/**
 * 무상입고 - 목록 dao
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maPtFcRecListDAOTarget"
 * @spring.txbn id="maPtFcRecListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPtFcRecListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaPtFcRecListDAO
{
    /**
     * grid find
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtFcRecCommonDTO
     * @return List
     */
    public List findList(MaPtFcRecCommonDTO maPtFcRecCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maPtFcRecCommonDTO.getCompNo();
        
        query.append("SELECT ''                                             seqNo,          ");
        query.append("       ''                                             isDelCheck,     ");
        query.append("       x.comp_no                                      compNo,         ");
        query.append("       x.fcreclist_id                                 fcRecListId,    ");
        query.append("       x.fcreclist_no                                 fcRecListNo,    ");
        query.append("       SFAIDTODESC(x.dept_id, '', 'DEPT', x.comp_no)  deptDesc,       "); 
//        query.getDate("x.rec_date", "recDate,");
        query.append("       x.rec_date                              recDate,");
        query.append("       x.fcreclist_status                             fcRecListStatus,");
        query.append("       SFACODE_TO_DESC(x.fcreclist_status, 'FCRECLIST_STATUS', 'SYS', x.comp_no,'"+user.getLangId()+"') recStatusDesc, ");
        query.append("       y.part_no                                      partNo,         ");
        query.append("       y.description||', '||y.pt_size                 partNameSize,   ");
        query.append("       (SELECT                                               ");
        query.append("               pt.description                                 ");
        query.append("         FROM  TAPARTS pt                                     ");
        query.append("         WHERE 1=1                                            ");
        query.append("         AND   pt.comp_no = y.comp_no                         ");
        query.append("         AND   pt.part_id = y.p_part_id                       ");
        query.append("       )              AS parentPart,                           ");
        query.append("       NVL(x.rec_qty, 0)                              recQty,         "); 
        query.append("       NVL(x.unit_price, 0)                           unitPrice,      "); 
        query.append("       NVL(x.tot_price, 0)                            totPrice        ");
        query.append("FROM   TAPTFCRECLIST x, TAPARTS y                                     ");
        query.append("WHERE x.comp_no = y.comp_no                                           ");
        query.append("  AND x.part_id = y.part_id                                           ");
        query.append("  AND x.comp_no = '"+compNo+"'                                        ");
        query.append(this.getWhere(maPtFcRecCommonDTO,user));
        
        query.getOrderByQuery(" x.fcreclist_id DESC", maPtFcRecCommonDTO.getOrderBy(), maPtFcRecCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maPtFcRecCommonDTO.getIsLoadMaxCount(),maPtFcRecCommonDTO.getFirstRow()));
    }
    
    
    
    /**
     * 페이징
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseCommonDTO
     * @param user
     * @return
     * @throws Exception
     */
    public String  findTotalCount(MaPtFcRecCommonDTO maPtFcRecCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maPtFcRecCommonDTO.getCompNo();
        
        query.append("SELECT                                                ");
        query.append("      count(1)                                        ");
        query.append("FROM   TAPTFCRECLIST x, TAPARTS y                                     ");
        query.append("WHERE x.comp_no = y.comp_no                                           ");
        query.append("  AND x.part_id = y.part_id                                           ");
        query.append("  AND x.comp_no = '"+compNo+"'                                        ");
        query.append(this.getWhere(maPtFcRecCommonDTO,user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }

    /**
     * delete
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteList(String compNo, String fcRecListId)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query = new QueryBuffer();
    	
    	query.append("DELETE FROM TAPTFCRECLIST		              ");
    	query.append("WHERE  comp_no       = '"+compNo+"'		  ");
    	query.append("  AND  fcreclist_id  = '"+fcRecListId+"'    ");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    
    /**
     * Filter 조건
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtFcRecCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaPtFcRecCommonDTO maPtFcRecCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
      
        if (!"".equals(maPtFcRecCommonDTO.getFcRecListId()))
        {
            query.getAndQuery("x.fcreclist_id", maPtFcRecCommonDTO.getFcRecListId());
            return query.toString();
        }
        //상태
        query.getSysCdQuery("x.fcreclist_status", maPtFcRecCommonDTO.getFcRecStatus(), maPtFcRecCommonDTO.getFcRecStatusDesc(), "FCRECLIST_STATUS", maPtFcRecCommonDTO.getCompNo(),user.getLangId());
          
        // 부서
          query.getDeptLevelQuery("x.dept_id", maPtFcRecCommonDTO.getFilterDeptId(), maPtFcRecCommonDTO.getFilterDeptDesc(), maPtFcRecCommonDTO.getCompNo());
        //part_no
          query.getCodeLikeQuery("y.part_id", "y.part_no", maPtFcRecCommonDTO.getFilterPartId(), maPtFcRecCommonDTO.getFilterPartDesc());
          
        //입고일자
        String startDate = maPtFcRecCommonDTO.getFilterRecStartDate();
        String endDate = maPtFcRecCommonDTO.getFilterRecEndDate();
        query.getAndDateQuery("x.rec_date", startDate, endDate);

        
        // 품명/규격
        query.getLikeQuery("y.full_desc", maPtFcRecCommonDTO.getFilterPartNameSize());
        
        //상태
        query.getAndQuery("x.fcreclist_status", maPtFcRecCommonDTO.getFcRecStatus());
        
        return query.toString();
    }
}