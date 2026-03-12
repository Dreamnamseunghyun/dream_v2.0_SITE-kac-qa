package dream.asset.categ.list.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.asset.categ.list.dao.MaEqCtgAsmbListDAO;
import dream.asset.categ.list.dto.MaEqCatalogCommonDTO;
import dream.asset.categ.list.dto.MaEqCtgAsmbListDTO;

/**
 * 설비종류별 작업부위 목록 dao
 * @author  kim21017
 * @version $Id: MaEqCtgAsmbListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maEqCtgAsmbListDAOTarget"
 * @spring.txbn id="maEqCtgAsmbListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaEqCtgAsmbListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaEqCtgAsmbListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaEqCtgAsmbListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqCatalogCommonDTO
     * @param maEqCtgAsmbListDTO
     * @param loginUser
     * @return List
     */
    public List findAsmbList(MaEqCatalogCommonDTO maEqCatalogCommonDTO, MaEqCtgAsmbListDTO maEqCtgAsmbListDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT											");
        query.append("       '' 					seqNo,				");
        query.append("       '' isDelCheck,								");
        query.append("       x.eqctg_id 			eqCtgId,			");
        query.append("       x.eq_ctg_asmb_id 		eqCtgAsmbId,		");
        query.append("       x.description 			eqCtgAsmbDesc,		");
        query.append("       x.remark 				remark,				");
        query.append("       x.ord_no 				ordNo,				");
        query.append("       x.is_use 				isUse				");
        query.append("FROM   TAEQCTGASMB x								");
        query.append("WHERE  1=1					 					");
        query.append(this.getWhere(maEqCatalogCommonDTO,maEqCtgAsmbListDTO,loginUser));
        query.append("ORDER BY x.ord_no									");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    private String getWhere(MaEqCatalogCommonDTO maEqCatalogCommonDTO, MaEqCtgAsmbListDTO maEqCtgAsmbListDTO, User loginUser)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	query.getAndQuery("x.eqctg_id", maEqCatalogCommonDTO.getEqCtgId());
    	query.getAndQuery("x.comp_no", loginUser.getCompNo());
    	if (!"".equals(maEqCtgAsmbListDTO.getEqCtgAsmbId()))
        {
            query.getAndQuery("x.eq_ctg_asmb_id", maEqCtgAsmbListDTO.getEqCtgAsmbId());
            return query.toString();
        }
    	
    	return query.toString();
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaEqCtgAsmbListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int updateEqAsmbList(String id, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("update TAEQASMB set            ");
    	query.append("    eq_ctg_asmb_id = null      ");
    	query.append("    ,is_eqtype_asmb = 'N'      ");
    	query.append("where eq_ctg_asmb_id =  ?      ");
    	query.append("    and comp_no = ?            ");

    	
    	Object[] objects = new Object[] {
    			id
    			,compNo
    			
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaEqCtgAsmbListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteAsmbList(String id, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("DELETE FROM TAEQCTGASMB				");
    	query.append("WHERE  eq_ctg_asmb_id 	= ?		    ");
    	query.append("  AND  comp_no		 	= ?			");
    	
    	Object[] objects = new Object[] {
    			id
    			,compNo
    			
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
}