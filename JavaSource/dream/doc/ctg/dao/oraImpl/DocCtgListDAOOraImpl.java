package dream.doc.ctg.dao.oraImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.doc.ctg.dao.DocCtgListDAO;
import dream.doc.ctg.dto.DocCtgCommonDTO;

/**
 * 문서분류체계 - 목록 dao
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="docCtgListDAOTarget"
 * @spring.txbn id="docCtgListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class DocCtgListDAOOraImpl extends BaseJdbcDaoSupportOra implements DocCtgListDAO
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
    public List findList(DocCtgCommonDTO docCtgCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = docCtgCommonDTO.getCompNo();
        
        query.append("SELECT b.*, LEVEL LVL, MIN(level) OVER() MINLVL FROM (    		");
        query.append("SELECT                                                            ");
        query.append("        DISTINCT(docctg_id) AS ID,                                ");
        query.append("        ''                            seqNo,                      ");
        query.append("        '' isDelCheck,                                            ");
        query.append("        description,                                              ");
        query.append("        docctg_no docctgNo,                                       ");
        query.append("        is_use isUse,                                             ");
        query.append("        ord_no ordNo,                                             ");
        query.append("        docctg_id docctgId,                                       ");
        query.append("        p_docctg_id pDocctgId                                     ");
        query.append("FROM    TADOCCTG x                                                ");
        query.append("WHERE   1=1                                                       ");
        query.getStringEqualQuery("comp_no", compNo);
        query.append("START with  docctg_id IN (SELECT a.docctg_id FROM TADOCCTG a		");
        query.append("                         WHERE  1 = 1                     		");
        query.append(this.getWhere(docCtgCommonDTO));
        query.append("                         )                                		");
        query.append("CONNECT BY PRIOR p_docctg_id = docctg_id                    		");
        query.append(" ) b                                                      		");
        query.append("WHERE 1 = 1                                               		");
        query.getAndQuery("docctgId", docCtgCommonDTO.getDocctgId());
        
        if(!"".equals(docCtgCommonDTO.getpDocctgId()))
        {
            query.append(" START WITH pDocctgId = '"+docCtgCommonDTO.getpDocctgId()+"'");
        }
        else if(!"".equals(docCtgCommonDTO.getpDocctgDesc()))
        {
            query.append(" START WITH pDocctgId = (SELECT a.docctg_id FROM  TADOCCTG a WHERE a.docctg_id = x.p_docctg_id AND a.description like '%"+docCtgCommonDTO.getpDocctgDesc()+"%' )  ");
        }
        else
        {
        	query.append("START WITH pDocctgId = 0										");
        }
                   
        query.append("CONNECT BY PRIOR docctgId = pDocctgId								");
        query.append("ORDER BY pDocctgId, ordNo 										");
        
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
    public int deleteList(String compNo, String docctgId)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query = new QueryBuffer();
    	
    	query.append("DELETE FROM TADOCCTG			          ");
    	query.append("WHERE  docctg_id       = '"+docctgId+"'		  ");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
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
      
        if (!"".equals(docCtgCommonDTO.getDocctgId()))
        {
            query.getAndQuery("docctg_id", docCtgCommonDTO.getDocctgId());
            return query.toString();
        }
        
        query.getLikeQuery("description", docCtgCommonDTO.getDescription());

        return query.toString();
    }
}