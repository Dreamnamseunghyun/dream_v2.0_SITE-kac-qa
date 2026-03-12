package dream.asset.categ.list.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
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
public class MaEqCatalogListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaEqCatalogListDAO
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
        QueryBuffer query = new QueryBuffer();
        String compNo = maEqCatalogCommonDTO.getCompNo();
        /*
        query.append("SELECT b.*, LEVEL LVL, MIN(level) OVER() MINLVL FROM (    ");
        query.append("SELECT                                                   	");
        query.append("       DISTINCT(x.eqctg_id)   AS id,                    	");
        query.append("       ''                     AS seqNo,                	");
        query.append("       ''                     AS isDelCheck,            	");
        query.append("       x.eqctg_id             AS eqCtgId,                	");
        query.append("       x.eqctg_no             AS eqCtgCode,            	");
        query.append("       SFACODE_TO_DESC(x.eqctg_type,'EQCTG_TYPE','SYS','"+compNo+"','"+loginUser.getLangId()+"')   eqCtgType,");
        query.append("       x.description          AS eqCtgDesc,            	");
        query.append("       x.full_desc            AS fullDesc,            	");
        query.append("       x.ord_no               AS ordNo,                	");
        query.append("      (SELECT COUNT(1)                                    ");
        query.append("       FROM   TAEQUIPMENT a                               ");
        query.append("       WHERE  a.comp_no = x.comp_no                       ");
        query.append("         AND  a.eq_status in ('R','S') --run , standby    ");
        query.append("         AND  a.eqctg_id = x.eqctg_id) AS eqCnt,          ");
        query.append("       x.is_use               AS isUse,                	");
        query.append("       x.p_eqctg_id           AS pEqCtgId                 ");
        query.append("    ,(SELECT a.description FROM TAEQCTG a             ");
        query.append("       WHERE a.comp_no=x.comp_no      ");
        query.append("       AND a.eqctg_id=x.p_eqctg_id)  peqCtgDesc       ");
        query.append("FROM   TAEQCTG x                                          ");
        query.append("WHERE  1=1                                            	");
        query.getStringEqualQuery("x.comp_no", compNo);
        query.append("START with  eqctg_id IN (SELECT a.eqctg_id FROM TAEQCTG a ");
        query.append("                         WHERE  1 = 1						");
        query.append(this.getWhere(maEqCatalogCommonDTO,loginUser)				 );
        query.append("                         )								");
        query.append("CONNECT BY PRIOR p_eqctg_id = eqctg_id     				");
        query.append(" ) b            											");
        query.append("WHERE 1 = 1      											");
        query.getAndQuery("eqCtgId", maEqCatalogCommonDTO.getEqCtgId());
        if(!"".equals(maEqCatalogCommonDTO.getFilterPeqCtgId()))
        {
            query.append(" START WITH pEqCtgId = '"+maEqCatalogCommonDTO.getFilterPeqCtgId()+"'");
        }
        else if(!"".equals(maEqCatalogCommonDTO.getFilterPeqCtgDesc()))
        {
            query.append(" START WITH pEqCtgId = (SELECT a.eqctg_id FROM  TAEQCTG a WHERE a.eqctg_id = x.p_eqctg_id AND a.full_desc like '%"+maEqCatalogCommonDTO.getFilterPeqCtgDesc()+"%' )  ");
        }
        else
        	query.append("START WITH pEqCtgId = 0");       

        query.append("CONNECT BY PRIOR eqCtgId = pEqCtgId                		");
        query.append("ORDER BY ordNo											");
        */
        
        query.append("SELECT                                                                ");
        query.append("      x.eqctg_id as id,                                               ");//TreeGrid 출력시 id 필수
        query.append("        '' isDelCheck,                                                ");
        query.append("        ''                            seqNo,                          ");
//        query.append("        x.description eqCtgDesc,                                      ");
        query.append("        x.full_desc eqCtgDesc,                                      ");
        query.append("      x.p_eqctg_id pEqCtgId,                                          ");
        query.append("        x.eqctg_id eqCtgId,                                           ");
        query.append("      level AS LVL,                                                                  ");
        query.append("      MIN(LEVEL) OVER( ORDER BY x.eqctg_id) as MINLVL                           ");
        query.append("FROM    TAEQCTG x                                                     ");
        query.append("WHERE 1=1                                                             ");
        query.getStringEqualQuery("x.comp_no", loginUser.getCompNo());
        if(maEqCatalogCommonDTO.getFilterEqCtgDesc() != null && !"".equals(maEqCatalogCommonDTO.getFilterEqCtgDesc()))
        {
            query.getLikeQuery("x.full_desc", maEqCatalogCommonDTO.getFilterEqCtgDesc());
        }
        query.append(" START WITH x.p_eqctg_id = '0'                                      ");
        query.append(" CONNECT BY PRIOR x.eqctg_id = x.p_eqctg_id                           ");
        query.append("ORDER BY x.eqctg_id");
        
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
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	query.append("DELETE FROM TAEQCTGASMB			");
    	query.append("WHERE eqctg_id	 = '"+id+"'		");
    	query.append("  AND comp_no	 = '"+compNo+"'		");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	query = new QueryBuffer();
    	
    	query.append("DELETE FROM TAEQCTGPART			");
    	query.append("WHERE eqctg_id	 = '"+id+"'		");
    	query.append("  AND comp_no	 = '"+compNo+"'		");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	query = new QueryBuffer();
    	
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
        QueryBuffer query = new QueryBuffer();
     // CommonDTO의 equipNo가 있는경우는 상세에서 수정 되어서 List의 한 Row만을 재조회
        if ("".equals(maEqCatalogCommonDTO.getEqCtgId()))
        {
            query.getLikeQuery("description", maEqCatalogCommonDTO.getFilterEqCtgDesc());
            
            //설비종류
            query.getSysCdQuery("eqctg_type", maEqCatalogCommonDTO.getEqTypeId(), maEqCatalogCommonDTO.getEqTypeDesc(),
            		"EQCTG_TYPE",maEqCatalogCommonDTO.getCompNo(),loginUser.getLangId());
        }
        
        return query.toString();
    }
}