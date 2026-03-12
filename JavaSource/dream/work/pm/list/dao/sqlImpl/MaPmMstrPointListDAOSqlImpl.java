package dream.work.pm.list.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.work.pm.list.dao.MaPmMstrPointListDAO;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;

/**
 * 검사항목 목록 dao
 * @author  jung7126
 * @version $Id: MaPmMstrPointListDAO.java,v 1.0 2015/12/02 09:14:12 jung7126 Exp $
 * @since   1.0
 * @spring.bean id="maPmMstrPointListDAOTarget"
 * @spring.txbn id="maPmMstrPointListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPmMstrPointListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaPmMstrPointListDAO
{
    /**
     * grid find
     * @author  jung7126
     * @version $Id: MaPmMstrPointListDAO.java,v 1.0 2015/12/02 09:14:12 jung7126 Exp $
     * @since   1.0
     * 
     * @param maPmMstrCommonDTO
     * @param loginUser
     * @return List
     */
    public List findPointList(MaPmMstrCommonDTO maPmMstrCommonDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                                                   	");
        query.append("      ''                          seqNo                                  	");
        query.append("     ,''                          isDelCheck                             	");
        query.append("     ,x.step_num stepNum                                                 	");
        query.append("     ,CASE WHEN x.eqasmb_id IS NULL                                      	");
        query.append("           THEN x.eqasmb_desc                                            	");
        query.append("           ELSE (SELECT description                                      	");
        query.append("                   FROM TAEQASMB                                         	");
        query.append("                  WHERE comp_no = x.comp_no                              	");
        query.append("                    AND eqasmb_id = x.eqasmb_id)                         	");
        query.append("           END eqAsmbDesc                                                	");
        query.append("     ,x.check_point 'CHECKPOINT'                                         	");
        query.append("     ,x.check_method checkMethod                                         	");
        query.append("     ,x.fit_basis fitBasis                                               	");
        query.append("     ,dbo.SFACODE_TO_DESC(x.check_type,'CHECK_TYPE','SYS','','"+loginUser.getLangId()+"') checkTypeDesc  ");
        query.append("     ,x.check_min checkMin                                               	");
        query.append("     ,x.check_basis_val checkBasisVal                                    	");
        query.append("     ,x.check_max checkMax                                               	");
        query.append("     ,x.uom uom                                                          	");
        query.append("     ,x.is_active isActive                                               	");
        query.append("     ,x.pmequip_id pmEquipId                                             	");
        query.append("     ,x.remark remark                                               		");
        query.append("     ,x.pm_point_id pmPointId                                             ");
        query.append("FROM TAPMPOINT x                                                          ");
        query.append("WHERE 1=1                                                                 ");
        query.append(this.getWhere(maPmMstrCommonDTO,loginUser));
        query.append("ORDER BY x.step_num                                                       ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    private String getWhere(MaPmMstrCommonDTO maPmMstrCommonDTO, User loginUser)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	query.getAndNumKeyQuery("x.pm_id", maPmMstrCommonDTO.getPmId());
    	query.getStringEqualQuery("x.comp_no", loginUser.getCompNo());
    	query.getAndQuery("x.pmequip_id", maPmMstrCommonDTO.getPmEquipId());
    	if (!"".equals(maPmMstrCommonDTO.getPmPointId()))
        {
            query.getAndNumKeyQuery("x.pm_point_id", maPmMstrCommonDTO.getPmPointId());
            return query.toString();
        }
    	
    	return query.toString();
    }
    
    /**
     * delete
     * @author jung7126
     * @version $Id: MaPmMstrPointListDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deletePointList(String id, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	String woPointId=id;
    	
    	query.append("DELETE FROM TAPMPOINT							");
    	query.append("WHERE  pm_point_id 		= '"+woPointId+"'	");
    	query.append("  AND  comp_no		= '"+compNo+"'			");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: RcmSysEqListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmSysEqDetailDTO
     * @param maPmMstrCommonDTO
     * @return
     */
    public int inputList(MaPmMstrCommonDTO maPmMstrCommonDTO, String multiKey)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	String compNo = maPmMstrCommonDTO.getCompNo();
    	
    	query.append("INSERT INTO TAPMPOINT                                		");
    	query.append("    (comp_no,           pm_point_id,                 		");
    	query.append("     pm_id,               pmEquip_id,                    		");
    	query.append("     step_num,          eqasmb_id,                          		");
    	query.append("     check_point,       check_method,                         		");
    	query.append("     fit_basis,            check_type,                           		");
    	query.append("     check_min,         check_basis_val,                      		");
    	query.append("     check_max,        uom,                                  		");
    	query.append("     is_active,           REMARk,		");
    	query.append("     pm_point_no,     std_check_point_id                                      		");
    	query.append("    )                                        		");
    	query.append("(SELECT 		");
    	query.append("comp_no,                ?,                 		");
    	query.append("     ?,                       ?,                    		");
    	query.append("     step_num,          eqasmb_id,                          		");
    	query.append("     check_point,       check_method,                         		");
    	query.append("     fit_basis,            check_type,                           		");
    	query.append("     check_min,         check_basis_val,                      		");
    	query.append("     check_max,        uom,                                  		");
    	query.append("     is_active,           REMARK,		");
    	query.append("     stwrk_point_no,   std_check_point_id  		");
    	query.append("     FROM TASTWRKPOINT WHERE  stwrk_point_id =? AND comp_no=?)		");

    	
    	Object[] objects = new Object[] {
    			maPmMstrCommonDTO.getPmPointId()
    			,maPmMstrCommonDTO.getPmId()
    			,maPmMstrCommonDTO.getPmEquipId()
    			,multiKey
    			,compNo
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }

	@Override
	public List findStdList(MaPmMstrCommonDTO maPmMstrCommonDTO, String compNo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int updateCheckData(String pmpointId, String minVal, String maxVal, String lastpmResult, String compNo) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int inputStdPointList(MaPmMstrCommonDTO maPmMstrCommonDTO, String string) {
		// TODO Auto-generated method stub
		return 0;
	}


    /* (non-Javadoc)
     * @see dream.work.pm.list.dao.MaPmMstrPointListDAO#inputFinfoList(dream.work.pm.list.dto.MaPmMstrCommonDTO, java.lang.String)
     */
    @Override
    public int inputFinfoList(MaPmMstrCommonDTO maPmMstrCommonDTO,
            String string)
    {
        // TODO Auto-generated method stub
        return 0;
    }

    /* (non-Javadoc)
     * @see dream.work.pm.list.dao.MaPmMstrPointListDAO#deleteStEqPointList(java.lang.String, java.lang.String)
     */
    @Override
    public int deleteStEqPointList(String id, String compNo)
    {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public String findTotalCount(MaPmMstrCommonDTO maPmMstrCommonDTO, User loginUser) {
        // TODO Auto-generated method stub
        return null;
    }
}