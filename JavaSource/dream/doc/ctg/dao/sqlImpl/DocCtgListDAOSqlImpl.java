package dream.doc.ctg.dao.sqlImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;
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
public class DocCtgListDAOSqlImpl extends BaseJdbcDaoSupportSql implements DocCtgListDAO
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
        
        query.append("SELECT b.*, LEVEL LVL, MIN(level) OVER() MINLVL FROM (    ");
        query.append("SELECT                                                                ");
        query.append("      DISTINCT(docctg_id) AS ID,                                                 ");
        query.append("        ''                            seqNo,                          ");
        query.append("        '' isDelCheck,                                                    ");
        query.append("        description,                                                          ");
        query.append("        docctg_no docctgNo,                                                   ");
        query.append("        is_use isUse,                                                         ");
        query.append("        ord_no ordNo,                                                         ");
        query.append("        docctg_id docctgId,                                                   ");
        query.append("        p_docctg_id pDocctgId                                                ");
        query.append("FROM    TADOCCTG x                                                     ");
        query.append("WHERE 1=1                                                         ");
        query.getStringEqualQuery("comp_no", compNo);
        query.append("START with  docctg_id IN (SELECT a.docctg_id FROM TADOCCTG a ");
        query.append("                         WHERE  1 = 1                     ");
        query.append(this.getWhere(docCtgCommonDTO)               );
        query.append("                         )                                ");
        query.append("CONNECT BY PRIOR p_docctg_id = docctg_id                    ");
        query.append(" ) b                                                      ");
        query.append("WHERE 1 = 1                                               ");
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
            query.append("START WITH pDocctgId = 0");       
        query.append("CONNECT BY PRIOR docctgId = pDocctgId                       ");
        query.append("ORDER BY ordNo                                            ");
        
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
    public int deleteList(String compNo, String wcodeId)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	query = new QuerySqlBuffer();
    	
    	query.append("DELETE FROM TAWAREHOUSE			          ");
    	query.append("WHERE  wcode_id       = '"+wcodeId+"'		  ");
    	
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
        QuerySqlBuffer query = new QuerySqlBuffer();
      
//        if (!"".equals(docCtgCommonDTO.getWcodeId()))
//        {
//            query.getAndQuery("wcode_id", docCtgCommonDTO.getWcodeId());
//            return query.toString();
//        }
//        
//        query.getCodeLikeQuery("wcode_id", "wname", docCtgCommonDTO.getFilterWcodeId(), docCtgCommonDTO.getFilterWname());
        
        return query.toString();
    }
}