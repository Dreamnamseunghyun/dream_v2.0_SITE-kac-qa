package dream.work.pm.list.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.pm.list.dao.WorkPmListDInsPointListDAO;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;

/**
 * WorkPmListDInsPoint Page - List DAO implements
 * @author youngjoo38
 * @version $Id: WorkPmListDInsPointListDAOOraImpl.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workPmListDInsPointListDAOTarget"
 * @spring.txbn id="workPmListDInsPointListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkPmListDInsPointListDAOOraImpl  extends BaseJdbcDaoSupportOra implements WorkPmListDInsPointListDAO
{

    /**
     * grid find
     * @author  youngjoo38
     * @version $Id: workPmListDInsPointListDAO.java,v 1.0 2017/08/22 15:20:12 youngjoo38 Exp $
     * @since   1.0
     * 
     * @param workPmListDInsPointListDTO
     * @return List
     */
    public List findList(MaPmMstrCommonDTO maPmMstrCommonDTO, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                    ");
        query.append("      ''                                              seqNo               ");
        query.append("      , ''                                            isDelCheck          ");
        query.append("      , x.step_num                                    stepNum             ");
        query.append("      , CASE WHEN x.eqasmb_id IS NULL                                     ");
        query.append("           THEN x.eqasmb_desc                                             ");
        query.append("           ELSE (SELECT description                                       ");
        query.append("                   FROM TAEQASMB                                          ");
        query.append("                  WHERE comp_no = x.comp_no                               ");
        query.append("                    AND eqasmb_id = x.eqasmb_id)                          ");
        query.append("           END                                        eqAsmbDesc          ");
        query.append("      , x.ZWORK_NUMBER                                zworkNumber         ");
        query.append("      , x.check_point                                 CHECKPOINT          ");
        query.append("      , x.check_method                                checkMethod         ");
        query.append("      , x.fit_basis                                   fitBasis            ");
        query.append("      , SFACODE_TO_DESC(x.check_type,'CHECK_TYPE','SYS','','"+user.getLangId()+"')   checkTypeDesc   ");
		query.append("      , CASE WHEN NVL(x.check_min_dp,0)>0      							");
		query.append("             THEN TO_CHAR( x.check_min, 'FM9999999990.' || RPAD('0', x.check_min_dp, '0') )          ");
		query.append("             ELSE TO_CHAR(x.check_min)         							");
		query.append("         END                   						checkMin        	");
		query.append("      , CASE WHEN NVL(x.check_basis_val_dp,0)>0      						");
		query.append("             THEN TO_CHAR( x.check_basis_val, 'FM9999999990.' || RPAD('0', x.check_basis_val_dp, '0') )          ");
		query.append("             ELSE TO_CHAR(x.check_basis_val)         						");
		query.append("         END                   						checkBasisVal       ");
		query.append("      , CASE WHEN NVL(x.check_max_dp,0)>0      							");
		query.append("             THEN TO_CHAR( x.check_max, 'FM9999999990.' || RPAD('0', x.check_max_dp, '0') )          ");
		query.append("             ELSE TO_CHAR(x.check_max)         							");
		query.append("         END                   						checkMax        	");
        query.append("      , x.uom                                         uom                 ");
        query.append("  , SFACODE_TO_DESC(x.ZIS_MORNING, 'IS_USE', 'SYS', '', '"+user.getLangId()+"')             zisMorning   ");
        query.append("  , SFACODE_TO_DESC(x.ZIS_DAY, 'IS_USE', 'SYS', '', '"+user.getLangId()+"')                 zisDay       ");
        query.append("  , SFACODE_TO_DESC(x.ZIS_NIGHT, 'IS_USE', 'SYS', '', '"+user.getLangId()+"')               zisNight     ");
        query.append("      , x.is_active                                   isActive            ");
        query.append("      , x.pmequip_id                                  pmEquipId           ");
        query.append("      , x.remark                                      remark              ");
        query.append("      , x.pm_point_id                                 pmPointId           ");
        query.append("      , x.pm_point_no                                 pmPointNo           ");
        query.append("FROM TAPMPOINT x                                                          ");
        query.append("WHERE 1=1                                                                 ");
        query.append(this.getWhere(maPmMstrCommonDTO, user));
                
        query.getOrderByQuery("x.step_num", maPmMstrCommonDTO.getOrderBy(), maPmMstrCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maPmMstrCommonDTO.getIsLoadMaxCount(), maPmMstrCommonDTO.getFirstRow()));
    }

    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id: $
     * @since   1.0
     * 
     * @param workPmListDInsPointListDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaPmMstrCommonDTO maPmMstrCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        query.getAndNumKeyQuery("x.pm_id", maPmMstrCommonDTO.getPmId());
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.pm_point_id", maPmMstrCommonDTO.getPmPointId());
        if (!"".equals(maPmMstrCommonDTO.getPmEquipId()))
        {
            query.getAndNumKeyQuery("x.pmequip_id", maPmMstrCommonDTO.getPmEquipId());
            return query.toString();
        }
        
        return query.toString();
    }

    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id: workPmListDInsPointListDAO.java,v 1.0 2017/08/22 15:20:12 youngjoo38 Exp $
     * @since   1.0
     * 
     * @param workPmListDInsPointListDTO
     * @return
     * @throws Exception
     */
    public int deleteList(String id, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();

        query.append("DELETE FROM TAPMPOINT   ");
        query.append("WHERE pm_point_id = ?   ");
        query.append("  AND comp_no = ?       ");
        
        Object[] objects = new Object[] {   
                id
                ,user.getCompNo()
        };
        return this.getJdbcTemplate().update(query.toString(), objects);
    }

    public String findTotalCount(MaPmMstrCommonDTO maPmMstrCommonDTO, User user) {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                    ");
        query.append("       COUNT(1)                                           ");
        query.append("FROM   TAPMPOINT x                                        ");
        query.append("WHERE  1=1                                                ");
        query.append(this.getWhere(maPmMstrCommonDTO,user));
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }    
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param maPmMstrCommonDTO
     * @param multiKey
     * @return
     */
    public int inputList(MaPmMstrCommonDTO maPmMstrCommonDTO, String multiKey)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo = maPmMstrCommonDTO.getCompNo();
    	
    	query.append("INSERT INTO TAPMPOINT                         ");
    	query.append("    (comp_no,           pm_point_id,          ");
    	query.append("     pm_id,             pmEquip_id,           ");
    	query.append("     step_num,          eqasmb_id,            ");
    	query.append("     check_point,       check_method,         ");
    	query.append("     fit_basis,         check_type,           ");
    	query.append("     check_min,         check_basis_val,      ");
    	query.append("     check_max,         uom,                  ");
    	query.append("     is_active,         REMARk,				");
    	query.append("     pm_point_no,       std_check_point_id,	");
    	query.append("     stwrk_point_id                           ");
    	query.append("    )                                        	");
    	query.append("(SELECT 										");
    	query.append("	   comp_no,           ?,                 	");
    	query.append("     ?,                 ?,                    ");
    	query.append("     step_num,          eqasmb_id,            ");
    	query.append("     check_point,       check_method,         ");
    	query.append("     fit_basis,         check_type,           ");
    	query.append("     check_min,         check_basis_val,      ");
    	query.append("     check_max,         uom,                  ");
    	query.append("     is_active,         REMARK,				");
    	query.append("     stwrk_point_no,    std_check_point_id,  	");
    	query.append("     stwrk_point_id      						");
    	query.append(" FROM  TASTWRKPOINT 							");
    	query.append(" WHERE stwrk_point_id =? AND comp_no=?)		");

    	Object[] objects = new Object[] {
    			maPmMstrCommonDTO.getPmPointId()
    			,maPmMstrCommonDTO.getPmId()
    			,maPmMstrCommonDTO.getPmEquipId()
    			,multiKey
    			,compNo
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int inputFinfoList(MaPmMstrCommonDTO maPmMstrCommonDTO, String multiKey) 
	{
		QueryBuffer query = new QueryBuffer();
    	String compNo = maPmMstrCommonDTO.getCompNo();
    	
    	query.append("MERGE INTO TAPMPOINT A                                              		");
    	query.append("USING(    SELECT                                                     		");
    	query.append("                 comp_no,           ? pm_point_id,               			");
    	query.append("                 ? pm_id,           ? pmequip_id,                 		");
    	query.append("                 step_num,          eqasmb_id,                    		");
    	query.append("                 check_point,       check_method,                 		");
		query.append("                 check_type,                   							");
		query.append("                 NVL(fit_basis, FIRST_FIT_BASIS) fit_basis,               ");
		query.append("                 NVL((select xx.MIN_ARITH_VAL from TASTEQPOINT xx where x.comp_no = xx.comp_no and x.pm_point_id = xx.pm_point_id) ,check_min) check_min,	");
		query.append("                 NVL(check_basis_val, FIRST_STD_VALUE) check_basis_val,	");
		query.append("                 NVL((select xx.MAX_ARITH_VAL from TASTEQPOINT xx where x.comp_no = xx.comp_no and x.pm_point_id = xx.pm_point_id) ,check_max) check_max,	");
		query.append("                 uom,                          							");
    	query.append("                 is_active,         REMARK,                        		");
    	query.append("                 pm_point_no,       std_check_point_id,              		");
    	query.append("                 stwrk_point_id,    eqasmb_desc,                  		");
    	query.append("                 pm_point_id selPmPointId                  				");
		query.append("				 , check_min_dp		, check_basis_val_dp					");
		query.append("				 , check_max_dp												");
    	query.append("          FROM   TAPMPOINT x                                      		");
    	query.append("          WHERE  pm_point_id =?                                 			");
    	query.append("            AND  comp_no=?                                        		");
    	query.append(" ) b                                                               		");
    	query.append("ON(   A.pm_point_no = b.pm_point_no                               		");
    	query.append("  AND A.comp_no = b.comp_no                                       		");
    	query.append("  AND A.pm_id = b.pm_id                                           		");
    	query.append("   )                                                               		");
    	query.append("WHEN NOT MATCHED THEN                                                		");
    	query.append("  INSERT (                                                           		");
    	query.append("     comp_no,           pm_point_id,                              		");
    	query.append("     pm_id,             pmequip_id,                               		");
    	query.append("     step_num,          eqasmb_id,                                		");
    	query.append("     check_point,       check_method,                             		");
		query.append("     check_type,                               							");
		query.append("     fit_basis,                                        					");
    	query.append("     check_min,         check_basis_val,                          		");
    	query.append("     check_max,         uom,                                      		");
    	query.append("     is_active,         REMARk,                                    		");
    	query.append("     pm_point_no,       std_check_point_id,                        		");
    	query.append("     stwrk_point_id,    eqasmb_desc                                  		");
		query.append("   , check_min_dp		, check_basis_val_dp								");
		query.append("   , check_max_dp															");
    	query.append("         )                                                           		");
    	query.append("  VALUES (                                                        		");
    	query.append("     b.comp_no,           b.pm_point_id,                          		");
    	query.append("     b.pm_id,             b.pmequip_id,                           		");
    	query.append("     b.step_num,          b.eqasmb_id,                            		");
    	query.append("     b.check_point,       b.check_method,                         		");
		query.append("     b.check_type,                           								");
		query.append("     b.fit_basis,                                    						");
    	query.append("     b.check_min,         b.check_basis_val,                      		");
    	query.append("     b.check_max,         b.uom,                                  		");
    	query.append("     b.is_active,         b.REMARk,                                		");
    	query.append("     b.pm_point_no,       b.std_check_point_id,                    		");
    	query.append("     b.stwrk_point_id,    b.eqasmb_desc                              		");
		query.append("   , b.check_min_dp	  , b.check_basis_val_dp							");
		query.append("   , b.check_max_dp														");
    	query.append("         )                                                           		");

    	Object[] objects = new Object[] {
    			maPmMstrCommonDTO.getPmPointId()
    			,maPmMstrCommonDTO.getPmId()
    			,maPmMstrCommonDTO.getPmEquipId()
    			,multiKey
    			,compNo
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
	}

}
