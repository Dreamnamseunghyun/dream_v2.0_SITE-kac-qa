package dream.asset.list.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.asset.list.dao.MaEqMachMstrFunCheckListDAO;
import dream.asset.list.dto.MaEqMachMstrFunCheckListDTO;
import dream.asset.list.dto.MaEqMstrCommonDTO;

/**
 * 성능확인점검 dao
 * @author  euna0207
 * @version $Id: MaEqMachMstrFunCheckListDAO.java,v 1.0 2015/12/02 09:14:12 euna0207 Exp $
 * @since   1.0
 * @spring.bean id="maEqMachMstrFunCheckListDAOTarget"
 * @spring.txbn id="maEqMachMstrFunCheckListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaEqMachMstrFunCheckListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaEqMachMstrFunCheckListDAO
{
    /**
     * grid find
     * @author  euna0207
     * @version $Id: MaEqMachMstrFunCheckListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param maEqMachMstrFunCheckListDTO
     * @param loginUser
     * @return List
     */
    public List findCheckList(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMachMstrFunCheckListDTO maEqMachMstrFunCheckListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT																									");
        query.append("''  																					AS  IsDelCheck		");
        query.append(",'' 																					AS  SeqNo,			");
        query.getDate("a.close_date", "perfInsDate"																				 );
        query.append(", (SELECT x.emp_name FROM TAEMP x WHERE x.emp_id = a.emp_id AND x.emp_id = a.emp_id)	AS	ptrlInspector	");
        query.append(",a.description																		AS 	funcInsName		");
        query.append(",a.equip_id																			AS 	equipId			");
        query.append(",a.pm_id																				AS 	pmId			");
        query.append(",(SELECT SFACODE_TO_DESC(x.pm_point_rslt_status, 'PM_POINT_RSLT_STATUS','SYS','','"+loginUser.getLangId()+"') FROM DUAL)			AS isPass			");
        query.append("FROM TAPMINSLIST a LEFT OUTER JOIN TAPMEQUIP b ON a.equip_id = b.equip_id AND a.comp_no = b.comp_no		");
        query.append("LEFT OUTER JOIN TAPMLST c ON a.pm_id = c.pm_id AND a.comp_no = c.comp_no 									");
        query.append("LEFT OUTER JOIN TAPMINSPOINT d ON a.equip_id = d.equip_id AND a.comp_no = d.comp_no  						");
        query.append("WHERE 1=1																									");
        query.append("AND c.work_kind = 'FUNCINS'																				");
        query.append("AND c.is_last_version = 'Y'                                												");
        query.append("AND a.pmsched_status = 'C'																				");
        query.append(this.getWhere(maEqMstrCommonDTO,maEqMachMstrFunCheckListDTO,loginUser)							 			);
        query.append("ORDER BY a.close_date DESC																				");
        
        return getJdbcTemplate().queryForList(query.toString());
    }

    
    private String getWhere(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMachMstrFunCheckListDTO maEqMachMstrFunCheckListDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.getAndQuery("a.comp_no", loginUser.getCompNo());
    	
        if(!"".equals(maEqMstrCommonDTO.getEquipId())) {
            query.getAndQuery("b.equip_id", maEqMstrCommonDTO.getEquipId());
            return query.toString();
        }

    	return query.toString();
    }
}