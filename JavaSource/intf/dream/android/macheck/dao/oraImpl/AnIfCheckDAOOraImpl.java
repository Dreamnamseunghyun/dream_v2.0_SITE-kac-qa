package intf.dream.android.macheck.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import intf.dream.android.macheck.dao.AnIfCheckDAO;
/**
 *  dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="anIfCheckDAOTarget"
 * @spring.txbn id="anIfCheckDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AnIfCheckDAOOraImpl extends BaseJdbcDaoSupportOra implements AnIfCheckDAO
{
    public List deviceCheck(Map map)
    { 
    	QueryBuffer query = new QueryBuffer(); 

    	query.append("SELECT            				");
        query.append("      service_type serviceType	");
        query.append("FROM   TAACCESSMNL				");
        query.append("WHERE  is_use= 'Y'				");
        query.append("AND service_type = '"+String.valueOf(map.get("serviceType"))+"' ");
        query.append("AND terminal_no = '"+String.valueOf(map.get("terminalNo"))+"' ");
        query.append("AND comp_no = '"+String.valueOf(map.get("compNo"))+"' ");
    	
    	return getJdbcTemplate().queryForList(query.toString());
    } 
    public List skinCheck(Map map)
    { 
    	QueryBuffer query = new QueryBuffer(); 
    	
    	query.append("SELECT            				");
    	query.append("      ct_path ctPath				");
    	query.append("FROM   TACOMP						");
    	query.append("WHERE  is_use= 'Y'				");
    	query.append("AND init_ct_path_yn = 'Y' 		");
    	query.append("AND comp_no = '"+String.valueOf(map.get("compNo"))+"' ");
    	
    	return getJdbcTemplate().queryForList(query.toString());
    } 
    public List versionCheck(Map map)
    { 
    	QueryBuffer query = new QueryBuffer(); 

    	String compNo = String.valueOf(map.get("compNo"));
    	
    	query.append("SELECT            								");
    	query.append("(SELECT            								");
    	query.append("      value$ 										");
    	query.append("		FROM   TACONFIG								");
    	query.append("		WHERE name ='ANDROID_VERSION_CODE'			");
    	query.append("		AND comp_no = '"+compNo+"' ) VERSIONCODE	");
    	query.append(",(SELECT            								");
    	query.append("      value$ 										");
    	query.append("		FROM   TACONFIG								");
    	query.append("		WHERE name ='ANDROID_APK_URL'				");
    	query.append("		AND comp_no = '"+compNo+"' ) APKURL			");
    	query.append("FROM DUAL			");
    	
    	return getJdbcTemplate().queryForList(query.toString());
    } 

}