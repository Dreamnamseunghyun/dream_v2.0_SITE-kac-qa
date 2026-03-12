package dream.doc.ctg.dao.oraImpl;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.doc.ctg.dao.DocCtgLovDAO;
import dream.doc.ctg.dto.DocCtgCommonDTO;

/**
 * 문서분류체계 - 목록 dao
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="docCtgLovDAOTarget"
 * @spring.txbn id="docCtgLovDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class DocCtgLovDAOOraImpl extends BaseJdbcDaoSupportOra implements DocCtgLovDAO
{
    /**
     * grid find
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param docCtgCommonDTO
     * @return List
     */
    public List findList(DocCtgCommonDTO docCtgCommonDTO,Map<String,String> columnMap, Map<String,String> conditionMap )
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = docCtgCommonDTO.getCompNo();
        Map cols = new LinkedHashMap<String,String>();
        
        query.append("SELECT a.*, MIN(a.lvl) OVER(ORDER BY a.ordNo) AS MINLVL FROM (        		");
        query.append("SELECT                                                                		");
        query.append("       docctg_id,                                                      		");
        query.append("       p_docctg_id,                                                      		");
        query.append("       description,                                                      		");
        query.append("       docctg_no,                                                      		");
        query.append("       docctg_id AS ID                                                        ");
        query.append("        ,ROWNUM  seqNo                          								");
        query.append("        ,LEVEL      lvl                                                  		");
        query.append("        ,ord_no ordNo            												");
        query.append("FROM  TADOCCTG x																");
        query.append("WHERE 1 = 1																	");
        query.getAndQuery("comp_no", conditionMap);
        query.getAndQuery("is_use", conditionMap);
        query.append(this.getWhere(docCtgCommonDTO));
        
        if(!"".equals(docCtgCommonDTO.getpDocctgId()))
        {
        	query.append(" START WITH p_docctg_id = '"+docCtgCommonDTO.getpDocctgId()+"'");
        }
        else if(!"".equals(docCtgCommonDTO.getpDocctgDesc()))
        {
        	query.append(" START WITH p_docctg_id = (SELECT a.docctg_id FROM  TADOCCTG a WHERE a.docctg_id = x.p_docctg_id AND a.description like '%"+docCtgCommonDTO.getpDocctgDesc()+"%' )  ");
        }
        else
        {
        	query.append(" START WITH p_docctg_id = '0'                                     		 ");
        }
        
        query.append(" CONNECT BY PRIOR docctg_id = p_docctg_id                           			");
        query.append(" ) a        											");
//        query.append(" ORDER SIBLINGS BY ord_no) a        											");
        query.append(" ORDER BY p_docctg_id, seqNo       														");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param docCtgCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(DocCtgCommonDTO docCtgCommonDTO)
    {        
        QueryBuffer query = new QueryBuffer();

        query.getLikeQuery("description", docCtgCommonDTO.getDescription());

        return query.toString();
    }
}