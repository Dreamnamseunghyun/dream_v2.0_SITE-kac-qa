package dream.work.pm.std.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.pm.std.dao.MaStWrkInsPrcListDAO;
import dream.work.pm.std.dto.MaStWrkInsPrcListDTO;
import dream.work.pm.std.dto.MaStdPointListDTO;

/**
 * 표준항목 리스트 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="maStWrkInsPrcListDAOTarget"
 * @spring.txbn id="maStWrkInsPrcListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaStWrkInsPrcListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaStWrkInsPrcListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maStdPointCommonDTO
     * @param maStWrkInsPrcListDTO
     * @param loginUser
     * @return List
     */
    public List findStdPointList(MaStdPointListDTO maStdPointListDTO, MaStWrkInsPrcListDTO maStWrkInsPrcListDTO, User loginUser)
    { 
        QueryBuffer query = new QueryBuffer(); 
       
        query.append("SELECT 													");
        query.append("        ''                  			isDelCheck			");
        query.append("       ,''                  			seqNo				");
        query.append("       ,x.comp_no           			compNo				");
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
        query.append("WHERE 1=1		");
        query.append(this.getWhere(maStdPointListDTO,maStWrkInsPrcListDTO,loginUser));
        
        query.getOrderByQuery("x.stwrkinsprc_id DESC", maStdPointListDTO.getOrderBy(), maStdPointListDTO.getDirection());
        return getJdbcTemplate().queryForList(query.toString(maStdPointListDTO.getIsLoadMaxCount(), maStdPointListDTO.getFirstRow()));
    } 
    
    public String  findTotalCount(MaStdPointListDTO maStdPointListDTO, MaStWrkInsPrcListDTO maStWrkInsPrcListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maStdPointListDTO.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      count(1)                                            ");
        query.append("FROM   TASTWRKINSPRC x 									");
        query.append("WHERE  1 = 1                                              ");
        query.append(this.getWhere(maStdPointListDTO,maStWrkInsPrcListDTO, user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    /**
     * Filter 조건
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maStdPointCommonDTO
     * @param maStWrkInsPrcListDTO
     * @param user
     * @return
     * @throws Exception
     */
    private String getWhere(MaStdPointListDTO maStdPointListDTO,MaStWrkInsPrcListDTO maStWrkInsPrcListDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.stwrk_point_id", maStdPointListDTO.getStWrkPointId()); 
     // CommonDTO의 equipNo가 있는경우는 상세에서 수정 되어서 List의 한 Row만을 재조회
        if (!"".equals(maStWrkInsPrcListDTO.getStwrkinsprcId()))
        {
            query.getAndQuery("x.stwrkinsprc_id", maStWrkInsPrcListDTO.getStwrkinsprcId());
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
        
        query.append("DELETE TASTWRKINSPRC                             ");
        query.append("WHERE  comp_no         = ?                      ");
        query.append("  AND  stwrkinsprc_id  = ?                      ");

        Object[] objects = new Object[] {   
        		loginUser.getCompNo(),
                id
                };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
}
