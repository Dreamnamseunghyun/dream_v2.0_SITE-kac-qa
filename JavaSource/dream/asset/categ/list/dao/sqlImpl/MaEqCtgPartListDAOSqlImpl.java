package dream.asset.categ.list.dao.sqlImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.asset.categ.list.dao.MaEqCtgPartListDAO;

/**
 * 설비종류별 부품 목록 dao
 * @author  kim21017
 * @version $Id: MaEqCtgPartListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maEqCtgPartListDAOTarget"
 * @spring.txbn id="maEqCtgPartListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaEqCtgPartListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaEqCtgPartListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaEqCtgPartListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param eqCtgId
     * @param compNo
     * @return List
     */
    public List findPartList(String eqCtgId, String compNo)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT															");
        query.append("		''			 								seqNo,			");
        query.append("		'' 											isDelCheck,		");
        query.append("		x.eqctg_id 									eqCtgId,		");
        query.append("		x.eq_ctg_part_id 							eqCtgPartId,	");
        query.append("		(SELECT part_no												");
        query.append("		   FROM TAPARTS												");
        query.append("		  WHERE comp_no = x.comp_no									");
        query.append("		    AND part_id = x.part_id)				partNo,			");;
        query.append("		(SELECT description+', '+pt_size							");
        query.append("		   FROM TAPARTS												");
        query.append("		  WHERE comp_no = x.comp_no									");
        query.append("		    AND part_id = x.part_id)				partDesc,		");
        query.append("		(SELECT description											");
        query.append("		   FROM TAEQCTGASMB											");
        query.append("		  WHERE comp_no = x.comp_no									");
        query.append("		    AND eq_ctg_asmb_id = x.eq_ctg_asmb_id)	eqCtgAsmbDesc,	");
        query.append("		x.use_qty									useQty,			");
        query.append("		x.ord_no 									ordNo,			");
        query.append("		x.is_use 									isUse			");
        query.append("FROM   TAEQCTGPART x												");
        query.append("WHERE  1=1														");
        query.getAndNumKeyQuery("x.eqctg_id", eqCtgId);
        query.getStringEqualQuery("x.comp_no", compNo);
        query.append("ORDER BY x.ord_no													");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaEqCtgPartListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deletePartList(String id, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	String eqCtnPartId=id;
    	
    	query.append("DELETE FROM TAEQCTGPART							");
    	query.append("WHERE  eq_ctg_part_id 	= '"+eqCtnPartId+"'		");
    	query.append("  AND  comp_no		 	= '"+compNo+"'			");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
}