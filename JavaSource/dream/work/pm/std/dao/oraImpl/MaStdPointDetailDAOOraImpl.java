package dream.work.pm.std.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.work.pm.std.dao.MaStdPointDetailDAO;
import dream.work.pm.std.dto.MaStdPointCommonDTO;
import dream.work.pm.std.dto.MaStdPointDetailDTO;
import dream.work.pm.std.dto.MaStdPointListDTO;

/**
 * 표준항목 리스트 - 상세 dao
 * 
 * @author kim21017
 * @version $Id:  $
 * @since 1.0
 * @spring.bean id="maStdPointDetailDAOTarget"
 * @spring.txbn id="maStdPointDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaStdPointDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MaStdPointDetailDAO
{
    /**
     * detail find
     * @author 
     * @version $Id: $
     * @since   1.0 
     * 
     * @param maStdPointCommonDTO
     * @param loginUser
     * @return
     */
    public MaStdPointDetailDTO findDetail(MaStdPointCommonDTO maStdPointCommonDTO, MaStdPointListDTO maStdPointListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        String compNo=  loginUser.getCompNo();
        
        query.append("SELECT																		");
        query.append("		x.stwrk_point_id stWrkPointId,											");
        query.append("		x.stwrk_point_no stdCheckPointNo,										");
        query.append("		x.step_num stepNum,														");
        query.append("		x.check_point CHECKPOINT,												");
        query.append("		x.check_method checkMethod,												");
        query.append("		x.fit_basis fitBasis,													");
        query.append("		SFACODE_TO_DESC(x.check_type,'CHECK_TYPE','SYS','','"+loginUser.getLangId()+"') checkTypeDesc,		");
        query.append("      x.check_type checkType,                                                 ");
        query.append("      x.eqasmb_id eqasmbId,                                                   ");
//        query.append("       (SELECT description FROM TAEQASMB WHERE comp_no = x.comp_no AND eqasmb_id =x.eqasmb_id) eqAsmbDesc, ");
        query.append("      x.eqasmb_desc eqAsmbDesc,                                               ");
        query.append("      x.fit_basis fitBasis,                                                   ");
        query.append("      x.check_min checkMin,                                                   ");
        query.append("      x.check_max checkMax,                                                   ");
        query.append("      x.uom,                                                                  ");
        query.append("      x.check_basis_val checkBasisVal,                                        ");
        query.append("      x.is_active isActive,                                                   ");
        query.append("		x.remark remark,														");
        query.append("		x.schedule_type scheduleType,											");
        query.append("      SFACODE_TO_DESC(x.schedule_type, 'SCHEDULE_TYPE', 'SYS', '"+compNo+"','"+loginUser.getLangId()+"') scheduleTypeDesc,    ");
        query.append("      x.cycle,                                                      			");
        query.append("      x.period_type 								periodType,      			");
        query.append("      SFACODE_TO_DESC(x.period_type, 'PERIOD_TYPE', 'SYS', '"+compNo+"','"+loginUser.getLangId()+"') periodTypeDesc,          ");
        query.append("      x.USAGE,                                                      			");
        query.append("		x.is_force isForce,														");
        query.append("		x.is_stopeq isStopEq,													");
        query.append("		x.fins_type finsType,													");
        query.append("      SFACODE_TO_DESC(x.fins_type, 'FINS_TYPE', 'SYS', '"+compNo+"','"+loginUser.getLangId()+"') finsTypeDesc,    ");
        query.append("		x.is_funcins isFuncins,													");
        query.append("		x.eqasmb_id eqasmbId,													");
        query.append("      x.min_arith minArith,                   		                        ");
        query.append("      x.max_arith maxArith,           		                                ");
        query.append("      x.min_arith_type minArithType,                                          ");
        query.append("      x.max_arith_type maxArithType,                                          ");
        query.append("      SFACODE_TO_DESC(x.min_arith_type, 'ARITH_TYPE', 'SYS', '"+compNo+"','"+loginUser.getLangId()+"') minArithTypeDesc,    ");
        query.append("      SFACODE_TO_DESC(x.max_arith_type, 'ARITH_TYPE', 'SYS', '"+compNo+"','"+loginUser.getLangId()+"') maxArithTypeDesc,    ");
        query.append("      x.stwrk_group_no stwrkGroupNo,                                          ");
        query.append("		x.std_check_point_id stdCheckPointId									");
        query.append("FROM   TASTWRKPOINT x															");
        query.append("WHERE  1=1																	");
        query.getAndQuery("x.comp_no", loginUser.getCompNo());
        query.getAndQuery("x.stwrk_id", maStdPointCommonDTO.getStWrkId());
        query.getAndQuery("x.stwrk_point_id", maStdPointListDTO.getStWrkPointId());
    
        MaStdPointDetailDTO maStdPointDetailDTO = 
        		(MaStdPointDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaStdPointDetailDTO()));
        
        return maStdPointDetailDTO;
    }
    /**
     * detail insert
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maStdPointDetailDTO
     * @return
     */
    public int insertDetail(MaStdPointDetailDTO maStdPointDetailDTO, MaStdPointCommonDTO maStdPointCommonDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TASTWRKPOINT                             ");
    	query.append("    (comp_no,           stwrk_point_id,              ");
    	query.append("     step_num,          check_point,                 ");
    	query.append("     check_method,      fit_basis,                   ");
    	query.append("     check_type,        check_min,                   ");
    	query.append("     check_basis_val,   check_max,                   ");
    	query.append("     uom,               is_active,                   ");
    	query.append("     remark,            stwrk_id,                    ");
    	query.append("     stwrk_point_no,    schedule_type,               ");
    	query.append("     cycle,             period_type,                 ");
    	query.append("     usage,             is_force,                    ");
    	query.append("     is_stopeq,         fins_type,                   ");
    	query.append("     std_check_point_id,  is_funcins,                ");
    	query.append("     eqasmb_id,         min_arith,                   ");
    	query.append("     max_arith,         min_arith_type,              ");
    	query.append("     max_arith_type,	  eqasmb_desc,                 ");
    	query.append("     stwrk_group_no								   ");
    	query.append("    )    VALUES                                      ");
    	query.append("    (?,                ?,                            ");
    	query.append("     ?,                ?,                            ");
    	query.append("     ?,                ?,                            ");
    	query.append("     ?,                ?,                            ");
    	query.append("     ?,                ?,                            ");
    	query.append("     ?,                ?,                            ");
    	query.append("     ?,                ?,                            ");
    	query.append("     ?,                ?,                            ");
    	query.append("     ?,                ?,                            ");
    	query.append("     ?,                ?,                            ");
    	query.append("     ?,                ?,        					   ");
    	query.append("     ?,                ?,        					   ");
    	query.append("     ?,        		 ?,							   ");
    	query.append("     ?,                ?,                            ");
    	query.append("     ?,                ?,                            ");
    	query.append("     ?	                                           ");
    	query.append("    )                                                ");
    	
    	Object[] objects = new Object[] {
    			loginUser.getCompNo(),
    			maStdPointDetailDTO.getStWrkPointId(),
    	        maStdPointDetailDTO.getStepNum(),
    	        maStdPointDetailDTO.getCheckPoint(),
    	        maStdPointDetailDTO.getCheckMethod(),
    	        maStdPointDetailDTO.getFitBasis(),
    	        maStdPointDetailDTO.getCheckType(),
    	        maStdPointDetailDTO.getCheckMin(),
    	        maStdPointDetailDTO.getCheckBasisVal(),
    	        maStdPointDetailDTO.getCheckMax(),
    	        maStdPointDetailDTO.getUom(),
    	        maStdPointDetailDTO.getIsActive(),
    	        maStdPointDetailDTO.getRemark(),
    	        maStdPointCommonDTO.getStWrkId(),
    	        maStdPointDetailDTO.getStdCheckPointNo(),
    	        maStdPointDetailDTO.getScheduleType(),
    	        maStdPointDetailDTO.getCycle(),
    	        maStdPointDetailDTO.getPeriodType(),
    	        maStdPointDetailDTO.getUsage(),
    	        maStdPointDetailDTO.getIsForce(),
    	        maStdPointDetailDTO.getIsStopEq(),
    	        maStdPointDetailDTO.getFinsType(),
    	        maStdPointDetailDTO.getStdCheckPointId(),
    	        maStdPointDetailDTO.getIsFuncins(),
    	        maStdPointDetailDTO.getEqAsmbId(),
    	        maStdPointDetailDTO.getMinArith(),
    	        maStdPointDetailDTO.getMaxArith(),
    	        maStdPointDetailDTO.getMinArithType(),
    	        maStdPointDetailDTO.getMaxArithType(),
    	        maStdPointDetailDTO.getEqAsmbDesc(),
    	        maStdPointDetailDTO.getStwrkGroupNo()
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail update
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maStdPointDetailDTO
     * @return
     */
    public int updateDetail(MaStdPointDetailDTO maStdPointDetailDTO,MaStdPointCommonDTO maStdPointCommonDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	Object[] objects;

    	query.append("UPDATE TASTWRKPOINT  SET  ");
    	query.append("    step_num        = ?,  ");
    	query.append("    check_point     = ?,  ");
    	query.append("    check_method    = ?,  ");
    	query.append("    fit_basis       = ?,  ");
    	query.append("    check_type      = ?,  ");
    	query.append("    check_min       = ?,  ");
    	query.append("    check_basis_val = ?,  ");
    	query.append("    check_max       = ?,  ");
    	query.append("    uom             = ?,  ");
    	query.append("    is_active       = ?,  ");
    	query.append("    remark          = ?,  ");
    	query.append("    schedule_type   = ?,  ");
    	query.append("    cycle           = ?,  ");
    	query.append("    period_type     = ?,  ");
    	query.append("    usage           = ?,  ");
    	query.append("    is_force        = ?,  ");
    	query.append("    is_stopeq       = ?,  ");
    	query.append("    fins_type       = ?,  ");
    	query.append("    is_funcins      = ?,  ");
    	query.append("    eqasmb_id       = ?,  ");
    	query.append("    eqasmb_desc     = ?,  ");
    	query.append("    min_arith       = ?,  ");
    	query.append("    max_arith       = ?,  ");
    	query.append("    min_arith_type  = ?,  ");
    	query.append("    max_arith_type  = ?,  ");
    	query.append("    stwrk_group_no  = ?   ");
    	query.append("WHERE stwrk_point_id= ?   ");
    	query.append("  AND comp_no       = ?   ");
    	
    	objects = new Object[] {
    			maStdPointDetailDTO.getStepNum(),
    			maStdPointDetailDTO.getCheckPoint(),
    			maStdPointDetailDTO.getCheckMethod(),
    			maStdPointDetailDTO.getFitBasis(),
    			maStdPointDetailDTO.getCheckType(),
    	        maStdPointDetailDTO.getCheckMin(),
    	        maStdPointDetailDTO.getCheckBasisVal(),
    	        maStdPointDetailDTO.getCheckMax(),
    	        maStdPointDetailDTO.getUom(),
    	        maStdPointDetailDTO.getIsActive(),
    	        maStdPointDetailDTO.getRemark(),
    	        maStdPointDetailDTO.getScheduleType(),
    	        maStdPointDetailDTO.getCycle(),
    	        maStdPointDetailDTO.getPeriodType(),
    	        maStdPointDetailDTO.getUsage(),
    	        maStdPointDetailDTO.getIsForce(),
    	        maStdPointDetailDTO.getIsStopEq(),
    	        maStdPointDetailDTO.getFinsType(),
    	        maStdPointDetailDTO.getIsFuncins(),
    	        maStdPointDetailDTO.getEqAsmbId(),
    	        maStdPointDetailDTO.getEqAsmbDesc(),
    	        maStdPointDetailDTO.getMinArith(),
    	        maStdPointDetailDTO.getMaxArith(),
    	        maStdPointDetailDTO.getMinArithType(),
    	        maStdPointDetailDTO.getMaxArithType(),
    	        maStdPointDetailDTO.getStwrkGroupNo(),
    	        maStdPointDetailDTO.getStWrkPointId(),
    	        loginUser.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * Validation Arith Calculate
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maStdPointDetailDTO
     * @return
     */
    public String[][] validArith(MaStdPointDetailDTO maStdPointDetailDTO,MaStdPointCommonDTO maStdPointCommonDTO, User loginUser)
    {
    	String checkBasisVal = maStdPointDetailDTO.getCheckBasisVal();
		String minArith = maStdPointDetailDTO.getMinArith();
		String maxArith = maStdPointDetailDTO.getMaxArith();
		String minArithType = maStdPointDetailDTO.getMinArithType();
		String maxArithType = maStdPointDetailDTO.getMaxArithType();
		
		QueryBuffer query = new QueryBuffer();
		
		query.append("SELECT 							");
		query.append(" 		ROUND(   					");
		query.append(" 			CASE ?   				");
		query.append(" 				WHEN 'P' THEN ? + ?	");
		query.append(" 				WHEN 'M' THEN ? - ?	");
		query.append(" 				WHEN 'T' THEN ? * ?	");
		query.append(" 				WHEN 'D' THEN ? / ?	");
		query.append(" 			END   					");
		query.append(" 		, 10) AS checkMin 			");
		query.append(" 		,ROUND(   					");
		query.append(" 			CASE ?   				");
		query.append(" 				WHEN 'P' THEN ? + ?	");
		query.append(" 				WHEN 'M' THEN ? - ?	");
		query.append(" 				WHEN 'T' THEN ? * ?	");
		query.append(" 				WHEN 'D' THEN ? / ?	");
		query.append(" 			END 					");
		query.append(" 		, 10) AS checkMax 			");
		query.append("FROM dual							");
		
		Object[] objects = new Object[] {
				minArithType
				,checkBasisVal
				,minArith
				,checkBasisVal
				,minArith
				,checkBasisVal
				,minArith
				,checkBasisVal
				,minArith
				,maxArithType
				,checkBasisVal
				,maxArith
				,checkBasisVal
				,maxArith
				,checkBasisVal
				,maxArith
				,checkBasisVal
				,maxArith
		};
		
		return QueryBuffer.toStringArray(getJdbcTemplate().queryForList(query.toString(), objects));
    	
    }
}