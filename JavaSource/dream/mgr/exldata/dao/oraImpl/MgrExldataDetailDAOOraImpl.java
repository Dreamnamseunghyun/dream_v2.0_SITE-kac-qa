package dream.mgr.exldata.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.exception.SqlIgnoreException;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.DateUtil;
import common.util.QueryBuffer;
import dream.mgr.exldata.dao.MgrExldataDetailDAO;
import dream.mgr.exldata.dto.MgrExldataCommonDTO;
import dream.mgr.exldata.dto.MgrExldataDetailDTO;

/**
 * Excel Data Upload - Detail DAO implements
 * @author ghlee
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="mgrExldataDetailDAOTarget"
 * @spring.txbn id="mgrExldataDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MgrExldataDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MgrExldataDetailDAO
{
	
    public List findExldataDetail(MgrExldataCommonDTO mgrExldataCommonDTO, User user) 
    {
        QueryBuffer query = new QueryBuffer();
        
        List excelColList = mgrExldataCommonDTO.getExcelColList();
        
        if(!"".equals(mgrExldataCommonDTO.getFilterTableName())) {
            query.append("SELECT        ");
            for(int i=0; i<excelColList.size(); i++) {
                Map excelColMap = (Map) excelColList.get(i);
                String comma = (i==0)?"    ":"    ,";
                query.append(comma+excelColMap.get("TABLECOLNAME"));
            }
            query.append("FROM "+mgrExldataCommonDTO.getFilterTableName());
            query.append("WHERE skey_id = ?                                  ");
        }
        
        Object[] objects = new Object[] {
        		mgrExldataCommonDTO.getSkeyId()
    	};
        
        return getJdbcTemplate().queryForList(query.toString(), objects);
        
    }
    

    public int insertExldataDetail(MgrExldataDetailDTO mgrExldataDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	return rtnValue;
    }
    
    
    
    public int updateExldataDetail(MgrExldataDetailDTO mgrExldataDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	int rtnValue  = 0;
    	int ind = 0;
    	
    	Map paramMap = mgrExldataDetailDTO.getParamMap();

    	query.append("UPDATE "+mgrExldataDetailDTO.getTableName()+" SET");
    	for(Object key:paramMap.keySet()) {
    	    String comma = (ind==0)?"    ":"    ,";
    	    query.append(comma+(String) key+" = '"+paramMap.get(key)+"' ");
    	    ind++;
    	}
    	query.append("WHERE  skey_id		= ?				");
    	
    	Object[] objects = new Object[] {
    	        mgrExldataDetailDTO.getSkeyId()
    	};
    	
    	rtnValue =  getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }


    @Override
    public int updateUpdDate(String excelTabId, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        
        int rtnValue  = 0;
        
        query.append("UPDATE TAEXCELTABLIST SET");
        query.append("  upd_date     = ?,   ");
        query.append("  upd_by        = ?   ");
        query.append("WHERE  comp_no        = ?             ");
        query.append("AND  exceltab_id        = ?             ");
        
        Object[] objects = new Object[] {
                DateUtil.getDateTime("yyyy-MM-dd HH:mm:ss")
                ,user.getEmpId()
                ,user.getCompNo()
                ,excelTabId
                
        };
        
        rtnValue =  getJdbcTemplate().update(query.toString(), objects);
        
        return rtnValue;
    }
    
    public void uploadExldataDetail(MgrExldataDetailDTO mgrExldataDetailDTO, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("begin                                                          ");
        query.append(mgrExldataDetailDTO.getUploadPgmName());
        query.append("(                                   ");
        query.append("                  '"+user.getCompNo()+"'          ");
        query.append("                 ,'"+user.getUserNo()+"'         ");
        query.append("                 ,"+mgrExldataDetailDTO.getSkeyId()+"         ");
        query.append("                 );                                            ");
        query.append("end;                                                           ");
        
        this.getJdbcTemplate().execute(query.toString());
    }
}