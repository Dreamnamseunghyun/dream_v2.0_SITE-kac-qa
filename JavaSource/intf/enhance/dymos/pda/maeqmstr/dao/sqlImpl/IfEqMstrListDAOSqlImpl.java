package intf.enhance.dymos.pda.maeqmstr.dao.sqlImpl;

import intf.enhance.dymos.pda.maeqmstr.dao.IfEqMstrListDAO;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.CommonUtil;
import common.util.QuerySqlBuffer;

/**
 * 설비마스터 - 목록 dao
 * @author  kim21017
 * @version $Id: IfEqMstrListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="ifEqMstrListDAOTarget"
 * @spring.txbn id="ifEqMstrListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class IfEqMstrListDAOSqlImpl extends BaseJdbcDaoSupportSql implements IfEqMstrListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: IfEqMstrListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param map
     * @return List
     */
    public List findEqMstrList(Map map)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
        query.append("SELECT															");
        query.append("		x.comp_no									compNo,			");
        query.append("		x.item_no									itemNo,			");
        query.append("		x.description								itemName, 		");
        query.append("		x.eqctg_type								eqCtgType, 		");
        query.append("		y.eqstrloc_no								eqStrLocNo 		");
        query.append("FROM   TAEQUIPMENT x inner join TAEQMOLD y on x.comp_no = y.comp_no and x.equip_id=y.equip_id	");
        query.append("WHERE  1 = 1                  									");
        query.append("  AND x.eq_status <> 'X'                                          ");
        query.getStringEqualQuery("x.comp_no", String.valueOf(map.get("compNo")));
       
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    public List findEqMstrMoldList(Map map)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("SELECT															");
    	query.append("		x.comp_no									compNo,			");
    	query.append("		x.item_no									itemNo,			");
    	query.append("		x.description								itemName, 		");
    	query.append("		y.eqstrloc_no								eqStrLocNo,		");
    	query.append("      (select a.description                                       ");
    	query.append("       from tacdusrd a, tacdusrm b                                ");
    	query.append("       where a.comp_no = b.comp_no                                ");
    	query.append("           and a.cdusrm_id = b.cdusrm_id                          ");
    	query.append("           and b.dir_type = 'EQSTRLOC_NO'                         ");
    	query.append("           and a.comp_no = x.comp_no                              ");
    	query.append("           and a.cdusrd_no = y.eqstrloc_no) as eqStrLocName       ");
    	query.append("FROM   TAEQUIPMENT x inner join TAEQMOLD y on x.comp_no = y.comp_no and x.equip_id=y.equip_id		");
    	query.append("WHERE  1 = 1                  									");
    	query.append("  AND x.eq_status <> 'X'                                          ");
    	query.append("  AND x.eqctg_type = 'MD'                                         ");
    	query.getStringEqualQuery("x.comp_no", String.valueOf(map.get("compNo")));
    	
    	return getJdbcTemplate().queryForList(query.toString());
    }
    
    public int insertTxTaEqStrLoc(Map map, String eqTaEqStrLocId, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;

        query.append("insert into TXTAEQSTRLOC(                  ");
        query.append("     COMP_NO                               ");
        query.append("    ,TAEQSTRLOC_ID                         ");
        query.append("    ,ITEM_NO                               ");
        query.append("    ,UPD_TIME                              ");
        query.append("    ,OEQSTRLOC_NO                          ");
        query.append("    ,NEQSTRLOC_NO                          ");
        query.append("    ,UPD_BY                                ");
        query.append("    ,USER_NO                               ");
        query.append("    ,UPD_DATE                              ");
        query.append(") values(                                  ");
        query.append("    ?                                      ");
        query.append("    ,?                                     ");
        query.append("    ,?                                     ");
        query.append("    ,to_char(sysdate,'yyyymmdd hh24miss')  ");
        query.append("    ,?                                     ");
        query.append("    ,?                                     ");
        query.append("    ,?                                     ");
        query.append("    ,?                                     ");
        query.append("    ,?                                     ");
        query.append(")                                          ");


        objects = new Object[] {
                 CommonUtil.convertString(map.get("compNo"))
                ,eqTaEqStrLocId
                ,CommonUtil.convertString(map.get("itemNo"))
                ,CommonUtil.convertString(map.get("oEqStrLocNo"))
                ,CommonUtil.convertString(map.get("nEqStrLocNo"))
                ,CommonUtil.convertString(map.get("updBy"))
                ,CommonUtil.convertString(map.get("userNo"))
                ,CommonUtil.convertString(map.get("updDate"))
        };

        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    
    public int insertTaEqStrLocHist(Map map, String eqStrLocHistId, User loginUser)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	Object[] objects = null;
    	
    	query.append("insert into TAEQSTRLOCHIST(                ");
    	query.append("     COMP_NO                               ");
    	query.append("    ,EQSTRLOCHIST_ID                       ");
    	query.append("    ,EQUIP_ID                              ");
    	query.append("    ,UPD_DATE                              ");
    	query.append("    ,OEQSTRLOC_NO                          ");
    	query.append("    ,NEQSTRLOC_NO                          ");
    	query.append("    ,REMARK                                ");
    	query.append(") values(                                  ");
    	query.append("    ?                                      ");
    	query.append("    ,?                                     ");
    	query.append("    ,(select equip_id from taequipment where comp_no = ? and item_no = ?)              ");
    	query.append("    ,CONVERT(VARCHAR, GETDATE(), 112)           ");
    	query.append("    ,?                                     ");
    	query.append("    ,?                                     ");
    	query.append("    ,?                                     ");
    	query.append(")                                          ");
    	
    	
    	objects = new Object[] {
    			CommonUtil.convertString(map.get("compNo"))
    			,eqStrLocHistId
    			,CommonUtil.convertString(map.get("compNo"))
    			,CommonUtil.convertString(map.get("itemNo"))
    			,CommonUtil.convertString(map.get("oEqStrLocNo"))
    			,CommonUtil.convertString(map.get("nEqStrLocNo"))
    			,"PDA"
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    
    public int updateTaEqStrLoc(Map map, User loginUser)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	Object[] objects = null;
    	
    	query.append("update TAEQMOLD        ");
    	query.append("set eqstrloc_no = ?    ");
    	query.append("where comp_no = ?      ");
    	query.append("    and equip_id = (select equip_id from taequipment where comp_no = ? and item_no = ?)  ");

    	
    	
    	objects = new Object[] {
    			CommonUtil.convertString(map.get("nEqStrLocNo"))
    			,CommonUtil.convertString(map.get("compNo"))
    			,CommonUtil.convertString(map.get("compNo"))
    			,CommonUtil.convertString(map.get("itemNo"))
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    

}