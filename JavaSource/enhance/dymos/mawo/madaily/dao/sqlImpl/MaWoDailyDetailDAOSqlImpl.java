package enhance.dymos.mawo.madaily.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import dream.pers.appreq.dto.AppReqDetailDTO;
import enhance.dymos.mawo.madaily.dao.MaWoDailyDetailDAO;
import enhance.dymos.mawo.madaily.dto.MaWoDailyCommonDTO;
import enhance.dymos.mawo.madaily.dto.MaWoDailyDetailDTO;

/**
 *  - 상세 dao
 * 
 * @author kim21017
 * @version $Id: $
 * @since 1.0
 * @spring.bean id="maWoDailyDetailDAOTarget"
 * @spring.txbn id="maWoDailyDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaWoDailyDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaWoDailyDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param IfFailureCommonDTO
     * @param loginUser
     * @return
     */
    public MaWoDailyDetailDTO findDetail(MaWoDailyCommonDTO maWoDailyCommonDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT                        									");
        query.append("        a.wo_date woDate,             							");
        query.append("        (SELECT description                                       ");
        query.append("          FROM TADEPT                                             ");
        query.append("         WHERE comp_no = a.comp_no                                ");
        query.append("           AND dept_id = a.wo_dept)                  woDept,      ");
        query.append("        a.wodaylist_status wodaylistStatus,               		");
        query.append("        dbo.SFACODE_TO_DESC(a.wodaylist_status,'WODAYLIST_STATUS','SYS','','"+loginUser.getLangId()+"') wodaylistStatusDesc,   ");
        query.append("        ISNULL(y.totCnt,0) AS totCnt,             				");
        query.append("        ISNULL(y.pmCnt,0) AS pmCnt,              					");
        query.append("        ISNULL(y.bmCnt,0) AS bmCnt,              					");
        query.append("        ISNULL(y.cmCnt,0) AS cmCnt,             		 			");
        query.append("        a.wodaylist_id wodaylistId,       						");
        query.append("        (SELECT emp_name                                          ");
        query.append("         FROM TAEMP                                               ");
        query.append("         WHERE comp_no = a.comp_no                                ");
        query.append("           AND emp_id = a.upd_by)             updBy,    			");
        query.append("        a.upd_date updDate,       								");
        query.append("        REMARK                									");
        query.append("FROM   TAWODAYLIST a LEFT OUTER JOIN (SELECT						");
        query.append("        x.start_date workDate,                					");
        query.append("        x.dept_id,                								");
        query.append("        COUNT(1) totCnt,              							");
        query.append("        SUM(CASE x.wo_type WHEN 'PMW' THEN 1 ELSE 0 END) pmCnt,	");
        query.append("        SUM(CASE x.wo_type WHEN 'BM' THEN 1 ELSE 0 END) bmCnt, 	");
        query.append("        SUM(CASE x.wo_type WHEN 'CM' THEN 1 ELSE 0 END) cmCnt  	");
        query.append("FROM TAWORKORDER x                                            	");
        query.append("WHERE 1 = 1                                                  	 	");
        query.append("GROUP BY x.comp_no, x.start_date, dept_id) y                  	");
        query.append("	 ON a.wo_date = y.workDate                  					");
        query.append("  AND a.wo_dept = y.dept_id        								");
        query.append("WHERE 1 = 1                                                   	");
        query.getAndQuery("a.comp_no", loginUser.getCompNo());
        query.getAndQuery("a.wodaylist_id", maWoDailyCommonDTO.getWodaylistId());
        MaWoDailyDetailDTO resultDTO = 
        		(MaWoDailyDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaWoDailyDetailDTO()));
        
        return resultDTO;
    }
    
    /**
     * detail update
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param IfFailureDetailDTO
     * @return
     */
    public int updateDetail(MaWoDailyDetailDTO maWoDailyDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("UPDATE TAWODAYLIST SET		            ");
//    	query.append("	     wodaylist_status   = ?,            ");
    	query.append("	     remark             = ?             ");
    	query.append("WHERE  wodaylist_id       = ?	            ");
    	
    	Object[] objects = new Object[] {
//    	        maWoDailyDetailDTO.getWodaylistStatus(),
    	        maWoDailyDetailDTO.getRemark(),
    	        maWoDailyDetailDTO.getWodaylistId()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int insertDetail(MaWoDailyCommonDTO maWoDailyCommonDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        int rtnValue  = 0;
        
        query.append("INSERT INTO TAWODAYLIST                           ");
        query.append("  (comp_no,       wodaylist_id,   wodaylist_status,");
        query.append("   wo_dept,      upd_by,          upd_date,       ");
        query.append("   remark,       wo_date                          ");
        query.append("  )   VALUES                                      ");
        query.append("  (?,             ?,              ?,              ");
        query.append("   ?,             ?,              CONVERT(VARCHAR, GETDATE(), 112),");
        query.append("   ?,             ?                               ");
        query.append("  )                                               ");
        
        Object[] objects = new Object[] {
                loginUser.getCompNo(),
                maWoDailyCommonDTO.getWodaylistId(),
                "W", //작성중
                maWoDailyCommonDTO.getPopupDeptId(),
                loginUser.getEmpId(),
                "", //remark
                maWoDailyCommonDTO.getPopupWorkDate()
        };
        rtnValue = getJdbcTemplate().update(query.toString(), objects);
        
        return rtnValue;
    }
    
    public int insertBmActivities(MaWoDailyCommonDTO maWoDailyCommonDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        int rtnValue  = 0;
        
        query.append("INSERT INTO TAWODAYACT				");
    	query.append("	(comp_no,		wodaylist_id,		");
    	query.append("	 wodayact_id,	emp_id,				");
    	query.append("	 eq_name,		act_contents,		");
    	query.append("	 action,		ord_no				");
    	query.append("	)	 								");
    	query.append("SELECT ?,			?,			");
    	query.append("		NEXT VALUE FOR SQAWODAYACT_ID,x.emp_id,");
    	query.append("		STUFF((SELECT ',' + CASE b.eqctg_type WHEN 'MD' THEN '('+b.old_eq_no+')'+b.description ELSE b.description END	");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b										");
        query.append("			WHERE a.comp_no = b.comp_no											");
        query.append("				AND a.equip_id = b.equip_id										");
        query.append("				AND a.wkor_id = x.wkor_id										");
        query.append("				AND a.comp_no = x.comp_no										");
        query.append("			FOR XML PATH('')),1,1,''),	");
        query.append("		x.description,					");
        query.append("		y.re_desc,						");
        query.append("		'10'							");
        query.append("FROM TAWORKORDER x, TAWOFAIL y		");
        query.append("WHERE x.comp_no = y.comp_no			");
        query.append("AND   x.wkor_id = y.wkor_id			");
        query.getStringEqualQuery("x.wo_status","C");
        query.getStringEqualQuery("x.comp_no",loginUser.getCompNo());
        query.getStringEqualQuery("x.wo_status","C");
        query.getStringEqualQuery("x.wo_type","BM");
        query.getStringEqualQuery("x.wkor_date",maWoDailyCommonDTO.getPopupWorkDate());
        query.getAndNumKeyQuery("x.dept_id", maWoDailyCommonDTO.getPopupDeptId());
        
        
        Object[] objects = new Object[] {
                loginUser.getCompNo(),
                maWoDailyCommonDTO.getWodaylistId(),
        };
        rtnValue = getJdbcTemplate().update(query.toString(), objects);
        
        return rtnValue;
    }

    public String checkList(MaWoDailyCommonDTO maWoDailyCommonDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT                        ");
        query.append("       wodaylist_id           ");
        query.append("FROM   TAWODAYLIST a          ");
        query.append("WHERE  1 = 1                  ");
        query.getAndQuery("a.wo_date", maWoDailyCommonDTO.getPopupWorkDate());
        query.getAndQuery("a.wo_dept", maWoDailyCommonDTO.getPopupDeptId());

        List resultList = getJdbcTemplate().queryForList(query.toString());
        
        return QuerySqlBuffer.listToString(resultList);
    }

    public int setStatus(AppReqDetailDTO appReqDetailDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("UPDATE TAWODAYLIST SET                    ");
        query.append("       wodaylist_status   = ?             ");
        query.append("WHERE  wodaylist_id       = ?             ");
        
        Object[] objects = new Object[] {
                appReqDetailDTO.getApprStatus(),
                appReqDetailDTO.getObjectId()
        };
        
        return this.getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    public List findReportWoDetail(MaWoDailyDetailDTO maWoDailyDetailDTO) {

		QuerySqlBuffer query = new QuerySqlBuffer();
		String lang = maWoDailyDetailDTO.getUserLang();
		
        query.append("SELECT																													");
        query.append("		CONVERT(VARCHAR, CONVERT(DATE, x.wo_date), 23) +' ('+																");
        query.append("(SELECT key_name FROM TALANG WHERE 1=1																					");
        query.getAndQuery("lang", lang);
        query.append("AND key_no = 'week'+(SELECT dow FROM TADAY where tday = x.wo_date)														");
        query.append(")+')' woToday,																											");
        query.append("		SUBSTRING(x.wo_date,7,2)+' . '+SUBSTRING(x.wo_date,5,2)+' . '+SUBSTRING(x.wo_date,1,4) woToday2,					");
        query.append("		(SELECT description																									");
        query.append("			FROM TADEPT																										");
        query.append("			WHERE comp_no = x.comp_no																						");
        query.append("			AND dept_id = x.wo_dept) deptDesc,																				");
        query.append("		CONVERT(VARCHAR, GETDATE(), 23) +' '+ LEFT(CONVERT(VARCHAR, GETDATE(), 108),5) TODAY,								");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woDailyList' AND key_type='LABEL') woDailyList,		");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='equipName' AND key_type='LABEL') equipName,			");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='eqLocName' AND key_type='LABEL') eqLocName,			");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='manager' AND key_type='LABEL') manager,				");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woRemark' AND key_type='LABEL') woRemark,			");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='workTime' AND key_type='LABEL') workTime,			");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='insertParts' AND key_type='LABEL') insertParts		");
        query.append("FROM TAWODAYLIST x																										");
        query.append("WHERE 1=1																													");
        query.getAndQuery("x.comp_no", maWoDailyDetailDTO.getCompNo());
        query.getAndQuery("x.wodaylist_id", maWoDailyDetailDTO.getWodaylistId());

		return getJdbcTemplate().queryForList(query.toString());
	}
    public List findReportWorkList(MaWoDailyDetailDTO maWoDailyDetailDTO) {

		QuerySqlBuffer query = new QuerySqlBuffer();

		query.append("SELECT																																");
		query.append("		CASE WHEN (select count(1) from tawoequip where comp_no = x.comp_no AND wkor_id = y.wkor_id)<=1									");
		query.append("			THEN (select (SELECT description FROM TAEQUIPMENT a where a.comp_no = b.comp_no AND a.equip_id = b.equip_id) 				");
		query.append("				FROM tawoequip b where comp_no = x.comp_no AND wkor_id = y.wkor_id)														");
		query.append("			ELSE (select (SELECT TOP 1 description FROM TAEQUIPMENT a where a.comp_no = b.comp_no AND a.equip_id = b.equip_id)			");
		query.append("					FROM tawoequip b where comp_no = x.comp_no AND wkor_id = y.wkor_id)+ ' 외 '+											");
		query.append("				(select count(1)-1 from tawoequip where comp_no = x.comp_no AND wkor_id = y.wkor_id)+ ' 건 '								");
		query.append(" 		END equipDesc,																													");
		query.append("		(SELECT full_desc FROM TAEQLOC 																									");
		query.append("			WHERE comp_no = x.comp_no																									");
		query.append("			AND eqloc_id = y.eqloc_id	)	eqLocDesc,																					");
        query.append("		y.perform woDesc,																												");
		query.append("		CONVERT(VARCHAR,CONVERT(DATE,y.start_date),23)+'  '+SUBSTRING(y.start_time,1,2)+':'+SUBSTRING(y.start_time,3,2)+':00'+ ' - ' +	");
		query.append("		CONVERT(VARCHAR,CONVERT(DATE,y.end_date),23)+'  '+SUBSTRING(y.end_time,1,2)+':'+SUBSTRING(y.end_time,3,2)+':00' 				");
		query.append("		 	woTime,																														");
		query.append("		(select emp_name FROM TAEMP WHERE 1=1 AND comp_no = x.comp_no AND emp_id = y.emp_id)											");
		query.append("		 empName,																														");
		query.append("		case when (select count(1) from tawoparts where comp_no=y.comp_no AND wkor_id=y.wkor_id)<=1										");
		query.append("			then (select (SELECT description FROM TAPARTS a where a.comp_no = b.comp_no AND a.part_id = b.part_id)						");
		query.append("				FROM tawoparts b where comp_no = x.comp_no AND wkor_id = y.wkor_id)														");
		query.append("			ELSE (select (SELECT TOP 1 description FROM TAPARTS a where a.comp_no = b.comp_no AND a.part_id = b.part_id)				");
		query.append("				FROM tawoparts b where comp_no = x.comp_no AND wkor_id = y.wkor_id )+ ' 외 ' +											");
		query.append("				(select count(1)-1 from tawoparts where comp_no = x.comp_no AND wkor_id = y.wkor_id)+ ' 건 '								");
		query.append("		END  woPartDesc																													");
        query.append("FROM TAWODAYLIST x, TAWORKORDER y																										");
        query.append("WHERE 1=1																																");
        query.append("AND x.comp_no = y.comp_no																												");
        query.append("AND x.wo_date = y.wkor_date																											");
        query.append("AND x.wo_dept = y.dept_id																												");
        query.append("and y.wo_type <> 'PMI' 													                                                            ");
        query.append("and y.pm_type <> 'INS' 													                                                           ");
        query.getAndQuery("x.comp_no", maWoDailyDetailDTO.getCompNo());
        query.getAndQuery("x.wodaylist_id", maWoDailyDetailDTO.getWodaylistId());
        query.append("ORDER BY y.wo_no 																														");
		return getJdbcTemplate().queryForList(query.toString());
	}
    public List findReportSLPWorkList1(MaWoDailyDetailDTO maWoDailyDetailDTO, User user) {

		QuerySqlBuffer query = new QuerySqlBuffer();

        int listSize = getListSize(maWoDailyDetailDTO, user).size();

		query.append("SELECT ROW_NUMBER() OVER (ORDER BY aa.equipDesc)  no																					");
		query.append("		,aa.equipDesc																													");
		query.append("		,aa.trouble																														");
		query.append("		,aa.lineStop																													");
		query.append("		,aa.repair																														");
		query.append("		,aa.roa																															");
		query.append("		,aa.report																														");
		query.append("FROM																																	");
		query.append("(																																		");
		query.append("SELECT																																");
		query.append("		CASE WHEN (select count(1) from tawoequip where comp_no = x.comp_no AND wkor_id = y.wkor_id)<=1									");
		query.append("			THEN (select (SELECT description FROM TAEQUIPMENT a where a.comp_no = b.comp_no AND a.equip_id = b.equip_id) 				");
		query.append("				FROM tawoequip b where comp_no = x.comp_no AND wkor_id = y.wkor_id)														");
		query.append("			ELSE (select (SELECT TOP 1 description FROM TAEQUIPMENT a where a.comp_no = b.comp_no AND a.equip_id = b.equip_id)			");
		query.append("					FROM tawoequip b where comp_no = x.comp_no AND wkor_id = y.wkor_id)+ ' And '+										");
		query.append("				(select count(1)-1 from tawoequip where comp_no = x.comp_no AND wkor_id = y.wkor_id)+ ' Cnt '							");
		query.append(" 		END equipDesc																													");
		query.append(" 		,ISNULL(z.ca_desc,'-') trouble																									");
		query.append(" 		,CASE z.lndn_work_time WHEN null THEN '-' ELSE z.lndn_work_time+' MIN' END lineStop												");
		query.append(" 		,CASE z.eqdn_work_time WHEN null THEN '-' ELSE z.eqdn_work_time+' MIN' END repair												");
		query.append(" 		,ISNULL(z.re_desc,'-') roa																										");
		query.append(" 		,(SELECT emp_name FROM TAEMP WHERE emp_id = y.emp_id) report																	");
        query.append("FROM TAWODAYLIST x, TAWORKORDER y, TAWOFAIL z																							");
        query.append("WHERE 1=1																																");
        query.append("AND x.comp_no = y.comp_no																												");
        query.append("AND y.comp_no = z.comp_no																												");
        query.append("AND x.wo_date = y.wkor_date																											");
        query.append("AND x.wo_dept = y.dept_id																												");
        query.append("AND y.wkor_id = z.wkor_id																												");
        query.append("and y.wo_type <> 'PMI' 													                                                            ");
        query.append("and y.pm_type <> 'INS' 													                                                            ");
        query.append("AND z.lndn_work_time is not null											                                                            ");
        query.getAndQuery("x.comp_no", maWoDailyDetailDTO.getCompNo());
        query.getAndQuery("x.wodaylist_id", maWoDailyDetailDTO.getWodaylistId());

        for (int i = listSize; i < 5; i++) {
        	query.append("UNION ALL	SELECT '','','','','',''		");
		}
        
        query.append(") aa");
		return getJdbcTemplate().queryForList(query.toString());
    }
    public List getListSize(MaWoDailyDetailDTO maWoDailyDetailDTO, User user) {

		QuerySqlBuffer query = new QuerySqlBuffer();

		query.append("SELECT																																");
		query.append("		 ROW_NUMBER() OVER (ORDER BY 1) no																								");
		query.append("		,CASE WHEN (select count(1) from tawoequip where comp_no = x.comp_no AND wkor_id = y.wkor_id)<=1								");
		query.append("			THEN (select (SELECT description FROM TAEQUIPMENT a where a.comp_no = b.comp_no AND a.equip_id = b.equip_id) 				");
		query.append("				FROM tawoequip b where comp_no = x.comp_no AND wkor_id = y.wkor_id)														");
		query.append("			ELSE (select (SELECT TOP 1 description FROM TAEQUIPMENT a where a.comp_no = b.comp_no AND a.equip_id = b.equip_id)			");
		query.append("					FROM tawoequip b where comp_no = x.comp_no AND wkor_id = y.wkor_id)+ ' And '+										");
		query.append("				(select count(1)-1 from tawoequip where comp_no = x.comp_no AND wkor_id = y.wkor_id)+ ' Cnt '							");
		query.append(" 		END equipDesc																													");
		query.append(" 		,ISNULL(z.ca_desc,'-') trouble																									");
		query.append(" 		,CASE z.lndn_work_time WHEN null THEN '-' ELSE z.lndn_work_time+' MIN' END lineStop												");
		query.append(" 		,CASE z.eqdn_work_time WHEN null THEN '-' ELSE z.eqdn_work_time+' MIN' END repair												");
		query.append(" 		,ISNULL(z.re_desc,'-') roa																										");
		query.append(" 		,(SELECT emp_name FROM TAEMP WHERE emp_id = y.emp_id) report																	");
        query.append("FROM TAWODAYLIST x, TAWORKORDER y, TAWOFAIL z																							");
        query.append("WHERE 1=1																																");
        query.append("AND x.comp_no = y.comp_no																												");
        query.append("AND y.comp_no = z.comp_no																												");
        query.append("AND x.wo_date = y.wkor_date																											");
        query.append("AND x.wo_dept = y.dept_id																												");
        query.append("AND y.wkor_id = z.wkor_id																												");
        query.append("AND y.wo_type <> 'PMI' 													                                                            ");
        query.append("AND y.pm_type <> 'INS' 													                                                            ");
        query.append("AND z.lndn_work_time is not null											                                                            ");
        query.getAndQuery("x.comp_no", maWoDailyDetailDTO.getCompNo());
        query.getAndQuery("x.wodaylist_id", maWoDailyDetailDTO.getWodaylistId());
        
		return getJdbcTemplate().queryForList(query.toString());
    }

    public List findReportSLPWorkList2(MaWoDailyDetailDTO maWoDailyDetailDTO, User user) {

		QuerySqlBuffer query = new QuerySqlBuffer();

		query.append("SELECT																");
		query.append("		ROW_NUMBER() OVER (ORDER BY x.ord_no ) no						");
		query.append("		,x.eq_name equipDesc											");
		query.append(" 		,x.act_contents contents										");
		query.append(" 		,x.action action												");
		query.append(" 		,(SELECT emp_name FROM TAEMP WHERE emp_id = x.emp_id) report	");
        query.append("FROM TAWODAYACT x														");
        query.append("WHERE 1=1																");
        query.getAndQuery("x.comp_no", maWoDailyDetailDTO.getCompNo());
        query.getAndQuery("x.wodaylist_id", maWoDailyDetailDTO.getWodaylistId());
        query.append("ORDER BY x.ord_no  													");
        
        return getJdbcTemplate().queryForList(query.toString());
	}
}