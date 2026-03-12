package dream.note.dayrpt.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.note.dayrpt.dao.MaWoDayRptWoListDAO;
import dream.note.dayrpt.dto.MaWoDayRptCommonDTO;

/**
 * 업무일지-woList - 작업 목록 dao
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maWoDayRptWoListDAOTarget"
 * @spring.txbn id="maWoDayRptWoListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaWoDayRptWoListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaWoDayRptWoListDAO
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

        query.append("SELECT																		");
        query.append("		''															seqNo,		");
        query.append("		x.wkor_id													wkOrId,		");
        query.append("		x.wo_no 													woNo,		");
        query.append("		x.description 												wkOrDesc,	");
        query.getDate("x.wkor_date", "startDate,");
        query.append("		(SELECT LISTAGG(b.description, ', ') WITHIN GROUP (ORDER BY b.description)								");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b										");
        query.append("			WHERE a.comp_no = b.comp_no											");
        query.append("				AND a.equip_id = b.equip_id										");
        query.append("				AND a.wkor_id = x.wkor_id										");
        query.append("				AND a.comp_no = x.comp_no										");
        query.append("			GROUP By a.comp_no, a.wkor_id	) 					AS equipDesc,	");
        query.append("		(SELECT description														");
        query.append("		   FROM TADEPT															");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("			AND dept_id = x.dept_id) 								deptDesc,	");
        query.append("		SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','','"+user.getLangId()+"') 				woTypeDesc,	");
        query.append("		SFACODE_TO_DESC(x.pm_type,x.wo_type||'_TYPE','SYS','','"+user.getLangId()+"') 		pmTypeDesc,	");
        query.append("		SFACODE_TO_DESC(x.wo_status,'WO_STATUS','SYS','','"+user.getLangId()+"')			woStatusDesc,	");
        query.append("		x.work_time 												workTime,	");
        query.append("		(SELECT emp_name														");
        query.append("		   FROM TAEMP															");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("			AND emp_id = x.emp_id) 									empDesc,	");
        query.append("		(SELECT TO_CHAR(WM_CONCAT(c.emp_name))									");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b, TAEMP c							");
        query.append("			WHERE a.comp_no = b.comp_no											");
        query.append("				AND b.comp_no = c.comp_no										");
        query.append("				AND a.equip_id = b.equip_id										");
        query.append("				AND b.sub_mng_id = c.emp_id										");
        query.append("				AND a.wkor_id = x.wkor_id										");
        query.append("				AND a.comp_no = x.comp_no										");
        query.append("			GROUP By a.comp_no, a.wkor_id	) 						AS subMng,	");
        query.append("		(SELECT TO_CHAR(WM_CONCAT(c.description))								");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b, TAEQCTG c							");
        query.append("			WHERE a.comp_no = b.comp_no											");
        query.append("				AND b.comp_no = c.comp_no										");
        query.append("				AND a.equip_id = b.equip_id										");
        query.append("				AND b.eqctg_id = c.eqctg_id										");
        query.append("				AND a.wkor_id = x.wkor_id										");
        query.append("				AND a.comp_no = x.comp_no										");
        query.append("			GROUP By a.comp_no, a.wkor_id	) 					AS eqCtgDesc,	");
        query.append("		x.perform 													perform,	");
        query.append("		(select param1 FROM tACDSYSD where list_type=x.wo_type||'_TYPE' AND cdsysd_no=x.pm_type) param, ");
        query.append("		y.wrkdayrptwo_id 										AS wrkDayRptWoId");
        query.append("FROM TAWORKORDER x INNER JOIN TAWRKDAYRPTWO y									");
        query.append("     		ON 	x.comp_no = y.comp_no											");
        query.append("          AND x.wkor_id = y.wkor_id                                           ");
        query.append("WHERE  1=1                                									");
        query.append(this.getWhere(maWoDayRptCommonDTO, user));
        
        Object[] object = new Object[]{
        };
        
        return getJdbcTemplate().queryForList(query.toString(),object);
    }
    
    private String getWhere(MaWoDayRptCommonDTO maWoDayRptCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        // 회사코드
        query.getAndQuery("x.comp_no", user.getCompNo());
    	// 업무일지 ID
        query.getAndQuery("y.wrkdayrpt_id", maWoDayRptCommonDTO.getWrkDayRptId());
        
        return query.toString();
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaWoDayRptWoListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoDayRptCommonDTO
     * @return
     */
    public int inputList(MaWoDayRptCommonDTO maWoDayRptCommonDTO, String key)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("MERGE INTO TAWRKDAYRPTWO A                                                        ");
    	query.append("USING( SELECT ? compNo,                                                           ");
    	query.append("              ? wrkDayRptId,                                                      ");
    	query.append("              ? wkorId                                                          	");
    	query.append("       FROM 	DUAL) b                                                             ");
    	query.append("ON( A.comp_no 		 = b.compNo                                                 ");
    	query.append("    AND A.wrkdayrpt_id = b.wrkDayRptId    										");
    	query.append("    AND A.wkor_id 	 = b.wkorId ) 												");
    	query.append("WHEN NOT MATCHED THEN                                                             ");
    	query.append("    INSERT (comp_no,	wrkdayrptwo_id,				wrkdayrpt_id,	wkor_id	)       ");
    	query.append("    VALUES (b.compNo, SQAWRKDAYRPTWO_ID.NEXTVAL,  b.wrkDayRptId,  b.wkorId   )	");

    	
    	Object[] objects = new Object[] {
    			maWoDayRptCommonDTO.getCompNo()
    			,maWoDayRptCommonDTO.getWrkDayRptId()
    			,key
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * delete
     * @author jung7126
     * @version $Id: MaWoDayRptWoListDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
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
    	query.append("DELETE FROM TAWRKDAYRPTWO					");
    	query.append("WHERE  wrkdayrptwo_id	= '"+id+"'			");
    	query.append("  AND  comp_no	 	= '"+compNo+"'		");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
}