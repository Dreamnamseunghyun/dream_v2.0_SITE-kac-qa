package dream.work.pm.list.dao.sqlImpl;

import java.util.List;

import org.apache.commons.collections.map.ListOrderedMap;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;
import dream.work.pm.list.dao.WorkPmiDInsDetailDAO;
import dream.work.pm.list.dto.WorkPmiDInsCommonDTO;
import dream.work.pm.list.dto.WorkPmiDInsDetailDTO;

/**
 * 일상점검목록 - 상세 dao
 * 
 * @author youngjoo38
 * @version $Id: WorkPmiDInsDetailDAO.java,v 1.0 2015/12/02 08:25:47 youngjoo38 Exp $
 * @since 1.0
 * @spring.bean id="workPmiDInsDetailDAOTarget"
 * @spring.txbn id="workPmiDInsDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkPmiDInsDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements WorkPmiDInsDetailDAO
{
    /**
     * detail find
     * @author youngjoo38
     * @version $Id: WorkPmiDInsDetailDAO.java,v 1.0 20155/12/02 08:25:47 youngjoo38 Exp $
     * @since   1.0
     * 
     * @param workPmiDInsCommonDTO
     * @return
     */
    public WorkPmiDInsDetailDTO findDetail(WorkPmiDInsCommonDTO workPmiDInsCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                                                                ");
        query.append("        ''                                                            seqNo           ");
        query.append("      , ''                                                            isDelCheck      ");
        query.append("      , x.pmInsDlist_id                                               pmInsDListId    ");
        query.append("      , x.description                                                 description     ");
        query.append("      , x.wkor_date                                                   wkorDate        ");
        query.append("      , x.eqruntime                                                   operatingTime   ");
        query.append("      , x.equip_id                                                    equipId         ");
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
        query.append("       , x.shift_type                                                 shiftTypeId     ");
        query.append("       , SFACODE_TO_DESC(x.shift_type,'SHIFT_TYPE','SYS','','"+user.getLangId()+"')    shiftTypeDesc       ");
        query.append("       , x.wo_type                                                     woTypeId       ");
        query.append("       , SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','','"+user.getLangId()+"')          woTypeDesc      ");
        query.append("       , x.pm_type                                                     pmTypeId       ");
        query.append("       , SFACODE_TO_DESC(x.pm_type,'PMI_TYPE','SYS','','"+user.getLangId()+"')          pmTypeDesc      ");
        query.append("       , x.work_time                                                   workTime       ");
        query.append("       , TO_CHAR(TO_DATE(x.start_time,'hh24mi'),'hh24:mi')             startTime      ");
        query.append("       , TO_CHAR(TO_DATE(x.end_time,'hh24mi'),'hh24:mi')               endTime        ");
        query.append("       , emp_id                                                        empId          ");
        query.append("       , (SELECT emp_name                                                             ");
        query.append("          FROM TAEMP                                                                  ");
        query.append("          WHERE comp_no = x.comp_no                                                   ");
        query.append("             AND emp_id = x.emp_id)                                    empDesc        ");
        query.append("       , (SELECT param1 FROM TACDSYSD WHERE list_Type= x.wo_type||'_TYPE' AND cdsysd_no=x.pm_type) param ");
        query.append("       , (SELECT eqctg_type                                                           ");
        query.append("          FROM TAEQUIPMENT                                                            ");
        query.append("          WHERE equip_id = x.equip_id)                                 eqctgTypeId    ");
        query.append("       , (SELECT SFACODE_TO_DESC(eqctg_type,'EQCTG_TYPE','SYS','','"+user.getLangId()+"')  eqctgTypeDesc  ");
        query.append("          FROM TAEQUIPMENT                                                            ");
        query.append("          WHERE equip_id = x.equip_id)                                 eqctgType      ");
        query.append("       , (SELECT description                                                          ");
        query.append("          FROM TAPMLST                                                                ");
        query.append("          WHERE pm_id = x.pm_id)                                       pmDesc         ");
        query.append("       , start_date                                                    startDate      ");
        query.append("       , end_date                                                      endDate        ");
        query.append("       , measure_time                                                  measureTime    ");
        query.append("       , close_id                                                      closeById      ");
        query.append("       , (SELECT emp_name                                                             ");
        query.append("          FROM TAEMP                                                                  ");
        query.append("          WHERE comp_no = x.comp_no                                                   ");
        query.append("             AND emp_id = x.close_id)                                  closeBy        ");
        query.append("       , remark                                                        remark         ");
        query.append("       , x.pmsched_status                                              schedStatusId  ");
        query.append("       , SFACODE_TO_DESC(x.pmsched_status,'PMINSDLIST_STATUS','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')    schedStatusDesc     ");
        query.append("       , pm_id                                                         pmId           ");
        query.append("       , (SELECT pm_no                                                                ");
        query.append("          FROM TAPMLST                                                                ");
        query.append("          WHERE pm_id = x.pm_id)                                       pmInsDListNo           ");
        query.append("       , x.work_number                                                   workNumber     ");


        query.append("FROM TAPMINSDLIST x                                                                      ");
        query.append("WHERE  1=1                                                                            ");

        query.append("AND    x.comp_no    = ?                                                               ");
        query.append("AND    x.pmInsDlist_id    = ?                                                            ");
        
        Object[] objects = new Object[] {
                user.getCompNo()
              , workPmiDInsCommonDTO.getPmInsDListId()
        };
    
        WorkPmiDInsDetailDTO workPmiDInsDetailDTO = 
                (WorkPmiDInsDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new WorkPmiDInsDetailDTO()));
        
        return workPmiDInsDetailDTO;
    }
    /**
     * detail insert
     * @author youngjoo38
     * @version $Id: WorkPmiDInsDetailDAO.java,v 1.0 20155/12/02 08:25:47 youngjoo38 Exp $
     * @since   1.0
     * 
     * @param workPmiDInsDetailDTO
     * @return
     */
    public int insertDetail(WorkPmiDInsCommonDTO workPmiDInsCommonDTO, WorkPmiDInsDetailDTO workPmiDInsDetailDTO, User user)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	query.append("INSERT INTO TAPMINSDLIST                  ");
        query.append("    (                                     ");
        query.append("        comp_no       , pminsdlist_id     ");
        query.append("      , pm_id         , equip_id          ");
        query.append("      , wo_type       , description       ");
        query.append("      , pm_type       , wkor_date         "); // 작업종류
        query.append("      , shift_type    , pmsched_status    "); // 작업 교대조
        query.append("      , eqruntime     , start_date        "); // 운전시간
        query.append("      , start_time    , end_date          ");
        query.append("      , end_time      , work_time         "); // 작업시간(분)
        query.append("      , dept_id       , wkctr_id          ");
        query.append("      , emp_id        , close_id          ");
        query.append("      , close_date    , work_number       ");
        query.append("      , remark        , measure_time      ");
        query.append("    ) VALUES (                            ");
        query.append("          ?           , ?                 ");
        query.append("        , ?           , ?                 ");
        query.append("        , ?           , ?                 ");
        query.append("        , ?           , ?                 ");
        query.append("        , ?           , ?                 ");
        query.append("        , ?           , ?                 ");
        query.append("        , ?           , ?                 ");
        query.append("        , ?           , ?                 ");
        query.append("        , ?           , ?                 ");
        query.append("        , ?           , ?                 ");
        query.append("        , ?           , ?                 ");
        query.append("        , ?           , ?                 ");
        query.append("    )                                     ");

        Object[] objects = new Object[] {
                user.getCompNo()
              , workPmiDInsDetailDTO.getPmInsDListId()
              , workPmiDInsCommonDTO.getPopupPmId()
              , workPmiDInsDetailDTO.getEquipId()
              , "PMI"  
              , workPmiDInsDetailDTO.getDescription()
              , "DINS"  
              , workPmiDInsCommonDTO.getPopupWorkDate().replaceAll("-", "")
              , workPmiDInsDetailDTO.getShiftTypeId()
              , "P"
              , workPmiDInsDetailDTO.getOperatingTime()
              , workPmiDInsDetailDTO.getStartDate().replaceAll("-", "")
              , workPmiDInsDetailDTO.getStartTime().replace(":", "")
              , workPmiDInsDetailDTO.getEndDate().replaceAll("-", "")
              , workPmiDInsDetailDTO.getEndTime().replace(":", "")
              , workPmiDInsDetailDTO.getWorkTime() 
              , workPmiDInsDetailDTO.getDeptId()
              , workPmiDInsDetailDTO.getWkCtrId()
              , workPmiDInsDetailDTO.getEmpId()
              , workPmiDInsDetailDTO.getCloseById()
              , workPmiDInsDetailDTO.getCloseDate()
              , workPmiDInsDetailDTO.getWorkNumberId()
              , workPmiDInsDetailDTO.getRemark()
              , workPmiDInsDetailDTO.getMeasureTime() 
        };
        
        rtnValue =  getJdbcTemplate().update(query.toString(), objects);
        
    	return rtnValue;
    }
    /**
     * detail update
     * @author youngjoo38
     * @version $Id: WorkPmiDInsDetailDAO.java,v 1.0 20155/12/02 08:25:47 youngjoo38 Exp $
     * @since   1.0
     * 
     * @param workPmiDInsDetailDTO
     * @return
     */
    public int updateDetail(WorkPmiDInsDetailDTO workPmiDInsDetailDTO, User user)
    {   
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	query.append("UPDATE TAPMINSDLIST SET                        ");
        query.append("        comp_no    =?    , pminsdlist_id  =?   ");
        query.append("      , equip_id   =?                          ");
        query.append("      , wo_type    =?    , description    =?   ");
        query.append("      , pm_type    =?    , wkor_date      =?   ");
        query.append("      , shift_type =?                          "); 
        query.append("      , eqruntime  =?    , start_date     =?   ");
        query.append("      , start_time =?    , end_date       =?   ");
        query.append("      , end_time   =?    , work_time      =?   "); // 작업시간
        query.append("      , dept_id    =?    , wkctr_id       =?   ");
        query.append("      , emp_id     =?    , close_id       =?   ");
        query.append("      , close_date =?    , work_number    =?   ");
        query.append("      , remark     =?    , measure_time   =?   ");
        query.append("WHERE  comp_no             = ?                 ");
        query.append("  AND  pminsdlist_id       = ?                 ");
        
        Object[] objects = new Object[] {
                user.getCompNo()
                , workPmiDInsDetailDTO.getPmInsDListId()
                , workPmiDInsDetailDTO.getEquipId()
                , "PMI"  
                , workPmiDInsDetailDTO.getDescription()
                , "DINS"
                , workPmiDInsDetailDTO.getWkorDate().replaceAll("-", "")
                , workPmiDInsDetailDTO.getShiftTypeId()
                , workPmiDInsDetailDTO.getOperatingTime() 
                , workPmiDInsDetailDTO.getStartDate().replaceAll("-", "")
                , workPmiDInsDetailDTO.getStartTime().replace(":", "")
                , workPmiDInsDetailDTO.getEndDate().replaceAll("-", "")
                , workPmiDInsDetailDTO.getEndTime().replace(":", "")
                , workPmiDInsDetailDTO.getWorkTime() 
                , workPmiDInsDetailDTO.getDeptId()
                , workPmiDInsDetailDTO.getWkCtrId()
                , workPmiDInsDetailDTO.getEmpId()
                , workPmiDInsDetailDTO.getCloseById()
                , workPmiDInsDetailDTO.getCloseDate()
                , workPmiDInsDetailDTO.getWorkNumberId()
                , workPmiDInsDetailDTO.getRemark()
                , workPmiDInsDetailDTO.getMeasureTime()  
                
                , user.getCompNo()
                , workPmiDInsDetailDTO.getPmInsDListId()
        };
        
        rtnValue =  getJdbcTemplate().update(query.toString(), objects);
        
    	return rtnValue;
    }

    @Override
    public String checkList(
            WorkPmiDInsCommonDTO workPmiDInsCommonDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT                        ");
        query.append("       pminsdlist_id          ");
        query.append("FROM   TAPMINSDLIST a         ");
        query.append("WHERE  1 = 1                  ");
        query.getAndQuery("a.pminsdlist_id", workPmiDInsCommonDTO.getPmInsDListId()); // 점검기준ID
        query.getAndQuery("a.wkor_date", workPmiDInsCommonDTO.getPopupWorkDate()); // 작업일자

        List resultList = getJdbcTemplate().queryForList(query.toString());
        
        return QueryBuffer.listToString(resultList);
    }
    
    public String checkPoint(WorkPmiDInsDetailDTO workPmiDInsDetailDTO,User user) {

        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT NVL(val,0)                                             ");
        query.append("  FROM (SELECT TO_CHAR(SUM(DECODE(DECODE(y.check_type,'SEN',x.pm_point_rslt_status,'VAL',x.result_value),null,1,0))) val  ");
        query.append("          FROM TAPMINSDPOINT x RIGHT OUTER JOIN TAPMPOINT y   ");
        query.append("            ON x.comp_no = y.comp_no                          ");
        query.append("           AND x.pm_point_id = y.pm_point_id                  ");
        query.append("         WHERE 1=1                                            ");
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        query.getStringEqualQuery("x. pminsdlist_id", workPmiDInsDetailDTO.getPmInsDListId());
        query.append("        )                                                     ");
        
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
    
    /**
     * detail update
     * @author youngjoo38
     * @version $Id: workPmiDInsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmiDInsDetailDTO
     * @return
     */
    public int completeDetail(WorkPmiDInsDetailDTO workPmiDInsDetailDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        int rtnValue  = 0;
        
        query.append("UPDATE TAPMINSDLIST SET        ");
        query.append("  pmsched_status      = 'C',  ");
        query.append("  close_id            = ?,    ");
        query.append("  close_date          = to_char(sysdate,'yyyymmdd')   ");
        query.append("WHERE pminsdlist_id    = ?     ");
        query.append("  AND comp_no         = ?     ");
        
        Object[] objects = new Object[] {
                workPmiDInsDetailDTO.getCloseById(),
                workPmiDInsDetailDTO.getPmInsDListId(),
                workPmiDInsDetailDTO.getCompNo()
        };
        
        rtnValue = getJdbcTemplate().update(query.toString(), objects);
        
        return rtnValue;
    }
    
    
    /**
     * detail update
     * @author youngjoo38
     * @version $Id: WorkPmiDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmiDetailDTO
     * @return
     */
    public int completeSched(WorkPmiDInsDetailDTO workPmiDInsDetailDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        int rtnValue  = 0;
        
        query.append("UPDATE TAPMINSDSCHED SET       ");
        query.append("  pmsched_status      = 'C',  ");
        query.append("  actual_date         = ?,    ");
        query.append("  actual_time         = ?,    ");
        query.append("  check_by            = ?     ");
        query.append("WHERE pminsdlist_id    = ?     ");
        query.append("  AND comp_no         = ?     ");
        
        Object[] objects = new Object[] {
                workPmiDInsDetailDTO.getStartDate()
                ,workPmiDInsDetailDTO.getStartTime()
                ,workPmiDInsDetailDTO.getEmpId()
                ,workPmiDInsDetailDTO.getPmInsDListId()
                ,workPmiDInsDetailDTO.getCompNo()
        };
        
        rtnValue = getJdbcTemplate().update(query.toString(), objects);
        
        return rtnValue;
    }
    
    /**
     *  SP_PT_INSTOCK 프로시져 호출 
     * @author  youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param compNo
     * @param ptRecHistId
     * @return
     * @throws Exception
     */
    public int executePmUpdate(WorkPmiDInsDetailDTO workPmiDInsDetailDTO) throws Exception
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("begin                                                     ");
        query.append("SP_PM_UPDATE_LASTCPLT_DATE('"+workPmiDInsDetailDTO.getCompNo()+"', '"+workPmiDInsDetailDTO.getPmId()+"','"+workPmiDInsDetailDTO.getPmInsDSchedId()+"' );          ");
        query.append("end;                                                      ");
      
        this.getJdbcTemplate().execute(query.toString());
        
        return 0;
    }
    @Override
    public int completeDetailPoint(WorkPmiDInsDetailDTO workPmiDInsDetailDTO)
    {
        // TODO Auto-generated method stub
        return 0;
    }
    @Override
    public int cancelCompleteSched(WorkPmiDInsDetailDTO workPmiDInsDetailDTO, User user)
    {
        // TODO Auto-generated method stub
        return 0;
    }
    @Override
    public int cancelCompleteDetail(WorkPmiDInsDetailDTO workPmiDInsDetailDTO, User user)
    {
        // TODO Auto-generated method stub
        return 0;
    }
    @Override
    public int cancelCompleteDetailPoint(WorkPmiDInsDetailDTO workPmiDInsDetailDTO, User user)
    {
        // TODO Auto-generated method stub
        return 0;
    }
    @Override
    public String checkEqLoc(WorkPmiDInsDetailDTO workPmiDInsDetailDTO, User user)
    {
        // TODO Auto-generated method stub
        return null;
    }
	@Override
	public int insertDataChangeLog(String objectId, User user,
			String dataChangeLogId, String dataCudType, String procType,
			String procSubType, String changeReason) {
		// TODO Auto-generated method stub
		return 0;
	}
	@Override
	public List findDataMap(String objectKey, User user) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public List findDataDtlMap(String objectKey, User user) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public List findFieldLang(String fileName, User user) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public int insertDataChangeLogDtlHdr(String dataChangeLogId,
			String dataTitle, String fieldLocType, String fieldId,
			String fieldValue, String currantPage, String dtoName,
			String objectDtlId) {
		// TODO Auto-generated method stub
		return 0;
	}
	@Override
	public int insertDataChangeLogDtlPoint(String dataChangeLogId,
			String dataTitle, String fieldLocType, String fieldId,
			String fieldValue, String currantPage, String dtoName,
			String objectDtlId) {
		// TODO Auto-generated method stub
		return 0;
	}
    @Override
    public List<ListOrderedMap> valWorkResultApprStatus(
            WorkPmiDInsDetailDTO workPmiDInsDetailDTO, User user)
    {
        // TODO Auto-generated method stub
        return null;
    }
    
}