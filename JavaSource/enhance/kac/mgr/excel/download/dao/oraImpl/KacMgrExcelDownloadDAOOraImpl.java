package enhance.kac.mgr.excel.download.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.mgr.excel.download.dao.KacMgrExcelDownloadDAO;
import enhance.kac.mgr.excel.download.dto.KacMgrExcelDownloadDTO;

/**
 * 관리과학화자료다운로드 DAO
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 * @spring.bean id="kacMgrExcelDownloadDAOTarget"
 * @spring.txbn id="kacMgrExcelDownloadDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacMgrExcelDownloadDAOOraImpl extends BaseJdbcDaoSupportOra implements KacMgrExcelDownloadDAO
{
    /**
     * grid find
     * @author  youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param kacMgrExcelDownloadDTO
     * @return List
     */
    public List findBdeqList(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT            ");
        query.append("      ''                                           seqNo          ");
        query.append("      ,''                                          isDelCheck         ");
        query.append("      ,x.item_no                                   itemNo         ");
        query.append("      ,DECODE(x.eqctg_type,'MD','('||x.old_eq_no||')'||x.description,x.description) equipDesc         ");
        query.append("      ,(SELECT full_desc          ");
        query.append("          FROM TAEQLOC            ");
        query.append("         WHERE comp_no = x.comp_no            ");
        query.append("           AND eqloc_id = x.eqloc_id)              eqLocDesc          ");
        query.append("      ,(SELECT full_desc          ");
        query.append("          FROM TAEQCTG            ");
        query.append("         WHERE comp_no = x.comp_no            ");
        query.append("           AND eqctg_id = x.eqctg_id)              eqCtgDesc          ");
        query.append("      ,x.maker                                     maker          ");
        query.append("      ,x.model_no                                  modelNo            ");
        query.append("      ,x.setup_date                                setupDate          ");
        query.append("      ,x.as_name                                   asName         ");
        query.append("      ,x.ord_no                                    ordNo          ");
        query.append("      ,SFACODE_TO_DESC(x.plf_type,'PLF_TYPE','SYS','','"+user.getLangId()+"')  plfTypeDesc          ");
        query.append("      ,x.eqctg_type                                eqCtgType          ");
        query.append("      ,SFACODE_TO_DESC(x.eqctg_type,'EQCTG_TYPE','SYS','','"+user.getLangId()+"')  eqCtgTypeDesc            ");
        query.append("      ,SFACODE_TO_DESC(x.air_safety,'AIR_SAFETY','SYS','','"+user.getLangId()+"')   isLawEq         ");
        query.append("      ,(SELECT description            ");
        query.append("          FROM TADEPT         ");
        query.append("         WHERE comp_no = x.comp_no            ");
        query.append("           AND dept_id = x.dept_id)                deptDesc           ");
        query.append("      ,(SELECT emp_name           ");
        query.append("          FROM TAEMP          ");
        query.append("         WHERE comp_no = x.comp_no            ");
        query.append("           AND emp_id = x.main_mng_id)             mainMngName            ");
        query.append("      ,(SELECT emp_name           ");
        query.append("          FROM TAEMP          ");
        query.append("         WHERE comp_no = x.comp_no            ");
        query.append("           AND emp_id = x.sub_mng_id)              subMngName         ");
        query.append("      ,x.excel_no                                  excelNo            ");
        query.append("      ,x.remark           ");
        query.append("      ,SFACODE_TO_DESC(x.revision_status,'REVISION_STATUS','SYS','','"+user.getLangId()+"')    revisionStatus           ");
        query.append("      ,x.is_last_version                          isLastVersion           ");
        query.append("      ,SFACODE_TO_DESC(x.eq_status,'EQ_STATUS','SYS','','"+user.getLangId()+"') eqStatusDesc            ");
        query.append("      ,x.capacity                                 capacity            ");
        query.append("      ,x.util_capa                                utilCapa            ");
        query.append("      ,x.old_eq_no                                oldEqNo         ");
        query.append("      ,x.serial_no                                serialNo            ");
        query.append("      ,x.as_vendor                                asVendor            ");
        query.append("      ,x.as_phone                                 asPhone         ");
        query.append("      ,SFACODE_TO_DESC(x.eq_grade,'EQ_GRADE','SYS','','"+user.getLangId()+"')   eqGradeDesc         ");
        query.append("      ,SFACODE_TO_DESC(x.emg_grade,'EMG_GRADE','SYS','','"+user.getLangId()+"') emgGradeDesc            ");
        query.append("      ,SFACODE_TO_DESC(x.imp_grade,'IMP_GRADE','SYS','','"+user.getLangId()+"') impGradeDesc            ");
        query.append("      ,SFACODE_TO_DESC(x.eq_family,'EQ_FAMILY','SYS','','"+user.getLangId()+"') eqFamilyDesc            ");
        query.append("      ,y.is_radiost                               isRadiost           ");
        query.append("      ,y.radiost_type                             radiostType         ");
        query.append("      ,y.radiost_license_no                       radiostLicenseNo            ");
        query.append("      ,y.frequency            ");
        query.append("      ,y.channel          ");
        query.append("      ,y.use_year                                 useYear         ");
        query.append("      ,y.output           ");
        query.append("      ,y.call_sign                                callSign            ");
        query.append("      ,y.antenna_type                             antennaType         ");
        query.append("      ,y.wave_type                                waveType            ");
        query.append("      ,y.radiost_pm_date                          radiostPmDate           ");
        query.append("      ,y.radiost_insp_cycle                       radiostInspCycle            ");
        query.append("      ,y.radiost_val_period                       radiostValPeriod            ");
        query.append("      ,y.radiost_last_insp_date                   radiostLastInspDate         ");
        query.append("      ,y.radiost_insp_agency                      radiostInspAgency           ");
        query.append("      ,y.radiost_func                             radiostFunc         ");
        query.append("      ,y.is_fins                                  isFins          ");
        query.append("      ,y.fins_airport_desc                        finsAirportDesc         ");
        query.append("      ,y.airport_loc                              airportLoc          ");
        query.append("      ,y.eq_desc                                  eqDesc          ");
        query.append("      ,y.run_date                                 runDate         ");
        query.append("      ,y.first_adj_remark                         firstAdjRemark          ");
        query.append("      ,y.operinsp_pass_date                       operinspPassDate            ");
        query.append("      ,y.operinsp_remark                          operinspRemark          ");
        query.append("      ,y.latitude         ");
        query.append("      ,y.longitude            ");
        query.append("      ,y.altitude         ");
        query.append("      ,y.rwy_center_len                           rwyCenterLen            ");
        query.append("      ,y.rwy_end_len                              rwyEndLen           ");
        query.append("      ,y.len_from_airport                         lenFromAirport          ");
        query.append("      ,y.len_from_city                            lenFromCity         ");
        query.append("      ,y.maintenance_manager                      maintenanceManager          ");
        query.append("      ,y.maintenance_phone                        maintenancePhone            ");
        query.append("      ,y.radiost_desc                             radiostDesc         ");
        query.append("      ,y.radiost_freq                             radiostFreq         ");
        query.append("      ,y.cntreq_loc                               cntreqLoc           ");
        query.append("      ,y.notam            ");
        query.append("      ,y.eq_owner                                 eqOwner         ");
        query.append("      ,y.add_remark                               addRemark           ");
        query.append("      ,y.cre_date                                 creDate         ");
        query.append("      ,y.cre_by                                   creBy           ");
        query.append("      ,y.creuser_position                         creuserPosition         ");
        query.append("      ,(SELECT SUM(a.tot_maint_price)         ");
        query.append("          FROM TAEQPART a         ");
        query.append("         WHERE 1=1            ");
        query.append("           AND a.comp_no = x.comp_no          ");
        query.append("           AND a.equip_id = x.equip_id)           totMaintPrice           ");
        query.append("          ");
        query.append("FROM   TAEQUIPMENT x          ");
        query.append("                      LEFT OUTER JOIN TAEQNAVIGATION y ON x.comp_no = y.comp_no AND x.equip_id = y.equip_id           ");
        query.append("WHERE  1 = 1          ");
        query.append(this.getBdeqWhere(kacMgrExcelDownloadDTO, user));
        query.getOrderByQuery("x.item_no", kacMgrExcelDownloadDTO.getOrderBy(), kacMgrExcelDownloadDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(kacMgrExcelDownloadDTO.getIsLoadMaxCount(), kacMgrExcelDownloadDTO.getFirstRow()));
        
    }
    
	public String findBdeqTotalCount(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user) throws Exception 
	{
	    QueryBuffer query = new QueryBuffer();
	    
	    query.append("SELECT                           				");
	    query.append("       COUNT(1)                  				");
	    query.append("FROM   TAEQUIPMENT x          ");
	    query.append("                      LEFT OUTER JOIN TAEQNAVIGATION y ON x.comp_no = y.comp_no AND x.equip_id = y.equip_id           ");
	    query.append("WHERE 1=1 									");
	    query.append(this.getBdeqWhere(kacMgrExcelDownloadDTO, user));
	    
	    List resultList=  getJdbcTemplate().queryForList(query.toString());
	    return QueryBuffer.listToString(resultList);
	}


    /**
     * grid find
     * @author  youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param kacMgrExcelDownloadDTO
     * @return List
     */
    public List findPmimList(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT        ");
        query.append("        '' seqNo      ");
        query.append("        ,'' isDelCheck        ");
        query.append("        ,x.pm_no pmNo     ");
        query.append("        ,x.description        ");
        query.append("          ,(SELECT MAX(b.description)     ");
        query.append("            FROM TAPMEQUIP a, TAEQUIPMENT b       ");
        query.append("            WHERE a.comp_no = b.comp_no       ");
        query.append("                AND a.equip_id = b.equip_id       ");
        query.append("                AND a.pm_id = x.pm_id     ");
        query.append("                AND a.comp_no = x.comp_no  )                                     AS equipDesc     ");
        query.append("          ,(SELECT dd.full_desc       ");
        query.append("            FROM TAEQLOC dd       ");
        query.append("            WHERE 1=1     ");
        query.append("            AND   dd.comp_no = x.comp_no      ");
        query.append("            AND   dd.eqloc_id = x.eqloc_id)                                       AS eqlocDesc        ");
        query.append("            ,(SELECT      ");
        query.append("                    bb.description        ");
        query.append("              FROM  TACDSYSD bb       ");
        query.append("              WHERE 1=1       ");
        query.append("              AND   bb.list_type = 'AIRPORT_CODE'     ");
        query.append("              AND   bb.is_use = 'Y'       ");
        query.append("              AND   bb.cdsysd_no = (SELECT        ");
        query.append("                                          cc.airport_code     ");
        query.append("                                    FROM  TAEQLOC cc      ");
        query.append("                                    WHERE 1=1     ");
        query.append("                                    AND   cc.comp_no = x.comp_no      ");
        query.append("                                    AND   cc.eqloc_id = x.eqloc_id        ");
        query.append("                                   )      ");
        query.append("           ) AS airportDesc       ");
        query.append("        ,(SELECT      ");
        query.append("                aa.description        ");
        query.append("          FROM  TADEPT aa     ");
        query.append("          WHERE 1=1       ");
        query.append("          AND   aa.comp_no = '100'        ");
        query.append("          AND   aa.dept_id = x.dept_id        ");
        query.append("        )          AS deptDesc        ");
        query.append("        ,(SELECT description      ");
        query.append("        FROM TAWKCTR      ");
        query.append("        WHERE comp_no = x.comp_no     ");
        query.append("        AND wkctr_id = x.wkctr_id)                                          wkCtrDesc     ");
        query.append("        ,(SELECT a.emp_name       ");
        query.append("         FROM   TAEMP a       ");
        query.append("        WHERE  a.emp_id = x.emp_id)                                         empName       ");
        query.append("       ,(SELECT       ");
        query.append("               NVL((SELECT        ");
        query.append("                          bb.key_name     ");
        query.append("                    FROM TALANG bb        ");
        query.append("                    WHERE 1=1     ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'        ");
        query.append("                    AND   bb.key_type = x.wo_type||'_TYPE'        ");
        query.append("                    AND   bb.key_no = x.pm_type       ");
        query.append("                   ), aa.description)     ");
        query.append("         FROM  TACDSYSD aa        ");
        query.append("         WHERE 1=1        ");
        query.append("         AND   aa.is_use = 'Y'        ");
        query.append("         AND   aa.cdsysd_no = x.pm_type       ");
        query.append("         AND   aa.list_type = x.wo_type||'_TYPE'      ");
        query.append("       )                                                                 AS pmTypeDesc        ");
        query.append("       ,(SELECT       ");
        query.append("               NVL((SELECT        ");
        query.append("                          bb.key_name     ");
        query.append("                    FROM TALANG bb        ");
        query.append("                    WHERE 1=1     ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'        ");
        query.append("                    AND   bb.key_type = 'WORK_KIND'       ");
        query.append("                    AND   bb.key_no = x.work_kind     ");
        query.append("                   ), aa.description)     ");
        query.append("         FROM  TACDSYSD aa        ");
        query.append("         WHERE 1=1        ");
        query.append("         AND   aa.is_use = 'Y'        ");
        query.append("         AND   aa.cdsysd_no = x.work_kind     ");
        query.append("         AND   aa.list_type = 'WORK_KIND'     ");
        query.append("       )                                                                 AS workKindDesc      ");
        query.append("       ,(SELECT       ");
        query.append("               NVL((SELECT        ");
        query.append("                          bb.key_name     ");
        query.append("                    FROM TALANG bb        ");
        query.append("                    WHERE 1=1     ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'        ");
        query.append("                    AND   bb.key_type = 'SCHEDULE_TYPE'       ");
        query.append("                    AND   bb.key_no = x.schedule_type     ");
        query.append("                   ), aa.description)     ");
        query.append("         FROM  TACDSYSD aa        ");
        query.append("         WHERE 1=1        ");
        query.append("         AND   aa.is_use = 'Y'        ");
        query.append("         AND   aa.cdsysd_no = x.schedule_type     ");
        query.append("         AND   aa.list_type = 'SCHEDULE_TYPE'     ");
        query.append("       )                                                                 AS scheduleType      ");
        query.append("       ,TO_CHAR(x.cycle) || (SELECT       ");
        query.append("               NVL((SELECT        ");
        query.append("                          bb.key_name     ");
        query.append("                    FROM TALANG bb        ");
        query.append("                    WHERE 1=1     ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'        ");
        query.append("                    AND   bb.key_type = 'PERIOD_TYPE'     ");
        query.append("                    AND   bb.key_no = x.period_type       ");
        query.append("                   ), aa.description)     ");
        query.append("         FROM  TACDSYSD aa        ");
        query.append("         WHERE 1=1        ");
        query.append("         AND   aa.is_use = 'Y'        ");
        query.append("         AND   aa.cdsysd_no = x.period_type       ");
        query.append("         AND   aa.list_type = 'PERIOD_TYPE'       ");
        query.append("       )                                                                 AS cycleDesc     ");
        query.append("        ,x.USAGE      ");
        query.append("        ,(SELECT max(last_sch_date)       ");
        query.append("            FROM TAPMEQUIP        ");
        query.append("           WHERE comp_no = x.comp_no      ");
        query.append("             AND pm_id = x.pm_id)                                          lastSchDate        ");
        query.append("        ,x.is_active isActive     ");
        query.append("       ,(SELECT       ");
        query.append("               NVL((SELECT        ");
        query.append("                          bb.key_name     ");
        query.append("                    FROM TALANG bb        ");
        query.append("                    WHERE 1=1     ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'        ");
        query.append("                    AND   bb.key_type = 'REVISION_STATUS'     ");
        query.append("                    AND   bb.key_no = x.revision_status       ");
        query.append("                   ), aa.description)     ");
        query.append("         FROM  TACDSYSD aa        ");
        query.append("         WHERE 1=1        ");
        query.append("         AND   aa.is_use = 'Y'        ");
        query.append("         AND   aa.cdsysd_no = x.revision_status       ");
        query.append("         AND   aa.list_type = 'REVISION_STATUS'       ");
        query.append("       )                                                                 AS revisionStatus        ");
        query.append("        ,x.is_last_version                                                 isLastVersion      ");
        query.append("FROM    TAPMLST x, TAPMPOINT p        ");
        query.append("WHERE 1=1                                         ");
        query.append("AND  p.comp_no = x.comp_no                        ");
        query.append("AND  p.pm_id   = x.pm_id                          ");
        query.append(this.getPmimWhere(kacMgrExcelDownloadDTO, user));
        query.getOrderByQuery("x.step_num asc, x.pm_id DESC", kacMgrExcelDownloadDTO.getOrderBy(), kacMgrExcelDownloadDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(kacMgrExcelDownloadDTO.getIsLoadMaxCount(), kacMgrExcelDownloadDTO.getFirstRow()));

    }
    
    public String findPmimTotalCount(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user) throws Exception 
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                        ");
        query.append("       COUNT(1)                               ");
        query.append("FROM    TAPMLST x, TAPMPOINT p                ");
        query.append("WHERE 1=1                                         ");
        query.append("AND  p.comp_no = x.comp_no                        ");
        query.append("AND  p.pm_id   = x.pm_id                          ");
        query.append(this.getPmimWhere(kacMgrExcelDownloadDTO, user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }

    public List findPmirList(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT        ");
        query.append("      ''                                                          seqNo       ");
        query.append("      ,''                                                         isDelCheck      ");
        query.append("      ,x.description      ");
        query.append("      ,x.wkor_date                                                wkorDate        ");
        query.append("      ,(SELECT item_no        ");
        query.append("         FROM TAEQUIPMENT     ");
        query.append("        WHERE comp_no = x.comp_no     ");
        query.append("          AND equip_id = x.equip_id)                              equipNo     ");
        query.append("       ,(SELECT MAX(aa.eqasmb_desc)       ");
        query.append("           FROM TAPMPOINT aa      ");
        query.append("          WHERE x.comp_no = aa.comp_no        ");
        query.append("            AND x.pm_id = aa.pm_id)                               eqasmbDesc      ");
        query.append("       ,(SELECT cc.description        ");
        query.append("           FROM TACDSYSD cc       ");
        query.append("          WHERE cc.list_type = 'AIRPORT_CODE'     ");
        query.append("            AND cc.cdsysd_no = (SELECT bb.airport_code        ");
        query.append("                                  FROM TAEQUIPMENT aa, TAEQLOC bb     ");
        query.append("                                 WHERE aa.comp_no = bb.comp_no        ");
        query.append("                                   AND aa.eqloc_id = bb.eqloc_id      ");
        query.append("                                   AND aa.equip_id = x.equip_id))     as airportDesc      ");
        query.append("       ,(SELECT bb.full_desc      ");
        query.append("           FROM TAEQUIPMENT aa, TAEQLOC bb        ");
        query.append("          WHERE aa.comp_no = bb.comp_no       ");
        query.append("            AND aa.eqloc_id = bb.eqloc_id     ");
        query.append("            AND aa.equip_id = x.equip_id)                               as eqlocDesc      ");
        query.append("      ,(SELECT description        ");
        query.append("          FROM TAEQUIPMENT        ");
        query.append("         WHERE comp_no = x.comp_no        ");
        query.append("           AND equip_id = x.equip_id)                             equipDesc       ");
        query.append("      ,SFACODE_TO_DESC(x.shift_type,'SHIFT_TYPE','SYS','','"+user.getLangId()+"')   shiftType       ");
        query.append("      ,(SELECT description        ");
        query.append("          FROM TADEPT     ");
        query.append("         WHERE comp_no = x.comp_no        ");
        query.append("           AND dept_id = x.dept_id)                               deptDesc        ");
        query.append("      ,SFACODE_TO_DESC(x.pm_type, x.wo_type||'_TYPE','SYS','','"+user.getLangId()+"')   pmType      ");
        query.append("      ,SFACODE_TO_DESC(y.work_kind,'WORK_KIND','SYS','','"+user.getLangId()+"')         workKind        ");
        query.append("      ,SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','"+user.getLangId()+"')   PMSCHEDSTATUS       ");
        query.append("      ,x.work_time                                                workTime        ");
        query.append("      ,(SELECT emp_name       ");
        query.append("         FROM TAEMP       ");
        query.append("        WHERE comp_no = x.comp_no     ");
        query.append("          AND emp_id = x.emp_id)                                  empDesc     ");
        query.append("      ,x.remark       ");
        query.append("      ,z.examiner     ");
        query.append("      ,z.aircraft     ");
        query.append("      ,z.fly_time                                                 flyTime     ");
        query.append("       ,(SELECT       ");
        query.append("               NVL((SELECT        ");
        query.append("                          bb.key_name     ");
        query.append("                    FROM TALANG bb        ");
        query.append("                    WHERE 1=1     ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'        ");
        query.append("                    AND   bb.key_type = 'CODESET'     ");
        query.append("                    AND   bb.key_no = 'CYCLE_TYPE.'||y.cycle      ");
        query.append("                   ), aa.description)     ");
        query.append("         FROM  TACDSYSD aa        ");
        query.append("         WHERE 1=1        ");
        query.append("         AND   aa.is_use = 'Y'        ");
        query.append("         AND   aa.cdsysd_no = y.cycle     ");
        query.append("         AND   aa.list_type = 'CYCLE_TYPE'        ");
        query.append("       )                                                                  AS cycle        ");
        query.append("       ,(SELECT SFACODE_TO_DESC(x.pm_point_rslt_status, 'PM_POINT_RSLT_STATUS','SYS','','"+user.getLangId()+"') FROM DUAL)   rsltStatus      ");
        query.append("FROM  TAPMINSLIST x       ");
        query.append("                      INNER JOIN TAPMLST y        ON x.comp_no = y.comp_no    AND x.pm_id = y.pm_id       ");
        query.append("                      LEFT OUTER JOIN TAPMFINSLIST z      ON x.comp_no = z.comp_no    AND x.pminslist_id = z.pminslist_id     ");
        query.append("WHERE 1=1                                     ");
        query.append(this.getPmirWhere(kacMgrExcelDownloadDTO, user));
        query.getOrderByQuery("x.wkor_date DESC", kacMgrExcelDownloadDTO.getOrderBy(), kacMgrExcelDownloadDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(kacMgrExcelDownloadDTO.getIsLoadMaxCount(), kacMgrExcelDownloadDTO.getFirstRow()));

    }

    public String findPmirTotalCount(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                        ");
        query.append("       COUNT(1)                               ");
        query.append("FROM  TAPMINSLIST x       ");
        query.append("                      INNER JOIN TAPMLST y        ON x.comp_no = y.comp_no    AND x.pm_id = y.pm_id       ");
        query.append("                      LEFT OUTER JOIN TAPMFINSLIST z      ON x.comp_no = z.comp_no    AND x.pminslist_id = z.pminslist_id     ");
        query.append("WHERE 1=1                                     ");
        query.append(this.getPmirWhere(kacMgrExcelDownloadDTO, user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }

    public List findPmilList(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT        ");
        query.append("      ''                                  isDelCheck      ");
        query.append("      ,''                                 seqNo       ");
        query.append("      ,y.step_num                         stepNum     ");
        query.append("      ,(SELECT description        ");
        query.append("         FROM TAEQASMB        ");
        query.append("        WHERE comp_no = y.comp_no     ");
        query.append("          AND eqasmb_id = y.eqasmb_id)    eqAsmbDesc      ");
        query.append("      ,y.check_point                      CHECKPOINT      ");
        query.append("      ,y.check_method                     checkMethod     ");
        query.append("      ,y.fit_basis                        fitBasis        ");
        query.append("      ,x.result_value                     resultValue     ");
        query.append("      ,y.check_min                        checkMin        ");
        query.append("      ,y.check_basis_val                  checkBasisVal       ");
        query.append("      ,y.check_max                        checkMax        ");
        query.append("      ,y.uom                              uom     ");
        query.append("      ,y.is_active                        isActive        ");
        query.append("      ,z.pm_no                            pmNo        ");
        query.append("      ,x.pm_point_no                      pmPointNo       ");
        query.append("FROM TAPMINSPOINT x       ");
        query.append("RIGHT OUTER JOIN TAPMPOINT y    ON x.comp_no = y.comp_no   AND x.pm_point_id = y.pm_point_id        ");
        query.append("INNER JOIN TAPMLST z            ON x.comp_no = z.comp_no   AND x.pm_id = z.pm_id        ");
        query.append("INNER JOIN TAPMINSLIST  xx      ON xx.comp_no = x.comp_no  AND xx.pminslist_id = x.pminslist_id");
        query.append("WHERE 1=1                                     ");
        query.append(this.getPmilWhere(kacMgrExcelDownloadDTO, user));
        query.getOrderByQuery("y.step_num", kacMgrExcelDownloadDTO.getOrderBy(), kacMgrExcelDownloadDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(kacMgrExcelDownloadDTO.getIsLoadMaxCount(), kacMgrExcelDownloadDTO.getFirstRow()));

    }

    public String findPmilTotalCount(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                        ");
        query.append("       COUNT(1)                               ");
        query.append("FROM TAPMINSPOINT x       ");
        query.append("                      RIGHT OUTER JOIN TAPMPOINT y    ON x.comp_no = y.comp_no   AND x.pm_point_id = y.pm_point_id        ");
        query.append("                      INNER JOIN TAPMLST z                   ON x.comp_no = z.comp_no    AND x.pm_id = z.pm_id        ");
        query.append("                      INNER JOIN TAPMINSLIST  xx         ON xx.comp_no = x.comp_no     AND xx.pminslist_id   =  x.pminslist_id        ");
        query.append("WHERE 1=1                                     ");
        query.append(this.getPmilWhere(kacMgrExcelDownloadDTO, user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }

    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param kacMgrExcelDownloadDTO
     * @return
     * @throws Exception
     */
    private String getBdeqWhere(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        query.getAndQuery("x.comp_no", user.getCompNo());
//        query.getAndQuery("x.is_last_version", "Y");
        query.getAndQuery("x.eqctg_type", "AS");
        query.append(" AND x.eq_status NOT IN ('D','X') ");

        // 공항명
        query.getSysCdQuery("(SELECT bb.airport_code FROM TAEQLOC bb WHERE bb.comp_no = x.comp_no AND bb.eqloc_id = x.eqloc_id and rownum = 1)"
                , kacMgrExcelDownloadDTO.getFilterAirportId(), kacMgrExcelDownloadDTO.getFilterAirportDesc(), "AIRPORT_CODE", user.getCompNo(), user.getLangId());
        query.getDeptLevelQuery("x.dept_id", kacMgrExcelDownloadDTO.getFilterDeptId(), kacMgrExcelDownloadDTO.getFilterDeptDesc(), user.getCompNo());

        return query.toString();
    }

    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param kacMgrExcelDownloadDTO
     * @return
     * @throws Exception
     */
    private String getPmimWhere(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.wo_type", "PMI");
        query.append(" AND x.pm_type  <> 'DINS'  ");
//        query.getAndQuery("x.is_last_version", "Y");
        query.getAndQuery("x.work_kind", "FUNCINS");
        
        //공항
        query.getSysCdQuery("(SELECT cc.airport_code FROM  TAEQLOC cc WHERE 1=1 AND   cc.comp_no = x.comp_no AND cc.eqloc_id = x.eqloc_id and rownum = 1)"
                , kacMgrExcelDownloadDTO.getFilterAirportId(), kacMgrExcelDownloadDTO.getFilterAirportDesc(), "AIRPORT_CODE", user.getCompNo(), user.getLangId());
        //부서
        query.getDeptLevelQuery("x.dept_id", kacMgrExcelDownloadDTO.getFilterDeptId(), kacMgrExcelDownloadDTO.getFilterDeptDesc(), user.getCompNo());

        return query.toString();
    }
    
    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param kacMgrExcelDownloadDTO
     * @return
     * @throws Exception
     */
    private String getPmirWhere(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("y.work_kind", "FUNCINS");
//        query.getAndQuery("y.is_last_version", "Y");
        query.append(" AND x.wkor_date >=  to_char(add_months(sysdate, -1), 'yyyymmdd') ");
        query.append(" AND  x.wkor_date <=  to_char(sysdate, 'yyyymmdd') ");

        //공항
        query.getSysCdQuery("(SELECT bb.airport_code FROM TAEQUIPMENT aa, TAEQLOC bb WHERE aa.comp_no = bb.comp_no AND aa.eqloc_id = bb.eqloc_id AND aa.equip_id = x.equip_id AND ROWNUM = 1)"
                , kacMgrExcelDownloadDTO.getFilterAirportId(), kacMgrExcelDownloadDTO.getFilterAirportDesc(), "AIRPORT_CODE", user.getCompNo(), user.getLangId());
        query.getDeptLevelQuery("y.dept_id", kacMgrExcelDownloadDTO.getFilterDeptId(), kacMgrExcelDownloadDTO.getFilterDeptDesc(), user.getCompNo());

        return query.toString();
    }

    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param kacMgrExcelDownloadDTO
     * @return
     * @throws Exception
     */
    private String getPmilWhere(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("z.work_kind", "FUNCINS");
        query.getAndQuery("z.is_active", "Y");
//        query.getAndQuery("yy.is_last_version", "Y");

        //조회기간
        query.getAndDateQuery("xx.wkor_date", kacMgrExcelDownloadDTO.getFilterFromDate(), kacMgrExcelDownloadDTO.getFilterToDate());
        
        //공항
        query.getSysCdQuery("(SELECT bb.airport_code FROM TAEQUIPMENT aa, TAEQLOC bb WHERE aa.comp_no = bb.comp_no AND aa.eqloc_id = bb.eqloc_id AND aa.equip_id = x.equip_id and rownum = 1)"
                , kacMgrExcelDownloadDTO.getFilterAirportId(), kacMgrExcelDownloadDTO.getFilterAirportDesc(), "AIRPORT_CODE", user.getCompNo(), user.getLangId());
        query.getDeptLevelQuery("z.dept_id", kacMgrExcelDownloadDTO.getFilterDeptId(), kacMgrExcelDownloadDTO.getFilterDeptDesc(), user.getCompNo());

        return query.toString();
    }
    

    public List findPmioList(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT                                                                                    ");
        query.append("        ''                                                                AS SEQNO        ");
        query.append("       ,(SELECT cc.description                                                            ");
        query.append("            FROM TACDSYSD cc                                                              ");
        query.append("          WHERE cc.list_type = 'AIRPORT_CODE'                                             ");
        query.append("               AND cc.cdsysd_no = (SELECT bb.airport_code                                 ");
        query.append("                                    FROM TAEQUIPMENT aa, TAEQLOC bb                       ");
        query.append("                                 WHERE aa.comp_no = bb.comp_no                            ");
        query.append("                                     AND aa.eqloc_id = bb.eqloc_id                        ");
        query.append("                                     AND aa.equip_id = x.equip_id))       AS AIRPORTDESC  ");
        query.append("       ,(SELECT aa.description                                                            ");
        query.append("           FROM TADEPT aa                                                                 ");
        query.append("          WHERE aa.comp_no = x.comp_no                                                    ");
        query.append("            AND aa.dept_id = x.dept_id)                                   AS DEPTDESC     ");
        query.append("       ,(SELECT bb.full_desc                                                              ");
        query.append("           FROM TAEQUIPMENT aa, TAEQLOC bb                                                ");
        query.append("          WHERE aa.comp_no = bb.comp_no                                                   ");
        query.append("            AND aa.eqloc_id = bb.eqloc_id                                                 ");
        query.append("            AND aa.equip_id = x.equip_id)                                 AS EMPEQLOCDESC ");
        query.append("       ,(SELECT aa.description                                                            ");
        query.append("           FROM TAEQUIPMENT aa                                                            ");
        query.append("          WHERE aa.comp_no = x.comp_no                                                    ");
        query.append("            AND aa.equip_id = x.equip_id)                                 AS EQUIPDESC    ");
        query.append("       ,(SELECT aa.maker                                                                  ");
        query.append("           FROM TAEQUIPMENT aa                                                            ");
        query.append("          WHERE aa.comp_no = x.comp_no                                                    ");
        query.append("            AND aa.equip_id = x.equip_id)                                 AS MAKER        ");
        query.append("       ,(SELECT aa.model_no                                                               ");
        query.append("           FROM TAEQUIPMENT aa                                                            ");
        query.append("          WHERE aa.comp_no = x.comp_no                                                    ");
        query.append("            AND aa.equip_id = x.equip_id)                                 AS MODEL        ");
        query.append("       , x.wkor_date                                                      AS WKORDATE     ");
        // 점검항목
        query.append("       ,b.check_point                                                     AS CHECKPOINT   ");
        query.append("       ,SFACODE_TO_DESC(a.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS','','"+user.getLangId()+"')     rsltStatusDesc          ");
        query.append("       ,a.result_value                                                    AS RESULTVALUE  ");
        query.append("       ,b.check_min                                                       AS CHECKMIN     ");
        query.append("       ,b.check_basis_val                                                 AS CHECKBASISVAL");
        query.append("       ,b.check_max                                                       AS CHECKMAX     ");
        query.append("       ,b.uom                                                             AS UOM          ");
        query.append("FROM  TAPMINSLIST x                                                                       ");
        query.append("    INNER JOIN TAPMLST y ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id                   ");
        query.append("    INNER JOIN TAPMINSPOINT a on a.comp_no = x.comp_no and a.pminslist_id = x.pminslist_id");
        query.append("    INNER JOIN TAPMPOINT b ON a.comp_no = b.comp_no AND a.pm_point_id = b.pm_point_id and b.eqasmb_desc is not null     ");
        query.append("WHERE 1 = 1                                                                               ");
        query.append(this.getPmioWhere(kacMgrExcelDownloadDTO, user));
        query.getOrderByQuery("x.wkor_date, x.equip_id, b.STEP_NUM", kacMgrExcelDownloadDTO.getOrderBy(), kacMgrExcelDownloadDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(kacMgrExcelDownloadDTO.getIsLoadMaxCount(), kacMgrExcelDownloadDTO.getFirstRow()));

    }

    public String findPmioTotalCount(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                        ");
        query.append("       COUNT(1)                               ");
        query.append("FROM  TAPMINSLIST x                           ");
        query.append("    INNER JOIN TAPMLST y ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id                       ");
        query.append("    INNER JOIN TAPMINSPOINT a on a.comp_no = x.comp_no and a.pminslist_id = x.pminslist_id    ");
        query.append("    INNER JOIN TAPMPOINT b ON a.comp_no = b.comp_no AND a.pm_point_id = b.pm_point_id and b.eqasmb_desc is not null         ");
        query.append("WHERE 1 = 1                                   ");
        query.append(this.getPmioWhere(kacMgrExcelDownloadDTO, user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }

    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param kacMgrExcelDownloadDTO
     * @return
     * @throws Exception
     */
    private String getPmioWhere(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("y.is_active", "Y");
//        query.getAndQuery("y.is_last_version", "Y");
        query.append("AND b.eqasmb_desc IS NOT NULL     ");
        
        query.append("AND exists (SELECT 1                                          ");
        query.append("                        FROM TACDSYSD aa                      ");
        query.append("                       WHERE aa.list_type = 'WORK_KIND'       ");
        query.append("                         AND aa.param1 = 'FUNCINS'            ");
        query.append("                         and aa.cdsysd_no = y.work_kind       ");
        query.append("                     )                                        ");
        
        //조회기간
        query.getAndDateQuery("x.wkor_date", kacMgrExcelDownloadDTO.getFilterFromDate(), kacMgrExcelDownloadDTO.getFilterToDate());
        
        //공항
        query.getSysCdQuery("(SELECT bb.airport_code FROM TAEQUIPMENT aa, TAEQLOC bb WHERE aa.comp_no = bb.comp_no AND aa.eqloc_id = bb.eqloc_id AND aa.equip_id = x.equip_id and rownum = 1)"
                , kacMgrExcelDownloadDTO.getFilterAirportId(), kacMgrExcelDownloadDTO.getFilterAirportDesc(), "AIRPORT_CODE", user.getCompNo(), user.getLangId());
        query.getDeptLevelQuery("y.dept_id", kacMgrExcelDownloadDTO.getFilterDeptId(), kacMgrExcelDownloadDTO.getFilterDeptDesc(), user.getCompNo());

        return query.toString();
    }
}

