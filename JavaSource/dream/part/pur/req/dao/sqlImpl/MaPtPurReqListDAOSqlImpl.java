package dream.part.pur.req.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;
import dream.part.pur.req.dao.MaPtPurReqListDAO;
import dream.part.pur.req.dto.MaPtReqCommonDTO;

/**
 * 부품수리 - 목록 dao
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maPtPurReqListDAOTarget"
 * @spring.txbn id="maPtPurReqListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPtPurReqListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaPtPurReqListDAO
{
    /**
     * grid find
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtReqCommonDTO
     * @return List
     */
    public List findList(MaPtReqCommonDTO maPtReqCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = maPtReqCommonDTO.getCompNo();
        
        query.append("SELECT ''                                             seqNo,          ");
        query.append("       ''                                             delColumn,      ");
        query.append("       x.comp_no                                      compNo,         ");
        query.append("       x.ptpnlist_no                          reqNo,      ");
        query.append("       x.part_id                              partNo,     ");
        query.append("       x.description                          partDesc,   ");
        query.append("       x.pt_size                              partSpec,   ");
        query.append("       x.rec_qty                              stockQty,   ");
        query.append("       dbo.SFACODE_TO_DESC(x.ptpnlist_status, 'PTPNLIST_STATUS', 'SYS', x.comp_no,'"+user.getLangId()+"') purstatus,    ");
        query.append("       dbo.SFAIDTODESC(x.dept_id, '', 'DEPT', x.comp_no)  reqDept,        "); 
        query.append("      (SELECT emp_name                                                        ");
        query.append("         FROM TAEMP                                                           ");
        query.append("        WHERE comp_no = x.comp_no                                             ");
        query.append("          AND emp_id = x.user_id)                                  enterBy,   ");
        query.getDate("x.req_date", "reqDate,");
        query.append("       x.remark                               remark,     ");
        query.append("       x.ptpnlist_id                          reqId       ");
        query.append("FROM   TAPTPNLIST x LEFT OUTER JOIN TAPARTS y             ");
        query.append("	 ON x.comp_no = y.comp_no   	                         ");
        query.append("  AND x.part_id = y.part_id	                            ");
        query.append("WHERE 1=1						                            ");
        query.append("  AND x.comp_no = '"+compNo+"'                            ");
        query.append(this.getWhere(maPtReqCommonDTO));
        query.append("ORDER BY x.ptpnlist_id                                ");
        
        return getJdbcTemplate().queryForList(query.toString());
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
    public String  findTotalCount(MaPtReqCommonDTO maPtReqCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = maPtReqCommonDTO.getCompNo();
        
        query.append("SELECT                                                ");
        query.append("      count(1)                                        ");
        query.append("FROM   TAPTPNLIST x, TAPARTS y                            ");
        query.append("WHERE x.comp_no = y.comp_no(+)                            ");
        query.append("  AND x.part_id = y.part_id(+)                            ");
        query.append("  AND x.comp_no = '"+compNo+"'                            ");
        query.append(this.getWhere(maPtReqCommonDTO));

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
    public int deleteList(String compNo, String ptPnListId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        int rtnValue  = 0;
        
        query = new QuerySqlBuffer();
        
        query.append("DELETE FROM TAPTPNLIST                          ");
        query.append("WHERE  comp_no          = '"+compNo+"'          ");
        query.append("  AND  ptpnlist_id  = '"+ptPnListId+"'  ");
        
        rtnValue = this.getJdbcTemplate().update(query.toString());

        return rtnValue;
    }
    
    /**
     * Filter 조건
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtReqCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaPtReqCommonDTO maPtReqCommonDTO)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        if (!"".equals(maPtReqCommonDTO.getReqId()))
        {
            query.getAndQuery("x.ptpnlist_id", maPtReqCommonDTO.getReqId());
            return query.toString();
        }
        
        //신청부서
        query.getDeptLevelQuery("x.dept_id", maPtReqCommonDTO.getFilterDeptId(),maPtReqCommonDTO.getFilterDeptDesc(), maPtReqCommonDTO.getCompNo());
        
        //신청일자
        String startDate = maPtReqCommonDTO.getFilterRegStartDate();
        String endDate = maPtReqCommonDTO.getFilterRegEndDate();
        query.getAndDateQuery("x.req_date", startDate, endDate);
        query.getAndDateQuery("x.rec_date", maPtReqCommonDTO.getFilterStartRecDate(), maPtReqCommonDTO.getFilterEndRecDate());
        
        //품번
        query.getAndQuery("x.part_id", maPtReqCommonDTO.getFilterPartNo());
        
        //품명
        query.getLikeQuery("y.full_desc", maPtReqCommonDTO.getFilterPartNameSize());
        
        //작성상태
        query.getAndQuery("x.ptpnlist_status", maPtReqCommonDTO.getInputStatus());
        
        //요청번호
        query.getAndQuery("x.ptpnlist_no", maPtReqCommonDTO.getFilterReqNo());
        
        //작성자
        query.getAndQuery("x.user_id", maPtReqCommonDTO.getFilterEnterId());


        return query.toString();
    }
}