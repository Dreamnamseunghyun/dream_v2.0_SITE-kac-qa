package dream.work.pm.list.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.pm.list.dao.LovPmNoListDAO;
import dream.work.pm.list.dto.LovPmNoListDTO;

/**
 * 예방점검검색 팝업
 * @author  kim21017
 * @version $Id: LovPmNoListDAO.java,v 1.0 2016/01/18 00:16:44 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="lovPmNoListDAOTarget"
 * @spring.txbn id="lovPmNoListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovPmNoListDAOOraImpl extends BaseJdbcDaoSupportOra implements LovPmNoListDAO
{
    /**
     * 예방점검 검색
     * @author  kim21017
     * @version $Id: LovPmNoListDAO.java,v 1.0 2016/01/18 00:16:44 kim21017 Exp $
     * @since   1.0
     * 
     * @param lovPmNoListDTO
     * @param loginUser
     * @return
     */
    public List findPmList(LovPmNoListDTO lovPmNoListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT                                                                                        ");
        query.append("        x.pm_no pmNo,                                                                         ");
        query.append("        x.description,                                                                        ");
        query.append("		(SELECT TO_CHAR(listagg(b.description,', ') WITHIN GROUP (ORDER BY b.description))												");
        query.append("			FROM TAPMEQUIP a, TAEQUIPMENT b														");
        query.append("			WHERE a.comp_no = b.comp_no															");
        query.append("				AND a.equip_id = b.equip_id														");
        query.append("				AND a.pm_id = x.pm_id															");
        query.append("              AND a.comp_no = x.comp_no														");
        query.append("			GROUP By a.comp_no, a.pm_id	) AS equipDesc,											");
        query.append("        SFAIDTODESC(x.dept_id, '', 'DEPT' , '"+lovPmNoListDTO.getCompNo()+"') deptDesc,                           ");
        query.append("        (SELECT a.emp_name                                            ");
        query.append("         FROM   TAEMP a                                               ");
        query.append("         WHERE  a.emp_id = x.emp_id) empName,                         ");
        query.append("        SFACODE_TO_DESC(x.pm_type, x.wo_type||'_TYPE', 'SYS', '"+lovPmNoListDTO.getCompNo()+"','"+loginUser.getLangId()+"') pmTypeDesc,                  ");
        query.append("        SFACODE_TO_DESC(x.schedule_type, 'SCHEDULE_TYPE', 'SYS', '"+lovPmNoListDTO.getCompNo()+"','"+loginUser.getLangId()+"') scheduleType,    ");
        query.append("        TO_CHAR(cycle) || SFACODE_TO_DESC(x.period_type, 'PERIOD_TYPE', 'SYS', '"+lovPmNoListDTO.getCompNo()+"','"+loginUser.getLangId()+"') cycleDesc,");
        query.append("        x.cycle cycle,                                                                              ");
        query.append("        SFACODE_TO_DESC(x.period_type, 'PERIOD_TYPE', 'SYS', '"+lovPmNoListDTO.getCompNo()+"','"+loginUser.getLangId()+"') periodType,                                                                              ");
        query.append("        x.USAGE,                                                                              ");
        query.append("        '' lastSchDate,                                                                        ");
        query.append("        x.is_active isActive,                                                                  ");
        query.append("        x.pm_id pmId,                                                                          ");
        query.append("        x.pm_type pmType,                                                                      ");
        query.append("        x.remark remark,                                                                      ");
        query.append("        (SELECT param2 FROM TACDSYSD WHERE cdsysd_no=x.pm_type AND list_type= x.wo_type||'_TYPE') param             ");
        query.append("FROM    TAPMLST x                                                                              ");
        query.append("WHERE   1=1											                                         ");
        query.append(this.getWhere(lovPmNoListDTO));
        query.append("ORDER by x.pm_id										                                         ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건
     * @author  jung7126
     * @version $Id: MaPmMstrListDAO.java,v 1.0 2015/12/02 09:14:12 jung7126 Exp $
     * @since   1.0
     * 
     * @param lovPmNoListDTO
     * @return
     * @throws Exception
     */
    private String getWhere(LovPmNoListDTO lovPmNoListDTO)
    {        
        QueryBuffer query = new QueryBuffer();
        String compNo = lovPmNoListDTO.getCompNo();
        if (!"".equals(lovPmNoListDTO.getPmId()))
        {
            query.getAndQuery("x.pm_id", lovPmNoListDTO.getPmId());
            return query.toString();
        }
        query.getLikeQuery("x.pm_no", lovPmNoListDTO.getPmNo());
        query.getLikeQuery("x.description", lovPmNoListDTO.getPmDesc());
        query.getDeptLevelQuery("x.dept_id", lovPmNoListDTO.getDeptId(), lovPmNoListDTO.getDeptDesc(), compNo);

        if(!"".equals(lovPmNoListDTO.getEquipId())||!"".equals(lovPmNoListDTO.getEquipDesc())){
        	query.append("AND x.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getCodeLikeQuery("equip_id", "description", lovPmNoListDTO.getEquipId(), lovPmNoListDTO.getEquipDesc());
            query.append("									))					");
        }

        
        return query.toString();
    }
    /** 
     * 예방점검 검색 AC LOV
     * @author  kim21017
     * @version $Id: LovPmNoListDAO.java,v 1.0 2016/01/18 00:16:44 kim21017 Exp $
     * @since   1.0
     * 
     * @param lovPmNoListDTO
     * @param loginUser
     * @param columnMap
     * @param conditionMap
     * @return
     */
    public List findPmAcList(LovPmNoListDTO lovPmNoListDTO, User loginUser, Map<String, String> columnMap, Map<String, String> conditionMap)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT                                                                                        ");
        query.append("        x.pm_no pmNo,                                                                         ");
        query.append("        x.description,                                                                        ");
        query.append("		(SELECT TO_CHAR(listagg(b.description,', ') WITHIN GROUP (ORDER BY b.description))												");
        query.append("			FROM TAPMEQUIP a, TAEQUIPMENT b														");
        query.append("			WHERE a.comp_no = b.comp_no															");
        query.append("				AND a.equip_id = b.equip_id														");
        query.append("				AND a.pm_id = x.pm_id															");
        query.append("              AND a.comp_no = x.comp_no														");
        query.append("			GROUP By a.comp_no, a.pm_id	) AS equipDesc,											");
        query.append("        SFAIDTODESC(x.dept_id, '', 'DEPT' , '"+loginUser.getCompNo()+"') deptDesc,                           ");
        query.append("        (SELECT a.emp_name                                            ");
        query.append("         FROM   TAEMP a                                               ");
        query.append("         WHERE  a.emp_id = x.emp_id) empName,                         ");
        query.append("        SFACODE_TO_DESC(x.pm_type, x.wo_type||'_TYPE', 'SYS', '"+loginUser.getCompNo()+"','"+loginUser.getLangId()+"') pmTypeDesc,                  ");
        query.append("        SFACODE_TO_DESC(x.schedule_type, 'SCHEDULE_TYPE', 'SYS', '"+loginUser.getCompNo()+"','"+loginUser.getLangId()+"') scheduleType,    ");
        query.append("        TO_CHAR(cycle) || SFACODE_TO_DESC(x.period_type, 'PERIOD_TYPE', 'SYS', '"+loginUser.getCompNo()+"','"+loginUser.getLangId()+"') cycleDesc,");
        query.append("        x.cycle cycle,                                                                              ");
        query.append("        SFACODE_TO_DESC(x.period_type, 'PERIOD_TYPE', 'SYS', '"+loginUser.getCompNo()+"','"+loginUser.getLangId()+"') periodType,                                                                              ");
        query.append("        x.USAGE,                                                                              ");
        query.append("        '' lastSchDate,                                                                        ");
        query.append("        x.is_active isActive,                                                                  ");
        query.append("        x.pm_id pmId,                                                                          ");
        query.append("        x.pm_type pmType,                                                                      ");
        query.append("        x.remark remark,                                                                      ");
        query.append("        (SELECT param2 FROM TACDSYSD WHERE cdsysd_no=x.pm_type AND list_type= x.wo_type||'_TYPE') param             ");
        query.append("FROM    TAPMLST x                                                                              ");
        query.append("WHERE   1=1											                                         ");
        query.getAndQuery("x.comp_no", conditionMap);
        query.getAndQuery("x.pm_type", conditionMap);
        query.getLikeQuery("x.pm_no", lovPmNoListDTO.getPmNo());
        query.getLikeQuery("x.description", lovPmNoListDTO.getPmDesc());
        query.getDeptLevelQuery("x.dept_id", lovPmNoListDTO.getDeptId(), lovPmNoListDTO.getDeptDesc(), loginUser.getCompNo());

        if(!"".equals(lovPmNoListDTO.getEquipId())||!"".equals(lovPmNoListDTO.getEquipDesc())){
        	query.append("AND x.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getCodeLikeQuery("equip_id", "description", lovPmNoListDTO.getEquipId(), lovPmNoListDTO.getEquipDesc());
            query.append("									))					");
        }
        query.append("ORDER by x.pm_id										                                         ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    public String findTotalCount(LovPmNoListDTO lovPmNoListDTO, User loginUser, Map<String, String> columnMap, Map<String, String> conditionMap)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT										");
        query.append("        count(*)								");
        query.append("FROM    TAPMLST x								");
        query.append("WHERE   1=1									");
        query.getAndQuery("x.comp_no", conditionMap);
        query.getAndQuery("x.pm_type", conditionMap);
        query.getLikeQuery("x.pm_no", lovPmNoListDTO.getPmNo());
        query.getLikeQuery("x.description", lovPmNoListDTO.getPmDesc());
        query.getDeptLevelQuery("x.dept_id", lovPmNoListDTO.getDeptId(), lovPmNoListDTO.getDeptDesc(), loginUser.getCompNo());

        if(!"".equals(lovPmNoListDTO.getEquipId())||!"".equals(lovPmNoListDTO.getEquipDesc())){
        	query.append("AND x.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getCodeLikeQuery("equip_id", "description", lovPmNoListDTO.getEquipId(), lovPmNoListDTO.getEquipDesc());
            query.append("									))					");
        }
        query.append("ORDER by x.pm_id								");
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
}