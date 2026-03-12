package dream.asset.categ.list.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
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
public class MaEqCatalogDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MaEqCatalogDetailDAO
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
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT															");
        query.append("       x.eqctg_id									AS eqCtgId,		");
        query.append("       x.eqctg_no 								AS eqCtgCode,	");
        query.append("       x.description								AS eqCtgDesc,	");
        query.append("       DECODE(x.p_eqctg_id,'0','',x.p_eqctg_id)	AS peqCtgId,	");
        query.append("       (SELECT full_desc											");
        query.append("          FROM TAEQCTG											");
        query.append("         WHERE comp_no =x.comp_no 								");
        query.append("           AND eqctg_id = x.p_eqctg_id )			AS peqCtgDesc,	");
        query.append("       x.eqctg_type							    AS eqTypeId,	");
        query.append("		 SFACODE_TO_DESC(x.eqctg_type,'EQCTG_TYPE','SYS','','"+loginUser.getLangId()+"')		AS eqTypeDesc,		");
        query.append("       x.eqctg_lvl_type					        AS eqctgLvlType,");
        query.append("		 SFACODE_TO_DESC(x.eqctg_lvl_type,'EQCTG_LVL_TYPE','SYS','','"+loginUser.getLangId()+"')		AS eqctgLvlTypeDesc,	");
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
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	String pEqCtgId = maEqCatalogDetailDTO.getPeqCtgId();
    	if("".equals(pEqCtgId)){
    		pEqCtgId = "0";
    	}
    	

    	query.append("INSERT INTO TAEQCTG							");
    	query.append("	(comp_no,		eqctg_id,		eqctg_no,	");
    	query.append("	 description,	p_eqctg_id,		ord_no,		");
    	query.append("	 is_use,		remark,         eqctg_type	");
    	query.append("	 ,eqctg_lvl_type							");
    	query.append("	)	VALUES									");
    	query.append("	(?,				?,				?,			");
    	query.append("	 ?,				?,				?,			");
    	query.append("	 ?,				?,				?,			");
    	query.append("	 ?											");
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
    			maEqCatalogDetailDTO.getEqTypeId(),
    			maEqCatalogDetailDTO.getEqctgLvlType()
    	};
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	
    	query = new QueryBuffer();
    	int maxLvl = this.checkMaxEqCtgLvl(maEqCatalogDetailDTO);
    	
    	query.append("UPDATE TAEQCTG	SET												");
    	query.append("full_desc = (														");
    	query.append("SELECT                                                            ");
    	
    	if(maxLvl > 1)
    	{
        	for(int i=maxLvl; i>=2; i--)
        	{
        	    query.append("min(decode(lev," + i + ",description||' > ',''))||");
        	}
    	}
    	query.append("		min(decode(lev,1,description,'')) a  						");
    	
    	query.append("FROM (															");
    	query.append("		SELECT description,LEVEL lev 								");
    	query.append("		FROM TAEQCTG												");
    	query.append("		WHERE comp_no='"+maEqCatalogDetailDTO.getCompNo()+"'		");
    	query.append("		START WITH eqctg_id="+maEqCatalogDetailDTO.getEqCtgId()+"	");
    	query.append("		CONNECT BY PRIOR  p_eqctg_id = eqctg_id						");
    	query.append("	)																");
    	query.append("),																");
    	query.append("lvl = (															");
    	query.append("		SELECT MAX(LEVEL) 											");
    	query.append("		FROM TAEQCTG												");
    	query.append("		WHERE comp_no='"+maEqCatalogDetailDTO.getCompNo()+"'		");
    	query.append("		START WITH eqctg_id="+maEqCatalogDetailDTO.getEqCtgId()+"	");
    	query.append("		CONNECT BY PRIOR  p_eqctg_id = eqctg_id						");
    	query.append(")																	");
    	query.append("WHERE eqctg_id = "+maEqCatalogDetailDTO.getEqCtgId()+"			");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	query = new QueryBuffer();
    	query.append("update TAEQCTG a set a.IS_LOWEST_LVL = 'N'                        ");
    	query.append("where 1=1                                                         ");
    	query.append("    and a.comp_no = '"+maEqCatalogDetailDTO.getCompNo()+"'            ");
    	query.append("    and a.eqctg_id in (select b.eqctg_id                          ");
    	query.append("                            from TAEQCTG b                        ");
    	query.append("                            where 1=1                             ");
    	query.append("                            start with b.eqctg_id = "+maEqCatalogDetailDTO.getEqCtgId()+    "");
    	query.append("                            connect by prior b.p_eqctg_id = b.eqctg_id                   ");
    	query.append("                           )                                                             ");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	//만약에 해다 값이 없다면
        query = new QueryBuffer();
        
        query.append("select a.eqctg_id                                            ");
        query.append("from TAEQCTG a                                                ");
        query.append("where 1=1                                                     ");
        query.append("    and a.comp_no = '"+maEqCatalogDetailDTO.getCompNo() + "'      ");
        query.append("start with a.p_eqctg_id = "+maEqCatalogDetailDTO.getEqCtgId()+  " ");
        query.append("connect by prior a.eqctg_id = a.p_eqctg_id                    ");
        
        if (!QueryBuffer.haveData(getJdbcTemplate().queryForList(query.toString()))) {
        	
        	query = new QueryBuffer();
        	query.append("update TAEQCTG a set a.IS_LOWEST_LVL = 'Y'             ");
        	query.append("where 1=1                                              ");
        	query.append("    and a.comp_no = '"+maEqCatalogDetailDTO.getCompNo()+"' ");
        	query.append("    and a.eqctg_id = "+maEqCatalogDetailDTO.getEqCtgId()+ "");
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
    	QueryBuffer query = new QueryBuffer();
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
    	query.append("	eqctg_lvl_type  = ?,	");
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
    			maEqCatalogDetailDTO.getEqctgLvlType(),
    			maEqCatalogDetailDTO.getIsUse(),
    			maEqCatalogDetailDTO.getEqCtgId(),
    			maEqCatalogDetailDTO.getCompNo()
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	
    	query = new QueryBuffer();
        int maxLvl = this.checkMaxEqCtgLvl(maEqCatalogDetailDTO);
        
        query.append("UPDATE TAEQCTG    SET                                             ");
        query.append("full_desc = (                                                     ");
        query.append("SELECT                                                            ");
        
        if(maxLvl > 1)
        {
            for(int i=maxLvl; i>=2; i--)
            {
                query.append("min(decode(lev," + i + ",description||' > ',''))||");
            }
        }
        query.append("      min(decode(lev,1,description,'')) a                         ");
        
    	query.append("FROM (															");
    	query.append("		SELECT description,LEVEL lev 								");
    	query.append("		FROM TAEQCTG												");
    	query.append("		WHERE comp_no='"+maEqCatalogDetailDTO.getCompNo()+"'		");
    	query.append("		START WITH eqctg_id="+maEqCatalogDetailDTO.getEqCtgId()+"	");
    	query.append("		CONNECT BY PRIOR  p_eqctg_id = eqctg_id						");
    	query.append("	)																");
    	query.append("),																");
    	query.append("lvl = (															");
    	query.append("		SELECT MAX(LEVEL) 											");
    	query.append("		FROM TAEQCTG												");
    	query.append("		WHERE comp_no='"+maEqCatalogDetailDTO.getCompNo()+"'		");
    	query.append("		START WITH eqctg_id="+maEqCatalogDetailDTO.getEqCtgId()+"	");
    	query.append("		CONNECT BY PRIOR  p_eqctg_id = eqctg_id						");
    	query.append(")																	");
    	query.append("WHERE eqctg_id = "+maEqCatalogDetailDTO.getEqCtgId()+"			");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	
    	query = new QueryBuffer();
    	query.append("update TAEQCTG a set a.IS_LOWEST_LVL = 'N'                        ");
    	query.append("where 1=1                                                         ");
    	query.append("    and a.comp_no = '"+maEqCatalogDetailDTO.getCompNo()+"'            ");
    	query.append("    and a.eqctg_id in (select b.eqctg_id                          ");
    	query.append("                            from TAEQCTG b                        ");
    	query.append("                            where 1=1                             ");
    	query.append("                            start with b.eqctg_id = "+maEqCatalogDetailDTO.getEqCtgId()+    "");
    	query.append("                            connect by prior b.p_eqctg_id = b.eqctg_id                   ");
    	query.append("                           )                                                             ");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	//만약에 해다 값이 없다면
        query = new QueryBuffer();
        
        query.append("select a.eqctg_id                                            ");
        query.append("from TAEQCTG a                                                ");
        query.append("where 1=1                                                     ");
        query.append("    and a.comp_no = '"+maEqCatalogDetailDTO.getCompNo() + "'      ");
        query.append("start with a.p_eqctg_id = "+maEqCatalogDetailDTO.getEqCtgId()+  " ");
        query.append("connect by prior a.eqctg_id = a.p_eqctg_id                    ");
        
        if (!QueryBuffer.haveData(getJdbcTemplate().queryForList(query.toString()))) {
        	
        	query = new QueryBuffer();
        	query.append("update TAEQCTG a set a.IS_LOWEST_LVL = 'Y'             ");
        	query.append("where 1=1                                              ");
        	query.append("    and a.comp_no = '"+maEqCatalogDetailDTO.getCompNo()+"' ");
        	query.append("    and a.eqctg_id = "+maEqCatalogDetailDTO.getEqCtgId()+ "");
        	rtnValue = this.getJdbcTemplate().update(query.toString());
        	
        }
        
    	return rtnValue;
    }
    
    private int checkMaxEqCtgLvl(MaEqCatalogDetailDTO maEqCatalogDetailDTO)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maEqCatalogDetailDTO.getCompNo();
        
        query.append("SELECT                            ");
        query.append("      MAX(lvl) AS maxLvl          ");
        query.append("FROM  TAEQCTG x                   ");
        query.append("WHERE 1=1                         ");
        query.getAndQuery("x.comp_no", compNo);

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return Integer.parseInt(QueryBuffer.listToString(resultList));
    }
}