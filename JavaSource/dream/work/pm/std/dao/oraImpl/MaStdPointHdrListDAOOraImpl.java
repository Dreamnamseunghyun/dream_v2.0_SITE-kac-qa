package dream.work.pm.std.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.pm.std.dao.MaStdPointHdrListDAO;
import dream.work.pm.std.dto.MaStdPointCommonDTO;

/**
 * 표준항목 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="maStdPointHdrListDAOTarget"
 * @spring.txbn id="maStdPointHdrListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaStdPointHdrListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaStdPointHdrListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maStdPointCommonDTO
     * @param loginUser
     * @return List
     */
    public List findStdPointHdrList(MaStdPointCommonDTO maStdPointCommonDTO, User loginUser)
    { 
        QueryBuffer query = new QueryBuffer(); 
       
        query.append("SELECT																	");
        query.append("		''	 						seqNo,									");
        query.append("		'' 							isDelCheck,								");
        query.append("		x.stwrk_id stWrkId,													");
        query.append("		x.stwrk_no stWrkNo,													");
/*        query.append("		SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','','"+loginUser.getLangId()+"') woTypeDesc,	");
        query.append("		SFACODE_TO_DESC(x.pm_type,x.wo_type||'_TYPE','SYS','','"+loginUser.getLangId()+"') pmTypeDesc,	");*/
        query.append("		x.description stWrkDesc,											");
/*        query.append("		SFACODE_TO_DESC(x.stwrk_status,'STWRK_STATUS','SYS','','"+loginUser.getLangId()+"') stWrkStatus,	");
        query.append("		(SELECT emp_name													");
        query.append("		   FROM TAEMP														");
        query.append("		  WHERE comp_no = x.comp_no											");
        query.append("			AND emp_id = x.reg_by) 							regName,		");
        query.getDate("x.reg_date", "regDate,");*/
        query.append("		(SELECT full_desc                                            		");
        query.append("         FROM TAEQCTG                                           			");
        query.append("        WHERE comp_no = x.comp_no                               			");
        query.append("          AND eqctg_id = x.eqctg_id)                eqCtgDesc,			");
        query.append("      SFACODE_TO_DESC(x.revision_status,'REVISION_STATUS','SYS','','"+loginUser.getLangId()+"')    revisionStatus,    ");
        query.append("      x.is_last_version                                  isLastVersion,   ");
        query.append("		x.remark remark														");
        query.append("FROM   TASTWRKLST x														");
        query.append("WHERE  1=1																"); 
        query.append(this.getWhere(maStdPointCommonDTO,loginUser));
        
        query.getOrderByQuery("x.stwrk_no", maStdPointCommonDTO.getOrderBy(), maStdPointCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maStdPointCommonDTO.getIsLoadMaxCount(), maStdPointCommonDTO.getFirstRow()));
    } 
    public String  findTotalCount(MaStdPointCommonDTO maStdPointCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maStdPointCommonDTO.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      count(1)                                            ");
        query.append("FROM   TASTWRKLST x                                                        ");
        query.append("WHERE  1=1                                                                "); 
        query.append(this.getWhere(maStdPointCommonDTO,user));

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
     * @return
     * @throws Exception
     */
    private String getWhere(MaStdPointCommonDTO maStdPointCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        query.getAndQuery("x.comp_no", user.getCompNo()); 
        
        if (!"".equals(maStdPointCommonDTO.getStWrkId()))
        {
            query.getAndQuery("x.stwrk_id", maStdPointCommonDTO.getStWrkId());
            return query.toString();
        }
        
        //작업형태
    	//query.getSysCdQuery("x.pm_type", maStdPointCommonDTO.getFilterPmTypeId(), maStdPointCommonDTO.getFilterPmTypeDesc(), "x.wo_type||'_TYPE'", user.getCompNo(),user.getLangId());
        //작업종류
    	//query.getSysCdQuery("x.wo_type", maStdPointCommonDTO.getFilterWoTypeId(), maStdPointCommonDTO.getFilterWoTypeDesc(), "WO_TYPE", user.getCompNo(),user.getLangId());
        //표준명
    	query.getLikeQuery("x.description", maStdPointCommonDTO.getFilterStWrkDesc());
    	//표준작업번호
    	query.getLikeQuery("x.stwrk_no", maStdPointCommonDTO.getFilterStWrkNo()); 
    	//시설종류
        query.getEqCtgLevelQuery("x.eqctg_id", maStdPointCommonDTO.getFilterEqCtgId(), maStdPointCommonDTO.getFilterEqCtgDesc(), user.getCompNo());
    	
        //제개정
    	query.getAndQuery("x.revision_status", maStdPointCommonDTO.getRevisionStatus());
        query.getAndQuery("x.is_last_version", maStdPointCommonDTO.getIsLastVersion());
        
        if(!"".equals(maStdPointCommonDTO.getRevNo())){
        	query.append("AND x.revisionhist_id IN (SELECT 	a.revisionhist_id  								");
        	query.append("							FROM 	TAREVISIONHIST a								");
        	query.append("							WHERE 	a.comp_no = x.comp_no							");
        	query.append("					  		AND 	a.revision_object_type = 'STWRK'				");
        	query.getLikeQuery("a.rev_no", maStdPointCommonDTO.getRevNo()); 
            query.append("						 	)														");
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
        int rtnValue  = 0;
        query.append("DELETE TASTWRKLST                               ");
        query.append("WHERE  comp_no         = ?                      ");
        query.append("  AND  stwrk_id        = ?                      ");

        Object[] objects = new Object[] {   
        		loginUser.getCompNo(),
                id
                };
        rtnValue = this.getJdbcTemplate().update(query.toString(),objects);
        
        query = new QueryBuffer();
        query.append("DELETE TASTWRKPOINT                             ");
        query.append("WHERE  comp_no         = ?                      ");
        query.append("  AND  stwrk_id        = ?                      ");
        
        Object[] objects1 = new Object[] {   
        		loginUser.getCompNo(),
                id
                };
        rtnValue = this.getJdbcTemplate().update(query.toString(),objects1);
        
        return rtnValue;
    }
    
    /**
	 * copy detail insert
	 * @param maEqMstrDetailDTO
	 * @return
	 */
	public int insertCopyDetail(String newId, String oldId,String revisionHistId,String revisionStatus, User user, String isCopy)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TASTWRKLST										");
    	query.append("(comp_no, 		stwrk_id, 	stwrk_no, 	description, 		");
    	query.append(" stwrk_status,	eqctg_id, 	dept_id, 	reg_date, 			");
    	query.append(" upd_by, 			reg_by, 	remark, 	revisionhist_id, 	");
    	query.append(" manual_init_date, manual_title,								");
    	query.append(" revision_status, is_last_version								");
    	query.append(")																");
    	query.append("SELECT														");
    	query.append("	 	comp_no,		?,										");
    	if("Y".equals(isCopy))
    	{
    		// 복사
    		query.append("	'"+newId+"',		"); 
    		query.append("	 '['||(SELECT a.key_name FROM TALANG a WHERE a.key_type='LABEL' AND a.key_no='copied' AND a.lang = '"+user.getLangId()+"')||']'||description,	");
    	}
    	else
    	{
    		// Revision
    		query.append("	stwrk_no, 		");	
    		query.append("	description,  	");
    	}
    	query.append("	stwrk_status, eqctg_id,	dept_id, TO_CHAR(SYSDATE, 'YYYYMMDD'),	");
    	query.append(" 	?,  	?, 		remark, 	?,									");
    	query.append("	manual_init_date,		manual_title, 							");
    	query.append("	?,		? 														");
    	query.append("FROM 	TASTWRKLST													");
    	query.append("WHERE 1=1															");
    	query.append("AND 	comp_no = ?													");
    	query.append("AND 	stwrk_id= ?													");
    	
    	Object[] objects = new Object[] {	
    			newId
    			,user.getEmpId()
    			,user.getEmpId()
    			,revisionHistId
    			,revisionStatus
    			,"N"
    			,user.getCompNo()
    			,oldId
    	};
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
	public int insertCopyPoint(String newId, String oldId, User user, String isCopy)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TASTWRKPOINT												");
    	query.append("(comp_no, 		stwrk_id,		stwrk_point_id,		stwrk_point_no, ");
    	query.append(" step_num,		eqasmb_id, 		std_check_point_id,	check_point, 	");
    	query.append(" check_method, 	fit_basis, 		check_type, 		check_min, 		");
    	query.append(" check_basis_val,	check_max,		uom,				schedule_type,	");
    	query.append(" cycle, 			period_type,	usage,				is_force,		");
    	query.append(" is_active, 		remark,			is_stopeq,			fins_type,		");
    	query.append(" is_funcins, 		eqasmb_desc,	min_arith,			max_arith,		");
    	query.append(" min_arith_type, 	max_arith_type,	check_point1,		check_point2,	");
    	query.append(" check_point3,	check_point4,	stwrk_group_no						");
    	query.append(")																		");
    	query.append("SELECT																");
    	query.append("	 comp_no,		?,	SQASTWRK_POINT_ID.NEXTVAL,			");
    	if("Y".equals(isCopy))
    	{
    		// 복사
    		query.append("	SQASTWRK_POINT_ID.CURRVAL,		"); 
    	}
    	else
    	{
    		// Revision
    		query.append("	stwrk_point_no, 		");	
    	}
    	query.append(" step_num,		eqasmb_id, 		std_check_point_id,	check_point, 	");
    	query.append(" check_method, 	fit_basis, 		check_type, 		check_min, 		");
    	query.append(" check_basis_val,	check_max,		uom,				schedule_type,	");
    	query.append(" cycle, 			period_type,	usage,				is_force,		");
    	query.append(" is_active, 		remark,			is_stopeq,			fins_type,		");
    	query.append(" is_funcins, 		eqasmb_desc,	min_arith,			max_arith,		");
    	query.append(" min_arith_type, 	max_arith_type,	check_point1,		check_point2,	");
    	query.append(" check_point3,	check_point4,	stwrk_group_no						");
    	query.append("FROM 	TASTWRKPOINT													");
    	query.append("WHERE 1=1																");
    	query.append("AND 	comp_no = ?														");
    	query.append("AND 	stwrk_id= ?														");
    	
    	Object[] objects = new Object[] {
    			newId
    			,user.getCompNo()
    			,oldId
    	};
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
	public int insertCopyWoType(String newId, String oldId, User user)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TASTWRKWORK									");
    	query.append("(comp_no, 	stwrk_id,		stwrkwork_id,		 		");
    	query.append(" wo_type,		description, 	remark 						");
    	query.append(")															");
    	query.append("SELECT													");
    	query.append("	comp_no,	?,				SQASTWRKWORK_ID.NEXTVAL,	");
    	query.append(" 	wo_type,	description, 	remark						");
    	query.append("FROM 	TASTWRKWORK											");
    	query.append("WHERE 1=1													");
    	query.append("AND 	comp_no = ?											");
    	query.append("AND 	stwrk_id= ?											");
    	
    	Object[] objects = new Object[] {
    			newId
    			,user.getCompNo()
    			,oldId
    	};
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
	public int insertCopyWork(String newId, String oldId, User user)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TASTWRKWORKPRC								");
    	query.append("(comp_no, 		stwrk_id,		stwrkworkprc_id,		");
    	query.append(" stwrkwork_id,	step_num, 		eqasmb_desc,			");
    	query.append(" description,		remark 									");
    	query.append(")															");
    	query.append("SELECT													");
    	query.append("	comp_no,		?,				SQASTWRKWORKPRC_ID.NEXTVAL,	");
    	query.append(" 	stwrkwork_id,	step_num, 		eqasmb_desc,			");
    	query.append(" 	description,	remark									");
    	query.append("FROM 	TASTWRKWORKPRC										");
    	query.append("WHERE 1=1													");
    	query.append("AND 	comp_no = ?											");
    	query.append("AND 	stwrk_id= ?											");
    	
    	Object[] objects = new Object[] {
    			newId
    			,user.getCompNo()
    			,oldId
    	};
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
	public int insertCopyPart(String newId, String oldId, User user)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TASTWRKPART									");
    	query.append("(comp_no, 	stwrk_id,		stwrk_part_id,		 		");
    	query.append(" part_id,		part_desc, 		use_qty,					");
    	query.append(" remark 													");
    	query.append(")															");
    	query.append("SELECT													");
    	query.append("	comp_no,	?,				SQASTWRKWORK_ID.NEXTVAL,	");
    	query.append(" 	part_id,	part_desc, 		use_qty,					");
    	query.append(" 	remark													");
    	query.append("FROM 	TASTWRKPART											");
    	query.append("WHERE 1=1													");
    	query.append("AND 	comp_no = ?											");
    	query.append("AND 	stwrk_id= ?											");
    	
    	Object[] objects = new Object[] {
    			newId
    			,user.getCompNo()
    			,oldId
    	};
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
	
	public String findRevHistId(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT revisionhist_id FROM TASTWRKLST	");
        query.append("WHERE comp_no 	= '"+compNo+"'			");
        query.append("  AND stwrk_id 	= '"+id+"'				");
     
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
}