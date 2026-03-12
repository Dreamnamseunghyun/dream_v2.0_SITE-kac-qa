package dream.work.pm.list.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.comm.revision.dto.CommRevCommonDTO;
import dream.work.pm.list.dao.MaPmMstrListDAO;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;

/**
 * 설비종류 - 목록 dao
 * @author  jung7126
 * @version $Id: MaPmMstrListDAO.java,v 1.0 2015/12/02 09:14:12 jung7126 Exp $
 * @since   1.0
 * @spring.bean id="maPmMstrListDAOTarget"
 * @spring.txbn id="maPmMstrListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPmMstrListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaPmMstrListDAO
{
    /**
     * grid find
     * @author  jung7126
     * @version $Id: MaPmMstrListDAO.java,v 1.0 2015/12/02 09:14:12 jung7126 Exp $
     * @since   1.0
     * 
     * @param maPmMstrCommonDTO
     * @return List
     */
    public List findList(MaPmMstrCommonDTO maPmMstrCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = maPmMstrCommonDTO.getCompNo();

        query.append("SELECT                                                                                        ");
        query.append("        '' seqNo,                                                                             ");
        query.append("        '' isDelCheck,                                                                        ");
        query.append("        x.pm_no pmNo,                                                                         ");
        query.append("        x.description,                                                                        ");
        query.append("		STUFF((SELECT ',' + CASE b.eqctg_type WHEN 'MD' THEN '('+b.old_eq_no+')'+b.description ELSE b.description END												");
        query.append("			FROM TAPMEQUIP a, TAEQUIPMENT b														");
        query.append("			WHERE a.comp_no = b.comp_no															");
        query.append("				AND a.equip_id = b.equip_id														");
        query.append("				AND a.pm_id = x.pm_id															");
        query.append("				AND a.comp_no = x.comp_no														");
        query.append("			FOR XML PATH('')), 1, 1, '') AS equipDesc,											");
        query.append("        dbo.SFAIDTODESC(x.dept_id, '', 'DEPT' , '"+compNo+"') deptDesc,                       ");
        query.append("		 (SELECT description																	");
        query.append("		  FROM TAWKCTR																			");
        query.append("		  WHERE comp_no = x.comp_no																");
        query.append("		  AND wkctr_id = x.wkctr_id) wkCtrDesc,													");
        query.append("        (SELECT a.emp_name                                            						");
        query.append("         FROM   TAEMP a                                               						");
        query.append("         WHERE  a.emp_id = x.emp_id) empName,                         						");
        query.append("        dbo.SFACODE_TO_DESC(x.pm_type, x.wo_type+'_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') pmTypeDesc,         ");
        query.append("        dbo.SFACODE_TO_DESC(x.schedule_type, 'SCHEDULE_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') scheduleType,    ");
        query.append("        CONVERT(VARCHAR, cycle) + dbo.SFACODE_TO_DESC(x.period_type, 'PERIOD_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') cycleDesc,");
        query.append("        x.USAGE,                                                                              ");
        query.getDate("x.last_sch_date", "lastSchDate,");
        query.append("        x.is_active isActive,                                                                  ");
        query.append("        x.pm_id pmId,                                                                          ");
        query.append("        x.pm_type pmType,                                                                      ");
        query.append("        (SELECT param2 FROM TACDSYSD WHERE cdsysd_no=x.pm_type AND list_type= x.wo_type+'_TYPE') param             ");
        query.append("FROM    TAPMLST x                                                                              ");
        query.append("WHERE   1=1											                                         ");
        query.append(this.getWhere(maPmMstrCommonDTO,user));
        
        query.getOrderByQuery("x.pm_id DESC", maPmMstrCommonDTO.getOrderBy(), maPmMstrCommonDTO.getDirection());
        
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    public List findWorkList(MaPmMstrCommonDTO maPmMstrCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = maPmMstrCommonDTO.getCompNo();

        query.append("SELECT                                                                                        ");
        query.append("        '' seqNo,                                                                             ");
        query.append("        '' isDelCheck,                                                                        ");
        query.append("        x.pm_no pmNo,                                                                         ");
        query.append("        x.description,                                                                        ");
        query.append("		STUFF((SELECT ',' + CASE b.eqctg_type WHEN 'MD' THEN '('+b.old_eq_no+')'+b.description ELSE b.description END												");
        query.append("			FROM TAPMEQUIP a, TAEQUIPMENT b														");
        query.append("			WHERE a.comp_no = b.comp_no															");
        query.append("				AND a.equip_id = b.equip_id														");
        query.append("				AND a.pm_id = x.pm_id															");
        query.append("				AND a.comp_no = x.comp_no														");
        query.append("			FOR XML PATH('')), 1, 1, '') AS equipDesc,											");
        query.append("        dbo.SFAIDTODESC(x.dept_id, '', 'DEPT' , '"+compNo+"') deptDesc,                       ");
        query.append("		 (SELECT description																	");
        query.append("		  FROM TAWKCTR																			");
        query.append("		  WHERE comp_no = x.comp_no																");
        query.append("		  AND wkctr_id = x.wkctr_id) wkCtrDesc,													");
        query.append("        (SELECT a.emp_name                                            						");
        query.append("         FROM   TAEMP a                                               						");
        query.append("         WHERE  a.emp_id = x.emp_id) empName,                         						");
        query.append("        dbo.SFACODE_TO_DESC(x.pm_type, x.wo_type+'_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') pmTypeDesc,         ");
        query.append("        dbo.SFACODE_TO_DESC(x.schedule_type, 'SCHEDULE_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') scheduleType,    ");
        query.append("        CONVERT(VARCHAR, cycle) + dbo.SFACODE_TO_DESC(x.period_type, 'PERIOD_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') cycleDesc,");
        query.append("        x.USAGE,                                                                              ");
        query.getDate("x.last_sch_date", "lastSchDate,");
        query.append("        x.is_active isActive,                                                                  ");
        query.append("        x.pm_id pmId,                                                                          ");
        query.append("        x.pm_type pmType,                                                                      ");
        query.append("        (SELECT param2 FROM TACDSYSD WHERE cdsysd_no=x.pm_type AND list_type= x.wo_type+'_TYPE') param             ");
        query.append("FROM    TAPMLST x                                                                              ");
        query.append("WHERE   1=1											                                         ");
        query.append(this.getWhere(maPmMstrCommonDTO,user));
        
        query.getOrderByQuery("x.pm_id DESC", maPmMstrCommonDTO.getOrderBy(), maPmMstrCommonDTO.getDirection());
        
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    public List findInsList(MaPmMstrCommonDTO maPmMstrCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = maPmMstrCommonDTO.getCompNo();

        query.append("SELECT                                                                                        ");
        query.append("        '' seqNo,                                                                             ");
        query.append("        '' isDelCheck,                                                                        ");
        query.append("        x.pm_no pmNo,                                                                         ");
        query.append("        x.description,                                                                        ");
        query.append("		STUFF((SELECT ',' + CASE b.eqctg_type WHEN 'MD' THEN '('+b.old_eq_no+')'+b.description ELSE b.description END												");
        query.append("			FROM TAPMEQUIP a, TAEQUIPMENT b														");
        query.append("			WHERE a.comp_no = b.comp_no															");
        query.append("				AND a.equip_id = b.equip_id														");
        query.append("				AND a.pm_id = x.pm_id															");
        query.append("				AND a.comp_no = x.comp_no														");
        query.append("			FOR XML PATH('')), 1, 1, '') AS equipDesc,											");
        query.append("        dbo.SFAIDTODESC(x.dept_id, '', 'DEPT' , '"+compNo+"') deptDesc,                       ");
        query.append("		 (SELECT description																	");
        query.append("		  FROM TAWKCTR																			");
        query.append("		  WHERE comp_no = x.comp_no																");
        query.append("		  AND wkctr_id = x.wkctr_id) wkCtrDesc,													");
        query.append("        (SELECT a.emp_name                                            						");
        query.append("         FROM   TAEMP a                                               						");
        query.append("         WHERE  a.emp_id = x.emp_id) empName,                         						");
        query.append("        dbo.SFACODE_TO_DESC(x.pm_type, x.wo_type+'_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') pmTypeDesc,         ");
        query.append("        dbo.SFACODE_TO_DESC(x.schedule_type, 'SCHEDULE_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') scheduleType,    ");
        query.append("        CONVERT(VARCHAR, cycle) + dbo.SFACODE_TO_DESC(x.period_type, 'PERIOD_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') cycleDesc,");
        query.append("        x.USAGE,                                                                              ");
        query.getDate("x.last_sch_date", "lastSchDate,");
        query.append("        x.is_active isActive,                                                                  ");
        query.append("        x.pm_id pmId,                                                                          ");
        query.append("        x.pm_type pmType,                                                                      ");
        query.append("        (SELECT param2 FROM TACDSYSD WHERE cdsysd_no=x.pm_type AND list_type= x.wo_type+'_TYPE') param             ");
        query.append("FROM    TAPMLST x                                                                              ");
        query.append("WHERE   1=1											                                         ");
        query.append(this.getWhere(maPmMstrCommonDTO,user));
        
        query.getOrderByQuery("x.pm_id DESC", maPmMstrCommonDTO.getOrderBy(), maPmMstrCommonDTO.getDirection());
        
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    public List findTrList(MaPmMstrCommonDTO maPmMstrCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = maPmMstrCommonDTO.getCompNo();

        query.append("SELECT                                                                                        ");
        query.append("        '' seqNo,                                                                             ");
        query.append("        '' isDelCheck,                                                                        ");
        query.append("        x.pm_no pmNo,                                                                         ");
        query.append("        x.description,                                                                        ");
        query.append("		STUFF((SELECT ',' + CASE b.eqctg_type WHEN 'MD' THEN '('+b.old_eq_no+')'+b.description ELSE b.description END												");
        query.append("			FROM TAPMEQUIP a, TAEQUIPMENT b														");
        query.append("			WHERE a.comp_no = b.comp_no															");
        query.append("				AND a.equip_id = b.equip_id														");
        query.append("				AND a.pm_id = x.pm_id															");
        query.append("				AND a.comp_no = x.comp_no														");
        query.append("			FOR XML PATH('')), 1, 1, '') AS equipDesc,											");
        query.append("        dbo.SFAIDTODESC(x.dept_id, '', 'DEPT' , '"+compNo+"') deptDesc,                       ");
        query.append("		 (SELECT description																	");
        query.append("		  FROM TAWKCTR																			");
        query.append("		  WHERE comp_no = x.comp_no																");
        query.append("		  AND wkctr_id = x.wkctr_id) wkCtrDesc,													");
        query.append("        (SELECT a.emp_name                                            						");
        query.append("         FROM   TAEMP a                                               						");
        query.append("         WHERE  a.emp_id = x.emp_id) empName,                         						");
        query.append("        dbo.SFACODE_TO_DESC(x.pm_type, x.wo_type+'_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') pmTypeDesc,         ");
        query.append("        dbo.SFACODE_TO_DESC(x.schedule_type, 'SCHEDULE_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') scheduleType,    ");
        query.append("        CONVERT(VARCHAR, cycle) + dbo.SFACODE_TO_DESC(x.period_type, 'PERIOD_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') cycleDesc,");
        query.append("        x.USAGE,                                                                              ");
        query.getDate("x.last_sch_date", "lastSchDate,");
        query.append("        x.is_active isActive,                                                                  ");
        query.append("        x.pm_id pmId,                                                                          ");
        query.append("        x.pm_type pmType,                                                                      ");
        query.append("        (SELECT param2 FROM TACDSYSD WHERE cdsysd_no=x.pm_type AND list_type= x.wo_type+'_TYPE') param             ");
        query.append("FROM    TAPMLST x                                                                              ");
        query.append("WHERE   1=1											                                         ");
        query.append(this.getWhere(maPmMstrCommonDTO,user));
        
        query.getOrderByQuery("x.pm_id DESC", maPmMstrCommonDTO.getOrderBy(), maPmMstrCommonDTO.getDirection());
        
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    public List findCalList(MaPmMstrCommonDTO maPmMstrCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = maPmMstrCommonDTO.getCompNo();

        query.append("SELECT                                                                                        ");
        query.append("        '' seqNo,                                                                             ");
        query.append("        '' isDelCheck,                                                                        ");
        query.append("        x.pm_no pmNo,                                                                         ");
        query.append("        x.description,                                                                        ");
        query.append("		STUFF((SELECT ',' + CASE b.eqctg_type WHEN 'MD' THEN '('+b.old_eq_no+')'+b.description ELSE b.description END												");
        query.append("			FROM TAPMEQUIP a, TAEQUIPMENT b														");
        query.append("			WHERE a.comp_no = b.comp_no															");
        query.append("				AND a.equip_id = b.equip_id														");
        query.append("				AND a.pm_id = x.pm_id															");
        query.append("				AND a.comp_no = x.comp_no														");
        query.append("			FOR XML PATH('')), 1, 1, '') AS equipDesc,											");
        query.append("        dbo.SFAIDTODESC(x.dept_id, '', 'DEPT' , '"+compNo+"') deptDesc,                       ");
        query.append("		 (SELECT description																	");
        query.append("		  FROM TAWKCTR																			");
        query.append("		  WHERE comp_no = x.comp_no																");
        query.append("		  AND wkctr_id = x.wkctr_id) wkCtrDesc,													");
        query.append("        (SELECT a.emp_name                                            						");
        query.append("         FROM   TAEMP a                                               						");
        query.append("         WHERE  a.emp_id = x.emp_id) empName,                         						");
        query.append("        dbo.SFACODE_TO_DESC(x.pm_type, x.wo_type+'_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') pmTypeDesc,         ");
        query.append("        dbo.SFACODE_TO_DESC(x.schedule_type, 'SCHEDULE_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') scheduleType,    ");
        query.append("        CONVERT(VARCHAR, cycle) + dbo.SFACODE_TO_DESC(x.period_type, 'PERIOD_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') cycleDesc,");
        query.append("        x.USAGE,                                                                              ");
        query.getDate("x.last_sch_date", "lastSchDate,");
        query.append("        x.is_active isActive,                                                                  ");
        query.append("        x.pm_id pmId,                                                                          ");
        query.append("        x.pm_type pmType,                                                                      ");
        query.append("        (SELECT param2 FROM TACDSYSD WHERE cdsysd_no=x.pm_type AND list_type= x.wo_type+'_TYPE') param             ");
        query.append("FROM    TAPMLST x                                                                              ");
        query.append("WHERE   1=1											                                         ");
        query.append(this.getWhere(maPmMstrCommonDTO,user));
        
        query.getOrderByQuery("x.pm_id DESC", maPmMstrCommonDTO.getOrderBy(), maPmMstrCommonDTO.getDirection());
        
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author jung7126
     * @version $Id: MaPmMstrListDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteList(String id, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	query.append("DELETE FROM TAPMLST					");
    	query.append("WHERE  pm_id	 = '"+id+"'				");
    	query.append("  AND  comp_no	 = '"+compNo+"'		");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    public int deletePmPart(String id, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	query = new QuerySqlBuffer();

    	query.append("DELETE FROM TAPMPART					");
    	query.append("WHERE  pm_id	 = '"+id+"'				");
    	query.append("  AND  comp_no	 = '"+compNo+"'		");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    public int deletePmPoint(String id, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	query = new QuerySqlBuffer();

    	query.append("DELETE FROM TAPMPOINT					");
    	query.append("WHERE  pm_id 		    = '"+id+"'		");
    	query.append("  AND  comp_no		= '"+compNo+"'	");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    public int deletePmEquip(String id, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	query = new QuerySqlBuffer();
    	
    	query.append("DELETE FROM TAPMEQUIP					");
    	query.append("WHERE  pm_id 		    = '"+id+"'		");
    	query.append("  AND  comp_no		= '"+compNo+"'	");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    
    /**
     * Filter 조건
     * @author  jung7126
     * @version $Id: MaPmMstrListDAO.java,v 1.0 2015/12/02 09:14:12 jung7126 Exp $
     * @since   1.0
     * 
     * @param maPmMstrCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaPmMstrCommonDTO maPmMstrCommonDTO, User user)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = user.getCompNo();
        if (!"".equals(maPmMstrCommonDTO.getPmId()))
        {
            query.getAndQuery("x.pm_id", maPmMstrCommonDTO.getPmId());
            return query.toString();
        }
        query.getLikeQuery("x.pm_no", maPmMstrCommonDTO.getPmNo());
        query.getAndQuery("x.cycle", maPmMstrCommonDTO.getCycle());
        query.getAndQuery("x.period_type", maPmMstrCommonDTO.getPeriodType());
        query.getLikeQuery("x.description", maPmMstrCommonDTO.getPmDesc());
        query.getDeptLevelQuery("x.dept_id", maPmMstrCommonDTO.getDeptId(), maPmMstrCommonDTO.getDeptDesc(), compNo);
        //작업종류
    	query.getSysCdQuery("x.wo_type", maPmMstrCommonDTO.getWoType(), maPmMstrCommonDTO.getWoTypeDesc(), "WO_TYPE", compNo,user.getLangId());
    	//작업형태
    	query.getSysCdQuery("x.pm_type", maPmMstrCommonDTO.getPmType(), maPmMstrCommonDTO.getPmTypeDesc(), "x.wo_type+'_TYPE'", compNo,user.getLangId());
        
        query.getCodeLikeQuery("x.emp_id", "(SELECT a.emp_name FROM TAEMP a WHERE a.emp_id = x.emp_id)", maPmMstrCommonDTO.getEmpId(), maPmMstrCommonDTO.getEmpName());
        
        if(!"".equals(maPmMstrCommonDTO.getPlfType())||!"".equals(maPmMstrCommonDTO.getPlfTypeDesc())){
        	query.append("AND x.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getSysCdQuery("b.plf_type", maPmMstrCommonDTO.getPlfType(), maPmMstrCommonDTO.getPlfTypeDesc(), "PLF_TYPE", compNo,user.getLangId());
            query.append("									)					");
        }
        if(!"".equals(maPmMstrCommonDTO.getEqCtgTypeId())||!"".equals(maPmMstrCommonDTO.getEqCtgTypeDesc())){
        	query.append("AND x.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getSysCdQuery("b.eqctg_type", maPmMstrCommonDTO.getEqCtgTypeId(), maPmMstrCommonDTO.getEqCtgTypeDesc(), "EQCTG_TYPE", compNo,user.getLangId());
            query.append("									)					");
        }
        if(!"".equals(maPmMstrCommonDTO.getEquipId())||!"".equals(maPmMstrCommonDTO.getEquipDesc())){
        	query.append("AND x.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getCodeLikeQuery("b.equip_id", "b.description+b.item_no", 
                    maPmMstrCommonDTO.getEquipId(), maPmMstrCommonDTO.getEquipDesc());
            query.append("									)					");
        }
        if(!"".equals(maPmMstrCommonDTO.getMainMngId())||!"".equals(maPmMstrCommonDTO.getMainMngName())){
        	query.append("AND x.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getCodeLikeQuery("b.main_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = b.main_mng_id AND a.comp_no='"+compNo+"')", 
                    maPmMstrCommonDTO.getMainMngId(), maPmMstrCommonDTO.getMainMngName());
            query.append("									)					");
        }
        if(!"".equals(maPmMstrCommonDTO.getSubMngId())||!"".equals(maPmMstrCommonDTO.getSubMngName())){
        	query.append("AND x.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getCodeLikeQuery("b.sub_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = b.sub_mng_id AND a.comp_no='"+compNo+"')", 
                    maPmMstrCommonDTO.getSubMngId(), maPmMstrCommonDTO.getSubMngName());
            query.append("									)					");
        }
        if(!"".equals(maPmMstrCommonDTO.getEqLocId())||!"".equals(maPmMstrCommonDTO.getEqLocDesc())){
        	query.append("AND x.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getEqLocLevelQuery("b.eqloc_id", maPmMstrCommonDTO.getEqLocId(), maPmMstrCommonDTO.getEqLocDesc(), compNo);
            query.append("									)					");
        }
        if(!"".equals(maPmMstrCommonDTO.getEqCtgId())||!"".equals(maPmMstrCommonDTO.getEqCtgDesc())){
        	query.append("AND x.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getEqCtgLevelQuery("b.eqctg_id", maPmMstrCommonDTO.getEqCtgId(), maPmMstrCommonDTO.getEqCtgDesc(), compNo);
            query.append("									)					");
        }
        if(!"".equals(maPmMstrCommonDTO.getIsLawEq())){
        	query.append("AND x.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getLikeQuery("b.is_law_eq", maPmMstrCommonDTO.getIsLawEq());
            query.append("									)					");
        }
        query.getWkCtrLevelQuery("x.wkctr_id", maPmMstrCommonDTO.getWkCtrId(), maPmMstrCommonDTO.getWkCtrDesc(), compNo);
        
        return query.toString();
    }
    
    public int insertCopyDetail(CommRevCommonDTO commRevCommonDTO, String eqlocId, User user, boolean revFlag)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	query.append("INSERT INTO TAPMLST                      ");
    	query.append("(                                        ");
    	query.append("    pm_id,           comp_no,            ");
    	query.append("    pm_no,						       ");
    	query.append("    description,        				   ");
    	query.append("    dept_id,                   		   ");
    	query.append("    pm_type,         schedule_type,      ");
    	query.append("    cycle,           period_type,        ");
    	query.append("    USAGE,           wo_res_bef,         ");
    	query.append("    init_wrk_date,  				 	   ");
    	query.append("    wo_type,         pm_categ,           ");
    	query.append("    emp_id,          eqloc_id,           ");
    	query.append("    is_active,       remark,             ");
    	query.append("    wkctr_id,		   wrkcallist_id, 	   ");
    	query.append("    revisionhist_id, revision_status,    ");
    	query.append("    is_last_version     				   ");
    	query.append(") SELECT                                 ");
    	query.append("    ?,               x.comp_no,          ");
    	
    	if(revFlag)
    	{
    		query.append("    "+commRevCommonDTO.getObjectId()+",     					");
    		query.append("    '['+(SELECT a.key_name FROM TALANG a WHERE a.key_type='LABEL' AND a.key_no='copied' AND a.lang = '"+user.getLangId()+"')+']'+x.description,      ");
    	}
    	else 
    	{
    		query.append("    x.pm_no,               			");
    		query.append("    x.description,      				");
    	}
    	
    	query.append("    x.dept_id,       				       ");
    	query.append("    x.pm_type,       x.schedule_type,    ");
    	query.append("    x.cycle,         x.period_type,      ");
    	query.append("    x.USAGE,         x.wo_res_bef,       ");
    	query.append("    CONVERT(VARCHAR, getDate()-1, 112), CONVERT(VARCHAR, getDate()-1, 112),    ");
    	query.append("    x.wo_type,       x.pm_categ,         ");
    	query.append("    x.emp_id,        x.eqloc_id,         ");
    	query.append("    ?, 			   x.remark,           ");
    	query.append("    x.wkctr_id,	   x.wrkcallist_id,    ");
    	query.append("    ?,	   		   ?,		           ");
    	query.append("    ?							           ");
    	query.append("	FROM TAPMLST x							");
    	query.append("	WHERE 1=1								");
    	query.append("	AND comp_no = ?							");
    	query.append("	AND pm_id   = ?							");

    	
    	Object[] objects = new Object[] {
                commRevCommonDTO.getObjectId()
    			,"N"
    			,commRevCommonDTO.getRevisionhistId()
    			,commRevCommonDTO.getRevisionStatusId()
    			,"N"
    			,user.getCompNo()
    			,commRevCommonDTO.getOldObjectId()
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	return rtnValue;
    }
    public int insertCopyEquip(String newId, String oldId, User user)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	query.append("INSERT INTO TAPMEQUIP(comp_no, pmequip_id,pm_id,equip_id)		");
    	query.append("SELECT x.comp_no, NEXT VALUE FOR dbo.SQAPMEQUIP_ID, ?, x.equip_id		");
    	query.append("	FROM TAPMEQUIP x											");
    	query.append("	WHERE 1=1													");
    	query.append("	AND comp_no = ?												");
    	query.append("	AND pm_id   = ?												");
    	
    	Object[] objects = new Object[] {
    			newId,
    			user.getCompNo(),
    			oldId
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	return rtnValue;
    }
    public int insertCopyPoint(String newId, String oldId, User user)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	query.append("INSERT INTO TAPMPOINT(     								");
    	query.append("			COMP_NO, PM_POINT_ID, PM_ID,					");
    	query.append("			STEP_NUM, EQASMB_ID, CHECK_POINT,				");
    	query.append("			CHECK_METHOD, FIT_BASIS, CHECK_TYPE,			");
    	query.append("			CHECK_MIN, CHECK_BASIS_VAL, CHECK_MAX,			");
    	query.append("			UOM, IS_ACTIVE, REMARK,							");
    	query.append("			STWRK_POINT_ID				)					");
    	query.append("SELECT 	COMP_NO, NEXT VALUE FOR SQAPM_POINT_ID, ?,				");
    	query.append("			STEP_NUM, EQASMB_ID, CHECK_POINT,				");
    	query.append("			CHECK_METHOD, FIT_BASIS, CHECK_TYPE,			");
    	query.append("			CHECK_MIN, CHECK_BASIS_VAL, CHECK_MAX,			");
    	query.append("			UOM, IS_ACTIVE, REMARK,							");
    	query.append("			STWRK_POINT_ID									");
    	query.append("	FROM TAPMPOINT x										");
    	query.append("	WHERE 1=1												");
    	query.append("	AND comp_no = ?											");
    	query.append("	AND pm_id   = ?											");
    	
    	Object[] objects = new Object[] {
    			newId,
    			user.getCompNo(),
    			oldId
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	return rtnValue;
    }
    
    public int insertCopySched(String newId, String oldId, User user)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("DECLARE @plusdate VARCHAR 											");
        query.append("SET @plusdate = CONVERT(VARCHAR, dateadd(MONTH, +12, getdate()), 112)	");
        query.append("EXEC dbo.SP_PM_MAKE_SCHEDULE_BYONE                             		");
        query.append("                  '"+user.getCompNo()+"'                       		");
        query.append("                 ,'"+newId+"'                                  		");
        query.append("                 ,'"+user.getUserId()+"'                       		");
        query.append("                 ,@plusdate											");
        
        this.getJdbcTemplate().execute(query.toString());
        
        return 0;
    }
    public int deleteQrCode(User loginUser) throws Exception
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("DELETE TAPMQRPRINT    ");
        query.append("WHERE  comp_no = ? 	");
        query.append("AND    user_id = ? 	");

        Object[] objects = new Object[]{
                loginUser.getCompNo()
                ,loginUser.getUserId()
        };

        int result = this.getJdbcTemplate().update(query.toString(),objects);

        return result;
    }
    
    public int insertQrCode(String id, User loginUser) {
		QuerySqlBuffer query = new QuerySqlBuffer();

		query = new QuerySqlBuffer();
    	
		 query.append("INSERT INTO TAPMQRPRINT (        ");
	        query.append("        comp_no               ");
	        query.append("        ,user_id              ");
	        query.append("        ,pm_id                ");
	        query.append(")                             ");
	        query.append("VALUES (                      ");
	        query.append("        ?             		");
	        query.append("        ,?             		");
	        query.append("        ,?               		");
	        query.append(")                             ");
    	
	        
	        Object[] objects = new Object[]{
	        		loginUser.getCompNo(),
	        		loginUser.getUserId(),
	        		id
	        };
	        
	        int result = this.getJdbcTemplate().update(query.toString(),objects);

	        return result;
	}
    public int insertListQrCode(MaPmMstrCommonDTO maPmMstrCommonDTO, User loginUser) {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query = new QuerySqlBuffer();
    	
    	query.append("INSERT INTO TAPMQRPRINT (        ");
    	query.append("        comp_no               ");
    	query.append("        ,user_id              ");
    	query.append("        ,pm_id                ");
    	query.append(")                             ");
    	query.append("SELECT x.comp_no, ?, x.pm_id  ");
    	query.append("FROM    TAPMLST x                                                                              ");
        query.append("WHERE   1=1											                                         ");
        query.append(this.getWhere(maPmMstrCommonDTO,loginUser));
    	
    	
    	Object[] objects = new Object[]{
    			loginUser.getUserId()
    	};
    	
    	int result = this.getJdbcTemplate().update(query.toString(),objects);
    	
    	return result;
    }
	@Override
	public int insertCopyEvtSchd(String newId, String oldId, User user) {
		// TODO Auto-generated method stub
		return 0;
	}
	@Override
	public int deletePmEventSched(String id, String compNo) {
		// TODO Auto-generated method stub
		return 0;
	}
	@Override
	public int updateRevStatus(String id, String compNo, String revStatus) {
		// TODO Auto-generated method stub
		return 0;
	}
	@Override
	public String findRevHistId(String id, String compNo) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public String findTotalCount(MaPmMstrCommonDTO maPmMstrCommonDTO, User user) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public int insertCopyStEqPoint(String newId, String oldId, User user) {
		// TODO Auto-generated method stub
		return 0;
	}
	@Override
	public int deleteStEqPoint(String id, String compNo) {
		// TODO Auto-generated method stub
		return 0;
	}
	@Override
	public int insertCopyEquip(String newId, String oldId, String copyEquipId, User user) {
		// TODO Auto-generated method stub
		return 0;
	}
}