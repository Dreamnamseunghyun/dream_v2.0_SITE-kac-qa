package enhance.kac.bd.mng.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import enhance.kac.bd.mng.dao.KacBdListDAO;
import enhance.kac.bd.mng.dto.KacBdCommonDTO;

/**
 * 장애보고 - 목록 dao
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="kacBdListDAOTarget"
 * @spring.txbn id="kacBdListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacBdListDAOOraImpl extends BaseJdbcDaoSupportOra implements KacBdListDAO
{
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacBdListDTO
     * @return List
     */
    public List findBdList(KacBdCommonDTO kacBdCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        //운용개시일 넣어야함 컬럼하나 파야한다.
        
        query.append("SELECT                                                        ");
        query.append("         ''                                 isDelCheck        ");
        query.append("       , ''                                seqNo              ");
        query.append("       ,x.bdlst_id                         bdlstId            ");
        query.append("       ,x.bdlst_no                         bdlstNo            ");
        query.append("        ,x.bd_start_date                   bdDate             ");
        query.append("        ,x.bd_start_time                   bdStime            ");
        query.append("        ,x.cause                           bdCause            ");
        query.append("        ,x.bd_end_date                     bdRecDate          ");
        query.append("        ,x.bd_end_time                     bdEtime            ");
        query.append("        ,x.eqstop_sdate                    bdEqStopDate       ");
        query.append("        ,x.eqstop_stime                    bmStime            ");
        query.append("        ,x.eqstop_edate                    bdEqEdate          ");
        query.append("        ,x.eqstop_etime                    bmEtime                ");
        query.append("        ,(TO_DATE(x.eqstop_edate||x.eqstop_etime,'yyyy-mm-dd hh24:mi' )      ");
        query.append("        -TO_DATE(x.eqstop_sdate||x.eqstop_stime,'yyyy-mm-dd hh24:mi'))* 24*60   eqStopTime     ");
        query.append(" FROM TABDLST x                                                ");
        query.append(" WHERE 1=1                                                     ");
        query.getAndQuery("x.comp_no", compNo);
        query.append(this.getWhere(kacBdCommonDTO, user)); 
      
        query.getOrderByQuery("x.bdlst_no", kacBdCommonDTO.getOrderBy(), kacBdCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(kacBdCommonDTO.getIsLoadMaxCount(),kacBdCommonDTO.getFirstRow()));
    }
    
    /**
     * delete
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteBd(String bdlsdId,String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query = new QueryBuffer();
    	
    	query.append("DELETE FROM TABDLST		  	              ");
    	query.append("WHERE  comp_no       =  '"+compNo+"'		  ");
    	query.append("  AND  bdlst_id       = '"+bdlsdId+"'        ");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    
    /**
     * Filter 조건
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacBdCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(KacBdCommonDTO kacBdCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        if (!CommonUtil.isNullCheck(kacBdCommonDTO.getBdlstId())) {
        	query.getAndQuery("x.bdlst_id", kacBdCommonDTO.getBdlstId());
        	return query.toString();
		}
        
        //장애번호
        query.getAndQuery("x.bdlst_no", kacBdCommonDTO.getBdlstNo());
        //부서
        query.getCodeLikeQuery("x.dept_id", "(SELECT z.description FROM TADEPT z WHERE x.dept_id=z.dept_id)", kacBdCommonDTO.getFilterDeptId(), kacBdCommonDTO.getFilterDeptName());
        //장애일자
        query.getAndDateQuery("x.bd_start_date", kacBdCommonDTO.getFilterBdSDate(), kacBdCommonDTO.getFilterBdEDate());
        //장애내용&원인
        query.getLikeQuery("x.cause", kacBdCommonDTO.getFilterCause());
        //장애복구일자
        query.getAndDateQuery("x.bd_end_date", kacBdCommonDTO.getFilterBdEndSDate(), kacBdCommonDTO.getFilterBdEndEDate());
        //운용중지기간
        query.getAndDateQuery("x.eqstop_sdate", kacBdCommonDTO.getFilterEqStopSDate(), kacBdCommonDTO.getFilterEqStopEDate());
        
        query.getSysCdQuery("x.bdlst_type", kacBdCommonDTO.getFilterBdlstType(), kacBdCommonDTO.getFilterBdlstTypeDesc(), "BDLST_TYPE", user.getCompNo(),user.getLangId());
        
        query.getSysCdQuery("x.bdlst_status", kacBdCommonDTO.getBdStatus(), kacBdCommonDTO.getBdStatusDesc(), "BD_STATUS", user.getCompNo(),user.getLangId());
        
        
        //설비명
        if (!CommonUtil.isNullCheck(kacBdCommonDTO.getFilterEquipId()) || !CommonUtil.isNullCheck(kacBdCommonDTO.getFilterEquipDesc()))
        {
        	query.append("  AND x.bdlst_id in (SELECT distinct be.bdlst_id		");
        	query.append("                    from TABDEQUIP  be				");
        	query.append("                    where 1=1							");
        	query.getAndQuery("be.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("be.equip_id","(SELECT aa.description FROM TAEQUIPMENT aa WHERE be.equip_id=aa.equip_id)",kacBdCommonDTO.getFilterEquipId() ,kacBdCommonDTO.getFilterEquipDesc());
        	query.append("                                            )		");
		}
        
        //설비위치
        if (!CommonUtil.isNullCheck(kacBdCommonDTO.getFilterEqLocId()) || !CommonUtil.isNullCheck(kacBdCommonDTO.getFilterEqLocDesc()))
        {
        	query.append("  AND x.bdlst_id IN ( SELECT distinct be.bdlst_id				");
        	query.append("                                      from TABDEQUIP  be		");
        	query.append("                                      where 1=1				");
        	query.getEqLocLevelQuery("be.eqloc_id", kacBdCommonDTO.getFilterEqLocId(), kacBdCommonDTO.getFilterEqLocDesc(), user.getCompNo());
        	query.append("                     )										");
        }
        
        //모델
        if (!CommonUtil.isNullCheck(kacBdCommonDTO.getFilterModel()))
        {
        	query.append("  AND x.bdlst_id IN ( SELECT distinct be.bdlst_id				");
        	query.append("                                      from TABDEQUIP  be		");
        	query.append("                                      where 1=1				");
        	query.getAndQuery("be.comp_no", user.getCompNo());
        	query.getLikeQuery("(SELECT aa.model_no FROM TAEQUIPMENT aa WHERE aa.equip_id=be.equip_id)", kacBdCommonDTO.getFilterModel());
        	query.append("                     )										");
        }
        
        //제작사
        if (!CommonUtil.isNullCheck(kacBdCommonDTO.getFilterMaker()))
        {
        	query.append("  AND x.bdlst_id IN ( SELECT distinct be.bdlst_id				");
        	query.append("                                      from TABDEQUIP  be		");
        	query.append("                                      where 1=1				");
        	query.getAndQuery("be.comp_no", user.getCompNo());
        	query.getLikeQuery("(SELECT aa.model_no FROM TAEQUIPMENT aa WHERE aa.equip_id=be.equip_id)", kacBdCommonDTO.getFilterMaker());
        	query.append("                     )										");
        }
        //설치일자
        if (!CommonUtil.isNullCheck(kacBdCommonDTO.getFilterSetSDate()) || !CommonUtil.isNullCheck(kacBdCommonDTO.getFilterSetEDate()))
        {
        	query.append("  AND x.bdlst_id IN ( SELECT distinct be.bdlst_id				");
        	query.append("                                      from TABDEQUIP  be		");
        	query.append("                                      where 1=1				");
        	query.getAndQuery("be.comp_no", user.getCompNo());
        	query.getAndDateQuery("(SELECT aa.setup_date FROM TAEQUIPMENT aa WHERE aa.equip_id=be.equip_id)", kacBdCommonDTO.getFilterSetSDate(), kacBdCommonDTO.getFilterSetEDate());
        	query.append("                     )										");
        }
        
        //운용개시일자
        if (!CommonUtil.isNullCheck(kacBdCommonDTO.getFilterEqSDate()) || !CommonUtil.isNullCheck(kacBdCommonDTO.getFilterEqEDate()))
        {
        	query.append("  AND x.bdlst_id IN ( SELECT distinct be.bdlst_id				");
        	query.append("                                      from TABDEQUIP  be		");
        	query.append("                                      where 1=1				");
        	query.getAndQuery("be.comp_no", user.getCompNo());
        	query.getAndDateQuery("(SELECT aa.setup_date FROM TAEQUIPMENT aa WHERE aa.equip_id=be.equip_id)", kacBdCommonDTO.getFilterEqSDate(), kacBdCommonDTO.getFilterEqEDate());
        	query.append("                     )										");
        }
        
        return query.toString();
    }

    
    public String  findTotalCount(KacBdCommonDTO kacBdCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = kacBdCommonDTO.getCompNo();
        
        query.append("SELECT                    ");
        query.append("      count(1)                                ");
        query.append("FROM   TABDLST x                                 ");
        query.append("WHERE  1 = 1                                      ");
        query.getAndQuery("x.comp_no", compNo);
        query.append(this.getWhere(kacBdCommonDTO, user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
   

    
}