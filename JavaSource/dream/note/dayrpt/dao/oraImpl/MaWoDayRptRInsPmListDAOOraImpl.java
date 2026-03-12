package dream.note.dayrpt.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.note.dayrpt.dao.MaWoDayRptRInsPmListDAO;
import dream.note.dayrpt.dto.MaWoDayRptCommonDTO;
import dream.note.dayrpt.dto.MaWoDayRptDetailDTO;
import dream.note.dayrpt.dto.MaWoDayRptRInsPmListDTO;
import dream.rcm.system.dto.RcmSysCommonDTO;
import dream.rcm.system.dto.RcmSysEqListDTO;
import dream.work.pmi.list.dto.WorkPmiCommonDTO;

/**
 * 성능점검PMLIST-woList - 작업 목록 dao
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maWoDayRptRInsPmListDAOTarget"
 * @spring.txbn id="maWoDayRptRInsPmListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaWoDayRptRInsPmListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaWoDayRptRInsPmListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     *
     * @param maWoDayRptCommonDTO
     * @return List
     */
    public List findList(MaWoDayRptCommonDTO maWoDayRptCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String lang = user.getLangId();

        query.append("SELECT * FROM (                                                                             			");
        query.append("SELECT                                                                                         		");
        query.append("       ''                                                                   		AS seqNo            ");
        query.append("       ,''                                                                   		AS isDelCheck       ");
        query.append("       ,z.description                                                                          		");
        query.append("       ,x.plan_date                                                       		AS wkorDate         ");
        query.append("       ,(SELECT description                                                                     		");
        query.append("         FROM TAEQUIPMENT                                                                     		");
        query.append("         WHERE comp_no = x.comp_no                                                             		");
        query.append("         AND equip_id = x.equip_id)                                         		AS equipDesc        ");
        query.append("       ,(SELECT d.full_desc                                                                          	");
        query.append("         FROM   TAEQUIPMENT c INNER JOIN TAEQLOC d ON c.eqloc_id = d.eqloc_id                  		");
        query.append("         WHERE  x.comp_no = c.comp_no                                                                	");
        query.append("         AND  x.equip_id = c.equip_id)                                         	AS eqLocDesc        ");
        query.append("       ,(SELECT d.eqasmb_desc																			");
        query.append("         FROM   TAPMPOINT d																			");
        query.append("         WHERE  d.pm_id = x.pm_id																		");
        query.append("         AND  ROWNUM = 1) 														AS pmCode   		");
        query.append("       ,(SELECT description                                                                     		");
        query.append("         FROM TADEPT                                                                             		");
        query.append("         WHERE comp_no = z.comp_no                                                             		");
        query.append("         AND dept_id = z.dept_id)                                           		AS deptDesc         ");
        query.append("       ,(SELECT SFACODE_TO_DESC(z.pm_type,z.wo_type||'_TYPE','SYS','','"+lang+"') FROM DUAL)    		AS pmTypeDesc       ");
        query.append("       ,(SELECT SFACODE_TO_DESC(z.work_kind,'WORK_KIND','SYS','','"+lang+"') FROM DUAL)      		AS workKindDesc     ");
        query.append("       ,(SELECT SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','"+lang+"') FROM DUAL)	AS pmSchedStatus    ");
        query.append("       ,(SELECT emp_name                                                                         		");
        query.append("         FROM TAEMP                                                                             		");
        query.append("         WHERE comp_no = x.comp_no                                                             		");
        query.append("         AND emp_id = x.check_by)                                            		AS empDesc          ");
        query.append("       ,x.pminssched_id                                                     		AS pminsId          ");
        query.append("       ,y.pm_type                                                         		AS pmTypeId         ");
        query.append("       ,(SELECT param1 FROM TACDSYSD WHERE list_Type= z.wo_type||'_TYPE' AND cdsysd_no=z.pm_type)	AS param	");
        query.append("       ,'workCalPmRInsPeriodDetail'    											AS param2        	");
        query.append("       ,y.wrkdayrptpm_id                                                  		AS wrkDayRptPmId    ");
        query.append("       ,z.cycle || ' ' || (SELECT SFACODE_TO_DESC(z.period_type,'PERIOD_TYPE','SYS','','"+lang+"') FROM DUAL)	AS cycle		    ");
        query.append("       ,x.work_number                                                  			AS workNumber	    ");
        //        query.append("       ,SFACODE_TO_DESC(z.period_type,'PERIOD_TYPE','SYS','','"+lang+"')			AS periodType	    ");
        //        query.append("       ,''                                                 						AS rsltStatus	    ");
        query.append("FROM   TAPMINSSCHED x INNER JOIN TAWRKDAYRPTPM y                                                 		");
        query.append("          ON  x.comp_no = y.comp_no		                                                            ");
        query.append("          AND x.pminssched_id = y.pmins_id                                                     		");
        query.append("          AND y.pm_type ='SCHED'                                                  					");
        query.append("       INNER JOIN TAPMLST z                                                                     		");
        query.append("          ON  x.comp_no = z.comp_no                                                           		");
        query.append("          AND x.pm_id = z.pm_id                                                                  		");
        query.append("WHERE  1=1                                                                    						");
        query.append(this.getWhere(maWoDayRptCommonDTO, user));
        query.append("UNION ALL                                                                                     		");
        query.append("SELECT                                                                         				");
        query.append("       ''                                                           		AS seqNo         	");
        query.append("       ,''                                                           		AS isDelCheck     	");
        query.append("       ,x.description                                                              			");
        query.append("       ,x.wkor_date                                               		AS wkorDate         ");
        query.append("       ,(SELECT description                                                     				");
        query.append("         FROM TAEQUIPMENT                                                     				");
        query.append("         WHERE comp_no = x.comp_no                                             				");
        query.append("         AND equip_id = x.equip_id)                             			AS equipDesc        ");
        query.append("       ,(SELECT d.full_desc                                                                   ");
        query.append("         FROM   TAEQUIPMENT c INNER JOIN TAEQLOC d ON c.eqloc_id = d.eqloc_id                 ");
        query.append("         WHERE  x.comp_no = c.comp_no                                                         ");
        query.append("         AND  x.equip_id = c.equip_id)                                    AS eqLocDesc   		");
        query.append("       ,(SELECT d.eqasmb_desc																	");
        query.append("         FROM   TAPMPOINT d																	");
        query.append("         WHERE  d.pm_id = x.pm_id																");
        query.append("         AND  ROWNUM = 1) 											 	AS pmCode   		");
        query.append("       ,(SELECT description                                                     				");
        query.append("         FROM TADEPT                                                             				");
        query.append("         WHERE comp_no = x.comp_no                                             				");
        query.append("         AND dept_id = x.dept_id)                               			AS deptDesc     	");
        query.append("       ,(SELECT SFACODE_TO_DESC(x.pm_type,x.wo_type||'_TYPE','SYS','','"+lang+"') FROM DUAL)	AS pmTypeDesc       ");
        query.append("       ,(SELECT SFACODE_TO_DESC(z.work_kind,'WORK_KIND','SYS','','"+lang+"') FROM DUAL)      AS workKindDesc     ");
        query.append("       ,(SELECT SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','"+lang+"') FROM DUAL) AS pmSchedStatus	");
        query.append("       ,(SELECT emp_name                                                         				");
        query.append("         FROM TAEMP                                                             				");
        query.append("         WHERE comp_no = x.comp_no                                                 			");
        query.append("         AND emp_id = x.emp_id)                                    		AS empDesc 			");
        query.append("       ,x.pminslist_id                                                 	AS pminsId 			");
        query.append("       ,x.pm_type                                                     	AS pmTypeId    		");
        query.append("       ,(SELECT param1 FROM TACDSYSD WHERE list_Type= x.wo_type||'_TYPE' AND cdsysd_no=x.pm_type)	AS param   ");
        query.append("		 ,NVL((SELECT param1 FROM TACDSYSD WHERE list_Type= 'WORK_KIND' AND cdsysd_no=z.work_kind) ,'workPmiRInsDetail')	AS param2	");
        query.append("       ,y.wrkdayrptpm_id                                                  AS wrkDayRptPmId	");
        query.append("       ,z.cycle || ' ' || (SELECT SFACODE_TO_DESC(z.period_type,'PERIOD_TYPE','SYS','','"+lang+"') FROM DAUL)	AS cycle		    ");
        query.append("       ,x.work_number                                                  			AS workNumber	    ");
        //        query.append("       ,SFACODE_TO_DESC(z.period_type,'PERIOD_TYPE','SYS','','"+lang+"')			AS periodType	    ");
        //        query.append("		 ,DECODE( 																				");
        //        query.append("				(SELECT COUNT(1)  																");
        //        query.append("				 FROM 	TAPMINSPOINT  															");
        //        query.append("				 WHERE 	1=1  																	");
        //        query.append("				 AND 	pminslist_id = x.pminslist_id											");
        //        query.append("				 AND 	NVL(pm_point_rslt_status, 'BD') <> 'GD') 								");
        //        query.append("				,0 ,'정상', '이상')												AS rsltStatus 		");
        query.append("FROM   TAPMINSLIST x INNER JOIN TAWRKDAYRPTPM y 												");
        query.append("     		ON 	x.comp_no = y.comp_no 															");
        query.append("          AND x.pminslist_id = y.pmins_id                                                     ");
        query.append("          AND x.pm_type = y.pm_type		                                                    ");
        query.append("       INNER JOIN TAPMLST z 																	");
        query.append("          ON  x.comp_no = z.comp_no   														");
        query.append("          AND x.pm_id = z.pm_id  																");
        query.append("WHERE  1=1                                                                         			");
        query.append(this.getWhere(maWoDayRptCommonDTO, user));
        query.append("UNION ALL                                                                         			");
        query.append("SELECT                                                                         				");
        query.append("       ''                                                           		AS seqNo         	");
        query.append("       ,''                                                           		AS isDelCheck     	");
        query.append("       ,x.description                                                              			");
        query.append("       ,x.wkor_date                                               		AS wkorDate         ");
        query.append("       ,(SELECT description                                                     				");
        query.append("         FROM TAEQUIPMENT                                                     				");
        query.append("         WHERE comp_no = x.comp_no                                             				");
        query.append("         AND equip_id = x.equip_id)                             			AS equipDesc        ");
        query.append("        ,(SELECT d.full_desc                                                                          ");
        query.append("          FROM   TAEQUIPMENT c INNER JOIN TAEQLOC d ON c.eqloc_id = d.eqloc_id                  		");
        query.append("          WHERE  x.comp_no = c.comp_no                                                                ");
        query.append("            AND  x.equip_id = c.equip_id)                                         AS eqLocDesc        ");
        query.append("        ,(SELECT d.eqasmb_desc																		");
        query.append("          FROM   TAPMPOINT d																			");
        query.append("          WHERE  d.pm_id = x.pm_id																	");
        query.append("            AND  ROWNUM = 1																			");
        query.append("          ) pmCode   																					");
        query.append("       ,(SELECT description                                                     				");
        query.append("         FROM TADEPT                                                             				");
        query.append("         WHERE comp_no = x.comp_no                                             				");
        query.append("         AND dept_id = x.dept_id)                               			AS deptDesc     	");
        query.append("       ,(SELECT SFACODE_TO_DESC(x.pm_type,x.wo_type||'_TYPE','SYS','','"+lang+"') FROM DUAL)	AS pmTypeDesc       ");
        query.append("       ,(SELECT SFACODE_TO_DESC(z.work_kind,'WORK_KIND','SYS','','"+lang+"') FROM DUAL)      AS workKindDesc     ");
        query.append("       ,(SELECT SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','"+lang+"') FROM DUAL) AS pmSchedStatus	");
        query.append("       ,(SELECT emp_name                                                         				");
        query.append("         FROM TAEMP                                                             				");
        query.append("         WHERE comp_no = x.comp_no                                                 			");
        query.append("         AND emp_id = x.emp_id)                                    		AS empDesc 			");
        query.append("       ,x.pmInsdlist_id                                                 	AS pminsId 			");
        query.append("       ,x.pm_type                                                     	AS pmTypeId    		");
        query.append("       ,(SELECT param1 FROM TACDSYSD WHERE list_Type= 'PMI_TYPE' AND cdsysd_no=x.pm_type)	AS param   ");
        query.append(" 		 ,(SELECT param1 FROM TACDSYSD WHERE list_Type= 'WORK_KIND' AND cdsysd_no=z.work_kind)    AS param2    ");
        query.append("       ,y.wrkdayrptpm_id                                                  AS wrkDayRptPmId	");
        query.append("       ,z.cycle || ' ' || (SELECT SFACODE_TO_DESC(z.period_type,'PERIOD_TYPE','SYS','','"+lang+"') FROM DUAL)	AS cycle		    ");
        query.append("       ,x.work_number                                                  			AS workNumber	    ");
        //        query.append("       ,SFACODE_TO_DESC(z.period_type,'PERIOD_TYPE','SYS','','"+lang+"')			AS periodType	    ");
        //        query.append("		 ,DECODE( 																				");
        //        query.append("				(SELECT COUNT(1)  																");
        //        query.append("				 FROM 	TAPMINSDPOINT  															");
        //        query.append("				 WHERE 	1=1  																	");
        //        query.append("				 AND 	pminsdlist_id = x.pminsdlist_id											");
        //        query.append("				 AND 	NVL(pm_point_rslt_status, 'BD') <> 'GD') 								");
        //        query.append("				,0 ,'정상', '이상')												AS rsltStatus 		");
        query.append("FROM   TAPMINSDLIST x INNER JOIN TAWRKDAYRPTPM y 												");
        query.append("     		ON 	x.comp_no = y.comp_no 															");
        query.append("          AND x.pminsdlist_id = y.pmins_id                                                    ");
        query.append("          AND x.pm_type = y.pm_type		                                                    ");
        query.append("       INNER JOIN TAPMLST z 																	");
        query.append("          ON  x.comp_no = z.comp_no   														");
        query.append("          AND x.pm_id = z.pm_id  																");
        query.append("WHERE  1=1                                                                         			");
        query.append(this.getWhere(maWoDayRptCommonDTO, user));
        query.append("UNION ALL                                                                         			");
        query.append("SELECT                                                                         				");
        query.append("       ''                                                           		AS seqNo         	");
        query.append("       ,''                                                           		AS isDelCheck     	");
        query.append("       ,x.description                                                              			");
        query.append("       ,x.wkor_date                                               		AS wkorDate         ");
        query.append("       ,(SELECT description                                                     				");
        query.append("         FROM TAEQUIPMENT                                                     				");
        query.append("         WHERE comp_no = x.comp_no                                             				");
        query.append("         AND equip_id = x.equip_id)                             			AS equipDesc        ");
        query.append("        ,(SELECT d.full_desc                                                                          ");
        query.append("          FROM   TAEQUIPMENT c INNER JOIN TAEQLOC d ON c.eqloc_id = d.eqloc_id                  		");
        query.append("          WHERE  x.comp_no = c.comp_no                                                                ");
        query.append("            AND  x.equip_id = c.equip_id)                                         AS eqLocDesc        ");
        query.append("        ,(SELECT d.eqasmb_desc																		");
        query.append("          FROM   TAPMPOINT d																			");
        query.append("          WHERE  d.pm_id = x.pm_id																	");
        query.append("            AND  ROWNUM = 1																			");
        query.append("          ) pmCode   																					");
        query.append("       ,(SELECT description                                                     				");
        query.append("         FROM TADEPT                                                             				");
        query.append("         WHERE comp_no = x.comp_no                                             				");
        query.append("         AND dept_id = x.dept_id)                               			AS deptDesc     	");
        query.append("       ,(SELECT SFACODE_TO_DESC(x.pm_type,x.wo_type||'_TYPE','SYS','','"+lang+"') FROM DUAL)	AS pmTypeDesc       ");
        query.append("       ,(SELECT SFACODE_TO_DESC(z.work_kind,'WORK_KIND','SYS','','"+lang+"') FROM DUAL)      AS workKindDesc     ");
        query.append("       ,(SELECT SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','"+lang+"') FROM DUAL) AS pmSchedStatus	");
        query.append("       ,(SELECT emp_name                                                         				");
        query.append("         FROM TAEMP                                                             				");
        query.append("         WHERE comp_no = x.comp_no                                                 			");
        query.append("         AND emp_id = x.emp_id)                                    		AS empDesc 			");
        query.append("       ,x.pmptrlrsltlist_id                                              	AS pminsId 			");
        query.append("       ,x.pm_type                                                     	AS pmTypeId    		");
        query.append("       ,(SELECT param1 FROM TACDSYSD WHERE list_Type= x.wo_type||'_TYPE' AND cdsysd_no=x.pm_type)	AS param   ");
        query.append(" 		 ,(SELECT param1 FROM TACDSYSD WHERE list_Type= 'WORK_KIND' AND cdsysd_no=z.work_kind)    AS param2    ");
        query.append("       ,y.wrkdayrptpm_id                                                  AS wrkDayRptPmId	");
        query.append("       ,z.cycle || ' ' || (SELECT SFACODE_TO_DESC(z.period_type,'PERIOD_TYPE','SYS','','"+lang+"') FROM DUAL)	AS cycle		    ");
        query.append("       ,x.work_number                                                  			AS workNumber	    ");
        //        query.append("       ,SFACODE_TO_DESC(z.period_type,'PERIOD_TYPE','SYS','','"+lang+"')			AS periodType	    ");
        //        query.append("		 ,DECODE( 																				");
        //        query.append("				(SELECT COUNT(1)  																");
        //        query.append("				 FROM 	TAPMPTRLRSLTPOINT														");
        //        query.append("				 WHERE 	1=1  																	");
        //        query.append("				 AND 	pmptrlrsltlist_id = x.pmptrlrsltlist_id									");
        //        query.append("				 AND 	NVL(pm_point_rslt_status, 'BD') <> 'GD') 								");
        //        query.append("				,0 ,'정상', '이상')												AS rsltStatus 		");
        query.append("FROM   TAPMPTRLRSLTLIST x INNER JOIN TAWRKDAYRPTPM y 											");
        query.append("     		ON 	x.comp_no = y.comp_no 															");
        query.append("          AND x.pmptrlrsltlist_id = y.pmins_id                                                ");
        query.append("          AND x.pm_type = y.pm_type		                                                    ");
        query.append("       INNER JOIN TAPMLST z 																	");
        query.append("          ON  x.comp_no = z.comp_no   														");
        query.append("          AND x.pm_id = z.pm_id  																");
        query.append("WHERE  1=1                                                                         			");
        query.append(this.getWhere(maWoDayRptCommonDTO, user));
        query.append(") ORDER BY wkorDate, lpad(z.cycle, 4, 0), description		                             ");


        return getJdbcTemplate().queryForList(query.toString());
    }

    private String getWhere(MaWoDayRptCommonDTO maWoDayRptCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        // 회사코드
        query.getAndQuery("x.comp_no", user.getCompNo());
        // 성능점검PMLIST ID
        query.getAndQuery("y.wrkdayrpt_id", maWoDayRptCommonDTO.getWrkDayRptId());

        return query.toString();
    }

    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaWoDayRptRInsPmListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     *
     * @param maWoDayRptCommonDTO
     * @param maWoDayRptRInsPmListDTO
     * @return
     */
    public int inputList(MaWoDayRptCommonDTO maWoDayRptCommonDTO, MaWoDayRptRInsPmListDTO maWoDayRptRInsPmListDTO, String key)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("MERGE INTO TAWRKDAYRPTPM A                                                        ");
        query.append("USING( SELECT ? compNo,                                                           ");
        query.append("              ? wrkDayRptId,                                                      ");
        query.append("              ? pminsId,                                                          ");
        query.append("              ? pmType                                                            ");
        query.append("       FROM 	DUAL) b                                                             ");
        query.append("ON( A.comp_no 		 = b.compNo                                                 ");
        query.append("    AND A.wrkdayrpt_id = b.wrkDayRptId    										");
        query.append("    AND A.pmins_id 	 = b.pminsId 												");
        query.append("    AND A.pm_type 	 = b.pmType ) 												");
        query.append("WHEN NOT MATCHED THEN                                                             ");
        query.append("    INSERT (comp_no,	wrkdayrptpm_id,	wrkdayrpt_id,	pmins_id,	pm_type)        ");
        query.append("    VALUES (b.compNo, SQAWRKDAYRPTPM_ID.NEXTVAL,  b.wrkDayRptId,  b.pminsId,  b.pmType    )	");


        Object[] objects = new Object[] {
            maWoDayRptCommonDTO.getCompNo()
            ,maWoDayRptCommonDTO.getWrkDayRptId()
            ,key
            ,maWoDayRptRInsPmListDTO.getPmType()
        };

        return getJdbcTemplate().update(query.toString(), objects);
    }

    /**
     * delete
     * @author jung7126
     * @version $Id: MaWoDayRptRInsPmListDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     *
     * @param id
     * @param compNo
     * @return
     */
    public int deleteList(String id, String compNo)
    {
        QueryBuffer query = new QueryBuffer();

        int rtnValue  = 0;
        query.append("DELETE FROM TAWRKDAYRPTPM					");
        query.append("WHERE  wrkdayrptpm_id	= '"+id+"'			");
        query.append("  AND  comp_no	 	= '"+compNo+"'		");

        rtnValue = this.getJdbcTemplate().update(query.toString());

        return rtnValue;
    }
}