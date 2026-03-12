package enhance.dymos.mawo.madaily.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.dymos.mawo.madaily.dao.MaWoDailyWoListDAO;
import enhance.dymos.mawo.madaily.dto.MaWoDailyCommonDTO;

/**
 * 일일작업확인 - 작업 목록 dao
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maWoDailyWoListDAOTarget"
 * @spring.txbn id="maWoDailyWoListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaWoDailyWoListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaWoDailyWoListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maWoDailyCommonDTO
     * @return List
     */
    public List findList(MaWoDailyCommonDTO maWoDailyCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT																		");
        query.append("		''															seqNo,		");
        query.append("		x.wkor_id													wkOrId,		");
        query.append("		x.wo_no 													woNo,		");
        query.append("		x.description 												wkOrDesc,	");
        query.getDate("x.wkor_date", "startDate,");
        query.append("		(SELECT LISTAGG(b.description, ', ') WITHIN GROUP (ORDER BY b.description)								");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b										");
        query.append("			WHERE a.comp_no = b.comp_no											");
        query.append("				AND a.equip_id = b.equip_id										");
        query.append("				AND a.wkor_id = x.wkor_id										");
        query.append("				AND a.comp_no = x.comp_no										");
        query.append("			GROUP By a.comp_no, a.wkor_id	) 					AS equipDesc,	");
        query.append("		(SELECT description														");
        query.append("		   FROM TADEPT															");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("			AND dept_id = x.dept_id) 								deptDesc,	");
        query.append("		SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','','"+user.getLangId()+"') 				woTypeDesc,	");
        query.append("		SFACODE_TO_DESC(x.pm_type,x.wo_type||'_TYPE','SYS','','"+user.getLangId()+"') 		pmTypeDesc,	");
        query.append("		SFACODE_TO_DESC(x.wo_status,'WO_STATUS','SYS','','"+user.getLangId()+"')			woStatusDesc,	");
        query.append("		x.work_time 												workTime,	");
        query.append("		(SELECT emp_name														");
        query.append("		   FROM TAEMP															");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("			AND emp_id = x.emp_id) 									empDesc,	");
        query.append("		(SELECT TO_CHAR(WM_CONCAT(c.emp_name))									");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b, TAEMP c							");
        query.append("			WHERE a.comp_no = b.comp_no											");
        query.append("				AND b.comp_no = c.comp_no										");
        query.append("				AND a.equip_id = b.equip_id										");
        query.append("				AND b.sub_mng_id = c.emp_id										");
        query.append("				AND a.wkor_id = x.wkor_id										");
        query.append("				AND a.comp_no = x.comp_no										");
        query.append("			GROUP By a.comp_no, a.wkor_id	) 						AS subMng,	");
        query.append("		(SELECT TO_CHAR(WM_CONCAT(c.description))								");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b, TAEQCTG c							");
        query.append("			WHERE a.comp_no = b.comp_no											");
        query.append("				AND b.comp_no = c.comp_no										");
        query.append("				AND a.equip_id = b.equip_id										");
        query.append("				AND b.eqctg_id = c.eqctg_id										");
        query.append("				AND a.wkor_id = x.wkor_id										");
        query.append("				AND a.comp_no = x.comp_no										");
        query.append("			GROUP By a.comp_no, a.wkor_id	) 					AS eqCtgDesc,	");
        query.append("		x.perform 													perform,	");
        query.append("		(select param1 FROM tACDSYSD where list_type=x.wo_type||'_TYPE' AND cdsysd_no=x.pm_type) param ");
        query.append("FROM TAWORKORDER x															");
        query.append("WHERE 1=1																		");
        query.getAndQuery("x.comp_no", maWoDailyCommonDTO.getCompNo());
        query.append("      and x.wo_type <> 'PMI' 													    ");
        query.append("      and x.pm_type <> 'INS' 													    ");
        query.append("      AND x.wkor_date = (select wo_date from TAWODAYLIST where wodaylist_id = ? )	");
        query.append("      AND x.dept_id =(select wo_dept from TAWODAYLIST where wodaylist_id =    ? )	");
        
        Object[] object = new Object[]{
            	maWoDailyCommonDTO.getWodaylistId(),
            	maWoDailyCommonDTO.getWodaylistId()
        };
        
        return getJdbcTemplate().queryForList(query.toString(),object);
    }
}