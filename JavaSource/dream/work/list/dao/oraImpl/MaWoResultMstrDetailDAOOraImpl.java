package dream.work.list.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.pers.appreq.dto.AppReqDetailDTO;
import dream.work.list.dao.MaWoResultMstrDetailDAO;
import dream.work.list.dto.MaWoResultMstrCommonDTO;
import dream.work.list.dto.MaWoResultMstrDetailDTO;
import dream.work.list.dto.MaWoResultPmCalDTO;
import enhance.ottogi.mawo.woresult.dto.MaWoResultFailDetailDTO;

/**
 * 작업결과 - 상세 dao
 * 
 * @author kim21017
 * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 2015/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 * @spring.bean id="maWoResultMstrDetailDAOTarget"
 * @spring.txbn id="maWoResultMstrDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaWoResultMstrDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MaWoResultMstrDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrCommonDTO
     * @return
     */
    public MaWoResultMstrDetailDTO findDetail(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();
        
        String lang = maWoResultMstrCommonDTO.getUserLang();
        
        query.append("SELECT																			");
        query.append("		x.wkor_id													wkOrId,			");
        query.append("		x.wo_no														woNo,			");
        query.append("		x.wo_status													woStatusId,		");
        query.append("		SFACODE_TO_DESC(x.wo_status,'WO_STATUS','SYS','','"+lang+"')				woStatusDesc,	");
        query.append("		(SELECT TO_CHAR(WM_CONCAT(b.equip_id))										");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b											");
        query.append("			WHERE a.comp_no = b.comp_no												");
        query.append("				AND a.equip_id = b.equip_id											");
        query.append("				AND a.wkor_id = x.wkor_id											");
        query.append("				AND a.comp_no = x.comp_no											");
        query.append("			GROUP By a.comp_no, a.wkor_id	) 						AS equipId,		");
        query.append("		(SELECT LISTAGG(b.description, ', ') WITHIN GROUP (ORDER BY b.description)									");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b											");
        query.append("			WHERE a.comp_no = b.comp_no												");
        query.append("				AND a.equip_id = b.equip_id											");
        query.append("				AND a.wkor_id = x.wkor_id											");
        query.append("				AND a.comp_no = x.comp_no											");
        query.append("			GROUP By a.comp_no, a.wkor_id	) 						AS equipDesc,	");
        query.append("		(SELECT TO_CHAR(WM_CONCAT(c.full_desc))										");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b, TAEQLOC c								");
        query.append("			WHERE a.comp_no = b.comp_no												");
        query.append("				AND b.comp_no = c.comp_no											");
        query.append("				AND a.equip_id = b.equip_id											");
        query.append("				AND b.eqloc_id = c.eqloc_id											");
        query.append("				AND a.wkor_id = x.wkor_id											");
        query.append("				AND a.comp_no = x.comp_no											");
        query.append("			GROUP By a.comp_no, a.wkor_id	) 						AS eqLocDesc,	");
        query.append("		x.description												wkOrDesc,		");
        query.append("		x.wo_type													woTypeId,		");
        query.append("		SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','','"+lang+"')					woTypeDesc,		");
        query.append("		x.pm_type													pmTypeId,		");
        query.append("		SFACODE_TO_DESC(x.pm_type,x.wo_type||'_TYPE','SYS','','"+lang+"')		pmTypeDesc,		");
        query.append("		x.shift_type												shiftTypeId,	");
        query.append("		SFACODE_TO_DESC(x.shift_type,'SHIFT_TYPE','SYS','','"+lang+"')			shiftTypeDesc,	");
        query.append("		x.dept_id													deptId,			");
        query.append("		(SELECT description															");
        query.append("		   FROM TADEPT																");
        query.append("		  WHERE comp_no = x.comp_no													");
        query.append("			AND dept_id = x.dept_id)								deptDesc,		");
        query.append("       x.wkctr_id	                             					wkCtrId,		");
        query.append("		 (SELECT description														");
        query.append("		  FROM TAWKCTR																");
        query.append("		  WHERE comp_no = x.comp_no													");
        query.append("		  AND wkctr_id = x.wkctr_id) 			 					wkCtrDesc,		");
        query.append("		x.emp_id													empId,			");
        query.append("		(SELECT emp_name															");
        query.append("		   FROM TAEMP																");
        query.append("		  WHERE comp_no = x.comp_no													");
        query.append("			AND emp_id = x.emp_id)									empDesc,		");
        query.append("		x.start_date												startDate,		");
        query.append("		x.start_time												startTime,		");
        query.append("		x.end_date													endDate,		");
        query.append("		x.end_time													endTime,		");
        query.append("		x.work_time													workTime,		");
        query.append("		x.wkor_date													wkorDate,		");
        query.append("		x.vendor_id													vendorId,		");
        query.append("		x.tot_amt													totAmt,			");
        query.append("      SFAIDTODESC(x.vendor_id, '', 'VENDOR', x.comp_no)           vendorDesc,  	"); 
        query.append("		x.self_vendor_type											selfVendorType,	");
        query.append("		SFACODE_TO_DESC(x.self_vendor_type,'SELF_VENDOR_TYPE','SYS','','"+lang+"') selfVendorTypeDesc,");
        query.append("		x.perform													perform,		");
        query.append("		x.pmaction													pmAction,		");
        query.append("		x.wo_gen_type												woGenType,		");
        query.append("		x.eqloc_id													eqLocId,		");
        query.append("		x.p_wkor_id													parentWoId,		");
        
        
        query.append("        (SELECT user_name                                                             ");
        query.append("           FROM TAUSER                                                                 ");
        query.append("          WHERE comp_no = x.comp_no                                                     ");
        query.append("            AND user_id = x.close_id)                               closeBy,   ");
        query.append("		x.close_date												closeDate,		");
        query.append("		(SELECT wo_no FROM TAWORKORDER aa WHERE aa.comp_no = x.comp_no AND aa.wkor_id = x.p_wkor_id)	parentWoNo,");
		query.append("		(SELECT c.pmcalibstdtp_id													");
		query.append("		FROM TAWOEQUIP a INNER JOIN TAEQUIPMENT b									");
		query.append("		ON a.comp_no = b.comp_no													");
		query.append("		AND a.equip_id = b.equip_id													");
		query.append("		INNER JOIN TAEQTOOL c														");
		query.append("		ON b.comp_no = c.comp_no													");
		query.append("		AND b.equip_id = c.equip_id													");
		query.append("		WHERE 1=1																	");
		query.append("		AND a.comp_no = x.comp_no													");
		query.append("		AND a.wkor_id = x.wkor_id													");
		query.append("		AND ROWNUM=1)							AS pmCalibStdTpId,					");
		query.append("        x.courselist_id                                      courselistId,     ");
        query.append("        (SELECT description FROM TACOURSELIST WHERE courselist_id=x.courselist_id)     trainDesc        ");
        query.append(" 		,(SELECT A.bdlst_id                                                         		");
        query.append("        FROM TABDLST A                                                           		");
        query.append("        WHERE A.comp_no=x.comp_no                                                		");
        query.append("        AND A.ref_id=x.wkor_id                                              		");
        query.append("  AND  A.ref_type = 'WORKORDER'		");
        query.append("        )                                                         bdlstId 		");
        query.append("FROM TAWORKORDER x																");
        query.append("WHERE 1=1																			");
        query.append("  AND x.wkor_id = ?																");
        query.append("  AND x.comp_no = ?																");
    
        Object[] objects = new Object[] {
        		maWoResultMstrCommonDTO.getWkOrId(),
        		maWoResultMstrCommonDTO.getCompNo()
    	};
        
        MaWoResultMstrDetailDTO maWoResultMstrDetailDTO = 
        		(MaWoResultMstrDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new MaWoResultMstrDetailDTO()));
        
        return maWoResultMstrDetailDTO;
    }
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrCommonDTO
     * @return
     */
    public MaWoResultFailDetailDTO findFailDetail(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	String wkOrId = maWoResultMstrCommonDTO.getWkOrId();
    	String compNo = maWoResultMstrCommonDTO.getCompNo();
    	String lang   = maWoResultMstrCommonDTO.getUserLang();
    	
    	query.append("SELECT																				");
        query.append("		x.eqasmb_id														eqAsmbId,		");
        query.append("		(SELECT description																");
        query.append("		   FROM TAEQASMB																");
        query.append("		  WHERE comp_no = x.comp_no														");
        query.append("			AND eqasmb_id = x.eqasmb_id) 								eqAsmbDesc,		");
        query.append("		x.fs_cd															fsCd,			");
        query.append("		(SELECT (select b.key_name														");
        query.append("            			from talang b													");
        query.append("            			where  b.lang = '"+lang+"'										");
        query.append("            			and aa.key_type = b.key_type									");
        query.append("            			and aa.key_no = b.key_no)	description							");
        query.append("		   FROM TAFAILURE aa															");
        query.append("		  WHERE aa.comp_no = x.comp_no													");
        query.append("			AND aa.failure_id = x.fs_cd) 								fsCdDesc,		");
        query.append("		x.fs_desc														fsDesc,			");
        query.append("		x.mo_cd															moCd,			");
        query.append("		(SELECT (select b.key_name														");
        query.append("            			from talang b													");
        query.append("            			where  b.lang = '"+lang+"'										");
        query.append("            			and aa.key_type = b.key_type									");
        query.append("            			and aa.key_no = b.key_no)	description							");
        query.append("		   FROM TAFAILURE aa															");
        query.append("		  WHERE aa.comp_no = x.comp_no													");
        query.append("			AND aa.failure_id = x.mo_cd) 								moCdDesc,		");
        query.append("		x.ca_cd															caCd,			");
        query.append("		x.mo_desc														moDesc,			");
        query.append("		(SELECT (select b.key_name														");
        query.append("            			from talang b													");
        query.append("            			where  b.lang = '"+lang+"'										");
        query.append("            			and aa.key_type = b.key_type									");
        query.append("            			and aa.key_no = b.key_no)	description							");
        query.append("		   FROM TAFAILURE aa															");
        query.append("		  WHERE aa.comp_no = x.comp_no													");
        query.append("			AND aa.failure_id = x.ca_cd) 								caCdDesc,		");
        query.append("		x.ca_desc														caDesc,			");
        query.append("		x.re_cd															reCd,			");
        query.append("		(SELECT (select b.key_name														");
        query.append("            			from talang b													");
        query.append("            			where  b.lang = '"+lang+"'										");
        query.append("            			and aa.key_type = b.key_type									");
        query.append("            			and aa.key_no = b.key_no)	description							");
        query.append("		   FROM TAFAILURE aa															");
        query.append("		  WHERE aa.comp_no = x.comp_no													");
        query.append("			AND aa.failure_id = x.re_cd) 								reCdDesc,		");
        query.append("		x.re_desc														reDesc,			");
        query.append("		x.eqdn_start_date												eqDnStartDate,	");
        query.append("		x.eqdn_start_time												eqDnStartTime,	");
        query.append("		x.eqdn_end_date													eqDnEndDate,	");
        query.append("		x.eqdn_end_time													eqDnEndTime,	");
        query.append("		x.eqdn_work_time												eqDnWorkTime,	");
        query.append("		x.lndn_start_date												lnDnStartDate,	");
        query.append("		x.lndn_start_time												lnDnStartTime,	");
        query.append("		x.lndn_end_date													lnDnEndDate,	");
        query.append("		x.lndn_end_time													lnDnEndTime,	");
        query.append("		x.lndn_work_time												lnDnWorkTime,	");
        query.append("		x.remark														remark,			");
        query.append("		(SELECT equip_id																");
        query.append("		   FROM TAWOEQUIP																");
        query.append("		  WHERE comp_no = x.comp_no														");
        query.append("			AND wkor_id = x.wkor_id 												    ");
        query.append("			AND rownum = 1         ) 									equipId			");
        query.append("FROM   TAWOFAIL x																		");
        query.append("WHERE  x.wkor_id  = ?         														");
        query.append("  AND  x.comp_no  = ?         														");
        query.append("  AND ROWNUM = 1																		");
    
        Object[] objects = new Object[] {
        		maWoResultMstrCommonDTO.getWkOrId(),
            	maWoResultMstrCommonDTO.getCompNo()
    	};
        
//    	MaWoResultFailDetailDTO maWoResultFailDetailDTO = 
//    			(MaWoResultFailDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaWoResultFailDetailDTO()));
    	
    	MaWoResultFailDetailDTO maWoResultFailDetailDTO = 
    			(MaWoResultFailDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new MaWoResultFailDetailDTO()));
    	
    	return maWoResultFailDetailDTO;
    }
    
    /**
     * detail calib find
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrCommonDTO
     * @return
     */
    public MaWoResultPmCalDTO findCalDetail(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	String wkOrId = maWoResultMstrCommonDTO.getWkOrId();
    	String compNo = maWoResultMstrCommonDTO.getCompNo();
    	String lang   = maWoResultMstrCommonDTO.getUserLang();
    	
    	query.append("SELECT																				");
        query.append("		x.wkor_id														wkorId,			");
        query.append("		x.calib_env														calEnv,			");
        query.append("		x.calib_corp													calCorpId,		");
        query.append("		SFACODE_TO_DESC(x.calib_corp,'CALIB_CORP','USR','"+compNo+"','"+lang+"')	calCorpDesc,	");
        query.append("		x.calib_type													calTypeId,		");
        query.append("		SFACODE_TO_DESC(x.calib_type,'CALIB_TYPE','SYS','','"+lang+"')	calTypeDesc,	");
        query.append("		x.calib_device													calDevice,		");
        query.append("		x.calib_result_status											calRsltStatId,	");
        query.append("		SFACODE_TO_DESC(x.calib_result_status,'CALIB_RSLT_STATUS','SYS','','"+lang+"')	calRsltStatDesc,	");
        query.append("		x.calib_sopdoc_no    											calibSopdocNo 	");
        query.append("FROM   TAWOCALIB x																	");
        query.append("WHERE  x.wkor_id  = ?         														");
        query.append("  AND  x.comp_no  = ?         														");
        query.append("  AND ROWNUM = 1																		");
    
        Object[] objects = new Object[] {
        		wkOrId,
        		compNo
    	};
        
        MaWoResultPmCalDTO maWoResultPmCalDTO = 
    			(MaWoResultPmCalDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new MaWoResultPmCalDTO()));
    	
    	return maWoResultPmCalDTO;
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     */
    public int insertDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("INSERT INTO TAWORKORDER							");
    	query.append("	(comp_no,		wkor_id,		wo_status,		");
    	query.append("					description,	wo_type,		");
    	query.append("	 dept_id,		pm_type,		emp_id,			");
    	query.append("	 start_date,	start_time,		end_date,		");
    	query.append("	 end_time,		work_time,		perform,		");
    	query.append("	 wo_no,         vendor_id,      self_vendor_type,");
    	query.append("   wo_gen_type,   p_wkor_id,		shift_type,		");
    	query.append("   wkor_date,		tot_amt,		eqloc_id,		");
    	query.append("   pmaction,		wkctr_id,     	courselist_id	");
    	query.append("	)	VALUES										");
    	query.append("	(?,				?,				?,				");
    	query.append("	 				?,				?,				");
    	query.append("	 ?,				?,				?,				");
    	query.append("	 ?,				?,				?,				");
    	query.append("	 ?,				?,				?,				");
    	query.append("	 ?,				?,				?,				");
    	query.append("   ?,             ?,				?,				");
    	query.append("   ?,				?,				?,				");
    	query.append("   ?,				?,    			?			    ");
    	query.append("	)												");
    	
    	Object[] objects = new Object[] {
    			maWoResultMstrDetailDTO.getCompNo(),
    			maWoResultMstrDetailDTO.getWkOrId(),
    			maWoResultMstrDetailDTO.getWoStatusId(),
    			maWoResultMstrDetailDTO.getWkOrDesc(),
    			maWoResultMstrDetailDTO.getWoTypeId(),
    			maWoResultMstrDetailDTO.getDeptId(),
    			maWoResultMstrDetailDTO.getPmTypeId(),
    			maWoResultMstrDetailDTO.getEmpId(),
    			maWoResultMstrDetailDTO.getStartDate(),
    			maWoResultMstrDetailDTO.getStartTime(),
    			maWoResultMstrDetailDTO.getEndDate(),
    			maWoResultMstrDetailDTO.getEndTime(),
    			maWoResultMstrDetailDTO.getWorkTime(),
    			maWoResultMstrDetailDTO.getPerform(),
    			maWoResultMstrDetailDTO.getWoNo(),
    			maWoResultMstrDetailDTO.getVendorId(),
    			maWoResultMstrDetailDTO.getSelfVendorType(),
    			"WORSLT",
    			maWoResultMstrDetailDTO.getParentWoId(),
    			maWoResultMstrDetailDTO.getShiftTypeId(),
    			maWoResultMstrDetailDTO.getWkorDate(),
    			maWoResultMstrDetailDTO.getTotAmt(),
    			maWoResultMstrDetailDTO.getEqLocId(),
    			maWoResultMstrDetailDTO.getPmAction(),
    			maWoResultMstrDetailDTO.getWkCtrId(),
    			maWoResultMstrDetailDTO.getCourseListId()
    	};
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	
    	if(!"".equals(maWoResultMstrDetailDTO.getEquipId())&&maWoResultMstrDetailDTO.getEquipId()!=null){
    		query = new QueryBuffer();
    		
    		query.append("INSERT INTO TAWOEQUIP(comp_no, woequip_id,wkor_id,equip_id)	");
    		query.append("VALUES(?,SQAWOEQUIP_ID.NEXTVAL,?,?)							");
    		Object[] objects1 = new Object[] {
    				maWoResultMstrDetailDTO.getCompNo(),
    				maWoResultMstrDetailDTO.getWkOrId(),
    				maWoResultMstrDetailDTO.getEquipId()
        	};
        	rtnValue = this.getJdbcTemplate().update(query.toString(), objects1);
    	}
    	
    	return rtnValue;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     */
    public int updateDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	
    	query.append("UPDATE TAWORKORDER SET		");
    	query.append("	description			= ?,	");
    	query.append("	wo_type				= ?,	");
    	query.append("	dept_id				= ?,	");
    	query.append("	pm_type				= ?,	");
    	query.append("	emp_id				= ?,	");
    	query.append("	start_date			= ?,	");
    	query.append("	start_time			= ?,	");
    	query.append("	end_date			= ?,	");
    	query.append("	end_time			= ?,	");
    	query.append("	work_time			= ?,	");
    	query.append("	self_vendor_type	= ?,	");
    	query.append("	vendor_id			= ?,	");
    	query.append("	perform				= ?,	");
    	query.append("	pmaction			= ?,	");
    	query.append("	wkor_date			= ?,	");
    	query.append("	tot_amt				= ?,	");
    	query.append("	shift_type			= ?,	");
    	query.append("	p_wkor_id			= ?,	");
    	query.append("	eqloc_id			= ?,	");
    	query.append("	wkctr_id			= ?,		");
    	query.append("    courselist_id    = ?     ");
    	query.append("WHERE wkor_id	 		= ?		");
    	query.append("  AND comp_no			= ?		");
    	
    	Object[] objects = new Object[] {
    			maWoResultMstrDetailDTO.getWkOrDesc(),
    			maWoResultMstrDetailDTO.getWoTypeId(),
    			maWoResultMstrDetailDTO.getDeptId(),
    			maWoResultMstrDetailDTO.getPmTypeId(),
    			maWoResultMstrDetailDTO.getEmpId(),
    			maWoResultMstrDetailDTO.getStartDate(),
    			maWoResultMstrDetailDTO.getStartTime(),
    			maWoResultMstrDetailDTO.getEndDate(),
    			maWoResultMstrDetailDTO.getEndTime(),
    			maWoResultMstrDetailDTO.getWorkTime(),
    			maWoResultMstrDetailDTO.getSelfVendorType(),
    			maWoResultMstrDetailDTO.getVendorId(),
    			maWoResultMstrDetailDTO.getPerform(),
    			maWoResultMstrDetailDTO.getPmAction(),
    			maWoResultMstrDetailDTO.getWkorDate(),
    			maWoResultMstrDetailDTO.getTotAmt(),
    			maWoResultMstrDetailDTO.getShiftTypeId(),
    			maWoResultMstrDetailDTO.getParentWoId(),
    			maWoResultMstrDetailDTO.getEqLocId(),
    			maWoResultMstrDetailDTO.getWkCtrId(),
    			maWoResultMstrDetailDTO.getCourseListId(),
    			maWoResultMstrDetailDTO.getWkOrId(),
    			maWoResultMstrDetailDTO.getCompNo()
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	
    	if(!"".equals(maWoResultMstrDetailDTO.getEquipId())&&maWoResultMstrDetailDTO.getEquipId()!=null){
    		query = new QueryBuffer();
    		
    		query.append("UPDATE TAWOEQUIP SET equip_id = ?			");
    		query.append("WHERE comp_no   = ?						");
    		query.append("  AND wkor_id   = ?						");
    		Object[] objects1 = new Object[] {
    				maWoResultMstrDetailDTO.getEquipId(),
    				maWoResultMstrDetailDTO.getCompNo(),
    				maWoResultMstrDetailDTO.getWkOrId()
        	};
        	rtnValue = this.getJdbcTemplate().update(query.toString(), objects1);
    	}
    	
    	return rtnValue;
    }
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultFailDetailDTO
     * @param maWoResultMstrCommonDTO
     * @return
     */
    public int updateFailDetail(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO, MaWoResultFailDetailDTO maWoResultFailDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("MERGE INTO TAWOFAIL a																							");
    	query.append("USING(	SELECT 	? eqAsmbId,																					");
    	query.append("					? fsCd,																						");
    	query.append("					? fsDesc,																					");
    	query.append("					? moCd,																						");
    	query.append("					? moDesc,																					");
    	query.append("					? caCd,																						");
    	query.append("					? caDesc,																					");
    	query.append("					? reCd,																						");
    	query.append("					? reDesc,																					");
    	query.append("					? eqDnStartDate,																			");
    	query.append("					? eqDnStartTime,																			");
    	query.append("					? eqDnEndDate,																				");
    	query.append("					? eqDnEndTime,																				");
    	query.append("					? eqDnWorkTime,																				");
    	query.append("					? lnDnStartDate,																			");
    	query.append("					? lnDnStartTime,																			");
    	query.append("					? lnDnEndDate,																				");
    	query.append("					? lnDnEndTime,																				");
    	query.append("					? lnDnWorkTime,																				");
    	query.append("					? remark,																					");
    	query.append("					? wkOrId,																					");
    	query.append("					? compNo																					");
    	query.append("			FROM DUAL) b																						");
    	query.append("ON(	a.comp_no = b.compNo																					");
    	query.append("	AND a.wkor_id = b.wkOrId	)																				");
    	query.append("WHEN MATCHED THEN																								");
    	query.append("	UPDATE SET 	a.eqasmb_id = b.eqAsmbId,																		");
    	query.append("				a.fs_cd = b.fsCd,																				");
    	query.append("				a.fs_desc = b.fsDesc,																			");
    	query.append("				a.mo_cd = b.moCd,																				");
    	query.append("				a.mo_desc = b.moDesc,																			");
    	query.append("				a.ca_cd = b.caCd,																				");
    	query.append("				a.ca_desc = b.caDesc,																			");
    	query.append("				a.re_cd = b.reCd,																				");
    	query.append("				a.re_desc = reDesc,																				");
    	query.append("				a.eqdn_start_date = b.eqDnStartDate,															");
    	query.append("				a.eqdn_start_time = b.eqDnStartTime,															");
    	query.append("				a.eqdn_end_date = b.eqDnEndDate,																");
    	query.append("				a.eqdn_end_time = b.eqDnEndTime,																");
    	query.append("				a.eqdn_work_time = b.eqDnWorkTime,																");
    	query.append("				a.lndn_start_date = b.lnDnStartDate,															");
    	query.append("				a.lndn_start_time = b.lnDnStartTime,															");
    	query.append("				a.lndn_end_date = b.lnDnEndDate,																");
    	query.append("				a.lndn_end_time = b.lnDnEndTime,																");
    	query.append("				a.lndn_work_time = b.lnDnWorkTime,																");
    	query.append("				a.remark	= b.remark																			");
    	query.append("WHEN NOT MATCHED THEN																							");
    	query.append("	INSERT (a.comp_no,			a.wofail_id,		a.wkor_id,			a.eqasmb_id, 		a.ca_cd,			");
    	query.append("			a.ca_desc, 			a.re_cd,			a.re_desc,			a.eqdn_start_date,	a.eqdn_start_time,	");
    	query.append("			a.eqdn_end_date,	a.eqdn_end_time,	a.eqdn_work_time,	a.lndn_start_date,	a.lndn_start_time,	");
    	query.append("			a.lndn_end_date,	a.lndn_end_time,	a.lndn_work_time,	a.remark,							 	");
    	query.append("			a.mo_cd,			a.mo_desc,          a.fs_cd,			a.fs_desc                     )		    ");
    	query.append("	VALUES (b.compNo,			SQAWOFAIL_ID.nextval,b.wkOrId,			b.eqAsmbId,			b.caCd,				");
    	query.append("			b.caDesc,			b.reCd,				b.reDesc,			b.eqDnStartDate,	b.eqDnStartTime,	");
    	query.append("			b.eqDnEndDate,		b.eqDnEndTime,		b.eqDnWorkTime,		b.lnDnStartDate,	b.lnDnStartTime,	");
    	query.append("			b.lnDnEndDate,		b.lnDnEndTime,		b.lnDnWorkTime,		b.remark,								");
    	query.append("			b.moCd,				b.moDesc,           b.fsCd,				b.fsDesc       )						");
    	
    	Object[] objects = new Object[] {
    			maWoResultFailDetailDTO.getEqAsmbId(),
    			maWoResultFailDetailDTO.getFsCd(),
    			maWoResultFailDetailDTO.getFsDesc(),
    			maWoResultFailDetailDTO.getMoCd(),
    			maWoResultFailDetailDTO.getMoDesc(),
    			maWoResultFailDetailDTO.getCaCd(),
    			maWoResultFailDetailDTO.getCaDesc(),
    			maWoResultFailDetailDTO.getReCd(),
    			maWoResultFailDetailDTO.getReDesc(),
    			maWoResultFailDetailDTO.getEqDnStartDate(),
    			maWoResultFailDetailDTO.getEqDnStartTime(),
    			maWoResultFailDetailDTO.getEqDnEndDate(),
    			maWoResultFailDetailDTO.getEqDnEndTime(),
    			maWoResultFailDetailDTO.getEqDnWorkTime(),
    			maWoResultFailDetailDTO.getLnDnStartDate(),
    			maWoResultFailDetailDTO.getLnDnStartTime(),
    			maWoResultFailDetailDTO.getLnDnEndDate(),
    			maWoResultFailDetailDTO.getLnDnEndTime(),
    			maWoResultFailDetailDTO.getLnDnWorkTime(),
    			maWoResultFailDetailDTO.getRemark(),
    			maWoResultMstrCommonDTO.getWkOrId(),
    			maWoResultMstrCommonDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail calib update
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 2015/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultPmCalDTO
     * @param maWoResultMstrCommonDTO
     * @return
     */
    public int updateCalDetail(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO, MaWoResultPmCalDTO maWoResultPmCalDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("MERGE INTO TAWOCALIB a												");
    	query.append("USING(	SELECT 	? calEnv,											");
    	query.append("					? calCorpId,										");
    	query.append("					? calTypeId,										");
    	query.append("					? calRsltStatId,									");
    	query.append("					? wkOrId,											");
    	query.append("					? calibSopdocNo,    								");
    	query.append("					? compNo											");
    	query.append("			FROM DUAL) b												");
    	query.append("ON(	a.comp_no = b.compNo											");
    	query.append("	AND a.wkor_id = b.wkOrId	)										");
    	query.append("WHEN MATCHED THEN														");
    	query.append("	UPDATE SET 	a.calib_env = b.calEnv,									");
    	query.append("				a.calib_corp = b.calCorpId,								");
    	query.append("				a.calib_type = b.calTypeId,								");
    	query.append("				a.calib_sopdoc_no = b.calibSopdocNo,		    		");
    	query.append("				a.calib_result_status = b.calRsltStatId					");
    	query.append("WHEN NOT MATCHED THEN													");
    	query.append("	INSERT (a.comp_no,		a.wkor_id,		a.calib_env,				");
    	query.append("			a.calib_corp,	a.calib_type,	a.calib_result_status,		");
    	query.append("			a.calib_sopdoc_no										)	");
    	query.append("	VALUES (b.compNo,		b.wkOrId,		b.calEnv,					");
    	query.append("			b.calCorpId,	b.calTypeId,	b.calRsltStatId,	 		");
    	query.append("			b.calibSopdocNo 										)	");
    	
    	Object[] objects = new Object[] {
    			maWoResultPmCalDTO.getCalEnv(),
    			maWoResultPmCalDTO.getCalCorpId(),
    			maWoResultPmCalDTO.getCalTypeId(),
    			maWoResultPmCalDTO.getCalRsltStatId(),
    			maWoResultMstrCommonDTO.getWkOrId(),
    			maWoResultPmCalDTO.getCalibSopdocNo(),
    			maWoResultMstrCommonDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     */
    public int completeDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("UPDATE TAWORKORDER SET		");
    	query.append("	wo_status			= 'C',	");
    	query.append("	close_id			= ?,  	");
    	query.append("	close_date			= to_char(sysdate,'yyyymmdd')  	");
    	query.append("WHERE wkor_id	 		= ?		");
    	query.append("  AND comp_no			= ?		");
    	
    	Object[] objects = new Object[] {
    			maWoResultMstrDetailDTO.getEnterBy(),
    			maWoResultMstrDetailDTO.getWkOrId(),
    			maWoResultMstrDetailDTO.getCompNo()
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
    
    public int create4wp(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("begin                                                          ");
    	query.append("SP_WOMAKE_4WP_BYONE(                                           ");
    	query.append("                  '"+maWoResultMstrDetailDTO.getCompNo()+"'    ");
    	query.append("                 ,'"+maWoResultMstrDetailDTO.getWkOrId()+"'    ");
    	query.append("                 );                                            ");
    	query.append("end;                                                           ");
    	
    	this.getJdbcTemplate().execute(query.toString());
    	
    	return 0;
    }
    
    /**
     * update pm sched
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     */
    public int updatePmSched(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("UPDATE TAPMSCHED	 SET								");
    	query.append("	pmsched_status		= 'C'							");
    	query.append("	,actual_date		= to_char(sysdate,'yyyymmdd')	");
    	query.append("	,actual_time		= to_char(sysdate,'HH24MI')		");
    	query.append("	,check_by			= ?								");
    	query.append("WHERE wkor_id	 		= ?								");
    	query.append("  AND comp_no			= ?								");
    	
    	Object[] objects = new Object[] {
    			maWoResultMstrDetailDTO.getEnterBy(),
    			maWoResultMstrDetailDTO.getWkOrId(),
    			maWoResultMstrDetailDTO.getCompNo()
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
    
    public int createPMPointHistory(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;

    	query.append("delete from TAPMPOINTHIST a                                ");
    	query.append("where exists (select b.comp_no                             ");
    	query.append("                     from TAWOPOINT b                      ");
    	query.append("                     where a.comp_no = b.comp_no           ");
    	query.append("                         and a.pm_point_id = b.pm_point_id ");
    	query.append("                         and b.comp_no = ?                 ");
    	query.append("                         and b.wkor_id = ?                 ");
    	query.append("                   )                                       ");

    	
    	Object[] objects = new Object[] {
    			 maWoResultMstrDetailDTO.getCompNo()
    			,maWoResultMstrDetailDTO.getWkOrId()
    			
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	
    	query = new QueryBuffer();
    	query.append("insert into TAPMPOINTHIST(comp_no, pm_point_id                                       ");
    	query.append("                                         , work_date1, result_value1, result_status1 ");
    	query.append("                                         , work_date2, result_value2, result_status2 ");
    	query.append("                                         , work_date3, result_value3, result_status3 ");
    	query.append("                                        )                                            ");
    	query.append("select comp_no                                                                       ");
    	query.append("         ,pm_point_id                                                                ");
    	query.append("         ,SFPMRESULTVALUE(comp_no, pm_point_id, 'DATE',1)       as  work_date1       ");
    	query.append("         ,SFPMRESULTVALUE(comp_no, pm_point_id, 'VALUE',1)      as result_value1     ");
    	query.append("         ,SFPMRESULTVALUE(comp_no, pm_point_id, 'STATUS',1)   as result_status1      ");
    	query.append("         ,SFPMRESULTVALUE(comp_no, pm_point_id, 'DATE',2)       as work_date2        ");
    	query.append("         ,SFPMRESULTVALUE(comp_no, pm_point_id, 'VALUE',2)     as result_value2      ");
    	query.append("         ,SFPMRESULTVALUE(comp_no, pm_point_id, 'STATUS',2)   as result_status2      ");
    	query.append("         ,SFPMRESULTVALUE(comp_no, pm_point_id, 'DATE',3)       as work_date3        ");
    	query.append("         ,SFPMRESULTVALUE(comp_no, pm_point_id, 'VALUE',3)     as result_value2      ");
    	query.append("         ,SFPMRESULTVALUE(comp_no, pm_point_id, 'STATUS',3)  as result_status3       ");
    	query.append("from TAWOPOINT                                                                       ");
    	query.append("where comp_no = ?                                                                    ");
    	query.append("    and wkor_id = ?                                                                  ");
    	
    	objects = new Object[] {
   			 maWoResultMstrDetailDTO.getCompNo()
   			,maWoResultMstrDetailDTO.getWkOrId()
   	     };
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
   	
    	
    	return rtnValue;
    }
    
    /**
     * create point data
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     */
    public int createPoint(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("DELETE FROM TAWOSTPOINT ");
    	query.append("WHERE comp_no = '"+maWoResultMstrDetailDTO.getCompNo()+"'");
    	query.append("AND wkor_id   = '"+maWoResultMstrDetailDTO.getWkOrId()+"'");
    	
    	rtnValue = getJdbcTemplate().update(query.toString());
    	
    	query = new QueryBuffer();
    	query.append("INSERT INTO TAWOSTPOINT												");
    	query.append("	(comp_no ,wostpoint_id,wkor_id,stwrk_point_id, st_point_rslt_status)");
    	query.append("SELECT a.comp_no, SQASTWRK_POINT_ID.NEXTVAL, ?, stwrk_point_id,'GD'	");
    	query.append("FROM TASTWRKPOINT a, TASTWRKLST b										");
    	query.append("WHERE 1=1																");
    	query.append("AND a.comp_no = b.comp_no												");
    	query.append("AND a.stwrk_id = b.stwrk_id											");
    	query.getAndQuery("a.comp_no", maWoResultMstrDetailDTO.getCompNo());
    	query.getAndQuery("a.is_active", "Y");
    	query.getAndQuery("b.is_active", "Y");
    	query.getAndQuery("b.is_force", "Y");
    	query.getAndQuery("b.pm_type", maWoResultMstrDetailDTO.getPmTypeId());
    	
    	
    	Object[] objects = new Object[] {
    			maWoResultMstrDetailDTO.getWkOrId()
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
    
    /**
     * 부품수리 자재데이터 생성
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     */
    public int insertPtRepair(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("INSERT INTO  TAPTREPAIRLIST										");
    	query.append("(comp_no,				ptrepairlist_id,		ptrepairlist_no,	");
    	query.append(" ptrepairlist_status,	wkor_id,				wopart_id,			");
    	query.append(" dept_id,				wcode_id,				part_id,			");
    	query.append(" repair_qty,			reg_date)									");
    	query.append("SELECT comp_no													");
    	query.append("		,SQAPTREPAIRLIST_ID.NEXTVAL									");
    	query.append("		,SQAPTREPAIRLIST_ID.CURRVAL									");
    	query.append("		,'W'														");
    	query.append("		,wkor_id													");
    	query.append("		,wopart_id													");
    	query.append("		,"+maWoResultMstrDetailDTO.getDeptId()+"					");
    	query.append("		,wcode_id													");
    	query.append("		,part_id													");
    	query.append("		,use_qty													");
    	query.append("		,(SELECT end_date 											");
    	query.append("		 	FROM TAWORKORDER x										");
    	query.append("		 	WHERE x.comp_no = a.comp_no								");
    	query.append("		 	  AND x.wkor_id = a.wkor_id)							");
    	query.append("FROM TAWOPARTS a													");
    	query.append("WHERE comp_no			= ?											");
    	query.append("  AND wkor_id			= ?											");
    	
    	Object[] objects = new Object[] {
    			maWoResultMstrDetailDTO.getCompNo(),
    			maWoResultMstrDetailDTO.getWkOrId()
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
    
    /**
     * 출고이력 데이터 생성
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     */
    public int insertPtIssHist(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("INSERT INTO  TAPTISSHIST											");
    	query.append("(comp_no,				ptisshist_id,		ptiss_mode,				");
    	query.append(" ptiss_type,			isslist_id,			dept_id,				");
    	query.append(" wcode_id,			iss_date,			part_id,				");
    	query.append(" iss_qty,				unit_price,			tot_price,	part_grade)	");
    	query.append("SELECT x.comp_no													");
    	query.append("		,SQAPTISSHIST_ID.NEXTVAL									");
    	query.append("		,'C'														");
    	query.append("		,'WOISS'													");
    	query.append("		,(SELECT ptisslist_id 										");
    	query.append("			FROM TAPTISSLIST										");
    	query.append("			WHERE comp_no = x.comp_no								");
    	query.append("			  AND wopart_id = x.wopart_id							");
    	query.append("			  AND wkor_id = x.wkor_id)								");
    	query.append("		,"+maWoResultMstrDetailDTO.getDeptId()+"					");
    	query.append("		,NVL(x.wcode_id,0)											");
    	query.append("		,TO_CHAR(sysdate,'yyyymmdd')								");
    	query.append("		,x.part_id													");
    	query.append("		,NVL(x.use_qty,0)											");
    	query.append("		,(SELECT NVL(last_price,0) FROM TAPARTS						");
    	query.append("		  WHERE comp_no = x.comp_no AND part_id = x.part_id)		");
    	query.append("		,NVL(x.use_qty,0)*(SELECT NVL(last_price,0) FROM TAPARTS	");
    	query.append("		  WHERE comp_no = x.comp_no AND part_id = x.part_id)		");
    	query.append("		,part_grade													");
    	query.append("FROM TAWOPARTS x													");
    	query.append("WHERE comp_no			= ?											");
    	query.append("  AND wkor_id			= ?											");
    	Object[] objects = new Object[] {
    			maWoResultMstrDetailDTO.getCompNo(),
    			maWoResultMstrDetailDTO.getWkOrId()
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
    
    /**
     * 정상출고내역 데이터 생성
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     */
    public int insertPtIssList(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO, String wopartId, String ptisslistId)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("INSERT INTO  TAPTISSLIST											");
    	query.append("(comp_no,				ptisslist_id,		wopart_id,				");
    	query.append(" wkor_id,				wcode_id,			part_grade,				");
    	query.append(" issue_date,			part_id,			ptiss_status,   		");
    	query.append(" issue_qty,			unit_price,			tot_price,				");
    	query.append(" charg,			    bwart_code,         eqloc_id	)			");
    	query.append("SELECT x.comp_no													");
    	query.append("		,?															");
    	query.append("		,x.wopart_id												");
    	query.append("		,x.wkor_id													");
    	query.append("		,NVL(x.wcode_id,0)											");
    	query.append("		,x.part_grade												");
    	query.append("		,TO_CHAR(sysdate,'yyyymmdd')								");
    	query.append("		,x.part_id													");
    	query.append("      ,'W'                                                        ");
    	query.append("		,NVL(x.use_qty,0)											");
    	query.append("		,(SELECT NVL(last_price,0) FROM TAPARTS						");
    	query.append("		  WHERE comp_no = x.comp_no AND part_id = x.part_id)		");
    	query.append("		,NVL(x.use_qty,0)*(SELECT NVL(last_price,0) FROM TAPARTS	");
    	query.append("		  WHERE comp_no = x.comp_no AND part_id = x.part_id)		");
    	query.append("		,x.charg													");
    	query.append("		,x.bwart_code    											");
    	query.append("      ,(SELECT b.eqloc_id											");
    	query.append("        FROM   TAWOEQUIP a INNER JOIN TAEQUIPMENT b				");
    	query.append("        		ON a.comp_no = b.comp_no  AND a.equip_id = b.equip_id	");
    	query.append("        WHERE  ROWNUM = 1											");
    	query.append("          AND  a.wkor_id = x.wkor_id								");
    	query.append("      ) eqlocId													");
    	query.append("FROM TAWOPARTS x													");
    	query.append("WHERE comp_no			= ?											");
    	query.append("  AND wkor_id			= ?											");
    	query.append("  AND wopart_id		= ?											");
    	
    	Object[] objects = new Object[] {
    			ptisslistId,
    			maWoResultMstrDetailDTO.getCompNo(),
    			maWoResultMstrDetailDTO.getWkOrId(),
    			wopartId
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
    
    /**
     * 정상출고재활용 데이터 생성
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     */
    public int insertPtIssRecList(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO, String wopartId, String ptisslistId)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("INSERT INTO TARECPTISSLIST													");
    	query.append("(		comp_no                 ,recptisslist_id            ,ptisslist_id		");
    	query.append("		,recptstock_id          ,part_id                    ,werks				");
    	query.append("		,lgort                  ,matnr                      ,maktx				");
    	query.append("		,z_spdat                ,z_seqno										");
    	query.append(")																				");
    	query.append("SELECT 																		");
    	query.append("       x.comp_no																");
    	query.append("       ,SQARECPTIsSLiST_ID.NEXTVAL											");
    	query.append("       ,?																		");
    	query.append("       ,x.recptstock_id														");
    	query.append("       ,x.part_id 															");
    	query.append("       ,x.werks																");
    	query.append("       ,x.lgort																");
    	query.append("       ,x.matnr																");
    	query.append("       ,x.maktx																");
    	query.append("       ,x.z_spdat																");
    	query.append("       ,x.z_seqno																");
    	query.append("FROM TARECWOPARTS x INNER JOIN TAWOPARTS y ON x.wopart_id = y.wopart_id  AND x.part_id = y.part_id              		");
    	query.append("WHERE x.comp_no		= ?														");
    	query.append("  AND x.wopart_id		= ?														");
    	
    	Object[] objects = new Object[] {
    			ptisslistId,
    			maWoResultMstrDetailDTO.getCompNo(),
    			wopartId
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
    
    public int createPtRepairList(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("insert into taptrepairlist(                                                 ");
    	query.append("    comp_no ,ptrepairlist_id ,ptrepairlist_no ,ptrepairlist_status ,wkor_id ");
    	query.append("    ,wopart_id ,reg_date ,dept_id ,request_date ,request_by                 ");
    	query.append("    ,wcode_id ,part_id ,repair_qty                                          ");
    	query.append(")                                                                           ");
    	query.append("select                                                                      ");
    	query.append("    a.comp_no                           as comp_no                          ");
    	query.append("    ,sqaptrepairlist_id.nextval         as ptrepairlist_id                  ");
    	query.append("    ,sqaptrepairlist_id.nextval         as ptrepairlist_no                  ");
    	query.append("    ,'W'                                as ptrepairlist_status              ");
    	query.append("    ,a.wkor_id                          as wkor_id                          ");
    	query.append("    ,a.wopart_id                        as wopart_id                        ");
    	query.append("    ,to_char(sysdate,'yyyymmdd')        as reg_date                         ");
    	query.append("    ,c.dept_id                          as dept_id                          ");
    	query.append("    ,to_char(sysdate,'yyyymmdd')        as request_date                     ");
    	query.append("    ,c.emp_id                           as request_by                       ");
    	query.append("    ,a.wcode_id                         as wcode_id                         ");
    	query.append("    ,a.part_id                          as part_id                          ");
    	query.append("    ,a.use_qty                          as repair_qty                       ");
    	query.append("from tawoparts a, taparts b, taworkorder c                                  ");
    	query.append("where a.comp_no = b.comp_no                                                 ");
    	query.append("    and a.part_id = b.part_id                                               ");
    	query.append("    and a.comp_no = c.comp_no                                               ");
    	query.append("    and a.wkor_id = c.wkor_id                                               ");
    	query.append("    and b.part_categ = 'SPPT'                                               "); //--보전자재만 
    	query.append("    and b.mro_type = 'R'                                                    "); //--수리순환품
    	query.append("    and b.is_serial_part <> 'Y'                                             "); // Serial 자재
    	query.append("    and a.comp_no = ?                                                       ");
    	query.append("    and a.wkor_id = ?                                                       ");

    	
    	Object[] objects = new Object[] {
    			maWoResultMstrDetailDTO.getCompNo(),
    			maWoResultMstrDetailDTO.getWkOrId()
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
    

	public int createSerialPtRepairList(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) {
		QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("insert into taptrepairlist(                                                 	");
    	query.append("    comp_no ,ptrepairlist_id ,ptrepairlist_no ,ptrepairlist_status ,wkor_id 	");
    	query.append("    ,wopart_id ,reg_date ,dept_id ,request_date ,request_by                 	");
    	query.append("    ,wcode_id ,part_id ,repair_qty,serial_no, equip_id,eqloc_id             	");
    	query.append(")                                                                           	");
    	query.append("select                                                                        ");
    	query.append("    a.comp_no                           as comp_no                          	");
    	query.append("    ,sqaptrepairlist_id.nextval         as ptrepairlist_id                  	");
    	query.append("    ,sqaptrepairlist_id.nextval         as ptrepairlist_no                  	");
    	query.append("    ,'W'                                as ptrepairlist_status              	");
    	query.append("    ,a.wkor_id                          as wkor_id                          	");
    	query.append("    ,a.wopart_id                        as wopart_id                        	");
    	query.append("    ,to_char(sysdate,'yyyymmdd')        as reg_date                         	");
    	query.append("    ,c.dept_id                          as dept_id                          	");
    	query.append("    ,to_char(sysdate,'yyyymmdd')        as request_date                     	");
    	query.append("    ,c.emp_id                           as request_by                       	");
    	query.append("    ,a.wcode_id                         as wcode_id                         	");
    	query.append("    ,a.part_id                          as part_id                          	");
    	query.append("    ,'1'                                as repair_qty							");
    	query.append("    ,f.serial_no 																");
    	query.append("    ,f.equip_id                												");
    	query.append("    ,f.eqloc_id                												");
    	query.append("from tawoparts a, taparts b, taworkorder c, TAWOPARTS_SERIAL h, taeqdevice d, taequipment f                                 	");
    	query.append("where a.comp_no = b.comp_no                                                 	");
    	query.append("    and a.part_id = b.part_id                                               	");
    	query.append("    and a.comp_no = c.comp_no                                               	");
    	query.append("    and a.wkor_id = c.wkor_id						                            ");
    	query.append("    and a.wopart_id = h.wopart_id					                            ");
    	query.append("    and h.part_id = d.part_id     				                            ");
    	query.append("    and d.equip_id = f.equip_id        			                            ");
    	query.append("    and h.out_serial_no = f.serial_no      		                            ");
    	query.append("    and b.is_serial_part ='Y'                                                 ");
    	query.append("    and b.part_categ = 'SPPT'                                               	");
//    	query.append("    and b.mro_type = 'R'                                                    	");
    	query.append("    and a.comp_no = ?                                                       	");
    	query.append("    and a.wkor_id = ?                                                       	");

    	
    	Object[] objects = new Object[] {
    			maWoResultMstrDetailDTO.getCompNo(),
    			maWoResultMstrDetailDTO.getWkOrId()
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
		
	}
    
    
    /**
     * WOPART 최신단가(TAPARTS)로 수정 및 사용수량과 창고확인
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     */
    public int updatePrice(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("UPDATE TAWOPARTS x	SET											 								");
    	
    	query.append("	unit_price = (SELECT NVL(unit_price,0)                              							");
    	query.append("				  FROM   TAPTSTOCK                                      							");
    	query.append("				  WHERE  comp_no = x.comp_no                          								");
    	query.append("				  AND    part_id = x.part_id 														");
    	query.append("				  AND    charg = decode(x.charg, '', (SELECT b.charg  								");
    	query.append("                                                    FROM 	 TAWOPARTS_SERIAL A 					");
    	query.append("                                                        INNER JOIN TAPTSERNR b  					");
    	query.append("                                                        	ON A.comp_no = b.comp_no  				");
    	query.append("                                                        	AND A.part_id = b.part_id  				");
    	query.append("                                                        	AND A.in_serial_no = b.sernr  			");
    	query.append("                                                    WHERE  A.comp_no = x.comp_no  				");
    	query.append("                                                    AND 	 A.wopart_id = x.wopart_id  			");
    	query.append("                                                    AND 	 A.part_id = x.part_id) 				");
    	query.append("                                                 , x.charg)                                		");
    	query.append("				  AND    wcode_id = decode(x.wcode_id, '', (SELECT b.wcode_id  						");
    	query.append("                                                        	FROM TAWOPARTS_SERIAL A 				");
    	query.append("                                                        		INNER JOIN TAPTSERNR b  			");
    	query.append("                                                        			ON A.comp_no = b.comp_no  		");
    	query.append("                                                        			AND A.part_id = b.part_id  		");
    	query.append("                                                        			AND A.in_serial_no = b.sernr	");
    	query.append("                                                        	WHERE A.comp_no = x.comp_no  			");
    	query.append("                                                        	AND A.wopart_id = x.wopart_id  			");
    	query.append("                                                        	AND A.part_id = x.part_id) 				");
    	query.append("                                                       , x.wcode_id)  							");
    	query.append("                )														  							");
    	query.append(",	tot_price =  (SELECT NVL(unit_price,0)                              							");
    	query.append("				  FROM   TAPTSTOCK                                      							");
    	query.append("				  WHERE  comp_no = x.comp_no                          								");
    	query.append("				  AND    part_id = x.part_id 														");
    	query.append("				  AND    charg = decode(x.charg, '', (SELECT b.charg  								");
    	query.append("                                                    FROM 	 TAWOPARTS_SERIAL A 					");
    	query.append("                                                        INNER JOIN TAPTSERNR b  					");
    	query.append("                                                        	ON A.comp_no = b.comp_no  				");
    	query.append("                                                        	AND A.part_id = b.part_id  				");
    	query.append("                                                        	AND A.in_serial_no = b.sernr  			");
    	query.append("                                                    WHERE  A.comp_no = x.comp_no  				");
    	query.append("                                                    AND 	 A.wopart_id = x.wopart_id  			");
    	query.append("                                                    AND 	 A.part_id = x.part_id) 				");
    	query.append("                                                 , x.charg)                                		");
    	query.append("				  AND    wcode_id = decode(x.wcode_id, '', (SELECT b.wcode_id  						");
    	query.append("                                                        	FROM TAWOPARTS_SERIAL A 				");
    	query.append("                                                        		INNER JOIN TAPTSERNR b  			");
    	query.append("                                                        			ON A.comp_no = b.comp_no  		");
    	query.append("                                                        			AND A.part_id = b.part_id  		");
    	query.append("                                                        			AND A.in_serial_no = b.sernr	");
    	query.append("                                                        	WHERE A.comp_no = x.comp_no  			");
    	query.append("                                                        	AND A.wopart_id = x.wopart_id  			");
    	query.append("                                                        	AND A.part_id = x.part_id) 				");
    	query.append("                                                       , x.wcode_id)  							");
    	query.append("                )	*NVL (use_qty,0)													  			");
    	query.append(", use_qty = NVL(use_qty, 0)                                        ");
    	query.append(", ptisslist_id = (SELECT ptisslist_id                              ");
    	query.append("                  FROM   TAPTISSLIST                               ");
    	query.append("                  WHERE comp_no = x.comp_no                        ");
    	query.append("                    AND wopart_id = x.wopart_id                    ");
    	query.append("                    AND wkor_id = x.wkor_id)                       ");
    	
/*    	query.append("	unit_price = (SELECT NVL(unit_price,0)							 ");
    	query.append("				  FROM 	 TAPTSTOCK									 ");
    	query.append("				  WHERE  comp_no = x.comp_no						 ");
    	query.append("				  AND 	 part_id = x.part_id 						 ");
    	query.append("				  AND 	 charg = x.charg 							 ");
    	query.append("				  AND 	 wcode_id = x.wcode_id 						 ");
    	query.append("				  AND 	 part_grade = x.part_grade)					 ");
    	query.append(",	tot_price = ((SELECT NVL(unit_price,0)							 ");
    	query.append("				  FROM 	 TAPTSTOCK									 ");
    	query.append("				  WHERE  comp_no = x.comp_no						 ");
    	query.append("				  AND 	 part_id = x.part_id 						 ");
    	query.append("				  AND 	 charg = x.charg 							 ");
    	query.append("				  AND 	 wcode_id = x.wcode_id 						 ");
    	query.append("				  AND 	 part_grade = x.part_grade)*NVL(use_qty,0))	 ");
      	query.append(", wcode_id = NVL(wcode_id,(SELECT wcode_id FROM TADEPT             ");            
        query.append("                           WHERE  comp_no = ?                      ");      
        query.append("                             AND  dept_id = (SELECT b.dept_id 	 ");
        query.append("                                             FROM   TAEMP b 		 ");
        query.append("                                             WHERE  b.emp_id = ?)))");
      	query.append(" , charg=          (SELECT a.charg 								");
        query.append("                   FROM TAPTISSLIST a 							");
        query.append("                   WHERE x.comp_no=a.comp_no						");
        query.append("                   AND x.wkor_id=a.wkor_id						");
        query.append("                   AND a.charg=x.charg)							");
		query.append(", bwart_code	     =			?				                     ");*/
    	
        query.append("WHERE x.comp_no = ?												 ");
    	query.append("  AND x.wkor_id	= ?												 ");

    	Object[] objects = new Object[] {
    			maWoResultMstrDetailDTO.getCompNo(),
//    			maWoResultMstrDetailDTO.getEmpId(),
//    			maWoResultMstrDetailDTO.getCompNo(),
    			maWoResultMstrDetailDTO.getWkOrId()
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
    
    /**
     * 부품수리 아이디 업데이트
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     */
    public int updatePtRepairId(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("UPDATE TAWOPARTS a	 SET						");
    	query.append("	a.ptrepairlist_id		= (						");
    	query.append("		SELECT ptrepairlist_id 						");
    	query.append("		FROM TAPTREPAIRLIST							");
    	query.append("		WHERE wkor_id = a.wkor_id					");
    	query.append("		  AND wopart_id = a.wopart_id				");
    	query.append("		  AND comp_no = a.comp_no)					");
    	query.append("WHERE wkor_id	 		= ?							");
    	query.append("  AND comp_no			= ?							");
    	
    	Object[] objects = new Object[] {
    			maWoResultMstrDetailDTO.getWkOrId(),
    			maWoResultMstrDetailDTO.getCompNo()
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
    
    /**
     * 설비구성자재 수정
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     */
    public int updateEqPart(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	

    	query.append("MERGE INTO TAEQPART a													");
    	query.append("USING ( 	 SELECT														");
    	query.append("           		(SELECT TO_CHAR(WM_CONCAT(b.equip_id))              ");
    	query.append("            		 FROM 	TAWOEQUIP b, TAEQUIPMENT c                  ");
    	query.append("            		 WHERE 	b.comp_no = c.comp_no                       ");
    	query.append("                	 AND 	b.equip_id = c.equip_id                     ");
    	query.append("                	 AND 	b.wkor_id = ?                               ");
    	query.append("            		 GROUP By b.comp_no, b.wkor_id    				 	");
    	query.append("            		 ) 				AS equipId 							");
    	query.append("				 	 ,tot_price		AS totPrice							");
    	query.append("				 	 ,part_id 		AS partId							");
    	query.append("				 	 ,comp_no 		AS compNo							");
    	query.append("			 FROM TAWOPARTS												");
    	query.append("			WHERE comp_no = ?											");
    	query.append("			  AND wkor_id = ?) b										");
    	query.append("ON (  a.comp_no = b.compNo											");
    	query.append("	AND a.equip_id = b.equipId											");
    	query.append("	AND a.part_id = b.partId)											");
    	query.append("WHEN MATCHED THEN														");
    	query.append("	UPDATE SET 															");
    	query.append("		a.issue_time 		= NVL(a.issue_time,0)+1 					");
    	query.append("		,a.issue_last_date 	= TO_CHAR(sysdate,'yyyymmdd')				");
    	query.append("		,a.tot_maint_price 	= NVL(a.tot_maint_price,0)+NVL(b.totPrice, 0)	");
    	query.append("WHEN NOT MATCHED THEN													");
    	query.append("INSERT (a.comp_no, a.eqpart_id, a.equip_id, a.part_id, 				");
    	query.append("		  a.issue_time, a.issue_last_date, a.tot_maint_price)			");
    	query.append("VALUES (b.compNo, SQAEQPART_ID.NEXTVAL, b.equipId, b.partId,			");
    	query.append("		  1, to_char(sysdate,'yyyymmdd'), b.totPrice)					");
    	
    	
    	Object[] objects = new Object[] {
    			maWoResultMstrDetailDTO.getWkOrId(),
    			maWoResultMstrDetailDTO.getCompNo(),
    			maWoResultMstrDetailDTO.getWkOrId()

    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
    /**
     * 이상점검 조치결과 업데이트
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     */
    public int updateBdPoint(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	

    	query.append("UPDATE TAWOPOINT						");
    	query.append("SET pm_point_rep_status = 'GD'		");
    	query.append("	 ,repair_date = (SELECT end_date	");
    	query.append("					FROM TAWORKORDER	");
    	query.append("					WHERE comp_no = ?	");
    	query.append("					AND wkor_id= ?)		");
    	query.append("	 ,repair_by = (SELECT emp_id		");
    	query.append("					FROM TAWORKORDER	");
    	query.append("					WHERE comp_no = ?	");
    	query.append("					AND wkor_id= ?)		");
    	query.append("	 ,repair_desc = (SELECT perform		");
    	query.append("					FROM TAWORKORDER	");
    	query.append("					WHERE comp_no = ?	");
    	query.append("					AND wkor_id= ?)		");
    	query.append("WHERE comp_no = ?						");
    	query.append("AND wopoint_id = (SELECT wopoint_id	");
    	query.append("					FROM TAWORKORDER	");
    	query.append("					WHERE comp_no = ?	");
    	query.append("					AND wkor_id= ?)		");
    	
    	
    	
    	Object[] objects = new Object[] {
    			maWoResultMstrDetailDTO.getCompNo(),
    			maWoResultMstrDetailDTO.getWkOrId(),
    			maWoResultMstrDetailDTO.getCompNo(),
    			maWoResultMstrDetailDTO.getWkOrId(),
    			maWoResultMstrDetailDTO.getCompNo(),
    			maWoResultMstrDetailDTO.getWkOrId(),
    			maWoResultMstrDetailDTO.getCompNo(),
    			maWoResultMstrDetailDTO.getCompNo(),
    			maWoResultMstrDetailDTO.getWkOrId()
    			
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
    public int updateNgBdPoint(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	

    	query.append("UPDATE TAWONGPOINT					");
    	query.append("SET pm_point_rep_status = 'GD'		");
    	query.append("	 ,repair_date = (SELECT end_date	");
    	query.append("					FROM TAWORKORDER	");
    	query.append("					WHERE comp_no = ?	");
    	query.append("					AND wkor_id= ?)		");
    	query.append("	 ,repair_by = (SELECT emp_id		");
    	query.append("					FROM TAWORKORDER	");
    	query.append("					WHERE comp_no = ?	");
    	query.append("					AND wkor_id= ?)		");
    	query.append("	 ,repair_desc = (SELECT perform		");
    	query.append("					FROM TAWORKORDER	");
    	query.append("					WHERE comp_no = ?	");
    	query.append("					AND wkor_id= ?)		");
    	query.append("WHERE comp_no = ?						");
    	query.append("AND wongpoint_id=(SELECT wongpoint_id	");
    	query.append("					FROM TAWORKORDER	");
    	query.append("					WHERE comp_no = ?	");
    	query.append("					AND wkor_id= ?)		");
    	
    	
    	
    	Object[] objects = new Object[] {
    			maWoResultMstrDetailDTO.getCompNo(),
    			maWoResultMstrDetailDTO.getWkOrId(),
    			maWoResultMstrDetailDTO.getCompNo(),
    			maWoResultMstrDetailDTO.getWkOrId(),
    			maWoResultMstrDetailDTO.getCompNo(),
    			maWoResultMstrDetailDTO.getWkOrId(),
    			maWoResultMstrDetailDTO.getCompNo(),
    			maWoResultMstrDetailDTO.getCompNo(),
    			maWoResultMstrDetailDTO.getWkOrId()
    			
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
    /**
     * SP_PT_OUTSTOCK 스케쥴러 실행할 때 쓰이는 id 얻기
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     */
    public String[] getPtIssListIds(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("SELECT x.ptisshist_id																			");
    	query.append("FROM TAPTISSHIST	x																			");
    	query.append("WHERE x.comp_no = '"+maWoResultMstrDetailDTO.getCompNo()+"'									");
    	query.append("  AND x.isslist_id IN (SELECT ptisslist_id													");
    	query.append("			FROM TAPTISSLIST 																	");
    	query.append("			WHERE comp_no =x.comp_no  															");
    	query.append("			  AND wopart_id IN (SELECT a.wopart_id												");
    	query.append("								FROM TAWOPARTS a												");
    	query.append("								WHERE a.comp_no = x.comp_no										");
    	query.append("								AND a.wkor_id = "+maWoResultMstrDetailDTO.getWkOrId()+") 		");
    	query.append("			  AND wkor_id = "+maWoResultMstrDetailDTO.getWkOrId()+"								");
    	query.append("			)																					");
    	return QueryBuffer.toStringSingleArray(getJdbcTemplate().queryForList(query.toString()));
    }
    
    /**
     * SP_PT_OUTSTOCK 스케쥴러 실행
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @param id
     * @return
     */
    public int execSP_PT_OUTSTOCK(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO, String id)
    {
	    QueryBuffer query = new QueryBuffer();
	    query.append("BEGIN                                                          ");
	    query.append("SP_PT_OUTSTOCK(                                                ");
	    query.append("                  '"+maWoResultMstrDetailDTO.getCompNo()+"'    ");
	    query.append("                 ,"+id+"                                       ");
	    query.append("                 );                                            ");
	    query.append("END;                                                           ");
	
	    this.getJdbcTemplate().execute(query.toString());
	    return 0;
    }
    /**
     * 리포트 바디
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findReportWoDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) {

		QueryBuffer query = new QueryBuffer();
		String lang = maWoResultMstrDetailDTO.getUserLang();
		
        query.append("SELECT																	");
        query.append("		x.wo_no woNo														");
        query.append("		,(SELECT description												");
        query.append("			FROM TADEPT														");
        query.append("			WHERE comp_no = x.comp_no										");
        query.append("			  AND dept_id = x.dept_id) deptDesc								");
        query.append("		,(SELECT emp_name													");
        query.append("			FROM TAEMP														");
        query.append("			WHERE comp_no = x.comp_no										");
        query.append("			  AND emp_id = x.emp_id) empdesc								");
        query.append("		,TO_CHAR(TO_DATE(x.start_date,'yyyymmdd'),'yyyy-mm-dd')||' '||		");
        query.append("			TO_CHAR(TO_DATE(x.start_time,'HH24MISS'),'HH24:MI')||' ~ '||	");
        query.append("			TO_CHAR(TO_DATE(x.end_date,'yyyymmdd'),'yyyy-mm-dd')||' '||		");
        query.append("			TO_CHAR(TO_DATE(x.end_time,'HH24MISS'),'HH24:MI') woDate		");
        query.append("		,x.work_time workTime												");
        query.append("		,x.description woDesc												");
        query.append("		,(SELECT LISTAGG(b.description, ', ') WITHIN GROUP (ORDER BY b.description)							");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b									");
        query.append("			WHERE a.comp_no = b.comp_no										");
        query.append("				AND a.equip_id = b.equip_id									");
        query.append("				AND a.wkor_id = x.wkor_id									");
        query.append("				AND a.comp_no = x.comp_no									");
        query.append("			GROUP By a.comp_no, a.wkor_id	) 					AS eqDesc	");
        query.append("		,(SELECT full_desc													");
        query.append("			FROM TAEQLOC													");
        query.append("			WHERE comp_no = x.comp_no										");
        query.append("				AND eqloc_id = x.eqloc_id	) 				AS eqLocDesc	");
        query.append("		,SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','','"+lang+"') woTypeDesc				");
        query.append("		,SFACODE_TO_DESC(x.pm_type,x.wo_type||'_TYPE','SYS','','"+lang+"') pmTypeDesc	");
        query.append("		,(SELECT (SELECT (select b.key_name									");
        query.append("            			from talang b										");
        query.append("            			where  b.lang = '"+lang+"'							");
        query.append("            			and aa.key_type = b.key_type						");
        query.append("            			and aa.key_no = b.key_no)	description				");
        query.append("					FROM TAFAILURE aa										");
        query.append("					WHERE aa.comp_no = x.comp_no							");
        query.append("					  AND aa.failure_id = ca_cd 							");
        query.append("					  AND aa.fail_type='CA')								");
        query.append("			FROM TAWOFAIL													");
        query.append("			WHERE comp_no = x.comp_no										");
        query.append("			  AND wkor_id = x.wkor_id) caCdDesc								");
        query.append("		,(SELECT (SELECT (select b.key_name									");
        query.append("            			from talang b										");
        query.append("            			where  b.lang = '"+lang+"'							");
        query.append("            			and aa.key_type = b.key_type						");
        query.append("            			and aa.key_no = b.key_no)	description				");
        query.append("					FROM TAFAILURE aa										");
        query.append("					WHERE aa.comp_no = x.comp_no							");
        query.append("					  AND aa.failure_id = re_cd								");
        query.append("					  AND aa.fail_type='RE')								");
        query.append("			FROM TAWOFAIL													");
        query.append("			WHERE comp_no = x.comp_no										");
        query.append("			  AND wkor_id = x.wkor_id) reCdDesc								");
        query.append("		,x.perform perform													");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woResultReport' AND key_type='LABEL') woResultReport		");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woDate' AND key_type='LABEL') workDate						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woEquip' AND key_type='LABEL') woEquip						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='costTime' AND key_type='LABEL') costTime					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='checkPoint' AND key_type='LABEL') checkPoint				");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woName' AND key_type='LABEL') woName						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='eqLocName' AND key_type='LABEL') equipLoc					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woType' AND key_type='LABEL') woType						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woRemark' AND key_type='LABEL') woRemark					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woCraft' AND key_type='LABEL') workCraft					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='insertPart' AND key_type='LABEL') insertPart				");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='dept' AND key_type='LABEL') dept							");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='manager' AND key_type='LABEL') manager						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='reason' AND key_type='LABEL') reason						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='pmPoint' AND key_type='LABEL') pmPoint						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='equipNo' AND key_type='LABEL') equipNo						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='equipName' AND key_type='LABEL') equipName					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='empNumber' AND key_type='LABEL') empNumber					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='name' AND key_type='LABEL') empName							");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='startDate' AND key_type='LABEL') startDate					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='endDate' AND key_type='LABEL') endDate						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='costTime' AND key_type='LABEL') costTime2					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='remark' AND key_type='LABEL') remark						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='partNo' AND key_type='LABEL') partNumber					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='partNameSize' AND key_type='LABEL') partNameSize			");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='useQty' AND key_type='LABEL') useQty						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='seqNo' AND key_type='LABEL') seqNo							");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='asmbInspect' AND key_type='LABEL') asmbInspect				");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='checkMethod' AND key_type='LABEL') checkMethod				");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='fitBasis' AND key_type='LABEL') fitBasis					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='checkType' AND key_type='LABEL') checkType					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='pmPointRsltStatus' AND key_type='LABEL') pmPointRsltStatus	");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='checkValUom' AND key_type='LABEL') checkValUom				");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='resultVal' AND key_type='LABEL') resultVal					");
        query.append("FROM TAWORKORDER x														");
        query.append("WHERE x.comp_no = '"+maWoResultMstrDetailDTO.getCompNo()+"'				");
        query.append("  AND x.wkor_id = '"+maWoResultMstrDetailDTO.getWkOrId()+"'				");

		return getJdbcTemplate().queryForList(query.toString());
	}
    
    /**
     * 리포트 작업자
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findReportWoCraftDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) {

		QueryBuffer query = new QueryBuffer();

        query.append("SELECT																		");
        query.append("		(SELECT emp_no															");
        query.append("			FROM TAEMP															");
        query.append("			WHERE comp_no = x.comp_no											");
        query.append("			  AND emp_id = x.emp_id) craftEmpNo									");
        query.append("		,(SELECT emp_name														");
        query.append("			FROM TAEMP															");
        query.append("			WHERE comp_no = x.comp_no											");
        query.append("			  AND emp_id = x.emp_id) craftEmpDesc								");
        query.append("		,TO_CHAR(TO_DATE(x.start_date,'yyyymmdd'),'yyyy-mm-dd')||' '||			");
        query.append("			TO_CHAR(TO_DATE(x.start_time,'HH24MISS'),'HH24:MI') craftStartDate	");
        query.append("		,TO_CHAR(TO_DATE(x.end_date,'yyyymmdd'),'yyyy-mm-dd')||' '||			");
        query.append("			TO_CHAR(TO_DATE(x.end_time,'HH24MISS'),'HH24:MI') craftEndDate		");
        query.append("		,TO_CHAR(x.work_time) craftWorkTime										");
        query.append("		,x.remark craftRemark													");
        query.append("FROM TAWOCRAFT x																");
        query.append("WHERE x.comp_no = '"+maWoResultMstrDetailDTO.getCompNo()+"'					");
        query.append("  AND x.wkor_id = '"+maWoResultMstrDetailDTO.getWkOrId()+"'					");
        query.append("UNION ALL																		");
        query.append("SELECT '','','','','','' FROM DUAL											");

		return getJdbcTemplate().queryForList(query.toString());
	}
    
    /**
     * 리포트 투입부품
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findReportWoPartDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) {

		QueryBuffer query = new QueryBuffer();

        query.append("SELECT														");
        query.append("		y.part_no partNo										");
        query.append("		,y.description||', '||y.pt_size partDesc				");
        query.append("		,TO_CHAR(x.use_qty) partUseQty							");
        query.append("FROM TAWOPARTS x, TAPARTS y									");
        query.append("WHERE x.comp_no = y.comp_no									");
        query.append("  AND x.part_id = y.part_id									");
        query.append("  AND x.comp_no = '"+maWoResultMstrDetailDTO.getCompNo()+"'	");
        query.append("  AND x.wkor_id = '"+maWoResultMstrDetailDTO.getWkOrId()+"'	");
        query.append("UNION ALL														");
        query.append("SELECT '','','' FROM DUAL										");

		return getJdbcTemplate().queryForList(query.toString());
	}
    /**
     * 리포트 검사항목
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findReportWoPointDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) {

		QueryBuffer query = new QueryBuffer();
		String lang = maWoResultMstrDetailDTO.getUserLang();

        query.append("SELECT TO_CHAR(y.step_num) AS POSEQNO,											");
        query.append("		(SELECT description															");
        query.append("		  FROM TAEQASMB																");
        query.append("		  WHERE comp_no = x.comp_no													");
        query.append("		  AND eqasmb_id = y.eqasmb_id)||'/'||										");
        query.append("		y.check_point AS POCHECKPOINT,												");
        query.append("		y.check_method||'/'||y.fit_basis AS POFITBASIS,								");
        query.append("		SFACODE_TO_DESC(y.check_type,'CHECK_TYPE','SYS',x.comp_no,'"+lang+"') AS POCHECKTYPE,		");
        query.append("		y.check_min||'/'||y.check_basis_val||'/'||y.check_max||'('||y.uom||')' AS POUOM,			");
        query.append("		DECODE(z.wo_status,'C',														");
        query.append("		SFACODE_TO_DESC(x.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS',x.comp_no,'"+lang+"'),	");
        query.append("		'')||'' AS POSTATUS,														");
        query.append("		DECODE(z.wo_status,'C', x.result_value ,'')||'' AS POVALUE					");
        query.append("FROM TAWOPOINT x, TAPMPOINT y, TAWORKORDER z										");
        query.append("WHERE x.comp_no = y.comp_no														");
        query.append("AND x.comp_no = z.comp_no															");
        query.append("AND x.wkor_id = z.wkor_id															");
        query.append("	AND x.pm_point_id = y.pm_point_id												");
        query.getAndQuery("x.wkor_id", maWoResultMstrDetailDTO.getWkOrId());
        query.getAndQuery("x.comp_no", maWoResultMstrDetailDTO.getCompNo());
        query.append("UNION ALL																			");
        query.append("SELECT '','','','','','','' FROM DUAL												");

		return getJdbcTemplate().queryForList(query.toString());
	}
    
    /**
     * 리포트 작업설비항목
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findReportWoEqDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) {

		QueryBuffer query = new QueryBuffer();

		query.append("SELECT (SELECT item_no 								");
        query.append("			FROM TAEQUIPMENT 							");
        query.append("			WHERE comp_no = x.comp_no					");
        query.append("			AND   equip_id = x.equip_id )  itemNumber	");
        query.append("		,(SELECT description 							");
        query.append("			FROM TAEQUIPMENT 							");
        query.append("			WHERE comp_no = x.comp_no					");
        query.append("			AND   equip_id = x.equip_id )  itemDesc		");
        query.append("FROM TAWOEQUIP x										");
        query.append("WHERE 1=1												");
        query.getAndQuery("x.wkor_id", maWoResultMstrDetailDTO.getWkOrId());
        query.getAndQuery("x.comp_no", maWoResultMstrDetailDTO.getCompNo());

		return getJdbcTemplate().queryForList(query.toString());
	}
    /**
     * 리포트 필수검사항목
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findReportWoStPointDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) {

		QueryBuffer query = new QueryBuffer();
		String lang = maWoResultMstrDetailDTO.getUserLang();

        query.append("SELECT TO_CHAR(y.step_num) AS STSEQNO,											");
        query.append("		(SELECT description															");
        query.append("		  FROM TAEQASMB																");
        query.append("		  WHERE comp_no = x.comp_no													");
        query.append("		  AND eqasmb_id = y.eqasmb_id)||'/'||										");
        query.append("		y.check_point AS STCHECKPOINT,												");
        query.append("		y.check_method||'/'||y.fit_basis AS STFITBASIS,								");
        query.append("		SFACODE_TO_DESC(y.check_type,'CHECK_TYPE','SYS',x.comp_no,'"+lang+"') AS STCHECKTYPE,	");
        query.append("		y.check_min||'/'||y.check_basis_val||'/'||y.check_max||'('||y.uom||')' AS STUOM,");
        query.append("		DECODE(z.wo_status,'C',														");
        query.append("		SFACODE_TO_DESC(x.st_point_rslt_status,'ST_POINT_RSLT_STATUS','SYS',x.comp_no,'"+lang+"') ,	");
        query.append("		'')||'' AS STSTATUS,														");
        query.append("		DECODE(z.wo_status,'C', x.result_value ,'')||'' AS STVALUE					");
        query.append("FROM TAWOSTPOINT x, TASTWRKPOINT y, TAWORKORDER z									");
        query.append("WHERE x.comp_no = y.comp_no														");
        query.append("AND x.comp_no = z.comp_no															");
        query.append("AND x.wkor_id = z.wkor_id															");
        query.append("	AND x.stwrk_point_id = y.stwrk_point_id											");
        query.getAndQuery("x.wkor_id", maWoResultMstrDetailDTO.getWkOrId());
        query.getAndQuery("x.comp_no", maWoResultMstrDetailDTO.getCompNo());
        query.append("UNION ALL																			");
        query.append("SELECT '','','','','','','' FROM DUAL												");

		return getJdbcTemplate().queryForList(query.toString());
	}
    
    /**
     * 교정 리포트 바디
     * @author ghlee
     * @version $Id:$
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findPmGnlReportWoDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) {

        QueryBuffer query = new QueryBuffer();
        String lang = maWoResultMstrDetailDTO.getUserLang();
        String compNo = maWoResultMstrDetailDTO.getCompNo();
        
        query.append("SELECT                                                                                                                        ");
        query.append("        x.wo_no                                                                                           woNo,                   ");
        query.append("        NVL((SELECT description FROM TAEQUIPMENT WHERE b.p_equip_id=equip_id),'N/A')     equipNameVal,        ");
        query.append("        NVL((SELECT item_no FROM TAEQUIPMENT WHERE b.p_equip_id=equip_id),'N/A')         equipNoVal,              ");
        query.append("        NVL(b.description,'N/A')                                                                                    toolDescVal,          ");
        query.append("        NVL(b.item_no,'N/A')                                                                                        toolNoVal,                ");
        query.append("        NVL(b.maker,'N/A')                                                                                           makerVal,                ");
        query.append("        NVL(b.model_no,'N/A')                                                                                      modelVal,                  ");
        query.append("        NVL((SELECT full_desc                                                                                                                 ");
        query.append("            FROM TAEQLOC                                                                                                                      ");
        query.append("            WHERE comp_no=(SELECT comp_no FROM TAEQUIPMENT WHERE b.p_equip_id=equip_id)                         ");
        query.append("            AND eqloc_id=(SELECT eqloc_id FROM TAEQUIPMENT WHERE b.p_equip_id=equip_id)),'N/A')  locationVal,   ");
        query.append("        NVL((SELECT description                                                                                                       ");
        query.append("            FROM TADEPT                                                                                                           ");
        query.append("            WHERE comp_no = x.comp_no                                                                                     ");
        query.append("            AND dept_id = x.dept_id),'N/A')                                                               manageDeptVal,          ");
        query.append("        NVL((SELECT emp_name                                                                                                          ");
        query.append("            FROM TAEMP                                                                                                            ");
        query.append("            WHERE comp_no = x.comp_no                                                                                         ");
        query.append("            AND emp_id = x.emp_id),'N/A')                                                                managerVal,              ");
        query.append("        NVL(x.wkor_date,'N/A')                                                                                    wkorDateVal,            ");
        query.append("        NVL(x.perform,'N/A')                                                                                        performVal,               ");
        query.append("        NVL((SELECT user_name                                                                                                         ");
        query.append("            FROM TAUSER                                                                                                           ");
        query.append("            WHERE comp_no = x.comp_no                                                                                         ");
        query.append("            AND user_id = x.close_id),'N/A')                                                               closeByVal,                ");
        query.append("        NVL(x.close_date,'N/A')                                                                                    closeDateVal,      ");
        query.append("        NVL(y.calib_env,'N/A')                                                        calEnvVal,                  ");
        query.append("        NVL(SFACODE_TO_DESC(y.calib_corp,'CALIB_CORP','USR','"+compNo+"','"+lang+"'),'N/A')    calCorpVal,             ");
        query.append("        NVL(SFACODE_TO_DESC(y.calib_type,'CALIB_TYPE','SYS','','"+lang+"'),'N/A')    calTypeVal,            ");
        query.append("        NVL(SFACODE_TO_DESC(y.calib_result_status,'CALIB_RSLT_STATUS','SYS','','"+lang+"'),'N/A')    calRsltStatVal,            ");
        query.append("        NVL(y.calib_sopdoc_no,'N/A')                                                calibSopdocNoVal,                  ");
        query.append("        NVL(TO_CHAR((SELECT min_unit_value FROM TAEQTOOL WHERE b.equip_id=equip_id)),'N/A')                                                                minUnitValue,      ");
        query.append("        NVL((SELECT NVL2(min_value||max_value,min_value||' ~ '||max_value,'') FROM TAEQTOOL WHERE b.equip_id=equip_id),'N/A')    calibRange,     ");
        query.append("        NVL((SELECT use_range FROM TAEQTOOL WHERE b.equip_id=equip_id),'N/A')                                                                      useRange,      ");
        query.append("        NVL((SELECT cycle||SFACODE_TO_DESC(period_type,'PERIOD_TYPE','SYS','','"+lang+"') FROM TAPMLST where x.pm_id=pm_id),'N/A') calibCycleVal,       ");
        query.append("        NVL((SELECT next_plan_date FROM TAPMEQUIP where x.pm_id=pm_id),'N/A')                                                                             nextPlanCalDateVal ");

        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='calibRst' AND key_type='LABEL') calibRst                       ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='manager' AND key_type='LABEL') manager                     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='name' AND key_type='LABEL') name                              ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='date' AND key_type='LABEL') dateLabel                         ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='manageDept' AND key_type='LABEL') manageDept           ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='location' AND key_type='LABEL') location                       ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='equipName' AND key_type='LABEL') equipName               ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='equipNo' AND key_type='LABEL') equipNo                       ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='toolName' AND key_type='LABEL') toolName                   ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='toolNo' AND key_type='LABEL') toolNo                           ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='maker' AND key_type='LABEL') maker                            ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='model' AND key_type='LABEL') MODEL                           ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='measureRange' AND key_type='LABEL') measureRange     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='minUnitVal' AND key_type='LABEL') minUnitVal                ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='calibType' AND key_type='LABEL') calibType                  ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='calibCycle' AND key_type='LABEL') calibCycle                 ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='planCalDate' AND key_type='LABEL') planCalDate            ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='nextPlanCalDate' AND key_type='LABEL') nextPlanCalDate");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='exeMethod' AND key_type='LABEL') exeMethod              ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='calibSopdocNo' AND key_type='LABEL') calibSopdocNo     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='calResStat' AND key_type='LABEL') calResStat     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='remark' AND key_type='LABEL') remark     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='calibEq' AND key_type='LABEL') calibEq     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='calibEqNo' AND key_type='LABEL') calibEqNo     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='serialNo' AND key_type='LABEL') serialNo     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='calibRstNo' AND key_type='LABEL') calibRstNo     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='nextPlanDate' AND key_type='LABEL') nextPlanDate     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='usedCalibEq' AND key_type='LABEL') usedCalibEq     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='calibPointType' AND key_type='LABEL') calibPointType     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='calibPoint' AND key_type='LABEL') calibPoint     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='allowValue' AND key_type='LABEL') allowValue     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='asFound' AND key_type='LABEL') asFound     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='asLeft' AND key_type='LABEL') asLeft     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='asfStdValue' AND key_type='LABEL') asfStdValue     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='asfCalValue' AND key_type='LABEL') asfCalValue     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='asfDiffValue' AND key_type='LABEL') asfDiffValue     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='uom' AND key_type='LABEL') uom                         ");
        
        query.append("FROM TAWORKORDER x, TAWOCALIB y, TAWOEQUIP a, TAEQUIPMENT b                                                                        ");
        query.append("WHERE 1=1         ");
        query.append("AND x.comp_no = y.comp_no     ");
        query.append("AND x.wkor_id = y.wkor_id     ");
        query.append("AND a.comp_no = b.comp_no                                                     ");
        query.append("AND a.equip_id = b.equip_id                                                   ");
        query.append("AND a.wkor_id = x.wkor_id                                                 ");
        query.append("AND a.comp_no = x.comp_no             ");
        query.append("AND x.comp_no = '"+maWoResultMstrDetailDTO.getCompNo()+"'               ");
        query.append("AND x.wkor_id = '"+maWoResultMstrDetailDTO.getWkOrId()+"'               ");

        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * 교정 리포트 바디(압력계)
     * @author ghlee
     * @version $Id:$
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findPmPrsReportWoDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) {

        QueryBuffer query = new QueryBuffer();
        String lang = maWoResultMstrDetailDTO.getUserLang();
        String compNo = maWoResultMstrDetailDTO.getCompNo();
        
        query.append("SELECT                                                                                                                        ");
        query.append("        x.wo_no                                                                                           woNo,                   ");
        query.append("        NVL((SELECT description FROM TAEQUIPMENT WHERE b.p_equip_id=equip_id),'N/A')     equipNameVal,        ");
        query.append("        NVL((SELECT item_no FROM TAEQUIPMENT WHERE b.p_equip_id=equip_id),'N/A')         equipNoVal,              ");
        query.append("        NVL(b.description,'N/A')                                                                                    toolDescVal,          ");
        query.append("        NVL(b.item_no,'N/A')                                                                                        toolNoVal,                ");
        query.append("        NVL(b.maker,'N/A')                                                                                           makerVal,                ");
        query.append("        NVL(b.model_no,'N/A')                                                                                      modelVal,                  ");
        query.append("        NVL((SELECT full_desc                                                                                                                 ");
        query.append("            FROM TAEQLOC                                                                                                                      ");
        query.append("            WHERE comp_no=(SELECT comp_no FROM TAEQUIPMENT WHERE b.p_equip_id=equip_id)                         ");
        query.append("            AND eqloc_id=(SELECT eqloc_id FROM TAEQUIPMENT WHERE b.p_equip_id=equip_id)),'N/A')  locationVal,   ");
        query.append("        NVL((SELECT description                                                                                                       ");
        query.append("            FROM TADEPT                                                                                                           ");
        query.append("            WHERE comp_no = x.comp_no                                                                                     ");
        query.append("            AND dept_id = x.dept_id),'N/A')                                                               manageDeptVal,          ");
        query.append("        NVL((SELECT emp_name                                                                                                          ");
        query.append("            FROM TAEMP                                                                                                            ");
        query.append("            WHERE comp_no = x.comp_no                                                                                         ");
        query.append("            AND emp_id = x.emp_id),'N/A')                                                                managerVal,              ");
        query.append("        NVL(x.wkor_date,'N/A')                                                                                    wkorDateVal,            ");
        query.append("        NVL(x.perform,'N/A')                                                                                        performVal,               ");
        query.append("        NVL((SELECT user_name                                                                                                         ");
        query.append("            FROM TAUSER                                                                                                           ");
        query.append("            WHERE comp_no = x.comp_no                                                                                         ");
        query.append("            AND user_id = x.close_id),'N/A')                                                               closeByVal,                ");
        query.append("        NVL(x.close_date,'N/A')                                                                                    closeDateVal,      ");
        query.append("        NVL(y.calib_env,'N/A')                                                        calEnvVal,                  ");
        query.append("        NVL(SFACODE_TO_DESC(y.calib_corp,'CALIB_CORP','USR','"+compNo+"','"+lang+"'),'N/A')    calCorpVal,             ");
        query.append("        NVL(SFACODE_TO_DESC(y.calib_type,'CALIB_TYPE','SYS','','"+lang+"'),'N/A')    calTypeVal,            ");
        query.append("        NVL(SFACODE_TO_DESC(y.calib_result_status,'CALIB_RSLT_STATUS','SYS','','"+lang+"'),'N/A')    calRsltStatVal,            ");
        query.append("        NVL(y.calib_sopdoc_no,'N/A')                                                calibSopdocNoVal,                  ");
        query.append("        NVL(TO_CHAR((SELECT min_unit_value FROM TAEQTOOL WHERE b.equip_id=equip_id)),'N/A')                                                                minUnitValue,      ");
        query.append("        NVL((SELECT NVL2(min_value||max_value,min_value||' ~ '||max_value,'') FROM TAEQTOOL WHERE b.equip_id=equip_id),'N/A')    calibRange,     ");
        query.append("        NVL((SELECT use_range FROM TAEQTOOL WHERE b.equip_id=equip_id),'N/A')                                                                      useRange,      ");
        query.append("        NVL((SELECT cycle||SFACODE_TO_DESC(period_type,'PERIOD_TYPE','SYS','','"+lang+"') FROM TAPMLST where x.pm_id=pm_id),'N/A') calibCycleVal,       ");
        query.append("        NVL((SELECT next_plan_date FROM TAPMEQUIP where x.pm_id=pm_id),'N/A')                                                                             nextPlanCalDateVal ");

        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='calibRstForPrs' AND key_type='LABEL') calibRst                       ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='manager' AND key_type='LABEL') manager                     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='name' AND key_type='LABEL') name                              ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='date' AND key_type='LABEL') dateLabel                         ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='manageDept' AND key_type='LABEL') manageDept           ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='location' AND key_type='LABEL') location                       ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='equipName' AND key_type='LABEL') equipName               ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='equipNo' AND key_type='LABEL') equipNo                       ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='toolName' AND key_type='LABEL') toolName                   ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='toolNo' AND key_type='LABEL') toolNo                           ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='maker' AND key_type='LABEL') maker                            ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='model' AND key_type='LABEL') MODEL                           ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='measureRange' AND key_type='LABEL') measureRange     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='minUnitVal' AND key_type='LABEL') minUnitVal                ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='calibType' AND key_type='LABEL') calibType                  ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='calibCycle' AND key_type='LABEL') calibCycle                 ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='planCalDate' AND key_type='LABEL') planCalDate            ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='nextPlanCalDate' AND key_type='LABEL') nextPlanCalDate");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='exeMethod' AND key_type='LABEL') exeMethod              ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='calibSopdocNo' AND key_type='LABEL') calibSopdocNo     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='calResStat' AND key_type='LABEL') calResStat     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='remark' AND key_type='LABEL') remark     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='calibEq' AND key_type='LABEL') calibEq     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='calibEqNo' AND key_type='LABEL') calibEqNo     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='serialNo' AND key_type='LABEL') serialNo     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='calibRstNo' AND key_type='LABEL') calibRstNo     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='nextPlanDate' AND key_type='LABEL') nextPlanDate     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='usedCalibEq' AND key_type='LABEL') usedCalibEq     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='calibPointType' AND key_type='LABEL') calibPointType     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='calibPoint' AND key_type='LABEL') calibPoint     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='allowValue' AND key_type='LABEL') allowValue     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='asFound' AND key_type='LABEL') asFound     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='asLeft' AND key_type='LABEL') asLeft     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='asfStdValue' AND key_type='LABEL') asfStdValue     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='asfCalValue' AND key_type='LABEL') asfCalValue     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='asfDiffValue' AND key_type='LABEL') asfDiffValue     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='uom' AND key_type='LABEL') uom                         ");
        
        query.append("FROM TAWORKORDER x, TAWOCALIB y, TAWOEQUIP a, TAEQUIPMENT b                                                                        ");
        query.append("WHERE 1=1         ");
        query.append("AND x.comp_no = y.comp_no     ");
        query.append("AND x.wkor_id = y.wkor_id     ");
        query.append("AND a.comp_no = b.comp_no                                                     ");
        query.append("AND a.equip_id = b.equip_id                                                   ");
        query.append("AND a.wkor_id = x.wkor_id                                                 ");
        query.append("AND a.comp_no = x.comp_no             ");
        query.append("AND x.comp_no = '"+maWoResultMstrDetailDTO.getCompNo()+"'               ");
        query.append("AND x.wkor_id = '"+maWoResultMstrDetailDTO.getWkOrId()+"'               ");

        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * 교정 리포트 바디(저울)
     * @author ghlee
     * @version $Id:$
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findPmSclReportWoDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) {

        QueryBuffer query = new QueryBuffer();
        String lang = maWoResultMstrDetailDTO.getUserLang();
        String compNo = maWoResultMstrDetailDTO.getCompNo();
        
        query.append("SELECT                                                                                                                        ");
        query.append("        x.wo_no                                                                                           woNo,                   ");
        query.append("        NVL((SELECT description FROM TAEQUIPMENT WHERE b.p_equip_id=equip_id),'N/A')     equipNameVal,        ");
        query.append("        NVL((SELECT item_no FROM TAEQUIPMENT WHERE b.p_equip_id=equip_id),'N/A')         equipNoVal,              ");
        query.append("        NVL(b.description,'N/A')                                                                                    toolDescVal,          ");
        query.append("        NVL(b.item_no,'N/A')                                                                                        toolNoVal,                ");
        query.append("        NVL(b.maker,'N/A')                                                                                           makerVal,                ");
        query.append("        NVL(b.model_no,'N/A')                                                                                      modelVal,                  ");
        query.append("        NVL(b.serial_no,'N/A')                                                                                      serialNoVal,                  ");
        query.append("        NVL((SELECT full_desc                                                                                                                 ");
        query.append("            FROM TAEQLOC                                                                                                                      ");
        query.append("            WHERE comp_no=b.comp_no                                                                                                      ");
        query.append("            AND eqloc_id=b.eqloc_id),'N/A')                                                                     locationVal,   ");
        query.append("        NVL((SELECT emp_name                                                                                                          ");
        query.append("            FROM TAEMP                                                                                                            ");
        query.append("            WHERE comp_no = x.comp_no                                                                                         ");
        query.append("            AND emp_id = x.emp_id),'N/A')                                                                managerVal,              ");
        query.append("        NVL(x.wkor_date,'N/A')                                                                                    wkorDateVal,            ");
        query.append("        NVL(x.perform,'N/A')                                                                                        performVal,               ");
        query.append("        NVL((SELECT user_name                                                                                                         ");
        query.append("            FROM TAUSER                                                                                                           ");
        query.append("            WHERE comp_no = x.comp_no                                                                                         ");
        query.append("            AND user_id = x.close_id),'N/A')                                                               closeByVal,                ");
        query.append("        NVL(x.close_date,'N/A')                                                                                    closeDateVal,      ");
        query.append("        NVL(y.calib_env,'N/A')                                                        calEnvVal,                  ");
        query.append("        NVL(SFACODE_TO_DESC(y.calib_corp,'CALIB_CORP','USR','"+compNo+"','"+lang+"'),'N/A')    calCorpVal,             ");
        query.append("        NVL(SFACODE_TO_DESC(y.calib_type,'CALIB_TYPE','SYS','','"+lang+"'),'N/A')    calTypeVal,            ");
        query.append("        NVL(SFACODE_TO_DESC(y.calib_result_status,'CALIB_RSLT_STATUS','SYS','','"+lang+"'),'N/A')    calRsltStatVal,            ");
        query.append("        NVL(TO_CHAR((SELECT min_unit_value FROM TAEQTOOL WHERE b.equip_id=equip_id)),'N/A')                                        minUnitValue,      ");
        query.append("        NVL((SELECT tolerance FROM TAEQTOOL WHERE b.equip_id=equip_id),'N/A')                                                 tolerance,      ");
        query.append("        NVL((SELECT NVL2(min_value||max_value,min_value||' ~ '||max_value,'') FROM TAEQTOOL WHERE b.equip_id=equip_id),'N/A')    calibRange,     ");
        query.append("        NVL((SELECT use_range FROM TAEQTOOL WHERE b.equip_id=equip_id),'N/A')                                                                      useRange,      ");
        query.append("        NVL((SELECT next_plan_date FROM TAPMEQUIP where x.pm_id=pm_id),'N/A')                                                                      nextPlanCalDateVal ");

        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='ScaleCalibRst' AND key_type='LABEL') ScaleCalibRst                       ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='manager' AND key_type='LABEL') manager                     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='name' AND key_type='LABEL') name                              ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='date' AND key_type='LABEL') dateLabel                         ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='location' AND key_type='LABEL') location                       ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='equipName' AND key_type='LABEL') equipName               ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='equipNo' AND key_type='LABEL') equipNo                       ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='toolName' AND key_type='LABEL') toolName                   ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='toolNo' AND key_type='LABEL') toolNo                           ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='maker' AND key_type='LABEL') maker                            ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='model' AND key_type='LABEL') MODEL                           ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='serialNo' AND key_type='LABEL') serialNo                       ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='measureRange' AND key_type='LABEL') measureRange     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='minUnitVal' AND key_type='LABEL') minUnitVal                ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='allowValue' AND key_type='LABEL') allowValue                ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='calibType' AND key_type='LABEL') calibType                  ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='planCalDate' AND key_type='LABEL') planCalDate            ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='nextPlanCalDate' AND key_type='LABEL') nextPlanCalDate");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='exeMethod' AND key_type='LABEL') exeMethod              ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='calResStat' AND key_type='LABEL') calResStat     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='remark' AND key_type='LABEL') remark     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='usedCalibEq' AND key_type='LABEL') usedCalibEq     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='use' AND key_type='LABEL') use     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='calibEq' AND key_type='LABEL') calibEq     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='calibEqNo' AND key_type='LABEL') calibEqNo     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='calibRstNo' AND key_type='LABEL') calibRstNo     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='nextPlanDate' AND key_type='LABEL') nextPlanDate     ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='uom' AND key_type='LABEL') uom                         ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='calType' AND key_type='LABEL') calType                         ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='value' AND key_type='LABEL') value                         ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='linearity' AND key_type='LABEL') linearity                         ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='increase' AND key_type='LABEL') increase                         ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='down' AND key_type='LABEL') down                         ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='eccentricityError' AND key_type='LABEL') eccentricityError                         ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='center' AND key_type='LABEL') center                         ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='before' AND key_type='LABEL') before                         ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='after' AND key_type='LABEL') after                         ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='left' AND key_type='LABEL') left                         ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='right' AND key_type='LABEL') right                         ");
        query.append("        ,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='precision' AND key_type='LABEL') precision                         ");
        
        query.append("FROM TAWORKORDER x, TAWOCALIB y, TAWOEQUIP a, TAEQUIPMENT b                                                                        ");
        query.append("WHERE 1=1         ");
        query.append("AND x.comp_no = y.comp_no     ");
        query.append("AND x.wkor_id = y.wkor_id     ");
        query.append("AND a.comp_no = b.comp_no                                                     ");
        query.append("AND a.equip_id = b.equip_id                                                   ");
        query.append("AND a.wkor_id = x.wkor_id                                                 ");
        query.append("AND a.comp_no = x.comp_no             ");
        query.append("AND x.comp_no = '"+maWoResultMstrDetailDTO.getCompNo()+"'               ");
        query.append("AND x.wkor_id = '"+maWoResultMstrDetailDTO.getWkOrId()+"'               ");

        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * 교정 리포트 표준기
     * @author ghlee
     * @version $Id:$
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findReportWoCalibStdEqDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT        ");
        query.append("       NVL(y.description,'N/A')             calibEqVal                           ");
        query.append("       ,NVL(y.item_no,'N/A')                calibEqNoVal                    ");
        query.append("       ,NVL(x.serial_no,'N/A')               serialNoVal                ");
        query.append("       ,NVL(x.wo_no,'N/A')                  calibRstNoVal                     ");
        query.append("       ,NVL(x.next_plan_date,'N/A')      nextPlanDateVal     ");
        query.append("FROM   TAWOCALIBSTDEQ x INNER JOIN TAEQUIPMENT y          ");
        query.append("  ON   x.equip_id = y.equip_id                            ");
        query.append("WHERE  1=1                            ");
        query.getAndQuery("x.wkor_id", maWoResultMstrDetailDTO.getWkOrId());
        query.getAndQuery("x.comp_no", maWoResultMstrDetailDTO.getCompNo());

        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * 교정 리포트 측정데이터
     * @author ghlee
     * @version $Id:$
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findReportWoCalibGnlValueDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT                                ");
        query.append("       SFACODE_TO_DESC(calib_point_type,'CALIB_POINT_TYPE','SYS','','ko') clibPointTypeVal               ");
        query.append("       ,NVL(calib_point,'N/A') calibPointVal                     ");
        query.append("       ,NVL(allow_value,'N/A') allowValueVal                     ");
        query.append("       ,NVL(asf_std_value,'N/A') asfStdValueVal                      ");
        query.append("       ,NVL(asf_cal_value,'N/A') asfCalValueVal                      ");
        query.append("       ,NVL(asf_diff_value,'N/A') asfDiffValueVal                    ");
        query.append("       ,NVL(asl_std_value,'N/A') aslStdValueVal                      ");
        query.append("       ,NVL(asl_cal_value,'N/A') aslCalValueVal                      ");
        query.append("       ,NVL(asl_diff_value,'N/A') aslDiffValueVal        ");
        query.append("FROM   TAWOCALIBGNLVALUE                              ");
        query.append("WHERE  1=1                                            ");
        query.getAndQuery("wkor_id", maWoResultMstrDetailDTO.getWkOrId());
        query.getAndQuery("comp_no", maWoResultMstrDetailDTO.getCompNo());
        query.append("ORDER BY ord_no       ");

        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * 교정 리포트(저울) 측정데이터
     * @author ghlee
     * @version $Id:$
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findReportWoCalibSclValueDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT                                                                          ");
        query.append("        NVL(li0_value,'N/A')             AS liValue0                       ");
        query.append("        ,NVL(li25_value,'N/A')         AS liValue25                       ");
        query.append("        ,NVL(li50_value,'N/A')         AS liValue50                       ");
        query.append("        ,NVL(li75_value,'N/A')         AS liValue75                       ");
        query.append("        ,NVL(li100_value,'N/A')         AS liValue100                    ");
        query.append("        ,NVL(ld75_value,'N/A')         AS ldValue75                     ");
        query.append("        ,NVL(ld50_value,'N/A')         AS ldValue50                     ");
        query.append("        ,NVL(ld25_value,'N/A')         AS ldValue25                     ");
        query.append("        ,NVL(ld0_value,'N/A')             AS ldValue0                    ");
        query.append("        ,NVL(ecntr_value,'N/A')         AS ecntrValue                  ");
        query.append("        ,NVL(ebef_value,'N/A')         AS ebefValue                    ");
        query.append("        ,NVL(eaft_value,'N/A')         AS eaftValue                     ");
        query.append("        ,NVL(elft_value,'N/A')         AS elftValue                       ");
        query.append("        ,NVL(erig_value,'N/A')         AS erigValue                       ");
        query.append("        ,NVL(degree1,'N/A')             AS degree1                       ");
        query.append("        ,NVL(degree2,'N/A')             AS degree2                       ");
        query.append("        ,NVL(degree3,'N/A')             AS degree3                       ");
        query.append("FROM   TAWOCALIBSCLVALUE                                              ");
        query.append("WHERE  1=1                                                                     ");
        query.getAndQuery("wkor_id", maWoResultMstrDetailDTO.getWkOrId());
        query.getAndQuery("comp_no", maWoResultMstrDetailDTO.getCompNo());

        return getJdbcTemplate().queryForList(query.toString());
    }
    
    public String checkPoint(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO,User user) {

		QueryBuffer query = new QueryBuffer();
		query.append("SELECT NVL(val,0) FROM (select to_char(sum(decode(decode(y.check_type,'SEN',x.pm_point_rslt_status,'VAL',x.result_value),null,1,0))) val");
		query.append("from tawopoint x, tapmpoint y					");
		query.append("where x.comp_no = y.comp_no					");
		query.append("and x.pm_point_id = y.pm_point_id				");
		query.getStringEqualQuery("x.comp_no", user.getCompNo());
		query.getStringEqualQuery("x. wkor_id", maWoResultMstrDetailDTO.getWkOrId());
		query.getAndQuery("y.is_active", "Y");
		query.append(")												");
		
		return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
    
    /**
	 * Find WcodeID
	 * @param maWoResultMstrCommonDTO
	 * @return
	 */
	public String findWcodeId(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO) 
	{
		QueryBuffer query = new QueryBuffer();
		maWoResultMstrCommonDTO.getWkOrId();
        
        query.append("SELECT x.lvl     id,									");
        query.append("       x.lvl     code,								");
        query.append("       x.lvl     description							");
        query.append("FROM   (SELECT '1' lvl from DUAL						");
        query.append("			union all SELECT '2' lvl from DUAL 			");
        query.append("			union all SELECT '3' lvl from DUAL 			");
        query.append("			union all SELECT '4' lvl from DUAL ) x		");
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        
        return QueryBuffer.listToString(resultList);
	}
	
	public String findPmId(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) 
	{
		QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT pm_id													");
        query.append("FROM   TAWORKORDER											");
        query.append("WHERE  wkor_id = '"+maWoResultMstrDetailDTO.getWkOrId()+"'	");
        
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
	}
	
	public int updateLastSchDate(String pmId, String actDate) 
	{
		QueryBuffer query = new QueryBuffer();
        
        query.append("UPDATE TAPMLST SET				");
        query.append("	last_sch_date = '"+actDate+"'	");
        query.append("WHERE  pm_id = '"+pmId+"'			");
        
        return getJdbcTemplate().update(query.toString());
	}
	@Override
	public void updateInEquip(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) 
	{
		QueryBuffer query = new QueryBuffer();

		query.append("UPDATE TAEQUIPMENT 						");
		query.append("   SET eq_status = 'R' 					"); //운영설비
		query.append(" WHERE equip_id IN (						");
		query.append("                    SELECT y.in_equip_id	");
		query.append("                    FROM   TAWOPARTS x INNER JOIN TAWOPARTS_SERIAL y ON x.wopart_id = y.wopart_id and x.part_id = y.part_id	");
		query.append("                    WHERE x.wkor_id =?)	");
//		query.append("   AND eq_status = 'S'					");
    	
    	Object[] objects = new Object[] {
    			maWoResultMstrDetailDTO.getWkOrId()
    	};
    	
    	getJdbcTemplate().update(query.toString(), objects);
	}
	@Override
	public void updateOutEquip(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) 
	{
		QueryBuffer query = new QueryBuffer();

		query.append("UPDATE TAEQUIPMENT 						");
		query.append("   SET eq_status = 'P' 					");  //수리대기설
		query.append("       ,p_equip_id = '' 					");
		query.append(" WHERE equip_id IN (						");
		query.append("                    SELECT y.out_equip_id	");
		query.append("                    FROM   TAWOPARTS x INNER JOIN TAWOPARTS_SERIAL y ON x.wopart_id = y.wopart_id and x.part_id = y.part_id	");
		query.append("                    WHERE x.wkor_id =?)	");
//		query.append("   AND eq_status = 'R'					");
    	
    	Object[] objects = new Object[] {
    			maWoResultMstrDetailDTO.getWkOrId()
    	};
    	
    	getJdbcTemplate().update(query.toString(), objects);
	}
	
	@Override
	public List findWopartList(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) 
	{
		QueryBuffer query = new QueryBuffer();

		query.append(" SELECT 										");
		query.append("        x.wopart_id wopartId					");
		query.append("        ,y.is_serial_part isSerialPart		");
		query.append("        ,x.wkor_id wkorId						");
		query.append("        ,wcode_id wcodeId						");
		query.append("        ,x.part_id partId						");
		query.append("        ,use_qty useQty						");
		query.append("        ,charg								");
		query.append("        ,bwart_code bwartCode					");
		query.append(" FROM   TAWOPARTS x INNER JOIN TAPARTS y 		");
		query.append("        ON x.part_id = y.part_id				");
		query.append(" WHERE  x.wkor_id = ?							");

        
        Object[] objects = new Object[] {
    			maWoResultMstrDetailDTO.getWkOrId()
    	};
        
        return getJdbcTemplate().queryForList(query.toString(), objects);
	}

	public void insertPtissSerialList(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO, String wopartId,String ptisslistId) 
	{
		QueryBuffer query = new QueryBuffer();
    	
		query.append("INSERT INTO TAPTISSLIST_SERIAL                                                    		");
		query.append("(comp_no,       ptisslist_serial_id,        ptisslist_id,                          		");
		query.append(" part_id,       serial_no,                  equip_id)                                		");
		query.append("SELECT                                                                             		");
		query.append("      x.comp_no,     SQAPTISSLIST_SERIAL_ID.NEXTVAL,      ?,                        		");
		query.append("      x.part_id,     x.in_serial_no,                        x.in_equip_id            		");
		query.append("FROM TAWOPARTS_SERIAL x                                                           		");
		query.append("WHERE x.wopart_id     = ?     		");
		query.append("    AND x.recptstock_id IS NULL                                                    		");


    	Object[] objects = new Object[] {
    			ptisslistId,
    			wopartId
    	};
    	
    	getJdbcTemplate().update(query.toString(), objects);

	}
	@Override
	public int findSerialCount(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) {
		// TODO Auto-generated method stub
		QueryBuffer query = new QueryBuffer();
    	
		query.append("SELECT CASE status 									");
		query.append("       WHEN 'NO' THEN COUNT(1)						");
		query.append("       ELSE 0											");
		query.append("       END noCnt										");
		query.append("FROM (            									");
		query.append("		SELECT 											");
		query.append("        	   x.wopart_id								");
		query.append("             ,x.wkor_id								");
		query.append("             ,COUNT(y.part_id) serialCnt				");
		query.append("             ,x.use_qty								");
		query.append("             ,CASE COUNT(y.part_id)					");
		query.append("              WHEN x.use_qty THEN 'OK' 				");
		query.append("              ELSE 'NO'								");
		query.append("              END status								");
		query.append("      FROM TAWOPARTS x LEFT OUTER JOIN TAWOPARTS_SERIAL y ON x.wopart_id = y.wopart_id	");
		query.append("      WHERE x.wkor_id = ?        						");
		query.append("      GROUP BY x.wkor_id, x.wopart_id, x.use_qty		");
		query.append("     )												");
		query.append("GROUP BY wkor_id, status								");


    	Object[] objects = new Object[] {
    			maWoResultMstrDetailDTO.getWkOrId()
    	};
    	
    	return getJdbcTemplate().queryForInt(query.toString(), objects);
	}
	
	
	
	public int recCount(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO,String wopartId) {
		// TODO Auto-generated method stub
		QueryBuffer query = new QueryBuffer();
    	
		query.append("SELECT CASE status											");
		query.append("            WHEN 'NO' THEN 1  							");
		query.append("            ELSE 0										");
		query.append("            END checkCnt									");
		query.append("FROM (													");
		query.append("        SELECT 											");
		query.append("            CASE    x.use_qty								");
		query.append("            WHEN   (SELECT COUNT(*) 						");
		query.append("                        FROM TARECWOPARTS x				");
		query.append("                        WHERE 1=1							");
		query.getAndQuery("x.wopart_id", wopartId);
		query.getAndQuery("x.comp_no", maWoResultMstrDetailDTO.getCompNo());
		query.append("                        )     							");
		query.append("                        THEN 'OK'							");
		query.append("                        ELSE 'NO'							");
		query.append("                        END status   						");
		query.append("        FROM   TAWOPARTS x  INNER JOIN TAPARTS Y ON x.comp_no = y.comp_no AND x.part_id = y.part_id    		");
		query.append("WHERE     1=1												");
		query.getAndQuery("x.wopart_id", wopartId);
		query.getAndQuery("x.comp_no", maWoResultMstrDetailDTO.getCompNo());
		query.append(")            												");



    	Object[] objects = new Object[] {
    			
    	};
    	
    	return getJdbcTemplate().queryForInt(query.toString(), objects);
	}
	
	@Override
	public int checkIsSerialPart(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) 
	{
		QueryBuffer query = new QueryBuffer();
    	
		query.append("SELECT 															");
		query.append("       COUNT(1)													");
		query.append("FROM   TAWOPARTS x INNER JOIN TAPARTS y ON x.part_id = y.part_id	");
		query.append("WHERE  y.is_serial_part = 'Y'										");
		query.append("  AND x.wkor_id = ?												");

    	Object[] objects = new Object[] {
    			maWoResultMstrDetailDTO.getWkOrId()
    	};
    	
    	return getJdbcTemplate().queryForInt(query.toString(), objects);
	}
	
	/**
	 * Serial Equipment의 P_EQUIP_ID 세팅
	 */
	public void updatePequip(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) 
	{
		QueryBuffer query = new QueryBuffer();

		query.append("UPDATE TAEQUIPMENT 						");
		query.append("   SET p_equip_id =  ? 					");  
		query.append("       ,eq_status =  'R' 					");  
		query.append(" WHERE equip_id IN (						");
		query.append("                    SELECT y.in_equip_id	");
		query.append("                    FROM   TAWOPARTS x INNER JOIN TAWOPARTS_SERIAL y ON x.wopart_id = y.wopart_id and x.part_id = y.part_id	");
		query.append("                    WHERE x.wkor_id =?)	");
//		query.append("   AND eq_status = 'R'					");
    	
    	Object[] objects = new Object[] {
    			maWoResultMstrDetailDTO.getEquipId(),
    			maWoResultMstrDetailDTO.getWkOrId()
    	};
    	
    	getJdbcTemplate().update(query.toString(), objects);
	}
	@Override
	public void insertEqhistory(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) 
	{
		QueryBuffer query = new QueryBuffer();

		query.append("INSERT INTO TAEQHISTORY												");
		query.append("(																		");
		query.append("    comp_no     		,eqhistory_id       ,item_no					");
		query.append("    ,serial_no       	,wkor_id        	,description				");
		query.append("    ,eq_status      	,wo_type        	,wkor_date					");
		query.append("    ,tot_amt        	,start_date     	,start_time					");
		query.append("    ,end_date       	,end_time       	,work_time					");
		query.append("    ,dept_id        	,wkctr_id       	,emp_id						");
		query.append("    ,perform															");
		query.append(")																		");
		query.append("SELECT																");
		query.append("        x.comp_no       ,SQAEQHISTORY_ID.NEXTVAL      ,y.item_no		");
		query.append("        ,y.serial_no    ,x.wkor_id        			,x.description	");
		query.append("        ,y.eq_status    ,wo_type        				,wkor_date		");
		query.append("        ,tot_amt        ,start_date     				,start_time		");
		query.append("        ,end_date       ,end_time       				,x.work_time	");
		query.append("        ,x.dept_id      ,wkctr_id       				,emp_id			");
		query.append("        ,perform														");
		query.append("FROM TAWORKORDER x INNER JOIN TAWOEQUIP z ON x.wkor_id = z.wkor_id INNER JOIN TAEQUIPMENT y ON z.equip_id = y.equip_id	");
		query.append("WHERE x.wkor_id = ?													");

    	
    	Object[] objects = new Object[] {
    			maWoResultMstrDetailDTO.getWkOrId()
    	};
    	
    	getJdbcTemplate().update(query.toString(), objects);
	}
	
	@Override
	public void updateStatus(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) 
	{
		QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAWORKORDER SET		");
    	query.append("       wo_status    = ?     	");
    	query.append("WHERE  wkor_id	  = ?		");
    	query.append("  AND  comp_no	  = ?		");
    	
    	Object[] objects = new Object[] {
    			maWoResultMstrDetailDTO.getWoStatusId(),
    			maWoResultMstrDetailDTO.getWkOrId(),
    			maWoResultMstrDetailDTO.getCompNo()
    	};
    	
    	getJdbcTemplate().update(query.toString(), objects);
	}
	@Override
	public void insertSerialRecPtIss(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO, String wopartId,String ptisslistId) 
	{
		QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("INSERT INTO TARECPTISSLIST                                                    		");
    	query.append("(        comp_no                ,recptisslist_id           ,ptisslist_id        		");
    	query.append("        ,recptstock_id          ,part_id                    ,werks                    ");
    	query.append("        ,lgort                  ,matnr                      ,maktx                	");
    	query.append("        ,z_spdat                ,z_seqno                                        		");
    	query.append(")        																				");
    	query.append("SELECT                                                                         		");
    	query.append("       x.comp_no                                                                		");
    	query.append("       ,SQARECPTIsSLiST_ID.NEXTVAL                                					");
    	query.append("       ,?                                                                        		");
    	query.append("       ,y.recptstock_id                                                        		");
    	query.append("       ,x.part_id                                                             		");
    	query.append("       ,i.plant                                                                		");
    	query.append("       ,i.wcode                                                                		");
    	query.append("       ,o.part_no                                                                		");
    	query.append("       ,o.description                                                                	");
    	query.append("       ,z.spdate                                                                		");
    	query.append("       ,z.seqno                                                                		");
    	query.append("FROM TAWOPARTS x  INNER JOIN TAWOPARTS_SERIAL y ON x.wopart_id = y.wopart_id AND y.recptstock_id IS NOT NULL		");
    	query.append("         INNER JOIN TAPARTS o ON o.part_id = y.part_id								");
    	query.append("         INNER JOIN TARECPTSTOCK z ON y.recptstock_id = z.recptstock_id				");
    	query.append("         INNER JOIN TAWAREHOUSE i ON i.wcode_id = z.wcode_id                     		");
    	query.append("WHERE x.comp_no           = ?                                                        	");
    	query.append("  AND x.wopart_id        = ?                                                			");

    	
    	Object[] objects = new Object[] {
    			ptisslistId,
    			maWoResultMstrDetailDTO.getCompNo(),
    			wopartId
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
	}
	@Override
	public int create5YearsWo(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) 
	{
		QueryBuffer query = new QueryBuffer();
    	
    	query.append("begin                                                         ");
    	query.append("SP_MAKE_WO_SERIAL(                                          	");
    	query.append("                  '"+maWoResultMstrDetailDTO.getCompNo()+"'   ");
    	query.append("                 ,"+maWoResultMstrDetailDTO.getWkOrId()+"     ");
    	query.append("                 );                                           ");
    	query.append("end;                                                          ");
    	
    	this.getJdbcTemplate().execute(query.toString());
    	
    	return 0;
	}
	@Override
	public int setStatus(AppReqDetailDTO appReqDetailDTO)
	{
        QueryBuffer query = new QueryBuffer();
        
        query.append("UPDATE TAWORKORDER SET            ");
        query.append("       wo_status			= ?		");
        query.append("WHERE  wkor_id			= ?     ");
        
        Object[] objects = new Object[] {
                appReqDetailDTO.getApprStatus(),
                appReqDetailDTO.getObjectId()
        };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
	
	public String[] findWkorIds() 
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append(" SELECT x.wkor_id                                                  ");
        query.append("   FROM TAWORKORDER x                                              ");
        query.append("  WHERE 1=1						                                 ");
        query.append("    AND x.wo_status NOT IN ('C')                                   ");
        query.append("    AND x.wo_type = 'PMW'			                                 ");
        query.append("    AND TO_DATE(x.start_date) <= TO_DATE(ADD_MONTHS(SYSDATE, +1))  ");
        
        return QueryBuffer.toStringSingleArray(getJdbcTemplate().queryForList(query.toString()));
    }
	
	public String[] findMailLocUserMailList(String wkorId) 
    {
        QueryBuffer query = new QueryBuffer();
        
       /* query.append("SELECT DISTINCT y.user_no                     ");
        query.append("  FROM TAEDUWORKTABLE x                       ");
        query.append(" INNER JOIN TAUSER y                          ");
        query.append("         ON x.comp_no = y.comp_no             ");
        query.append("        AND x.emp_id  = y.emp_id              ");
        query.append(" WHERE x.eqloc_id IN ( SELECT z.eqloc_id      ");
        query.append("                         FROM TAWORKORDER z   ");
        query.append("                        WHERE z.wkor_id = ? ) ");*/
        
        query.append(" SELECT DISTINCT y.user_no                                                                    ");
        query.append("   FROM TAEDUWORKTABLE x                                                                      ");
        query.append("  INNER JOIN TAUSER y                                                                         ");
        query.append("          ON x.comp_no = y.comp_no                                                            ");
        query.append("         AND x.emp_id  = y.emp_id                                                             ");
        query.append("  INNER JOIN TADAILYWORKTABLE z                                                               ");
        query.append("          ON x.comp_no      = z.comp_no                                                       ");
        query.append("         AND x.worktable_id = z.worktable_id                                                  ");
        query.append("  WHERE x.eqloc_id IN ( SELECT eqloc_id                                                       ");
        query.append("                          FROM TAEQLOC                                                        ");
        query.append("                         START WITH eqloc_id         = (SELECT c.eqloc_id                     ");
        query.append("                                                          FROM TAWORKORDER a                  ");
        query.append("                                                         INNER JOIN tawoequip b               ");
        query.append("                                                                 ON b.wkor_id = a.wkor_id     ");
        query.append("                                                         INNER JOIN taequipment c             ");
        query.append("                                                                 ON c.equip_id = b.equip_id   ");
        query.append("                                                         WHERE a.wkor_id = ?)                 ");
        query.append("                         CONNECT BY PRIOR p_eqloc_id = eqloc_id)                              ");
        query.append("    AND z.work_date = TO_CHAR(SYSDATE, 'YYYYMMDD')                                            ");

        
        Object[] objects = new Object[] {
                 wkorId
        };
        return QueryBuffer.toStringSingleArray(getJdbcTemplate().queryForList(query.toString(),objects));
    }
	
	@Override
    public List selectMaWoResultMstrDetail(String wkorId)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append(" SELECT                                                         ");
        query.append("        (SELECT LISTAGG(b.description, ', ') WITHIN GROUP (ORDER BY b.description)               ");
        query.append("           FROM TAWOEQUIP a, TAEQUIPMENT b                      ");
        query.append("          WHERE a.comp_no = b.comp_no                           ");
        query.append("            AND a.equip_id = b.equip_id                         ");
        query.append("            AND a.wkor_id = x.wkor_id                           ");
        query.append("            AND a.comp_no = x.comp_no                           ");
        query.append("          GROUP BY a.comp_no, a.wkor_id )          AS EQUIPDESC ");
        query.append("      , x.wkor_date                                AS WKORDATE  ");
        query.append("      , z.part_no                                  AS PARTNO    ");
        query.append("      , z.description                              AS PARTDESC  ");
        query.append("      , y.use_Qty                                  AS USEQTY    ");
        query.append("      , y.unit_price                               AS UNITPRICE ");
        query.append("   FROM TAWORKORDER x                                           ");
        query.append("   LEFT OUTER JOIN TAWOPARTS y                                  ");
        query.append("                ON y.comp_no = x.comp_no                        ");
        query.append("               AND y.wkor_id = x.wkor_id                        ");
        query.append("        INNER JOIN TAPARTS z                                    ");
        query.append("                ON z.comp_no = y.comp_no                        ");
        query.append("               AND z.part_id = y.part_id                        ");
        query.append("  WHERE x.wkor_id = ?                                           ");

        Object[] objects = new Object[] {
                 wkorId 
        };
        return getJdbcTemplate().queryForList(query.toString(), objects); 
    }
    @Override
    public List findTitleSender(String wkorId)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append(" SELECT                                                                           ");
        query.append("        ((SELECT LISTAGG(b.description, ', ') WITHIN GROUP (ORDER BY b.description)                               ");
        query.append("            FROM TAWOEQUIP a, TAEQUIPMENT b                                       ");
        query.append("           WHERE a.comp_no = b.comp_no                                            ");
        query.append("             AND a.equip_id = b.equip_id                                          ");
        query.append("             AND a.wkor_id = x.wkor_id                                            ");
        query.append("             AND a.comp_no = x.comp_no                                            ");
        query.append("           GROUP BY a.comp_no, a.wkor_id )                                        ");
        query.append("        || ' ' || SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','100','ko')           ");
        query.append("        || ' ' || (SELECT WM_CONCAT(z.description)                                ");
        query.append("                     FROM tawoparts y                                             ");
        query.append("                    INNER JOIN taparts z                                          ");
        query.append("                            ON z.comp_no = y.comp_no                              ");
        query.append("                           AND z.part_id = y.part_id                              ");
        query.append("                    WHERE y.comp_no = x.comp_no                                   ");
        query.append("                      AND y.wkor_id = x.wkor_id))                       AS TITLE  ");
        query.append("        , NVL(y.emp_no, '13238')                                        AS SENDER ");
        query.append("   FROM TAWORKORDER x                                                             ");
        query.append("   LEFT OUTER JOIN taemp y                                                        ");
        query.append("          ON x.comp_no = y.comp_no                                                ");
        query.append("         AND x.emp_id  = y.emp_id                                                 ");
        query.append("  WHERE x.wkor_id = ?                                                             ");
        
        Object[] objects = new Object[] {
                 wkorId 
        };
        
        return getJdbcTemplate().queryForList(query.toString(), objects); 
    }
        
    /**
     * 결재완료 시 WorkOrder 조회
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param wkorId
     * @param compNo
     * @return
     */
    public MaWoResultMstrDetailDTO findApprWorkOrder(String wkorId)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append(" SELECT                                           ");
        query.append("        comp_no					AS compNo       ");
        query.append("        ,wkor_id					AS wkOrId       ");
        query.append("        ,emp_id					AS empId        ");
        query.append("		  ,(SELECT 	TO_CHAR(WM_CONCAT(a.equip_id))	");
        query.append("			FROM 	TAWOEQUIP a						");
        query.append("			WHERE 	a.wkor_id = x.wkor_id			");
        query.append("			AND 	a.comp_no = x.comp_no			");
        query.append("			GROUP By a.comp_no, a.wkor_id) AS equipId	");
        query.append("        ,(SELECT 	user_id   						");
        query.append("        	FROM 	TAUSER   						");
        query.append("        	WHERE 	emp_id = x.emp_id 				");
        query.append("        	AND 	rownum = 1) 	AS enterBy   	");
        query.append("        ,wo_type					AS woTypeId		");
        query.append("        ,wkor_date				AS wkorDate		");
        query.append("   FROM TAWORKORDER x                             ");
        query.append("  WHERE 1=1                                       ");
        query.append("  AND x.wkor_id = ?                               ");
        
        Object[] objects = new Object[] {
        		wkorId
    	};
        
    	MaWoResultMstrDetailDTO maWoResultMstrDetailDTO = 
        		(MaWoResultMstrDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new MaWoResultMstrDetailDTO()));
        
        return maWoResultMstrDetailDTO;
    }
    
    /**
     * 결재완료 시 WorkOrder cal조회
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrCommonDTO
     * @return
     */
    public MaWoResultPmCalDTO findApprWorkOrderCal(String wkorId)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("SELECT										");
        query.append("		x.wkor_id			AS wkOrId			");
        query.append("		,x.calib_type		AS calTypeId		");
        query.append("FROM   TAWOCALIB x							");
        query.append("WHERE  x.wkor_id  = ?         				");
    
        Object[] objects = new Object[] {
        		wkorId
    	};
        
        MaWoResultPmCalDTO maWoResultPmCalDTO = 
    			(MaWoResultPmCalDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new MaWoResultPmCalDTO()));
    	
    	return maWoResultPmCalDTO;
    }
	@Override
	public int cancelCompleteDetailPoint(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO, User user) {
		QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        query.append("UPDATE TAWORKORDER			");
        query.append("SET 	wo_status		= ?		");
        query.append("WHERE comp_no         = ?  	");
        query.append(" AND  wkor_id   		= ?  	");
        
        Object[] objects = new Object[] {
        		maWoResultMstrDetailDTO.getWoStatusId()
               , maWoResultMstrDetailDTO.getCompNo()
               , maWoResultMstrDetailDTO.getWkOrId()
        };
        
        rtnValue = getJdbcTemplate().update(query.toString(), objects);
        
        return rtnValue;
	}
}