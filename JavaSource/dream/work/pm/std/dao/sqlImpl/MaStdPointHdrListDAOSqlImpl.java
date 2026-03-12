package dream.work.pm.std.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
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
public class MaStdPointHdrListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaStdPointHdrListDAO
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
        QuerySqlBuffer query = new QuerySqlBuffer(); 
       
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
        query.append("(SELECT full_desc                                            		");
        query.append("                   FROM TAEQCTG                                                		");
        query.append("                  WHERE comp_no = x.comp_no                                    		");
        query.append("                    AND eqctg_id = x.eqctg_id)                eqCtgDesc,		");
        query.append("      dbo.SFACODE_TO_DESC(x.revision_status,'REVISION_STATUS','SYS','','"+loginUser.getLangId()+"')    revisionStatus,    ");
        query.append("      x.is_last_version                                  isLastVersion,    ");
        query.append("		x.remark remark														");
        query.append("FROM   TASTWRKLST x														");
        query.append("WHERE  1=1																"); 
        query.append(this.getWhere(maStdPointCommonDTO,loginUser));
        query.append("ORDER by x.stwrk_no														");
         
        return getJdbcTemplate().queryForList(query.toString());
    } 
    @Override
    public String findTotalCount(MaStdPointCommonDTO maStdPointCommonDTO,
            User loginUser)
    {
        // TODO Auto-generated method stub
        return null;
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
        QuerySqlBuffer query = new QuerySqlBuffer();
        query.getAndQuery("x.comp_no", user.getCompNo()); 
        
        if (!"".equals(maStdPointCommonDTO.getStWrkId()))
        {
            query.getAndQuery("x.stwrk_id", maStdPointCommonDTO.getStWrkId());
            return query.toString();
        }
        
        //설비유형
        query.getSysCdQuery("x.eqctg_type", maStdPointCommonDTO.getFilterEqCtgId(), maStdPointCommonDTO.getFilterEqCtgDesc(), "EQCTG_TYPE", user.getCompNo(),user.getLangId());
        //작업형태
    	//query.getSysCdQuery("x.pm_type", maStdPointCommonDTO.getFilterPmTypeId(), maStdPointCommonDTO.getFilterPmTypeDesc(), "x.wo_type||'_TYPE'", user.getCompNo(),user.getLangId());
    	
    	//query.getSysCdQuery("x.wo_type", maStdPointCommonDTO.getFilterWoTypeId(), maStdPointCommonDTO.getFilterWoTypeDesc(), "WO_TYPE", user.getCompNo(),user.getLangId());
        //표준명
    	query.getLikeQuery("x.description", maStdPointCommonDTO.getFilterStWrkDesc());
    	
    	query.getAndQuery("x.stwrk_no", maStdPointCommonDTO.getFilterStWrkNo()); 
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
        QuerySqlBuffer query = new QuerySqlBuffer();
        int rtnValue  = 0;
        query.append("DELETE TASTWRKLST                               ");
        query.append("WHERE  comp_no         = ?                      ");
        query.append("  AND  stwrk_id        = ?                      ");

        Object[] objects = new Object[] {   
        		loginUser.getCompNo(),
                id
                };
        rtnValue = this.getJdbcTemplate().update(query.toString(),objects);
        
        query = new QuerySqlBuffer();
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
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TASTWRKLST										");
    	query.append("(comp_no, 		stwrk_id, 	stwrk_no, 	description, 		");
    	query.append(" stwrk_status,	eqctg_id, 	dept_id, 	reg_date, 			");
    	query.append(" upd_by, 			reg_by, 	remark, 	revisionhist_id, 	");
    	query.append(" revision_status, is_last_version								");
    	query.append(")																");
    	query.append("SELECT														");
    	query.append("	 	comp_no,		?,										");
    	if("Y".equals(isCopy))
    	{
    		// 복사
    		query.append(""+newId+",		"); 
    		query.append("	 '['+(SELECT a.key_name FROM TALANG a WHERE a.key_type='LABEL' AND a.key_no='copied' AND a.lang = '"+user.getLangId()+"')+']'+description,	");
    	}
    	else
    	{
    		// Revision
    		query.append("	stwrk_no, 		");	
    		query.append("	description,  	");
    	}
    	query.append("	stwrk_status, eqctg_id,	dept_id, TO_CHAR(SYSDATE, 'YYYYMMDD'),	");
    	query.append(" 	?,  	?, 		remark, 	?,									");
    	query.append("  ?,		? 														");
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
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TASTWRKPOINT												");
    	query.append("(comp_no, 		stwrk_id,		stwrk_point_id,		stwrk_point_no, ");
    	query.append(" step_num,		eqasmb_id, 		std_check_point_id,	check_point, 	");
    	query.append(" check_method, 	fit_basis, 		check_type, 		check_min, 		");
    	query.append(" check_basis_val,	check_max,		uom,				schedule_type,	");
    	query.append(" cycle, 			period_type,	usage,				is_force,		");
    	query.append(" is_active, 		remark,			is_stopeq,			is_fins,		");
    	query.append(" is_funcins															");
    	query.append(")																		");
    	query.append("SELECT																");
    	query.append("	 comp_no,		?,	NEXT VALUE FOR SQASTWRK_POINT_ID,			");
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
    	query.append(" is_active, 		remark,			is_stopeq,			is_fins,		");
    	query.append(" is_funcins															");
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
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TASTWRKWORK									");
    	query.append("(comp_no, 	stwrk_id,		stwrkwork_id,		 		");
    	query.append(" wo_type,		description, 	remark 						");
    	query.append(")															");
    	query.append("SELECT													");
    	query.append("	comp_no,	?,				NEXT VALUE FOR SQASTWRKWORK_ID,	");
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
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TASTWRKWORKPRC								");
    	query.append("(comp_no, 		stwrk_id,		stwrkworkrpc_id,		");
    	query.append(" stwrkwork_id,	step_num, 		eqasmb_desc,			");
    	query.append(" description,		remark 									");
    	query.append(")															");
    	query.append("SELECT													");
    	query.append("	comp_no,		?,				NEXT VALUE FOR SQASTWRKWORKRPC_ID,	");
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
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TASTWRKPART									");
    	query.append("(comp_no, 	stwrk_id,		stwrk_part_id,		 		");
    	query.append(" part_id,		part_desc, 		use_qty,					");
    	query.append(" remark 													");
    	query.append(")															");
    	query.append("SELECT													");
    	query.append("	comp_no,	?,				NEXT VALUE FOR SQASTWRKWORK_ID,	");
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
    /* (non-Javadoc)
     * @see dream.work.pm.std.dao.MaStdPointHdrListDAO#findRevHistId(java.lang.String, java.lang.String)
     */
    @Override
    public String findRevHistId(String id, String compNo)
    {
        // TODO Auto-generated method stub
        return null;
    }
}