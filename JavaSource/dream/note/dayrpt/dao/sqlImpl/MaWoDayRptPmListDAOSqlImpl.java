package dream.note.dayrpt.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.note.dayrpt.dao.MaWoDayRptPmListDAO;
import dream.note.dayrpt.dto.MaWoDayRptCommonDTO;
import dream.note.dayrpt.dto.MaWoDayRptDetailDTO;
import dream.note.dayrpt.dto.MaWoDayRptPmListDTO;

/**
 * 업무일지-woList - 작업 목록 dao
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maWoDayRptPmListDAOTarget"
 * @spring.txbn id="maWoDayRptPmListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaWoDayRptPmListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaWoDayRptPmListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maWoDayRptCommonDTO
     * @return List
     */
    public List findList(MaWoDayRptCommonDTO maWoDayRptCommonDTO, MaWoDayRptDetailDTO maWoDayRptDetailDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT																		");
        query.append("		''															seqNo,		");
        query.append("		x.wkor_id													wkOrId,		");
        query.append("		x.wo_no 													woNo,		");
        query.append("		x.description 												wkOrDesc,	");
        query.getDate("x.wkor_date", "startDate,");
        query.append("		STUFF((SELECT ',' + b.description										");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b										");
        query.append("			WHERE a.comp_no = b.comp_no											");
        query.append("				AND a.equip_id = b.equip_id										");
        query.append("				AND a.wkor_id = x.wkor_id										");
        query.append("				AND a.comp_no = x.comp_no										");
        query.append("			FOR XML PATH('')), 1, 1, '')	 					AS equipDesc,	");
        query.append("		(SELECT description														");
        query.append("		   FROM TADEPT															");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("			AND dept_id = x.dept_id) 								deptDesc,	");
        query.append("		dbo.SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','','"+user.getLangId()+"') 				woTypeDesc,	");
        query.append("		dbo.SFACODE_TO_DESC(x.pm_type,x.wo_type+'_TYPE','SYS','','"+user.getLangId()+"') 		pmTypeDesc,	");
        query.append("		dbo.SFACODE_TO_DESC(x.wo_status,'WO_STATUS','SYS','','"+user.getLangId()+"')			woStatusDesc,	");
        query.append("		x.work_time 												workTime,	");
        query.append("		(SELECT emp_name														");
        query.append("		   FROM TAEMP															");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("			AND emp_id = x.emp_id) 									empDesc,	");
        query.append("		STUFF((SELECT ',' + c.emp_name											");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b, TAEMP c							");
        query.append("			WHERE a.comp_no = b.comp_no											");
        query.append("				AND b.comp_no = c.comp_no										");
        query.append("				AND a.equip_id = b.equip_id										");
        query.append("				AND b.sub_mng_id = c.emp_id										");
        query.append("				AND a.wkor_id = x.wkor_id										");
        query.append("				AND a.comp_no = x.comp_no										");
        query.append("			FOR XML PATH('')), 1, 1, '')	 						AS subMng,	");
        query.append("		STUFF((SELECT ',' + c.description										");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b, TAEQCTG c							");
        query.append("			WHERE a.comp_no = b.comp_no											");
        query.append("				AND b.comp_no = c.comp_no										");
        query.append("				AND a.equip_id = b.equip_id										");
        query.append("				AND b.eqctg_id = c.eqctg_id										");
        query.append("				AND a.wkor_id = x.wkor_id										");
        query.append("				AND a.comp_no = x.comp_no										");
        query.append("			FOR XML PATH('')), 1, 1, '')	 					AS eqCtgDesc,	");
        query.append("		x.perform 													perform,	");
        query.append("		(select param1 FROM tACDSYSD where list_type=x.wo_type+'_TYPE' AND cdsysd_no=x.pm_type) param ");
        query.append("FROM TAWORKORDER x															");
        query.append("WHERE 1=1																		");
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.append("      and x.wo_type <> 'PMI' 													");
        query.append("      and x.pm_type <> 'INS' 													");
        query.append("      AND x.wkor_date = ?														");
        query.append("      AND x.dept_id =?														");
        
        Object[] object = new Object[]{
        		maWoDayRptDetailDTO.getWorkDate().replaceAll("-", ""),
        		maWoDayRptDetailDTO.getDeptId()
        };
        
        return getJdbcTemplate().queryForList(query.toString(),object);
    }

	@Override
	public List findList(MaWoDayRptCommonDTO maWoDayRptCommonDTO, User user) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int inputList(MaWoDayRptCommonDTO maWoDayRptCommonDTO,
			MaWoDayRptPmListDTO maWoDayRptPmListDTO, String key) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int deleteList(String id, String compNo) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public String findTotalCount(MaWoDayRptCommonDTO maWoDayRptCommonDTO, User user) {
		// TODO Auto-generated method stub
		return null;
	}
	
	@Override
	public String findPmCompleteCount(MaWoDayRptCommonDTO maWoDayRptCommonDTO, User user) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String findTotalHeaderCount(MaWoDayRptCommonDTO maWoDayRptCommonDTO, User user) {
		// TODO Auto-generated method stub
		return null;
	}
}