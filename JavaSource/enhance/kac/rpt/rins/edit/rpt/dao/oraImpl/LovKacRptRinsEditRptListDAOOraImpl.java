package enhance.kac.rpt.rins.edit.rpt.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.rpt.rins.edit.rpt.dao.LovKacRptRinsEditRptListDAO;
import enhance.kac.rpt.rins.edit.rpt.dto.LovKacRptRinsEditRptListDTO;

/**
 * 점검결과추가 팝업
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="lovKacRptRinsEditRptListDAOTarget"
 * @spring.txbn id="lovKacRptRinsEditRptListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovKacRptRinsEditRptListDAOOraImpl extends BaseJdbcDaoSupportOra implements LovKacRptRinsEditRptListDAO
{
	@Override
	public List findRptRinsEditAcList(LovKacRptRinsEditRptListDTO lovKacRptRinsEditRptListDTO, User user, Map<String, String> conditionMap) 
	{
		QueryBuffer query = new QueryBuffer();
		query.append("SELECT 		");
		query.append("		A.pminslist_id  			AS pminslistId			");
		query.append("		,SFACODE_TO_DESC(A.pm_kind,'PM_KIND','SYS','','ko')  AS pmkindDesc		");
		query.append("		,(SELECT aa.description FROM taequipment aa 	");
		query.append("		  WHERE aa.equip_id = A.equip_id)	AS equipdesc 	");
		query.append("		,A.description 						AS description	");
		query.append("		,A.REMARK 							AS  remark		");
		query.append("		,A.CONTENT 							AS CONTENT		");
		query.append("		,(SELECT aa.emp_name FROM taemp aa 					");
		query.append("		   WHERE aa.comp_no = A.comp_no 					");
		query.append("		   AND aa.emp_id = A.emp_id)		AS updByDesc 	");
		query.append("		,A.upd_date 						AS updDate		");
		query.append("		,A.zpminslist_id 					AS zpminslistId	");
		query.append("FROM 	tzpminslist A										");
        query.append("WHERE 1=1                                                                 ");
        query.append(this.getWhere(lovKacRptRinsEditRptListDTO,user));
		
        conditionMap.clear();
        
        return getJdbcTemplate().queryForList(query.toString(lovKacRptRinsEditRptListDTO.getIsLoadMaxCount(), lovKacRptRinsEditRptListDTO.getFirstRow()));

	}
	
	private String getWhere(LovKacRptRinsEditRptListDTO lovKacRptRinsEditRptListDTO, User user)
    {
		QueryBuffer query = new QueryBuffer();
		
		query.getAndQuery("a.comp_no", user.getCompNo());
		
		query.getAndQuery("a.insupd_status", "C");
		query.append("AND NOT EXISTS (SELECT * FROM tzinsupdrpt x JOIN tzinsupdrptpm y ON(y.zinsupdrpt_id = x.zinsupdrpt_id)		");
		query.append("                WHERE x.appr_status IN('D','W')		");
		query.append("                AND y.zpmlinslist_id = A.zpminslist_id)		");

		//점검구분
		query.getAndQuery("a.pm_kind", lovKacRptRinsEditRptListDTO.getFilterPmTypeId());
	
        //점검일자
        query.getAndDateQuery("a.wkor_date", lovKacRptRinsEditRptListDTO.getFilterFromInspectDate(), lovKacRptRinsEditRptListDTO.getFilterToInspectDate());
        
        //점검번호
        query.getLikeQuery("a.pminslist_id",lovKacRptRinsEditRptListDTO.getFilterPminslistId());

        //점검명
        query.getLikeQuery("a.description",lovKacRptRinsEditRptListDTO.getFilterPmDesc());
        
        //시설명
        if(!"".equals(lovKacRptRinsEditRptListDTO.getFilterEquipDesc()) && !"".equals(lovKacRptRinsEditRptListDTO.getFilterEquipId()))
        {
            query.getAndQuery("a.equip_id", lovKacRptRinsEditRptListDTO.getFilterEquipId());
        }
        else if(!"".equals(lovKacRptRinsEditRptListDTO.getFilterEquipDesc()))
        {
            query.append("AND a.equip_id IN (SELECT aa.equip_id       ");
            query.append("                      FROM TAEQUIPMENT aa   ");
            query.append("                      WHERE 1=1            ");
            query.getLikeQuery("aa.description", lovKacRptRinsEditRptListDTO.getFilterEquipDesc());
            query.append("                   )                       ");
        }
        //담당자
        query.getCodeLikeQuery("a.emp_id", "(SELECT aa.emp_name FROM  TAEMP aa WHERE aa.emp_id = a.emp_id AND aa.comp_no='"+user.getCompNo()+"')", 
        		lovKacRptRinsEditRptListDTO.getFilterUpdById(), lovKacRptRinsEditRptListDTO.getFilterUpdByDesc());
    	
        return query.toString();
    }

	@Override
	public String findTotalCount(LovKacRptRinsEditRptListDTO lovKacRptRinsEditRptListDTO, User user, Map<String, String> conditionMap) {
		QueryBuffer query = new QueryBuffer();
		
		query.append("SELECT COUNT(*)  																		");
		query.append("FROM 	tzpminslist A										");
		query.append("LEFT OUTER JOIN tzinsupdrptpm b							");
		query.append("ON 	A.comp_no = b.comp_no								");
		query.append("AND 	A.zpminslist_id = b.zpmlinslist_id					");
		query.append("LEFT OUTER JOIN tzinsupdrpt c								");
		query.append("ON 	b.comp_no = c.comp_no								");
		query.append("AND 	b.zinsupdrpt_id = c.zinsupdrpt_id					");
		query.append("AND 	c.appr_status IN('W','D')							");
        query.append("WHERE 1=1                                                                 ");
        query.append(this.getWhere(lovKacRptRinsEditRptListDTO, user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
	}

	@Override
	public void mergeZpminsList(LovKacRptRinsEditRptListDTO lovKacRptRinsEditRptListDTO, User user) {
		
		QueryBuffer query = new QueryBuffer();
		query.append("MERGE INTO TZINSUPDRPTPM A                                                                        		");
		query.append("USING(    SELECT     ? compNo                                                                		");
		query.append("                    ,? ZINSUPDRPTID         		");
		query.append("                    ,? ZPMLINSLISTID                                                                                                                 		");
		query.append("            FROM DUAL) b                                                                    		");
		query.append("ON(    A.comp_no = b.compNo                                                                		");
		query.append("    AND A.ZINSUPDRPT_ID = b.ZINSUPDRPTID		");
		query.append("    AND A.ZPMLINSLIST_ID = b.ZPMLINSLISTID   )                                                                                                                                        		");
		query.append("WHEN NOT MATCHED THEN                  		");
		query.append("INSERT(				");
		query.append("		comp_no			,ZINSUPDRPTPM_ID				");
		query.append("		,ZINSUPDRPT_ID	,ZPMLINSLIST_ID		");
		query.append(")VALUES(			");
		query.append("		?	,?		");
		query.append("		,?	,?)		");
		
		Object[] objects = new Object[] {
			user.getCompNo()
			,lovKacRptRinsEditRptListDTO.getZinsUpdRptId()
			,lovKacRptRinsEditRptListDTO.getZpminsListId()
			,user.getCompNo()
			,lovKacRptRinsEditRptListDTO.getZinsUpdRptPmId()
			,lovKacRptRinsEditRptListDTO.getZinsUpdRptId()
			,lovKacRptRinsEditRptListDTO.getZpminsListId()
		};
    	getJdbcTemplate().update(query.toString(), objects);

	}

}
