package dream.work.pm.list.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import dream.work.pm.list.dao.WorkPmiDInsPointDetailDAO;
import dream.work.pm.list.dto.WorkPmiDInsCommonDTO;
import dream.work.pm.list.dto.WorkPmiDInsPointDetailDTO;

/**
 * WorkPmiDInsPoint Page - Detail DAO implements
 * @author youngjoo38
 * @version $Id: WorkPmiDInsPointDetailDAOOraImpl.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workPmiDInsPointDetailDAOTarget"
 * @spring.txbn id="workPmiDInsPointDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkPmiDInsPointDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkPmiDInsPointDetailDAO
{

    public WorkPmiDInsPointDetailDTO findDetail(WorkPmiDInsCommonDTO workPmiDInsCommonDTO, User user) 
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                            ");
        query.append("      ''                                              seqNo                       ");
        query.append("      , ''                                            isDelCheck                  ");
        query.append("      , y.step_num                                    stepNum                     ");
        query.append("      , CASE WHEN y.eqasmb_id IS NULL                                             ");
        query.append("           THEN y.eqasmb_desc                                                     ");
        query.append("           ELSE (SELECT description                                               ");
        query.append("                   FROM TAEQASMB                                                  ");
        query.append("                  WHERE comp_no = x.comp_no                                       ");
        query.append("                    AND eqasmb_id = y.eqasmb_id)                                  ");
        query.append("           END                                        eqAsmbDesc                  ");
        query.append("      , y.check_point                                 CHECKPOINT                  ");
        query.append("      , y.check_method                                checkMethod                 ");
        query.append("      , y.fit_basis                                   fitBasis                    ");
        query.append("      , y.check_type                                             checkTypeId      ");
        query.append("      , SFACODE_TO_DESC(y.check_type,'CHECK_TYPE','SYS','', ?)   checkTypeDesc    ");
        query.append("      , x.pm_point_rslt_status                                                       pmPointRsltStatusId                    ");
        query.append("      , SFACODE_TO_DESC(x.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS','', ?)   pmPointRsltStatusDesc                  ");
        query.append("      , y.check_min                                   checkMin                    ");
        query.append("      , y.check_basis_val                             checkBasisVal               ");
        query.append("      , y.check_max                                   checkMax                    ");
        query.append("      , y.check_min_dp                                checkMinDp                  ");
        query.append("      , y.check_basis_val_dp                          checkBasisValDp             ");
        query.append("      , y.check_max_dp                                checkMaxDp                  ");
        query.append("      , y.uom                                         uom                         ");
        query.append("      , y.is_active                                   isActive                    ");
        query.append("      , x.pmequip_id                                  pmEquipId                   ");
        query.append("      , y.REMARK                                      REMARK                      ");
        query.append("      , x.REMARK                                      insDetail                   ");
        query.append("      , x.pm_point_id                                 pmPointId                   ");
        query.append("      , x.result_value			                    rsltResultValue	            ");
        query.append("      , x.result_value_dp			                    resultValueDp               ");
        query.append("      , y.last_result_value		                    lastResultValue	            ");
        query.append("      , y.last_result_value_dp                        lastResultValueDp	        ");
        query.append("      , CASE WHEN x.pmsched_status = 'C' THEN x.result_value ELSE NVL(x.result_value, y.last_result_value) END     resultValue	");
        query.append("      , x.result_value2                               resultValue2                ");
        query.append("      , x.result_value3                               resultValue3                ");
        query.append("      , x.result_value2_dp                            resultValue2Dp              ");
        query.append("      , x.result_value3_dp                            resultValue3Dp              ");
        query.append("      , x.pminsdpoint_id                              pmInsDPointId               ");
        query.append("      , x.pminsdlist_id                               pmInsDListId                ");
        query.append("      , CASE WHEN NVL(y.check_min_dp,0)>0                                         ");
        query.append("             THEN TO_CHAR( y.check_min, 'FM9999999990.' || RPAD('0', y.check_min_dp, '0') )           ");
        query.append("             ELSE TO_CHAR(y.check_min)                                            ");
        query.append("         END                                                                      ");
        query.append("        ||' / '||                                                                 ");
        query.append("        CASE WHEN NVL(y.check_basis_val_dp,0)>0                                   ");
        query.append("                 THEN TO_CHAR( y.check_basis_val, 'FM9999999990.' || RPAD('0', y.check_basis_val_dp, '0') )           ");
        query.append("             ELSE TO_CHAR(y.check_basis_val)                                      ");
        query.append("            END                                                                   ");
        query.append("        ||' / '||                                                                 ");
        query.append("        CASE WHEN NVL(y.check_max_dp,0)>0                                         ");
        query.append("                 THEN TO_CHAR( y.check_max, 'FM9999999990.' || RPAD('0', y.check_max_dp, '0') )           ");
        query.append("             ELSE TO_CHAR(y.check_max)                                            ");
        query.append("            END                                                                   ");
        query.append("        ||' . ('||y.uom||')'                          checkValUom                 ");
        query.append("  , y.stwrk_point_id          stwrkPointId    ");
        query.append("  , (SELECT a.check_point                     ");
        query.append("     FROM TASTDCHECKPOINT a                   ");
        query.append("     WHERE a.std_check_point_id = y.stwrk_point_id)        stwrkPointDesc         ");

        query.append("FROM TAPMINSDPOINT x  JOIN TAPMPOINT y                                            ");
        query.append("ON x.comp_no = y.comp_no                                                          ");
        query.append("AND x.pm_point_id = y.pm_point_id                                                 ");

        query.append("WHERE 1=1                                                                         ");
        query.append("AND    x.comp_no    = ?                                                           ");
        query.append("AND    x.pminsdpoint_id    = ?                                                    ");
        
        Object[] objects = new Object[] {
                 user.getLangId()
               , user.getCompNo()
               , user.getCompNo()
               , workPmiDInsCommonDTO.getPmInsDPointId()
        };
    
        WorkPmiDInsPointDetailDTO workPmiDInsPointDetailDTO = 
                (WorkPmiDInsPointDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new WorkPmiDInsPointDetailDTO()));
        
        return workPmiDInsPointDetailDTO;
        
    }
    

    public int insertDetail(WorkPmiDInsPointDetailDTO workPmiDInsPointDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        int rtnValue2  = 0;

        query.append("INSERT INTO TAPMPOINT                      ");
        query.append("    (eqasmb_id,                            ");
        query.append("     step_num,        eqasmb_desc,         ");
        query.append("     check_point,     check_method,        ");
        query.append("     fit_basis,       check_type,          ");
        query.append("     check_min,       check_basis_val,     ");
        query.append("     check_max,       uom,                 ");
        query.append("     is_active,       remark,              ");
        query.append("     stwrk_point_id                        ");
        query.append("    ,check_min_dp                          ");
        query.append("    ,check_basis_val_dp                    ");
        query.append("    ,check_max_dp                          ");
        query.append("    )    VALUES    (                       ");
        query.append("     ?,                ?,                  ");
        query.append("     ?,                ?,                  ");
        query.append("     ?,                ?,                  ");
        query.append("     ?,                ?,                  ");
        query.append("     ?,                ?,                  ");
        query.append("     ?,                ?,                  ");
        query.append("     ?,                ?,                  ");
        query.append("     ?,                ?,                  ");
        query.append("     ?                                     ");
        query.append("    ,?                                     ");
        query.append("    ,?                                     ");
        query.append("    ,?                                     ");
        query.append("    )                                      ");
        
        
        Object[] objects = new Object[] {
                workPmiDInsPointDetailDTO.getEqAsmbId()
              , CommonUtil.getRowMoneyToNum(workPmiDInsPointDetailDTO.getStepNum())
              , workPmiDInsPointDetailDTO.getEqAsmbDesc()
              , workPmiDInsPointDetailDTO.getCheckPoint()
              , workPmiDInsPointDetailDTO.getCheckMethod()
              , workPmiDInsPointDetailDTO.getFitBasis()
              , workPmiDInsPointDetailDTO.getCheckTypeId()
              , workPmiDInsPointDetailDTO.getCheckMin()
              , workPmiDInsPointDetailDTO.getCheckBasisVal()
              , workPmiDInsPointDetailDTO.getCheckMax()
              , workPmiDInsPointDetailDTO.getUom()
              , workPmiDInsPointDetailDTO.getIsActive()
              , workPmiDInsPointDetailDTO.getRemark()
              , workPmiDInsPointDetailDTO.getStwrkPointId()
              , CommonUtil.getRowMoneyToNum(workPmiDInsPointDetailDTO.getCheckMinDp())
              , CommonUtil.getRowMoneyToNum(workPmiDInsPointDetailDTO.getCheckBasisValDp())
              , CommonUtil.getRowMoneyToNum(workPmiDInsPointDetailDTO.getCheckMaxDp())
        };
        
        rtnValue =  getJdbcTemplate().update(query.toString(), objects);
        
        
        query.append("INSERT INTO TAPMINSDPOINT                  ");
        query.append("    (comp_no,         pminsdpoint_id,      ");
        query.append("     pm_id,           pminsdlist_id,       ");
        query.append("     pm_point_id,     pm_point_rslt_status,");
        query.append("     result_value,   result_value2,       ");
        query.append("     result_value3,   remark               ");
        query.append("    ,result_value_dp                       ");
        query.append("    ,result_value_dp2                      ");
        query.append("    ,result_value_dp3                      ");
        query.append("    )    VALUES    (                       ");
        query.append("     ?,                ?,                  ");
        query.append("     ?,                ?,                  ");
        query.append("     ?,                ?,                  ");
        query.append("     ?,                ?,                  ");
        query.append("     ?,                ?                   ");
        query.append("   ,?                                      ");
        query.append("   ,?                                      ");
        query.append("   ,?                                      ");
        query.append("    )                                      ");
        
        
        objects = new Object[] {
                user.getCompNo()
                , workPmiDInsPointDetailDTO.getPmInsDPointId() 
                , workPmiDInsPointDetailDTO.getPmId()
                , workPmiDInsPointDetailDTO.getPmInsDListId()  
                , workPmiDInsPointDetailDTO.getPmPointId()
                , workPmiDInsPointDetailDTO.getPmPointRsltStatus()
                , CommonUtil.getRowMoneyToNum(workPmiDInsPointDetailDTO.getResultValue())
                , CommonUtil.getRowMoneyToNum(workPmiDInsPointDetailDTO.getResultValue2())
                , CommonUtil.getRowMoneyToNum(workPmiDInsPointDetailDTO.getResultValue3())
                , workPmiDInsPointDetailDTO.getInsDetail()
                , CommonUtil.getRowMoneyToNum(workPmiDInsPointDetailDTO.getResultValueDp())
                , CommonUtil.getRowMoneyToNum(workPmiDInsPointDetailDTO.getResultValue2Dp())
                , CommonUtil.getRowMoneyToNum(workPmiDInsPointDetailDTO.getResultValue3Dp())
        };
        
        rtnValue2 =  getJdbcTemplate().update(query.toString(), objects);
        
        rtnValue = rtnValue*rtnValue2;
        
        return rtnValue;
    }

    public String getId(WorkPmiDInsPointDetailDTO workPmiDInsPointDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT eqasmb_id      ");
        query.append("FROM TAEQASMB         ");
        query.append("WHERE comp_no = ?     ");
        query.getLikeQuery("description", workPmiDInsPointDetailDTO.getEqAsmbDesc());
        
        Object[] objects = new Object[] {
                user.getCompNo()
        };
        
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString(), objects));

    }
    public int updateDetail(WorkPmiDInsPointDetailDTO workPmiDInsPointDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        int rtnValue  = 0;

        query.append("UPDATE TAPMINSDPOINT SET             ");
        query.append("  pm_point_rslt_status    = ?        ");
        query.append(", result_value           = ?        ");
        query.append(", result_value2           = ?        ");
        query.append(", result_value3           = ?        ");
        query.append(", result_value_dp        = ?        ");
        query.append(", result_value2_dp        = ?        ");
        query.append(", result_value3_dp        = ?        ");
        query.append(", remark                  = ?        ");
        query.append("WHERE  comp_no            = ?        ");
        query.append("  AND  pminsdpoint_id      = ?        ");

        Object[] objects = new Object[] {
                workPmiDInsPointDetailDTO.getPmPointRsltStatusId()
              , CommonUtil.getRowMoneyToNum(workPmiDInsPointDetailDTO.getResultValue())
              , CommonUtil.getRowMoneyToNum(workPmiDInsPointDetailDTO.getResultValue2())
              , CommonUtil.getRowMoneyToNum(workPmiDInsPointDetailDTO.getResultValue3())
              , CommonUtil.getRowMoneyToNum(workPmiDInsPointDetailDTO.getResultValueDp())
              , CommonUtil.getRowMoneyToNum(workPmiDInsPointDetailDTO.getResultValue2Dp())
              , CommonUtil.getRowMoneyToNum(workPmiDInsPointDetailDTO.getResultValue3Dp())
              , workPmiDInsPointDetailDTO.getInsDetail()
              , user.getCompNo()
              , workPmiDInsPointDetailDTO.getPmInsDPointId()
        };
        
        rtnValue =  getJdbcTemplate().update(query.toString(), objects);
        
        return rtnValue;
    }
    public int deleteNgPoint(WorkPmiDInsPointDetailDTO workPmiDInsPointDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	Object[] objects;
        	query.append("DELETE TAWONGPOINT									");
        	query.append("WHERE comp_no = ?										");
        	query.append("AND	pminsdpoint_id = ?								");
        	
        	objects = new Object[] {
        			user.getCompNo(),
        			workPmiDInsPointDetailDTO.getPmInsDPointId()
        	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    
    public int mergeNgPoint(WorkPmiDInsPointDetailDTO workPmiDInsPointDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("MERGE INTO TAWONGPOINT a																						");
    	query.append("USING(	SELECT 	? pmInsdPointId,																			");
    	query.append("					? pminsdlist_id,																			");
    	query.append("					? pm_point_id,																				");
    	query.append("					? pm_point_rslt_status,																		");
    	query.append("					? result_value,																				");
    	query.append("					? remark,																					");
    	query.append("					? compNo																					");
    	query.append("			FROM DUAL) b																						");
    	query.append("ON(	a.comp_no = b.compNo																					");
    	query.append("	AND a.pminsdlist_id = b.pminsdlist_id																		");
    	query.append("	AND a.pminsdpoint_id = b.pmInsdPointId	)																	");
    	query.append("WHEN MATCHED THEN																								");
    	query.append("	UPDATE SET 	a.pm_point_rslt_status = b.pm_point_rslt_status,												");
    	query.append("				a.pm_point_rep_status = b.pm_point_rslt_status,													");
    	query.append("				a.result_value = b.result_value,																");
    	query.append("				a.remark = b.remark																				");
    	query.append("WHEN NOT MATCHED THEN																							");
    	query.append("	INSERT (a.comp_no,	a.wongpoint_id,			a.pm_point_id,	a.pmi_type,		a.pminsdpoint_id,				");
    	query.append("			a.pminsdlist_id,	a.pm_point_rslt_status, a.pm_point_rep_status,	a.actual_date,	a.result_value,	a.remark					)	");
    	query.append("	VALUES (b.compNo,	sqawongpoint_id.nextval,b.pm_point_id,	?,				b.pmInsdPointId,					");
    	query.append("			b.pminsdlist_id,	b.pm_point_rslt_status,	b.pm_point_rslt_status,	to_char(sysdate,'yyyymmdd'),b.result_value, b.remark		)	");
    	
    	Object[] objects = new Object[] {
    			workPmiDInsPointDetailDTO.getPmInsDPointId()
    			,workPmiDInsPointDetailDTO.getPmInsDListId()
    			,workPmiDInsPointDetailDTO.getPmPointId()
    			,workPmiDInsPointDetailDTO.getPmPointRsltStatusId()
                , CommonUtil.getRowMoneyToNum(workPmiDInsPointDetailDTO.getResultValue())
    			,workPmiDInsPointDetailDTO.getRemark()
    			,user.getCompNo()
    			,"DINS"
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}
