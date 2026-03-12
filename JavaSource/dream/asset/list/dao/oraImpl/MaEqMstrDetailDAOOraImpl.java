package dream.asset.list.dao.oraImpl;

import java.util.List;

import common.bean.MwareConfig;
import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.asset.list.dao.MaEqMstrDetailDAO;
import dream.asset.list.dto.MaEqBuildMstrDetailDTO;
import dream.asset.list.dto.MaEqDeviceMstrDetailDTO;
import dream.asset.list.dto.MaEqMoldMstrDetailDTO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqMstrDetailDTO;
import dream.asset.list.dto.MaEqNaviMstrDetailDTO;
import dream.asset.list.dto.MaEqToolMstrDetailDTO;

/**
 * 설비마스터 - 상세 dao
 * 
 * @author kim21017
 * @version $Id: MaEqMstrDetailDAO.java,v 1.0 2015/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 * @spring.bean id="maEqMstrDetailDAOTarget"
 * @spring.txbn id="maEqMstrDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaEqMstrDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MaEqMstrDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param compNo
     * @return
     */
    public MaEqMstrDetailDTO findDetail(String equipId, User user)
    {
        QueryBuffer query = new QueryBuffer();
        query.append("SELECT															");
        query.append("		x.equip_id									equipId			");
        query.append("		,x.item_no									itemNo			");
        query.append("		,x.description								equipDesc		");
        query.append("		,x.eqloc_id									eqLocId			");
        query.append("		,(SELECT full_desc											");
        query.append("		   FROM TAEQLOC												");
        query.append("		  WHERE comp_no = x.comp_no									");
        query.append("		    AND eqloc_id = x.eqloc_id)				eqLocDesc		");
        query.append("		,x.eqctg_id									eqCtgId			");
        query.append("		,(SELECT full_desc											");
        query.append("		   FROM TAEQCTG												");
        query.append("		  WHERE comp_no = x.comp_no									");
        query.append("		    AND eqctg_id = x.eqctg_id)				eqCtgDesc		");
        query.append("		,x.maker									maker			");
        query.append("		,x.model_no									modelNo			");
        query.append("	    ,x.eq_status								eqStatusId		");
        query.append("		,SFACODE_TO_DESC(x.eq_status,'EQ_STATUS','SYS','','"+user.getLangId()+"') eqStatusDesc	");
        query.append("		,x.eqctg_type								eqCtgTypeId		");
        query.append("		,SFACODE_TO_DESC(x.eqctg_type,'EQCTG_TYPE','SYS','','"+user.getLangId()+"') eqCtgTypeDesc	");
        query.append("		,x.plf_type									plfTypeId		");
        query.append("		,SFACODE_TO_DESC(x.plf_type,'PLF_TYPE','SYS','','"+user.getLangId()+"')	plfTypeDesc	");
        query.append("		,x.setup_date								setupDate		");
        query.append("		,x.capacity									capacity		");
        query.append("		,x.util_capa								utilCapa		");
        query.append("		,x.buy_amt									buyAmt			");
        query.append("		,x.buy_date									buyDate			");
        query.append("		,x.air_safety								airSafety		");
        query.append("		,SFACODE_TO_DESC(x.air_safety,'AIR_SAFETY','SYS','','"+user.getLangId()+"')	airSafetyDesc	");
        query.append("		,x.dept_id									deptId			");
        query.append("		,(SELECT description										");
        query.append("		   FROM TADEPT												");
        query.append("		  WHERE comp_no = x.comp_no									");
        query.append("		    AND dept_id = x.dept_id)				deptDesc		");
        query.append("		,x.main_mng_id								mainMngId		");
        query.append("		,(SELECT emp_name											");
        query.append("		   FROM TAEMP												");
        query.append("		  WHERE comp_no = x.comp_no									");
        query.append("		    AND emp_id = x.main_mng_id)				mainMngName		");
        query.append("		,x.sub_mng_id								subMngId		");
        query.append("		,(SELECT emp_name											");
        query.append("		   FROM TAEMP												");
        query.append("		  WHERE comp_no = x.comp_no									");
        query.append("		    AND emp_id = x.sub_mng_id)				subMngName		");
        query.append("		 ,x.remark									remark			");
        query.append("		 ,x.ord_no									ordNo			");
        query.append("		 ,x.old_eq_no								oldEqNo				");
        query.append("		 ,x.serial_no								serialNo			");
        query.append("		 ,x.as_vendor								asVendor			");
        query.append("		 ,x.as_name									asName				");
        query.append("		 ,x.as_phone								asPhone				");
        query.append("		 ,x.eq_grade								eqGradeId			");
        query.append("		,x.excel_no									excelNo				");
        query.append("		,SFACODE_TO_DESC(x.eq_grade,'EQ_GRADE','SYS','','"+user.getLangId()+"')	eqGradeDesc ");
        query.append("		,x.p_equip_id							    parentEquipId		");
        query.append("		,y.item_no								    parentItemNo	    ");
        query.append("		,y.description								parentEquipDesc 	");
        query.append("		,x.is_last_version							isLastVersion 		");
        query.append("		,x.revisionhist_id							revisionHistId		");
        query.append("		,x.revision_status							revisionStatusId	");
        query.append("      ,x.run_date                                 runDate             ");
        query.append("      ,x.emg_grade                                emgGrade            ");
        query.append("		,SFACODE_TO_DESC(x.emg_grade,'EMG_GRADE','SYS','','"+user.getLangId()+"')	emgGradeDesc	");
        query.append("      ,x.imp_grade                                impGrade            ");
        query.append("		,SFACODE_TO_DESC(x.imp_grade,'IMP_GRADE','SYS','','"+user.getLangId()+"')	impGradeDesc	");
        query.append("      ,x.limit_year                               limitYear           ");
        query.append("      ,(SELECT SUM(a.tot_maint_price)            						");
        query.append("        FROM TAEQPART a          										");
        query.append("        WHERE a.equip_id = x.equip_id) 			totMaintPrice       ");
        query.append("      ,x.eq_family 			                    eqFamily            ");
        query.append("      ,x.drun_hour 			                    drunHour            ");
        query.append("      ,SFACODE_TO_DESC(x.eq_family,'EQ_FAMILY','SYS','','"+user.getLangId()+"')   eqFamilyDesc    ");
        query.append("		,(SELECT manual_init_date									");
        query.append("		   FROM TASTWRKLST											");
        query.append("		  WHERE comp_no = x.comp_no									");
        query.append("		    AND equip_id = x.equip_id)				manualInitDate	");
        query.append("		,(SELECT manual_title											");
        query.append("		   FROM TASTWRKLST											");
        query.append("		  WHERE comp_no = x.comp_no									");
        query.append("		    AND equip_id = x.equip_id)				manualTitle		");
        query.append("FROM   TAEQUIPMENT x left outer join TAEQUIPMENT y on x.comp_no = y.comp_no and x.p_equip_id = y.equip_id  ");
        query.append("WHERE  x.equip_id = ?													");
        query.append("  AND  x.comp_no  = ?													");
        
        Object[] objects = new Object[] {
        		equipId,
        		user.getCompNo()
    	};
        MaEqMstrDetailDTO maEqMstrDetailDTO = 
        		(MaEqMstrDetailDTO)getJdbcTemplate().query(query.toString(),objects, new MwareExtractor(new MaEqMstrDetailDTO()));
        
        return maEqMstrDetailDTO;
    }
    
    public MaEqMoldMstrDetailDTO findMoldDetail(String equipId, User user)
    {
    	QueryBuffer query = new QueryBuffer();
        query.append("SELECT															");
        query.append("		x.equip_id									equipId,		");
        query.append("		x.eqmold_atype								eqMoldAtype,	");
        query.append("		SFACODE_TO_DESC(x.eqmold_atype,'EQMOLD_ATYPE','SYS','','"+user.getLangId()+"')	eqMoldAtypeDesc,");
        query.append("		x.eqmold_btype								eqMoldBtype,	");
        query.append("		SFACODE_TO_DESC(x.eqmold_btype,'EQMOLD_BTYPE','SYS','','"+user.getLangId()+"')	eqMoldBtypeDesc");
        query.append("FROM   TAEQMOLD x													");
        query.append("WHERE  x.equip_id = ?												");
        query.append("  AND  x.comp_no  = ?												");
        
        Object[] objects = new Object[] {
        		equipId,
        		user.getCompNo()
    	};
        
    	MaEqMoldMstrDetailDTO maEqMoldMstrDetailDTO = 
        		(MaEqMoldMstrDetailDTO)getJdbcTemplate().query(query.toString(),objects, new MwareExtractor(new MaEqMoldMstrDetailDTO()));
        
        return maEqMoldMstrDetailDTO;
    }
    
    public MaEqToolMstrDetailDTO findToolDetail(String equipId, User user)
    {
    	QueryBuffer query = new QueryBuffer();
        query.append("SELECT															");
        query.append("		x.equip_id									equipId		    ");
        query.append("		,x.measure_unit								measureUnit	    ");
        query.append("		,x.guage_type								guaTypeId		");
        query.append("		,SFACODE_TO_DESC(x.guage_type,'GUAGE_TYPE','USR','"+user.getCompNo()+"','"+user.getLangId()+"')	guaTypeDesc	");
        query.append("		,x.is_standard_eq							isStandardEq	");
        query.append("		,x.base_equip_id								baseEquipId	");
        query.append("		,(SELECT a.description										");
        query.append("		   FROM TAEQUIPMENT a										");
        query.append("		  WHERE a.comp_no = x.comp_no								");
        query.append("			AND	a.equip_id = x.base_equip_id) 		baseEquipDesc	");
        query.append("		,x.min_unit_value							minUnitVal		");
        query.append("		,x.min_value								minVal			");
        query.append("		,x.max_value								maxVal			");
        query.append("		,x.measure_tool								measureTool	    ");
        query.append("		,x.measure_categ							measureCateg	");
        query.append("		,x.pmc_type								    pmcTypeId		");
        query.append("		,SFACODE_TO_DESC(x.pmc_type,'PMC_TYPE','SYS','','"+user.getLangId()+"')	pmcTypeDesc	");
        query.append("		,x.pmcalibstdtp_id							pmCalibStdTpId	");
        query.append("		,(SELECT a.measure_range									");
        query.append("		   FROM TAPMCALIBSTDTP a									");
        query.append("		  WHERE a.comp_no = x.comp_no								");
        query.append("			AND	a.pmcalibstdtp_id = x.pmcalibstdtp_id) pmCalibStdTpRange	");
        query.append("		,x.cycle									AS cycle		");
        query.append("		,x.period_type								AS periodTypeId	");
        query.append("		,x.art_cls_no								AS artClsNo		");
        query.append("		,x.acqu_account								AS acquAccount	");
        query.append("		,SFACODE_TO_DESC(x.period_type,'PERIOD_TYPE','SYS','','"+user.getLangId()+"')	AS periodTypeDesc	");
        query.append("FROM   TAEQTOOL x                                                  ");
        query.append("WHERE  x.equip_id = ?												");
        query.append("  AND  x.comp_no  = ?												");
        
        Object[] objects = new Object[] {
        		equipId,
        		user.getCompNo()
    	};
        
        MaEqToolMstrDetailDTO maEqToolMstrDetailDTO = 
        		(MaEqToolMstrDetailDTO)getJdbcTemplate().query(query.toString(),objects, new MwareExtractor(new MaEqToolMstrDetailDTO()));
        
        return maEqToolMstrDetailDTO;
    }
    
    public MaEqBuildMstrDetailDTO findBuildDetail(String equipId, User user)
    {
    	QueryBuffer query = new QueryBuffer();
        query.append("SELECT													");
        query.append("		x.equip_id							equipId,		");
        query.append("		x.addr								eqBuildAddr,		");
        query.append("		x.area								eqBuildArea,		");
        query.append("		x.struct							eqBuildStruct,	");
        query.append("		x.floor								eqBuildFloor,	");
        query.append("		x.section							eqBuildSection	");
        query.append("FROM   TAEQBUILDING x										");
        query.append("WHERE  x.equip_id = ?										");
        query.append("  AND  x.comp_no  = ?										");
        
        Object[] objects = new Object[] {
        		equipId,
        		user.getCompNo()
    	};
        
        MaEqBuildMstrDetailDTO maEqBuildMstrDetailDTO = 
        		(MaEqBuildMstrDetailDTO)getJdbcTemplate().query(query.toString(),objects, new MwareExtractor(new MaEqBuildMstrDetailDTO()));
        
        return maEqBuildMstrDetailDTO;
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public int insertDetail(MaEqMstrDetailDTO maEqMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAEQUIPMENT						");
    	query.append("	(comp_no,		equip_id,		item_no,	");
    	query.append("	 description,	eqloc_id,		eqctg_id,	");
    	query.append("	 eq_status,		dept_id,		main_mng_id,");
    	query.append("	 sub_mng_id,	setup_date,		buy_amt,	");
    	query.append("	 plf_type,		maker,			model_no,	");
    	query.append("	 capacity,		util_capa,		air_safety,	");
    	query.append("	 ord_no,		remark,			old_eq_no,	");
    	query.append("	 serial_no,		as_vendor,		as_name,	");
    	query.append("	 as_phone,		eq_grade,       plant,		");
    	query.append("	 eqctg_type,    p_equip_id,		run_date,   ");
    	query.append("   limit_year,    emg_grade,      imp_grade,  ");
    	query.append("   eq_family,		buy_date,       drun_hour   ");
    	query.append("	)	VALUES									");
    	query.append("	(?,				?,				?,			");
    	query.append("	 ?,				?,				?,			");
    	query.append("	 ?,				?,				?,			");
    	query.append("	 ?,				?,				?,			");
    	query.append("	 ?,				?,				?,			");
    	query.append("	 ?,				?,				?,			");
    	query.append("	 ?,				?,				?,			");
    	query.append("	 ?,				?,				?,			");
    	query.append("	 ?,				?,				?,			");
    	query.append("	 ?,             ?,              ?,		    ");
    	query.append("   ?,             ?,              ?,          ");
    	query.append("   ?,				?,              ?           ");
    	query.append("	)											");
    	
    	Object[] objects = new Object[] {
    			maEqMstrDetailDTO.getCompNo(),
    			maEqMstrDetailDTO.getEquipId(),
    			maEqMstrDetailDTO.getItemNo(),
    			maEqMstrDetailDTO.getEquipDesc(),
    			maEqMstrDetailDTO.getEqLocId(),
    			maEqMstrDetailDTO.getEqCtgId(),
    			maEqMstrDetailDTO.getEqStatusId(),
    			maEqMstrDetailDTO.getDeptId(),
    			maEqMstrDetailDTO.getMainMngId(),
    			maEqMstrDetailDTO.getSubMngId(),
    			maEqMstrDetailDTO.getSetupDate(),
    			maEqMstrDetailDTO.getBuyAmt(),
    			maEqMstrDetailDTO.getPlfTypeId(),
    			maEqMstrDetailDTO.getMaker(),
    			maEqMstrDetailDTO.getModelNo(),
    			maEqMstrDetailDTO.getCapacity(),
    			maEqMstrDetailDTO.getUtilCapa(),
    			maEqMstrDetailDTO.getAirSafety(),
    			maEqMstrDetailDTO.getOrdNo(),
    			maEqMstrDetailDTO.getRemark(),
    			maEqMstrDetailDTO.getOldEqNo(),
    			maEqMstrDetailDTO.getSerialNo(),
    			maEqMstrDetailDTO.getAsVendor(),
    			maEqMstrDetailDTO.getAsName(),
    			maEqMstrDetailDTO.getAsPhone(),
    			maEqMstrDetailDTO.getEqGradeId(),
    			maEqMstrDetailDTO.getPlant(),
    			maEqMstrDetailDTO.getEqCtgTypeId(),
    			maEqMstrDetailDTO.getParentEquipId(),
    			maEqMstrDetailDTO.getRunDate(),
    			maEqMstrDetailDTO.getLimitYear(),
    			maEqMstrDetailDTO.getEmgGrade(),
    			maEqMstrDetailDTO.getImpGrade(),
    			maEqMstrDetailDTO.getEqFamily(),
    			maEqMstrDetailDTO.getBuyDate(),
    			maEqMstrDetailDTO.getDrunHour()
    	};
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int mergeMoldDetail(MaEqMstrDetailDTO maEqMstrDetailDTO,MaEqMoldMstrDetailDTO maEqMoldMstrDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("MERGE INTO TAEQMOLD a																		");
    	query.append("USING(	SELECT 	? compNo,																");
    	query.append("					? equipId,																");
    	query.append("					? eqMoldAtype,															");
    	query.append("					? eqMoldBtype															");
    	query.append("			FROM DUAL) b																	");
    	query.append("ON(	a.comp_no = b.compNo																");
    	query.append("	AND a.equip_id = b.equipId	)															");
    	query.append("WHEN MATCHED THEN																			");
    	query.append("	UPDATE SET 	a.eqmold_atype = b.eqMoldAtype,												");
    	query.append("				a.eqmold_btype = b.eqMoldBtype												");
    	query.append("WHEN NOT MATCHED THEN																		");
	    query.append("	INSERT (a.comp_no,		a.equip_id,		a.eqmold_atype,			a.eqmold_btype	)		");
    	query.append("	VALUES (b.compNo,		b.equipId,		b.eqMoldAtype,			b.eqMoldBtype	)		");
    	
    	
    	Object[] objects = new Object[] {
    			user.getCompNo(),
    			maEqMstrDetailDTO.getEquipId(),
    			maEqMoldMstrDetailDTO.getEqMoldAtype(),
    			maEqMoldMstrDetailDTO.getEqMoldBtype()
    	};
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
    
    public void mergeNaviDetail(MaEqMstrDetailDTO maEqMstrDetailDTO, MaEqNaviMstrDetailDTO maEqNaviMstrDetailDTO,User user) 
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("MERGE INTO TAEQNAVIGATION a																");
    	query.append("USING(	SELECT 																	");
    	query.append("                  ? compNo                                		");
    	query.append("                 ,? equipId                                		");
    	query.append("                 ,? isRadiost                                		");
    	query.append("                 ,? radiostType                            	");
    	query.append("                 ,? radiostLicenseNo                	");
    	query.append("                 ,? frequency                                        	");
    	query.append("                 ,? channel                                           	");
    	query.append("                 ,? useYear                                    	");
    	query.append("                 ,? output                                            	");
    	query.append("                 ,? callSign                                	");
    	query.append("                 ,? antennaType                            	");
    	query.append("                 ,? waveType                                	");
    	query.append("                 ,? radiostPmDate                    	");
    	query.append("                 ,? radiostInspCycle                	");
    	query.append("                 ,? radiostValPeriod                	");
    	query.append("                 ,? radiostLastInspDate        	");
    	query.append("                 ,? radiostInspAgency            	");
    	query.append("                 ,? radiostFunc                            	");
    	query.append("                 ,? isFins                                    	");
    	query.append("                 ,? finsAirportDesc                	");
    	query.append("                 ,? airportLoc                            	");
    	query.append("                 ,? eqDesc                                    	");
    	query.append("                 ,? runDate                                    	");
    	query.append("                 ,? firstAdjRemark                    	");
    	query.append("                 ,? operinspPassDate                	");
    	query.append("                 ,? operinspRemark                    	");
    	query.append("                 ,? latitude                                            	");
    	query.append("                 ,? longitude                                        	");
    	query.append("                 ,? altitude                                            	");
    	query.append("                 ,? rwyCenterLen                        	");
    	query.append("                 ,? rwyEndLen                            	");
    	query.append("                 ,? lenFromAirport                    	");
    	query.append("                 ,? lenFromCity                        	");
    	query.append("                 ,? maintenanceManager            	");
    	query.append("                 ,? maintenancePhone                	");
    	query.append("                 ,? radiostDesc                            	");
    	query.append("                 ,? radiostFreq                            	");
    	query.append("                 ,? cntreqLoc                                	");
    	query.append("                 ,? notam                                            	");
    	query.append("                 ,? eqOwner                                    	");
    	query.append("                 ,? addRemark                                	");
    	query.append("                 ,? creDate                                    	");
    	query.append("                 ,? creBy                                        	");
    	query.append("                 ,? creuserPosition        	                                        ");
    	query.append("                 ,? cycle                                                             ");
    	query.append("                 ,? periodType                                                        ");
    	query.append("                 ,? isFunc                                                        ");
    	query.append("                 ,? funcCycle                                                        ");
    	query.append("                 ,? funcPeriodType                                                        ");
    	query.append("                 ,? funcWeekNd                                                        ");
    	query.append("                 ,? funcDow                                                        ");
    	query.append("                 ,? radiostPeriodType                                                        ");
    	query.append("			FROM DUAL) b																");
    	query.append("ON(	a.comp_no = b.compNo															");
    	query.append("	AND a.equip_id = b.equipId	)														");
    	query.append("WHEN MATCHED THEN																		");
    	query.append("	UPDATE SET 													");
    	query.append("             a.is_radiost = b.isRadiost                                		");
    	query.append("            ,a.radiost_type = b.radiostType                            	");
    	query.append("            ,a.radiost_license_no = b.radiostLicenseNo                	");
    	query.append("            ,a.frequency  = b.frequency                                      	");
    	query.append("            ,a.channel  = b.channel                                         	");
    	query.append("            ,a.use_year = b.useYear                                    	");
    	query.append("            ,a.output  = b.output                                          	");
    	query.append("            ,a.call_sign = b.callSign                                	");
    	query.append("            ,a.antenna_type = b.antennaType                            	");
    	query.append("            ,a.wave_type = b.waveType                                	");
    	query.append("            ,a.radiost_pm_date = b.radiostPmDate                    	");
    	query.append("            ,a.radiost_insp_cycle = b.radiostInspCycle                	");
    	query.append("            ,a.radiost_val_period = b.radiostValPeriod                	");
    	query.append("            ,a.radiost_last_insp_date = b.radiostLastInspDate        	");
    	query.append("            ,a.radiost_insp_agency = b.radiostInspAgency            	");
    	query.append("            ,a.radiost_func = b.radiostFunc                            	");
    	query.append("            ,a.is_fins = b.isFins                                    	");
    	query.append("            ,a.fins_airport_desc = b.finsAirportDesc                	");
    	query.append("            ,a.airport_loc = b.airportLoc                            	");
    	query.append("            ,a.eq_desc = b.eqDesc                                    	");
    	query.append("            ,a.run_date = b.runDate                                    	");
    	query.append("            ,a.first_adj_remark = b.firstAdjRemark                    	");
    	query.append("            ,a.operinsp_pass_date = b.operinspPassDate                	");
    	query.append("            ,a.operinsp_remark = b.operinspRemark                    	");
    	query.append("            ,a.latitude   = b.latitude                                         	");
    	query.append("            ,a.longitude = b.longitude                                       	");
    	query.append("            ,a.altitude = b.altitude                                           	");
    	query.append("            ,a.rwy_center_len = b.rwyCenterLen                        	");
    	query.append("            ,a.rwy_end_len = b.rwyEndLen                            	");
    	query.append("            ,a.len_from_airport = b.lenFromAirport                    	");
    	query.append("            ,a.len_from_city = b.lenFromCity                        	");
    	query.append("            ,a.maintenance_manager = b.maintenanceManager            	");
    	query.append("            ,a.maintenance_phone = b.maintenancePhone                	");
    	query.append("            ,a.radiost_desc = b.radiostDesc                            	");
    	query.append("            ,a.radiost_freq = b.radiostFreq                            	");
    	query.append("            ,a.cntreq_loc = b.cntreqLoc                                	");
    	query.append("            ,a.notam = b.notam                                            	");
    	query.append("            ,a.eq_owner = b.eqOwner                                    	");
    	query.append("            ,a.add_remark = b.addRemark                                	");
    	query.append("            ,a.cre_date = b.creDate                                    	");
    	query.append("            ,a.cre_by = b.creBy                                        	");
    	query.append("            ,a.creuser_position = b.creuserPosition                   	");
    	query.append("            ,a.cycle = b.cycle                                            ");
    	query.append("            ,a.period_type = b.periodType                                 ");
    	query.append("            ,a.is_func = b.isFunc                                 		");
    	query.append("            ,a.func_cycle = b.funcCycle                                 	");
    	query.append("            ,a.func_period_type = b.funcPeriodType                        ");
    	query.append("            ,a.func_week_nd = b.funcWeekNd                                ");
    	query.append("            ,a.func_dow = b.funcDow                                 		");
    	query.append("            ,a.radiost_period_type = b.radiostPeriodType                  ");
    	query.append("WHEN NOT MATCHED THEN																		");
	    query.append("	INSERT (a.comp_no				,a.equip_id				,a.is_radiost			,a.radiost_type			");
	    query.append("	        ,a.radiost_license_no	,a.frequency 			,a.channel				,a.use_year			");
	    query.append("	        ,a.output				,a.call_sign 			,a.antenna_type			,a.wave_type			");
	    query.append("	        ,a.radiost_pm_date		,a.radiost_insp_cycle 	,a.radiost_val_period	,a.radiost_last_insp_date			");
	    query.append("	        ,a.radiost_insp_agency	,a.radiost_func 		,a.is_fins				,a.fins_airport_desc			");
	    query.append("	        ,a.airport_loc			,a.eq_desc 				,a.run_date				,a.first_adj_remark			");
	    query.append("	        ,a.operinsp_pass_date	,a.operinsp_remark 		,a.latitude				,a.longitude			");
	    query.append("	        ,a.altitude				,a.rwy_center_len 		,a.rwy_end_len			,a.len_from_airport			");
	    query.append("	        ,a.len_from_city		,a.maintenance_manager 	,a.maintenance_phone	,a.radiost_desc			");
	    query.append("	        ,a.radiost_freq			,a.cntreq_loc 			,a.notam				,a.eq_owner			                                       ");
	    query.append("	        ,a.add_remark			,a.cre_date 			,a.cre_by				,a.creuser_position		,a.cycle	      ,a.period_type      ");
	    query.append("	        ,a.is_func				,a.func_cycle 			,a.func_period_type		,a.func_week_nd			,a.func_dow	      ,a.radiost_period_type      ");
	    query.append("	        )			");
    	query.append("	VALUES (b.compNo				,b.equipId				,b.isRadiost			,b.radiostType			");
    	query.append("	        ,b.radiostLicenseNo		,b.frequency			,b.channel				,b.useYear			");
    	query.append("	        ,b.output				,b.callSign				,b.antennaType			,b.waveType			");
    	query.append("	        ,b.radiostPmDate		,b.radiostInspCycle		,b.radiostValPeriod		,b.radiostLastInspDate			");
    	query.append("	        ,b.radiostInspAgency	,b.radiostFunc			,b.isFins				,b.finsAirportDesc			");
    	query.append("	        ,b.airportLoc			,b.eqDesc				,b.runDate				,b.firstAdjRemark			");
    	query.append("	        ,b.operinspPassDate		,b.operinspRemark		,b.latitude				,b.longitude			");
    	query.append("	        ,b.altitude				,b.rwyCenterLen			,b.rwyEndLen			,b.lenFromAirport			");
    	query.append("	        ,b.lenFromCity			,b.maintenanceManager	,b.maintenancePhone		,b.radiostDesc			");
    	query.append("	        ,b.radiostFreq			,b.cntreqLoc			,b.notam				,b.eqOwner			");
    	query.append("	        ,b.addRemark			,b.creDate				,b.creBy				,b.creuserPosition		,b.cycle           ,b.periodType	");
    	query.append("	        ,b.isFunc				,b.funcCycle			,b.funcPeriodType		,b.funcWeekNd			,b.funcDow         ,b.radiostPeriodType	");
    	query.append("	        )			");
    	
    	
    	Object[] objects = new Object[] {
    			user.getCompNo(),
    			maEqMstrDetailDTO.getEquipId(),
    			maEqNaviMstrDetailDTO.getIsRadiost(),
    			maEqNaviMstrDetailDTO.getRadiostType(),
    			maEqNaviMstrDetailDTO.getRadiostLicenseNo(),
    			maEqNaviMstrDetailDTO.getFrequency(),
    			maEqNaviMstrDetailDTO.getChannel(),
    			maEqNaviMstrDetailDTO.getUseYear(),
    			maEqNaviMstrDetailDTO.getOutput(),
    			maEqNaviMstrDetailDTO.getCallSign(),
    			maEqNaviMstrDetailDTO.getAntennaType(),
    			maEqNaviMstrDetailDTO.getWaveType(),
    			maEqNaviMstrDetailDTO.getRadiostPmDate(),
    			maEqNaviMstrDetailDTO.getRadiostInspCycle(),
    			maEqNaviMstrDetailDTO.getRadiostValPeriod(),
    			maEqNaviMstrDetailDTO.getRadiostLastInspDate(),
    			maEqNaviMstrDetailDTO.getRadiostInspAgency(),
    			maEqNaviMstrDetailDTO.getRadiostFunc(),
    			maEqNaviMstrDetailDTO.getIsFins(),
    			maEqNaviMstrDetailDTO.getFinsAirportDesc(),
    			maEqNaviMstrDetailDTO.getAirportLoc(),
    			maEqNaviMstrDetailDTO.getEqDesc(),
    			maEqNaviMstrDetailDTO.getRunDate(),
    			maEqNaviMstrDetailDTO.getFirstAdjRemark(),
    			maEqNaviMstrDetailDTO.getOperinspPassDate(),
    			maEqNaviMstrDetailDTO.getOperinspRemark(),
    			maEqNaviMstrDetailDTO.getLatitude(),
    			maEqNaviMstrDetailDTO.getLongitude(),
    			maEqNaviMstrDetailDTO.getAltitude(),
    			maEqNaviMstrDetailDTO.getRwyCenterLen(),
    			maEqNaviMstrDetailDTO.getRwyEndLen(),
    			maEqNaviMstrDetailDTO.getLenFromAirport(),
    			maEqNaviMstrDetailDTO.getLenFromCity(),
    			maEqNaviMstrDetailDTO.getMaintenanceManager(),
    			maEqNaviMstrDetailDTO.getMaintenancePhone(),
    			maEqNaviMstrDetailDTO.getRadiostDesc(),
    			maEqNaviMstrDetailDTO.getRadiostFreq(),
    			maEqNaviMstrDetailDTO.getCntreqLoc(),
    			maEqNaviMstrDetailDTO.getNotam(),
    			maEqNaviMstrDetailDTO.getEqOwner(),
    			maEqNaviMstrDetailDTO.getAddRemark(),
    			maEqNaviMstrDetailDTO.getCreDate(),
    			maEqNaviMstrDetailDTO.getCreBy(),
    			maEqNaviMstrDetailDTO.getCreuserPosition(),
    			maEqNaviMstrDetailDTO.getCycle(),
    			maEqNaviMstrDetailDTO.getPeriodType(),
    			maEqNaviMstrDetailDTO.getIsFunc(),
    			maEqNaviMstrDetailDTO.getFuncCycle(),
    			maEqNaviMstrDetailDTO.getFuncPeriodType(),
    			maEqNaviMstrDetailDTO.getFuncWeekNd(),
    			maEqNaviMstrDetailDTO.getFuncDow(),
    			maEqNaviMstrDetailDTO.getRadiostperiodType()
    	};
    	
    	this.getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int mergeToolDetail(MaEqMstrDetailDTO maEqMstrDetailDTO,MaEqToolMstrDetailDTO maEqToolMstrDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("MERGE INTO TAEQTOOL a																		");
    	query.append("USING(	SELECT 	? compNo																");
    	query.append("					,? equipId																");
    	query.append("                  ,? guaTypeId                                                          	");
    	query.append("					,? measureUnit															");
    	query.append("					,? isStandardEq															");
    	query.append("					,? baseEquipId															");
    	query.append("					,? measureTool															");
    	query.append("					,? measureCateg															");
    	query.append("					,? minUnitVal															");
    	query.append("					,? minVal																");
    	query.append("					,? maxVal																");
    	query.append("					,? pmcTypeId															");
    	query.append("					,? pmCalibStdTpId														");
    	query.append("					,? cycle																");
    	query.append("					,? periodType															");
    	query.append("					,? artClsNo																");
    	query.append("					,? acquAccount															");
    	query.append("			FROM DUAL) b																	");
    	query.append("ON(	a.comp_no = b.compNo																");
    	query.append("	AND a.equip_id = b.equipId	)															");
    	query.append("WHEN MATCHED THEN																			");
    	query.append("	UPDATE SET 	a.guage_type = b.guaTypeId													");
        query.append("              ,a.measure_unit = b.measureUnit                                          	");
    	query.append("				,a.is_standard_eq = b.isStandardEq											");
    	query.append("				,a.base_equip_id = b.baseEquipId											");
    	query.append("				,a.measure_tool = b.measureTool												");
    	query.append("				,a.measure_categ = b.measureCateg											");
    	query.append("				,a.min_unit_value = b.minUnitVal											");
    	query.append("				,a.min_value = b.minVal														");
    	query.append("				,a.max_value = b.maxVal														");
    	query.append("				,a.pmc_type = b.pmcTypeId													");
    	query.append("				,a.pmcalibstdtp_id = b.pmCalibStdTpId										");
    	query.append("				,a.cycle = b.cycle															");
    	query.append("				,a.period_type = b.periodType												");
    	query.append("				,a.art_cls_no = b.artClsNo													");
    	query.append("				,a.acqu_account = b.acquAccount												");
    	query.append("WHEN NOT MATCHED THEN																		");
	    query.append("	INSERT (a.comp_no,			a.equip_id,		a.guage_type, 	    a.measure_unit,		a.is_standard_eq,	");
	    query.append("			a.base_equip_id,	a.measure_tool,	a.measure_categ,	a.min_unit_value,	a.min_value,		");
	    query.append("			a.max_value,		a.pmc_type,		a.pmcalibstdtp_id,	a.cycle,			a.period_type,		");
	    query.append("			a.art_cls_no,		a.acqu_account																");
    	query.append("	)VALUES(b.compNo,			b.equipId,		b.guaTypeId,        b.measureUnit,		b.isStandardEq,		");
    	query.append("			b.baseEquipId,		b.measureTool,  b.measureCateg,		b.minUnitVal,		b.minVal,			");
    	query.append("			b.maxVal,			b.pmcTypeId,	b.pmCalibStdTpId,	b.cycle,			b.periodType,		");
    	query.append("			b.artClsNo,			b.acquAccount																");
    	query.append("	)																										");
    	
    	
    	Object[] objects = new Object[] {
    			user.getCompNo()
    			,maEqMstrDetailDTO.getEquipId()
    			,maEqToolMstrDetailDTO.getGuaTypeId()
    			,maEqToolMstrDetailDTO.getMeasureUnit()
    			,maEqToolMstrDetailDTO.getIsStandardEq()
    			,maEqToolMstrDetailDTO.getBaseEquipId()
    			,maEqToolMstrDetailDTO.getMeasureTool()
    			,maEqToolMstrDetailDTO.getMeasureCateg()
    			,maEqToolMstrDetailDTO.getMinUnitVal()
    			,maEqToolMstrDetailDTO.getMinVal()
    			,maEqToolMstrDetailDTO.getMaxVal()
    			,maEqToolMstrDetailDTO.getPmcTypeId()
    			,maEqToolMstrDetailDTO.getPmCalibStdTpId()
    			,maEqToolMstrDetailDTO.getCycle()
    			,maEqToolMstrDetailDTO.getPeriodTypeId()
    			,maEqToolMstrDetailDTO.getArtClsNo()
    			,maEqToolMstrDetailDTO.getAcquAccount()
    			
    	};
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int mergeBuildDetail(MaEqMstrDetailDTO maEqMstrDetailDTO,MaEqBuildMstrDetailDTO maEqBuildMstrDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("MERGE INTO TAEQBUILDING a													");
    	query.append("USING(	SELECT 	? compNo,												");
    	query.append("					? equipId,												");
    	query.append("					? eqBuildAddr,											");
    	query.append("					? eqBuildArea,											");
    	query.append("					? eqBuildStruct,											");
    	query.append("					? eqBuildFloor,											");
    	query.append("					? eqBuildSection											");
    	query.append("			FROM DUAL) b													");
    	query.append("ON(	a.comp_no = b.compNo												");
    	query.append("	AND a.equip_id = b.equipId	)											");
    	query.append("WHEN MATCHED THEN															");
    	query.append("	UPDATE SET 	a.addr = b.eqBuildAddr,										");
    	query.append("				a.area = b.eqBuildArea,										");
    	query.append("				a.struct = b.eqBuildStruct,									");
    	query.append("				a.floor = b.eqBuildFloor,									");
    	query.append("				a.section = b.eqBuildSection									");
    	query.append("WHEN NOT MATCHED THEN														");
	    query.append("	INSERT (a.comp_no,		a.equip_id,		a.addr,			a.area,			");
	    query.append("			a.struct,		a.floor,		a.section					)	");
    	query.append("	VALUES (b.compNo,		b.equipId,		b.eqBuildAddr,	b.eqBuildArea,	");
    	query.append("			b.eqBuildStruct,	b.eqBuildFloor,	b.eqBuildSection				)	");
    	
    	
    	Object[] objects = new Object[] {
    			user.getCompNo(),
    			maEqMstrDetailDTO.getEquipId(),
    			maEqBuildMstrDetailDTO.getEqBuildAddr(),
    			maEqBuildMstrDetailDTO.getEqBuildArea(),
    			maEqBuildMstrDetailDTO.getEqBuildStruct(),
    			maEqBuildMstrDetailDTO.getEqBuildFloor(),
    			maEqBuildMstrDetailDTO.getEqBuildSection()
    	};
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * 설비변경이력 insert
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public int insertEqHist(MaEqMstrDetailDTO maEqMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAEQALTHIST								");
    	query.append("	(comp_no,		eqalthist_id,		upd_date,		");
    	query.append("	 upd_by,		equip_id,			item_no,		");
    	query.append("	 description,	eqloc_id,			eqctg_id,		");
    	query.append("	 eq_status,		dept_id,			main_mng_id,	");
    	query.append("	 sub_mng_id,	air_safety,			remark			");
    	query.append("	)	VALUES											");
    	query.append("	(?,				SQAEQALTHIST_ID.nextval,TO_CHAR(SYSDATE,'YYYYMMDD HH24:MI:SS'),	");
    	query.append("	 ?,					?,					?,			");
    	query.append("	 ?,					?,					?,			");
    	query.append("	 ?,					?,					?,			");
    	query.append("	 ?,					?,					?			");
    	query.append("	)													");
    	
    	Object[] objects = new Object[] {
    			maEqMstrDetailDTO.getCompNo(),
    			maEqMstrDetailDTO.getEnterBy(),
    			maEqMstrDetailDTO.getEquipId(),
    			maEqMstrDetailDTO.getItemNo(),
    			maEqMstrDetailDTO.getEquipDesc(),
    			maEqMstrDetailDTO.getEqLocId(),
    			maEqMstrDetailDTO.getEqCtgId(),
    			maEqMstrDetailDTO.getEqStatusId(),
    			maEqMstrDetailDTO.getDeptId(),
    			maEqMstrDetailDTO.getMainMngId(),
    			maEqMstrDetailDTO.getSubMngId(),
    			maEqMstrDetailDTO.getAirSafety(),
    			maEqMstrDetailDTO.getRemark()
    	};
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * 저장시 설비부위 추가
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public int insertEqAsmb(MaEqMstrDetailDTO maEqMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
		query.append("INSERT INTO TAEQASMB(                                 ");
		query.append("    comp_no                                           ");
		query.append("    ,eqasmb_id                                        ");
		query.append("    ,equip_id                                         ");
		query.append("    ,eq_ctg_asmb_id                                   ");
		query.append("    ,eqctg_id                                         ");
		query.append("    ,is_eqtype_asmb                                   ");
		query.append("    ,description                                      ");
		query.append("    ,is_use                                           ");
		query.append("    ,ord_no                                           ");
		query.append(") SELECT                                              ");
		query.append("           comp_no                                    ");
		query.append("          ,SQAEQASMB_ID.nextval                       ");
		query.append("          ,?                                          ");
		query.append("          ,eq_ctg_asmb_id                             ");
		query.append("          ,eqctg_id                                   ");
		query.append("          ,'Y'                                        ");
		query.append("          ,description                                ");
		query.append("          ,is_use                                     ");
		query.append("          ,ord_no                                     ");
		query.append("FROM TAEQCTGASMB                                      ");
		query.append(" WHERE comp_no  = ?                                   ");
		query.append("          AND eqctg_id = ?                            ");
		query.append("          and is_use = 'Y'                            ");

    	
    	Object[] objects = new Object[] {
    			maEqMstrDetailDTO.getEquipId(),
    			maEqMstrDetailDTO.getCompNo(),
    			maEqMstrDetailDTO.getEqCtgId()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
    
    }
    
    /**
     * 저장시 설비부위 추가
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public int insertEqPart(MaEqMstrDetailDTO maEqMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("INSERT INTO TAEQPART(                                   ");
    	query.append("     comp_no                                            ");
    	query.append("    ,eqpart_id                                          ");
    	query.append("    ,eq_ctg_part_id                                     ");
    	query.append("    ,eq_ctg_asmb_id                                     ");
    	query.append("    ,equip_id                                           ");
    	query.append("    ,part_id                                            ");
    	query.append("    ,consist_qty                                        ");
    	query.append(") SELECT                                                ");
    	query.append("           comp_no                                      ");
    	query.append("          ,SQAEQPART_ID.nextval                         ");
    	query.append("          ,eq_ctg_part_id                               ");
    	query.append("          ,eq_ctg_asmb_id                               ");
    	query.append("          ,?                                            ");
    	query.append("          ,part_id                                      ");
    	query.append("          ,use_qty                                     ");
    	query.append("FROM TAEQCTGPART                                       ");
    	query.append(" WHERE comp_no  = ?                                    ");
    	query.append("          AND eqctg_id = ?                             ");
    	query.append("          and is_use = 'Y'                             ");

    	
    	
    	Object[] objects = new Object[] {
    			maEqMstrDetailDTO.getEquipId(),
    			maEqMstrDetailDTO.getCompNo(),
    			maEqMstrDetailDTO.getEqCtgId()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
    	
    }
    
    public int updateEqAsmb(MaEqMstrDetailDTO maEqMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
		query.append("INSERT INTO TAEQASMB(                                 ");
		query.append("    comp_no                                           ");
		query.append("    ,eqasmb_id                                        ");
		query.append("    ,equip_id                                         ");
		query.append("    ,eq_ctg_asmb_id                                   ");
		query.append("    ,eqctg_id                                         ");
		query.append("    ,is_eqtype_asmb                                   ");
		query.append("    ,description                                      ");
		query.append("    ,is_use                                           ");
		query.append("    ,ord_no                                           ");
		query.append(") SELECT                                              ");
		query.append("           comp_no                                    ");
		query.append("          ,SQAEQASMB_ID.nextval                       ");
		query.append("          ,?                                          ");
		query.append("          ,eq_ctg_asmb_id                             ");
		query.append("          ,eqctg_id                                   ");
		query.append("          ,'Y'                                        ");
		query.append("          ,description                                ");
		query.append("          ,is_use                                     ");
		query.append("          ,ord_no                                     ");
		query.append("FROM TAEQCTGASMB a                                     ");
		query.append(" WHERE comp_no  = ?                                   ");
		query.append("          AND eqctg_id = ?                            ");
		query.append("          and is_use = 'Y'                                    ");
		query.append("          and not exists (select 1 from taeqasmb aa           ");
		query.append("               where a.comp_no = aa.comp_no                   ");
		query.append("                   and a.eq_ctg_asmb_id = aa.eq_ctg_asmb_id   ");
		query.append("              )                                               ");
		
    	
    	Object[] objects = new Object[] {
    			maEqMstrDetailDTO.getEquipId(),
    			maEqMstrDetailDTO.getCompNo(),
    			maEqMstrDetailDTO.getEqCtgId()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
    
    }
    
    public int updateEqPart(MaEqMstrDetailDTO maEqMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("INSERT INTO TAEQPART(                                   ");
    	query.append("     comp_no                                            ");
    	query.append("    ,eqpart_id                                          ");
    	query.append("    ,eq_ctg_part_id                                     ");
    	query.append("    ,eq_ctg_asmb_id                                     ");
    	query.append("    ,equip_id                                           ");
    	query.append("    ,part_id                                            ");
    	query.append("    ,consist_qty                                        ");
    	query.append(") SELECT                                                ");
    	query.append("           a.comp_no                                    ");
    	query.append("          ,SQAEQPART_ID.nextval                         ");
    	query.append("          ,a.eq_ctg_part_id                             ");
    	query.append("          ,a.eq_ctg_asmb_id                             ");
    	query.append("          ,?                                            ");
    	query.append("          ,a.part_id                                    ");
    	query.append("          ,a.use_qty                                    ");
    	query.append("FROM TAEQCTGPART a                                      ");
    	query.append(" WHERE a.comp_no  = ?                                    ");
    	query.append("          AND a.eqctg_id = ?                             ");
    	query.append("          and a.is_use = 'Y'                             ");
    	query.append("          and not exists (select 1 from TAEQPART aa           ");
    	query.append("               where a.comp_no = aa.comp_no                   ");
    	query.append("                   and a.eq_ctg_part_id = aa.eq_ctg_part_id   ");
    	query.append("              )                                               ");
    	
    	
    	Object[] objects = new Object[] {
    			maEqMstrDetailDTO.getEquipId(),
    			maEqMstrDetailDTO.getCompNo(),
    			maEqMstrDetailDTO.getEqCtgId()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
    	
    }
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public int updateDetail(MaEqMstrDetailDTO maEqMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TAEQUIPMENT SET						");
    	query.append("	description		= ?, eqloc_id		= ?,	");
    	query.append("	eqctg_id		= ?, maker			= ?,	");
    	query.append("	model_no		= ?, capacity		= ?,	");
    	query.append("	setup_date		= ?, plf_type		= ?,	");
    	query.append("	util_capa		= ?, dept_id		= ?,	");
    	query.append("	buy_amt			= ?, air_safety		= ?,	");
    	query.append("	main_mng_id		= ?, sub_mng_id		= ?,	");
    	query.append("	ord_no			= ?, remark			= ?,	");
    	query.append("	eq_status		= ?, old_eq_no		= ?,	");
    	query.append("	serial_no		= ?, as_vendor		= ?,	");
    	query.append("	as_name			= ?, as_phone		= ?,	");
    	query.append("	eq_grade		= ?, eqctg_type		= ?,	");
    	query.append("	p_equip_id    	= ?, run_date       = ?,  	");
    	query.append("  limit_year      = ?, imp_grade      = ?,    ");
    	query.append("  emg_grade       = ?, eq_family      = ?,    ");
    	query.append("  buy_date	    = ?, drun_hour   	= ?		");
    	query.append("WHERE equip_id 	= ?							");
    	query.append("  AND comp_no		= ?							");
    	
    	Object[] objects = new Object[] {
    			maEqMstrDetailDTO.getEquipDesc(),
    			maEqMstrDetailDTO.getEqLocId(),
    			maEqMstrDetailDTO.getEqCtgId(),
    			maEqMstrDetailDTO.getMaker(),
    			maEqMstrDetailDTO.getModelNo(),
    			maEqMstrDetailDTO.getCapacity(),
    			maEqMstrDetailDTO.getSetupDate(),
    			maEqMstrDetailDTO.getPlfTypeId(),
    			maEqMstrDetailDTO.getUtilCapa(),
    			maEqMstrDetailDTO.getDeptId(),
    			maEqMstrDetailDTO.getBuyAmt(),
    			maEqMstrDetailDTO.getAirSafety(),
    			maEqMstrDetailDTO.getMainMngId(),
    			maEqMstrDetailDTO.getSubMngId(),
    			maEqMstrDetailDTO.getOrdNo(),
    			maEqMstrDetailDTO.getRemark(),
    			maEqMstrDetailDTO.getEqStatusId(),
    			maEqMstrDetailDTO.getOldEqNo(),
    			maEqMstrDetailDTO.getSerialNo(),
    			maEqMstrDetailDTO.getAsVendor(),
    			maEqMstrDetailDTO.getAsName(),
    			maEqMstrDetailDTO.getAsPhone(),
    			maEqMstrDetailDTO.getEqGradeId(),
    			maEqMstrDetailDTO.getEqCtgTypeId(),
    			maEqMstrDetailDTO.getParentEquipId(),
    			maEqMstrDetailDTO.getRunDate(),
    			maEqMstrDetailDTO.getLimitYear(),
    			maEqMstrDetailDTO.getImpGrade(),
    			maEqMstrDetailDTO.getEmgGrade(),
    			maEqMstrDetailDTO.getEqFamily(),
    			maEqMstrDetailDTO.getBuyDate(),
    			maEqMstrDetailDTO.getDrunHour(),
    			maEqMstrDetailDTO.getEquipId(),
    			maEqMstrDetailDTO.getCompNo()
    	};
    	
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updatePmLst(MaEqMstrDetailDTO maEqMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TAPMLST SET					");
    	query.append("	eqloc_id	= ?						");
    	query.append("WHERE pm_id IN (SELECT pm_id 			");
    	query.append("					FROM TAPMEQUIP		");
    	query.append("				   WHERE equip_id = ?)	");
    	
    	Object[] objects = new Object[] {
    			maEqMstrDetailDTO.getEqLocId()
    			,maEqMstrDetailDTO.getEquipId()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updatePmEquip(MaEqMstrDetailDTO maEqMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TAPMEQUIP SET	");
    	query.append("	eqctg_id	= ?		");
    	query.append("WHERE equip_id = ?	");
    	
    	Object[] objects = new Object[] {
    			maEqMstrDetailDTO.getEqCtgId()
    			,maEqMstrDetailDTO.getEquipId()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updateWkor(MaEqMstrDetailDTO maEqMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TAWORKORDER SET					");
    	query.append("	eqloc_id	= ?							");
    	query.append("WHERE wkor_id IN (SELECT wkor_id 			");
    	query.append("					  FROM TAWOEQUIP		");
    	query.append("				   	 WHERE equip_id = ?)	");
    	
    	Object[] objects = new Object[] {
    			maEqMstrDetailDTO.getEqLocId()
    			,maEqMstrDetailDTO.getEquipId()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * 예방점검 시행여부 N으로 변경
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public int updatePmActive(MaEqMstrDetailDTO maEqMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TAPMLST SET							");
    	query.append("	is_active			= 'N'					");
    	query.append("	,is_last_version	= 'N'					");
    	query.append("WHERE pm_id IN (SELECT pm_id 					");
    	query.append("					FROM TAPMEQUIP				");
    	query.append("				   WHERE comp_no = ?			");
    	query.append("					 AND equip_id = ?)			");
    	query.append("  AND comp_no		= ?							");
    	
    	Object[] objects = new Object[] {
    			maEqMstrDetailDTO.getCompNo(),
    			maEqMstrDetailDTO.getEquipId(),
    			maEqMstrDetailDTO.getCompNo()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }

    /**
     * 오늘날짜 이후 wo미발행, pmSched 스케쥴 삭제
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public int deletePmSched(MaEqMstrDetailDTO maEqMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("DELETE FROM TAPMSCHED x								");
    	query.append("WHERE  x.plan_date > TO_CHAR(SYSDATE,'yyyymmdd')		");
    	query.append("  AND  x.pm_id IN (SELECT pm_id						");
    	query.append("					   FROM TAPMEQUIP					");
    	query.append("					  WHERE equip_id = ?				");
    	query.append("					    AND comp_no = x.comp_no)		");
    	query.append("  AND  x.comp_no	= ?									");
    	query.append("  AND  x.wkor_id	IS NULL								");
    	
    	Object[] objects = new Object[] {
    			maEqMstrDetailDTO.getEquipId(),
    			maEqMstrDetailDTO.getCompNo()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
    public int deletePmInsSched(MaEqMstrDetailDTO maEqMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("DELETE FROM TAPMINSSCHED x							");
    	query.append("WHERE  1=1											");
    	query.append("  AND  x.pm_id IN (SELECT pm_id						");
    	query.append("					   FROM TAPMEQUIP					");
    	query.append("					  WHERE equip_id = ?				");
    	query.append("					    AND comp_no = x.comp_no)		");
    	query.append("  AND  x.comp_no	= ?									");
    	query.append("  AND  NVL(x.pmsched_status,'N') <> 'C'				");
    	
    	Object[] objects = new Object[] {
    			maEqMstrDetailDTO.getEquipId(),
    			maEqMstrDetailDTO.getCompNo()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
    public int deletePmInsList(MaEqMstrDetailDTO maEqMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("DELETE FROM TAPMINSLIST x								");
    	query.append("WHERE  1=1											");
    	query.append("  AND  x.pm_id IN (SELECT pm_id						");
    	query.append("					   FROM TAPMEQUIP					");
    	query.append("					  WHERE equip_id = ?				");
    	query.append("					    AND comp_no = x.comp_no)		");
    	query.append("  AND  x.comp_no	= ?									");
    	query.append("  AND  NVL(x.pmsched_status,'N') <> 'C'				");
    	
    	Object[] objects = new Object[] {
    			maEqMstrDetailDTO.getEquipId(),
    			maEqMstrDetailDTO.getCompNo()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
    public int deletePmInsPoint(MaEqMstrDetailDTO maEqMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("DELETE FROM TAPMINSPOINT x												");
    	query.append("WHERE  1=1																");
    	query.append("	AND  pminslist_id IN (													");
    	query.append("							SELECT pminslist_id 							");
    	query.append("							  FROM TAPMINSLIST a							");
    	query.append("  						 WHERE a.pm_id IN (SELECT pm_id					");
    	query.append("					   							 FROM TAPMEQUIP				");
    	query.append("					  							WHERE equip_id = ?			");
    	query.append("					    						  AND comp_no = x.comp_no)	");
    	query.append("  						   AND a.comp_no	= ?							");
    	query.append("  						   AND NVL(a.pmsched_status,'N') <> 'C'			");
    	query.append(" 						 )													");
    	
    	Object[] objects = new Object[] {
    			maEqMstrDetailDTO.getEquipId(),
    			maEqMstrDetailDTO.getCompNo()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
    public int deletePmInsDSched(MaEqMstrDetailDTO maEqMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("DELETE FROM TAPMINSDSCHED x							");
    	query.append("WHERE  1=1											");
    	query.append("  AND  x.pm_id IN (SELECT pm_id						");
    	query.append("					   FROM TAPMEQUIP					");
    	query.append("					  WHERE equip_id = ?				");
    	query.append("					    AND comp_no = x.comp_no)		");
    	query.append("  AND  x.comp_no	= ?									");
    	query.append("  AND  NVL(x.pmsched_status,'N') <> 'C'				");
    	
    	Object[] objects = new Object[] {
    			maEqMstrDetailDTO.getEquipId(),
    			maEqMstrDetailDTO.getCompNo()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
    public int deletePmInsDList(MaEqMstrDetailDTO maEqMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("DELETE FROM TAPMINSDLIST x							");
    	query.append("WHERE  1=1											");
    	query.append("  AND  x.comp_no	= ?									");
    	query.append("  AND  x.pm_id IN (SELECT pm_id						");
    	query.append("					   FROM TAPMEQUIP					");
    	query.append("					  WHERE equip_id = ?				");
    	query.append("					    AND comp_no = x.comp_no)		");
    	query.append("  AND  NVL(x.pmsched_status,'N') <> 'C'				");
    	
    	Object[] objects = new Object[] {
    			maEqMstrDetailDTO.getCompNo(),
    			maEqMstrDetailDTO.getEquipId()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
    public int deletePmInsDPoint(MaEqMstrDetailDTO maEqMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("DELETE FROM TAPMINSDPOINT x												");
    	query.append("WHERE  1=1																");
    	query.append("  AND x.comp_no	= ?														");
    	query.append("	AND  pminsdlist_id IN (													");
    	query.append("							SELECT pminsdlist_id 							");
    	query.append("							  FROM TAPMINSDLIST a							");
    	query.append("  						 WHERE a.pm_id IN (SELECT pm_id					");
    	query.append("					   							 FROM TAPMEQUIP				");
    	query.append("					  							WHERE equip_id = ?			");
    	query.append("					    						  AND comp_no = x.comp_no)	");
    	query.append("  						   AND a.comp_no	= ?							");
    	query.append("  						   AND NVL(a.pmsched_status,'N') <> 'C'			");
    	query.append(" 						 )													");
    	
    	Object[] objects = new Object[] {
    			maEqMstrDetailDTO.getCompNo(),
    			maEqMstrDetailDTO.getEquipId(),
    			maEqMstrDetailDTO.getCompNo()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
    	
    /**
     * 리포트 바디
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findReportEquipDetail(MaEqMstrDetailDTO maEqMstrDetailDTO, User user) {

		QueryBuffer query = new QueryBuffer();
		String lang = maEqMstrDetailDTO.getUserLang();
		
        query.append("SELECT																										");
        query.append("		x.equip_id									equipId,													");
        query.append("		x.item_no									itemNo,														");
        query.append("		x.description								equipDesc,													");
        query.append("		x.maker										maker,														");
        query.append("		x.model_no									model,														");
        query.append("		(SELECT (SELECT description 																			");
        query.append("					FROM TAASSET																				");
        query.append("					WHERE asset_id = a.asset_id																	");
        query.append("					  AND comp_no = a.comp_no)																	");
        query.append("			FROM TAEQASSET a																					");
        query.append("			WHERE a.comp_no = x.comp_no																			");
        query.append("			  AND a.equip_id = x.equip_id																		");
        query.append("			  AND ROWNUM = 1) assetNo,																			");
        query.append("		SFACODE_TO_DESC(x.eq_status,'EQ_STATUS','SYS','','"+user.getLangId()+"') eqStatusDesc,					");
        query.append("		SFACODE_TO_DESC(x.eq_grade,'EQ_GRADE','SYS','','"+user.getLangId()+"') eqGradeDesc,						");
        query.append("		TO_CHAR( TO_DATE(x.setup_date,'yyyymmdd'),'YYYY-MM-DD') setupDate,										");
        query.append("		 x.capacity									capacity,													");
        query.append("		 x.util_capa								utilCapa,													");
        query.append("		 x.buy_amt									buyAmt,														");
        query.append("		(SELECT description																						");
        query.append("		   FROM TADEPT																							");
        query.append("		  WHERE comp_no = x.comp_no																				");
        query.append("		    AND dept_id = x.dept_id)				deptDesc,													");
        query.append("		(SELECT full_desc																						");
        query.append("		   FROM TAEQLOC																							");
        query.append("		  WHERE comp_no = x.comp_no																				");
        query.append("		    AND eqloc_id = x.eqloc_id)				eqLocDesc,													");
        query.append("		TO_CHAR(sysdate,'yyyy-mm-dd HH24:mi') TODAY,															");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='eqGrade' AND key_type='LABEL') eqGrade,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='rPrList' AND key_type='LABEL') rPrList,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='title' AND key_type='LABEL') title,							");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='location' AND key_type='LABEL') eqLocation,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='equipNo' AND key_type='LABEL') equipNo,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='eqMainHist' AND key_type='LABEL') eqMainHist,				");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='deptDesc' AND key_type='LABEL') eqDeptDesc,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='equipName' AND key_type='LABEL') equipName,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='setupDate' AND key_type='LABEL') eqSetupDate,				");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='setupAmt' AND key_type='LABEL') setupAmt,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='maker' AND key_type='LABEL') eqMaker,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='model' AND key_type='LABEL') eqModel,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='eqPtSizeList' AND key_type='LABEL') eqPtSizeList,			");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='eqPart' AND key_type='LABEL') eqPart,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='repChgList' AND key_type='LABEL') repChgList,				");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='repairPart' AND key_type='LABEL') repairPart,				");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='EQPHOTO' AND key_type='LABEL') eqPhoto,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='eqHistCard' AND key_type='LABEL') eqHistCard,				");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='yyyymmdd' AND key_type='LABEL') repYyyymmdd,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='repChgDesc' AND key_type='LABEL') repChgDesc,				");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='manager' AND key_type='LABEL') manager,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woNo' AND key_type='LABEL') woNo,							");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='partCode' AND key_type='LABEL') partCode,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='partNameSize' AND key_type='LABEL') partNameSize,			");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='remark' AND key_type='LABEL') eqPartRemark					");
        query.append("FROM   TAEQUIPMENT x																							");
        query.append("WHERE  x.equip_id = '"+maEqMstrDetailDTO.getEquipId()+"'														");
        query.append("  AND  x.comp_no  = '"+maEqMstrDetailDTO.getCompNo()+"'														");

		return getJdbcTemplate().queryForList(query.toString());
		
	}
    
    /**
     * 리포트 설비부품
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findReportWoPartDetail(MaEqMstrDetailDTO maEqMstrDetailDTO) {

		QueryBuffer query = new QueryBuffer();

        query.append("SELECT (SELECT description								");
        query.append("			FROM TAEQASMB 									");
        query.append("			WHERE equip_id = x.equip_id						");
        query.append("			  AND comp_no = x.comp_no						");
        query.append("			  AND eqasmb_id= x.eqasmb_id) EQPARTTYPE,		");
        query.append("		y.description||'('||y.pt_size||')'  EQPARTDESC,		");
        query.append("		y.part_no partNo									");
        query.append("FROM TAEQPART x, TAPARTS y								");
        query.append("WHERE x.comp_no = y.comp_no								");
        query.append("  AND x.part_id = y.part_id								");
        query.append("  AND x.equip_id="+maEqMstrDetailDTO.getEquipId()+"		");
        query.append("  AND x.comp_no='"+maEqMstrDetailDTO.getCompNo()+"'		");
        query.append("order by x.eqasmb_id										");

		return getJdbcTemplate().queryForList(query.toString());
		
	}
    
    /**
     * 리포트 수리 및 교체내역
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findReportWoRepDetail(MaEqMstrDetailDTO maEqMstrDetailDTO) {

		QueryBuffer query = new QueryBuffer();

        query.append("SELECT TO_CHAR(TO_DATE(x.wkor_date,'yyyymmdd'),'yyyy-mm-dd') repEndDate,");
        query.append("		x.description REPDESC,								");
        query.append("		(SELECT emp_name									");
        query.append("		FROM TAEMP											");
        query.append("		WHERE comp_no=x.comp_no								");
        query.append("		  AND emp_id = x.emp_id) repManager,				");
        query.append("		x.wo_no repWoNo									");
        query.append("FROM TAWORKORDER x										");
        query.append("WHERE 1=1													");
        query.append("AND wkor_id IN (SELECT wkor_id							");
        query.append("					FROM TAWOEQUIP							");
        query.append("					WHERE comp_no = x.comp_no				");
        query.getAndQuery("equip_id", maEqMstrDetailDTO.getEquipId());
        query.append("					)										");
        query.append("  AND x.comp_no='"+maEqMstrDetailDTO.getCompNo()+"'		");
        query.append("order by x.wkor_date										");

		return getJdbcTemplate().queryForList(query.toString());
		
	}
    
    /**
     * 리포트 주유현황
     * @author kim21017
     * @version $Id: MaEqMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findReportWoOilDetail(MaEqMstrDetailDTO maEqMstrDetailDTO) {

		QueryBuffer query = new QueryBuffer();

        query.append("SELECT TO_CHAR(TO_DATE(x.end_date,'yyyymmdd'),'yyyy-mm-dd') oilEndDate,");
        query.append("		(SELECT												");
        query.append("			(SELECT description								");
        query.append("				FROM TAEQASMB								");
        query.append("				WHERE eqasmb_id=a.eqasmb_id					");
        query.append("				  AND comp_no = x.comp_no)					");
        query.append("			FROM TAWOFAIL a									");
        query.append("			WHERE comp_no = x.comp_no						");
        query.append("			  AND wkor_id = x.wkor_id) oilAsmb,				");
        query.append("		x.description oilDesc,								");
        query.append("		(SELECT emp_name									");
        query.append("		FROM TAEMP											");
        query.append("		WHERE comp_no=x.comp_no								");
        query.append("		  AND emp_id = x.emp_id) oilEmpName					");
        query.append("FROM TAWORKORDER x										");
        query.append("WHERE x.pm_type IN ('OIL')								");
        query.append("  AND x.equip_id="+maEqMstrDetailDTO.getEquipId()+"		");
        query.append("  AND x.comp_no='"+maEqMstrDetailDTO.getCompNo()+"'		");
        query.append("order by x.end_date										");

		return getJdbcTemplate().queryForList(query.toString());
		
	}
    
    public List findReportWoImgDetail(String objectId, String objectType) {

		QueryBuffer query = new QueryBuffer();
		String fileDir = MwareConfig.getFileDir();
		
		query.append("SELECT                                        ");
        query.append("       '"+fileDir+"'||x.nf_file_path|| '\\' || x.imgdata_id AS FILENAME 	");
        query.append("FROM   TAIMGDATA x                            ");
        query.append("WHERE x.image_id IN (SELECT a.image_id        ");
        query.append("                     FROM   TAIMAGE a         ");
        query.append("                     WHERE  a.object_id = '"+objectId+"'      ");
        query.append("                       AND  a.object_type = '"+objectType+"'  ");
        query.append("                                 )            ");

		return getJdbcTemplate().queryForList(query.toString());
		
	}
    public void SP_IF_UPD_TXEQUIPMENT(String equipId, User loginUser) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("begin                                                 ");
        query.append("SP_IF_UPD_TXEQUIPMENT('"+loginUser.getCompNo()+"',"+equipId+",'"+loginUser.getUserNo()+"');     ");
        query.append("end;                                                  ");
        
        this.getJdbcTemplate().execute(query.toString());
    }
    
    public String findEqPlant(MaEqMstrDetailDTO maEqMstrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("select plant                                              ");
    	query.append("from taeqloc                                              ");
    	query.append("where comp_no = '"+maEqMstrDetailDTO.getCompNo()+"'       ");
    	query.append("    and eqloc_id = '"+maEqMstrDetailDTO.getEqLocId()+"'   ");
    	
    	return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));

    }

	@Override
	public MaEqDeviceMstrDetailDTO findDeviceDetail(MaEqMstrCommonDTO maEqMstrCommonDTO, User user) {
		QueryBuffer query = new QueryBuffer();
		query.append("SELECT                                                    		");
		query.append("        x.equip_id                            equipId,        	");
		query.append("        x.comp_no                            compNo,            	");
		query.append("        x.part_id                            partId, 				");
		query.append("        y.description partDesc,           						");
		query.append("        x.wcode_id                    eqdeviceLocNo    			");
		query.append("  	  ,(SELECT a.wname FROM TAWAREHOUSE a WHERE a.wcode_id = x.wcode_id AND a.comp_no = x.comp_no)  eqdeviceLocNoDesc     		");
		query.append("FROM  TAEQDEVICE x INNER JOIN TAPARTS y ON x.part_id = y.part_id AND  x.comp_no = y.comp_no                                      		");
        query.append("WHERE x.equip_id = ?										");
        query.append("  AND x.comp_no  = ?										");
        
        Object[] objects = new Object[] {
        		maEqMstrCommonDTO.getEquipId(),
        		user.getCompNo()
    	};
        
       return (MaEqDeviceMstrDetailDTO)getJdbcTemplate().query(query.toString(),objects, new MwareExtractor(new MaEqDeviceMstrDetailDTO()));

	}
	
	public int mergeDeviceDetail(MaEqMstrDetailDTO maEqMstrDetailDTO,MaEqDeviceMstrDetailDTO maEqDeviceMstrDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("MERGE INTO TAEQDEVICE a																	");
    	query.append("USING(	SELECT 	? compNo,																");
    	query.append("					? equipId,																");
    	query.append("					? partId,																");
    	query.append("					? wcodeId																");
    	query.append("			FROM DUAL) b																	");
    	query.append("ON(	a.comp_no = b.compNo																");
    	query.append("	AND a.equip_id = b.equipId	)															");
    	query.append("WHEN MATCHED THEN																			");
    	query.append("	UPDATE SET 	a.part_id = b.partId,														");
    	query.append("				a.wcode_id = b.wcodeId														");
    	query.append("WHEN NOT MATCHED THEN																		");
	    query.append("	INSERT (a.comp_no,		a.equip_id,		a.part_id,			a.wcode_id	)				");
    	query.append("	VALUES (b.compNo,		b.equipId,		b.partId,			b.wcodeId		)			");
    	
    	
    	Object[] objects = new Object[] {
    			user.getCompNo(),
    			maEqMstrDetailDTO.getEquipId(),
    			maEqDeviceMstrDetailDTO.getPartId(),
    			maEqDeviceMstrDetailDTO.getEqdeviceLocNo()
    	};
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
	
	public int updateIsLastVersion(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMstrDetailDTO maEqMstrDetailDTO, User user){
		QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAEQUIPMENT SET		");
    	query.append("	is_last_version = ?			");
    	query.append("	,revision_status = ?		");
    	query.append("WHERE 1=1						");
    	query.append("AND comp_no = ?				");
    	query.append("AND revisionhist_id = ?		");
    	
    	Object[] objects = new Object[] {
    			"Y"
    			,"C"
    			,user.getCompNo()
    			,maEqMstrDetailDTO.getRevisionhistId()
    	};
    	return this.getJdbcTemplate().update(query.toString(), objects);
	}
	
	public int updateBeforeIsLastVersion(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMstrDetailDTO maEqMstrDetailDTO, User user){
		QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAEQUIPMENT SET		");
    	query.append("	is_last_version = ?			");
    	query.append("	,revision_status = ?		");
    	query.append("WHERE 1=1						");
    	query.append("AND comp_no = ?				");
    	query.append("AND item_no = ?				");
    	
    	Object[] objects = new Object[] {
    			"N"
    			,"C"
    			,user.getCompNo()
    			,maEqMstrDetailDTO.getItemNo()
    	};
    	return this.getJdbcTemplate().update(query.toString(), objects);
	}
    
	public int updateRevisionHist(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMstrDetailDTO maEqMstrDetailDTO, User user){
		QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAREVISIONHIST SET			");
    	query.append("	revision_status 		= ?		");
    	query.append("	,revision_step_status 	= ?		");
    	query.append("WHERE 1=1							");
    	query.append("AND comp_no = ?					");
    	query.append("AND revisionhist_id	 = ?		");
    	
    	Object[] objects = new Object[] {
    			"C"
    			,"CMP"
    			,user.getCompNo()
    			,maEqMstrDetailDTO.getRevisionhistId()
    	};
    	return this.getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public MaEqNaviMstrDetailDTO findNaviDetail(String equipId, User user) {
		QueryBuffer query = new QueryBuffer();
        query.append("SELECT													");
        query.append("      y.is_radiost isRadiost        						");
        query.append("      ,y.radiost_type radiostType    						");
        query.append("      ,y.radiost_license_no radiostLicenseNo    			");
        query.append("      ,y.cycle              cycle                         ");
        query.append("      ,Y.PERIOD_TYPE         periodType                   ");
        query.append("      ,SFACODE_TO_DESC(Y.PERIOD_TYPE ,'PERIOD_TYPE','SYS','',?)   periodTypeDesc  ");
        query.append("      ,y.frequency    									");
        query.append("      ,y.channel           								");
        query.append("      ,y.use_year useYear    								");
        query.append("      ,y.output    										");
        query.append("      ,y.call_sign callSign    							");
        query.append("      ,y.antenna_type antennaType    						");
        query.append("      ,y.wave_type waveType    							");
        query.append("      ,y.radiost_pm_date radiostPmDate    				");
        query.append("      ,y.radiost_insp_cycle radiostInspCycle    			");
        query.append("      ,y.radiost_val_period radiostValPeriod    			");
        query.append("      ,y.radiost_last_insp_date radiostLastInspDate    	");
        query.append("      ,y.radiost_insp_agency radiostInspAgency    		");
        query.append("      ,y.radiost_func radiostFunc    						");
        query.append("      ,y.is_fins isFins    								");
        query.append("      ,y.fins_airport_desc finsAirportDesc    			");
        query.append("      ,y.airport_loc airportLoc    						");
        query.append("      ,y.eq_desc eqDesc    								");
        query.append("      ,y.run_date runDate    								");
        query.append("      ,y.first_adj_remark firstAdjRemark    				");
        query.append("      ,y.operinsp_pass_date operinspPassDate    			");
        query.append("      ,y.operinsp_remark operinspRemark    				");
        query.append("      ,y.latitude    										");
        query.append("      ,y.longitude    									");
        query.append("      ,y.altitude    										");
        query.append("      ,y.rwy_center_len rwyCenterLen    					");
        query.append("      ,y.rwy_end_len rwyEndLen    						");
        query.append("      ,y.len_from_airport lenFromAirport    				");
        query.append("      ,y.len_from_city lenFromCity    					");
        query.append("      ,y.maintenance_manager maintenanceManager    		");
        query.append("      ,y.maintenance_phone maintenancePhone    			");
        query.append("      ,y.radiost_desc radiostDesc    						");
        query.append("      ,y.radiost_freq radiostFreq    						");
        query.append("      ,y.cntreq_loc cntreqLoc    							");
        query.append("      ,y.notam    										");
        query.append("      ,y.eq_owner eqOwner    								");
        query.append("      ,y.add_remark addRemark    							");
        query.append("      ,y.cre_date creDate    								");
        query.append("      ,y.cre_by creBy    									");
        query.append("      ,y.creuser_position creuserPosition    				");
        query.append("      ,y.is_func isFunc    								");
        query.append("      ,y.func_cycle funcCycle    							");
        query.append("      ,y.func_period_type funcPeriodType    				");
        query.append("      ,SFACODE_TO_DESC(Y.func_period_type ,'PERIOD_TYPE','SYS','',?)   funcPeriodTypeDesc  ");
        query.append("      ,y.func_week_nd funcWeekNd    						");
        query.append("      ,y.func_dow funcDow    								");
        query.append("      ,SFACODE_TO_DESC(Y.func_dow ,'DOW','SYS','',?)   funcDowDesc  ");
        query.append("      ,y.radiost_period_type radiostPeriodType    		");
        query.append("      ,SFACODE_TO_DESC(Y.radiost_period_type ,'PERIOD_TYPE','SYS','',?)   radiostPeriodTypeDesc  ");
        query.append("		,(SELECT MAX(c.wkor_date) 							");
        query.append("		  FROM	 TAPMLST a  								");
        query.append("    		INNER JOIN TAPMEQUIP b ON a.comp_no = b.comp_no AND a.pm_id = b.pm_id 		");
        query.append("    		INNER JOIN TAPMINSLIST c ON a.comp_no = c.comp_no  AND a.pm_id = c.pm_id 	");
        query.append("		  WHERE 	1=1 									");
        query.append("		  AND 	a.work_kind = 'FREGINS' 					");
        query.append("		  AND 	a.is_last_version = 'Y' 					");
        query.append("		  AND 	c.pmsched_status = 'C' 						");
        query.append("		  AND 	b.equip_id = y.equip_id 					");
        query.append("		) as finalFinsDate 									");
        query.append("FROM  TAEQNAVIGATION y 									");
        query.append("WHERE  1 = 1                                              ");
        query.append("  AND  y.equip_id = ?										");
        query.append("  AND  y.comp_no  = ?										");
        
        Object[] objects = new Object[] {
        		user.getLangId(),
        		user.getLangId(),
        		user.getLangId(),
        		user.getLangId(),
        		equipId,
        		user.getCompNo()
    	};
        MaEqNaviMstrDetailDTO maEqNaviMstrDetailDTO = 
        		(MaEqNaviMstrDetailDTO)getJdbcTemplate().query(query.toString(),objects, new MwareExtractor(new MaEqNaviMstrDetailDTO()));
        
        return maEqNaviMstrDetailDTO;
	}

	public String findEqLocLvl(MaEqMstrDetailDTO maEqMstrDetailDTO)
	{
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                    ");
        query.append("      a.lvl                                               ");
        query.append("FROM  TAEQLOC a                                           ");
        query.append("WHERE 1=1                                                 ");
        query.append("AND   a.comp_no = '"+maEqMstrDetailDTO.getCompNo()+"'     ");
        query.append("AND   a.eqloc_id = '"+maEqMstrDetailDTO.getEqLocId()+"'   ");
        
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
	}
	
	public int updateEqMngUser(MaEqMstrDetailDTO maEqMstrDetailDTO)
	{
        QueryBuffer query = new QueryBuffer();
        
        query.append("UPDATE                                                                            ");
        query.append("      TAEQUIPMENT                                                                 ");
        query.append("SET                                                                               ");
        query.append("      main_mng_id = ?                                                             ");
        query.append("      ,sub_mng_id = ?                                                             ");
        query.append("WHERE 1=1                                                                         ");
        query.append("AND   equip_id IN (SELECT                                                         ");
        query.append("                         a.equip_id                                               ");
        query.append("                   FROM  TAEQUIPMENT a                                            ");
        query.append("                   WHERE 1=1                                                      ");
        query.append("                   AND   a.comp_no = ?                                            ");
        query.append("                   AND   a.eqloc_id IN (SELECT                                    ");
        query.append("                                              b.eqloc_id                          ");
        query.append("                                        FROM  TAEQLOC b                           ");
        query.append("                                        WHERE 1=1                                 ");
        query.append("                                        AND   b.comp_no = ?                       ");
        query.append("                                        AND   b.lvl IN ('4', '5')                 ");
        query.append("                                        START WITH b.eqloc_id = ?                 ");
        query.append("                                        CONNECT BY PRIOR b.p_eqloc_id = b.eqloc_id");
        query.append("                                       )                                          ");
        query.append("                  )                                                               ");

        Object[] objects = new Object[] {
                maEqMstrDetailDTO.getMainMngId()
                ,maEqMstrDetailDTO.getSubMngId()
                ,maEqMstrDetailDTO.getCompNo()
                ,maEqMstrDetailDTO.getCompNo()
                ,maEqMstrDetailDTO.getEqLocId()
        };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public String reloadDetail(String equipId, User user) {
		
		QueryBuffer query = new QueryBuffer();
		
		query.append("SELECT 																		");
		query.append("     SUM((SELECT SUM(a.tot_maint_price)                                    	");
		query.append("        FROM TAEQPART a                                                  		");
		query.append("        WHERE a.equip_id = x.equip_id)) AS totMaintPrice       				");
		query.append("FROM   TAEQUIPMENT x															");
		query.append("WHERE  1=1	 		     													");
		query.append("AND  x.comp_no   = ?      													");
		query.append("AND  x.equip_id  = ?      													");

        Object[] objects = new Object[] {
        		user.getCompNo(),
        		equipId
    	};

        List resultList = this.getJdbcTemplate().queryForList(query.toString(), objects);
        
        return QueryBuffer.listToString(resultList);
	}
}