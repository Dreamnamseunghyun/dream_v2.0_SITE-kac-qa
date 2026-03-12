package dream.asset.categ.list.dao.sqlImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import dream.asset.categ.list.dao.MaEqCatalogDetailDAO;
import dream.asset.categ.list.dto.MaEqCatalogDetailDTO;

/**
 * 설비종류 - 상세 dao
 * 
 * @author kim21017
 * @version $Id: MaEqCatalogDetailDAO.java,v 1.0 2015/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 * @spring.bean id="maEqCatalogDetailDAOTarget"
 * @spring.txbn id="maEqCatalogDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaEqCatalogDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaEqCatalogDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaEqCatalogDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param eqCtgId
     * @param compNo
     * @return
     */
    public MaEqCatalogDetailDTO findDetail(String eqCtgId, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT															");
        query.append("       x.eqctg_id									AS eqCtgId,		");
        query.append("       x.eqctg_no 								AS eqCtgCode,	");
        query.append("       x.description								AS eqCtgDesc,	");
        query.append("       CASE x.p_eqctg_id WHEN '0' 								");
        query.append("       THEN '' ELSE x.p_eqctg_id END 				AS peqCtgId,	");
        query.append("       (SELECT full_desc											");
        query.append("          FROM TAEQCTG											");
        query.append("         WHERE comp_no =x.comp_no 								");
        query.append("           AND eqctg_id = x.p_eqctg_id )			AS peqCtgDesc,	");
        query.append("       x.eqctg_type							    AS eqTypeId,	");
        query.append("		 dbo.SFACODE_TO_DESC(x.eqctg_type,'EQCTG_TYPE','SYS','','"+loginUser.getLangId()+"')		AS eqTypeDesc,		");
        query.append("       x.ord_no									AS ordNo,		");
        query.append("       x.remark									AS remark,		");
        query.append("       x.is_use									AS isUse		");
        query.append("FROM   TAEQCTG x													");
        query.append("WHERE  1=1														");
        query.append("  AND  x.eqctg_id  = ?											");
        query.append("  AND  x.comp_no	 = ?											");

        Object[] objects = new Object[] {
        		eqCtgId,
        		loginUser.getCompNo()
    	};
        
        MaEqCatalogDetailDTO maEqCatalogDetailDTO = 
        		(MaEqCatalogDetailDTO)getJdbcTemplate().query(query.toString(),objects, new MwareExtractor(new MaEqCatalogDetailDTO()));
        
        return maEqCatalogDetailDTO;
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaEqCatalogDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqCatalogDetailDTO
     * @return
     */
    public int insertDetail(MaEqCatalogDetailDTO maEqCatalogDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	String pEqCtgId = maEqCatalogDetailDTO.getPeqCtgId();
    	if("".equals(pEqCtgId)){
    		pEqCtgId = "0";
    	}
    	

    	query.append("INSERT INTO TAEQCTG							");
    	query.append("	(comp_no,		eqctg_id,		eqctg_no,	");
    	query.append("	 description,	p_eqctg_id,		ord_no,		");
    	query.append("	 is_use,		remark,         eqctg_type	");
    	query.append("	)	VALUES									");
    	query.append("	(?,				?,				?,			");
    	query.append("	 ?,				?,				?,			");
    	query.append("	 ?,				?,				?			");
    	query.append("	)											");
    	
    	Object[] objects = new Object[] {
    			maEqCatalogDetailDTO.getCompNo(),
    			maEqCatalogDetailDTO.getEqCtgId(),
    			maEqCatalogDetailDTO.getEqCtgCode(),
    			maEqCatalogDetailDTO.getEqCtgDesc(),
    			pEqCtgId,
    			maEqCatalogDetailDTO.getOrdNo(),
    			maEqCatalogDetailDTO.getIsUse(),
    			maEqCatalogDetailDTO.getRemark(),
    			maEqCatalogDetailDTO.getEqTypeId()
    	};
    	rtnValue = getJdbcTemplate().update(query.toString(), getObject(objects));
    	
    	query = new QuerySqlBuffer();
    	
    	query.append("UPDATE TAEQCTG	SET												");
    	query.append("full_desc = (														");
    	query.append("SELECT ISNULL(MIN(CASE lev WHEN 4 THEN description+' > ' END),'')+");
    	query.append("		 ISNULL(MIN(CASE lev WHEN 3 THEN description+' > ' END),'')+");
    	query.append("		 ISNULL(MIN(CASE lev WHEN 2 THEN description+' > ' END),'')+");
    	query.append("		 ISNULL(MIN(CASE lev WHEN 1 THEN description END),'') a  	");
    	query.append("FROM (															");
    	query.append("		SELECT x.description, x.lvl lev 							");
    	query.append("		FROM dbo.SFAEQCTG_PALL('"+maEqCatalogDetailDTO.getCompNo()+"','"+maEqCatalogDetailDTO.getEqCtgId()+"','') x	");
    	query.append("	) te																");
    	query.append("),																");
    	query.append("lvl = (															");
    	query.append("		SELECT MAX(y.lvl) 											");
    	query.append("		FROM dbo.SFAEQCTG_PALL('"+maEqCatalogDetailDTO.getCompNo()+"','"+maEqCatalogDetailDTO.getEqCtgId()+"','') y	");
    	query.append(")																	");
    	query.append("WHERE eqctg_id = "+maEqCatalogDetailDTO.getEqCtgId()+"			");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	query = new QuerySqlBuffer();
    	query.append("UPDATE TAEQCTG SET IS_LOWEST_LVL = 'N'                    ");
    	query.append("WHERE 1=1                                                 ");
    	query.append("AND 	comp_no = '"+maEqCatalogDetailDTO.getCompNo()+"'	");
    	query.append("AND 	eqctg_id in (                        				");
    	query.append("                   SELECT eqctg_id FROM dbo.SFAEQCTG_CALL('"+maEqCatalogDetailDTO.getCompNo()+"','"+maEqCatalogDetailDTO.getEqCtgId()+"','')	");
    	query.append("                  )                                       ");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	//만약에 해다 값이 없다면
        query = new QuerySqlBuffer();
        
        query.append("SELECT eqctg_id                                            ");
        query.append("FROM dbo.SFAEQCTG_ALL('"+maEqCatalogDetailDTO.getCompNo()+"','"+maEqCatalogDetailDTO.getEqCtgId()+"')	");
        
        if (!QuerySqlBuffer.haveData(getJdbcTemplate().queryForList(query.toString()))) {
        	
        	query = new QuerySqlBuffer();
        	query.append("UPDATE TAEQCTG SET IS_LOWEST_LVL = 'Y'             		");
        	query.append("WHERE 1=1                                              	");
        	query.append("AND 	comp_no = '"+maEqCatalogDetailDTO.getCompNo()+"' 	");
        	query.append("AND 	eqctg_id = "+maEqCatalogDetailDTO.getEqCtgId()+"	");
        	rtnValue = this.getJdbcTemplate().update(query.toString());
        	
        }
    	
    	return rtnValue;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaEqCatalogDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqCatalogDetailDTO
     * @return
     */
    public int updateDetail(MaEqCatalogDetailDTO maEqCatalogDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	String pEqCtgId = maEqCatalogDetailDTO.getPeqCtgId();
    	if("".equals(pEqCtgId)){
    		pEqCtgId = "0";
    	}
    	
    	query.append("UPDATE TAEQCTG SET		");
    	query.append("	eqctg_no		= ?,	");
    	query.append("	description		= ?,	");
    	query.append("	p_eqctg_id		= ?,	");
    	query.append("	eqctg_type		= ?,	");
    	query.append("	ord_no			= ?,	");
    	query.append("	remark			= ?,	");
    	query.append("	is_use			= ?		");
    	query.append("WHERE eqctg_id 	= ?		");
    	query.append("  AND comp_no		= ?		");
    	
    	Object[] objects = new Object[] {
    			maEqCatalogDetailDTO.getEqCtgCode(),
    			maEqCatalogDetailDTO.getEqCtgDesc(),
    			pEqCtgId,
    			maEqCatalogDetailDTO.getEqTypeId(),
    			maEqCatalogDetailDTO.getOrdNo(),
    			maEqCatalogDetailDTO.getRemark(),
    			maEqCatalogDetailDTO.getIsUse(),
    			maEqCatalogDetailDTO.getEqCtgId(),
    			maEqCatalogDetailDTO.getCompNo()
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), getObject(objects));
    	
    	query = new QuerySqlBuffer();
    	
    	query.append("UPDATE TAEQCTG	SET												");
    	query.append("full_desc = (														");
    	query.append("SELECT ISNULL(MIN(CASE lev WHEN 4 THEN description+' > ' END),'')+");
    	query.append("		 ISNULL(MIN(CASE lev WHEN 3 THEN description+' > ' END),'')+");
    	query.append("		 ISNULL(MIN(CASE lev WHEN 2 THEN description+' > ' END),'')+");
    	query.append("		 ISNULL(MIN(CASE lev WHEN 1 THEN description END),'') a  	");
    	query.append("FROM (															");
    	query.append("		SELECT x.description, x.lvl lev 							");
    	query.append("		FROM dbo.SFAEQCTG_PALL('"+maEqCatalogDetailDTO.getCompNo()+"','"+maEqCatalogDetailDTO.getEqCtgId()+"','') x	");
    	query.append("	) te															");
    	query.append("),																");
    	query.append("lvl = (															");
    	query.append("		SELECT MAX(y.lvl) 											");
    	query.append("		FROM dbo.SFAEQCTG_PALL('"+maEqCatalogDetailDTO.getCompNo()+"','"+maEqCatalogDetailDTO.getEqCtgId()+"','') y	");
    	query.append(")																	");
    	query.append("WHERE eqctg_id = "+maEqCatalogDetailDTO.getEqCtgId()+"			");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	query = new QuerySqlBuffer();
    	query.append("UPDATE TAEQCTG SET IS_LOWEST_LVL = 'N'                        	");
    	query.append("WHERE 1=1                                                         ");
    	query.append("AND 	comp_no = '"+maEqCatalogDetailDTO.getCompNo()+"'            ");
    	query.append("AND 	eqctg_id IN (                          						");
    	query.append("                  SELECT eqctg_id FROM dbo.SFAEQCTG_CALL('"+maEqCatalogDetailDTO.getCompNo()+"','"+maEqCatalogDetailDTO.getEqCtgId()+"','')	");
    	query.append("                  )                                               ");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	//만약에 해다 값이 없다면
        query = new QuerySqlBuffer();
        
        query.append("SELECT eqctg_id                                            ");
        query.append("FROM   dbo.SFAEQCTG_ALL('"+maEqCatalogDetailDTO.getCompNo() + "','"+maEqCatalogDetailDTO.getEqCtgId()+"') ");
        
        if (!QuerySqlBuffer.haveData(getJdbcTemplate().queryForList(query.toString()))) {
        	
        	query = new QuerySqlBuffer();
        	query.append("UPDATE TAEQCTG SET IS_LOWEST_LVL = 'Y'             		");
        	query.append("WHERE 1=1                                              	");
        	query.append("AND 	comp_no = '"+maEqCatalogDetailDTO.getCompNo()+"' 	");
        	query.append("AND 	eqctg_id = "+maEqCatalogDetailDTO.getEqCtgId()+"	");
        	rtnValue = this.getJdbcTemplate().update(query.toString());
        	
        }
        
    	return rtnValue;
    }
}