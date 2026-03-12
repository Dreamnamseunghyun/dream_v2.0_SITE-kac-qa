package dream.part.rec.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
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
public class MaPtRecListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaPtRecListDAO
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
        QueryBuffer query = new QueryBuffer();
        String compNo = maPtRecCommonDTO.getCompNo();
        
        query.append("SELECT ''                                             seqNo,          ");
        query.append("       ''                                             isDelCheck,     ");
        query.append("       x.comp_no                                      compNo,         ");
        query.append("       x.prreclist_id                                 prRecListId,    ");
        query.append("       x.prreclist_no                                 prRecListNo,    ");
        query.append("       SFAIDTODESC(x.dept_id, '', 'DEPT', x.comp_no)  deptDesc,       "); 
        query.getDate("x.rec_date", "recDate,");
        query.append("       SFAIDTODESC(x.vendor_id, '', 'VENDOR', x.comp_no) vendorDesc,  "); 
        query.append("       x.prreclist_status                             prRecListStatus,");
        query.append("       SFACODE_TO_DESC(x.prreclist_status, 'PRRECLIST_STATUS', 'SYS', x.comp_no,'"+user.getLangId()+"') recStatusDesc, ");
        query.append("       y.part_no                                      partNo,         ");
        query.append("       y.description||', '||y.pt_size                 partNameSize,   ");
        query.append("       NVL(x.rec_qty, 0)                              recQty,         "); 
        query.append("       NVL(x.unit_price, 0)                           unitPrice,      "); 
        query.append("       NVL(x.tot_price, 0)                            totPrice,       ");
        query.append("       SFAIDTODESC(x.inspector, '', 'EMP', x.comp_no) inspectorName   ");  
        query.append("FROM   TAPTPRRECLIST x, TAPARTS y                           ");
        query.append("WHERE x.comp_no = y.comp_no(+)                            ");
        query.append("  AND x.part_id = y.part_id(+)                            ");
        query.append("  AND x.comp_no = '"+compNo+"'                            ");
        query.append(this.getWhere(maPtRecCommonDTO,user));
       
        
        query.getOrderByQuery("x.prreclist_id DESC", maPtRecCommonDTO.getOrderBy(), maPtRecCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maPtRecCommonDTO.getIsLoadMaxCount(),maPtRecCommonDTO.getFirstRow()));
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
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query = new QueryBuffer();
    	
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
        QueryBuffer query = new QueryBuffer();
      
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
        QueryBuffer query = new QueryBuffer();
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