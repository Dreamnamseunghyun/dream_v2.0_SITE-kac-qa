package dream.work.pm.std.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.pm.std.dao.MaStdWorkListDAO;
import dream.work.pm.std.dto.MaStdWoTypeDetailDTO;
import dream.work.pm.std.dto.MaStdWorkListDTO;

/**
 * 표준항목 리스트 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="maStdWorkListDAOTarget"
 * @spring.txbn id="maStdWorkListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaStdWorkListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaStdWorkListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maStdPointCommonDTO
     * @param maStdWorkListDTO
     * @param loginUser
     * @return List
     */
    public List findStdPointList(MaStdWoTypeDetailDTO maStdWoTypeDetailDTO, MaStdWorkListDTO maStdWorkListDTO, User loginUser)
    { 
        QueryBuffer query = new QueryBuffer(); 
       
        query.append("SELECT																	");
        query.append("		''	 						seqNo,									");
        query.append("		'' 							isDelCheck,								");
        query.append("		x.step_num 					stepNum,								");
        query.append("		x.eqasmb_desc 				eqAsmb,									");
        query.append("		x.eqasmb_desc2 				eqAsmb2,								");
        query.append("		x.eqasmb_desc3 				eqAsmb3,								");
        query.append("		x.description,														");
        query.append("		x.remark,															");
        query.append("		x.stwrkworkprc_id 			stwrkWorkPrcId,							");
        query.append("		x.stwrk_id 					stwrkId,								");
        query.append("		x.stwrkwork_id 				stWrkWorkId,								");
        query.append("		(SELECT y.wo_type FROM TASTWRKWORK y WHERE x.stwrkwork_id=y.stwrkwork_id AND x.comp_no=y.comp_no)       woType,		");
        query.append("		SFACODE_TO_DESC((SELECT y.wo_type FROM TASTWRKWORK y WHERE x.stwrkwork_id=y.stwrkwork_id AND x.comp_no=y.comp_no),'WO_TYPE','SYS','','ko') woTypeDesc		");
        query.append("FROM   TASTWRKWORKPRC x													");
        query.append("WHERE  1=1                            									"); 
        query.append(this.getWhere(maStdWoTypeDetailDTO,maStdWorkListDTO,loginUser));
        query.append("ORDER by x.stwrkworkprc_id DESC												");
         
        return getJdbcTemplate().queryForList(query.toString());
    } 
    
    /**
     * Filter 조건
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maStdPointCommonDTO
     * @param maStdWorkListDTO
     * @param user
     * @return
     * @throws Exception
     */
    private String getWhere(MaStdWoTypeDetailDTO maStdWoTypeDetailDTO,MaStdWorkListDTO maStdWorkListDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.stwrkwork_id", maStdWoTypeDetailDTO.getStWrkWorkId()); 
     // CommonDTO의 equipNo가 있는경우는 상세에서 수정 되어서 List의 한 Row만을 재조회
        if (!"".equals(maStdWorkListDTO.getStWrkWorkPrcId()))
        {
            query.getAndQuery("x.stwrkworkprc_id", maStdWorkListDTO.getStWrkWorkPrcId());
            return query.toString();
        }
        return query.toString();
    }
    
    /**
     * 표준항목 삭제
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param id
     * @param loginUser
     * @return
     */
    public int deleteList(String id, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("DELETE TASTWRKWORKPRC                             ");
        query.append("WHERE  comp_no         = ?                      ");
        query.append("  AND  stwrkworkprc_id  = ?                      ");

        Object[] objects = new Object[] {   
        		loginUser.getCompNo(),
                id
                };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
}
