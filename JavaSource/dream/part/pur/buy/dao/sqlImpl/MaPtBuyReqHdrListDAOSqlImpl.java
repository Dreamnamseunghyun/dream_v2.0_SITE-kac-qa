package dream.part.pur.buy.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;
import dream.part.pur.buy.dao.MaPtBuyReqHdrListDAO;
import dream.part.pur.buy.dto.MaPtBuyReqHdrCommonDTO;

/**
 * 구매신청 dao
 * @author  kim21017
 * @version $Id: MaPtBuyReqHdrListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maPtBuyReqHdrListDAOTarget"
 * @spring.txbn id="maPtBuyReqHdrListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPtBuyReqHdrListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaPtBuyReqHdrListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaPtBuyReqHdrListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPtBuyReqHdrCommonDTO
     * @return List
     */
    public List findBuyList(MaPtBuyReqHdrCommonDTO maPtBuyReqHdrCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT                   								");
        query.append("       '' AS seqNo,									");
        query.append("       '' AS isDelCheck,								");
        query.append("       x.ptprlist_id AS ptprlistId,					");
        query.append("       x.ptprlist_no AS ptprlistNo,					");
        query.append("       x.description AS ptPrListDesc,					");
        query.append("		dbo.SFACODE_TO_DESC(x.ptprlist_status,'PTPRLIST_STATUS','SYS','','"+user.getLangId()+"') ptPrListStatus,	");
        query.append("       (SELECT description 							");
        query.append("          FROM TAVENDOR a								");
        query.append("         WHERE a.comp_no = x.comp_no					");
        query.append("           AND a.vendor_id = x.vendor_id) vendorDesc,	");
        query.append("       (SELECT description 							");
        query.append("          FROM TADEPT a								");
        query.append("         WHERE a.comp_no = x.comp_no					");
        query.append("           AND a.dept_id = x.dept_id) reqDept,		");
        query.append("       (SELECT user_name 								");
        query.append("          FROM TAUSER a								");
        query.append("         WHERE a.comp_no = x.comp_no					");
        query.append("           AND a.user_id = x.user_id) reqUser,		");
        query.getDate("x.req_date", "reqDate,");
        query.append("       x.remark AS remark								");
        query.append("FROM   TAPTPRLIST x        							");
        query.append("WHERE  1=1               								");
        query.append(this.getWhere(maPtBuyReqHdrCommonDTO, user));
        query.append("ORDER by x.ptprlist_no desc       					");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaPtBuyReqHdrListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPtBuyReqHdrCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaPtBuyReqHdrCommonDTO maPtBuyReqHdrCommonDTO, User user)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = maPtBuyReqHdrCommonDTO.getCompNo();
        
        query.getAndQuery("x.comp_no", compNo);
        if (!"".equals(maPtBuyReqHdrCommonDTO.getPtPrListId()))
        {
            query.getAndQuery("x.ptprlist_id", maPtBuyReqHdrCommonDTO.getPtPrListId());
            return query.toString();
        }
        query.getLikeQuery("x.description", maPtBuyReqHdrCommonDTO.getFilterPtPrListDesc());
        
        if(!"".equals(maPtBuyReqHdrCommonDTO.getFilterPartId())){
        	query.append("AND x.ptprlist_id IN (SELECT ptprlist_id FROM TAPTPRITEM WHERE comp_no = '"+compNo+"' AND part_id = '"+maPtBuyReqHdrCommonDTO.getFilterPartId()+"')");
        }else if(!"".equals(maPtBuyReqHdrCommonDTO.getFilterPartDesc())){
        	query.append("AND x.ptprlist_id IN (SELECT ptprlist_id FROM TAPTPRITEM WHERE comp_no = '"+compNo+"' AND part_id IN (SELECT part_id FROM TAPARTS WHERE comp_no='"+compNo+"' ");
        	query.append("				AND description like '%"+maPtBuyReqHdrCommonDTO.getFilterPartDesc()+"%'))");
        }
        
        query.getSysCdQuery("x.ptprlist_status", maPtBuyReqHdrCommonDTO.getFilterPtPrListStatusId(), maPtBuyReqHdrCommonDTO.getFilterPtPrListStatusDesc(), "PTPRLIST_STATUS", compNo, user.getLangId());
        query.getAndQuery("x.ptprlist_no", maPtBuyReqHdrCommonDTO.getFilterPtPrListNo());
        query.getAndDateQuery("x.req_date", maPtBuyReqHdrCommonDTO.getFilterStartReqDate(), maPtBuyReqHdrCommonDTO.getFilterEndReqDate());
        query.getCodeLikeQuery("x.user_id", "(SELECT a.user_name FROM TAUSER a WHERE a.user_id = x.user_id AND a.comp_no='"+compNo+"')", 
        		maPtBuyReqHdrCommonDTO.getFilterUserId(), maPtBuyReqHdrCommonDTO.getFilterUserDesc());
        query.getDeptLevelQuery("x.dept_id", maPtBuyReqHdrCommonDTO.getFilterDeptId(), maPtBuyReqHdrCommonDTO.getFilterDeptDesc(), compNo);
        // 품명/규격
        if(!"".equals(maPtBuyReqHdrCommonDTO.getFilterPtDescSize()))
        {
            query.append(" AND  x.ptprlist_id IN (SELECT ptprlist_id FROM TAPTPRITEM WHERE comp_no = '"+compNo+"' AND part_id IN (SELECT part_id FROM TAPARTS       ");
            query.append("                    WHERE  comp_no = x.comp_no        ");
            query.getLikeQuery("description", maPtBuyReqHdrCommonDTO.getFilterPtDescSize());
            query.append("                    UNION ALL");      
            query.append("                    SELECT part_id FROM TAPARTS       ");
            query.append("                    WHERE  comp_no = x.comp_no        ");
            query.getLikeQuery("pt_size", maPtBuyReqHdrCommonDTO.getFilterPtDescSize());
            query.append("                    ))                                 ");      
        }
        return query.toString();
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaPtBuyReqHdrListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @return
     */
    public int deleteBuy(String id, User user)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	query.append("DELETE FROM TAPTPRITEM					");
    	query.append("WHERE 1=1									");
    	query.getAndQuery("comp_no", user.getCompNo());
    	query.append("AND ptprlist_id IN (SELECT ptprlist_id FROM TAPTPRLIST WHERE comp_no = '"+user.getCompNo()+"'	");
    	query.append("AND ptprlist_status ='C'					");
    	query.append("AND user_id ="+user.getUserId()+")		");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	query = new QuerySqlBuffer();
    	
    	query.append("DELETE FROM TAPTPRLIST			");
    	query.append("WHERE ptprlist_id = '"+id+"'		");
    	query.getAndQuery("comp_no", user.getCompNo());
    	query.getAndQuery("ptprlist_status", "C");
    	query.getAndQuery("user_id",user.getUserId());
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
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
    public String  findTotalCount(MaPtBuyReqHdrCommonDTO maPtBuyReqHdrCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = maPtBuyReqHdrCommonDTO.getCompNo();
        
        query.append("SELECT                                               ");
        query.append("      count(1)                                       ");
        query.append("FROM   TAPTPRLIST x                                  ");
        query.append("WHERE  1=1                                           ");
        query.append(this.getWhere(maPtBuyReqHdrCommonDTO, user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }

	@Override
	public List findSapList(MaPtBuyReqHdrCommonDTO maPtBuyReqHdrCommonDTO, User user) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List getSapHeader(String[] id, int[] width, String[] value) {
		// TODO Auto-generated method stub
		return null;
	}
}