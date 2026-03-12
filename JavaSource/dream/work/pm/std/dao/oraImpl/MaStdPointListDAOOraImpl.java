package dream.work.pm.std.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.pm.std.dao.MaStdPointListDAO;
import dream.work.pm.std.dto.MaStdPointCommonDTO;
import dream.work.pm.std.dto.MaStdPointListDTO;

/**
 * 표준항목 리스트 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="maStdPointListDAOTarget"
 * @spring.txbn id="maStdPointListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaStdPointListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaStdPointListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maStdPointCommonDTO
     * @param maStdPointListDTO
     * @param loginUser
     * @return List
     */
    public List findStdPointList(MaStdPointCommonDTO maStdPointCommonDTO, MaStdPointListDTO maStdPointListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer(); 
       
        query.append("SELECT																	");
        query.append("		''	 						seqNo,									");
        query.append("		'' 							isDelCheck,								");
        query.append("		x.stwrk_group_no stwrkGroupNo,										");
        query.append("		x.step_num stepNum,													");
        query.append("		x.check_point CHECKPOINT,											");
        query.append("		x.check_method checkMethod,											");
        query.append("		x.fit_basis fitBasis,												");
        query.append("		SFACODE_TO_DESC(x.check_type,'CHECK_TYPE','SYS','','"+loginUser.getLangId()+"') checkTypeDesc,	");
        query.append("		x.check_min checkMin,												");
        query.append("		x.check_basis_val checkBasisVal,									");
        query.append("		x.check_max checkMax,												");
        query.append("		x.eqasmb_desc asmb,													");
        query.append("		x.uom uom,															");
        query.append("		x.is_active isActive,												");
        query.append("		x.stwrk_point_id stWrkPointId,										");
        query.append("		x.stwrk_point_no pmPointNo,											");
        query.append("		x.cycle||SFACODE_TO_DESC(x.period_type, 'PERIOD_TYPE', 'SYS', '"+loginUser.getCompNo()+"','"+loginUser.getLangId()+"') cycle,	");
        query.append("      SFACODE_TO_DESC(x.min_arith_type,'ARITH_TYPE','SYS','','"+loginUser.getLangId()+"') MINARITHTYPE,  ");
        query.append("      x.min_arith minArith,                                      			");
        query.append("      SFACODE_TO_DESC(x.max_arith_type,'ARITH_TYPE','SYS','','"+loginUser.getLangId()+"') MAXARITHTYPE,  ");
        query.append("      x.max_arith maxArith                                      			");
        query.append("FROM   TASTWRKPOINT x														");
        query.append("WHERE  1=1                            									"); 
        query.append(this.getWhere(maStdPointCommonDTO,maStdPointListDTO,loginUser));
        query.append("ORDER by x.step_num														");
         
        return getJdbcTemplate().queryForList(query.toString());
    } 
    
    /**
     * Filter 조건
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maStdPointCommonDTO
     * @param maStdPointListDTO
     * @param user
     * @return
     * @throws Exception
     */
    private String getWhere(MaStdPointCommonDTO maStdPointCommonDTO,MaStdPointListDTO maStdPointListDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.stwrk_id", maStdPointCommonDTO.getStWrkId()); 
     // CommonDTO의 equipNo가 있는경우는 상세에서 수정 되어서 List의 한 Row만을 재조회
        if (!"".equals(maStdPointListDTO.getStWrkPointId()))
        {
            query.getAndQuery("x.stwrk_point_id", maStdPointListDTO.getStWrkPointId());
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
        int rntValue=0;
        
        query.append("DELETE TASTWRKINSPRC                            ");
        query.append("WHERE  comp_no         = ?                      ");
        query.append("  AND  stwrk_point_id  = ?                      ");
        Object[] objects1 = new Object[] {   
        		loginUser.getCompNo(),
                id
                };
        rntValue=this.getJdbcTemplate().update(query.toString(), objects1);
        
        query = new QueryBuffer();
        query.append("DELETE TASTWRKPOINT                             ");
        query.append("WHERE  comp_no         = ?                      ");
        query.append("  AND  stwrk_point_id  = ?                      ");

        Object[] objects = new Object[] {   
        		loginUser.getCompNo(),
                id
                };
        rntValue=this.getJdbcTemplate().update(query.toString(), objects);
        return rntValue;
    }
}