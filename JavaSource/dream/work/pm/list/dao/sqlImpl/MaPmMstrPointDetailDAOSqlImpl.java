package dream.work.pm.list.dao.sqlImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import dream.work.pm.list.dao.MaPmMstrPointDetailDAO;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;
import dream.work.pm.list.dto.MaPmMstrPointDetailDTO;
import dream.work.pm.list.dto.WorkPmListFinfoDetailDTO;

/**
 * 검사항목 상세 dao
 * @author  jung7126
 * @version $Id: MaPmMstrPointDetailDAO.java,v 1.0 2015/12/04 08:10:27 jung7126 Exp $
 * @since   1.0
 * @spring.bean id="maPmMstrPointDetailDAOTarget"
 * @spring.txbn id="maPmMstrPointDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPmMstrPointDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaPmMstrPointDetailDAO
{
    /**
     * detail find
     * @author jung7126
     * @version $Id: MaPmMstrPointDetailDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param wkOrId
     * @param pmPointId
     * @param compNo
     * @return
     */
    public MaPmMstrPointDetailDTO findDetail(String wkOrId, String pmPointId, User user)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	String compNo = user.getCompNo();
    	query.append("SELECT                                                                                            ");
        query.append("      x.pm_point_id pmPointId,                                                                    ");
        query.append("      x.step_num stepNum,                                                                         ");
        query.append("      CASE WHEN x.eqasmb_id IS NULL                                                               ");
        query.append("           THEN x.eqasmb_desc                                                                     ");
        query.append("           ELSE (SELECT description                                                               ");
        query.append("                   FROM TAEQASMB                                                                  ");
        query.append("                  WHERE comp_no = x.comp_no                                                       ");
        query.append("                    AND eqasmb_id = x.eqasmb_id)                                                  ");
        query.append("           END eqAsmbDesc,                                                                        ");
        query.append("      CASE (SELECT description                                                                    ");
        query.append("              FROM TAEQASMB                                                                       ");
        query.append("             WHERE comp_no = x.comp_no                                                            ");
        query.append("               AND eqasmb_id = x.eqasmb_id)                                                       ");
        query.append("      WHEN null THEN x.eqasmb_desc                                                                ");
        query.append("      ELSE (SELECT description                                                                    ");
        query.append("              FROM TAEQASMB                                                                       ");
        query.append("             WHERE comp_no = x.comp_no                                                            ");
        query.append("               AND eqasmb_id = x.eqasmb_id) END eqAsmbDesc,                                       ");
        query.append("      x.check_point 'CHECKPOINT',                                                                   ");
        query.append("      x.check_method checkMethod,                                                                 ");
        query.append("      x.fit_basis fitBasis,                                                                       ");
        query.append("      dbo.SFACODE_TO_DESC(x.check_type,'CHECK_TYPE','SYS','','"+user.getLangId()+"') checkTypeDesc,   ");
        query.append("      x.check_type checkType,                                                                     ");
        query.append("      x.eqasmb_id eqasmbId,                                                                       ");
        query.append("      x.fit_basis fitBasis,                                                                       ");
        query.append("      x.check_min checkMin,                                                                       ");
        query.append("      x.check_max checkMax,                                                                       ");
        query.append("      x.uom,                                                                                      ");
        query.append("      x.check_basis_val checkBasisVal,                                                            ");
        query.append("      x.is_active isActive,                                                                       ");
        query.append("      x.remark remark                                                                             ");
        query.append("FROM  TAPMPOINT x                                                                                 ");
        query.append("WHERE x.comp_no = '"+compNo+"'                                                                    ");
        query.append("  AND x.pm_point_id = "+pmPointId+"                                                               ");
    
        MaPmMstrPointDetailDTO maPmMstrPointDetailDTO = 
        		(MaPmMstrPointDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaPmMstrPointDetailDTO()));
        
        return maPmMstrPointDetailDTO;
    }
    /**
     * detail update
     * @author jung7126
     * @version $Id: MaPmMstrPointDetailDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param maPmMstrPointDetailDTO
     * @param maPmMstrMstrCommonDTO
     * @return
     */
    public int updateDetail(MaPmMstrPointDetailDTO maPmMstrPointDetailDTO, MaPmMstrCommonDTO maPmMstrMstrCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	Object[] objects;
    	
    	query.append("UPDATE TAPMPOINT SET      ");
        query.append("    step_num        = ?,  ");
        query.append("    eqasmb_id       = ?,  ");
        query.append("    eqasmb_desc     = ?,  ");
        query.append("    check_point     = ?,  ");
        query.append("    check_method    = ?,  ");
        query.append("    fit_basis       = ?,  ");
        query.append("    check_type      = ?,  ");
        query.append("    check_min       = ?,  ");
        query.append("    check_basis_val = ?,  ");
        query.append("    check_max       = ?,  ");
        query.append("    uom             = ?,  ");
        query.append("    is_active       = ?,  ");
        query.append("    remark          = ?   ");
        query.append("WHERE pm_point_id   = ?   ");
        query.append("  AND comp_no       = ?   ");
        
            objects = new Object[] {
                    maPmMstrPointDetailDTO.getStepNum(),
                    maPmMstrPointDetailDTO.getEqAsmbId(),
                    maPmMstrPointDetailDTO.getEqAsmbDesc(),
                    maPmMstrPointDetailDTO.getCheckPoint(),
                    maPmMstrPointDetailDTO.getCheckMethod(),
                    maPmMstrPointDetailDTO.getFitBasis(),
                    maPmMstrPointDetailDTO.getCheckType(),
                    maPmMstrPointDetailDTO.getCheckMin(),
                    maPmMstrPointDetailDTO.getCheckBasisVal(),
                    maPmMstrPointDetailDTO.getCheckMax(),
                    maPmMstrPointDetailDTO.getUom(),
                    maPmMstrPointDetailDTO.getIsActive(),
                    maPmMstrPointDetailDTO.getRemark(),
                    maPmMstrPointDetailDTO.getPmPointId(),
                    maPmMstrMstrCommonDTO.getCompNo()
            };
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * detail insert
     * @author jung7126
     * @version $Id: MaPmMstrPointDetailDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param maPmMstrPointDetailDTO
     * @param maPmMstrMstrCommonDTO
     * @return
     */
    public int insertDetail(MaPmMstrPointDetailDTO maPmMstrPointDetailDTO, MaPmMstrCommonDTO maPmMstrMstrCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TAPMPOINT                                ");
        query.append("    (comp_no,           pm_point_id,                 ");
        query.append("     pm_id,               pmEquip_id,                    ");
        query.append("     step_num,          eqasmb_id,                          ");
        query.append("     check_point,       check_method,                         ");
        query.append("     fit_basis,            check_type,                           ");
        query.append("     check_min,         check_basis_val,                      ");
        query.append("     check_max,        uom,                                  ");
        query.append("     is_active,           REMARK,                             ");
        query.append("     eqasmb_desc                                                ");
        query.append("    )    VALUES                                      ");
        query.append("    (?,                ?,                            ");
        query.append("     ?,                ?,                            ");
        query.append("     ?,                ?,                            ");
        query.append("     ?,                ?,                            ");
        query.append("     ?,                ?,                            ");
        query.append("     ?,                ?,                            ");
        query.append("     ?,                ?,                            ");
        query.append("     ?,                   ?,                            ");
        query.append("     ?                                               ");
        query.append("    )                                                ");

        
        Object[] objects = new Object[] {
                maPmMstrMstrCommonDTO.getCompNo(),
                maPmMstrPointDetailDTO.getPmPointId(),
                maPmMstrMstrCommonDTO.getPmId(),
                maPmMstrMstrCommonDTO.getPmEquipId(),
                maPmMstrPointDetailDTO.getStepNum(),
                maPmMstrPointDetailDTO.getEqAsmbId(),
                maPmMstrPointDetailDTO.getCheckPoint(),
                maPmMstrPointDetailDTO.getCheckMethod(),
                maPmMstrPointDetailDTO.getFitBasis(),
                maPmMstrPointDetailDTO.getCheckType(),
                maPmMstrPointDetailDTO.getCheckMin(),
                maPmMstrPointDetailDTO.getCheckBasisVal(),
                maPmMstrPointDetailDTO.getCheckMax(),
                maPmMstrPointDetailDTO.getUom(),
                maPmMstrPointDetailDTO.getIsActive(),
                maPmMstrPointDetailDTO.getRemark(),
                maPmMstrPointDetailDTO.getEqAsmbDesc()
                
        };
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
	@Override
	public WorkPmListFinfoDetailDTO findFinfoDetail(String pmId, String pmPointId, User user) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public Object updateFinfoDetail(WorkPmListFinfoDetailDTO workPmListFinfoDetailDTO,
			MaPmMstrCommonDTO maPmMstrMstrCommonDTO) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public int updatePointWithEquip(WorkPmListFinfoDetailDTO workPmListFinfoDetailDTO,
			MaPmMstrCommonDTO maPmMstrMstrCommonDTO, String equipId) {
		// TODO Auto-generated method stub
		return 0;
	}
	@Override
	public void insertFinfoDetail(
			WorkPmListFinfoDetailDTO workPmListFinfoDetailDTO,
			MaPmMstrCommonDTO maPmMstrMstrCommonDTO,
			MaPmMstrPointDetailDTO maPmMstrPointDetailDTO) {
		// TODO Auto-generated method stub
		
	}
    /* (non-Javadoc)
     * @see dream.work.pm.list.dao.MaPmMstrPointDetailDAO#validArith(dream.work.pm.list.dto.MaPmMstrPointDetailDTO, dream.work.pm.list.dto.WorkPmListFinfoDetailDTO, common.bean.User)
     */
    @Override
    public String[][] validArith(MaPmMstrPointDetailDTO maPmMstrPointDetailDTO,
            WorkPmListFinfoDetailDTO workPmListFinfoDetailDTO, User user)
    {
        // TODO Auto-generated method stub
        return null;
    }
}