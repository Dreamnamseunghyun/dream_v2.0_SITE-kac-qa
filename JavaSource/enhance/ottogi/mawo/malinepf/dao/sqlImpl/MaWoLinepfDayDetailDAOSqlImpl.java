package enhance.ottogi.mawo.malinepf.dao.sqlImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import enhance.ottogi.mawo.malinepf.dao.MaWoLinepfDayDetailDAO;
import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfCommonDTO;
import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfDayDetailDTO;

/**
 * 라인작동내역 일별 상세 dao
 * @author  kim21017
 * @version $Id: MaWoLinepfDayDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maWoLinepfDayDetailDAOTarget"
 * @spring.txbn id="maWoLinepfDayDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaWoLinepfDayDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaWoLinepfDayDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaWoLinepfDayDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param wkOrId
     * @param woCraftId
     * @param compNo
     * @return
     */
	public MaWoLinepfDayDetailDTO findDetail(MaWoLinepfCommonDTO maWoLinepfCommonDTO, User user) 
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	String lang = user.getLangId();

        query.append("SELECT									");
        query.append("       bm_stime bmStime,					");
//        query.getTime("bm_stime", "bmStime,");
//        query.getTime("bm_etime", "bmEtime,");
//        query.getTime("bm_time", "bmTime,");
        query.append("       bm_etime bmEtime,					");
        query.append("       bm_time bmTime,					");
        query.append("       is_lnbm isLnbm,					");
        query.append("       ca_cd caCd,						");
        query.append("		(SELECT (select b.key_name														");
        query.append("            		from talang b														");
        query.append("            		where  b.lang = '"+lang+"'											");
        query.append("            		and aa.key_type = b.key_type										");
        query.append("            		and aa.key_no = b.key_no)	description								");
        query.append("		   FROM TAFAILURE aa															");
        query.append("		  WHERE aa.comp_no = comp_no													");
        query.append("			AND aa.failure_id = ca_cd) 									caCdDesc,		");
        query.append("       ca_desc caDesc,					");
        query.append("       re_cd reCd,						");
        query.append("		(SELECT (select b.key_name														");
        query.append("            		from talang b														");
        query.append("            		where  b.lang = '"+lang+"'											");
        query.append("            		and aa.key_type = b.key_type										");
        query.append("            		and aa.key_no = b.key_no)	description								");
        query.append("		   FROM TAFAILURE aa															");
        query.append("		  WHERE aa.comp_no = comp_no													");
        query.append("			AND aa.failure_id  = re_cd) 								reCdDesc,		");
        query.append("       re_desc reDesc,					");
        query.append("       REMARK,							");
        query.append("       poplnbmlist_id poplnbmlistId,		");
        query.append("       lnbmlist_id lnbmlistId				");
        query.append("FROM   TAPOPLNBMLIST						");
        query.append("WHERE  1=1								");
        query.getAndQuery("poplnbmlist_id", maWoLinepfCommonDTO.getPoplnbmlistId());

        MaWoLinepfDayDetailDTO maWoLinepfDayDetailDTO = 
        		 (MaWoLinepfDayDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaWoLinepfDayDetailDTO()));
        
        return maWoLinepfDayDetailDTO;
    }
    
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaWoLinepfDayDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoLinepfDayDetailDTO
     * @param maWoLinepfCommonDTO
     * @return
     */
    public int updateDetail(MaWoLinepfDayDetailDTO maWoLinepfDayDetailDTO, MaWoLinepfCommonDTO maWoLinepfCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("UPDATE TAPOPLNBMLIST SET		");
    	query.append("	bm_stime			= ?,	");
    	query.append("	bm_etime			= ?,	");
    	query.append("	bm_time				= ?,	");
    	query.append("	is_lnbm				= ?,	");
    	query.append("	ca_cd				= ?,	");
    	query.append("	ca_desc				= ?,	");
    	query.append("	re_cd				= ?,	");
    	query.append("	re_desc				= ?,	");
    	query.append("	remark				= ?		");
    	query.append("WHERE poplnbmlist_id	= ?		");
    	query.append("  AND comp_no			= ?		");
    	
    	Object[] objects = new Object[] {
    			maWoLinepfDayDetailDTO.getBmStime(),
    			maWoLinepfDayDetailDTO.getBmEtime(),
    			maWoLinepfDayDetailDTO.getBmTime(),
    			maWoLinepfDayDetailDTO.getIsLnbm(),
    			maWoLinepfDayDetailDTO.getCaCd(),
    			maWoLinepfDayDetailDTO.getCaDesc(),
    			maWoLinepfDayDetailDTO.getReCd(),
    			maWoLinepfDayDetailDTO.getReDesc(),
    			maWoLinepfDayDetailDTO.getRemark(),
    			maWoLinepfDayDetailDTO.getPoplnbmlistId(),
    			maWoLinepfCommonDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
}