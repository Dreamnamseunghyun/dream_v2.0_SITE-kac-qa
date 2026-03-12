package dream.consult.program.page.dao.sqlImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.consult.program.page.dao.MaPgMngFieldListDAO;
import dream.consult.program.page.dto.MaPgMngCommonDTO;
import dream.consult.program.page.dto.MaPgMngFieldListDTO;

/**
 * 화면별 필드 목록 dao
 * @author  kim21017
 * @version $Id: MaPgMngFieldListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maPgMngFieldListDAOTarget"
 * @spring.txbn id="maPgMngFieldListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPgMngFieldListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaPgMngFieldListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaPgMngFieldListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPgMngCommonDTO
     * @param maPgMngFieldListDTO
     * @return List
     */
    public List findFieldList(MaPgMngCommonDTO maPgMngCommonDTO, MaPgMngFieldListDTO maPgMngFieldListDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT													");
        query.append("       '' seqNo,		 								    ");
        query.append("       '' isDelCheck,										");
        query.append("       x.page_id pageId,									");
        query.append("       x.pgfield_id pgFieldId,							");
        query.append("       x.field_id   fieldId,								");
        query.append("       x.description fieldDesc,							");
        query.append("       x.hidden_yn hiddenYn,								");
        query.append("       x.ord_no ordNo,									");
        query.append("       x.display_yn displayYn,							");
        query.append("       x.key_no keyNo,									");
        query.append("		 dbo.SFACODE_TO_DESC(x.field_option,'FIELD_OPTION','SYS','','"+maPgMngCommonDTO.getUserLang()+"')fieldOptionDesc,");
        query.append("       x.readonly_yn readonlyYn,                          ");
        query.append("       (SELECT key_name									");
        query.append("        FROM TALANG										");
        query.append("        WHERE key_no = x.key_no							");
        query.append("          AND key_type = x.key_type						");
        query.append("          AND lang = '"+maPgMngCommonDTO.getUserLang()+"'	");
        query.append("        ) keyName											");
        query.append("FROM   TAPGFIELD x										");
        query.append("WHERE  1=1												");
        query.append(this.getWhere(maPgMngCommonDTO,maPgMngFieldListDTO));
        query.append("ORDER BY x.ord_no											");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaPgMngFieldListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @return
     */
    public int deleteFieldList(String id)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	String pgFieldId=id;
    	
    	query.append("DELETE FROM TAPGFIELD						");
    	query.append("WHERE  pgfield_id = '"+pgFieldId+"'		");
    	
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(MaPgMngCommonDTO maPgMngCommonDTO, MaPgMngFieldListDTO maPgMngFieldListDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	query.getAndQuery("x.page_id", maPgMngCommonDTO.getPageId());
    	if (!"".equals(maPgMngFieldListDTO.getPgFieldId()))
        {
            query.getAndQuery("x.pgfield_id", maPgMngFieldListDTO.getPgFieldId());
            return query.toString();
        }
    	
    	return query.toString();
    }
}