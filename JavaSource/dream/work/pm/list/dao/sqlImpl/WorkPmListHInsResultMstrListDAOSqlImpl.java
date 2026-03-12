package dream.work.pm.list.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.work.pm.list.dao.WorkPmListHInsResultMstrListDAO;
import dream.work.pm.list.dto.WorkPmListHInsResultMstrCommonDTO;

/**
 * 작업결과 - 목록 dao
 * @author  kim21017
 * @version $Id: WorkPmListHInsResultMstrListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * 
 * @spring.bean id="workPmListHInsResultMstrListDAOTarget"
 * @spring.txbn id="workPmListHInsResultMstrListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkPmListHInsResultMstrListDAOSqlImpl extends BaseJdbcDaoSupportSql implements WorkPmListHInsResultMstrListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: WorkPmListHInsResultMstrListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmListHInsResultMstrCommonDTO
     * @return List
     */
    public List findList(WorkPmListHInsResultMstrCommonDTO workPmListHInsResultMstrCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                                                                ");
        query.append("        ''                                                            seqNo           ");
        query.append("      , ''                                                            isDelCheck      ");
        query.append("      , x.pmInsHlist_id                                               pmInsHListId    ");
        //query.append("      , x.pmInsHlist_no                                               pmInsHListNo    ");
        query.append("      , x.description                                                 description     ");
        query.append("      , x.wkor_date                                                   wkorDate        ");
        query.append("      , x.equip_id                                                    equipId         ");
        query.append("      , x.measure_time                                                measureTime     ");
        query.append("      , x.eqruntime                                                   operatingTime   ");
        query.append("      , (SELECT description                                                           ");
        query.append("         FROM TAEQUIPMENT                                                             ");
        query.append("         WHERE equip_id = x.equip_id)                                 equipDesc       ");
        query.append("      , x.dept_id                                                     deptId          ");
        query.append("      , (SELECT description                                                           ");
        query.append("           FROM TADEPT                                                                ");
        query.append("          WHERE comp_no = x.comp_no                                                   ");
        query.append("            AND dept_id = x.dept_id)                                  deptDesc        ");
        query.append("       ,  x.wkctr_id                                                  wkctrId         ");
        query.append("       , (SELECT description                                                          ");
        query.append("          FROM TAWKCTR                                                                ");
        query.append("          WHERE comp_no = x.comp_no                                                   ");
        query.append("          AND wkctr_id = x.wkctr_id)                                  wkCtrDesc       ");
        query.append("       , x.shift_type                                                 shiftType       ");
        query.append("       , SFACODE_TO_DESC(x.shift_type,'SHIFT_TYPE','SYS','','"+user.getLangId()+"')    shiftDesc       ");
        query.append("       , x.wo_type                                                     woType         ");
        query.append("       , SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','','"+user.getLangId()+"')          woTypeDesc      ");
        query.append("       , x.pm_type                                                     pmType         ");
        query.append("       , SFACODE_TO_DESC(x.pm_type,x.wo_type||'_TYPE','SYS','','"+user.getLangId()+"')          pmTypeDesc      ");
        query.append("       , x.work_time                                                   workTime       ");
        query.append("       , TO_CHAR(TO_DATE(x.start_time,'hh24mi'),'hh24:mi')             startTime      ");
        query.append("       , TO_CHAR(TO_DATE(x.end_time,'hh24mi'),'hh24:mi')               endTime        ");
        query.append("       , (SELECT emp_name                                                             ");
        query.append("          FROM TAEMP                                                                  ");
        query.append("          WHERE comp_no = x.comp_no                                                   ");
        query.append("             AND emp_id = x.emp_id)                                    empDesc        ");
        query.append("       , (SELECT param1 FROM TACDSYSD WHERE list_Type= x.wo_type||'_TYPE' AND cdsysd_no=x.pm_type) param ");
        query.append("       , USAGE                                                         usage    "); // 이거 이렇게 써도 되나 (사용량 = 측정값?)
        query.append("       , (SELECT eqctg_type                                                           ");
        query.append("          FROM TAEQUIPMENT                                                            ");
        query.append("          WHERE equip_id = x.equip_id)                                 eqctgTypeId    ");
        query.append("       , (SELECT SFACODE_TO_DESC(eqctg_type,'EQCTG_TYPE','SYS','','"+user.getLangId()+"')  ");
        query.append("          FROM TAEQUIPMENT                                                            ");
        query.append("          WHERE equip_id = x.equip_id)                                 eqctgType      ");
        query.append("       , (SELECT description                                                          ");
        query.append("          FROM TAPMLST                                                                ");
        query.append("          WHERE pm_id = x.pm_id)                                       pmDesc         ");

        query.append("FROM TAPMINSHLIST x                                                                      ");
        query.append("WHERE  1=1                                                                            ");
        
        query.append(this.getWhere(workPmListHInsResultMstrCommonDTO,user));
        query.getOrderByQuery("4 DESC", workPmListHInsResultMstrCommonDTO.getOrderBy(), workPmListHInsResultMstrCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(workPmListHInsResultMstrCommonDTO.getIsLoadMaxCount(), workPmListHInsResultMstrCommonDTO.getFirstRow()));
    }
    
    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id: workPmListHInsResultMstrListDAO.java,v 1.0 2017/08/22 15:20:12 youngjoo38 Exp $
     * @since   1.0
     * 
     * @param workPmListHInsResultMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int deleteList(String id, User user) throws Exception
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("DELETE FROM TAPMINSHLIST   ");
        query.append("WHERE pmInsHlist_id = ?    ");
        query.append("  AND comp_no = ?         ");
        
        Object[] objects = new Object[] {   
                id
                ,user.getCompNo()
        };
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaWoResultMstrListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    /*public int deleteWoResultMstr(String id, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
		
    	query.append("DELETE FROM TAWORKORDER			");
    	query.append("WHERE wkor_id	 = '"+id+"'			");
    	query.append("  AND comp_no	 = '"+compNo+"'		");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }*/
    /**
     * 리포트 바디
     * @author kim21017
     * @version $Id: MaWoResultMstrListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param workPmListHInsResultMstrCommonDTO
     * @return
     */
    /*public List findReportWoList(String id, WorkPmListHInsResultMstrCommonDTO workPmListHInsResultMstrCommonDTO ) {

		QuerySqlBuffer query = new QuerySqlBuffer();
		String lang = workPmListHInsResultMstrCommonDTO.getUserLang();

        query.append("SELECT																	");
        query.append("		x.wo_no WONO														");
        query.append("		,(SELECT description												");
        query.append("			FROM TADEPT														");
        query.append("			WHERE comp_no = x.comp_no										");
        query.append("			  AND dept_id = x.dept_id) DEPTDESC								");
        query.append("		,(SELECT emp_name													");
        query.append("			FROM TAEMP														");
        query.append("			WHERE comp_no = x.comp_no										");
        query.append("			  AND emp_id = x.emp_id) EMPDESC								");
        query.append("		,CONVERT(VARCHAR, CONVERT(DATE, x.start_date), 120)+' '+			");
        query.append("		 SUBSTRING(x.start_time,1,2)+':'+SUBSTRING(x.start_time,3,4)+' ~ '+	");
        query.append("		 CONVERT(varchar, CONVERT(DATE, x.end_date), 120)+' '+				");
        query.append("		 SUBSTRING(x.end_time,1,2)+':'+SUBSTRING(x.end_time,3,4) WODATE		");
        query.append("		,x.work_time WORKTIME												");
        query.append("		,x.description WODESC												");
        query.append("		,STUFF((SELECT ',' + b.description									");
        query.append("			FROM 	TAWOEQUIP a, TAEQUIPMENT b								");
        query.append("			WHERE 	a.comp_no = b.comp_no									");
        query.append("			AND 	a.equip_id = b.equip_id									");
        query.append("			AND 	a.wkor_id = x.wkor_id									");
        query.append("			AND 	a.comp_no = x.comp_no									");
        query.append("			FOR XML PATH('')), 1, 1, '') 					AS EQDESC		");
        query.append("		,(SELECT full_desc													");
        query.append("			FROM TAEQLOC													");
        query.append("			WHERE comp_no = x.comp_no										");
        query.append("				AND eqloc_id = x.eqloc_id	) 				AS EQLOCDESC	");
        query.append("		,dbo.SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','','"+lang+"') WOTYPEDESC				");
        query.append("		,dbo.SFACODE_TO_DESC(x.pm_type,x.wo_type+'_TYPE','SYS','','"+lang+"') PMTYPEDESC	");
        query.append("		,(SELECT (SELECT (SELECT b.key_name									");
        query.append("            			FROM TALANG b										");
        query.append("            			WHERE  b.lang = '"+lang+"'							");
        query.append("            			AND aa.key_type = b.key_type						");
        query.append("            			AND aa.key_no = b.key_no)	description				");
        query.append("					FROM TAFAILURE aa										");
        query.append("					WHERE aa.comp_no = x.comp_no							");
        query.append("					  AND aa.failure_id = ca_cd 							");
        query.append("					  AND aa.fail_type='CA')								");
        query.append("			FROM TAWOFAIL													");
        query.append("			WHERE comp_no = x.comp_no										");
        query.append("			  AND wkor_id = x.wkor_id) CACDDESC								");
        query.append("		,(SELECT (SELECT (SELECT b.key_name									");
        query.append("            			FROM talang b										");
        query.append("            			WHERE  b.lang = '"+lang+"'							");
        query.append("            			AND aa.key_type = b.key_type						");
        query.append("            			AND aa.key_no = b.key_no)	description				");
        query.append("					FROM TAFAILURE aa										");
        query.append("					WHERE aa.comp_no = x.comp_no							");
        query.append("					  AND aa.failure_id = re_cd								");
        query.append("					  AND aa.fail_type='RE')								");
        query.append("			FROM TAWOFAIL													");
        query.append("			WHERE comp_no = x.comp_no										");
        query.append("			  AND wkor_id = x.wkor_id) RECDDESC								");
        query.append("		,x.perform PERFORM													");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woResultReport' AND key_type='LABEL') WORESULTREPORT		");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woDate' AND key_type='LABEL') WORKDATE						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woEquip' AND key_type='LABEL') WOEQUIP						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='costTime' AND key_type='LABEL') COSTTIME					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='checkPoint' AND key_type='LABEL') 'CHECKPOINT'				");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woName' AND key_type='LABEL') WONAME						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='eqLocName' AND key_type='LABEL') EQUIPLOC					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woType' AND key_type='LABEL') WOTYPE						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woRemark' AND key_type='LABEL') WOREMARK					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woCraft' AND key_type='LABEL') WORKCRAFT					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='insertPart' AND key_type='LABEL') INSERTPART				");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='dept' AND key_type='LABEL') DEPT							");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='manager' AND key_type='LABEL') MANAGER						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='reason' AND key_type='LABEL') REASON						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='pmPoint' AND key_type='LABEL') PMPOINT						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='empNumber' AND key_type='LABEL') EMPNUMBER					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='name' AND key_type='LABEL') EMPNAME							");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='costTime' AND key_type='LABEL') COSTTIME2					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='remark' AND key_type='LABEL') REMARK						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='startDate' AND key_type='LABEL') STARTDATE					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='endDate' AND key_type='LABEL') ENDDATE						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='partNo' AND key_type='LABEL') PARTNUMBER					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='partNameSize' AND key_type='LABEL') PARTNAMESIZE			");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='useQty' AND key_type='LABEL') USEQTY						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='seqNo' AND key_type='LABEL') SEQNO							");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='asmbInspect' AND key_type='LABEL') ASMBINSPECT				");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='checkMethod' AND key_type='LABEL') CHECKMETHOD				");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='fitBasis' AND key_type='LABEL') FITBASIS					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='checkType' AND key_type='LABEL') CHECKTYPE					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='pmPointRsltStatus' AND key_type='LABEL') PMPOINTRSLTSTATUS	");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='checkValUom' AND key_type='LABEL') CHECKVALUOM				");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='resultVal' AND key_type='LABEL') RESULTVAL					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='equipNo' AND key_type='LABEL') EQUIPNO						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='equipName' AND key_type='LABEL') EQUIPNAME					");
        query.append("FROM TAWORKORDER x														");
        query.append("WHERE x.comp_no = '"+workPmListHInsResultMstrCommonDTO.getCompNo()+"'				");
        query.append("  AND x.wkor_id = "+id+"													");

		return getJdbcTemplate().queryForList(query.toString());
	}*/

    /**
     * 리포트 작업자
     * @author kim21017
     * @version $Id: MaWoResultMstrListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param workPmListHInsResultMstrCommonDTO
     * @return
     */
    /*public List findReportWoCraftList(String id, WorkPmListHInsResultMstrCommonDTO workPmListHInsResultMstrCommonDTO ) {

		QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT																		");
        query.append("		(SELECT emp_no															");
        query.append("			FROM TAEMP															");
        query.append("			WHERE comp_no = x.comp_no											");
        query.append("			  AND emp_id = x.emp_id) CRAFTEMPNO									");
        query.append("		,(SELECT emp_name														");
        query.append("			FROM TAEMP															");
        query.append("			WHERE comp_no = x.comp_no											");
        query.append("			  AND emp_id = x.emp_id) CRAFTEMPDESC								");
        query.append("		,CONVERT(VARCHAR, CONVERT(DATE, x.start_date), 120)+' '+				");
        query.append("		SUBSTRING(x.start_time,1,2)+':'+SUBSTRING(x.start_time,3,4) CRAFTSTARTDATE	");
        query.append("		,CONVERT(varchar, CONVERT(DATE, x.end_date), 120)+' '+					");
        query.append("		SUBSTRING(x.end_time,1,2)+':'+SUBSTRING(x.end_time,3,4) CRAFTENDDATE	");
        query.append("		,CONVERT(VARCHAR, x.work_time) CRAFTWORKTIME							");
        query.append("		,x.remark CRAFTREMARK													");
        query.append("FROM TAWOCRAFT x																");
        query.append("WHERE x.comp_no = '"+workPmListHInsResultMstrCommonDTO.getCompNo()+"'					");
        query.append("  AND x.wkor_id = "+id+"														");
        query.append("UNION ALL																		");
        query.append("SELECT '','','','','',''														");

		return getJdbcTemplate().queryForList(query.toString());
	}*/

    /**
     * 리포트 투입부품
     * @author kim21017
     * @version $Id: MaWoResultMstrListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param workPmListHInsResultMstrCommonDTO
     * @return
     */
    /*public List findReportWoPartList(String id, WorkPmListHInsResultMstrCommonDTO workPmListHInsResultMstrCommonDTO ) {

		QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT														");
        query.append("		y.part_no PARTNO										");
        query.append("		,y.description+', '+y.pt_size PARTDESC					");
        query.append("		,CONVERT(VARCHAR, x.use_qty) PARTUSEQTY					");
        query.append("FROM TAWOPARTS x, TAPARTS y									");
        query.append("WHERE x.comp_no = y.comp_no									");
        query.append("  AND x.part_id = y.part_id									");
        query.append("  AND x.comp_no = '"+workPmListHInsResultMstrCommonDTO.getCompNo()+"'	");
        query.append("  AND x.wkor_id = "+id+"										");
        query.append("UNION ALL														");
        query.append("SELECT '','',''												");

		return getJdbcTemplate().queryForList(query.toString());
	}*/
    
    /**
     * 리포트 검사항목
     * @author kim21017
     * @version $Id: MaWoResultMstrListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param workPmListHInsResultMstrCommonDTO
     * @return
     */
    /*public List findReportWoPointList(String id, WorkPmListHInsResultMstrCommonDTO workPmListHInsResultMstrCommonDTO ) {

		QuerySqlBuffer query = new QuerySqlBuffer();
		String lang = workPmListHInsResultMstrCommonDTO.getUserLang();

        query.append("SELECT CONVERT(VARCHAR, y.step_num) AS POSEQNO,									");
        query.append("		(SELECT description															");
        query.append("		  FROM TAEQASMB																");
        query.append("		  WHERE comp_no = x.comp_no													");
        query.append("		  AND eqasmb_id = y.eqasmb_id)+'/'+											");
        query.append("		y.check_point AS POCHECKPOINT,												");
        query.append("		y.check_method+'/'+y.fit_basis AS POFITBASIS,								");
        query.append("		dbo.SFACODE_TO_DESC(y.check_type,'CHECK_TYPE','SYS',x.comp_no,'"+lang+"') AS POCHECKTYPE,		");
        query.append("		CONVERT(VARCHAR, y.check_min)+'/'+CONVERT(VARCHAR, y.check_basis_val)+'/'+CONVERT(VARCHAR, y.check_max)+'('+y.uom+')' AS POUOM,	");
        query.append("		CASE z.wo_status WHEN 'C' THEN												");
        query.append("		dbo.SFACODE_TO_DESC(x.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS',x.comp_no,'"+lang+"')	");
        query.append("		ELSE '' END +'' AS POSTATUS,												");
        query.append("		CASE z.wo_status WHEN 'C' THEN CONVERT(VARCHAR, x.result_value) ELSE '' END +'' AS POVALUE		");
        query.append("FROM TAWOPOINT x, TAPMPOINT y, TAWORKORDER z										");
        query.append("WHERE x.comp_no = y.comp_no														");
        query.append("AND x.comp_no = z.comp_no															");
        query.append("AND x.wkor_id = z.wkor_id															");
        query.append("	AND x.pm_point_id = y.pm_point_id												");
        query.getAndQuery("x.wkor_id", id);
        query.getAndQuery("x.comp_no", workPmListHInsResultMstrCommonDTO.getCompNo());
        query.append("UNION ALL																			");
        query.append("SELECT '','','','','','',''														");

		return getJdbcTemplate().queryForList(query.toString());
	}*/
    /**
     * 리포트 작업설비항목
     * @author kim21017
     * @version $Id: MaWoResultMstrListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param workPmListHInsResultMstrCommonDTO
     * @return
     */
    /*public List findReportWoEqList(String id, WorkPmListHInsResultMstrCommonDTO workPmListHInsResultMstrCommonDTO ) {

		QuerySqlBuffer query = new QuerySqlBuffer();


		query.append("SELECT (SELECT item_no 								");
        query.append("			FROM TAEQUIPMENT 							");
        query.append("			WHERE comp_no = x.comp_no					");
        query.append("			AND   equip_id = x.equip_id )  ITEMNUMBER	");
        query.append("		,(SELECT description 							");
        query.append("			FROM TAEQUIPMENT 							");
        query.append("			WHERE comp_no = x.comp_no					");
        query.append("			AND   equip_id = x.equip_id )  ITEMDESC		");
        query.append("FROM TAWOEQUIP x										");
        query.append("WHERE 1=1												");
        query.getAndQuery("x.wkor_id", id);
        query.getAndQuery("x.comp_no", workPmListHInsResultMstrCommonDTO.getCompNo());

		return getJdbcTemplate().queryForList(query.toString());
	}*/
    
    /**
     * 리포트 작업필수검사항목
     * @author kim21017
     * @version $Id: MaWoResultMstrListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param workPmListHInsResultMstrCommonDTO
     * @return
     */
    /*public List findReportWoStPointList(String id, WorkPmListHInsResultMstrCommonDTO workPmListHInsResultMstrCommonDTO ) {

		QuerySqlBuffer query = new QuerySqlBuffer();
		String lang = workPmListHInsResultMstrCommonDTO.getUserLang();

		query.append("SELECT CONVERT(VARCHAR, y.step_num) AS STSEQNO,									");
        query.append("		(SELECT description															");
        query.append("		  FROM TAEQASMB																");
        query.append("		  WHERE comp_no = x.comp_no													");
        query.append("		  AND eqasmb_id = y.eqasmb_id)+'/'+											");
        query.append("		y.check_point AS STCHECKPOINT,												");
        query.append("		y.check_method+'/'+y.fit_basis AS STFITBASIS,								");
        query.append("		dbo.SFACODE_TO_DESC(y.check_type,'CHECK_TYPE','SYS',x.comp_no,'"+lang+"') AS STCHECKTYPE,		");
        query.append("		CONVERT(VARCHAR, y.check_min)+'/'+CONVERT(VARCHAR, y.check_basis_val)+'/'+CONVERT(VARCHAR, y.check_max)+'('+y.uom+')' AS STUOM,	");
        query.append("		CASE z.wo_status WHEN 'C' THEN												");
        query.append("		dbo.SFACODE_TO_DESC(x.st_point_rslt_status,'ST_POINT_RSLT_STATUS','SYS',x.comp_no,'"+lang+"')	");
        query.append("		ELSE '' END +'' AS STSTATUS,												");
        query.append("		CASE z.wo_status WHEN 'C' THEN CONVERT(VARCHAR, x.result_value) ELSE '' END+'' AS STVALUE		");
        query.append("FROM TAWOSTPOINT x, TASTWRKPOINT y, TAWORKORDER z									");
        query.append("WHERE x.comp_no = y.comp_no														");
        query.append("AND x.comp_no = z.comp_no															");
        query.append("AND x.wkor_id = z.wkor_id															");
        query.append("	AND x.stwrk_point_id = y.stwrk_point_id											");
        query.getAndQuery("x.wkor_id", id);
        query.getAndQuery("x.comp_no", workPmListHInsResultMstrCommonDTO.getCompNo());
        query.append("UNION ALL																			");
        query.append("SELECT '','','','','','',''														");

		return getJdbcTemplate().queryForList(query.toString());
	}
    */
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: WorkPmListHInsResultMstrListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmListHInsResultMstrCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(WorkPmListHInsResultMstrCommonDTO workPmListHInsResultMstrCommonDTO, User user)
    {        
    	String lang = user.getLangId();
    	
        QuerySqlBuffer query = new QuerySqlBuffer();
        String startDate = workPmListHInsResultMstrCommonDTO.getFilterStartDate();
        String endDate = workPmListHInsResultMstrCommonDTO.getFilterEndDate();
        String compNo  =workPmListHInsResultMstrCommonDTO.getCompNo();

        if(!"".equals(workPmListHInsResultMstrCommonDTO.getPmInsHListId())){
            query.getAndQuery("x.pminshlist_id", workPmListHInsResultMstrCommonDTO.getPmInsHListId());
            return query.toString();
        }
        
        //결과#   //보류. No 컬럼이 필요해보임.
        //query.getAndQuery("x.pmInsHlist_id", workPmListHInsResultMstrCommonDTO.getUgmListNo());
        
        //작업명
        query.getLikeQuery("(SELECT description FROM TAPMLST WHERE pm_id = x.pm_id)", workPmListHInsResultMstrCommonDTO.getFilterWkOrDesc());
        
        //작업일자
        query.getAndDateQuery("x.wkor_date", startDate, endDate);
        
        // 설비 (ID/DESC)
        if(!"".equals(workPmListHInsResultMstrCommonDTO.getFilterEquipDesc()) && !"".equals(workPmListHInsResultMstrCommonDTO.getFilterEquipId()))
        {
            query.getAndQuery("x.equip_id", workPmListHInsResultMstrCommonDTO.getFilterEquipId());
        }
        else if(!"".equals(workPmListHInsResultMstrCommonDTO.getFilterEquipDesc()))
        {
            query.append("AND x.equip_id IN (SELECT a.equip_id       ");
            query.append("                      FROM TAEQUIPMENT a   ");
            query.append("                      WHERE 1=1            ");
            query.getLikeQuery("a.description", workPmListHInsResultMstrCommonDTO.getFilterEquipDesc());
            query.append("                   )                       ");
        }
        
        //부서
        query.getDeptLevelQuery("x.dept_id", workPmListHInsResultMstrCommonDTO.getFilterDeptId(), workPmListHInsResultMstrCommonDTO.getFilterDeptDesc(), compNo);
        
        //담당자
        query.getCodeLikeQuery("x.emp_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = x.emp_id AND a.comp_no='"+compNo+"')", 
                workPmListHInsResultMstrCommonDTO.getFilterEmpId(), workPmListHInsResultMstrCommonDTO.getFilterEmpDesc());
        
        //법정설비
        if(!"".equals(workPmListHInsResultMstrCommonDTO.getFilterIsLawEq())){
            //query.getAndQuery("(SELECT is_law_eq FROM TAEQUIPMENT b WHERE  b.equip_id = x.equip_id)", workPmListHInsResultMstrCommonDTO.getFilterIsLawEqId());
            query.getLikeQuery("(SELECT is_law_eq FROM TAEQUIPMENT b WHERE  b.equip_id = x.equip_id)", workPmListHInsResultMstrCommonDTO.getFilterIsLawEq());
        }
        
        //관리자(정)
        if(!"".equals(workPmListHInsResultMstrCommonDTO.getFilterMainMngId())||!"".equals(workPmListHInsResultMstrCommonDTO.getFilterMainMngName())){
            query.append("AND x.pm_id IN (SELECT pm_id                        ");
            query.append("                  FROM TAWOEQUIP a, TAEQUIPMENT b   ");
            query.append("                  WHERE a.comp_no = b.comp_no       ");
            query.append("                  AND   a.equip_id = b.equip_id     ");
            query.getStringEqualQuery("a.comp_no", compNo);
            query.getCodeLikeQuery("b.main_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = b.main_mng_id AND a.comp_no='"+compNo+"')", 
                    workPmListHInsResultMstrCommonDTO.getFilterMainMngId(), workPmListHInsResultMstrCommonDTO.getFilterMainMngName());
            query.append("                  )                                 ");
        }
        //관리자(부)
        if(!"".equals(workPmListHInsResultMstrCommonDTO.getFilterSubMngId())||!"".equals(workPmListHInsResultMstrCommonDTO.getFilterSubMngName())){
            query.append("AND x.pm_id IN (SELECT pm_id                        ");
            query.append("                  FROM TAWOEQUIP a, TAEQUIPMENT b   ");
            query.append("                  WHERE a.comp_no = b.comp_no       ");
            query.append("                  AND   a.equip_id = b.equip_id     ");
            query.getStringEqualQuery("a.comp_no", compNo);
            query.getCodeLikeQuery("b.sub_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = b.sub_mng_id AND a.comp_no='"+compNo+"')", 
                    workPmListHInsResultMstrCommonDTO.getFilterSubMngId(), workPmListHInsResultMstrCommonDTO.getFilterSubMngName());
            query.append("                  )                                       ");
        }
        
        //작업형태
        query.getSysCdQuery("x.pm_type", workPmListHInsResultMstrCommonDTO.getFilterPmTypeId(), workPmListHInsResultMstrCommonDTO.getFilterPmTypeDesc(), "x.wo_type||'_TYPE'", compNo,user.getLangId());
        
        //WO상태
        //query.getSysCdQuery("x.wo_status", workPmListHInsResultMstrCommonDTO.getFilterWoStatus(), workPmListHInsResultMstrCommonDTO.getFilterWoStatusDesc(), "WO_STATUS", compNo,user.getLangId());
        //상태
        //query.getSysCdQuery("x.wo_status", workPmListHInsResultMstrCommonDTO.getFilterWoStatus(), workPmListHInsResultMstrCommonDTO.getFilterWoStatusDesc(), "WO_STATUS", compNo,user.getLangId());
        
        if(!"".equals(workPmListHInsResultMstrCommonDTO.getFilterWoStatus())||!"".equals(workPmListHInsResultMstrCommonDTO.getFilterWoStatusDesc())){
            query.append("AND x.pm_id IN (SELECT pm_id                      ");
            query.append("                  FROM TAWORKORDER a              ");
            query.append("                  WHERE 1=1                       ");
            query.getStringEqualQuery("a.comp_no", compNo);
            query.getAndQuery("a.wo_status", workPmListHInsResultMstrCommonDTO.getFilterWoStatus());
            query.append("                  )                               ");
        }
        
        //예방작업번호
        //query.getAndQuery("x.wo_no", workPmListHInsResultMstrCommonDTO.getFilterWoNo());
        
        if(!"".equals(workPmListHInsResultMstrCommonDTO.getFilterPmNo())){
            query.append("AND x.pm_id IN (SELECT pm_id                      ");
            query.append("                  FROM TAPMLST a                  ");
            query.append("                  WHERE 1=1                       ");
            query.getStringEqualQuery("a.comp_no", compNo);
            query.getAndQuery("a.pm_no", workPmListHInsResultMstrCommonDTO.getFilterPmNo());
            query.append("                  )                               ");
        }

        //작업그룹
        if(!"".equals(workPmListHInsResultMstrCommonDTO.getFilterWkCtrDesc()) && !"".equals(workPmListHInsResultMstrCommonDTO.getFilterWkCtrId()))
        {
            query.getAndQuery("x.wkctr_id", workPmListHInsResultMstrCommonDTO.getFilterWkCtrId());
        }
        else if(!"".equals(workPmListHInsResultMstrCommonDTO.getFilterWkCtrDesc()))
        {
            query.append("AND x.wkctr_id IN (SELECT a.wkctr_id              ");
            query.append("                      FROM TAWKCTR a              ");
            query.append("                      WHERE comp_no = x.comp_no   ");
            query.getLikeQuery("a.description", workPmListHInsResultMstrCommonDTO.getFilterWkCtrDesc());
            query.append("                   )                              ");
        }

        //shift
        query.getSysCdQuery("x.shift_type", workPmListHInsResultMstrCommonDTO.getFilterShiftId(), workPmListHInsResultMstrCommonDTO.getFilterShiftDesc(), "SHIFT_TYPE", compNo,user.getLangId());
        //제외하고....
        if(!"".equals(workPmListHInsResultMstrCommonDTO.getNotPmTypeId())){
            query.append("AND x.pm_type  NOT IN ('"+workPmListHInsResultMstrCommonDTO.getNotPmTypeId()+"') ");
        }
        
        
        
        //설비유형
        if(!"".equals(workPmListHInsResultMstrCommonDTO.getFilterEqCtgTypeId())||!"".equals(workPmListHInsResultMstrCommonDTO.getFilterEqCtgTypeDesc())){
            query.append(" AND x.equip_id IN (SELECT equip_id               ");
            query.append("                    FROM TAEQUIPMENT a            ");
            query.append("                    WHERE 1=1                     ");
            query.getStringEqualQuery("a.comp_no", compNo);
            
            query.getSysCdQuery("a.eqctg_type", workPmListHInsResultMstrCommonDTO.getFilterEqCtgTypeId(), workPmListHInsResultMstrCommonDTO.getFilterEqCtgTypeDesc(), "EQCTG_TYPE", compNo,user.getLangId());
            query.append("                  )                               ");
        }
        
        return query.toString();
    }

    public String findTotalCount(WorkPmListHInsResultMstrCommonDTO workPmListHInsResultMstrCommonDTO,User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = workPmListHInsResultMstrCommonDTO.getCompNo();
        String woType=workPmListHInsResultMstrCommonDTO.getFilterWoTypeDesc();
        
        query.append("SELECT                                                    ");
        query.append("       COUNT(1)                                           ");
        query.append("FROM   TAPMINSHLIST x                                        ");
        query.append("WHERE  1=1                                                ");
        query.append(this.getWhere(workPmListHInsResultMstrCommonDTO,user));
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QuerySqlBuffer.listToString(resultList);
    }

	
	/*@Override
	public List findReportWoListLabel(String string, WorkPmListHInsResultMstrCommonDTO workPmListHInsResultMstrCommonDTO) {
		QuerySqlBuffer query = new QuerySqlBuffer();
		String lang = workPmListHInsResultMstrCommonDTO.getUserLang();

        query.append("SELECT																	");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woResultReport' AND key_type='LABEL') woResultReport,		");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='number' AND key_type='LABEL') num,							");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woDate' AND key_type='LABEL') workDate,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woEquip' AND key_type='LABEL') woEquip,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='equipNo' AND key_type='LABEL') equipNo,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='costTime' AND key_type='LABEL') costTime,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='checkPoint' AND key_type='LABEL') checkPoint,				");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woName' AND key_type='LABEL') woName,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='equipName' AND key_type='LABEL') equipName,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='eqLocName' AND key_type='LABEL') equipLoc,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woType' AND key_type='LABEL') woType,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='pmType' AND key_type='LABEL') pmType,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='action' AND key_type='LABEL') action,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woRemark' AND key_type='LABEL') woRemark,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woCraft' AND key_type='LABEL') workCraft,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='empNumber' AND key_type='LABEL') empNumber,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='name' AND key_type='LABEL') empName,							");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='costTime' AND key_type='LABEL') costTime2,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='remark' AND key_type='LABEL') remark,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='insertPart' AND key_type='LABEL') insertPart,				");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='partNo' AND key_type='LABEL') partNumber,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='partNameSize' AND key_type='LABEL') partNameSize,			");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='useQty' AND key_type='LABEL') useQty,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='seqNo' AND key_type='LABEL') seqNo,							");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='asmbInspect' AND key_type='LABEL') asmbInspect,				");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='checkMethod' AND key_type='LABEL') checkMethod,				");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='fitBasis' AND key_type='LABEL') fitBasis,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='checkType' AND key_type='LABEL') checkType,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='pmPointRsltStatus' AND key_type='LABEL') pmPointRsltStatus,	");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='dept' AND key_type='LABEL') dept,							");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='manager' AND key_type='LABEL') manager,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='reason' AND key_type='LABEL') reason,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='startDate' AND key_type='LABEL') startDate,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='endDate' AND key_type='LABEL') endDate,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='endDate' AND key_type='LABEL') endDate,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='checkValUom' AND key_type='LABEL') checkValUom,				");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='pmPoint' AND key_type='LABEL') pmPoint,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='resultVal' AND key_type='LABEL') resultVal					");

		return getJdbcTemplate().queryForList(query.toString());
	}
*/
}