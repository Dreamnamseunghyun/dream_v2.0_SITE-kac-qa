package enhance.ottogi.mawo.malinepf.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.asset.categ.list.dto.MaEqCatalogCommonDTO;
import dream.asset.categ.list.dto.MaEqCtgAsmbListDTO;
import enhance.ottogi.mawo.malinepf.dao.MaWoLinepfDayListDAO;
import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfCommonDTO;

/**
 * 라인작동내역 일별 목록 dao
 * @author  kim21017
 * @version $Id: MaWoLinepfDayListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maWoLinepfDayListDAOTarget"
 * @spring.txbn id="maWoLinepfDayListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaWoLinepfDayListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaWoLinepfDayListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaWoLinepfDayListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoLinepfCommonDTO
     * @param maWoLinepfDayListDTO
     * @param loginUser
     * @return List
     */
    public List findCraftList(MaWoLinepfCommonDTO maWoLinepfCommonDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String lang = loginUser.getLangId();
        
        query.append("SELECT									");
        query.append("       '' seqNo,							");
        query.append("       bm_stime bmStime,					");
        query.append("       bm_etime bmEtime,					");
        query.append("       bm_time bmTime,					");
        
//        query.getTime("bm_stime", "bmStime,");
//        query.getTime("bm_etime", "bmEtime,");
//        query.getTime("bm_time", "bmTime,");
        query.append("       is_lnbm isLnbm,					");
//        query.append("       ca_cd caCd,						");
        query.append("		(SELECT (select b.key_name														");
        query.append("            		from talang b														");
        query.append("            		where  b.lang = '"+lang+"'											");
        query.append("            		and aa.key_type = b.key_type										");
        query.append("            		and aa.key_no = b.key_no)	description								");
        query.append("		   FROM TAFAILURE aa															");
        query.append("		  WHERE aa.comp_no = comp_no													");
        query.append("			AND aa.failure_id = ca_cd) 									caDesc,			");
//        query.append("       ca_desc caDesc,					");
//        query.append("       re_cd reCd,						");
        query.append("		(SELECT (select b.key_name														");
        query.append("            		from talang b														");
        query.append("            		where  b.lang = '"+lang+"'											");
        query.append("            		and aa.key_type = b.key_type										");
        query.append("            		and aa.key_no = b.key_no)	description								");
        query.append("		   FROM TAFAILURE aa															");
        query.append("		  WHERE aa.comp_no = comp_no													");
        query.append("			AND aa.failure_id = re_cd) 									reDesc,			");
//        query.append("       re_desc reDesc,					");
        query.append("       REMARK,							");
        query.append("       poplnbmlist_id poplnbmlistId,		");
        query.append("       lnbmlist_id lnbmlistId				");
        query.append("FROM   TAPOPLNBMLIST						");
        query.append("WHERE  1=1								");
        query.append(this.getWhere(maWoLinepfCommonDTO, loginUser));
        query.append("ORDER BY lnbmlist_id								");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    private String getWhere(MaWoLinepfCommonDTO maWoLinepfCommonDTO, User loginUser)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	if (!"".equals(maWoLinepfCommonDTO.getPoplnbmlistId()))
      {
          query.getAndQuery("poplnbmlist_id", maWoLinepfCommonDTO.getPoplnbmlistId());
          return query.toString();
      }
    	
    	query.getAndQuery("comp_no", maWoLinepfCommonDTO.getCompNo());
    	query.getAndQuery("work_date", maWoLinepfCommonDTO.getWorkDate());
    	query.getAndQuery("pop_dept_no", maWoLinepfCommonDTO.getDeptNo());
    	query.getAndQuery("pop_plant", maWoLinepfCommonDTO.getPlant());
    	query.getAndQuery("pop_line_no", maWoLinepfCommonDTO.getPopLine());
    	
    	return query.toString();
    }
}