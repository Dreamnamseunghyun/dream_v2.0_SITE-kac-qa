package dream.asset.loc.list.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.asset.loc.list.dao.MaEqLocDetailDAO;
import dream.asset.loc.list.dto.MaEqLocDetailDTO;

/**
 * 설비위치 - 상세
 * 
 * @author kim21017
 * @version $Id: MaEqLocDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 * @spring.bean id="maEqLocDetailDAOTarget"
 * @spring.txbn id="maEqLocDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaEqLocDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MaEqLocDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaEqLocDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param eqLocId
     * @param compNo
     * @return
     */
    public MaEqLocDetailDTO findDetail(String eqLocId, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT																				");
        query.append("		x.eqloc_id													AS eqLocId,			");
        query.append("		x.eqloc_no													AS eqLocNo,			");
        query.append("		DECODE(x.p_eqloc_id,'0','',x.p_eqloc_id) 					AS pEqLocId,		");
        query.append("		(SELECT full_desc																");
        query.append("		   FROM TAEQLOC 																");
        query.append("		  WHERE eqloc_id = x.p_eqloc_id													");
        query.append("		    AND comp_no  = x.comp_no)								AS pEqLocDesc,		");
/*        query.append("		ctctr_id 													AS ctCtrId,			");
        query.append("		(SELECT description																");
        query.append("		   FROM TACTCTR 																");
        query.append("		  WHERE ctctr_id = x.ctctr_id													");
        query.append("		    AND comp_no  = x.comp_no)								AS ctctrDesc,		");*/
        query.append("		mes_line_id 												AS mesLineId,		");
        query.append("		(SELECT mes_line_name															");
        query.append("		   FROM TAMESLINE 																");
        query.append("		  WHERE mes_line_id = x.mes_line_id												");
        query.append("		    AND comp_no  = x.comp_no)								AS mesLineDesc,		");
        query.append("		x.description												AS eqLocDesc,		");
        query.append("		x.eqloc_lvl_type											AS levelType,		");
        query.append("		SFACODE_TO_DESC(x.eqloc_lvl_type,'EQLOC_LVL_TYPE','SYS','','"+user.getLangId()+"')	AS levelTypeDesc,	");
        query.append("		x.airport_code												AS airportCode,			");
        query.append("		SFACODE_TO_DESC(x.airport_code,'AIRPORT_CODE','SYS','','"+user.getLangId()+"')	AS airportCodeDesc,	");
        query.append("       x.ord_no													AS ordNo,			");
        query.append("       x.is_use													AS isUse,			");
        query.append("       x.is_operation										    	AS isOperation,   	");
        query.append("       x.is_kpi													AS isKpi,			");
        query.append("       x.dtime													AS dayRunTime,		");
        query.append("       x.ntime													AS nightRunTime,	");
        query.append("       x.etime													AS extraRunTime,	");
        query.append("       x.remark													AS remark			");
        query.append("FROM   TAEQLOC x																		");
        query.append("WHERE  1=1																			");
        query.append("  AND  x.eqloc_id = ?																	");
        query.append("  AND  x.comp_no  = ?																	");

        Object[] objects = new Object[] {
        		eqLocId,
        		user.getCompNo()
    	};
        
        MaEqLocDetailDTO maEqLocDetailDTO = 
        		(MaEqLocDetailDTO)getJdbcTemplate().query(query.toString(),objects, new MwareExtractor(new MaEqLocDetailDTO()));
        
        return maEqLocDetailDTO;
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaEqLocDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqLocDetailDTO
     * @return
     */
    public int insertDetail(MaEqLocDetailDTO maEqLocDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	String pEqLocId = maEqLocDetailDTO.getPeqLocId();
    	if("".equals(pEqLocId)){
    		pEqLocId = "0";
    	}

    	query.append("INSERT INTO TAEQLOC									");
    	query.append("	(comp_no,		eqloc_id,			eqloc_no,		");
    	query.append("	 description,	p_eqloc_id,			eqloc_lvl_type,	");
    	query.append("	 ord_no,		is_use,				airport_code,	");
    	query.append("	 ctctr_id,		mes_line_id,        is_operation,	");
    	query.append("	 is_kpi,        remark,dtime,ntime,etime           	");
    	query.append("	)	VALUES											");
    	query.append("	(?,				?,					?,				");
    	query.append("	 ?,				?,					?,				");
    	query.append("	 ?,				?,					?,				");
    	query.append("	 ?,				?,                  ?,				");
    	query.append("	 ?,             ?, ?,?,?               				");
    	query.append("	)													");
    	
    	Object[] objects = new Object[] {
    			maEqLocDetailDTO.getCompNo(),
    			maEqLocDetailDTO.getEqLocId(),
    			maEqLocDetailDTO.getEqLocNo(),
    			maEqLocDetailDTO.getEqLocDesc(),
    			pEqLocId,
    			maEqLocDetailDTO.getLevelType(),
    			maEqLocDetailDTO.getOrdNo(),
    			maEqLocDetailDTO.getIsUse(),
    			maEqLocDetailDTO.getAirportCode(),
    			maEqLocDetailDTO.getCtCtrId(),
    			maEqLocDetailDTO.getMesLineId(),
    			maEqLocDetailDTO.getIsOperation(),
    			maEqLocDetailDTO.getIsKpi(),
    			maEqLocDetailDTO.getRemark(),
    			maEqLocDetailDTO.getDayRunTime(),
    			maEqLocDetailDTO.getNightRunTime(),
    			maEqLocDetailDTO.getExtraRunTime()
    	};
    	rtnValue = this.getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
    public int insertLevelNDetail(MaEqLocDetailDTO maEqLocDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("update TAEQLOC a set a.IS_LOWEST_LVL = 'N'                        ");
    	query.append("where 1=1                                                         ");
    	query.append("    and a.comp_no = '"+maEqLocDetailDTO.getCompNo()+"'            ");
    	query.append("    and a.eqloc_id in (select b.eqloc_id                          ");
    	query.append("                            from taeqloc b                        ");
    	query.append("                            where 1=1                             ");
    	query.append("                            start with b.eqloc_id = "+maEqLocDetailDTO.getEqLocId()+    "");
    	query.append("                            connect by prior b.p_eqloc_id = b.eqloc_id                   ");
    	query.append("                           )                                                             ");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());    
        return rtnValue;
    }
    
    public int insertLevelYDetail(MaEqLocDetailDTO maEqLocDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	//만약에 해다 값이 없다면
        query = new QueryBuffer();
        
        query.append("select a.eqloc_id                                            ");
        query.append("from TAEQLOC a                                                ");
        query.append("where 1=1                                                     ");
        query.append("    and a.comp_no = '"+maEqLocDetailDTO.getCompNo() + "'      ");
        query.append("start with a.p_eqloc_id = "+maEqLocDetailDTO.getEqLocId()+  " ");
        query.append("connect by prior a.eqloc_id = a.p_eqloc_id                    ");
        
        if (!QueryBuffer.haveData(getJdbcTemplate().queryForList(query.toString()))) {
        	
        	query = new QueryBuffer();
        	query.append("update TAEQLOC a set a.IS_LOWEST_LVL = 'Y'             ");
        	query.append("where 1=1                                              ");
        	query.append("    and a.comp_no = '"+maEqLocDetailDTO.getCompNo()+"' ");
        	query.append("    and a.eqloc_id = "+maEqLocDetailDTO.getEqLocId()+ "");
        	rtnValue = this.getJdbcTemplate().update(query.toString());
        }
        return rtnValue;
    }
    
    public int insertFullDescDetail(MaEqLocDetailDTO maEqLocDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
        int maxLvl = this.checkMaxEqCtgLvl(maEqLocDetailDTO);
        
        query.append("UPDATE TAEQLOC    SET                                             ");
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
    	
    	query.append("FROM (														");
    	query.append("		SELECT description,LEVEL lev 							");
    	query.append("		FROM TAEQLOC											");
    	query.append("		WHERE comp_no='"+maEqLocDetailDTO.getCompNo()+"'		");
    	query.append("		START WITH eqloc_id="+maEqLocDetailDTO.getEqLocId()+"	");
    	query.append("		CONNECT BY PRIOR  p_eqloc_id = eqloc_id					");
    	query.append("	)															");
    	query.append("),															");
    	query.append("lvl = (														");
    	query.append("		SELECT MAX(LEVEL) 										");
    	query.append("		FROM TAEQLOC											");
    	query.append("		WHERE comp_no='"+maEqLocDetailDTO.getCompNo()+"'		");
    	query.append("		START WITH eqloc_id="+maEqLocDetailDTO.getEqLocId()+"	");
    	query.append("		CONNECT BY PRIOR  p_eqloc_id = eqloc_id					");
    	query.append(")																");
    	query.append("WHERE eqloc_id = "+maEqLocDetailDTO.getEqLocId()+"			");
    	
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	return rtnValue;
    }
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaEqLocDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqLocDetailDTO
     * @return
     */
    public int updateDetail(MaEqLocDetailDTO maEqLocDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;

    	String pEqLocId = maEqLocDetailDTO.getPeqLocId();
    	if("".equals(pEqLocId)){
    		pEqLocId = "0";
    	}
    	
    	query.append("UPDATE TAEQLOC SET		");
    	query.append("	eqloc_no	= ?,		");
    	query.append("	description	= ?,		");
    	query.append("	p_eqloc_id	= ?,		");
    	query.append("	ord_no		= ?,		");
    	query.append("	is_use		= ?,		");
    	query.append("	ctctr_id	= ?,		");
    	query.append("	mes_line_id	= ?,		");
    	query.append("	plant		= ?,		");
    	query.append("	eqloc_lvl_type	= ?,	");
    	query.append("	is_operation	= ?,	");
    	query.append("	dtime	= ?,	        ");
    	query.append("	ntime	= ?,	        ");
    	query.append("	etime	= ?,	        ");
    	query.append("	is_kpi	= ?,	        ");
    	query.append("	remark	= ?		        ");
    	query.append("WHERE eqloc_id = ?		");
    	query.append("  AND comp_no  = ?		");
    	
    	Object[] objects = new Object[] {
    			maEqLocDetailDTO.getEqLocNo(),
    			maEqLocDetailDTO.getEqLocDesc(),
    			pEqLocId,
    			maEqLocDetailDTO.getOrdNo(),
    			maEqLocDetailDTO.getIsUse(),
    			maEqLocDetailDTO.getCtCtrId(),
    			maEqLocDetailDTO.getMesLineId(),
    			maEqLocDetailDTO.getPlant(),
    			maEqLocDetailDTO.getLevelType(),
    			maEqLocDetailDTO.getIsOperation(),
    			maEqLocDetailDTO.getDayRunTime(),
    			maEqLocDetailDTO.getNightRunTime(),
    			maEqLocDetailDTO.getExtraRunTime(),
    			maEqLocDetailDTO.getIsKpi(),
    			maEqLocDetailDTO.getRemark(),
    			maEqLocDetailDTO.getEqLocId(),
    			maEqLocDetailDTO.getCompNo()
    	};
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
    public int updateRunTime(MaEqLocDetailDTO maEqLocDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query = new QueryBuffer();
    	
    	query.append("DELETE FROM TALNWRKTIME x		");
    	query.append("WHERE 1=1						");
    	query.append("  AND x.wrk_date >= TO_CHAR(SYSDATE,'YYYYMMDD')	");
    	query.getAndNumKeyQuery("x.eqloc_id", maEqLocDetailDTO.getEqLocId());
    	query.getStringEqualQuery("x.comp_no", maEqLocDetailDTO.getCompNo());
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	query = new QueryBuffer();
        
        query.append("begin                                                 ");
        query.append("SP_MAKE_TALNWRKTIME('"+maEqLocDetailDTO.getCompNo()+"','"+user.getUserNo()+"'); ");
        query.append("end;                                                  ");
        
        this.getJdbcTemplate().execute(query.toString());
        
        return rtnValue;
    }
    
    private int checkMaxEqCtgLvl(MaEqLocDetailDTO maEqLocDetailDTO)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maEqLocDetailDTO.getCompNo();
        
        query.append("SELECT                            ");
        query.append("      MAX(lvl) AS maxLvl          ");
        query.append("FROM  TAEQLOC x                   ");
        query.append("WHERE 1=1                         ");
        query.getAndQuery("x.comp_no", compNo);

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return Integer.parseInt(QueryBuffer.listToString(resultList));
    }
}