package dream.asset.categ.list.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.asset.categ.list.dao.MaEqCatalogListDAO;
import dream.asset.categ.list.dto.MaEqCatalogCommonDTO;

/**
 * 설비종류 - 목록 dao
 * @author  kim21017
 * @version $Id: MaEqCatalogListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maEqCatalogListDAOTarget"
 * @spring.txbn id="maEqCatalogListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaEqCatalogListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaEqCatalogListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaEqCatalogListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqCatalogCommonDTO
     * @return List
     */
    public List findEqCatalogList(MaEqCatalogCommonDTO maEqCatalogCommonDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = maEqCatalogCommonDTO.getCompNo();
        
        query.append("SELECT                   								");
        query.append("       x.eqctg_id 			AS ID,        			");
        query.append("       ROW_NUMBER() OVER (ORDER BY y.lvl, x.ord_no) AS SEQNO,	");
        query.append("		 '' 					AS ISDELCHECK,			");
        query.append("       x.eqctg_id 			AS EQCTGID,        		");
        query.append("       x.eqctg_no 			AS EQCTGCODE,    		");
        query.append("       dbo.SFACODE_TO_DESC(x.eqctg_type,'EQCTG_TYPE','SYS','"+compNo+"','"+loginUser.getLangId()+"')   eqCtgType,");
        query.append("       x.description 			AS EQCTGDESC,    		");
        query.append("       x.full_desc 			AS FULLDESC,    		");
        query.append("       x.ord_no 				AS ORDNO,				");
        query.append("      (select count(*)                                            ");
        query.append("        from taequipment a                                        ");
        query.append("        where a.comp_no = x.comp_no                               ");
        query.append("            and a.eq_status in ('R','S') --run , standby          ");  // RUN[가동중], STANDBY[예비설비]
        query.append("            and a.eqctg_id = x.eqctg_id) AS EQCNT,                ");
        query.append("       x.is_use 				AS ISUSE,				");
        query.append("       x.p_eqctg_id 			AS PEQCTGID,			");
        query.append("       MIN(y.lvl) OVER() AS MINLVL,	                ");
        query.append("       y.lvl AS LEVEL									");
        query.append("FROM   TAEQCTG x          							");
        query.append("	    ,(SELECT * FROM dbo.SFAEQCTG_ALL('"+compNo+"','0')) y	");
        query.append("WHERE 1=1												");
        query.append("AND 	x.EQCTG_ID = y.EQCTG_ID							");
        query.getStringEqualQuery("x.comp_no", compNo);
        query.append(this.getWhere(maEqCatalogCommonDTO,loginUser));
        query.append("ORDER BY LEVEL, x.ord_no                              ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaEqCatalogListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteEqCatalog(String id, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	query.append("DELETE FROM TAEQCTGASMB			");
    	query.append("WHERE eqctg_id	 = '"+id+"'		");
    	query.append("  AND comp_no	 = '"+compNo+"'		");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	query = new QuerySqlBuffer();
    	
    	query.append("DELETE FROM TAEQCTGPART			");
    	query.append("WHERE eqctg_id	 = '"+id+"'		");
    	query.append("  AND comp_no	 = '"+compNo+"'		");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	query = new QuerySqlBuffer();
    	
    	query.append("DELETE FROM TAEQCTG				");
    	query.append("WHERE eqctg_id	 = '"+id+"'		");
    	query.append("  AND comp_no	 = '"+compNo+"'		");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaEqCatalogListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqCatalogCommonDTO
     * @return	
     * @throws Exception
     */
    private String getWhere(MaEqCatalogCommonDTO maEqCatalogCommonDTO,User loginUser)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
     // CommonDTO의 equipNo가 있는경우는 상세에서 수정 되어서 List의 한 Row만을 재조회
        if (!"".equals(maEqCatalogCommonDTO.getEqCtgId()))
        {
            query.getAndQuery("x.eqctg_id", maEqCatalogCommonDTO.getEqCtgId());
            return query.toString();
        }
        query.getLikeQuery("x.full_desc", maEqCatalogCommonDTO.getFilterEqCtgDesc());
        //상위종류
        query.getCodeLikeQuery("x.p_eqctg_id", "(SELECT a.full_desc FROM  TAEQCTG a WHERE a.eqctg_id = x.p_eqctg_id AND a.comp_no='"+maEqCatalogCommonDTO.getCompNo()+"')", 
        		maEqCatalogCommonDTO.getFilterPeqCtgId(), maEqCatalogCommonDTO.getFilterPeqCtgDesc());
        
        //설비종류
        query.getSysCdQuery("x.eqctg_type", maEqCatalogCommonDTO.getEqTypeId(), maEqCatalogCommonDTO.getEqTypeDesc(),
				"EQCTG_TYPE",maEqCatalogCommonDTO.getCompNo(),loginUser.getLangId());
        
        return query.toString();
    }
}