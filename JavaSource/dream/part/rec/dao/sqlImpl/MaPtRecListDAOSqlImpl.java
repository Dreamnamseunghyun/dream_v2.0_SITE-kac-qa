package dream.part.rec.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;
import dream.part.rec.dao.MaPtRecListDAO;
import dream.part.rec.dto.MaPtRecCommonDTO;

/**
 * 구매입고 - 목록 dao
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maPtRecListDAOTarget"
 * @spring.txbn id="maPtRecListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPtRecListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaPtRecListDAO
{
    /**
     * grid find
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtRecCommonDTO
     * @return List
     */
    public List findList(MaPtRecCommonDTO maPtRecCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = maPtRecCommonDTO.getCompNo();
        
        query.append("SELECT ''                                             	seqNo,          ");
        query.append("       ''                                             	isDelCheck,     ");
        query.append("       x.comp_no                                      	compNo,         ");
        query.append("       x.prreclist_id                                 	prRecListId,    ");
        query.append("       x.prreclist_no                                 	prRecListNo,    ");
        query.append("       dbo.SFAIDTODESC(x.dept_id, '', 'DEPT', x.comp_no)  deptDesc,       "); 
        query.getDate("x.rec_date", "recDate,");
        query.append("       dbo.SFAIDTODESC(x.vendor_id, '', 'VENDOR', x.comp_no) vendorDesc,  "); 
        query.append("       x.prreclist_status                             	prRecListStatus,");
        query.append("       dbo.SFACODE_TO_DESC(x.prreclist_status, 'PRRECLIST_STATUS', 'SYS', x.comp_no,'"+user.getLangId()+"') recStatusDesc, ");
        query.append("       y.part_no                                      	partNo,         ");
        query.append("       y.description+', '+y.pt_size                 	   	partNameSize,   ");
        query.append("       ISNULL(x.rec_qty, 0)                              	recQty,         "); 
        query.append("       ISNULL(x.unit_price, 0)                           	unitPrice,      "); 
        query.append("       ISNULL(x.tot_price, 0)                            	totPrice,       ");
        query.append("       dbo.SFAIDTODESC(x.inspector, '', 'EMP', x.comp_no) inspectorName	");  
        query.append("FROM   TAPTPRRECLIST x LEFT OUTER JOIN TAPARTS y                          ");
        query.append("		ON x.comp_no = y.comp_no                            				");
        query.append("  	AND x.part_id = y.part_id                            				");
        query.append("WHERE 1=1                            										");
        query.append("  AND x.comp_no = '"+compNo+"'                            				");
        query.append(this.getWhere(maPtRecCommonDTO,user));
        query.append("ORDER BY x.prreclist_id DESC                              				");
        
        return getJdbcTemplate().queryForList(query.toString());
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
    public int deleteList(String compNo, String prRecListId)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	query = new QuerySqlBuffer();
    	
    	query.append("DELETE FROM TAPTPRRECLIST		              ");
    	query.append("WHERE  comp_no       = '"+compNo+"'		  ");
    	query.append("  AND  prreclist_id  = '"+prRecListId+"'    ");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    
    /**
     * Filter 조건
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtRecCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaPtRecCommonDTO maPtRecCommonDTO,User user)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
      
        if (!"".equals(maPtRecCommonDTO.getPrRecListId()))
        {
            query.getAndQuery("x.prreclist_id", maPtRecCommonDTO.getPrRecListId());
            return query.toString();
        }
        query.getAndQuery("y.part_categ", "SPPT");
        //상태
        query.getSysCdQuery("x.prreclist_status", maPtRecCommonDTO.getPrRecStatus(), maPtRecCommonDTO.getPrRecStatusDesc(), "PRRECLIST_STATUS", maPtRecCommonDTO.getCompNo(),user.getLangId());
          
        // 부서
          query.getDeptLevelQuery("x.dept_id", maPtRecCommonDTO.getFilterDeptId(), maPtRecCommonDTO.getFilterDeptDesc(), maPtRecCommonDTO.getCompNo());
        
        //입고일자
        String startDate = maPtRecCommonDTO.getFilterRecStartDate();
        String endDate = maPtRecCommonDTO.getFilterRecEndDate();
        query.getAndDateQuery("x.rec_date", startDate, endDate);

        
        // 검수자
        if(!"".equals(maPtRecCommonDTO.getFilterInspector()))
        {
            query.getAndQuery("x.inspector", maPtRecCommonDTO.getFilterInspector());
        }
        else if(!"".equals(maPtRecCommonDTO.getFilterInspectorName()))
        {
            query.append(" AND  x.inspector IN (SELECT emp_id FROM TAEMP        ");
            query.append("                      WHERE  comp_no = x.comp_no      ");
            query.getLikeQuery("emp_name", maPtRecCommonDTO.getFilterInspectorName());
            query.append("					   )						        ");
        }
        
        // 품명/규격
        query.getLikeQuery("y.full_desc", maPtRecCommonDTO.getFilterPartNameSize());
        
        // 거래처
        if(!"".equals(maPtRecCommonDTO.getFilterDeptId()))
        {
            query.getAndQuery("x.vendor_id", maPtRecCommonDTO.getFilterVendorId());
        }
        else if(!"".equals(maPtRecCommonDTO.getFilterVendorDesc()))
        {
            query.append(" AND  x.vendor_id IN (SELECT vendor_id FROM TAVENDOR  ");
            query.append("                    WHERE  comp_no = x.comp_no        ");
            query.getLikeQuery("description", maPtRecCommonDTO.getFilterVendorDesc());
            query.append("                     )                                ");
        }
        //상태
        query.getAndQuery("x.prreclist_status", maPtRecCommonDTO.getPrRecStatus());
        
        return query.toString();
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
    public String  findTotalCount(MaPtRecCommonDTO maPtRecCommonDTO,User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = maPtRecCommonDTO.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      count(1)                                            ");
        query.append("FROM   TAPTPRRECLIST x, TAPARTS y                         ");
        query.append("WHERE x.comp_no = y.comp_no(+)                            ");
        query.append("  AND x.part_id = y.part_id(+)                            ");
        query.append("  AND x.comp_no = '"+compNo+"'                            ");
        query.append(this.getWhere(maPtRecCommonDTO,user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
}