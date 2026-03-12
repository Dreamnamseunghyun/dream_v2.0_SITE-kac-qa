package dream.work.pm.std.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.work.pm.std.dao.MaStdWorkDetailDAO;
import dream.work.pm.std.dto.MaStdWorkDetailDTO;
import dream.work.pm.std.dto.MaStdWorkListDTO;

/**
 * 표준항목 리스트 - 상세 dao
 * 
 * @author kim21017
 * @version $Id:  $
 * @since 1.0
 * @spring.bean id="maStdWorkDetailDAOTarget"
 * @spring.txbn id="maStdWorkDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaStdWorkDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MaStdWorkDetailDAO
{
    /**
     * detail find
     * @author 
     * @version $Id: $
     * @since   1.0 
     * 
     * @param maStdWoTypeListDTO
     * @param loginUser
     * @return
     */
    public MaStdWorkDetailDTO findDetail(MaStdWorkListDTO maStdWorkListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        String compNo=  loginUser.getCompNo();
        
        query.append("SELECT												");
        query.append("		x.stwrkworkprc_id 		stWrkWorkPrcId,			");
        query.append("		x.stwrkwork_id 			stWrkWorkId,			");
        query.append("		x.stwrk_id 				stWrkId,				");
        query.append("		x.step_num 				stepNum,				");
        query.append("		x.eqasmb_desc 			eqasmbDesc,				");
        query.append("		x.eqasmb_desc2 			eqasmbDesc2,			");
        query.append("		x.eqasmb_desc3 			eqasmbDesc3,			");
        query.append("		x.description 			woDesc,					");
        query.append("		x.remark,										");
        query.append("		(SELECT y.wo_type FROM TASTWRKWORK y WHERE x.stwrkwork_id=y.stwrkwork_id AND x.comp_no=y.comp_no)       woType,		");
        query.append("		SFACODE_TO_DESC((SELECT y.wo_type FROM TASTWRKWORK y WHERE x.stwrkwork_id=y.stwrkwork_id AND x.comp_no=y.comp_no),'WO_TYPE','SYS','','"+loginUser.getLangId()+"') woTypeDesc		");
        query.append("FROM   TASTWRKWORKPRC x								");
        query.append("WHERE  1=1											");
        query.getAndQuery("x.comp_no", loginUser.getCompNo());
        query.getAndQuery("x.stwrkworkprc_id", maStdWorkListDTO.getStWrkWorkPrcId());
    
        MaStdWorkDetailDTO maStdWorkDetailDTO = 
        		(MaStdWorkDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaStdWorkDetailDTO()));
        
        return maStdWorkDetailDTO;
    }
    /**
     * detail insert
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maStdWorkDetailDTO
     * @return
     */
    public int insertDetail(MaStdWorkDetailDTO maStdWorkDetailDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TASTWRKWORKPRC                            ");
    	query.append("    (comp_no,           stwrkworkprc_id,              ");
    	query.append("     stwrkwork_id,      stwrk_id,                     ");
    	query.append("     step_num,          eqasmb_desc,                  ");
    	query.append("     description,       eqasmb_desc2,                 ");
    	query.append("     remark             ,eqasmb_desc3    				");
    	query.append("    )    VALUES                                      ");
    	query.append("    (?,                ?,                            ");
    	query.append("     ?,                ?,                            ");
    	query.append("     ?,                ?,                            ");
    	query.append("     ?,                ?,                             ");
    	query.append("     ?,                ?                             ");
    	query.append("    )                                                ");
    	
    	Object[] objects = new Object[] {
    			loginUser.getCompNo()
    			,maStdWorkDetailDTO.getStWrkWorkPrcId()
    			,maStdWorkDetailDTO.getStWrkWorkId()
    			,maStdWorkDetailDTO.getStWrkId()
    			,maStdWorkDetailDTO.getStepNum()
    			,maStdWorkDetailDTO.getEqAsmbDesc()
    			,maStdWorkDetailDTO.getWoDesc()
    			,maStdWorkDetailDTO.getEqAsmbDesc2()
    			,maStdWorkDetailDTO.getRemark()
    			,maStdWorkDetailDTO.getEqAsmbDesc3()

    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail update
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maStdWorkDetailDTO
     * @return
     */
    public int updateDetail(MaStdWorkDetailDTO maStdWorkDetailDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	Object[] objects;

    	query.append("UPDATE TASTWRKWORKPRC  SET  		");
    	query.append("    step_num        	 	= ?,  	");
    	query.append("    eqasmb_desc        	= ?,  	");
    	query.append("    eqasmb_desc2        	= ?,  	");
    	query.append("    eqasmb_desc3        	= ?,  	");
    	query.append("    description        	= ?,  	");
    	query.append("    remark            	= ?  	");
    	query.append("WHERE stwrkworkprc_id		= ? 	");
    	query.append("  AND comp_no       		= ? 	");
    	
    	objects = new Object[] {
    			maStdWorkDetailDTO.getStepNum()
    			,maStdWorkDetailDTO.getEqAsmbDesc()
    			,maStdWorkDetailDTO.getEqAsmbDesc2()
    			,maStdWorkDetailDTO.getEqAsmbDesc3()
    			,maStdWorkDetailDTO.getWoDesc()
    			,maStdWorkDetailDTO.getRemark()
    			,maStdWorkDetailDTO.getStWrkWorkPrcId()
    			,loginUser.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}