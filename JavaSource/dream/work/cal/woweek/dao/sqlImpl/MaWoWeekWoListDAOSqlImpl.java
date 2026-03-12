package dream.work.cal.woweek.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;
import dream.work.cal.woweek.dao.MaWoWeekWoListDAO;
import dream.work.cal.woweek.dto.MaWoWeekWoCommonDTO;

/**
 * 주간작업일정 - 목록 dao
 * @author  kim21017
 * @version $Id: MaWoWeekWoListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maWoWeekWoListDAOTarget"
 * @spring.txbn id="maWoWeekWoListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaWoWeekWoListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaWoWeekWoListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaWoWeekWoListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoWeekWoCommonDTO
     * @return List
     */
    public List findSchedList(MaWoWeekWoCommonDTO maWoWeekWoCommonDTO, User user)
    {
    	String yyyymmdd    = maWoWeekWoCommonDTO.getYyyymmdd();
        String compNo      = maWoWeekWoCommonDTO.getCompNo();
        String deptId      = maWoWeekWoCommonDTO.getDeptId();
        String deptDesc    = maWoWeekWoCommonDTO.getDeptDesc();
    	String type        = maWoWeekWoCommonDTO.getSchedType();
        String eqLocId     = maWoWeekWoCommonDTO.getEqLocId();
        String eqLocDesc   = maWoWeekWoCommonDTO.getEqLocDesc();
        String eqCtgId     = maWoWeekWoCommonDTO.getEqCtgId();
        String eqCtgDesc   = maWoWeekWoCommonDTO.getEqCtgDesc();
        String mainMngId   = maWoWeekWoCommonDTO.getMainMngId();
        String mainMngName = maWoWeekWoCommonDTO.getMainMngName();
        String subMngId    = maWoWeekWoCommonDTO.getSubMngId();
        String subMngName  = maWoWeekWoCommonDTO.getSubMngName();
        String isLawEq     = maWoWeekWoCommonDTO.getIsLawEq();
        String plfTypeId   = maWoWeekWoCommonDTO.getPlfTypeId();
        String plfTypeDesc = maWoWeekWoCommonDTO.getPlfTypeDesc();
        String woTypeId    = maWoWeekWoCommonDTO.getWoTypeId();
        String woTypeDesc  = maWoWeekWoCommonDTO.getWoTypeDesc();
        String pmTypeId    = maWoWeekWoCommonDTO.getPmTypeId();
        String pmTypeDesc  = maWoWeekWoCommonDTO.getPmTypeDesc();
        String wkCtrId     = maWoWeekWoCommonDTO.getWkCtrId();
        String wkCtrDesc   = maWoWeekWoCommonDTO.getWkCtrDesc();
        String eqCtgTypeId = maWoWeekWoCommonDTO.getEqCtgTypeId();
        String eqCtgTypeDesc= maWoWeekWoCommonDTO.getEqCtgTypeDesc();
        String equipId     = maWoWeekWoCommonDTO.getEquipId();
        String equipDesc   = maWoWeekWoCommonDTO.getEquipDesc();
        String shiftId     = maWoWeekWoCommonDTO.getShiftId();
        String shiftDesc   = maWoWeekWoCommonDTO.getShiftDesc();
        String clickedWoType = maWoWeekWoCommonDTO.getClickedWoType();
    	if("T".equals(type)){
    		type = "";
    	}
    	
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("WITH eqipInfo AS (                                                            ");
        query.append("     SELECT  ");
        query.append("     a.equip_id,              												");
        query.append("           a.wkor_id,                                                         ");
        query.append("           b.item_no,                                                         ");
        query.append("           a.comp_no,                                                         ");
        query.append("           b.sub_mng_id,                                                      ");
        query.append("           b.eqctg_id,                                                        ");
        query.append("           b.old_eq_no,                                                       ");
        query.append("           b.description ,                                                    ");
        query.append("           b.eqctg_type                                                       ");
        query.append("     FROM  TAWOEQUIP a, TAEQUIPMENT b                                         ");
        query.append("     WHERE a.comp_no = b.comp_no                                              ");
        query.append("       AND a.equip_id = b.equip_id   )                                        ");
        query.append("SELECT																		");
        query.append("		''															seqNo,		");
        query.append("		''															isDelCheck,	");
        query.append("		x.wkor_id													wkOrId,		");
        query.append("		x.wo_no 													woNo,		");
        query.append("		x.description 												wkOrDesc,	");
        query.getDate("x.wkor_date", "startDate,");
        query.append("		STUFF((SELECT ',' +(CASE b.eqctg_type WHEN 'MD' THEN '('+b.old_eq_no+')'+b.description ELSE b.description END)								");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b										");
        query.append("			WHERE a.comp_no = b.comp_no											");
        query.append("				AND a.equip_id = b.equip_id										");
        query.append("				AND a.wkor_id = x.wkor_id										");
        query.append("				AND a.comp_no = x.comp_no										");
        query.append("			FOR XML PATH('')), 1, 1, '') 					AS equipDesc,		");
        query.append("		STUFF((SELECT ',' + b.item_no											");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b										");
        query.append("			WHERE a.comp_no = b.comp_no											");
        query.append("				AND a.equip_id = b.equip_id										");
        query.append("				AND a.wkor_id = x.wkor_id										");
        query.append("				AND a.comp_no = x.comp_no										");
        query.append("			FOR XML PATH('')), 1, 1, '')					AS equipNo,			");
        query.append("		(SELECT description														");
        query.append("		   FROM TADEPT															");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("			AND dept_id = x.dept_id) 								deptDesc,	");
        query.append("		 (SELECT description													");
        query.append("		  FROM TAWKCTR															");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("		  AND wkctr_id = x.wkctr_id) 								wkCtrDesc,	");
        query.append("		dbo.SFACODE_TO_DESC(x.shift_type,'SHIFT_TYPE','SYS','','"+user.getLangId()+"') 			shiftDesc,	");
        query.append("		dbo.SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','','"+user.getLangId()+"') 				woTypeDesc,	");
        query.append("		dbo.SFACODE_TO_DESC(x.pm_type,x.wo_type+'_TYPE','SYS','','"+user.getLangId()+"') 		pmTypeDesc,	");
        query.append("		x.work_time 												workTime,	");
        query.append("		SUBSTRING(x.start_time,1,2)+':'+SUBSTRING(x.start_time,3,4) startTime,	");
        query.append("		SUBSTRING(x.end_time,1,2)+':'+SUBSTRING(x.end_time,3,4) 	endTime,	");
        query.append("		(SELECT a.lndn_start_time FROM TAWOFAIL a WHERE a.comp_no = x.comp_no	");
        query.append("			AND a.wkor_id = x.wkor_id) prodStartTime,							");
        query.append("		(SELECT a.lndn_end_time FROM TAWOFAIL a WHERE a.comp_no = x.comp_no		");
        query.append("			AND a.wkor_id = x.wkor_id) prodEndTime,								");
        query.append("		dbo.SFACODE_TO_DESC(x.wo_status,'WO_STATUS','SYS','','"+user.getLangId()+"')			woStatusDesc,	");
        query.append("		x.wo_status												woStatus,		");
        query.append("		(SELECT emp_name														");
        query.append("		   FROM TAEMP															");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("			AND emp_id = x.emp_id) 									empDesc,	");
        query.append("		STUFF((SELECT ',' + c.emp_name									");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b, TAEMP c							");
        query.append("			WHERE a.comp_no = b.comp_no											");
        query.append("				AND a.comp_no = c.comp_no										");
        query.append("				AND a.equip_id = b.equip_id										");
        query.append("				AND b.sub_mng_id = c.emp_id										");
        query.append("				AND a.wkor_id = x.wkor_id										");
        query.append("				AND a.comp_no = x.comp_no										");
        query.append("			FOR XML PATH('')), 1, 1, '') 						AS subMng,		");
        query.append("        STUFF((SELECT ',' +  c.description                             		");
        query.append("            FROM eqipInfo b, TAEQCTG c                                        ");
        query.append("            WHERE b.comp_no = c.comp_no                                       ");
        query.append("                AND b.eqctg_id = c.eqctg_id                                   ");
        query.append("                AND b.wkor_id = x.wkor_id                                     ");
        query.append("                AND b.comp_no = x.comp_no                                     ");
        query.append("            FOR XML PATH('')), 1, 1, '')            			AS eqCtgDesc,   ");
        query.append("		x.perform 													perform,	");
        query.append("      x.wo_type													woType,		"); 
        query.append("      x.pm_type                                                   pmType,		"); 
        query.append("      x.wo_gen_type												woGenType,	"); 
        query.append("      (select param1 FROM tacdsysd where list_Type= x.wo_type+'_TYPE' AND cdsysd_no=x.pm_type) param");
        query.append("FROM TAWORKORDER x															");
        query.append("WHERE 1=1																		");
        
        if("1".equals(maWoWeekWoCommonDTO.getIsBd())){
        	query.append("AND x.wkor_id IN (SELECT a.wkor_id FROM TAWOPOINT a WHERE a.comp_no=x.comp_no AND a.pm_point_rep_status='BD') ");
        }
        
        query.append(this.getWhere(yyyymmdd,type,compNo,deptId,deptDesc, eqLocId, eqLocDesc
        		,eqCtgId, eqCtgDesc, mainMngId, mainMngName, subMngId, subMngName
        		,plfTypeId,plfTypeDesc, isLawEq,woTypeId,woTypeDesc,pmTypeId,pmTypeDesc,equipId,equipDesc,maWoWeekWoCommonDTO,clickedWoType
        		,wkCtrId,wkCtrDesc,eqCtgTypeId,eqCtgTypeDesc,user,shiftId,shiftDesc));
        query.append("ORDER by x.wkor_date, x.description       										");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    @Override
    public String findTotalCount(MaWoWeekWoCommonDTO maWoWeekWoCommonDTO,
            User user)
    {
        // TODO Auto-generated method stub
        return null;
    }
    
    /**
     * find Schedule
     * @author  kim21017
     * @version $Id: MaWoWeekWoListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoWeekWoCommonDTO
     * @return List
     */
    public String[][] findSchedule(MaWoWeekWoCommonDTO maWoWeekWoCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
//        String yyyymm      = maWoWeekWoCommonDTO.getFilterYyyymm().substring(0, 6);
        String startDate   = maWoWeekWoCommonDTO.getStartWkorDate();
        String endDate     = maWoWeekWoCommonDTO.getEndWkorDate();
        String compNo      = maWoWeekWoCommonDTO.getCompNo();
        String deptId      = maWoWeekWoCommonDTO.getFilterDeptId();
        String deptDesc    = maWoWeekWoCommonDTO.getFilterDeptDesc();
        String eqLocId     = maWoWeekWoCommonDTO.getFilterEqLocId();
        String eqLocDesc   = maWoWeekWoCommonDTO.getFilterEqLocDesc();
        String eqCtgId     = maWoWeekWoCommonDTO.getFilterEqCtgId();
        String eqCtgDesc   = maWoWeekWoCommonDTO.getFilterEqCtgDesc();
        String mainMngId   = maWoWeekWoCommonDTO.getFilterMainMngId();
        String mainMngName = maWoWeekWoCommonDTO.getFilterMainMngName();
        String subMngId    = maWoWeekWoCommonDTO.getFilterSubMngId();
        String subMngName  = maWoWeekWoCommonDTO.getFilterSubMngName();
        String isLawEq     = maWoWeekWoCommonDTO.getFilterIsLawEq();
        String plfTypeId   = maWoWeekWoCommonDTO.getFilterPlfTypeId();
        String plfTypeDesc = maWoWeekWoCommonDTO.getFilterPlfTypeDesc();
        String woTypeId    = maWoWeekWoCommonDTO.getFilterWoTypeId();
        String woTypeDesc  = maWoWeekWoCommonDTO.getFilterWoTypeDesc();
        String pmTypeId    = maWoWeekWoCommonDTO.getFilterPmTypeId();
        String pmTypeDesc  = maWoWeekWoCommonDTO.getFilterPmTypeDesc();
        String wkCtrId     = maWoWeekWoCommonDTO.getFilterWkCtrId();
        String wkCtrDesc   = maWoWeekWoCommonDTO.getFilterWkCtrDesc();
        String eqCtgTypeId = maWoWeekWoCommonDTO.getFilterEqCtgTypeId();
        String eqCtgTypeDesc= maWoWeekWoCommonDTO.getFilterEqCtgTypeDesc();
        String equipId     = maWoWeekWoCommonDTO.getFilterEquipId();
        String equipDesc   = maWoWeekWoCommonDTO.getFilterEquipDesc();
        String shiftId     = maWoWeekWoCommonDTO.getFilterShiftId();
        String shiftDesc   = maWoWeekWoCommonDTO.getFilterShiftDesc();
        String total   = "T";
        String completed = "C";
        String incomplete = "P";

        query.append("SELECT x.tday 								day							");
        query.append("		 ,CONVERT(INT, CEILING(CONVERT(FLOAT,(dbo.SUBSTRB(x.tday,7,2)+7					");
        query.append("		 -DATEPART(WEEKDAY, x.tday)))/7)) week								");
        query.append("		 ,x.dow 									dow						");
        query.append("		 ,SUM(CASE y.woStatus WHEN '"+total+"' THEN 1 ELSE 0 END) 		totalt	");
        query.append("		 ,SUM(CASE y.woStatus WHEN '"+completed+"' THEN 1 ELSE 0 END) 	totalc	");
        query.append("		 ,SUM(CASE y.woStatus WHEN '"+incomplete+"' THEN 1 ELSE 0 END) 	totalp	");
        query.append("		 ,SUM(CASE y.woStatus+y.woType WHEN '"+total+"BM"+"' THEN 1 ELSE 0 END) bmt		");
        query.append("		 ,SUM(CASE y.woStatus+y.woType WHEN '"+completed+"BM"+"' THEN 1 ELSE 0 END) 	bmc	");
        query.append("		 ,SUM(CASE y.woStatus+y.woType WHEN '"+incomplete+"BM"+"' THEN 1 ELSE 0 END) 	bmp	");
        query.append("		 ,SUM(CASE y.woStatus+y.woType WHEN '"+total+"PM"+"' THEN 1 ELSE 0 END) 		pmt	");
        query.append("		 ,SUM(CASE y.woStatus+y.woType WHEN '"+completed+"PM"+"' THEN 1 ELSE 0 END) 	pmc	");
        query.append("		 ,SUM(CASE y.woStatus+y.woType WHEN '"+incomplete+"PM"+"' THEN 1 ELSE 0 END) 	pmp	");
        query.append("		 ,SUM(CASE y.woStatus+y.woType WHEN '"+total+"CM"+"' THEN 1 ELSE 0 END) 		cmt	");
        query.append("		 ,SUM(CASE y.woStatus+y.woType WHEN '"+completed+"CM"+"' THEN 1 ELSE 0 END) 	cmc	");
        query.append("		 ,SUM(CASE y.woStatus+y.woType WHEN '"+incomplete+"CM"+"' THEN 1 ELSE 0 END) 	cmp	");
        query.append("		 ,SUM(CASE y.woStatus+y.woType WHEN '"+total+"IV"+"' THEN 1 ELSE 0 END) 		ivt	");
        query.append("		 ,SUM(CASE y.woStatus+y.woType WHEN '"+completed+"IV"+"' THEN 1 ELSE 0 END) 	ivc	");
        query.append("		 ,SUM(CASE y.woStatus+y.woType WHEN '"+incomplete+"IV"+"' THEN 1 ELSE 0 END) 	ivp	");
        query.append("		 ,SUM(CASE y.woStatus+y.woType WHEN '"+total+"TR"+"' THEN 1 ELSE 0 END) 		trt	");
        query.append("		 ,SUM(CASE y.woStatus+y.woType WHEN '"+completed+"TR"+"' THEN 1 ELSE 0 END) 	trc	");
        query.append("		 ,SUM(CASE y.woStatus+y.woType WHEN '"+incomplete+"TR"+"' THEN 1 ELSE 0 END) 	trp	");
        query.append("		 ,SUM(CASE y.woStatus+y.woType WHEN '"+total+"TI"+"' THEN 1 ELSE 0 END) 		tit	");
        query.append("		 ,SUM(CASE y.woStatus+y.woType WHEN '"+completed+"TI"+"' THEN 1 ELSE 0 END) 	tic	");
        query.append("		 ,SUM(CASE y.woStatus+y.woType WHEN '"+incomplete+"TI"+"' THEN 1 ELSE 0 END) 	tip	");
        query.append("		 ,SUM(CASE y.woStatus+y.woType WHEN '"+total+"PMC"+"' THEN 1 ELSE 0 END) 		pmct");
        query.append("		 ,SUM(CASE y.woStatus+y.woType WHEN '"+completed+"PMC"+"' THEN 1 ELSE 0 END) 	pmcc");
        query.append("		 ,SUM(CASE y.woStatus+y.woType WHEN '"+incomplete+"PMC"+"' THEN 1 ELSE 0 END) 	pmcp");
        query.append("		 ,SUM(CASE y.woStatus+y.woType WHEN '"+total+"PMW"+"' THEN 1 ELSE 0 END) 		pmwt");
        query.append("		 ,SUM(CASE y.woStatus+y.woType WHEN '"+completed+"PMW"+"' THEN 1 ELSE 0 END) 	pmwc");
        query.append("		 ,SUM(CASE y.woStatus+y.woType WHEN '"+incomplete+"PMW"+"' THEN 1 ELSE 0 END) 	pmwp");
        query.append("		 ,SUM(CASE y.woStatus+y.woType WHEN '"+total+"PMI"+"' THEN 1 ELSE 0 END) 		pmit");
        query.append("		 ,SUM(CASE y.woStatus+y.woType WHEN '"+completed+"PMI"+"' THEN 1 ELSE 0 END) 	pmic");
        query.append("		 ,SUM(CASE y.woStatus+y.woType WHEN '"+incomplete+"PMI"+"' THEN 1 ELSE 0 END) 	pmip");
        query.append("		 ,SUM(CASE y.woStatus+y.woType WHEN '"+total+"PMP"+"' THEN 1 ELSE 0 END) 		pmpt");
        query.append("		 ,SUM(CASE y.woStatus+y.woType WHEN '"+completed+"PMP"+"' THEN 1 ELSE 0 END) 	pmpc");
        query.append("		 ,SUM(CASE y.woStatus+y.woType WHEN '"+incomplete+"PMP"+"' THEN 1 ELSE 0 END) 	pmpp");
        query.append(" FROM TADAY x LEFT OUTER JOIN (															");
        query.append("					SELECT x.wkor_date				startDate,				");
        query.append("							'"+total+"'				woStatus,				");
        query.append("							x.wo_type				woType					");
        query.append("					FROM TAWORKORDER x										");
        query.append("					WHERE 1=1												");
        query.append(this.getWhere("","",compNo,deptId,deptDesc, eqLocId, eqLocDesc
        		,eqCtgId, eqCtgDesc, mainMngId, mainMngName, subMngId, subMngName
        		,plfTypeId,plfTypeDesc, isLawEq,woTypeId,woTypeDesc,pmTypeId,pmTypeDesc,equipId,equipDesc,maWoWeekWoCommonDTO,"",wkCtrId,wkCtrDesc,eqCtgTypeId,eqCtgTypeDesc, user
        		,shiftId, shiftDesc));
        query.append("AND wo_type IN (SELECT cdsysd_no FROM tacdsysd WHERE list_type='WO_TYPE' AND is_use='Y')       ");
        query.append("					UNION ALL												");
        query.append("					SELECT x.wkor_date				startDate,				");
        query.append("							'"+completed+"'			woStatus,				");
        query.append("							x.wo_type				woType					");
        query.append("					FROM TAWORKORDER x										");
        query.append("					WHERE 1=1												");
        query.append(this.getWhere("",completed,compNo,deptId,deptDesc, eqLocId, eqLocDesc
        		,eqCtgId, eqCtgDesc, mainMngId, mainMngName, subMngId, subMngName
        		,plfTypeId,plfTypeDesc, isLawEq,woTypeId,woTypeDesc,pmTypeId,pmTypeDesc,equipId,equipDesc,maWoWeekWoCommonDTO,"",wkCtrId,wkCtrDesc,eqCtgTypeId,eqCtgTypeDesc, user
        		,shiftId, shiftDesc));
        query.append("AND wo_type IN (SELECT cdsysd_no FROM tacdsysd WHERE list_type='WO_TYPE' AND is_use='Y')       ");
        query.append("					UNION ALL												");
        query.append("					SELECT x.wkor_date				startDate,				");
        query.append("							'"+incomplete+"'		woStatus,				");
        query.append("							x.wo_type				woType					");
        query.append("					FROM TAWORKORDER x										");
        query.append("					WHERE 1=1												");
        query.append(this.getWhere("",incomplete,compNo,deptId,deptDesc, eqLocId, eqLocDesc
        		,eqCtgId, eqCtgDesc, mainMngId, mainMngName, subMngId, subMngName
        		,plfTypeId,plfTypeDesc, isLawEq,woTypeId,woTypeDesc,pmTypeId,pmTypeDesc,equipId,equipDesc,maWoWeekWoCommonDTO,"",wkCtrId,wkCtrDesc,eqCtgTypeId,eqCtgTypeDesc, user
        		,shiftId, shiftDesc));
        query.append("AND wo_type IN (SELECT cdsysd_no FROM tacdsysd WHERE list_type='WO_TYPE' AND is_use='Y')       ");
        query.append("				) y															");
        query.append("	ON x.tday = y.startDate												");//wkor_date
        query.append("WHERE 1=1												");//wkor_date
        query.getAndDateQuery("x.tday", startDate, endDate);
        query.append("GROUP BY x.tday, x.week,x.dow												");
        query.append("ORDER BY x.tday															");
        
        
        List resultList = getJdbcTemplate().queryForList(query.toString());
        return QuerySqlBuffer.toStringArray(resultList);
    }
    public String[][] findWoType(MaWoWeekWoCommonDTO maWoWeekWoCommonDTO, User loginUser)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("SELECT cdsysd_no cdsysd_no,			");
        query.append("       ISNULL((select aa.key_name							");
        query.append("            from talang aa								");
        query.append("            where  lang = '"+loginUser.getLangId()+"'		");
        query.append("            and x.key_type = aa.key_type					");
        query.append("            and x.key_no = aa.key_no), x.description)		");
        query.append("       description,										");
    	query.append("		is_use isUse					");
    	query.append("	FROM TACDSYSD x						");
    	query.append("	WHERE 1=1							");
    	query.getAndQuery("list_type", "WO_TYPE");
    	
    	List resultList = getJdbcTemplate().queryForList(query.toString());
    	return QuerySqlBuffer.toStringArray(resultList);
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaWoWeekWoListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param day
     * @param status
     * @param compNo
     * @param deptId
     * @param deptDesc
     * @return
     * @throws Exception
     */
    private String getWhere(String day, String status, String compNo, String deptId, String deptDesc,
    		String eqLocId, String eqLocDesc, String eqCtgId, String eqCtgDesc, String mainMngId, String mainMngName,
    		String subMngId, String subMngName,String plfTypeId, String plfTypeDesc, String isLawEq,String woTypeId, String woTypeDesc
    		,String pmTypeId, String pmTypeDesc,String equipId, String equipDesc,MaWoWeekWoCommonDTO maWoWeekWoCommonDTO,String clickedWoType
    		,String wkCtrId, String wkCtrDesc,String eqCtgTypeId, String eqCtgTypeDesc, User user, String shiftId, String shiftDesc)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        if (!"".equals(maWoWeekWoCommonDTO.getCreatedWkorId()))
        {
            query.getAndQuery("x.wkor_id", maWoWeekWoCommonDTO.getCreatedWkorId());
            return query.toString();
        }
        
        //날짜 전체 검색(리스트조회 사용)
        if (day.length()==8) {
        	query.append("  AND x.wkor_date = '"+day+"'						");
		}
    	query.append("  AND x.comp_no 				= '"+compNo+"'				");
    	//법정설비여부
    	if(!"".equals(isLawEq)){
        	query.append("AND x.wkor_id IN (SELECT a.wkor_id  					");
        	query.append("					FROM TAWOEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					AND a.equip_id = b.equip_id			");
        	query.getStringEqualQuery("a.comp_no", compNo);
            query.getLikeQuery("b.is_law_eq", isLawEq);
        	query.append("				)										");
        }
    	//상태
    	query.getAndQuery("x.wo_status",status);
    	//부서
    	query.getDeptLevelQuery("x.dept_id", deptId, deptDesc, compNo);
    	//위치
    	if(!"".equals(eqLocId)||!"".equals(eqLocDesc)){
        	query.append("AND x.wkor_id IN (SELECT a.wkor_id  					");
        	query.append("					FROM TAWOEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					AND a.equip_id = b.equip_id			");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getEqLocLevelQuery("b.eqloc_id", eqLocId, eqLocDesc, compNo);
        	query.append("				)										");
        }
    	//종류
    	if(!"".equals(eqCtgId)||!"".equals(eqCtgDesc)){
        	query.append("AND x.wkor_id IN (SELECT a.wkor_id  					");
        	query.append("					FROM TAWOEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					AND a.equip_id = b.equip_id			");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getEqCtgLevelQuery("b.eqctg_id", eqCtgId, eqCtgDesc, compNo); 
        	query.append("				)										");
        }
    	//담당자(정)
    	if(!"".equals(mainMngId)||!"".equals(mainMngName)){
        	query.append("AND x.wkor_id IN (SELECT a.wkor_id  					");
        	query.append("					FROM TAWOEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					AND a.equip_id = b.equip_id			");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getCodeLikeQuery("b.main_mng_id", 
        			"(SELECT emp_name FROM TAEMP WHERE emp_id = b.main_mng_id AND comp_no = '"+compNo+"')", mainMngId, mainMngName);
        	query.append("				)										");
        }
    	//담당자(부)
    	if(!"".equals(subMngId)||!"".equals(subMngName)){
        	query.append("AND x.wkor_id IN (SELECT a.wkor_id  					");
        	query.append("					FROM TAWOEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					AND a.equip_id = b.equip_id			");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getCodeLikeQuery("b.sub_mng_id", 
        			"(SELECT emp_name FROM TAEMP WHERE emp_id = b.sub_mng_id AND comp_no = '"+compNo+"')", subMngId, subMngName);
        	query.append("				)										");
        }
    	//설비
    	if(!"".equals(equipId)||!"".equals(equipDesc)){
        	query.append("AND x.wkor_id IN (SELECT a.wkor_id  					");
        	query.append("					FROM TAWOEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					AND a.equip_id = b.equip_id			");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getCodeLikeQuery("b.equip_id", 
        			"b.description+b.item_no", equipId, equipDesc);
        	query.append("				)										");
        }
    	//내/외자 구분
    	if(!"".equals(plfTypeId)||!"".equals(plfTypeDesc)){
        	query.append("AND x.wkor_id IN (SELECT a.wkor_id  					");
        	query.append("					FROM TAWOEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					AND a.equip_id = b.equip_id			");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getSysCdQuery("b.plf_type", plfTypeId, plfTypeDesc, "PLF_TYPE", compNo, user.getLangId());
        	query.append("				)										");
        }
        //설비유형
        if(!"".equals(eqCtgTypeId)||!"".equals(eqCtgTypeDesc)){
        	query.append("AND x.wkor_id IN (SELECT a.wkor_id  					");
        	query.append("					FROM TAWOEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					AND a.equip_id = b.equip_id			");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getSysCdQuery("b.eqctg_type", eqCtgTypeId, eqCtgTypeDesc, "EQCTG_TYPE", compNo, user.getLangId());
        	query.append("				)										");
        }
    	//작업형태
    	query.getSysCdQuery("x.pm_type", pmTypeId, pmTypeDesc, "x.wo_type+'_TYPE'", compNo, user.getLangId());
        //작업종류
      	query.getSysCdQuery("x.wo_type", woTypeId, woTypeDesc, "WO_TYPE", compNo, user.getLangId());
      	query.getSysCdQuery("x.shift_type", shiftId, shiftDesc, "SHIFT_TYPE", compNo, user.getLangId());
      	query.getAndQuery("x.wo_type", clickedWoType);
      	//작업그룹
      	query.getWkCtrLevelQuery("x.wkctr_id", wkCtrId, wkCtrDesc, compNo);
        
        return query.toString();
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaWoWeekWoListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSched(String id, String compNo)
    {
    	int rtnValue  = 0;
    	
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	query.append("SELECT wo_status					");
        query.append("FROM TAWORKORDER					");
    	query.append("WHERE wkor_id	 = '"+id+"'			");
    	query.append("  AND comp_no	 = '"+compNo+"'		");
        
		String woStatus = QuerySqlBuffer.listToString(this.getJdbcTemplate().queryForList(query.toString()));
		query = new QuerySqlBuffer();
		query.append("SELECT wo_type					");
        query.append("FROM TAWORKORDER					");
    	query.append("WHERE wkor_id	 = '"+id+"'			");
    	query.append("  AND comp_no	 = '"+compNo+"'		");
        
		String woType = QuerySqlBuffer.listToString(this.getJdbcTemplate().queryForList(query.toString()));
		
		query = new QuerySqlBuffer();
		query.append("SELECT wo_gen_type				");
        query.append("FROM TAWORKORDER					");
    	query.append("WHERE wkor_id	 = '"+id+"'			");
    	query.append("  AND comp_no	 = '"+compNo+"'		");
        
		String woGenType = QuerySqlBuffer.listToString(this.getJdbcTemplate().queryForList(query.toString()));
		
		if (!"C".equals(woStatus)&&woStatus!=null&&!"WOPOINT".equals(woGenType)&&woGenType!=null) {
			query = new QuerySqlBuffer();
	    	query.append("DELETE FROM TAWORKORDER			");
	    	query.append("WHERE wkor_id	 = '"+id+"'			");
	    	query.append("  AND comp_no	 = '"+compNo+"'		");
	    	
	    	rtnValue = this.getJdbcTemplate().update(query.toString());
	    	query = new QuerySqlBuffer();
	    	query.append("DELETE FROM TAWOFAIL				");
	    	query.append("WHERE wkor_id		= '"+id+"'		");
	    	query.append("  AND comp_no		= '"+compNo+"'	");
	    	rtnValue = this.getJdbcTemplate().update(query.toString());
	    	
	    	query = new QuerySqlBuffer();
	    	query.append("DELETE FROM TAWOCRAFT				");
	    	query.append("WHERE wkor_id		= '"+id+"'		");
	    	query.append("  AND comp_no		= '"+compNo+"'	");
	    	rtnValue = this.getJdbcTemplate().update(query.toString());

	    	query = new QuerySqlBuffer();
	    	query.append("DELETE FROM TAWOPARTS				");
	    	query.append("WHERE wkor_id		= '"+id+"'		");
	    	query.append("  AND comp_no		= '"+compNo+"'	");
	    	rtnValue = this.getJdbcTemplate().update(query.toString());

	    	query = new QuerySqlBuffer();
	    	query.append("DELETE FROM TAWOPOINT				");
	    	query.append("WHERE wkor_id		= '"+id+"'		");
	    	query.append("  AND comp_no		= '"+compNo+"'	");
	    	rtnValue = this.getJdbcTemplate().update(query.toString());
		}
    	return rtnValue;
    }
    
    public int create4wp(String wkorId, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("EXEC dbo.SP_WOMAKE_4WP_BYONE      ");
    	query.append("                  '"+compNo+"'	");
    	query.append("                 ,"+wkorId+"		");
    	query.append("                 ;           		");
    	
    	this.getJdbcTemplate().execute(query.toString());
    	
    	return 0;
    }
    
    /**
     * 리포트 바디
     * @author kim21017
     * @version $Id: MaWoWeekWoListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param maWoWeekWoCommonDTO
     * @return
     */
    public List findReportWoList(String id, MaWoWeekWoCommonDTO maWoWeekWoCommonDTO ) {

		QuerySqlBuffer query = new QuerySqlBuffer();
		String lang = maWoWeekWoCommonDTO.getUserLang();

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
        query.append("		,CONVERT(VARCHAR, CONVERT(DATE,x.start_date), 23)+' '+				");
        query.append("		SUBSTRING(x.start_time,1,2)+':'+SUBSTRING(x.start_time,3,4)+' ~ '+	");
        query.append("		CONVERT(VARCHAR, CONVERT(DATE,x.end_date), 23)+' '+					");
        query.append("		SUBSTRING(x.end_time,1,2)+':'+SUBSTRING(x.end_time,3,4) woDate		");
        query.append("		,x.work_time workTime												");
        query.append("		,x.description woDesc												");
        query.append("		,STUFF((SELECT ',' + b.description									");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b									");
        query.append("			WHERE a.comp_no = b.comp_no										");
        query.append("				AND a.equip_id = b.equip_id									");
        query.append("				AND a.wkor_id = x.wkor_id									");
        query.append("				AND a.comp_no = x.comp_no									");
        query.append("			FOR XML PATH('')), 1, 1, '') 					AS eqDesc		");
        query.append("		,(SELECT full_desc													");
        query.append("			FROM TAEQLOC													");
        query.append("			WHERE comp_no = x.comp_no										");
        query.append("			 AND eqloc_id = x.eqloc_id	) 					AS eqLocDesc	");
        query.append("		,dbo.SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','','"+lang+"') woTypeDesc				");
        query.append("		,dbo.SFACODE_TO_DESC(x.pm_type,x.wo_type+'_TYPE','SYS','','"+lang+"') pmTypeDesc	");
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
        query.append("		,x.perform perform,													");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woResultReport' AND key_type='LABEL') woResultReport,		");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='number' AND key_type='LABEL') num,							");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woDate' AND key_type='LABEL') workDate,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woEquip' AND key_type='LABEL') woEquip,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='equipNo' AND key_type='LABEL') equipNo,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='costTime' AND key_type='LABEL') costTime,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='checkPoint' AND key_type='LABEL') 'checkPoint',				");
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
        query.append("FROM TAWORKORDER x														");
        query.append("WHERE x.comp_no = '"+maWoWeekWoCommonDTO.getCompNo()+"'				");
        query.append("  AND x.wkor_id = "+id+"													");

		return getJdbcTemplate().queryForList(query.toString());
	}

    /**
     * 리포트 작업자
     * @author kim21017
     * @version $Id: MaWoWeekWoListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param maWoWeekWoCommonDTO
     * @return
     */
    public List findReportWoCraftList(String id, MaWoWeekWoCommonDTO maWoWeekWoCommonDTO ) {

		QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT																		");
        query.append("		(SELECT emp_no															");
        query.append("			FROM TAEMP															");
        query.append("			WHERE comp_no = x.comp_no											");
        query.append("			  AND emp_id = x.emp_id) craftEmpNo									");
        query.append("		,(SELECT emp_name														");
        query.append("			FROM TAEMP															");
        query.append("			WHERE comp_no = x.comp_no											");
        query.append("			  AND emp_id = x.emp_id) craftEmpDesc								");
        query.append("		,CONVERT(VARCHAR, CONVERT(DATE,x.start_date), 23)+' '+					");
        query.append("		SUBSTRING(x.start_time,1,2)+':'+SUBSTRING(x.start_time,3,4) craftStartDate	");
        query.append("		,CONVERT(VARCHAR, CONVERT(DATE,x.end_date), 23)+' '+					");
        query.append("		SUBSTRING(x.end_time,1,2)+':'+SUBSTRING(x.end_time,3,4) craftEndDate	");
        query.append("		,CONVERT(VARCHAR, x.work_time) craftWorkTime							");
        query.append("		,x.remark craftRemark													");
        query.append("FROM TAWOCRAFT x																");
        query.append("WHERE x.comp_no = '"+maWoWeekWoCommonDTO.getCompNo()+"'						");
        query.append("  AND x.wkor_id = "+id+"														");
        query.append("UNION ALL																		");
        query.append("SELECT '','','','','',''														");

		return getJdbcTemplate().queryForList(query.toString());
	}

    /**
     * 리포트 투입부품
     * @author kim21017
     * @version $Id: MaWoWeekWoListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param maWoWeekWoCommonDTO
     * @return
     */
    public List findReportWoPartList(String id, MaWoWeekWoCommonDTO maWoWeekWoCommonDTO ) {

		QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT														");
        query.append("		y.part_no partNo										");
        query.append("		,y.description+', '+CONVERT(VARCHAR,y.pt_size) partDesc	");
        query.append("		,CONVERT(VARCHAR, x.use_qty) partUseQty					");
        query.append("FROM TAWOPARTS x, TAPARTS y									");
        query.append("WHERE x.comp_no = y.comp_no									");
        query.append("  AND x.part_id = y.part_id									");
        query.append("  AND x.comp_no = '"+maWoWeekWoCommonDTO.getCompNo()+"'		");
        query.append("  AND x.wkor_id = "+id+"										");
        query.append("UNION ALL														");
        query.append("SELECT '','',''												");

		return getJdbcTemplate().queryForList(query.toString());
	}
    
    /**
     * 리포트 검사항목
     * @author kim21017
     * @version $Id: MaWoWeekWoListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param maWoWeekWoCommonDTO
     * @return
     */
    public List findReportWoPointList(String id, MaWoWeekWoCommonDTO maWoWeekWoCommonDTO ) {

		QuerySqlBuffer query = new QuerySqlBuffer();

		String lang = maWoWeekWoCommonDTO.getUserLang();
		query.append("SELECT CONVERT(VARCHAR, y.step_num) AS POSEQNO,									");
        query.append("		(SELECT description															");
        query.append("		  FROM TAEQASMB																");
        query.append("		  WHERE comp_no = x.comp_no													");
        query.append("		  AND eqasmb_id = y.eqasmb_id)+'/'+											");
        query.append("		y.check_point AS POCHECKPOINT,												");
        query.append("		y.check_method+'/'+y.fit_basis AS POFITBASIS,								");
        query.append("		dbo.SFACODE_TO_DESC(y.check_type,'CHECK_TYPE','SYS',x.comp_no,'"+lang+"') AS POCHECKTYPE,	");
        query.append("		CONVERT(VARCHAR,y.check_min)+'/'+CONVERT(VARCHAR,y.check_basis_val)+'/'+CONVERT(VARCHAR,y.check_max)+'('+y.uom+')' AS POUOM,");
        query.append("		CASE z.wo_status WHEN 'C' THEN 												");
        query.append("		dbo.SFACODE_TO_DESC(x.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS',x.comp_no,'"+lang+"')	");
        query.append("		ELSE '' END +'' AS POSTATUS,												");
        query.append("		CASE z.wo_status WHEN 'C' THEN CONVERT(VARCHAR,x.result_value) ELSE '' END +'' AS POVALUE	");
        query.append("FROM TAWOPOINT x, TAPMPOINT y, TAWORKORDER z										");
        query.append("WHERE x.comp_no = y.comp_no														");
        query.append("AND x.comp_no = z.comp_no															");
        query.append("AND x.wkor_id = z.wkor_id															");
        query.append("	AND x.pm_point_id = y.pm_point_id												");
        query.getAndQuery("x.wkor_id", id);
        query.getAndQuery("x.comp_no", maWoWeekWoCommonDTO.getCompNo());
        query.append("UNION ALL																			");
        query.append("SELECT '','','','','','',''														");

		return getJdbcTemplate().queryForList(query.toString());
	}
    
    /**
     * 리포트 작업설비항목
     * @author kim21017
     * @version $Id: MaWoWeekWoListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param maWoWeekWoCommonDTO
     * @return
     */
    public List findReportWoEqList(String id, MaWoWeekWoCommonDTO maWoWeekWoCommonDTO ) {

		QuerySqlBuffer query = new QuerySqlBuffer();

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
        query.getAndQuery("x.wkor_id", id);
        query.getAndQuery("x.comp_no", maWoWeekWoCommonDTO.getCompNo());

		return getJdbcTemplate().queryForList(query.toString());
	}
}