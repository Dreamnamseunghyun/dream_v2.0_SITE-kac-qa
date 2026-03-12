package dream.work.pm.list.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.pm.list.dao.MaPmMstrPointListDAO;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;

/**
 * 검사항목 목록 dao
 * @author  jung7126
 * @version $Id: MaPmMstrPointListDAO.java,v 1.0 2015/12/02 09:14:12 jung7126 Exp $
 * @since   1.0
 * @spring.bean id="maPmMstrPointListDAOTarget"
 * @spring.txbn id="maPmMstrPointListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPmMstrPointListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaPmMstrPointListDAO
{
    /**
     * grid find
     * @author  jung7126
     * @version $Id: MaPmMstrPointListDAO.java,v 1.0 2015/12/02 09:14:12 jung7126 Exp $
     * @since   1.0
     * 
     * @param maPmMstrCommonDTO
     * @param loginUser
     * @return List
     */
    public List findPointList(MaPmMstrCommonDTO maPmMstrCommonDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT																	");
        query.append("		''	 						seqNo,									");
        query.append("		'' 							isDelCheck,								");
        query.append("		x.step_num stepNum,													");
        query.append("		x.pm_group_no pmGroupNo,											");
        query.append("		CASE WHEN x.eqasmb_id IS NULL 										");
        query.append("			 THEN x.eqasmb_desc 											");
        query.append("           ELSE (SELECT description                                       ");
        query.append("                   FROM TAEQASMB                                          ");
        query.append("                  WHERE comp_no = x.comp_no                               ");
        query.append("                    AND eqasmb_id = x.eqasmb_id)  						");
        query.append("           END eqAsmbDesc,   												");
        query.append("		x.check_point CHECKPOINT,											");
        query.append("		x.check_method checkMethod,											");
        query.append("		x.fit_basis fitBasis,												");
        query.append("		x.FIRST_FIT_BASIS firstFitBasis,									");
        query.append("		SFACODE_TO_DESC(x.check_type,'CHECK_TYPE','SYS','','"+loginUser.getLangId()+"') checkTypeDesc,	");
		query.append("        CASE WHEN NVL(x.check_min_dp,0)>0      							");
		query.append("             THEN TO_CHAR( x.check_min, 'FM9999999990.' || RPAD('0', x.check_min_dp, '0') )          ");
		query.append("             ELSE TO_CHAR(x.check_min)         							");
		query.append("         END                   						checkMin        	");
		query.append("      , CASE WHEN NVL(x.check_basis_val_dp,0)>0      						");
		query.append("             THEN TO_CHAR( x.check_basis_val, 'FM9999999990.' || RPAD('0', x.check_basis_val_dp, '0') )          ");
		query.append("             ELSE TO_CHAR(x.check_basis_val)         						");
		query.append("         END                   						checkBasisVal       ");
		query.append("      , CASE WHEN NVL(x.check_max_dp,0)>0      							");
		query.append("             THEN TO_CHAR( x.check_max, 'FM9999999990.' || RPAD('0', x.check_max_dp, '0') )          ");
		query.append("             ELSE TO_CHAR(x.check_max)         							");
		query.append("         END                   						checkMax,        	");
		query.append("		x.init_basis_val initBasisVal,										");
        query.append("		x.mod_val modVal,													");
        query.append("		x.mod_date modDate,													");
        query.append("		SFACODE_TO_DESC(x.mod_reason,'MOD_REASON','SYS','','"+loginUser.getLangId()+"') modReason,	");
        query.append("		x.uom uom,															");
        query.append("		x.is_active isActive,												");
        query.append("      x.pmequip_id pmEquipId,                                             ");
        query.append("      x.remark remark,                                               		");
        query.append("  	(SELECT b.cycle || ' ' || SFACODE_TO_DESC(b.period_type,'PERIOD_TYPE','SYS','','"+loginUser.getLangId()+"')		");
        query.append("  	   FROM TASTEQPOINT b                 								");
        query.append("  	  WHERE 1=1															");
        query.append("      	AND b.pm_point_id = x.pm_point_id              					");
        query.append("  	) 	cycle,		          											");
        query.append("		x.pm_point_id               pmPointId								");
		query.append("      , CASE WHEN NVL(x.last_result_value_dp,0)>0      							");
		query.append("             THEN TO_CHAR( x.last_result_value, 'FM9999999990.' || RPAD('0', x.last_result_value_dp, '0') )          ");
		query.append("             ELSE TO_CHAR(x.last_result_value)         							");
		query.append("         END                   						lastResultValue        	");
        query.append("	   , x.pm_point_no              pmPointNo								");
        query.append("	   , x.FIRST_STD_VALUE          firstStdValue							");
        query.append("FROM TAPMPOINT x															");
        query.append("WHERE 1=1																	");
        query.append(this.getWhere(maPmMstrCommonDTO,loginUser));
	    query.getOrderByQuery("x.step_num", maPmMstrCommonDTO.getOrderBy(), maPmMstrCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maPmMstrCommonDTO.getIsLoadMaxCount(), maPmMstrCommonDTO.getFirstRow()));
    }
    
    private String getWhere(MaPmMstrCommonDTO maPmMstrCommonDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.getAndNumKeyQuery("x.pm_id", maPmMstrCommonDTO.getPmId());
    	query.getStringEqualQuery("x.comp_no", loginUser.getCompNo());
    	query.getAndQuery("x.pmequip_id", maPmMstrCommonDTO.getPmEquipId());
    	if (!"".equals(maPmMstrCommonDTO.getPmPointId()))
        {
            query.getAndNumKeyQuery("x.pm_point_id", maPmMstrCommonDTO.getPmPointId());
            return query.toString();
        }
    	
    	return query.toString();
    }
    
    /**
     * delete
     * @author jung7126
     * @version $Id: MaPmMstrPointListDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deletePointList(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();

    	String woPointId=id;
    	
    	query.append("DELETE FROM TAPMPOINT							");
    	query.append("WHERE  pm_point_id 		= '"+woPointId+"'	");
    	query.append("  AND  comp_no		= '"+compNo+"'			");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    public int deleteStEqPointList(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();

    	String woPointId=id;
    	
    	query.append("DELETE FROM TASTEQPOINT						");
    	query.append("WHERE  pm_point_id 	= '"+woPointId+"'		");
    	query.append("  AND  comp_no		= '"+compNo+"'			");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: RcmSysEqListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmSysEqDetailDTO
     * @param maPmMstrCommonDTO
     * @return
     */
    public int inputList(MaPmMstrCommonDTO maPmMstrCommonDTO, String multiKey) {
    	QueryBuffer query = new QueryBuffer();
    	String compNo = maPmMstrCommonDTO.getCompNo();
    	
    	query.append("MERGE INTO TAPMPOINT A                  							");
    	query.append("USING(    SELECT                                         			");
    	query.append("                 comp_no,           ? pm_point_id,                ");
    	query.append("                 ? pm_id,           ? pmequip_id,                 ");
    	query.append("                 step_num,          eqasmb_id,            		");
    	query.append("                 check_point,       check_method,         		");
    	query.append("                 fit_basis,         check_type,           		");
    	query.append("                 check_min,         check_basis_val,      		");
    	query.append("                 check_max,         uom,                  		");
    	query.append("                 is_active,         REMARK,                		");
    	query.append("                 stwrk_point_no,    std_check_point_id,      		");
    	query.append("                 stwrk_point_id,    eqasmb_desc,                  ");
    	query.append("                 check_point1,      check_point2,                 ");
    	query.append("                 check_point3,      check_point4,                 ");
    	query.append("                 stwrk_group_no					                ");
    	query.append("          FROM   TASTWRKPOINT x              						");
    	query.append("          WHERE  stwrk_point_id =? 								");
    	query.append("            AND  comp_no=?										");
    	query.append(" ) b                   											");
    	query.append("ON(   A.pm_point_no = b.stwrk_point_no   							");
    	query.append("  AND A.comp_no = b.comp_no               						");
    	query.append("  AND A.pm_id = b.pm_id               							");
    	query.append("   )                                               				");
    	query.append("WHEN NOT MATCHED THEN                    							");
    	query.append("  INSERT (                               							");
    	query.append("     comp_no,           pm_point_id,          		            ");
    	query.append("     pm_id,             pmequip_id,           		            ");
    	query.append("     step_num,          eqasmb_id,            		            ");
    	query.append("     check_point,       check_method,         		            ");
    	query.append("     fit_basis,         check_type,           		            ");
    	query.append("     check_min,         check_basis_val,      		            ");
    	query.append("     check_max,         uom,                  		            ");
    	query.append("     is_active,         REMARk,                		            ");
    	query.append("     pm_point_no,       std_check_point_id,    		            ");
    	query.append("     stwrk_point_id,    eqasmb_desc,                     			");
    	query.append("     check_point1,      check_point2,                 			");
    	query.append("     check_point3,      check_point4,                 			");
    	query.append("     pm_group_no,		  FIRST_FIT_BASIS              				");
    	query.append("         )                               							");
    	query.append("  VALUES (														");
    	query.append("     b.comp_no,           b.pm_point_id,          		        ");
    	query.append("     b.pm_id,             b.pmequip_id,           		        ");
    	query.append("     b.step_num,          b.eqasmb_id,            		        ");
    	query.append("     b.check_point,       b.check_method,         		        ");
    	query.append("     b.fit_basis,         b.check_type,           		        ");
    	query.append("     b.check_min,         b.check_basis_val,      		        ");
    	query.append("     b.check_max,         b.uom,                  		        ");
    	query.append("     b.is_active,         b.REMARk,                		        ");
    	query.append("     b.stwrk_point_no,    b.std_check_point_id,    		        ");
    	query.append("     b.stwrk_point_id,    b.eqasmb_desc,                     		");
    	query.append("     b.check_point1,      b.check_point2,                			");
    	query.append("     b.check_point3,      b.check_point4,                			");
    	query.append("     b.stwrk_group_no,	b.fit_basis	               				");
    	query.append("         )                   										");


    	Object[] objects = new Object[] {
    			maPmMstrCommonDTO.getPmPointId()
    			,maPmMstrCommonDTO.getPmId()
    			,maPmMstrCommonDTO.getPmEquipId()
    			,multiKey
    			,compNo
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
	public int inputStdPointList(MaPmMstrCommonDTO maPmMstrCommonDTO, String multiKey) {
		QueryBuffer query = new QueryBuffer();
    	String compNo = maPmMstrCommonDTO.getCompNo();
    	
    	query.append("MERGE INTO TASTEQPOINT A                  									");
    	query.append("USING(    SELECT                                         						");
    	query.append("                 comp_no,          stwrk_point_no pmPointNo,                  ");
    	query.append("                 schedule_type,    CYCLE,                             		");
    	query.append("                 period_type,      USAGE,                              		");
    	query.append("                 is_force,         is_stopeq,                           		");
    	query.append("                 is_funcins,       min_arith,                           		");
    	query.append("                 max_arith,        min_arith_type,                    		");
    	query.append("                 max_arith_type,   fins_type,                          		");
    	query.append("                 ? pm_id                                                		");
    	query.append("          FROM   TASTWRKPOINT x              									");
    	query.append("          WHERE  stwrk_point_id =? 											");
    	query.append("            AND  comp_no=?													");
    	query.append("      ) b                   													");
    	query.append("ON(    A.pm_point_no = b.pmPointNo   											");
    	query.append("   AND A.comp_no = b.comp_no               									");
    	query.append("   AND A.pm_id =  b.pm_id             										");
    	query.append("   )                                               							");
    	query.append("WHEN NOT MATCHED THEN                    										");
    	query.append("  INSERT (                               										");
    	query.append("         comp_no,          pm_point_id,                       	         	");
    	query.append("         pm_id,            pm_point_no,                          	         	");
    	query.append("         schedule_type,    CYCLE,                             	         	");
    	query.append("         period_type,      USAGE,                              	         	");
    	query.append("         is_force,         is_stopeq,                           	         	");
    	query.append("         is_funcins,       min_arith,                           	         	");
    	query.append("         max_arith,        min_arith_type,                    	         	");
    	query.append("         max_arith_type,   fins_type                          	         	");
    	query.append("         )                               										");
    	query.append("  VALUES (																	");
    	query.append("         b.comp_no         ,?													");
    	query.append("         ,?     			 ,b.pmPointNo   									");
    	query.append("         ,b.schedule_type  ,b.CYCLE											");
    	query.append("         ,b.period_type    ,b.USAGE                             				");
    	query.append("         ,b.is_force       ,b.is_stopeq                          				");
    	query.append("         ,b.is_funcins     ,b.min_arith                           			");
    	query.append("         ,b.max_arith      ,b.min_arith_type                   				");
    	query.append("         ,b.max_arith_type ,b.fins_type              							");
    	query.append("         )              														");


    	Object[] objects = new Object[] {
    			maPmMstrCommonDTO.getPmId()
    			,multiKey
    			,compNo
    			,maPmMstrCommonDTO.getPmPointId()
    			,maPmMstrCommonDTO.getPmId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
	}
    
    /**
     * grid find
     * @author  jung7126
     * @version $Id: MaPmMstrPointListDAO.java,v 1.0 2015/12/02 09:14:12 jung7126 Exp $
     * @since   1.0
     * 
     * @param maPmMstrCommonDTO
     * @param loginUser
     * @return List
     */
    public List findStdList(MaPmMstrCommonDTO maPmMstrCommonDTO, String compNo)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("  SELECT                                                                          ");
        query.append("		x.pm_point_id pmPointId,                                          ");
        query.append("  	(               ");
        query.append("    	SELECT  result_value           ");
        query.append("  	FROM 	TAPMINSPOINT b                 ");
        query.append("  	WHERE 	(SELECT y.stwrk_point_id FROM TAPMPOINT y WHERE b.pm_point_id=y.pm_point_id  ) =  x.stwrk_point_id        ");
        query.append("      AND 	result_value IS NOT NULL                ");
        query.append("      AND 	(SELECT y.work_kind FROM TAPMLST y WHERE b.pm_id=y.pm_id)='FPOSINS'           ");
        query.append("      AND 	pminssched_id = (SELECT MAX(c.pminssched_id) FROM TAPMINSPOINT c   WHERE (SELECT y.stwrk_point_id FROM TAPMPOINT y WHERE b.pm_point_id=y.pm_point_id  ) =  x.stwrk_point_id       ");
        query.append("      AND 	result_value IS NOT NULL                ");
        query.append("      AND 	(SELECT y.work_kind FROM TAPMLST y WHERE b.pm_id=y.pm_id)='FPOSINS'    )          ");
        query.append("  	)lastPmResult,          ");
        query.append("  (SELECT y.min_arith FROM TASTWRKPOINT y WHERE x.stwrk_point_id=y.stwrk_point_id AND x.comp_no=y.comp_no)minArith,       ");
        query.append("  (SELECT y.max_arith FROM TASTWRKPOINT y WHERE x.stwrk_point_id=y.stwrk_point_id AND x.comp_no=y.comp_no)maxArith,       ");
        query.append("  (SELECT y.min_arith_type FROM TASTWRKPOINT y WHERE x.stwrk_point_id=y.stwrk_point_id AND x.comp_no=y.comp_no)minArithType,                                              ");
        query.append("  (SELECT y.max_arith_type FROM TASTWRKPOINT y WHERE x.stwrk_point_id=y.stwrk_point_id AND x.comp_no=y.comp_no)maxArithType       ");
        query.append("FROM TAPMPOINT x                                                                  ");
        query.append("WHERE 1=1                 ");
        query.append("AND x.comp_no= '"+compNo+"'                 ");
        query.append("AND x.pm_id= '"+maPmMstrCommonDTO.getPmId()+"'                 ");
        query.append("AND   (                       ");
        query.append("    SELECT result_value           ");
        query.append("  FROM TAPMINSPOINT b                 ");
        query.append("  WHERE (SELECT y.stwrk_point_id FROM TAPMPOINT y WHERE b.pm_point_id=y.pm_point_id  ) =  x.stwrk_point_id        ");
        query.append("      AND result_value IS NOT NULL                ");
        query.append("        AND (SELECT y.work_kind FROM TAPMLST y WHERE b.pm_id=y.pm_id)='FPOSINS'           ");
        query.append("        AND pminssched_id = (SELECT MAX(c.pminssched_id) FROM TAPMINSPOINT c   WHERE (SELECT y.stwrk_point_id FROM TAPMPOINT y WHERE b.pm_point_id=y.pm_point_id  ) =  x.stwrk_point_id       ");
        query.append("      AND result_value IS NOT NULL                ");
        query.append("        AND (SELECT y.work_kind FROM TAPMLST y WHERE b.pm_id=y.pm_id)='FPOSINS'    )          ");
        query.append("  )  IS NOT NULL      ");


        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: RcmSysEqListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmSysEqDetailDTO
     * @param maPmMstrCommonDTO
     * @return
     */
    public int updateCheckData(String pmpointId, String minVal, String maxVal, String lastpmResult, String compNo)
    {
        QueryBuffer query = new QueryBuffer();
        
        
        query.append("UPDATE TAPMPOINT SET      ");
        
        if(minVal!=null)
        {
            query.append("    check_min       = '"+minVal+"',  ");
        }
        if(maxVal!=null)
        {
            query.append("    check_max       = '"+maxVal+"',  ");
        }
        if(lastpmResult!=null)
        {
            query.append("    check_basis_val = '"+lastpmResult+"',  ");
        }
        query.append("    pm_point_id       = ?  ");
        query.append("WHERE pm_point_id   = ?   ");
        query.append("  AND comp_no       = ?   ");
        
        Object[] objects = new Object[] {
                pmpointId
                ,pmpointId                
                ,compNo
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }

	@Override
	public int inputFinfoList(MaPmMstrCommonDTO maPmMstrCommonDTO, String multiKey) 
	{
		QueryBuffer query = new QueryBuffer();
    	String compNo = maPmMstrCommonDTO.getCompNo();
    	
    	query.append("MERGE INTO TAPMPOINT A                                              		");
    	query.append("USING(    SELECT                                                     		");
    	query.append("                 comp_no,           ? pm_point_id,               			");
    	query.append("                 ? pm_id,           ? pmequip_id,                 		");
    	query.append("                 step_num,          eqasmb_id,                    		");
    	query.append("                 check_point,       check_method,                 		");
    	query.append("                 check_type,                   							");
    	query.append("                 NVL(fit_basis, FIRST_FIT_BASIS) fit_basis,               ");
		query.append("                 NVL((select xx.MIN_ARITH_VAL from TASTEQPOINT xx where x.comp_no = xx.comp_no and x.pm_point_id = xx.pm_point_id) ,check_min) check_min,	");
		query.append("                 NVL(check_basis_val, FIRST_STD_VALUE) check_basis_val,	");
		query.append("                 NVL((select xx.MAX_ARITH_VAL from TASTEQPOINT xx where x.comp_no = xx.comp_no and x.pm_point_id = xx.pm_point_id) ,check_max) check_max,	");
		query.append("                 uom,                          							");
    	query.append("                 is_active,         REMARK,                        		");
    	query.append("                 pm_point_no,       std_check_point_id,              		");
    	query.append("                 stwrk_point_id,    eqasmb_desc,                  		");
    	query.append("                 pm_point_id selPmPointId                  				");
    	query.append("          FROM   TAPMPOINT x                                      		");
    	query.append("          WHERE  pm_point_id =?                                 			");
    	query.append("            AND  comp_no=?                                        		");
    	query.append(" ) b                                                               		");
    	query.append("ON(   A.pm_point_no = b.pm_point_no                               		");
    	query.append("  AND A.comp_no = b.comp_no                                       		");
    	query.append("  AND A.pm_id = b.pm_id                                           		");
    	query.append("   )                                                               		");
    	query.append("WHEN NOT MATCHED THEN                                                		");
    	query.append("  INSERT (                                                           		");
    	query.append("     comp_no,           pm_point_id,                              		");
    	query.append("     pm_id,             pmequip_id,                               		");
    	query.append("     step_num,          eqasmb_id,                                		");
    	query.append("     check_point,       check_method,                             		");
    	query.append("     check_type,                               							");
    	query.append("     fit_basis,                                        					");
    	query.append("     check_min,         check_basis_val,                          		");
    	query.append("     check_max,         uom,                                      		");
    	query.append("     is_active,         REMARk,                                    		");
    	query.append("     pm_point_no,       std_check_point_id,                        		");
    	query.append("     stwrk_point_id,    eqasmb_desc                                  		");
    	query.append("         )                                                           		");
    	query.append("  VALUES (                                                        		");
    	query.append("     b.comp_no,           b.pm_point_id,                          		");
    	query.append("     b.pm_id,             b.pmequip_id,                           		");
    	query.append("     b.step_num,          b.eqasmb_id,                            		");
    	query.append("     b.check_point,       b.check_method,                         		");
    	query.append("     b.check_type,                           								");
    	query.append("     b.fit_basis,                                    						");
    	query.append("     b.check_min,         b.check_basis_val,                      		");
    	query.append("     b.check_max,         b.uom,                                  		");
    	query.append("     b.is_active,         b.REMARk,                                		");
    	query.append("     b.pm_point_no,       b.std_check_point_id,                    		");
    	query.append("     b.stwrk_point_id,    b.eqasmb_desc                              		");
    	query.append("         )                                                           		");



    	Object[] objects = new Object[] {
    			maPmMstrCommonDTO.getPmPointId()
    			,maPmMstrCommonDTO.getPmId()
    			,maPmMstrCommonDTO.getPmEquipId()
    			,multiKey
    			,compNo
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public String findTotalCount(MaPmMstrCommonDTO maPmMstrCommonDTO, User loginUser) {

		QueryBuffer query = new QueryBuffer();

		query.append("SELECT                                                    ");
		query.append("       COUNT(1)                                           ");
		query.append("FROM TAPMPOINT x										    ");
		query.append("WHERE 1=1													");
		query.append(this.getWhere(maPmMstrCommonDTO,loginUser));

		List resultList=  getJdbcTemplate().queryForList(query.toString());
		return QueryBuffer.listToString(resultList);
	}

}