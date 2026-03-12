package dream.asset.loc.time.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.asset.loc.time.dao.MaLineTimeDowDetailDAO;
import dream.asset.loc.time.dto.MaLineTimeCommonDTO;
import dream.asset.loc.time.dto.MaLineTimeDowDetailDTO;

/**
 * 요일별 설정 상세 dao
 * @author  kim21017
 * @version $Id: MaLineTimeDowDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maLineTimeDowDetailDAOTarget"
 * @spring.txbn id="maLineTimeDowDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaLineTimeDowDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MaLineTimeDowDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaLineTimeDowDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param eqLocId
     * @param eqLocDowRunId
     * @param compNo
     * @return
     */
    public MaLineTimeDowDetailDTO findDetail(String eqLocId, String eqLocDowRunId, User user)
    {
    	QueryBuffer query = new QueryBuffer();
        
		query.append("SELECT													");
        query.append("       x.eqloc_id			eqLocId,						");
        query.append("       x.eqlocdowrun_id	eqLocDowRunId,					");
        query.append("       x.dow				dow,							");
        query.append("		 SFACODE_TO_DESC(x.dow,'DOW','SYS','','"+user.getLangId()+"') dowDesc,		");
        query.append("       x.dtime			dayRunTime,						");
        query.append("       x.ntime			nightRunTime,					");
        query.append("       x.etime			extraRunTime,					");
        query.append("       x.is_use			isUse,							");
        query.append("       x.ord_no			ordNo							");
        query.append("FROM   TAEQLOCDOWRUN x									");
        query.append("WHERE	 1=1												");
        query.append("  AND	 x.eqlocdowrun_id 	= ?								");
        query.append("  AND  x.comp_no			= ?								");
    
        Object[] objects = new Object[] {
        		eqLocDowRunId,
        		user.getCompNo()
    	};
        MaLineTimeDowDetailDTO maLineTimeDowDetailDTO = 
        		(MaLineTimeDowDetailDTO)getJdbcTemplate().query(query.toString(),objects, new MwareExtractor(new MaLineTimeDowDetailDTO()));
        
        return maLineTimeDowDetailDTO;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaLineTimeDowDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maLineTimeDowDetailDTO
     * @param maLineTimeCommonDTO
     * @return
     */
    public int updateDetail(MaLineTimeDowDetailDTO maLineTimeDowDetailDTO, MaLineTimeCommonDTO maLineTimeCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAEQLOCDOWRUN SET		");
    	query.append("	dtime				= ?,	");
    	query.append("	ntime				= ?,	");
    	query.append("	etime				= ?,	");
    	query.append("	is_use				= ?,	");
    	query.append("	ord_no				= ?		");
    	query.append("WHERE eqlocdowrun_id	= ?		");
    	query.append("  AND comp_no			= ?		");
    	
    	Object[] objects = new Object[] {
    			maLineTimeDowDetailDTO.getDayRunTime(),
    			maLineTimeDowDetailDTO.getNightRunTime(),
    			maLineTimeDowDetailDTO.getExtraRunTime(),
    			maLineTimeDowDetailDTO.getIsUse(),
    			maLineTimeDowDetailDTO.getOrdNo(),
    			maLineTimeDowDetailDTO.getEqLocDowRunId(),
    			maLineTimeCommonDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaLineTimeDowDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maLineTimeDowDetailDTO
     * @param maLineTimeCommonDTO
     * @return
     */
    public int insertDetail(MaLineTimeDowDetailDTO maLineTimeDowDetailDTO, MaLineTimeCommonDTO maLineTimeCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAEQLOCDOWRUN				");
    	query.append("	(comp_no,		eqlocdowrun_id,		");
    	query.append("	 eqloc_id,		dow,				");
    	query.append("	 dtime,			ntime,				");
    	query.append("	 etime,			is_use,				");
    	query.append("	 ord_no								");
    	query.append("	)	VALUES							");
    	query.append("	(?,				?,					");
    	query.append("	 ?,				?,					");
    	query.append("	 ?,				?,					");
    	query.append("	 ?,				?,					");
    	query.append("	 ?									");
    	query.append("	)									");
    	
    	Object[] objects = new Object[] {
    			maLineTimeCommonDTO.getCompNo(),
    			maLineTimeDowDetailDTO.getEqLocDowRunId(),
    			maLineTimeCommonDTO.getEqLocId(),
    			maLineTimeDowDetailDTO.getDow(),
    			maLineTimeDowDetailDTO.getDayRunTime(),
    			maLineTimeDowDetailDTO.getNightRunTime(),
    			maLineTimeDowDetailDTO.getExtraRunTime(),
    			maLineTimeDowDetailDTO.getIsUse(),
    			maLineTimeDowDetailDTO.getOrdNo()
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    /**
     * 요일 중복 검사
     */
    public String validDay(MaLineTimeCommonDTO maLineTimeCommonDTO, MaLineTimeDowDetailDTO maLineTimeDowDetailDTO, User user){
    	QueryBuffer query = new QueryBuffer();
    	query.append("SELECT count(*) 				");
    	query.append("FROM TAEQLOCDOWRUN			");
    	query.append("WHERE 1=1						");
    	query.getStringEqualQuery("comp_no", user.getCompNo());
    	query.getStringEqualQuery("dow", maLineTimeDowDetailDTO.getDow());
    	query.getAndNumKeyQuery("eqloc_id", maLineTimeCommonDTO.getEqLocId());

    	return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
    public int deleteWrkTime(MaLineTimeCommonDTO maLineTimeCommonDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("DELETE FROM TALNWRKTIME x							");
    	query.append("WHERE 1=1											");
    	query.append("  AND x.wrk_date >= TO_CHAR(SYSDATE,'YYYYMMDD')	");
    	query.getAndNumKeyQuery("x.eqloc_id", maLineTimeCommonDTO.getEqLocId());
    	query.getStringEqualQuery("x.comp_no", user.getCompNo());
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
        
        return rtnValue;
    }
    public int execRunTime(User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query = new QueryBuffer();
        
        query.append("begin                                                 ");
        query.append("SP_MAKE_TALNWRKTIME('"+user.getCompNo()+"','"+user.getUserNo()+"'); ");
        query.append("end;                                                  ");
        
        this.getJdbcTemplate().execute(query.toString());
        
        return rtnValue;
        
    }
}