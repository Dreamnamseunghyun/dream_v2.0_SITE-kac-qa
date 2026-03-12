package dream.work.pm.list.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.work.pm.list.dao.WorkPmiDInsListDAO;
import dream.work.pm.list.dto.WorkPmiDInsCommonDTO;

/**
 * 일상점검목록 dao
 * @author  youngjoo38
 * @version $Id: workPmiDInsListDAO.java,v 1.0 2015/12/02 09:14:12 youngjoo38 Exp $
 * @since   1.0
 * @spring.bean id="workPmiDInsListDAOTarget"
 * @spring.txbn id="workPmiDInsListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkPmiDInsListDAOSqlImpl extends BaseJdbcDaoSupportSql implements WorkPmiDInsListDAO
{
    /**
     * grid find
     * @author  youngjoo38
     * @version $Id: workPmiDInsCommonDTO.java,v 1.0 2015/12/02 09:14:12 youngjoo38 Exp $
     * @since   1.0
     * 
     * @param workPmiDInsCommonDTO
     * @return List
     */
    public List findList(WorkPmiDInsCommonDTO workPmiDInsCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                                                                ");
        query.append("        ''                                                            seqNo           ");
        query.append("      , ''                                                            isDelCheck      ");
        query.append("      , x.pmInsDlist_id                                               pmInsDListId    ");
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
        
        query.append(this.getWhere(workPmiDInsCommonDTO,user));
        query.getOrderByQuery("4 DESC", workPmiDInsCommonDTO.getOrderBy(), workPmiDInsCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(workPmiDInsCommonDTO.getIsLoadMaxCount(), workPmiDInsCommonDTO.getFirstRow()));
    }
    
    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id: workPmiDInsListDAO.java,v 1.0 2017/08/22 15:20:12 youngjoo38 Exp $
     * @since   1.0
     * 
     * @param workPmiDInsCommonDTO
     * @return
     * @throws Exception
     */
    public int deleteList(String id, User user) throws Exception
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("DELETE FROM TAPMINSHLIST   ");
        query.append("WHERE pmInsDlist_id = ?    ");
        query.append("  AND comp_no = ?         ");
        
        Object[] objects = new Object[] {   
                id
                ,user.getCompNo()
        };
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
    
    
    /**
     * delete
     * @author youngjoo38
     * @version $Id: WorkPmiDInsListDAO.java,v 1.0 20155/12/02 08:25:47 youngjoo38 Exp $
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
     * @author youngjoo38
     * @version $Id: WorkPmiDInsListDAO.java,v 1.0 20155/12/02 08:25:47 youngjoo38 Exp $
     * @since   1.0
     * 
     * @param id
     * @param workPmiDInsCommonDTO
     * @return
     */
    /*public List findReportWoList(String id, WorkPmiDInsCommonDTO workPmiDInsCommonDTO ) {

		QuerySqlBuffer query = new QuerySqlBuffer();
		String lang = workPmiDInsCommonDTO.getUserLang();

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
        query.append("WHERE x.comp_no = '"+workPmiDInsCommonDTO.getCompNo()+"'				");
        query.append("  AND x.wkor_id = "+id+"													");

		return getJdbcTemplate().queryForList(query.toString());
	}*/

    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id: WorkPmiDInsListDAO.java,v 1.0 2015/12/02 09:14:12 youngjoo38 Exp $
     * @since   1.0
     * 
     * @param workPmiDInsCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(WorkPmiDInsCommonDTO workPmiDInsCommonDTO, User user)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        String lang = user.getLangId();
        
        String startDate = workPmiDInsCommonDTO.getFilterStartDate();
        String endDate = workPmiDInsCommonDTO.getFilterEndDate();
        String compNo  = user.getCompNo();
        
        if(!"".equals(workPmiDInsCommonDTO.getPmInsDListId())){
            query.getAndQuery("x.pminsdlist_id", workPmiDInsCommonDTO.getPmInsDListId());
            return query.toString();
        }

        //결과#  
        query.getAndQuery("(SELECT a.pm_no FROM TAPMLST a where a.pm_id = x.pm_id)", workPmiDInsCommonDTO.getPmInsDListNo());
        
        //작업명
        query.getLikeQuery("x.description", workPmiDInsCommonDTO.getFilterWkOrDesc());
        
        //작업일자
        query.getAndDateQuery("x.wkor_date", startDate, endDate);
        
        // 설비 (ID/DESC)
        if(!"".equals(workPmiDInsCommonDTO.getFilterEquipDesc()) && !"".equals(workPmiDInsCommonDTO.getFilterEquipId()))
        {
            query.getAndQuery("x.equip_id", workPmiDInsCommonDTO.getFilterEquipId());
        }
        else if(!"".equals(workPmiDInsCommonDTO.getFilterEquipDesc()))
        {
            query.append("AND x.equip_id IN (SELECT a.equip_id       ");
            query.append("                      FROM TAEQUIPMENT a   ");
            query.append("                      WHERE 1=1            ");
            query.getLikeQuery("a.description", workPmiDInsCommonDTO.getFilterEquipDesc());
            query.append("                   )                       ");
        }
        
        //부서
        query.getDeptLevelQuery("x.dept_id", workPmiDInsCommonDTO.getFilterDeptId(), workPmiDInsCommonDTO.getFilterDeptDesc(), compNo);
        
        //담당자
        query.getCodeLikeQuery("x.emp_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = x.emp_id AND a.comp_no='"+compNo+"')", 
                workPmiDInsCommonDTO.getFilterEmpId(), workPmiDInsCommonDTO.getFilterEmpDesc());
        
        //법정설비
        if(!"".equals(workPmiDInsCommonDTO.getFilterIsLawEq())){
            query.getLikeQuery("(SELECT is_law_eq FROM TAEQUIPMENT b WHERE  b.equip_id = x.equip_id)", workPmiDInsCommonDTO.getFilterIsLawEq());
        }
        
        //관리자(정)
        if(!"".equals(workPmiDInsCommonDTO.getFilterMainMngId())||!"".equals(workPmiDInsCommonDTO.getFilterMainMngName())){
            query.append("AND x.pm_id IN (SELECT pm_id                        ");
            query.append("                  FROM TAWOEQUIP a, TAEQUIPMENT b   ");
            query.append("                  WHERE a.comp_no = b.comp_no       ");
            query.append("                  AND   a.equip_id = b.equip_id     ");
            query.getStringEqualQuery("a.comp_no", compNo);
            query.getCodeLikeQuery("b.main_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = b.main_mng_id AND a.comp_no='"+compNo+"')", 
                    workPmiDInsCommonDTO.getFilterMainMngId(), workPmiDInsCommonDTO.getFilterMainMngName());
            query.append("                  )                                 ");
        }
        //관리자(부)
        if(!"".equals(workPmiDInsCommonDTO.getFilterSubMngId())||!"".equals(workPmiDInsCommonDTO.getFilterSubMngName())){
            query.append("AND x.pm_id IN (SELECT pm_id                        ");
            query.append("                  FROM TAWOEQUIP a, TAEQUIPMENT b   ");
            query.append("                  WHERE a.comp_no = b.comp_no       ");
            query.append("                  AND   a.equip_id = b.equip_id     ");
            query.getStringEqualQuery("a.comp_no", compNo);
            query.getCodeLikeQuery("b.sub_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = b.sub_mng_id AND a.comp_no='"+compNo+"')", 
                    workPmiDInsCommonDTO.getFilterSubMngId(), workPmiDInsCommonDTO.getFilterSubMngName());
            query.append("                  )                                       ");
        }
        
        //작업형태
        query.getSysCdQuery("x.pm_type", workPmiDInsCommonDTO.getFilterPmTypeId(), workPmiDInsCommonDTO.getFilterPmTypeDesc(), "x.wo_type||'_TYPE'", compNo,user.getLangId());
        
        if(!"".equals(workPmiDInsCommonDTO.getFilterSchedStatusId())||!"".equals(workPmiDInsCommonDTO.getFilterSchedStatusDesc())){
            query.getAndQuery("x.pmsched_status", workPmiDInsCommonDTO.getFilterSchedStatusId());
        }
        
        //예방작업번호
        if(!"".equals(workPmiDInsCommonDTO.getFilterPmNo())){
            query.append("AND x.pm_id IN (SELECT pm_id                      ");
            query.append("                  FROM TAPMLST a                  ");
            query.append("                  WHERE 1=1                       ");
            query.getStringEqualQuery("a.comp_no", compNo);
            query.getAndQuery("a.pm_no", workPmiDInsCommonDTO.getFilterPmNo());
            query.append("                  )                               ");
        }

        //작업그룹
        if(!"".equals(workPmiDInsCommonDTO.getFilterWkCtrDesc()) && !"".equals(workPmiDInsCommonDTO.getFilterWkCtrId()))
        {
            query.getAndQuery("x.wkctr_id", workPmiDInsCommonDTO.getFilterWkCtrId());
        }
        else if(!"".equals(workPmiDInsCommonDTO.getFilterWkCtrDesc()))
        {
            query.append("AND x.wkctr_id IN (SELECT a.wkctr_id              ");
            query.append("                      FROM TAWKCTR a              ");
            query.append("                      WHERE comp_no = x.comp_no   ");
            query.getLikeQuery("a.description", workPmiDInsCommonDTO.getFilterWkCtrDesc());
            query.append("                   )                              ");
        }

        //shift
        query.getSysCdQuery("x.shift_type", workPmiDInsCommonDTO.getFilterShiftId(), workPmiDInsCommonDTO.getFilterShiftDesc(), "SHIFT_TYPE", compNo,user.getLangId());
        //제외하고....
        if(!"".equals(workPmiDInsCommonDTO.getNotPmTypeId())){
            query.append("AND x.pm_type  NOT IN ('"+workPmiDInsCommonDTO.getNotPmTypeId()+"') ");
        }
        
        
        
        //설비유형
        if(!"".equals(workPmiDInsCommonDTO.getFilterEqCtgTypeId())||!"".equals(workPmiDInsCommonDTO.getFilterEqCtgTypeDesc())){
            query.append(" AND x.equip_id IN (SELECT equip_id               ");
            query.append("                    FROM TAEQUIPMENT a            ");
            query.append("                    WHERE 1=1                     ");
            query.getStringEqualQuery("a.comp_no", compNo);
            
            query.getSysCdQuery("a.eqctg_type", workPmiDInsCommonDTO.getFilterEqCtgTypeId(), workPmiDInsCommonDTO.getFilterEqCtgTypeDesc(), "EQCTG_TYPE", compNo,user.getLangId());
            query.append("                  )                               ");
        }
        
        
        return query.toString();
    }

    public String findTotalCount(WorkPmiDInsCommonDTO workPmiDInsCommonDTO,User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = workPmiDInsCommonDTO.getCompNo();
        String woType=workPmiDInsCommonDTO.getFilterWoTypeDesc();
        
        query.append("SELECT                                                    ");
        query.append("       COUNT(1)                                           ");
        query.append("FROM   TAPMINSHLIST x                                        ");
        query.append("WHERE  1=1                                                ");
        query.append(this.getWhere(workPmiDInsCommonDTO,user));
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QuerySqlBuffer.listToString(resultList);
    }

    @Override
    public List pmCklistExcelExport(String selectId, String compNo) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public List getPmCklistHeader(String[] id, int[] width, String[] value) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public List pmCkresultExcelExport(WorkPmiDInsCommonDTO workPmiDInsCommonDTO, User user) {
        // TODO Auto-generated method stub
        return null;
    }

}