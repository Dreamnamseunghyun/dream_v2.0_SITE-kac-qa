package dream.asset.list.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import dream.asset.list.dao.MaEqMstrListDAO;
import dream.asset.list.dto.MaEqMstrCommonDTO;

/**
 * 설비마스터 - 목록 dao
 * @author  kim21017
 * @version $Id: MaEqMstrListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maEqMstrListDAOTarget"
 * @spring.txbn id="maEqMstrListDAO" 
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaEqMstrListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaEqMstrListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaEqMstrListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @return List
     */
    public List findEqMstrList(MaEqMstrCommonDTO maEqMstrCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maEqMstrCommonDTO.getCompNo();
        
        query.append("SELECT															");
        query.append("		''											seqNo,			");
        query.append("		'' 											isDelCheck,		");
        query.append("		x.equip_id									equipId,		");
        query.append("		x.item_no									itemNo,			");
        query.append("		DECODE(x.eqctg_type,'MD','('||x.old_eq_no||')'||x.description,x.description) equipDesc,		");
        query.append("		(SELECT full_desc											");
        query.append("		   FROM TAEQLOC												");
        query.append("		  WHERE comp_no = x.comp_no									");
        query.append("		    AND eqloc_id = x.eqloc_id)				eqLocDesc,		");
        query.append("		(SELECT full_desc											");
        query.append("		   FROM TAEQCTG												");
        query.append("		  WHERE comp_no = x.comp_no									");
        query.append("		    AND eqctg_id = x.eqctg_id)				eqCtgDesc,		");
        query.append("		x.maker										maker,			");
        query.append("		x.model_no									modelNo,		");
        query.append("		SFACODE_TO_DESC(x.plf_type,'PLF_TYPE','SYS','','"+user.getLangId()+"')	plfTypeDesc,		");
        query.append("		x.eqctg_type								eqCtgType,										");
        query.append("		SFACODE_TO_DESC(x.eqctg_type,'EQCTG_TYPE','SYS','','"+user.getLangId()+"')	eqCtgTypeDesc,	");
        query.append("		SFACODE_TO_DESC(x.air_safety,'AIR_SAFETY','SYS','','"+user.getLangId()+"')	isLawEq,		");
        query.append("		(SELECT description											");
        query.append("		   FROM TADEPT												");
        query.append("		  WHERE comp_no = x.comp_no									");
        query.append("		    AND dept_id = x.dept_id)				deptDesc,		");
        query.append("		(SELECT emp_name											");
        query.append("		   FROM TAEMP												");
        query.append("		  WHERE comp_no = x.comp_no									");
        query.append("		    AND emp_id = x.main_mng_id)				mainMngName,	");
        query.append("		(SELECT emp_name											");
        query.append("		   FROM TAEMP												");
        query.append("		  WHERE comp_no = x.comp_no									");
        query.append("		    AND emp_id = x.sub_mng_id)				subMngName,		");
        query.append("		x.dept_id									deptId,			");
        query.append("		x.excel_no									excelNo,		");
        query.append("      SFACODE_TO_DESC(x.eq_status,'EQ_STATUS','SYS','','"+user.getLangId()+"')eqstatus,   						");
        query.append("		(select param1 from tacdsysd where list_type='EQCTG_TYPE' AND cdsysd_no = x.eqctg_type) param,				");
        query.append("      SFACODE_TO_DESC(x.revision_status,'REVISION_STATUS','SYS','','"+user.getLangId()+"')    revisionStatus,   	");
        query.append("      x.is_last_version                                  isLastVersion        		");
        query.append("      ,x.eq_status                                eqStatusId                   		");
        query.append("      ,SFACODE_TO_DESC(x.eq_status,'EQ_STATUS','SYS','','ko') eqStatusDesc      		");
        query.append("      ,x.eqctg_type                                	eqCtgTypeId              		");
        query.append("      ,x.capacity                                    	capacity             			");
        query.append("      ,x.util_capa                                	utilCapa              			");
        query.append("      ,x.old_eq_no                                	oldEqNo           			   	");
        query.append("      ,x.serial_no                               	 	serialNo           			 	");
        query.append("      ,x.as_vendor                                	asVendor             			");
        query.append("      ,x.as_phone                                    	asPhone               			");
        query.append("      ,x.eq_grade                                   	 eqGradeId            			");
        query.append("      ,SFACODE_TO_DESC(x.eq_grade,'EQ_GRADE','SYS','','ko')    eqGradeDesc         	");
        query.append("      ,x.emg_grade                                emgGrade                    		");
        query.append("      ,SFACODE_TO_DESC(x.emg_grade,'EMG_GRADE','SYS','','ko')    emgGradeDesc         ");
        query.append("      ,x.imp_grade                                impGrade                    		");
        query.append("      ,SFACODE_TO_DESC(x.imp_grade,'IMP_GRADE','SYS','','ko')    impGradeDesc       	");
        query.append("      ,x.eq_family                                eqFamily                    ");
        query.append("      ,SFACODE_TO_DESC(x.eq_family,'EQ_FAMILY','SYS','','"+user.getLangId()+"')   eqFamilyDesc    ");
        query.append("FROM   TAEQUIPMENT x																	");
        query.append("WHERE  1 = 1                    														");
        query.append(this.getWhere(maEqMstrCommonDTO, user));

        query.getOrderByQuery("x.ord_no", maEqMstrCommonDTO.getOrderBy(), maEqMstrCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maEqMstrCommonDTO.getIsLoadMaxCount(), maEqMstrCommonDTO.getFirstRow()));
}
    
    /**
     * grid find
     * @author  hyosung
     * @version $Id: MaEqMstrListDAO.java,v 1.0 2015/12/02 09:14:12 hyosung Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @return List
     */
    public List findEqMachMstrList(MaEqMstrCommonDTO maEqMstrCommonDTO, User user)
    {
        /**생산설비 */    
        QueryBuffer query = new QueryBuffer();
        String compNo = maEqMstrCommonDTO.getCompNo();
        
        query.append("SELECT                                                            			");
        query.append("      ''                                           seqNo          			");
        query.append("      ,''                                          isDelCheck     			");
        query.append("      ,x.equip_id                                  id        			        ");
        query.append("      ,x.equip_id                                  equipId        			");
        query.append("      ,x.item_no                                   itemNo         			");
        query.append("      ,DECODE(x.eqctg_type,'MD','('||x.old_eq_no||')'||x.description,x.description) equipDesc     ");
        query.append("      ,(SELECT full_desc                                           			");
        query.append("          FROM TAEQLOC                                             			");
        query.append("         WHERE comp_no = x.comp_no                                 			");
        query.append("           AND eqloc_id = x.eqloc_id)              eqLocDesc      			");
        query.append("      ,(SELECT full_desc                                           			");
        query.append("          FROM TAEQCTG                                             			");
        query.append("         WHERE comp_no = x.comp_no                                 			");
        query.append("           AND eqctg_id = x.eqctg_id)              eqCtgDesc      			");
        query.append("      ,x.maker                                     maker          			");
        query.append("      ,x.model_no                                  modelNo        			");
        query.append("      ,x.setup_date                                setupDate      			");
        query.append("      ,x.as_name                                   asName	        			");
        query.append("      ,x.ord_no                                  	 ordNo	        			");
        query.append("      ,SFACODE_TO_DESC(x.plf_type,'PLF_TYPE','SYS','','"+user.getLangId()+"')  plfTypeDesc		");
        query.append("      ,x.eqctg_type                                eqCtgType      			");
        query.append("      ,SFACODE_TO_DESC(x.eqctg_type,'EQCTG_TYPE','SYS','','"+user.getLangId()+"')  eqCtgTypeDesc	");
        query.append("		,SFACODE_TO_DESC(x.air_safety,'AIR_SAFETY','SYS','','"+user.getLangId()+"')	isLawEq			");
        query.append("      ,(SELECT description                                         			");
        query.append("          FROM TADEPT                                              			");
        query.append("         WHERE comp_no = x.comp_no                                 			");
        query.append("           AND dept_id = x.dept_id)                deptDesc       			");
        query.append("      ,(SELECT emp_name                                            			");
        query.append("          FROM TAEMP                                               			");
        query.append("         WHERE comp_no = x.comp_no                                 			");
        query.append("           AND emp_id = x.main_mng_id)             mainMngName    			");
        query.append("      ,(SELECT emp_name                                            			");
        query.append("          FROM TAEMP                                               			");
        query.append("         WHERE comp_no = x.comp_no                                 			");
        query.append("           AND emp_id = x.sub_mng_id)              subMngName     			");
        query.append("      ,x.dept_id                                   deptId         			");
        query.append("      ,x.excel_no                                  excelNo        			");
        query.append("      ,x.remark			                                        			");
        query.append("      ,SFACODE_TO_DESC(x.eq_status,'EQ_STATUS','SYS','','"+user.getLangId()+"')eqstatus	");
        query.append("      ,(select param1 from tacdsysd where list_type='EQCTG_TYPE' AND cdsysd_no = x.eqctg_type) param	");
        query.append("      ,SFACODE_TO_DESC(x.revision_status,'REVISION_STATUS','SYS','','"+user.getLangId()+"')    revisionStatus	");
        query.append("      ,x.is_last_version                          isLastVersion        		");
        query.append("      ,x.eq_status                                eqStatusId                  ");
        query.append("      ,SFACODE_TO_DESC(x.eq_status,'EQ_STATUS','SYS','','ko') eqStatusDesc    ");
        query.append("      ,x.eqctg_type                               eqCtgTypeId              	");
        query.append("      ,x.capacity                                 capacity             		");
        query.append("      ,x.util_capa                                utilCapa              		");
        query.append("      ,x.old_eq_no                                oldEqNo              		");
        query.append("      ,x.serial_no                                serialNo             		");
        query.append("      ,x.as_vendor                                asVendor             		");
        query.append("      ,x.as_phone                                 asPhone               		");
        query.append("      ,x.eq_grade                                 eqGradeId             		");
        query.append("      ,SFACODE_TO_DESC(x.eq_grade,'EQ_GRADE','SYS','','ko')	eqGradeDesc     ");
        query.append("      ,x.emg_grade                                emgGrade                    ");
        query.append("      ,SFACODE_TO_DESC(x.emg_grade,'EMG_GRADE','SYS','','ko')	emgGradeDesc    ");
        query.append("      ,x.imp_grade                                impGrade                    ");
        query.append("      ,SFACODE_TO_DESC(x.imp_grade,'IMP_GRADE','SYS','','ko')	impGradeDesc	");
        query.append("      ,x.eq_family                                eqFamily                    ");
        query.append("      ,SFACODE_TO_DESC(x.eq_family,'EQ_FAMILY','SYS','','"+user.getLangId()+"')	eqFamilyDesc	");
        query.append("      ,y.is_radiost 								isRadiost					");
        query.append("      ,y.radiost_type 							radiostType					");
        query.append("      ,y.radiost_license_no 						radiostLicenseNo			");
        query.append("      ,y.frequency															");
        query.append("      ,y.channel       														");
        query.append("      ,y.use_year 								useYear						");
        query.append("      ,y.output																");
        query.append("      ,y.call_sign 								callSign					");
        query.append("      ,y.antenna_type 							antennaType					");
        query.append("      ,y.wave_type 								waveType					");
        query.append("      ,y.radiost_pm_date 							radiostPmDate				");
        query.append("      ,y.radiost_insp_cycle 						radiostInspCycle			");
        query.append("      ,y.radiost_val_period 						radiostValPeriod			");
        query.append("      ,y.radiost_last_insp_date 					radiostLastInspDate			");
        query.append("      ,y.radiost_insp_agency 						radiostInspAgency			");
        query.append("      ,y.radiost_func 							radiostFunc					");
        query.append("      ,y.is_fins 									isFins						");
        query.append("      ,y.fins_airport_desc 						finsAirportDesc				");
        query.append("      ,y.airport_loc 								airportLoc					");
        query.append("      ,y.eq_desc 									eqDesc						");
        query.append("      ,y.run_date 								runDate						");
        query.append("      ,y.first_adj_remark 						firstAdjRemark				");
        query.append("      ,y.operinsp_pass_date 						operinspPassDate			");
        query.append("      ,y.operinsp_remark 							operinspRemark				");
        query.append("      ,y.latitude																");
        query.append("      ,y.longitude															");
        query.append("      ,y.altitude																");
        query.append("      ,y.rwy_center_len 							rwyCenterLen				");
        query.append("      ,y.rwy_end_len 								rwyEndLen					");
        query.append("      ,y.len_from_airport 						lenFromAirport				");
        query.append("      ,y.len_from_city 							lenFromCity					");
        query.append("      ,y.maintenance_manager 						maintenanceManager			");
        query.append("      ,y.maintenance_phone 						maintenancePhone			");
        query.append("      ,y.radiost_desc 							radiostDesc					");
        query.append("      ,y.radiost_freq 							radiostFreq					");
        query.append("      ,y.cntreq_loc 								cntreqLoc					");
        query.append("      ,y.notam																");
        query.append("      ,y.eq_owner 								eqOwner						");
        query.append("      ,y.add_remark 								addRemark					");
        query.append("      ,y.cre_date 								creDate						");
        query.append("      ,y.cre_by 									creBy						");
        query.append("      ,y.creuser_position 						creuserPosition				");
        query.append("      ,(SELECT SUM(a.tot_maint_price) 										");
        query.append("      	FROM TAEQPART a														");
        query.append("         WHERE 1=1															");
        query.append("      	 AND a.comp_no = x.comp_no											");
        query.append("      	 AND a.equip_id = x.equip_id)			totMaintPrice				");
        query.append("      ,loc2.ord_no 								loc2ord  					");
        query.append("      ,loc3.ord_no 								loc3ord  					");
        query.append("      ,loc4.ord_no 								loc4ord  					");
        query.append("FROM   TAEQUIPMENT x  LEFT OUTER JOIN TAEQNAVIGATION y ON x.comp_no = y.comp_no AND x.equip_id = y.equip_id	");
        query.append("            LEFT OUTER JOIN taeqloc loc1 ON x.comp_no = loc1.comp_no AND x.eqloc_id = loc1.eqloc_id 			");
        query.append("            LEFT OUTER JOIN taeqloc loc2 ON loc1.comp_no = loc2.comp_no AND loc1.p_eqloc_id = loc2.eqloc_id 	");
        query.append("            LEFT OUTER JOIN taeqloc loc3 ON loc2.comp_no = loc3.comp_no AND loc2.p_eqloc_id = loc3.eqloc_id 	");
        query.append("            LEFT OUTER JOIN taeqloc loc4 ON loc3.comp_no = loc4.comp_no AND loc3.p_eqloc_id = loc4.eqloc_id 	");
        query.append("            LEFT OUTER JOIN taeqloc loc5 ON loc4.comp_no = loc5.comp_no AND loc4.p_eqloc_id = loc5.eqloc_id 	");

        query.append("WHERE  1 = 1                                                          	");
        if (CommonUtil.isNullCheck(maEqMstrCommonDTO.getSelectedEqCtgTypeId())) {
        	query.append("AND    x.eqctg_type='AS' 													");
		} else {
			query.getAndQuery("x.eqctg_type", maEqMstrCommonDTO.getSelectedEqCtgTypeId());
		}
//        query.append("FROM   TAEQUIPMENT x ,  (SELECT a.eqloc_id		");
//        query.append("                                          FROM taeqloc a	");
//        query.append("                                         START WITH p_eqloc_id = '0'	");
//        query.append("                                         CONNECT BY PRIOR eqloc_id = p_eqloc_id	");
//        query.append("                                         ORDER SIBLINGS BY eqloc_id)  y         ");
//        query.append("       AND y.eqloc_id = x.eqloc_id								");
        //무선국시설
        query.getAndQuery("y.is_radiost", maEqMstrCommonDTO.getFilterIsRadiost());
        //비행검사항목
        query.getAndQuery("y.is_fins", maEqMstrCommonDTO.getFilterIsFins());
        query.append(this.getWhere(maEqMstrCommonDTO, user));
//        query.getOrderByQuery(" x.ord_no", maEqMstrCommonDTO.getOrderBy(), maEqMstrCommonDTO.getDirection());
        query.append("ORDER BY  loc2.ord_no, loc3.ord_no, loc4.ord_no  							");
        
        return getJdbcTemplate().queryForList(query.toString(maEqMstrCommonDTO.getIsLoadMaxCount(), maEqMstrCommonDTO.getFirstRow()));
}
    
    
    /**
     * grid find
     * @author  hyosung
     * @version $Id: MaEqMstrListDAO.java,v 1.0 2015/12/02 09:14:12 hyosung Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @return List
     */
    public List findEqUtilMstrList(MaEqMstrCommonDTO maEqMstrCommonDTO, User user)
    {
        /**Utility */    
        QueryBuffer query = new QueryBuffer();
        String compNo = maEqMstrCommonDTO.getCompNo();
        
        query.append("SELECT                                                            ");
        query.append("      ''                                          seqNo,          ");
        query.append("      ''                                          isDelCheck,     ");
        query.append("      x.equip_id                                  equipId,        ");
        query.append("      x.item_no                                   itemNo,         ");
        query.append("      DECODE(x.eqctg_type,'MD','('||x.old_eq_no||')'||x.description,x.description) equipDesc,     ");
        query.append("      (SELECT full_desc                                           ");
        query.append("         FROM TAEQLOC                                             ");
        query.append("        WHERE comp_no = x.comp_no                                 ");
        query.append("          AND eqloc_id = x.eqloc_id)              eqLocDesc,      ");
        query.append("      (SELECT full_desc                                           ");
        query.append("         FROM TAEQCTG                                             ");
        query.append("        WHERE comp_no = x.comp_no                                 ");
        query.append("          AND eqctg_id = x.eqctg_id)              eqCtgDesc,      ");
        query.append("      x.maker                                     maker,          ");
        query.append("      x.model_no                                  modelNo,        ");
        query.append("      SFACODE_TO_DESC(x.plf_type,'PLF_TYPE','SYS','','"+user.getLangId()+"')  plfTypeDesc,");
        query.append("      x.eqctg_type                                eqCtgType,      ");
        query.append("      SFACODE_TO_DESC(x.eqctg_type,'EQCTG_TYPE','SYS','','"+user.getLangId()+"')  eqCtgTypeDesc,");
        query.append("		SFACODE_TO_DESC(x.air_safety,'AIR_SAFETY','SYS','','"+user.getLangId()+"')	isLawEq,");
        query.append("      (SELECT description                                         ");
        query.append("         FROM TADEPT                                              ");
        query.append("        WHERE comp_no = x.comp_no                                 ");
        query.append("          AND dept_id = x.dept_id)                deptDesc,       ");
        query.append("      (SELECT emp_name                                            ");
        query.append("         FROM TAEMP                                               ");
        query.append("        WHERE comp_no = x.comp_no                                 ");
        query.append("          AND emp_id = x.main_mng_id)             mainMngName,    ");
        query.append("      (SELECT emp_name                                            ");
        query.append("         FROM TAEMP                                               ");
        query.append("        WHERE comp_no = x.comp_no                                 ");
        query.append("          AND emp_id = x.sub_mng_id)              subMngName,     ");
        query.append("      x.dept_id                                   deptId,         ");
        query.append("      x.excel_no                                  excelNo,        ");
        query.append("      SFACODE_TO_DESC(x.eq_status,'EQ_STATUS','SYS','','"+user.getLangId()+"')eqstatus,    ");
        query.append("      (select param1 from tacdsysd where list_type='EQCTG_TYPE' AND cdsysd_no = x.eqctg_type) param,");
        query.append("      SFACODE_TO_DESC(x.revision_status,'REVISION_STATUS','SYS','','"+user.getLangId()+"')    revisionStatus,    ");
        query.append("      x.is_last_version                                  isLastVersion        ");
        query.append("      ,x.eq_status                                eqStatusId                   ");
        query.append("      ,SFACODE_TO_DESC(x.eq_status,'EQ_STATUS','SYS','','ko') eqStatusDesc      ");
        query.append("      ,x.eqctg_type                                eqCtgTypeId              ");
        query.append("      ,x.capacity                                    capacity             ");
        query.append("      ,x.util_capa                                utilCapa              ");
        query.append("      ,x.old_eq_no                                oldEqNo              ");
        query.append("      ,x.serial_no                                serialNo             ");
        query.append("      ,x.as_vendor                                asVendor             ");
        query.append("      ,x.as_phone                                    asPhone               ");
        query.append("      ,x.eq_grade                                    eqGradeId             ");
        query.append("      ,SFACODE_TO_DESC(x.eq_grade,'EQ_GRADE','SYS','','ko')    eqGradeDesc         ");
        query.append("      ,x.emg_grade                                emgGrade                    ");
        query.append("      ,SFACODE_TO_DESC(x.emg_grade,'EMG_GRADE','SYS','','ko')    emgGradeDesc               ");
        query.append("      ,x.imp_grade                                impGrade                    ");
        query.append("      ,SFACODE_TO_DESC(x.imp_grade,'IMP_GRADE','SYS','','ko')    impGradeDesc       ");
        query.append("      ,x.eq_family                                eqFamily                    ");
        query.append("      ,SFACODE_TO_DESC(x.eq_family,'EQ_FAMILY','SYS','','"+user.getLangId()+"')   eqFamilyDesc    ");
        query.append("      ,x.setup_date                               setupDate       ");
        query.append("		,(SELECT b.key_name  																	");
        query.append("          FROM TACDSYSD A  																	");
        query.append("       		INNER JOIN TALANG b ON A.key_no = b.key_no AND A.key_type = b.key_type 			");
        query.append("            	INNER JOIN TAEQLOC c ON A.cdsysd_no = c.airport_code  							");
        query.append("         WHERE list_type = 'AIRPORT_CODE'  													");
        query.append("           AND c.eqloc_id = x.eqloc_id) 			airportDesc 								");
        query.append("FROM   TAEQUIPMENT x                                              ");
        query.append("WHERE  1 = 1                                                      ");
        query.append("       AND   x.eqctg_type='UT'                                    ");
        query.append(this.getWhere(maEqMstrCommonDTO, user));

        query.getOrderByQuery("x.ord_no", maEqMstrCommonDTO.getOrderBy(), maEqMstrCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maEqMstrCommonDTO.getIsLoadMaxCount(), maEqMstrCommonDTO.getFirstRow()));
    }
    
    /**
     * grid find
     * @author  hyosung
     * @version $Id: MaEqMstrListDAO.java,v 1.0 2015/12/02 09:14:12 hyosung Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @return List
     */
    public List findEqBuildMstrList(MaEqMstrCommonDTO maEqMstrCommonDTO, User user)
    {
        /**토지,건물 */    
        QueryBuffer query = new QueryBuffer();
        String compNo = maEqMstrCommonDTO.getCompNo();
        
        query.append("SELECT                                                             ");
        query.append("       ''                                          seqNo           ");
        query.append("      ,''                                          isDelCheck      ");
        query.append("      ,x.equip_id                                  equipId         ");
        query.append("      ,x.item_no                                   itemNo          ");
        query.append("      ,DECODE(x.eqctg_type,'MD','('||x.old_eq_no||')'||x.description,x.description) equipDesc     ");
        query.append("      ,(SELECT full_desc                                           ");
        query.append("         FROM TAEQLOC                                              ");
        query.append("        WHERE comp_no = x.comp_no                                  ");
        query.append("          AND eqloc_id = x.eqloc_id)              eqLocDesc        ");
        query.append("      ,(SELECT full_desc                                           ");
        query.append("         FROM TAEQCTG                                              ");
        query.append("        WHERE comp_no = x.comp_no                                  ");
        query.append("          AND eqctg_id = x.eqctg_id)              eqCtgDesc        ");
        query.append("      ,SFACODE_TO_DESC(x.plf_type,'PLF_TYPE','SYS','','"+user.getLangId()+"')  plfTypeDesc");
        query.append("      ,x.eqctg_type                                eqCtgType       ");
        query.append("      ,SFACODE_TO_DESC(x.eqctg_type,'EQCTG_TYPE','SYS','','"+user.getLangId()+"')  eqCtgTypeDesc");
        query.append("      ,(SELECT description                                         ");
        query.append("         FROM TADEPT                                               ");
        query.append("        WHERE comp_no = x.comp_no                                  ");
        query.append("          AND dept_id = x.dept_id)                deptDesc         ");
        query.append("      ,(SELECT emp_name                                            ");
        query.append("         FROM TAEMP                                                ");
        query.append("        WHERE comp_no = x.comp_no                                  ");
        query.append("          AND emp_id = x.main_mng_id)             mainMngName      ");
        query.append("      ,(SELECT emp_name                                            ");
        query.append("         FROM TAEMP                                                ");
        query.append("        WHERE comp_no = x.comp_no                                  ");
        query.append("          AND emp_id = x.sub_mng_id)              subMngName       ");
        query.append("      ,x.remark                                   remark           ");
        query.append("      ,y.addr                                     buildAddres      ");
        query.append("      ,y.area                                     buildArea        ");
        query.append("      ,y.struct                                   buildStruct      ");
        query.append("      ,y.FLOOR                                    buildFloor       ");
        query.append("      ,y.section                                  buildSection     ");
        query.append("      ,x.dept_id                                  deptId          ");
        query.append("      ,x.excel_no                                 excelNo         ");
        query.append("      ,SFACODE_TO_DESC(x.eq_status,'EQ_STATUS','SYS','','"+user.getLangId()+"')  eqstatus    ");
        query.append("      ,(select param1 from tacdsysd where list_type='EQCTG_TYPE' AND cdsysd_no = x.eqctg_type) param,   ");
        query.append("      SFACODE_TO_DESC(x.revision_status,'REVISION_STATUS','SYS','','"+user.getLangId()+"')    revisionStatus,    ");
        query.append("      x.is_last_version                           isLastVersion                                               ");
        query.append("      ,x.run_date                                 runDate                                                     ");
        query.append("      ,x.emg_grade                                emgGrade                                                    ");
        query.append("      ,SFACODE_TO_DESC(x.emg_grade,'EMG_GRADE','SYS','','ko')    emgGradeDesc                                 ");
        query.append("      ,x.imp_grade                                impGrade                                                    ");
        query.append("      ,SFACODE_TO_DESC(x.imp_grade,'IMP_GRADE','SYS','','ko')    impGradeDesc                                 ");
        query.append("      ,x.limit_year                               limitYear                                                   ");
        query.append("      ,x.p_equip_id                               parentEquipId                                               ");
        query.append("      ,(SELECT description FROM TAEQUIPMENT a                                                                 ");
        query.append("       WHERE a.comp_no=x.comp_no AND a.equip_id=x.p_equip_id) pEquipDesc                                 ");
        query.append("      ,x.as_vendor                                asVendor                                                    ");
        query.append("      ,x.as_name                                  asName                                                      ");
        query.append("      ,x.as_phone                                 asPhone                                                         ");
        query.append("      ,x.eq_grade                                 eqGradeId                                           " );
        query.append("       ,x.setup_date                              setupDate                                            ");
        query.append("      ,x.eq_family                                eqFamily                    ");
        query.append("      ,SFACODE_TO_DESC(x.eq_family,'EQ_FAMILY','SYS','','"+user.getLangId()+"')   eqFamilyDesc    ");
        query.append("FROM   TAEQUIPMENT x LEFT OUTER JOIN TAEQBUILDING y                                                    ");
        query.append("       ON  x.comp_no=y.comp_no                                                                         ");
        query.append("       AND x.equip_id=y.equip_id                                                                       ");
        query.append("WHERE  1 = 1                                                                                           ");
        query.append("AND    x.eqctg_type='BD'                                    		 ");
        query.getLikeQuery("y.addr", maEqMstrCommonDTO.getEqBuildAddr());
        query.append(this.getWhere(maEqMstrCommonDTO, user));
        query.getOrderByQuery("x.ord_no", maEqMstrCommonDTO.getOrderBy(), maEqMstrCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maEqMstrCommonDTO.getIsLoadMaxCount(), maEqMstrCommonDTO.getFirstRow()));
}
    
    /**
     * grid find
     * @author  hyosung
     * @version $Id: MaEqMstrListDAO.java,v 1.0 2015/12/02 09:14:12 hyosung Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @return List
     */
    public List findEqToolMstrList(MaEqMstrCommonDTO maEqMstrCommonDTO, User user)
    {
        /**Tool */    
        QueryBuffer query = new QueryBuffer();
        String compNo = maEqMstrCommonDTO.getCompNo();
        
        query.append("SELECT                                                            	");
        query.append("      ''                                          seqNo          		");
        query.append("      ,''                                         isDelCheck     		");
        query.append("      ,x.equip_id                                 equipId        		");
        query.append("      ,x.item_no                                  itemNo         		");
        query.append("      ,DECODE(x.eqctg_type,'MD','('||x.old_eq_no||')'||x.description,x.description) equipDesc     ");
        query.append("      ,(SELECT full_desc                                           	");
        query.append("        FROM 	 TAEQLOC                                             	");
        query.append("        WHERE  comp_no = x.comp_no                                 	");
        query.append("        AND 	 eqloc_id = x.eqloc_id)             eqLocDesc      		");
        query.append("      ,(SELECT full_desc                                           	");
        query.append("        FROM   TAEQCTG                                             	");
        query.append("        WHERE  comp_no = x.comp_no                                 	");
        query.append("        AND 	 eqctg_id = x.eqctg_id)             eqCtgDesc      		");
        query.append("      ,x.maker                                    maker          		");
        query.append("      ,x.model_no                                 modelNo        		");
        query.append("      ,SFACODE_TO_DESC(x.plf_type,'PLF_TYPE','SYS','','"+user.getLangId()+"')  plfTypeDesc	");
        query.append("      ,x.eqctg_type                               eqCtgType      		");
        query.append("      ,SFACODE_TO_DESC(x.eqctg_type,'EQCTG_TYPE','SYS','','"+user.getLangId()+"')  eqCtg2		");
        query.append("		,SFACODE_TO_DESC(x.air_safety,'AIR_SAFETY','SYS','','"+user.getLangId()+"')	isLawEq		");
        query.append("      ,(SELECT description                                         	");
        query.append("        FROM 	 TADEPT                                              	");
        query.append("        WHERE  comp_no = x.comp_no                                 	");
        query.append("        AND 	 dept_id = x.dept_id)               deptDesc      		");
        query.append("      ,(SELECT emp_name                                            	");
        query.append("        FROM 	 TAEMP                                               	");
        query.append("        WHERE  comp_no = x.comp_no                                 	");
        query.append("        AND 	 emp_id = x.main_mng_id)            mainMngName    		");
        query.append("      ,(SELECT emp_name                                            	");
        query.append("        FROM 	 TAEMP                                               	");
        query.append("        WHERE  comp_no = x.comp_no                                 	");
        query.append("        AND 	 emp_id = x.sub_mng_id)             subMngName     		");
        query.append("      ,x.dept_id                                  deptId         		");
        query.append("      ,x.excel_no                                 excelNo            	");
        query.append("      ,x.eq_family                                eqFamily                    ");
        query.append("      ,SFACODE_TO_DESC(x.eq_family,'EQ_FAMILY','SYS','','"+user.getLangId()+"')   eqFamilyDesc    ");
        query.append("      ,x.p_equip_id                               parentEquipId    	");
        query.append("      ,x.p_equip_id                               parentItemNo    	");
        query.append("      ,(SELECT xx.description FROM TAEQUIPMENT xx where xx.equip_id=x.p_equip_id) pEquipDesc    ");
        query.append("      ,SFACODE_TO_DESC(x.eq_status,'EQ_STATUS','SYS','','"+user.getLangId()+"')eqstatus	");
        query.append("      ,y.guage_type                               guaTypeId         	");
        query.append("      ,y.measure_unit                             measureunit         ");
        query.append("      ,y.all_range                              	totalRange         	");
        query.append("      ,y.accuracy                              	accuracy         	");
        query.append("      ,y.use_range                              	measureRange        ");
        query.append("      ,y.tolerance                              	allowValue        	");
        query.append("      ,SFACODE_TO_DESC(y.guage_type,'GUAGE_TYPE','USR','"+compNo+"','ko') guaTypeDesc	");
        query.append("      ,(SELECT param1 FROM TACDSYSD where list_type='EQCTG_TYPE' AND cdsysd_no = x.eqctg_type) param	");
        query.append("      ,SFACODE_TO_DESC(x.revision_status,'REVISION_STATUS','SYS','','"+user.getLangId()+"')    revisionStatus	");
        query.append("      ,x.is_last_version                          isLastVersion		");
        query.append("		,(SELECT b.key_name  																	");
        query.append("          FROM TACDSYSD A  																	");
        query.append("       		INNER JOIN TALANG b ON A.key_no = b.key_no AND A.key_type = b.key_type 			");
        query.append("            	INNER JOIN TAEQLOC c ON A.cdsysd_no = c.airport_code  							");
        query.append("         WHERE list_type = 'AIRPORT_CODE'  													");
        query.append("           AND c.eqloc_id = x.eqloc_id) 			airportDesc 								");
        query.append("FROM   TAEQUIPMENT x LEFT OUTER JOIN TAEQTOOL y                       ");
        query.append("       ON x.comp_no=y.comp_no                                         ");
        query.append("       AND x.equip_id=y.equip_id                                      ");
        query.append("WHERE  1 = 1                                                      	");
        query.append("AND    x.eqctg_type='TL'                                    			");
        
        query.append(this.getWhere(maEqMstrCommonDTO, user));

        query.getOrderByQuery("x.ord_no", maEqMstrCommonDTO.getOrderBy(), maEqMstrCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maEqMstrCommonDTO.getIsLoadMaxCount(), maEqMstrCommonDTO.getFirstRow()));
}
    
    
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaEqMstrMoldListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @return List
     */
    public List findEqMoldMstrList(MaEqMstrCommonDTO maEqMstrCommonDTO,User user)
    {
        /**금형*/
        QueryBuffer query = new QueryBuffer();
        String compNo = maEqMstrCommonDTO.getCompNo();
        
        query.append("SELECT                                                            ");
        query.append("      ''                                          seqNo,          ");
        query.append("      ''                                          isDelCheck,     ");
        query.append("      x.equip_id                                  equipId,        ");
        query.append("      x.item_no                                   itemNo,         ");
        query.append("      DECODE(x.eqctg_type,'MD','('||x.old_eq_no||')'||x.description,x.description) equipDesc,     ");
        query.append("      (SELECT full_desc                                           ");
        query.append("         FROM TAEQLOC                                             ");
        query.append("        WHERE comp_no = x.comp_no                                 ");
        query.append("          AND eqloc_id = x.eqloc_id)              eqLocDesc,      ");
        query.append("      (SELECT full_desc                                           ");
        query.append("         FROM TAEQCTG                                             ");
        query.append("        WHERE comp_no = x.comp_no                                 ");
        query.append("          AND eqctg_id = x.eqctg_id)              eqCtgDesc,      ");
        query.append("      x.maker                                     maker,          ");
        query.append("      x.model_no                                  modelNo,        ");
        query.append("      SFACODETODESC(x.plf_type,'PLF_TYPE','SYS','')   plfTypeDesc,");
        query.append("		SFACODE_TO_DESC(x.air_safety,'AIR_SAFETY','SYS','','"+user.getLangId()+"')	isLawEq,");
        query.append("      (SELECT description                                         ");
        query.append("         FROM TADEPT                                              ");
        query.append("        WHERE comp_no = x.comp_no                                 ");
        query.append("          AND dept_id = x.dept_id)                deptDesc,       ");
        query.append("      (SELECT emp_name                                            ");
        query.append("         FROM TAEMP                                               ");
        query.append("        WHERE comp_no = x.comp_no                                 ");
        query.append("          AND emp_id = x.main_mng_id)             mainMngName,    ");
        query.append("      (SELECT emp_name                                            ");
        query.append("         FROM TAEMP                                               ");
        query.append("        WHERE comp_no = x.comp_no                                 ");
        query.append("          AND emp_id = x.sub_mng_id)              subMngName      ");
        query.append("      ,x.old_eq_no                                OLDMOLDNO       ");
        query.append("      ,y.storage                                  STORAGE         ");
        query.append("      ,y.setcnt                                   SETCNT          ");
        query.append("      ,y.cavity                                   CAVITY          ");
        query.append("      ,y.output                                   DAILYOUTPUT     ");
        query.append("      ,x.setup_date                               SETUPDATE       ");
        query.append("      ,x.buy_amt                                  BUYAMT       	");
        query.append("      ,y.ownership                              	OWNERSHIP       ");
        query.append("      ,SFACODE_TO_DESC(x.revision_status,'REVISION_STATUS','SYS','','"+user.getLangId()+"')    revisionStatus    ");
        query.append("      ,x.is_last_version                          isLastVersion   ");
        query.append("FROM   TAEQUIPMENT x LEFT OUTER JOIN TAEQMOLD y                   ");
        query.append("    ON x.comp_no = y.comp_no                                     	");
        query.append("    AND x.equip_id = y.equip_id                                   ");
        query.append("WHERE  1 = 1                                                      ");
        query.append("    and x.EQCTG_TYPE = 'MD'                                       ");
        query.append(this.getWhere(maEqMstrCommonDTO,user));
        
        query.getOrderByQuery("x.ord_no", maEqMstrCommonDTO.getOrderBy(), maEqMstrCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maEqMstrCommonDTO.getIsLoadMaxCount(), maEqMstrCommonDTO.getFirstRow()));
    }
    
    
    public String  findTotalCount(MaEqMstrCommonDTO maEqMstrCommonDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo = maEqMstrCommonDTO.getCompNo();
    	
    	query.append("SELECT					");
    	query.append("		count(1)			");
    	query.append("FROM   TAEQUIPMENT x		");
    	query.append("WHERE  1 = 1              ");

    	query.append(this.getWhere(maEqMstrCommonDTO, user));

    	List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaEqMstrListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteEqList(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query = new QueryBuffer();
    	
    	query.append("DELETE FROM TAEQUIPMENT			");
    	query.append("WHERE equip_id	 = "+id+"		");
    	query.append("  AND comp_no	 = '"+compNo+"'		");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    
    public int deleteEqSpec(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;

    	query.append("DELETE FROM TAEQSPEC				");
    	query.append("WHERE equip_id	 = "+id+"		");
    	query.append("  AND comp_no	 = '"+compNo+"'		");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    public int deleteEqPart(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("DELETE FROM TAEQPART				");
    	query.append("WHERE equip_id	 = "+id+"		");
    	query.append("  AND comp_no	 = '"+compNo+"'		");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    public int deleteEqAsmb(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;

    	query.append("DELETE FROM TAEQASMB				");
    	query.append("WHERE equip_id	 = "+id+"		");
    	query.append("  AND comp_no	 = '"+compNo+"'		");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    public int deleteEqAsset(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;

    	query.append("DELETE FROM TAEQASSET				");
    	query.append("WHERE equip_id	 = "+id+"		");
    	query.append("  AND comp_no	 = '"+compNo+"'		");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    
    public int deleteEqVendor(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("DELETE FROM TAEQVENDOR			");
    	query.append("WHERE equip_id	 = "+id+"		");
    	query.append("  AND comp_no	 = '"+compNo+"'		");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    public int deleteEqAppList(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("DELETE FROM TAEQAPPLIST			");
    	query.append("WHERE equip_id	 = "+id+"		");
    	query.append("  AND comp_no	 = '"+compNo+"'		");
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    
    public int deleteEqMold(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;

    	query.append("DELETE FROM TAEQMOLD				");
    	query.append("WHERE equip_id	 = "+id+"		");
    	query.append("  AND comp_no	 = '"+compNo+"'		");
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    
    public int deleteEqTool(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;

    	query.append("DELETE FROM TAEQTOOL				");
    	query.append("WHERE equip_id	 = "+id+"		");
    	query.append("  AND comp_no	 = '"+compNo+"'		");
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    
    public int deleteEqBuilding(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;

    	query.append("DELETE FROM TAEQBUILDING			");
    	query.append("WHERE equip_id	 = "+id+"		");
    	query.append("  AND comp_no	 = '"+compNo+"'		");
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    
    public int deleteEqItem(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;

    	query.append("DELETE FROM TAEQITEMS				");
    	query.append("WHERE equip_id	 = "+id+"		");
    	query.append("  AND comp_no	 = '"+compNo+"'		");
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    
    public int deleteEqDevice(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;

    	query.append("DELETE FROM TAEQDEVICE			");
    	query.append("WHERE equip_id	 = "+id+"		");
    	query.append("  AND comp_no	 = '"+compNo+"'		");
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaEqMstrListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaEqMstrCommonDTO maEqMstrCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();

        // CommonDTO의 equipNo가 있는경우는 상세에서 수정 되어서 List의 한 Row만을 재조회
        if (!"".equals(maEqMstrCommonDTO.getEquipId()))
        {
            query.getAndQuery("x.equip_id", maEqMstrCommonDTO.getEquipId());
            return query.toString();
        }
        
        if("Y".equals(maEqMstrCommonDTO.getIsNotice()))
        {
        	query.append("AND SIGN(to_number(to_char(add_months(to_date(setup_date,'yyyymmdd'),12*NVL(limit_year,0)-NVL2(limit_year,12,0) ),'yyyymmdd')) -to_number( to_char(sysdate,'yyyymmdd') )) <  0 		");
//        	query.append("AND SIGN(to_number(to_char(add_months(to_date(setup_date,'yyyymmdd'),12*NVL(limit_year,0)-NVL2(limit_year,12,0) ),'yyyymmdd')) -to_number( to_char(sysdate,'yyyymmdd') )) <  0 		");
        }
        
        query.getAndQuery("x.comp_no", maEqMstrCommonDTO.getCompNo());
        query.getLikeQuery("x.description", maEqMstrCommonDTO.getFilterEquipDesc());
//        query.getLikeQuery("x.is_law_eq", maEqMstrCommonDTO.getFilterIsLawEq());
        query.getLikeQuery("x.maker", maEqMstrCommonDTO.getFilterMaker());
        query.getLikeQuery("x.model_no", maEqMstrCommonDTO.getFilterModelNo());
        query.getLikeQuery("x.old_eq_no", maEqMstrCommonDTO.getFilterOldEqNo());
        
        //항행안전시설여부
        query.getCodeLikeQuery("x.air_safety","SFACODE_TO_DESC(x.air_safety,'AIR_SAFETY','SYS','','"+user.getLangId()+"')", maEqMstrCommonDTO.getFilterAirSafety(), maEqMstrCommonDTO.getFilterAirSafetyDesc());
        
        //상태
        if ("".equals(maEqMstrCommonDTO.getEqStatusId()) && "".equals(maEqMstrCommonDTO.getEqStatusDesc()))
        {
        	query.append("AND x.eq_status NOT IN ('D','X')	");
        } 
        else
        {
        	query.getCodeLikeQuery("x.eq_status","SFACODE_TO_DESC(x.eq_status,'EQ_STATUS','SYS','','"+user.getLangId()+"')", maEqMstrCommonDTO.getEqStatusId(), maEqMstrCommonDTO.getEqStatusDesc());
        }
        
        //위치
        query.getEqLocLevelQuery("x.eqloc_id", maEqMstrCommonDTO.getFilterEqLocId(), maEqMstrCommonDTO.getFilterEqLocDesc(), compNo);

        //종류
        query.getEqCtgLevelQuery("x.eqctg_id", maEqMstrCommonDTO.getFilterEqCtgId(), maEqMstrCommonDTO.getFilterEqCtgDesc(), compNo);
        //설비중요도
        query.getSysCdQuery("x.eq_grade", maEqMstrCommonDTO.getFilterEqGradeId(), maEqMstrCommonDTO.getFilterEqGradeDesc(), "EQ_GRADE", compNo,user.getLangId());
        //최신 version 여부
        query.getSysCdQuery("x.is_last_version", maEqMstrCommonDTO.getFilterIsLastVersionId(), maEqMstrCommonDTO.getFilterIsLastVersionDesc(), "IS_USE", compNo,user.getLangId());
        //문서번호
        if(!"".equals(maEqMstrCommonDTO.getFilterDocNo())){
        	query.append("AND x.equip_id IN (SELECT object_id FROM TAREVISIONHIST WHERE 1=1 AND comp_no = '"+user.getCompNo()+"' AND revision_object_type='ASSET' 	");
        	query.getLikeQuery("doc_no", maEqMstrCommonDTO.getFilterDocNo());
        	query.append("					)																														");
        }
        //Revision No
        if(!"".equals(maEqMstrCommonDTO.getFilterRevNo())){
        	query.append("AND x.equip_id IN (SELECT object_id FROM TAREVISIONHIST WHERE 1=1 AND comp_no = '"+user.getCompNo()+"' AND revision_object_type='ASSET' 	");
        	query.getLikeQuery("rev_no", maEqMstrCommonDTO.getFilterRevNo());
        	query.append("					)																														");
        }
        //설비유형
        query.getSysCdQuery("x.eqctg_type", maEqMstrCommonDTO.getFilterEqCtgTypeId(), maEqMstrCommonDTO.getFilterEqCtgTypeDesc(), "EQCTG_TYPE", compNo,user.getLangId());
        //내,외자 구분
        query.getSysCdQuery("x.plf_type", maEqMstrCommonDTO.getFilterPlfTypeId(), maEqMstrCommonDTO.getFilterPlfTypeDesc(), "PLF_TYPE", compNo,user.getLangId());
        //관리부서
        query.getDeptLevelQuery("x.dept_id", maEqMstrCommonDTO.getFilterDeptId(), maEqMstrCommonDTO.getFilterDeptDesc(), compNo);
        //관리자(정)
        query.getCodeLikeQuery("x.main_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = x.main_mng_id AND a.comp_no='"+compNo+"')", 
        		maEqMstrCommonDTO.getFilterMainMngId(), maEqMstrCommonDTO.getFilterMainMngName());
        //관리자(부)
        query.getCodeLikeQuery("x.sub_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = x.sub_mng_id AND a.comp_no='"+compNo+"')", 
        		maEqMstrCommonDTO.getFilterSubMngId(), maEqMstrCommonDTO.getFilterSubMngName());
        //상위설비
        query.getCodeLikeQuery("x.p_equip_id", "(SELECT a.description FROM TAEQUIPMENT a where a.equip_id=x.p_equip_id AND a.comp_no='"+compNo+"')",
                maEqMstrCommonDTO.getFilterPEqId(), maEqMstrCommonDTO.getFilterPEqDesc());
        // 시설분류
        query.getSysCdQuery("x.eq_family", maEqMstrCommonDTO.getFilterEqFamily(), maEqMstrCommonDTO.getFilterEqFamilyDesc(), "EQ_FAMILY", compNo, user.getLangId());
        
        return query.toString();
    }

	public int insertQrCode(String id, String compNo, User loginUser) {
		QueryBuffer query = new QueryBuffer();

		query = new QueryBuffer();
    	
		 query.append("INSERT INTO TAEQQRPRINT (   ");
	        query.append("        comp_no               ");
	        query.append("        ,user_id              ");
	        query.append("        ,equip_id             ");
	        query.append(")                             ");
	        query.append("VALUES (                      ");
	        query.append("        :comp_no              ");
	        query.append("        ,:user_id             ");
	        query.append("        ,:equip_id            ");
	        query.append(")                             ");
    	
	        
	        Object[] objects = new Object[]{
	        		loginUser.getCompNo(),
	        		loginUser.getUserId(),
	        		id
	        };
	        
	        int result = this.getJdbcTemplate().update(query.toString(),objects);

	        return result;
	}
	public int insertListQrCode(MaEqMstrCommonDTO maEqMstrCommonDTO, User loginUser) {
		QueryBuffer query = new QueryBuffer();
		
		query = new QueryBuffer();
		
		query.append("INSERT INTO TAEQQRPRINT (     ");
		query.append("        comp_no               ");
		query.append("        ,user_id              ");
		query.append("        ,equip_id             ");
		query.append(")                             ");
		query.append("SELECT x.comp_no,?,x.equip_id ");
		query.append("FROM   TAEQUIPMENT x			");
        query.append("WHERE  1 = 1                	");
        query.append(this.getWhere(maEqMstrCommonDTO, loginUser));
		
		Object[] objects = new Object[]{
				loginUser.getUserId()
		};
		
		int result = this.getJdbcTemplate().update(query.toString(),objects);
		
		return result;
	}

	public int deleteQrCode(User loginUser) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("DELETE TAEQQRPRINT      ");
        query.append("WHERE  comp_no = :comp_no ");
        query.append("AND    user_id = :user_id ");

        Object[] objects = new Object[]{
                loginUser.getCompNo()
                ,loginUser.getUserId()
        };

        int result = this.getJdbcTemplate().update(query.toString(),objects);

        return result;
    }
	
	/**
	 * copy detail insert
	 * @param maEqMstrDetailDTO
	 * @return
	 */
	public int insertCopyDetail(String newId, String oldId,String revisionHistId,String revisionStatus, User user, String isCopy)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAEQUIPMENT												");
    	query.append("(comp_no, equip_id, item_no, description, eqloc_id					");
    	query.append(", eqctg_id, eq_status, dept_id, main_mng_id, sub_mng_id				");
    	query.append(", setup_date, buy_amt, plf_type, maker, model_no						");
    	query.append(", capacity, util_capa, air_safety, guaranty_date, ord_no				");
    	query.append(", remark, excel_no, as_vendor, as_name, as_phone						");
    	query.append(", old_eq_no, serial_no, eq_grade, plant, eqctg_type					");
    	query.append(", buy_date, p_equip_id, quantity, revisionhist_id, revision_status	");
    	query.append(", is_last_version, supplier, country_maker)							");
    	query.append("	SELECT																");
    	query.append("	 comp_no,		?,													");
    	if("Y".equals(isCopy)) query.append(""+newId+","); // 설비복사
    	else query.append("item_no, ");	//설비 개정
    		
    	if("Y".equals(isCopy)){// 설비복사
    		query.append("	 '['||(SELECT a.key_name FROM TALANG a WHERE a.key_type='LABEL' AND a.key_no='copied' AND a.lang = '"+user.getLangId()+"')||']'||	");
    	}
    	query.append("	description ");
    	query.append(", eqloc_id															");
    	query.append(", eqctg_id, eq_status, dept_id, main_mng_id, sub_mng_id				");
    	query.append(", setup_date, buy_amt, plf_type, maker, model_no						");
    	query.append(", capacity, util_capa, air_safety, guaranty_date, ord_no				");
    	query.append(", remark, excel_no, as_vendor, as_name, as_phone						");
    	query.append(", old_eq_no, serial_no, eq_grade, plant, eqctg_type					");
    	query.append(", buy_date, p_equip_id, quantity, ?, ?								");
    	query.append(", ?, supplier, country_maker											");
    	query.append("	FROM TAEQUIPMENT													");
    	query.append("	WHERE 1=1															");
    	query.append("	AND comp_no = ?														");
    	query.append("	AND equip_id= ?														");
    	
    	Object[] objects = new Object[] {
    			newId,
    			revisionHistId,
    			revisionStatus,
    			"N",
    			user.getCompNo(),
    			oldId
    	};
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
	/**
	 * copy eqasmb insert
	 * @param maEqMstrDetailDTO
	 * @return
	 */
	public int insertCopyEqAsmb(String newId, String oldId, User user)
	{
		QueryBuffer query = new QueryBuffer();
		
		query.append("INSERT INTO TAEQASMB								");
		query.append("	(comp_no,		eqasmb_id,		equip_id,		");
    	query.append("	 eq_ctg_asmb_id,eqctg_id,		is_eqtype_asmb,	");
    	query.append("	 description,	is_use,			ord_no			");
    	query.append("	) SELECT 										");
    	query.append("	 x.comp_no,		sqaeqasmb_id.nextval,	?,		");
    	query.append("	 x.eq_ctg_asmb_id,x.eqctg_id,	x.is_eqtype_asmb,");
    	query.append("	 x.description,	x.is_use,			x.ord_no	");
    	query.append("	FROM TAEQASMB x									");
		query.append("	WHERE 1=1										");
		query.append("	AND x.comp_no = ?								");
		query.append("	AND x.equip_id= ?								");
		
		Object[] objects = new Object[] {
				newId,
				user.getCompNo(),
				oldId
		};
		return this.getJdbcTemplate().update(query.toString(), objects);
	}
	public int insertCopyEqMold(String newId, String oldId, User user)
	{
		QueryBuffer query = new QueryBuffer();
		
		query.append("INSERT INTO TAEQMOLD												");
		query.append("	(comp_no, equip_id, eqmold_atype, eqmold_btype, eqstrloc_no		");
    	query.append("	 , cavity, material, method, structure, storage					");
    	query.append("	 , setcnt, output, ownership, is_disuse, disuse_date			");
    	query.append("	 , disuse_amt, disuse_vendor, use_period						");
    	query.append("	) SELECT 														");
    	query.append("	comp_no, ?, eqmold_atype, eqmold_btype, eqstrloc_no				");
    	query.append("	 , cavity, material, method, structure, storage					");
    	query.append("	 , setcnt, output, ownership, is_disuse, disuse_date			");
    	query.append("	 , disuse_amt, disuse_vendor, use_period						");
    	query.append("	FROM TAEQMOLD													");
		query.append("	WHERE 1=1														");
		query.append("	AND comp_no = ?													");
		query.append("	AND equip_id= ?													");
		
		Object[] objects = new Object[] {
				newId,
				user.getCompNo(),
				oldId
		};
		return this.getJdbcTemplate().update(query.toString(), objects);
	}
	public int insertCopyEqTool(String newId, String oldId, User user)
	{
		QueryBuffer query = new QueryBuffer();
		
		query.append("INSERT INTO TAEQTOOL													");
		query.append("	(comp_no, equip_id, measure_unit, guage_type, is_standard_eq		");
    	query.append("	 ,base_equip_id, min_unit_value, min_value, max_value, measure_tool	");
    	query.append("	 ,measure_categ, pmc_type, all_range, accuracy, use_range			");
    	query.append("	 , tolerance, pmcalibstdtp_id										");
    	query.append("	) SELECT 															");
    	query.append("	comp_no, ?, measure_unit, guage_type, is_standard_eq				");
    	query.append("	 ,base_equip_id, min_unit_value, min_value, max_value, measure_tool	");
    	query.append("	 ,measure_categ, pmc_type, all_range, accuracy, use_range			");
    	query.append("	 , tolerance, pmcalibstdtp_id										");
    	query.append("	FROM TAEQTOOL														");
		query.append("	WHERE 1=1															");
		query.append("	AND comp_no = ?														");
		query.append("	AND equip_id= ?														");
		
		Object[] objects = new Object[] {
				newId,
				user.getCompNo(),
				oldId
		};
		return this.getJdbcTemplate().update(query.toString(), objects);
	}
	public int insertCopyEqBuilding(String newId, String oldId, User user)
	{
		QueryBuffer query = new QueryBuffer();
		
		query.append("INSERT INTO TAEQBUILDING						");
		query.append("	(comp_no, equip_id, addr, area, struct		");
    	query.append("	 , floor, section							");
    	query.append("	) SELECT 									");
    	query.append("	comp_no, ?, addr, area, struct				");
    	query.append("	 , floor, section							");
    	query.append("	FROM TAEQBUILDING							");
		query.append("	WHERE 1=1									");
		query.append("	AND comp_no = ?								");
		query.append("	AND equip_id= ?								");
		
		Object[] objects = new Object[] {
				newId,
				user.getCompNo(),
				oldId
		};
		return this.getJdbcTemplate().update(query.toString(), objects);
	}
	public int insertCopyEqSpec(String newId, String oldId, User user)
	{
		QueryBuffer query = new QueryBuffer();
		
		query.append("INSERT INTO TAEQSPEC									");
		query.append("	(comp_no, eqspec_id, equip_id, categ, prompt		");
    	query.append("	 , response, uom, ord_no							");
    	query.append("	) SELECT 											");
    	query.append("	comp_no, sqaeqspec_id.nextval, ?, categ, prompt		");
    	query.append("	 , response, uom, ord_no							");
    	query.append("	FROM TAEQSPEC										");
		query.append("	WHERE 1=1											");
		query.append("	AND comp_no = ?										");
		query.append("	AND equip_id= ?										");
		
		Object[] objects = new Object[] {
				newId,
				user.getCompNo(),
				oldId
		};
		return this.getJdbcTemplate().update(query.toString(), objects);
	}
	public int insertCopyEqPart(String newId, String oldId, User user)
	{
		QueryBuffer query = new QueryBuffer();
		
		query.append("INSERT INTO TAEQPART																");
		query.append("	(comp_no, eqpart_id, eqasmb_id, equip_id, part_id								");
		query.append("	 , consist_qty																	");
		query.append("	 , eq_ctg_part_id, eq_ctg_asmb_id												");
    	query.append("	) SELECT 																		");
    	query.append("	comp_no, sqaeqpart_id.nextval, eqasmb_id, ?, part_id							");
		query.append("	 , consist_qty																	");
		query.append("	 , eq_ctg_part_id, eq_ctg_asmb_id												");
    	query.append("	FROM TAEQPART																	");
		query.append("	WHERE 1=1																		");
		query.append("	AND comp_no = ?																	");
		query.append("	AND equip_id= ?																	");
		
		Object[] objects = new Object[] {
				newId,
				user.getCompNo(),
				oldId
		};
		return this.getJdbcTemplate().update(query.toString(), objects);
	}
	public int insertCopyEqAsset(String newId, String oldId, User user)
	{
		QueryBuffer query = new QueryBuffer();
		
		query.append("INSERT INTO TAEQASSET									");
		query.append("	(comp_no, eqasset_id, asset_id, equip_id			");
    	query.append("	) SELECT 											");
    	query.append("	comp_no, sqaeqasset_id.nextval, asset_id, ?			");
    	query.append("	FROM TAEQASSET										");
		query.append("	WHERE 1=1											");
		query.append("	AND comp_no = ?										");
		query.append("	AND equip_id= ?										");
		
		Object[] objects = new Object[] {
				newId,
				user.getCompNo(),
				oldId
		};
		return this.getJdbcTemplate().update(query.toString(), objects);
	}
	public int insertCopyEqItems(String newId, String oldId, User user)
	{
		QueryBuffer query = new QueryBuffer();
		
		query.append("INSERT INTO TAEQITEMS									");
		query.append("	(comp_no, eqitem_id, equip_id, item_name, item_qty	");
    	query.append("	, remark, ord_no									");
		query.append("	) SELECT 											");
    	query.append("	comp_no, sqaeqitem_id.nextval,?,item_name, item_qty	");
    	query.append("	, remark, ord_no									");
    	query.append("	FROM TAEQITEMS										");
		query.append("	WHERE 1=1											");
		query.append("	AND comp_no = ?										");
		query.append("	AND equip_id= ?										");
		
		Object[] objects = new Object[] {
				newId,
				user.getCompNo(),
				oldId
		};
		return this.getJdbcTemplate().update(query.toString(), objects);
	}
	public int insertCopyEqVendor(String newId, String oldId, User user)
	{
		QueryBuffer query = new QueryBuffer();
		
		query.append("INSERT INTO TAEQVENDOR								");
		query.append("	(comp_no, eqvendor_id, equip_id, vendor_id			");
		query.append("	) SELECT 											");
    	query.append("	comp_no, sqaeqvendor_id.nextval, ?, vendor_id		");
    	query.append("	FROM TAEQVENDOR										");
		query.append("	WHERE 1=1											");
		query.append("	AND comp_no = ?										");
		query.append("	AND equip_id= ?										");
		
		Object[] objects = new Object[] {
				newId,
				user.getCompNo(),
				oldId
		};
		return this.getJdbcTemplate().update(query.toString(), objects);
	}
	public int insertCopyEqDevice(String newId, String oldId, User user)
	{
		QueryBuffer query = new QueryBuffer();
		
		query.append("INSERT INTO TAEQDEVICE								");
		query.append("	(comp_no, equip_id, part_id, wcode_id				");
		query.append("	) SELECT 											");
    	query.append("	comp_no, ?, part_id, wcode_id						");
    	query.append("	FROM TAEQDEVICE										");
		query.append("	WHERE 1=1											");
		query.append("	AND comp_no = ?										");
		query.append("	AND equip_id= ?										");
		
		Object[] objects = new Object[] {
				newId,
				user.getCompNo(),
				oldId
		};
		return this.getJdbcTemplate().update(query.toString(), objects);
	}
	/**
	 * copy eqasmb insert
	 * @param maEqMstrDetailDTO
	 * @return
	 */
	public int insertCopyEqHist(String newId, String oldId, User user)
	{
		QueryBuffer query = new QueryBuffer();
		
		query.append("INSERT INTO TAEQALTHIST								");
    	query.append("	(comp_no,		eqalthist_id,		upd_date,		");
    	query.append("	 upd_by,		equip_id,			item_no,		");
    	query.append("	 description,	eqloc_id,			eqctg_id,		");
    	query.append("	 eq_status,		dept_id,			main_mng_id,	");
    	query.append("	 sub_mng_id,	air_safety,			remark			");
    	query.append("	)	SELECT											");
    	query.append("	 x.comp_no,		SQAEQALTHIST_ID.nextval,TO_CHAR(SYSDATE,'YYYYMMDD HH24:MI:SS'),		");
    	query.append("	 ?,				x.equip_id,			x.item_no,		");
    	query.append("	 x.description,	x.eqloc_id,			x.eqctg_id,		");
    	query.append("	 x.eq_status,	x.dept_id,			x.main_mng_id,	");
    	query.append("	 x.sub_mng_id,	x.air_safety,		x.remark		");
    	query.append("	FROM TAEQUIPMENT x									");
		query.append("	WHERE 1=1											");
		query.append("	AND x.comp_no = ?									");
		query.append("	AND x.equip_id= ?									");
		
		Object[] objects = new Object[] {
				user.getUserId(),
				user.getCompNo(),
				newId
		};
		return this.getJdbcTemplate().update(query.toString(), objects);
	}
	
	public void SP_IF_UPD_TXEQUIPMENT(String equipId, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("begin                                                 ");
        query.append("SP_IF_UPD_TXEQUIPMENT('"+user.getCompNo()+"', "+equipId+", '"+user.getUserNo()+"');     ");
        query.append("end;                                                  ");
        
        this.getJdbcTemplate().execute(query.toString());
    }

	@Override
	public List findEqPartMstrList(MaEqMstrCommonDTO maEqMstrCommonDTO, User user) 
	{
		QueryBuffer query = new QueryBuffer();
        String compNo = maEqMstrCommonDTO.getCompNo();
        
        query.append("SELECT                                                            	");
        query.append("       ''                                          seqNo,          	");
        query.append("       ''                                          isDelCheck,     	");
        query.append("       x.equip_id                                  equipId,        	");
        query.append("       x.item_no                                   itemNo,         	");
        query.append("       DECODE(x.eqctg_type,'MD','('||x.old_eq_no||')'||x.description,x.description) equipDesc,     	");
        query.append("       (SELECT full_desc                                           	");
        query.append("          FROM TAEQLOC                                             	");
        query.append("         WHERE comp_no = x.comp_no                                 	");
        query.append("           AND eqloc_id = x.eqloc_id)              eqLocDesc,      	");
        query.append("       (SELECT full_desc                                           	");
        query.append("          FROM TAEQCTG                                             	");
        query.append("         WHERE comp_no = x.comp_no                                 	");
        query.append("           AND eqctg_id = x.eqctg_id)              eqCtgDesc,      	");
        query.append("       x.maker                                     maker,          	");
        query.append("       x.model_no                                  modelNo,        	");
        query.append("       SFACODE_TO_DESC(x.plf_type,'PLF_TYPE','SYS','','"+user.getLangId()+"')  plfTypeDesc,	");
        query.append("       x.eqctg_type                                eqCtgType,      	");
        query.append("       SFACODE_TO_DESC(x.eqctg_type,'EQCTG_TYPE','SYS','','"+user.getLangId()+"')  eqCtgTypeDesc,	");
        query.append("        x.is_law_eq                                isLawEq,        	");
        query.append("       (SELECT description                                         	");
        query.append("          FROM TADEPT                                              	");
        query.append("         WHERE comp_no = x.comp_no                                 	");
        query.append("           AND dept_id = x.dept_id)                deptDesc,       	");
        query.append("       (SELECT emp_name                                            	");
        query.append("          FROM TAEMP                                               	");
        query.append("         WHERE comp_no = x.comp_no                                 	");
        query.append("           AND emp_id = x.main_mng_id)             mainMngName,    	");
        query.append("       (SELECT emp_name                                            	");
        query.append("          FROM TAEMP                                               	");
        query.append("         WHERE comp_no = x.comp_no                                 	");
        query.append("           AND emp_id = x.sub_mng_id)              subMngName,     	");
        query.append("       x.dept_id                                   deptId,         	");
        query.append("       x.excel_no                                  excelNo,           ");
        query.append("       x.p_equip_id                                  parentEquipId,   ");
        query.append("       x.p_equip_id                                  parentItemNo,    ");
        query.append("       (SELECT xx.description FROM TAEQUIPMENT xx where xx.equip_id=x.p_equip_id) pEquipDesc,    	");
        query.append("       SFACODE_TO_DESC(x.eq_status,'EQ_STATUS','SYS','','"+user.getLangId()+"')eqstatus					");
        query.append("       ,(SELECT part_no FROM TAPARTS WHERE comp_no = x.comp_no AND part_id = y.part_id) partNo			");
        query.append("       ,(SELECT description FROM TAPARTS WHERE comp_no = x.comp_no AND part_id = y.part_id) partDesc		");
        query.append("       ,(SELECT a.wcode FROM TAWAREHOUSE a WHERE a.wcode_id = y.wcode_id AND a.comp_no = y.comp_no)  eqdeviceLocNo		");
        query.append("       ,(SELECT a.wname FROM TAWAREHOUSE a WHERE a.wcode_id = y.wcode_id AND a.comp_no = y.comp_no)  eqdeviceLocNoDesc		");
        query.append("      ,SFACODE_TO_DESC(x.revision_status,'REVISION_STATUS','SYS','','"+user.getLangId()+"')    revisionStatus    ");
        query.append("      ,x.is_last_version                           isLastVersion         ");
        query.append("      ,x.setup_date                                setupDate             ");
        query.append("      ,x.capacity                                  capacity              ");
        query.append("      ,x.util_capa                                 utilCapa              ");
        query.append("      ,x.buy_amt                                   buyAmt                ");
        query.append("      ,x.air_safety                                airSafety             ");
        query.append("      ,SFACODE_TO_DESC(x.air_safety,'AIR_SAFETY','SYS','','ko')    airSafetyDesc                ");
        query.append("      ,x.REMARK                                    REMARK                ");
        query.append("      ,x.ord_no                                    ordNo                 ");
        query.append("      ,x.old_eq_no                                 oldEqNo               ");
        query.append("      ,x.serial_no                                 serialNo              ");
        query.append("      ,x.as_vendor                                 asVendor              ");
        query.append("      ,x.as_name                                   asName                ");
        query.append("      ,x.as_phone                                  asPhone               ");
        query.append("      ,x.eq_grade                                  eqGradeId             ");
        query.append("     	,SFACODE_TO_DESC(x.eq_grade,'EQ_GRADE','SYS','','ko')        eqGradeDesc                ");
        query.append("     	,x.run_date                                 runDate                                     ");
        query.append("     	,x.emg_grade                                emgGrade                                    ");
        query.append("      ,SFACODE_TO_DESC(x.emg_grade,'EMG_GRADE','SYS','','ko')    emgGradeDesc               	");
        query.append("     	,x.imp_grade                                impGrade                                    ");
        query.append("      ,SFACODE_TO_DESC(x.imp_grade,'IMP_GRADE','SYS','','ko')    impGradeDesc               	");
        query.append("     	,x.limit_year                               limitYear                                   ");
        query.append("		,(SELECT b.key_name  																	");
        query.append("          FROM TACDSYSD A  																	");
        query.append("       		INNER JOIN TALANG b ON A.key_no = b.key_no AND A.key_type = b.key_type 			");
        query.append("            	INNER JOIN TAEQLOC c ON A.cdsysd_no = c.airport_code  							");
        query.append("         WHERE list_type = 'AIRPORT_CODE'  													");
        query.append("           AND c.eqloc_id = x.eqloc_id) 			airportDesc 								");
        query.append("      ,x.eq_family                                eqFamily                    ");
        query.append("      ,SFACODE_TO_DESC(x.eq_family,'EQ_FAMILY','SYS','','"+user.getLangId()+"')   eqFamilyDesc    ");
        query.append("FROM   TAEQUIPMENT x LEFT OUTER JOIN TAEQDEVICE y ON x.equip_id = y.equip_id AND x.comp_no = y.comp_no	");
        query.append("WHERE  1 = 1                                                                                                                       	");
        query.append("  AND  x.eqctg_type='PT'                                    			");
        query.append(this.getWhere(maEqMstrCommonDTO, user));
        query.getOrderByQuery("x.ord_no", maEqMstrCommonDTO.getOrderBy(), maEqMstrCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maEqMstrCommonDTO.getIsLoadMaxCount(), maEqMstrCommonDTO.getFirstRow()));
	}
	
	public String  findPtTotalCount(MaEqMstrCommonDTO maEqMstrCommonDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo = maEqMstrCommonDTO.getCompNo();
    	
    	query.append("SELECT					");
    	query.append("		count(1)			");
        query.append("FROM   TAEQUIPMENT x LEFT OUTER JOIN TAEQDEVICE y ON x.equip_id = y.equip_id AND x.comp_no = y.comp_no	");
        query.append("WHERE  1 = 1                                                                                                                       	");
        query.append("  AND  x.eqctg_type='PT'                                    			");

    	query.append(this.getWhere(maEqMstrCommonDTO, user));

    	List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
	
	public String  findMcTotalCount(MaEqMstrCommonDTO maEqMstrCommonDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo = maEqMstrCommonDTO.getCompNo();
    	
    	query.append("SELECT					");
    	query.append("		count(1)			");
        query.append("FROM   TAEQUIPMENT x  LEFT OUTER JOIN TAEQNAVIGATION y ON x.comp_no = y.comp_no AND x.equip_id = y.equip_id   ");
        query.append("            LEFT OUTER JOIN taeqloc loc1 ON x.comp_no = loc1.comp_no AND x.eqloc_id = loc1.eqloc_id           ");
        query.append("            LEFT OUTER JOIN taeqloc loc2 ON loc1.comp_no = loc2.comp_no AND loc1.p_eqloc_id = loc2.eqloc_id   ");
        query.append("            LEFT OUTER JOIN taeqloc loc3 ON loc2.comp_no = loc3.comp_no AND loc2.p_eqloc_id = loc3.eqloc_id   ");
        query.append("            LEFT OUTER JOIN taeqloc loc4 ON loc3.comp_no = loc4.comp_no AND loc3.p_eqloc_id = loc4.eqloc_id   ");
        query.append("            LEFT OUTER JOIN taeqloc loc5 ON loc4.comp_no = loc5.comp_no AND loc4.p_eqloc_id = loc5.eqloc_id   ");

        query.append("WHERE  1 = 1                                                              ");
        if (CommonUtil.isNullCheck(maEqMstrCommonDTO.getSelectedEqCtgTypeId())) {
        	query.append("AND    x.eqctg_type='AS' 													");
		} else {
			query.getAndQuery("x.eqctg_type", maEqMstrCommonDTO.getSelectedEqCtgTypeId());
		}
//        query.append("FROM   TAEQUIPMENT x ,  (SELECT a.eqloc_id      ");
//        query.append("                                          FROM taeqloc a    ");
//        query.append("                                         START WITH p_eqloc_id = '0'    ");
//        query.append("                                         CONNECT BY PRIOR eqloc_id = p_eqloc_id ");
//        query.append("                                         ORDER SIBLINGS BY eqloc_id)  y         ");
//        query.append("       AND y.eqloc_id = x.eqloc_id                              ");
        //무선국시설
        query.getAndQuery("y.is_radiost", maEqMstrCommonDTO.getFilterIsRadiost());
        //비행검사항목
        query.getAndQuery("y.is_fins", maEqMstrCommonDTO.getFilterIsFins());
        query.append(this.getWhere(maEqMstrCommonDTO, user));

    	List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
	
	public String  findUtTotalCount(MaEqMstrCommonDTO maEqMstrCommonDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo = maEqMstrCommonDTO.getCompNo();
    	
    	query.append("SELECT					");
    	query.append("		count(1)			");
        query.append("FROM   TAEQUIPMENT x                                              ");
        query.append("WHERE  1 = 1                                                      ");
        query.append("       AND   x.eqctg_type='UT'                                    ");

    	query.append(this.getWhere(maEqMstrCommonDTO, user));

    	List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
	
	public String  findBdTotalCount(MaEqMstrCommonDTO maEqMstrCommonDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo = maEqMstrCommonDTO.getCompNo();
    	
    	query.append("SELECT					");
    	query.append("		count(1)			");
        query.append("FROM   TAEQUIPMENT x LEFT OUTER JOIN TAEQBUILDING y                                                    ");
        query.append("       ON  x.comp_no=y.comp_no                                                                         ");
        query.append("       AND x.equip_id=y.equip_id                                                                       ");
        query.append("WHERE  1 = 1                                                                                           ");
        query.append("AND    x.eqctg_type='BD'                                           ");
        query.getLikeQuery("y.addr", maEqMstrCommonDTO.getEqBuildAddr());
        query.append(this.getWhere(maEqMstrCommonDTO, user));
    	
//        query.append("FROM   TAEQUIPMENT x, TAEQBUILDING y                                                                   ");
//        query.append("WHERE  1 = 1                                                                                           ");
//        query.append("       AND x.comp_no=y.comp_no                                                                         ");
//        query.append("       AND x.equip_id=y.equip_id                                                                       ");
//        query.append("       AND   x.eqctg_type='BD'                                    ");
//        query.getLikeQuery("y.addr", maEqMstrCommonDTO.getEqBuildAddr());
//
//    	query.append(this.getWhere(maEqMstrCommonDTO, user));

    	List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
	
	public String  findTlTotalCount(MaEqMstrCommonDTO maEqMstrCommonDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo = maEqMstrCommonDTO.getCompNo();
    	
    	query.append("SELECT					");
    	query.append("		count(1)			");
        query.append("FROM   TAEQUIPMENT x LEFT OUTER JOIN TAEQTOOL y                       ");
        query.append("       ON x.comp_no=y.comp_no                                         ");
        query.append("       AND x.equip_id=y.equip_id                                      ");
        query.append("WHERE  1 = 1                                                          ");
        query.append("AND    x.eqctg_type='TL'                                              ");
        
        query.append(this.getWhere(maEqMstrCommonDTO, user));

    	List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
	
	public String  findMdTotalCount(MaEqMstrCommonDTO maEqMstrCommonDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo = maEqMstrCommonDTO.getCompNo();
    	
    	query.append("SELECT					");
    	query.append("		count(1)			");
        query.append("FROM   TAEQUIPMENT x LEFT OUTER JOIN TAEQMOLD y                   ");
        query.append("    ON x.comp_no = y.comp_no                                      ");
        query.append("    AND x.equip_id = y.equip_id                                   ");
        query.append("WHERE  1 = 1                                                      ");
        query.append("    and x.EQCTG_TYPE = 'MD'                                       ");
        query.append(this.getWhere(maEqMstrCommonDTO,user));

    	List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }

    public List findEqItMstrList(MaEqMstrCommonDTO maEqMstrCommonDTO,User user)
    {
        /** 정보통신 */
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                            ");
        query.append("      ''                                          seqNo,          ");
        query.append("      ''                                          isDelCheck,     ");
        query.append("      x.equip_id                                  equipId,        ");
        query.append("      x.item_no                                   itemNo,         ");
        query.append("      DECODE(x.eqctg_type,'MD','('||x.old_eq_no||')'||x.description,x.description) equipDesc,     ");
        query.append("      (SELECT full_desc                                           ");
        query.append("         FROM TAEQLOC                                             ");
        query.append("        WHERE comp_no = x.comp_no                                 ");
        query.append("          AND eqloc_id = x.eqloc_id)              eqLocDesc,      ");
        query.append("      (SELECT full_desc                                           ");
        query.append("         FROM TAEQCTG                                             ");
        query.append("        WHERE comp_no = x.comp_no                                 ");
        query.append("          AND eqctg_id = x.eqctg_id)              eqCtgDesc,      ");
        query.append("      x.maker                                     maker,          ");
        query.append("      x.model_no                                  modelNo,        ");
        query.append("      SFACODE_TO_DESC(x.plf_type,'PLF_TYPE','SYS','','"+user.getLangId()+"')  plfTypeDesc,");
        query.append("      x.eqctg_type                                eqCtgType,      ");
        query.append("      SFACODE_TO_DESC(x.eqctg_type,'EQCTG_TYPE','SYS','','"+user.getLangId()+"')  eqCtgTypeDesc,");
        query.append("      SFACODE_TO_DESC(x.air_safety,'AIR_SAFETY','SYS','','"+user.getLangId()+"')  isLawEq,");
        query.append("      (SELECT description                                         ");
        query.append("         FROM TADEPT                                              ");
        query.append("        WHERE comp_no = x.comp_no                                 ");
        query.append("          AND dept_id = x.dept_id)                deptDesc,       ");
        query.append("      (SELECT emp_name                                            ");
        query.append("         FROM TAEMP                                               ");
        query.append("        WHERE comp_no = x.comp_no                                 ");
        query.append("          AND emp_id = x.main_mng_id)             mainMngName,    ");
        query.append("      (SELECT emp_name                                            ");
        query.append("         FROM TAEMP                                               ");
        query.append("        WHERE comp_no = x.comp_no                                 ");
        query.append("          AND emp_id = x.sub_mng_id)              subMngName,     ");
        query.append("      x.dept_id                                   deptId,         ");
        query.append("      x.excel_no                                  excelNo,        ");
        query.append("      SFACODE_TO_DESC(x.eq_status,'EQ_STATUS','SYS','','"+user.getLangId()+"')eqstatus,    ");
        query.append("      (select param1 from tacdsysd where list_type='EQCTG_TYPE' AND cdsysd_no = x.eqctg_type) param,");
        query.append("      SFACODE_TO_DESC(x.revision_status,'REVISION_STATUS','SYS','','"+user.getLangId()+"')    revisionStatus,    ");
        query.append("      x.is_last_version                                  isLastVersion        ");
        query.append("      ,x.eq_status                                eqStatusId                   ");
        query.append("      ,SFACODE_TO_DESC(x.eq_status,'EQ_STATUS','SYS','','ko') eqStatusDesc      ");
        query.append("      ,x.eqctg_type                                eqCtgTypeId              ");
        query.append("      ,x.capacity                                    capacity             ");
        query.append("      ,x.util_capa                                utilCapa              ");
        query.append("      ,x.old_eq_no                                oldEqNo              ");
        query.append("      ,x.serial_no                                serialNo             ");
        query.append("      ,x.as_vendor                                asVendor             ");
        query.append("      ,x.as_phone                                    asPhone               ");
        query.append("      ,x.eq_grade                                    eqGradeId             ");
        query.append("      ,SFACODE_TO_DESC(x.eq_grade,'EQ_GRADE','SYS','','ko')    eqGradeDesc         ");
        query.append("      ,x.emg_grade                                emgGrade                    ");
        query.append("      ,SFACODE_TO_DESC(x.emg_grade,'EMG_GRADE','SYS','','ko')    emgGradeDesc               ");
        query.append("      ,x.imp_grade                                impGrade                    ");
        query.append("      ,SFACODE_TO_DESC(x.imp_grade,'IMP_GRADE','SYS','','ko')    impGradeDesc       ");
        query.append("      ,x.eq_family                                eqFamily                    ");
        query.append("      ,SFACODE_TO_DESC(x.eq_family,'EQ_FAMILY','SYS','','"+user.getLangId()+"')   eqFamilyDesc    ");
        query.append("      ,x.setup_date                               setupDate       							");
        query.append("		,(SELECT b.key_name  																	");
        query.append("          FROM TACDSYSD A  																	");
        query.append("       		INNER JOIN TALANG b ON A.key_no = b.key_no AND A.key_type = b.key_type 			");
        query.append("            	INNER JOIN TAEQLOC c ON A.cdsysd_no = c.airport_code  							");
        query.append("         WHERE list_type = 'AIRPORT_CODE'  													");
        query.append("           AND c.eqloc_id = x.eqloc_id) 			airportDesc 								");
        query.append("FROM   TAEQUIPMENT x                                              ");
        query.append("WHERE  1 = 1                                                      ");
        query.append("       AND   x.eqctg_type='IT'                                    ");
        query.append(this.getWhere(maEqMstrCommonDTO, user));

        query.getOrderByQuery("x.ord_no", maEqMstrCommonDTO.getOrderBy(), maEqMstrCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maEqMstrCommonDTO.getIsLoadMaxCount(), maEqMstrCommonDTO.getFirstRow()));
    }
	
	public String  findItTotalCount(MaEqMstrCommonDTO maEqMstrCommonDTO, User user)
	{
	    QueryBuffer query = new QueryBuffer();
	    
        query.append("SELECT                            ");
        query.append("      count(1)                    ");
        query.append("FROM   TAEQUIPMENT x              ");
        query.append("WHERE  1 = 1                      ");
        query.append("       AND   x.eqctg_type='IT'    ");
	    query.append(this.getWhere(maEqMstrCommonDTO,user));
	    
	    List resultList=  getJdbcTemplate().queryForList(query.toString());
	    return QueryBuffer.listToString(resultList);
	}
}