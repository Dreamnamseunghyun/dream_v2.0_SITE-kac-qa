package dream.work.pm.std.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.work.pm.std.dao.MaStWrkInsPrcDetailDAO;
import dream.work.pm.std.dto.MaStWrkInsPrcDetailDTO;
import dream.work.pm.std.dto.MaStWrkInsPrcListDTO;

/**
 * 표준항목 리스트 - 상세 dao
 * 
 * @author kim21017
 * @version $Id:  $
 * @since 1.0
 * @spring.bean id="maStWrkInsPrcDetailDAOTarget"
 * @spring.txbn id="maStWrkInsPrcDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaStWrkInsPrcDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MaStWrkInsPrcDetailDAO
{
    /**
     * detail find
     * @author 
     * @version $Id: $
     * @since   1.0 
     * 
     * @param maStdPointListDTO
     * @param loginUser
     * @return
     */
    public MaStWrkInsPrcDetailDTO findDetail(MaStWrkInsPrcListDTO maStWrkInsPrcListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        String compNo=  loginUser.getCompNo();
        
        query.append("SELECT 													");
        query.append("        x.comp_no           			compNo				");
        query.append("       ,x.stwrkinsprc_id            	stwrkinsprcId		");
        query.append("       ,x.stwrk_point_id            	stWrkPointId		");
        query.append("       ,x.stwrk_id                    stwrkId				");
        query.append("       ,x.step_num                  	stepNum				");
        query.append("       ,x.eqasmb_desc              	eqasmbDesc			");
        query.append("       ,x.eqasmb_desc2              	eqasmbDesc2			");
        query.append("       ,x.eqasmb_desc3              	eqasmbDesc3			");
        query.append("       ,x.description               	description			");
        query.append("       ,x.REMARK                    	REMARK			 	");
        query.append("FROM TASTWRKINSPRC x										");
        query.append("WHERE 1=1													");
        query.getAndQuery("x.comp_no", loginUser.getCompNo());
        query.getAndQuery("x.stwrkinsprc_id", maStWrkInsPrcListDTO.getStwrkinsprcId());
    
        MaStWrkInsPrcDetailDTO maStWrkInsPrcDetailDTO = 
        		(MaStWrkInsPrcDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaStWrkInsPrcDetailDTO()));
        
        return maStWrkInsPrcDetailDTO;
    }
    /**
     * detail insert
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maStWrkInsPrcDetailDTO
     * @return
     */
    public int insertDetail(MaStWrkInsPrcDetailDTO maStWrkInsPrcDetailDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TASTWRKINSPRC 		");
    	query.append("(   comp_no                 	,stwrkinsprc_id             ,stwrk_point_id		");
    	query.append("    ,stwrk_id					,step_num               	,eqasmb_desc  		");
    	query.append("    ,eqasmb_desc2         	,eqasmb_desc3       		,description        ");
    	query.append("    ,remark																	");
    	query.append(")VALUES(		");
    	query.append("    ?                       	,?                          ,?					");
    	query.append("    ,?                       	,?                          ,?					");
    	query.append("    ,?                       	,?                          ,?					");
    	query.append("    ,?                       													");
    	query.append(")																				");

    	Object[] objects = new Object[] {
    			loginUser.getCompNo()
    			,maStWrkInsPrcDetailDTO.getStwrkinsprcId()
    			,maStWrkInsPrcDetailDTO.getStWrkPointId()
    			,maStWrkInsPrcDetailDTO.getStWrkId()
    			,maStWrkInsPrcDetailDTO.getStepNum()
    			,maStWrkInsPrcDetailDTO.getEqAsmbDesc()
    			,maStWrkInsPrcDetailDTO.getEqAsmbDesc2()
    			,maStWrkInsPrcDetailDTO.getEqAsmbDesc3()
    			,maStWrkInsPrcDetailDTO.getDescription()
    			,maStWrkInsPrcDetailDTO.getRemark()
    			};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail update
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maStWrkInsPrcDetailDTO
     * @return
     */
    public int updateDetail(MaStWrkInsPrcDetailDTO maStWrkInsPrcDetailDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	Object[] objects;

    	query.append("UPDATE TASTWRKINSPRC  SET  		");
    	query.append("    step_num        	 	= ?,  	");
    	query.append("    eqasmb_desc        	= ?,  	");
    	query.append("    eqasmb_desc2        	= ?,  	");
    	query.append("    eqasmb_desc3        	= ?,  	");
    	query.append("    description        	= ?,  	");
    	query.append("    remark            	= ?  	");
    	query.append("WHERE 1=1						 	");
    	query.append("  AND stwrkinsprc_id		= ? 	");
    	query.append("  AND comp_no       		= ? 	");
    	
    	objects = new Object[] {
    			maStWrkInsPrcDetailDTO.getStepNum()
    			,maStWrkInsPrcDetailDTO.getEqAsmbDesc()
    			,maStWrkInsPrcDetailDTO.getEqAsmbDesc2()
    			,maStWrkInsPrcDetailDTO.getEqAsmbDesc3()
    			,maStWrkInsPrcDetailDTO.getDescription()
    			,maStWrkInsPrcDetailDTO.getRemark()
    			,maStWrkInsPrcDetailDTO.getStwrkinsprcId()
    			,loginUser.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}