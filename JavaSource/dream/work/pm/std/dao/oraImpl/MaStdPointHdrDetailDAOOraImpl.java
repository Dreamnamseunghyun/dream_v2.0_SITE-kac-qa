package dream.work.pm.std.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.work.pm.std.dao.MaStdPointHdrDetailDAO;
import dream.work.pm.std.dto.MaStdPointCommonDTO;
import dream.work.pm.std.dto.MaStdPointHdrDetailDTO;

/**
 * 표준항목 - 상세 dao
 * 
 * @author kim21017
 * @version $Id:  $
 * @since 1.0
 * @spring.bean id="maStdPointHdrDetailDAOTarget"
 * @spring.txbn id="maStdPointHdrDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaStdPointHdrDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MaStdPointHdrDetailDAO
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
    public MaStdPointHdrDetailDTO findDetail(MaStdPointCommonDTO maStdPointCommonDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT																			");
        query.append("		x.stwrk_id stWrkId															");
        query.append("		,x.stwrk_no stWrkNo															");
        query.append("		,x.description stWrkDesc													");
//        query.append("		x.stwrk_status stWrkStatusId,												");
//        query.append("		SFACODE_TO_DESC(x.stwrk_status,'STWRK_STATUS','SYS','','"+loginUser.getLangId()+"') stWrkStatusDesc,		");
//        query.append("		x.pm_type pmTypeId,															");
//        query.append("		x.wo_type woTypeId,															");
//        query.append("		SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','','"+loginUser.getLangId()+"') woTypeDesc,	");
//        query.append("		SFACODE_TO_DESC(x.pm_type,x.wo_type||'_TYPE','SYS','','"+loginUser.getLangId()+"') pmTypeDesc,						");
        query.append("      ,x.eqctg_id eqCtgId															");
        query.append("		,(SELECT full_desc															");
        query.append("		   FROM TAEQCTG																");
        query.append("		  WHERE comp_no = x.comp_no													");
        query.append("		    AND eqctg_id = x.eqctg_id)	eqCtgDesc									");
//        query.append("      x.is_force isforce,														");
//        query.append("      x.is_active isActive,														");
        query.append("      ,x.upd_by updBy																");
        query.append("		,(SELECT emp_name															");
        query.append("		   FROM TAEMP																");
        query.append("		  WHERE comp_no = x.comp_no													");
        query.append("			AND emp_id = x.upd_by)	updName											");
        query.append("      ,x.reg_date regDate															");
        query.append("		,x.work_kind workKind      													");
        query.append("		,x.manual_init_date manualInitDate      									");
        query.append("		,x.manual_title manualTitle													");
        query.append("		,SFACODE_TO_DESC(x.work_kind,'WORK_KIND','SYS','','"+loginUser.getLangId()+"') workKindDesc		");
        query.append("      ,x.revisionhist_id 							revisionhistId					");
        query.append("      ,x.revision_status 							revisionStatusId				");
        query.append("      ,SFACODE_TO_DESC(x.revision_status, 'REVISION_STATUS', 'SYS', '"+loginUser.getCompNo()+"','"+loginUser.getLangId()+"') revisionStatusDesc	");
        query.append("      ,x.is_last_version 							isLastVersion					");
        query.append("		,x.remark 									remark							");
        query.append("FROM   TASTWRKLST x																");
        query.append("WHERE  1=1																		");
        query.getAndQuery("x.comp_no", loginUser.getCompNo());
        query.getAndQuery("x.stwrk_id", maStdPointCommonDTO.getStWrkId());
    
        MaStdPointHdrDetailDTO maStdPointHdrDetailDTO = 
        		(MaStdPointHdrDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaStdPointHdrDetailDTO()));
        
        return maStdPointHdrDetailDTO;
    }
    /**
     * detail insert
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maStdPointHdrDetailDTO
     * @return
     */
    public int insertDetail(MaStdPointHdrDetailDTO maStdPointHdrDetailDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TASTWRKLST                               ");
    	query.append("    (comp_no,           stwrk_id,                    ");
    	query.append("     stwrk_no,          description,                 ");
    	query.append("     eqctg_id,          upd_by,                      ");
    	query.append("     reg_date,          reg_by,                      ");
    	query.append("     manual_init_date,  manual_title,                 ");
    	query.append("     remark,            work_kind,                    ");
    	query.append("     equip_id                                       ");
    	query.append("    )    VALUES                                      ");
    	query.append("    (?,                ?,                            ");
    	query.append("     ?,                ?,                            ");
    	query.append("     ?,                ?,                            ");
    	query.append("     TO_CHAR(SYSDATE,'YYYYMMDD'),                ?,  ");
    	query.append("     ?,                ?,                            ");
    	query.append("     ?,                ?,                             ");
    	query.append("     ?)                                                ");
    	
    	Object[] objects = new Object[] {
    			loginUser.getCompNo(),
    			maStdPointHdrDetailDTO.getStWrkId(),
    	        maStdPointHdrDetailDTO.getStWrkNo(),
    	        maStdPointHdrDetailDTO.getStWrkDesc(),
    	        maStdPointHdrDetailDTO.getEqCtgId(),
    	        loginUser.getEmpId(),
    	        loginUser.getEmpId(),
    	        maStdPointHdrDetailDTO.getManualInitDate().replace("-",""),
    	        maStdPointHdrDetailDTO.getManualTitle(),
    	        maStdPointHdrDetailDTO.getRemark(),
    	        maStdPointHdrDetailDTO.getWorkKind(),
    	        maStdPointHdrDetailDTO.getEquipId()
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail update
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maStdPointHdrDetailDTO
     * @return
     */
    public int updateDetail(MaStdPointHdrDetailDTO maStdPointHdrDetailDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	Object[] objects;

    	query.append("UPDATE TASTWRKLST  SET    ");
    	query.append("    description     = ?,  ");
    	query.append("    eqctg_id        = ?,  ");
    	query.append("    upd_by          = ?,  ");
    	query.append("    work_kind       = ?,  ");
    	query.append("    manual_init_date = ?,  ");
    	query.append("    manual_title    = ?,  ");
    	query.append("    remark          = ?   ");
    	query.append("WHERE stwrk_id      = ?   ");
    	query.append("  AND comp_no       = ?   ");
    	
    	objects = new Object[] {
    			maStdPointHdrDetailDTO.getStWrkDesc(),
    			maStdPointHdrDetailDTO.getEqCtgId(),
    			loginUser.getEmpId(),
    			maStdPointHdrDetailDTO.getWorkKind(),
    			maStdPointHdrDetailDTO.getManualInitDate().replace("-",""),
    	        maStdPointHdrDetailDTO.getManualTitle(),
    	        maStdPointHdrDetailDTO.getRemark(),
    	        maStdPointHdrDetailDTO.getStWrkId(),
    	        loginUser.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    /**
     * detail update
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maStdPointHdrDetailDTO
     * @return
     */
    public int confirmDetail(MaStdPointHdrDetailDTO maStdPointHdrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	Object[] objects;

    	query.append("UPDATE TASTWRKLST		");
    	query.append("SET stwrk_status = ?	");
    	query.append("WHERE comp_no = ?		");
    	query.append("AND stwrk_id  = ?		");
    	
    	objects = new Object[] {
    			"C",
    	        maStdPointHdrDetailDTO.getCompNo(),
    	        maStdPointHdrDetailDTO.getStWrkId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
	@Override
	public String findStWrkId(MaStdPointHdrDetailDTO maStdPointHdrDetailDTO,User loginUser) {
		 QueryBuffer query = new QueryBuffer();
	        
	        query.append("SELECT																			");
	        query.append("		x.stwrk_id stWrkId															");
	        query.append("FROM   TASTWRKLST x																");
	        query.append("WHERE  1=1																		");
	        query.getAndQuery("x.comp_no", loginUser.getCompNo());
	        query.getAndQuery("x.equip_id", maStdPointHdrDetailDTO.getEquipId());
	    
	        List resultList = getJdbcTemplate().queryForList(query.toString());

	        return QueryBuffer.listToString(resultList);
	}
	
	@Override
	public String findStWrkIdCount(MaStdPointHdrDetailDTO maStdPointHdrDetailDTO,User loginUser) {
		QueryBuffer query = new QueryBuffer();
	        
        query.append("SELECT																			");
        query.append("		count(1)															");
        query.append("FROM   TASTWRKLST x																");
        query.append("WHERE  1=1																		");
        query.getAndQuery("x.comp_no", loginUser.getCompNo());
        query.getAndQuery("x.equip_id", maStdPointHdrDetailDTO.getEquipId());
	    
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
	}
}