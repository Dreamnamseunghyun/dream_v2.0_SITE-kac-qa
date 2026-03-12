package dream.work.pm.list.dao.sqlImpl;

import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;
import dream.work.pm.list.dao.WorkPmListEquipDetailDAO;
import dream.work.pm.list.dto.WorkPmListEquipDetailDTO;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;

/**
 * 사용자재 상세 dao
 * @author  kim21017
 * @version $Id: WorkPmListEquipDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workPmListEquipDetailDAOTarget"
 * @spring.txbn id="workPmListEquipDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkPmListEquipDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements WorkPmListEquipDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkPmListEquipDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param pmId
     * @param pmEquipId
     * @param compNo
     * @return
     */
    public WorkPmListEquipDetailDTO findDetail(String pmId, String pmEquipId, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("SELECT                                                ");
        query.append("       x.pmequip_id                   pmEquipId,      ");
        query.append("       x.equip_id                     equipId,        ");
        query.append("       (SELECT item_no                                ");
        query.append("          FROM TAEQUIPMENT                            ");
        query.append("         WHERE comp_no = x.comp_no                    ");
        query.append("           AND equip_id = x.equip_id) equipNo,        ");
        query.append("       (SELECT (SELECT full_desc                      ");
        query.append("                 FROM TAEQLOC                         ");
        query.append("                 WHERE eqloc_id = a.eqloc_id          ");
        query.append("                   AND comp_no = a.comp_no)           ");
        query.append("          FROM TAEQUIPMENT a                          ");
        query.append("         WHERE a.comp_no = x.comp_no                  ");
        query.append("           AND a.equip_id = x.equip_id) eqLocDesc,    ");
        query.append("       (SELECT description                            ");
        query.append("          FROM TAEQUIPMENT                            ");
        query.append("         WHERE comp_no = x.comp_no                    ");
        query.append("           AND equip_id = x.equip_id) equipDesc,      ");
        query.append("       x.description                  workPart,       ");
        query.append("       x.step_num                      stepNum,       ");
        query.append("       x.is_active                       isActive,       ");
        query.append("       x.remark                          remark       ");
        query.append("FROM   TAPMEQUIP x                                    ");
        query.append("WHERE  x.pmequip_id       = '"+pmEquipId+"'           ");
        query.append("  AND  x.comp_no          = '"+compNo+"'              ");
    
        WorkPmListEquipDetailDTO workPmListEquipDetailDTO = 
        		(WorkPmListEquipDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new WorkPmListEquipDetailDTO()));
        
        return workPmListEquipDetailDTO;
    }
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkPmListEquipDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmListEquipDetailDTO
     * @param maPmMstrMstrCommonDTO
     * @return
     */
    public int updateDetail(WorkPmListEquipDetailDTO workPmListEquipDetailDTO, MaPmMstrCommonDTO maPmMstrCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("UPDATE TAPMEQUIP SET             ");
        query.append("  equip_id                = ?,          ");
        query.append("  description             = ?,      ");
        query.append("    step_num               = ?,     ");
        query.append("    is_active                = ?,     ");
        query.append("    remark                   = ?      ");
        query.append("WHERE pmequip_id          = ?     ");
        query.append("  AND comp_no             = ?     ");
        
        Object[] objects = new Object[] {
                workPmListEquipDetailDTO.getEquipId(),
                workPmListEquipDetailDTO.getWorkPart(),
                workPmListEquipDetailDTO.getStepNum(),
                workPmListEquipDetailDTO.getIsActive(),
                workPmListEquipDetailDTO.getRemark(),
                workPmListEquipDetailDTO.getPmEquipId(),
                maPmMstrCommonDTO.getCompNo()
        };
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * Init_wrk_date update
     * @author kim21017
     * @version $Id: WorkPmListEquipDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param initWrkDate
     * @param compNo
     * @param pmId
     * @return
     */
    public int updateInitWrkDate(String initWrkDate, String compNo, String pmId)
    {
    	QueryBuffer query = new QueryBuffer();

		query.append("UPDATE TAPMEQUIP SET 		");
		query.append("	init_wrk_date = ?		");
		query.append("	,last_sch_date = ?		");
		query.append("WHERE comp_no = ?			");
		query.append("  AND pm_id   = ?			");
		Object[] objects = new Object[] {
				initWrkDate
    	        ,initWrkDate
    	        ,compNo
    	        ,pmId
    	};
		
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkPmListEquipDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmListEquipDetailDTO
     * @param maPmMstrCommonDTO
     * @return
     */
    public int insertDetail(WorkPmListEquipDetailDTO workPmListEquipDetailDTO, MaPmMstrCommonDTO maPmMstrCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TAPMEQUIP                            ");
        query.append("  (comp_no,   pmequip_id,     pm_id,          ");
        query.append("   equip_id,  description,    init_wrk_date,  ");
        query.append("   last_sch_date  , step_num,  is_active,     ");
        query.append("     remark                                           ");
        query.append("  )VALUES                                     ");
        query.append("  (?,             ?,          ?,              ");
        query.append("   ?,             ?,          ?,              ");
        query.append("     ?,            ?,          ?,              ");
        query.append("   ?                                          ");
        query.append("  )                                           ");
        
        Object[] objects = new Object[] {
                maPmMstrCommonDTO.getCompNo(),
                workPmListEquipDetailDTO.getPmEquipId(),
                maPmMstrCommonDTO.getPmId(),
                workPmListEquipDetailDTO.getEquipId(),
                workPmListEquipDetailDTO.getWorkPart(),
                workPmListEquipDetailDTO.getInitWrkDate(),
                workPmListEquipDetailDTO.getInitWrkDate(),
                workPmListEquipDetailDTO.getStepNum(),
                workPmListEquipDetailDTO.getIsActive(),
                workPmListEquipDetailDTO.getRemark()
        };
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

	@Override
	public int updateEqlocId(WorkPmListEquipDetailDTO workPmListEquipDetailDTO,
			MaPmMstrCommonDTO maPmMstrCommonDTO) {
		// TODO Auto-generated method stub
		return 0;
	}
}