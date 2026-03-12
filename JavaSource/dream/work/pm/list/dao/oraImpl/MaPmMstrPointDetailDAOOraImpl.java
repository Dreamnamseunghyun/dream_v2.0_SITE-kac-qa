package dream.work.pm.list.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import dream.work.pm.list.dao.MaPmMstrPointDetailDAO;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;
import dream.work.pm.list.dto.MaPmMstrPointDetailDTO;
import dream.work.pm.list.dto.WorkPmListFinfoDetailDTO;

/**
 * 검사항목 상세 dao
 * @author  jung7126
 * @version $Id: MaPmMstrPointDetailDAO.java,v 1.0 2015/12/04 08:10:27 jung7126 Exp $
 * @since   1.0
 * @spring.bean id="maPmMstrPointDetailDAOTarget"
 * @spring.txbn id="maPmMstrPointDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPmMstrPointDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MaPmMstrPointDetailDAO
{
    /**
     * detail find
     * @author jung7126
     * @version $Id: MaPmMstrPointDetailDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param wkOrId
     * @param pmPointId
     * @param compNo
     * @return
     */
    public MaPmMstrPointDetailDTO findDetail(String wkOrId, String pmPointId, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo = user.getCompNo();
        query.append("SELECT																					    	");
        query.append("		x.pm_point_id pmPointId,																	");
        query.append("		x.step_num stepNum,																			");
        query.append("		CASE WHEN x.eqasmb_id IS NULL 																");
        query.append("			 THEN x.eqasmb_desc 																	");
        query.append("           ELSE (SELECT description                                             					");
        query.append("                   FROM TAEQASMB                                                 					");
        query.append("                  WHERE comp_no = x.comp_no                                     					");
        query.append("                    AND eqasmb_id = x.eqasmb_id)  												");
        query.append("           END eqAsmbDesc,   																		");
        query.append("		CASE (SELECT description																	");
        query.append("				FROM TAEQASMB																		");
        query.append("		 	   WHERE comp_no = x.comp_no															");
        query.append("		   		 AND eqasmb_id = x.eqasmb_id) 														");
        query.append("		WHEN null THEN x.eqasmb_desc 																");
        query.append("		ELSE (SELECT description																	");
        query.append("		 		FROM TAEQASMB																		");
        query.append("		 	   WHERE comp_no = x.comp_no															");
        query.append("		   		 AND eqasmb_id = x.eqasmb_id) END eqAsmbDesc,										");
        query.append("		x.check_point CHECKPOINT,																	");
        query.append("		x.check_method checkMethod,																	");
        query.append("		SFACODE_TO_DESC(x.check_type,'CHECK_TYPE','SYS','','"+user.getLangId()+"') checkTypeDesc,	");
        query.append("      x.check_type checkType,                                                                     ");
        query.append("      x.eqasmb_id eqasmbId,                                                                       ");
        query.append("      x.fit_basis fitBasis,                                                                       ");
		query.append("		x.FIRST_FIT_BASIS firstFitBasis,															");
        query.append("      x.check_min checkMin,                                                                       ");
        query.append("      x.check_max checkMax,                                                                       ");
        query.append("      x.uom,                                                                                      ");
        query.append("      x.check_basis_val checkBasisVal,                                                            ");
        query.append("      x.check_min_dp checkMinDp,                                                                  ");
        query.append("      x.check_max_dp checkMaxDp,                                                                  ");
        query.append("      x.check_basis_val_dp checkBasisValDp,                                                       ");
        query.append("      x.is_active isActive,                                                                       ");
        query.append("      x.init_basis_val initBasisVal,                              								");
        query.append("      x.mod_val modVal,                              			 									");
        query.append("      x.mod_reason modReason,                          			 								");
        query.append("      x.is_print isPrint,        		                  			 								");
        query.append("      x.is_funcinsrslt isFuncInsRslt,                    			 								");
        query.append("		SFACODE_TO_DESC(x.mod_reason,'MOD_REASON','SYS','','"+user.getLangId()+"') modReasonDesc,	");
        query.append("      x.mod_date modDate,	                           			 									");
        query.append("      x.pm_point_no pmPointNo,                      			 									");
        query.append("      x.pm_group_no pmGroupNo,                      			 									");
        query.append("      x.first_std_value firstStdValue,               			 									");
        query.append("		x.remark remark																			    ");
        query.append("    , x.last_result_value       lastResultValue													");
        query.append("    , x.last_result_value_dp    lastResultValueDp													");
        query.append("FROM  TAPMPOINT x																					");
        query.append("WHERE x.comp_no = '"+compNo+"'																	");
        query.append("  AND x.pm_point_id = "+pmPointId+"																");
    
        MaPmMstrPointDetailDTO maPmMstrPointDetailDTO = 
        		(MaPmMstrPointDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaPmMstrPointDetailDTO()));
        
        return maPmMstrPointDetailDTO;
    }
    /**
     * detail update
     * @author jung7126
     * @version $Id: MaPmMstrPointDetailDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param maPmMstrPointDetailDTO
     * @param maPmMstrMstrCommonDTO
     * @return
     */
	public int updateDetail(MaPmMstrPointDetailDTO maPmMstrPointDetailDTO, MaPmMstrCommonDTO maPmMstrMstrCommonDTO)
	{
		QueryBuffer query = new QueryBuffer();
		Object[] objects;

		String loginUserName = maPmMstrMstrCommonDTO.getEmpName() == null ? "" : maPmMstrMstrCommonDTO.getEmpName();
		String modReason = maPmMstrPointDetailDTO.getModReason();
		String modDate = CommonUtil.getRowDateToNum(maPmMstrPointDetailDTO.getModDate());
		String checkBasisVal = CommonUtil.getRowMoneyToNum(maPmMstrPointDetailDTO.getCheckBasisVal());
		String checkMin = CommonUtil.getRowMoneyToNum(maPmMstrPointDetailDTO.getCheckMin());
		String checkMax = CommonUtil.getRowMoneyToNum(maPmMstrPointDetailDTO.getCheckMax());

		String prevPmIdSub =
			"(SELECT prevPm.pm_id " +
				"   FROM TAPMLST prevPm " +
				"  WHERE prevPm.comp_no = TAPMPOINT.comp_no " +
				"    AND prevPm.pm_no = ( " +
				"        SELECT curPm.pm_no " +
				"          FROM TAPMLST curPm " +
				"         WHERE curPm.comp_no = TAPMPOINT.comp_no " +
				"           AND curPm.pm_id = TAPMPOINT.pm_id " +
				"    ) " +
				"    AND prevPm.revision_status = 'P' " +
				"    AND prevPm.is_last_version = 'N')";

		String prevModBySub =
			"(SELECT prevPt.mod_by " +
				"   FROM TAPMPOINT prevPt " +
				"  WHERE prevPt.comp_no = TAPMPOINT.comp_no " +
				"    AND prevPt.pm_point_id = TAPMPOINT.pm_point_id " +
				"    AND prevPt.pm_id = " + prevPmIdSub + ")";

		String oldModReasonSub =
			"(SELECT oldPt.mod_reason " +
				"   FROM TAPMPOINT oldPt " +
				"  WHERE oldPt.comp_no = TAPMPOINT.comp_no " +
				"    AND oldPt.pm_point_id = TAPMPOINT.pm_point_id)";

		String oldModDateSub =
			"(SELECT oldPt.mod_date " +
				"   FROM TAPMPOINT oldPt " +
				"  WHERE oldPt.comp_no = TAPMPOINT.comp_no " +
				"    AND oldPt.pm_point_id = TAPMPOINT.pm_point_id)";

		String oldCheckBasisValSub =
			"(SELECT oldPt.check_basis_val " +
				"   FROM TAPMPOINT oldPt " +
				"  WHERE oldPt.comp_no = TAPMPOINT.comp_no " +
				"    AND oldPt.pm_point_id = TAPMPOINT.pm_point_id)";

		String oldCheckMinSub =
			"(SELECT oldPt.check_min " +
				"   FROM TAPMPOINT oldPt " +
				"  WHERE oldPt.comp_no = TAPMPOINT.comp_no " +
				"    AND oldPt.pm_point_id = TAPMPOINT.pm_point_id)";

		String oldCheckMaxSub =
			"(SELECT oldPt.check_max " +
				"   FROM TAPMPOINT oldPt " +
				"  WHERE oldPt.comp_no = TAPMPOINT.comp_no " +
				"    AND oldPt.pm_point_id = TAPMPOINT.pm_point_id)";

		String prevCheckMinSub =
			"(SELECT prevPt.check_min " +
				"   FROM TAPMPOINT prevPt " +
				"  WHERE prevPt.comp_no = TAPMPOINT.comp_no " +
				"    AND prevPt.pm_point_id = TAPMPOINT.pm_point_id " +
				"    AND prevPt.pm_id = " + prevPmIdSub + ")";

		String prevCheckMaxSub =
			"(SELECT prevPt.check_max " +
				"   FROM TAPMPOINT prevPt " +
				"  WHERE prevPt.comp_no = TAPMPOINT.comp_no " +
				"    AND prevPt.pm_point_id = TAPMPOINT.pm_point_id " +
				"    AND prevPt.pm_id = " + prevPmIdSub + ")";

		String prevMinArithTypeSub =
			"(SELECT prevEq.min_arith_type " +
				"   FROM TASTEQPOINT prevEq " +
				"  WHERE prevEq.comp_no = TAPMPOINT.comp_no " +
				"    AND prevEq.pm_point_id = TAPMPOINT.pm_point_id " +
				"    AND prevEq.pm_id = " + prevPmIdSub + ")";

		String prevMinArithValSub =
			"(SELECT prevEq.min_arith_val " +
				"   FROM TASTEQPOINT prevEq " +
				"  WHERE prevEq.comp_no = TAPMPOINT.comp_no " +
				"    AND prevEq.pm_point_id = TAPMPOINT.pm_point_id " +
				"    AND prevEq.pm_id = " + prevPmIdSub + ")";

		String prevMaxArithTypeSub =
			"(SELECT prevEq.max_arith_type " +
				"   FROM TASTEQPOINT prevEq " +
				"  WHERE prevEq.comp_no = TAPMPOINT.comp_no " +
				"    AND prevEq.pm_point_id = TAPMPOINT.pm_point_id " +
				"    AND prevEq.pm_id = " + prevPmIdSub + ")";

		String prevMaxArithValSub =
			"(SELECT prevEq.max_arith_val " +
				"   FROM TASTEQPOINT prevEq " +
				"  WHERE prevEq.comp_no = TAPMPOINT.comp_no " +
				"    AND prevEq.pm_point_id = TAPMPOINT.pm_point_id " +
				"    AND prevEq.pm_id = " + prevPmIdSub + ")";

		String curMinArithTypeSub =
			"(SELECT curEq.min_arith_type " +
				"   FROM TASTEQPOINT curEq " +
				"  WHERE curEq.comp_no = TAPMPOINT.comp_no " +
				"    AND curEq.pm_point_id = TAPMPOINT.pm_point_id " +
				"    AND curEq.pm_id = TAPMPOINT.pm_id)";

		String curMinArithValSub =
			"(SELECT curEq.min_arith_val " +
				"   FROM TASTEQPOINT curEq " +
				"  WHERE curEq.comp_no = TAPMPOINT.comp_no " +
				"    AND curEq.pm_point_id = TAPMPOINT.pm_point_id " +
				"    AND curEq.pm_id = TAPMPOINT.pm_id)";

		String curMaxArithTypeSub =
			"(SELECT curEq.max_arith_type " +
				"   FROM TASTEQPOINT curEq " +
				"  WHERE curEq.comp_no = TAPMPOINT.comp_no " +
				"    AND curEq.pm_point_id = TAPMPOINT.pm_point_id " +
				"    AND curEq.pm_id = TAPMPOINT.pm_id)";

		String curMaxArithValSub =
			"(SELECT curEq.max_arith_val " +
				"   FROM TASTEQPOINT curEq " +
				"  WHERE curEq.comp_no = TAPMPOINT.comp_no " +
				"    AND curEq.pm_point_id = TAPMPOINT.pm_point_id " +
				"    AND curEq.pm_id = TAPMPOINT.pm_id)";

		query.append("UPDATE TAPMPOINT SET                                      ");
		query.append("    step_num             = ?,                            ");
		query.append("    eqasmb_id            = ?,                            ");
		query.append("    eqasmb_desc          = ?,                            ");
		query.append("    check_point          = ?,                            ");
		query.append("    check_method         = ?,                            ");
		query.append("    fit_basis            = ?,                            ");
		query.append("    check_type           = ?,                            ");
		query.append("    check_min            = ?,                            ");
		query.append("    check_basis_val      = ?,                            ");
		query.append("    first_std_value      = ?,                            ");
		query.append("    check_max            = ?,                            ");
		query.append("    uom                  = ?,                            ");
		query.append("    is_active            = ?,                            ");
		query.append("    is_print             = ?,                            ");
		query.append("    init_basis_val       = ?,                            ");
		query.append("    mod_val              = ?,                            ");
		query.append("    mod_reason           = ?,                            ");
		query.append("    mod_date             = ?,                            ");
		query.append("    mod_by = CASE                                         ");
		// 조건 1
		query.append("               WHEN NVL(").append(oldModReasonSub).append(", ' ') <> NVL(?, ' ') ");
		query.append("                 OR NVL(").append(oldModDateSub).append(", ' ') <> NVL(?, ' ') ");
		query.append("                 OR NVL(").append(oldCheckBasisValSub).append(", 0) <> NVL(?, 0) ");
		query.append("               THEN ?                                      ");

		// 특수 조건: 최종값은 변경되었고, 이전 revision 최종값과 같고, TASTEQPOINT 4개가 모두 같으면 이전 revision mod_by
		query.append("               WHEN ( NVL(").append(oldCheckMinSub).append(", 0) <> NVL(?, 0) ");
		query.append("                      OR NVL(").append(oldCheckMaxSub).append(", 0) <> NVL(?, 0) ) ");
		query.append("                AND ").append(prevPmIdSub).append(" IS NOT NULL ");
		query.append("                AND NVL(").append(prevCheckMinSub).append(", 0) = NVL(?, 0) ");
		query.append("                AND NVL(").append(prevCheckMaxSub).append(", 0) = NVL(?, 0) ");
		query.append("                AND NVL(").append(prevMinArithTypeSub).append(", ' ') = NVL(").append(curMinArithTypeSub).append(", ' ') ");
		query.append("                AND NVL(").append(prevMinArithValSub).append(", 0) = NVL(").append(curMinArithValSub).append(", 0) ");
		query.append("                AND NVL(").append(prevMaxArithTypeSub).append(", ' ') = NVL(").append(curMaxArithTypeSub).append(", ' ') ");
		query.append("                AND NVL(").append(prevMaxArithValSub).append(", 0) = NVL(").append(curMaxArithValSub).append(", 0) ");
		query.append("               THEN NVL(").append(prevModBySub).append(", mod_by) ");

		// 그 외 최종 상/하한값 변경
		query.append("               WHEN NVL(").append(oldCheckMinSub).append(", 0) <> NVL(?, 0) ");
		query.append("                 OR NVL(").append(oldCheckMaxSub).append(", 0) <> NVL(?, 0) ");
		query.append("               THEN ?                                      ");
		query.append("               ELSE mod_by                                 ");
		query.append("             END,                                          ");
		query.append("    is_funcinsrslt       = ?,                              ");
		query.append("    pm_group_no          = ?,                              ");
		query.append("    remark               = ?,                              ");
		query.append("    last_result_value    = ?,                              ");
		query.append("    check_min_dp         = ?,                              ");
		query.append("    check_basis_val_dp   = ?,                              ");
		query.append("    check_max_dp         = ?,                              ");
		query.append("    last_result_value_dp = ?,                              ");
		query.append("    first_fit_basis      = ?                               ");
		query.append("WHERE pm_point_id        = ?                               ");
		query.append("  AND comp_no            = ?                               ");

		objects = new Object[] {
			CommonUtil.getRowMoneyToNum(maPmMstrPointDetailDTO.getStepNum()),
			maPmMstrPointDetailDTO.getEqAsmbId(),
			maPmMstrPointDetailDTO.getEqAsmbDesc(),
			maPmMstrPointDetailDTO.getCheckPoint(),
			maPmMstrPointDetailDTO.getCheckMethod(),
			maPmMstrPointDetailDTO.getFitBasis(),
			maPmMstrPointDetailDTO.getCheckType(),
			CommonUtil.getRowMoneyToNum(maPmMstrPointDetailDTO.getCheckMin()),
			CommonUtil.getRowMoneyToNum(maPmMstrPointDetailDTO.getCheckBasisVal()),
			CommonUtil.getRowMoneyToNum(maPmMstrPointDetailDTO.getFirstStdValue()),
			CommonUtil.getRowMoneyToNum(maPmMstrPointDetailDTO.getCheckMax()),
			maPmMstrPointDetailDTO.getUom(),
			maPmMstrPointDetailDTO.getIsActive(),
			maPmMstrPointDetailDTO.getIsPrint(),
			maPmMstrPointDetailDTO.getInitBasisVal(),
			CommonUtil.getRowMoneyToNum(maPmMstrPointDetailDTO.getModVal()),
			maPmMstrPointDetailDTO.getModReason(),
			CommonUtil.getRowDateToNum(maPmMstrPointDetailDTO.getModDate()),
			modReason,
			modDate,
			checkBasisVal,
			loginUserName,
			checkMin,
			checkMax,
			checkMin,
			checkMax,
			checkMin,
			checkMax,
			loginUserName,
			maPmMstrPointDetailDTO.getIsFuncInsRslt(),
			CommonUtil.getRowMoneyToNum(maPmMstrPointDetailDTO.getPmGroupNo()),
			maPmMstrPointDetailDTO.getRemark(),
			CommonUtil.getRowMoneyToNum(maPmMstrPointDetailDTO.getLastResultValue()),
			CommonUtil.getRowMoneyToNum(maPmMstrPointDetailDTO.getCheckMinDp()),
			CommonUtil.getRowMoneyToNum(maPmMstrPointDetailDTO.getCheckBasisValDp()),
			CommonUtil.getRowMoneyToNum(maPmMstrPointDetailDTO.getCheckMaxDp()),
			CommonUtil.getRowMoneyToNum(maPmMstrPointDetailDTO.getLastResultValueDp()),
			maPmMstrPointDetailDTO.getFirstFitBasis(),
			maPmMstrPointDetailDTO.getPmPointId(),
			maPmMstrMstrCommonDTO.getCompNo()
		};

		return getJdbcTemplate().update(query.toString(), objects);
	}
    
    /**
     * detail insert
     * @author jung7126
     * @version $Id: MaPmMstrPointDetailDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param maPmMstrPointDetailDTO
     * @param maPmMstrMstrCommonDTO
     * @return
     */
    public int insertDetail(MaPmMstrPointDetailDTO maPmMstrPointDetailDTO, MaPmMstrCommonDTO maPmMstrMstrCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAPMPOINT                             ");
    	query.append("    (comp_no,          pm_point_id,               ");
    	query.append("     pm_id,            pmEquip_id,                ");
    	query.append("     step_num,         eqasmb_id,                 ");
    	query.append("     check_point,      check_method,              ");
    	query.append("     fit_basis,        check_type,               	");
    	query.append("     check_min,        check_basis_val,           ");
    	query.append("     check_max,        uom,                       ");
    	query.append("     init_basis_val,   mod_val,                   ");
    	query.append("     mod_reason,       mod_date,                  ");
    	query.append("     is_active,        REMARK,			        ");
    	query.append("     eqasmb_desc,      is_funcinsrslt,            ");
    	query.append("     is_print,         pm_point_no,	            ");
    	query.append("     pm_group_no,		 first_std_value            ");
		query.append("    ,check_min_dp		,check_basis_val_dp			");
		query.append("    ,check_max_dp		,last_result_value_dp		");
    	query.append("    ,FIRST_FIT_BASIS					            ");
    	query.append("    )    VALUES                                   ");
    	query.append("    (?,                ?,        					");
    	query.append("     ?,                ?,                         ");
    	query.append("     ?,                ?,                         ");
    	query.append("     ?,                ?,                         ");
    	query.append("     ?,                ?,                         ");
    	query.append("     ?,                ?,                         ");
    	query.append("     ?,                ?,                         ");
    	query.append("     ?,                ?,                         ");
    	query.append("     ?,                ?,                         ");
    	query.append("     ?,				 ?,                         ");
    	query.append("     ?,				 ?,	                        ");
    	query.append("     ?,                ?,	                        ");
    	query.append("     ?,				 ? 	                        ");
		query.append("	  ,?				,?							");
		query.append("	  ,?				,?							");
    	query.append("    ,?				  	                        ");
    	query.append("    )                                             ");


    	Object[] objects = new Object[] {
    	        maPmMstrMstrCommonDTO.getCompNo(),
    	        maPmMstrPointDetailDTO.getPmPointId(),
    	        maPmMstrMstrCommonDTO.getPmId(),
    	        maPmMstrMstrCommonDTO.getPmEquipId(),
                CommonUtil.getRowMoneyToNum(maPmMstrPointDetailDTO.getStepNum()),
    	        maPmMstrPointDetailDTO.getEqAsmbId(),
    	        maPmMstrPointDetailDTO.getCheckPoint(),
    	        maPmMstrPointDetailDTO.getCheckMethod(),
    	        maPmMstrPointDetailDTO.getFitBasis(),
    	        maPmMstrPointDetailDTO.getCheckType(),
                CommonUtil.getRowMoneyToNum(maPmMstrPointDetailDTO.getCheckMin()),
                CommonUtil.getRowMoneyToNum(maPmMstrPointDetailDTO.getCheckBasisVal()),
                CommonUtil.getRowMoneyToNum(maPmMstrPointDetailDTO.getCheckMax()),
    	        maPmMstrPointDetailDTO.getUom(),
    	        maPmMstrPointDetailDTO.getInitBasisVal(),
                CommonUtil.getRowMoneyToNum(maPmMstrPointDetailDTO.getModVal()),
    	        maPmMstrPointDetailDTO.getModReason(),
                CommonUtil.getRowDateToNum(maPmMstrPointDetailDTO.getModDate()),
    	        maPmMstrPointDetailDTO.getIsActive(),
    	        maPmMstrPointDetailDTO.getRemark(),
    	        maPmMstrPointDetailDTO.getEqAsmbDesc(),
    	        maPmMstrPointDetailDTO.getIsFuncInsRslt(),
    	        maPmMstrPointDetailDTO.getIsPrint(),
    	        maPmMstrPointDetailDTO.getPmPointNo(),
                CommonUtil.getRowMoneyToNum(maPmMstrPointDetailDTO.getPmGroupNo()),
                CommonUtil.getRowMoneyToNum(maPmMstrPointDetailDTO.getFirstStdValue())
				,CommonUtil.getRowMoneyToNum(maPmMstrPointDetailDTO.getCheckMinDp())
				,CommonUtil.getRowMoneyToNum(maPmMstrPointDetailDTO.getCheckBasisValDp())
				,CommonUtil.getRowMoneyToNum(maPmMstrPointDetailDTO.getCheckMaxDp())
				,CommonUtil.getRowMoneyToNum(maPmMstrPointDetailDTO.getLastResultValueDp())
				,maPmMstrPointDetailDTO.getFirstFitBasis()
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }

	@Override
	public WorkPmListFinfoDetailDTO findFinfoDetail(String pmId, String pmPointId, User user) 
	{
		QueryBuffer query = new QueryBuffer();
    	String compNo = user.getCompNo();
       
    	query.append("SELECT												");
    	query.append("       comp_no compNo									");
    	query.append("       ,pm_point_id pmPointId							");
    	query.append("       ,pm_id pmId									");
    	query.append("       ,schedule_type scheduleType					");
    	query.append("       ,SFACODE_TO_DESC(schedule_type,'SCHEDULE_TYPE','SYS','','"+user.getLangId()+"') scheduleTypeDesc		");
    	query.append("       ,CYCLE											");
    	query.append("       ,period_type periodType						");
    	query.append("       ,SFACODE_TO_DESC(period_type,'PERIOD_TYPE','SYS','','"+user.getLangId()+"') periodTypeDesc		");
    	query.append("       ,USAGE											");
    	query.append("       ,is_force isForce								");
    	query.append("       ,is_stopeq isStopeq							");
    	query.append("       ,is_funcins isFuncins							");
    	query.append("       ,min_arith minArith							");
    	query.append("       ,max_arith maxArith							");
    	query.append("       ,min_arith_type minArithType					");
    	query.append("       ,max_arith_type maxArithType					");
    	query.append("       ,SFACODE_TO_DESC(min_arith_type,'ARITH_TYPE','SYS','','"+user.getLangId()+"') minArithTypeDesc		");
    	query.append("       ,SFACODE_TO_DESC(max_arith_type,'ARITH_TYPE','SYS','','"+user.getLangId()+"') maxArithTypeDesc		");
    	query.append("       ,fins_type finsType							");
    	query.append("       ,SFACODE_TO_DESC(fins_type,'FINS_TYPE','SYS','','"+user.getLangId()+"') finsTypeDesc		");
		query.append("       ,min_arith_val minArithVal						");
		query.append("       ,max_arith_val maxArithVal						");
    	query.append("FROM   TASTEQPOINT 									");
        query.append("WHERE  comp_no = '"+compNo+"'							");
        query.append("  AND  pm_point_id = "+pmPointId+"					");
        query.append("  AND  pm_id = "+pmId+"								");
        
        WorkPmListFinfoDetailDTO workPmListFinfoDetailDTO = 
        		(WorkPmListFinfoDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new WorkPmListFinfoDetailDTO()));
        
        return workPmListFinfoDetailDTO;
	}
	@Override
	public Object updateFinfoDetail(WorkPmListFinfoDetailDTO workPmListFinfoDetailDTO,
			MaPmMstrCommonDTO maPmMstrMstrCommonDTO) {
		QueryBuffer query = new QueryBuffer();
    	Object[] objects;
    	
    	query.append("UPDATE TASTEQPOINT SET      ");
    	query.append("    schedule_type   	= ?,  ");
    	query.append("    cycle       		= ?,  ");
    	query.append("    period_type     	= ?,  ");
    	query.append("    usage     		= ?,  ");
    	query.append("    is_force    		= ?,  ");
    	query.append("    is_stopeq       	= ?,  ");
    	query.append("    is_funcins      	= ?,  ");
    	query.append("    min_arith       	= ?,  ");
    	query.append("    max_arith 		= ?,  ");
    	query.append("    min_arith_type    = ?,  ");
    	query.append("    max_arith_type    = ?,  ");
    	query.append("    fins_type       	= ?,  ");
    	query.append("    min_arith_val     = ?,  ");
    	query.append("    max_arith_val     = ?   ");
    	query.append("WHERE pm_point_id   	= ?   ");
    	query.append("  AND comp_no       	= ?   ");
    	query.append("  AND pm_id       	= ?   ");
    	
        	objects = new Object[] {
        			workPmListFinfoDetailDTO.getScheduleType()
        			,workPmListFinfoDetailDTO.getCycle()
        			,workPmListFinfoDetailDTO.getPeriodType()
        			,workPmListFinfoDetailDTO.getUsage()
        			,workPmListFinfoDetailDTO.getIsForce()
        			,workPmListFinfoDetailDTO.getIsStopeq()
        			,workPmListFinfoDetailDTO.getIsFuncins()
                    ,CommonUtil.getRowMoneyToNum(workPmListFinfoDetailDTO.getMinArith())
                    ,CommonUtil.getRowMoneyToNum(workPmListFinfoDetailDTO.getMaxArith())
        			,workPmListFinfoDetailDTO.getMinArithType()
        			,workPmListFinfoDetailDTO.getMaxArithType()
        			,workPmListFinfoDetailDTO.getFinsType()
        			,CommonUtil.getRowMoneyToNum(workPmListFinfoDetailDTO.getMinArithVal())
        			,CommonUtil.getRowMoneyToNum(workPmListFinfoDetailDTO.getMaxArithVal())
        			,workPmListFinfoDetailDTO.getPmPointId()
        			,workPmListFinfoDetailDTO.getCompNo()
        			,workPmListFinfoDetailDTO.getPmId()
        	};

    	
    	return getJdbcTemplate().update(query.toString(), objects);
	}
	@Override
	public void insertFinfoDetail(WorkPmListFinfoDetailDTO workPmListFinfoDetailDTO,MaPmMstrCommonDTO maPmMstrMstrCommonDTO, MaPmMstrPointDetailDTO maPmMstrPointDetailDTO) 
	{
		QueryBuffer query = new QueryBuffer();

//    	query.append("INSERT INTO TASTEQPOINT                           ");
//    	query.append("    (comp_no,          pm_point_id,               ");
//    	query.append("     pm_id,                           			");
//    	query.append("     schedule_type,    cycle,                 	");
//    	query.append("     period_type,      usage,              		");
//    	query.append("     is_force,         is_stopeq,               	");
//    	query.append("     is_funcins,       min_arith,           		");
//    	query.append("     max_arith,        min_arith_type,            ");
//    	query.append("     max_arith_type,   fins_type                  ");
//    	query.append("    )    VALUES                                   ");
//    	query.append("    (?,                ?,        					");
//    	query.append("     ?,                	                        ");
//    	query.append("     ?,                ?,                         ");
//    	query.append("     ?,                ?,                         ");
//    	query.append("     ?,                ?,                         ");
//    	query.append("     ?,                ?,                         ");
//    	query.append("     ?,                ?,                         ");
//    	query.append("     ?,                ?                         	");
//    	query.append("    )                                             ");
    	query.append("MERGE INTO TASTEQPOINT A                  	");
    	query.append("USING(    SELECT                         		");
    	query.append("                 ? compNo                     ");
    	query.append("                 ,? pmPointId                 ");
    	query.append("                 ,? pmId                      ");
    	query.append("                 ,? scheduleType              ");
    	query.append("                 ,? CYCLE                     ");
    	query.append("                 ,? periodType                ");
    	query.append("                 ,? USAGE                     ");
    	query.append("                 ,? isForce                   ");
    	query.append("                 ,? isStopeq                  ");
    	query.append("                 ,? isFuncins                 ");
    	query.append("                 ,? minArith                  ");
    	query.append("                 ,? maxArith                  ");
    	query.append("                 ,? minArithType              ");
    	query.append("                 ,? maxArithType              ");
    	query.append("                 ,? finsType                  ");
    	query.append("                 ,? pmPointNo                 ");
		query.append("                 ,? minArithVal               ");
		query.append("                 ,? maxArithVal               ");
    	query.append("          FROM DUAL) b                   		");
    	query.append("ON(   A.pm_point_id = b.pmPointId             ");
    	query.append("      AND A.pm_id = b.pmId					");
    	query.append("   )                                        	");
    	query.append("WHEN MATCHED THEN                        		");
    	query.append("  UPDATE SET                             		");
    	query.append("    schedule_type       = b.scheduleType,  	");
    	query.append("    CYCLE               = b.CYCLE,  			");
    	query.append("    period_type         = b.periodType,  		");
    	query.append("    USAGE               = b.USAGE,  			");
    	query.append("    is_force            = b.isForce,  		");
    	query.append("    is_stopeq           = b.isStopeq,  		");
    	query.append("    is_funcins          = b.isFuncins,  		");
    	query.append("    min_arith           = b.minArith,  		");
    	query.append("    max_arith           = b.maxArith,  		");
    	query.append("    min_arith_type      = b.minArithType,		");
    	query.append("    max_arith_type      = b.maxArithType,  	");
    	query.append("    fins_type           = b.finsType,   		");
    	query.append("    pm_point_no         = b.pmPointNo,   		");
		query.append("    min_arith_val       = b.minArithVal,		");
		query.append("    max_arith_val       = b.maxArithVal 		");
    	query.append("WHEN NOT MATCHED THEN                    		");
    	query.append("  INSERT (                               		");
    	query.append("    comp_no,          pm_point_id,            ");
    	query.append("     pm_id,                                   ");
    	query.append("     schedule_type,    CYCLE,                 ");
    	query.append("     period_type,      USAGE,                 ");
    	query.append("     is_force,         is_stopeq,             ");
    	query.append("     is_funcins,       min_arith,             ");
    	query.append("     max_arith,        min_arith_type,        ");
    	query.append("     max_arith_type,   fins_type,             ");
    	query.append("     pm_point_no,	               				");
		query.append("     min_arith_val,    max_arith_val          ");
    	query.append("  ) VALUES (    								");
    	query.append("     b.compNo,          b.pmPointId,        	");
    	query.append("     b.pmId,                                  ");
    	query.append("     b.scheduleType,    b.CYCLE,              ");
    	query.append("     b.periodType,      b.USAGE,              ");
    	query.append("     b.isForce,         b.isStopeq,           ");
    	query.append("     b.isFuncins,       b.minArith,           ");
    	query.append("     b.maxArith,        b.minArithType,       ");
    	query.append("     b.maxArithType,    b.finsType,           ");
    	query.append("     b.pmPointNo,                				");
		query.append("     b.minArithVal,     b.maxArithVal         ");
    	query.append("         )                           			");

    	
    	
    	Object[] objects = new Object[] {
    	        maPmMstrMstrCommonDTO.getCompNo(),
    	        maPmMstrPointDetailDTO.getPmPointId(),
    	        maPmMstrMstrCommonDTO.getPmId(),
    	        workPmListFinfoDetailDTO.getScheduleType(),
    	        workPmListFinfoDetailDTO.getCycle(),
    	        workPmListFinfoDetailDTO.getPeriodType(),
    	        workPmListFinfoDetailDTO.getUsage(),
    	        workPmListFinfoDetailDTO.getIsForce(),
    	        workPmListFinfoDetailDTO.getIsStopeq(),
    	        workPmListFinfoDetailDTO.getIsFuncins(),
                CommonUtil.getRowMoneyToNum(workPmListFinfoDetailDTO.getMinArith()),
                CommonUtil.getRowMoneyToNum(workPmListFinfoDetailDTO.getMaxArith()),
    	        workPmListFinfoDetailDTO.getMinArithType(),
    	        workPmListFinfoDetailDTO.getMaxArithType(),
    	        workPmListFinfoDetailDTO.getFinsType(),
    	        maPmMstrPointDetailDTO.getPmPointNo(),
				CommonUtil.getRowMoneyToNum(workPmListFinfoDetailDTO.getMinArithVal()),
				CommonUtil.getRowMoneyToNum(workPmListFinfoDetailDTO.getMaxArithVal())
    	};
    	
    	getJdbcTemplate().update(query.toString(), objects);
	}
	@Override
	public int updatePointWithEquip(WorkPmListFinfoDetailDTO workPmListFinfoDetailDTO,	MaPmMstrCommonDTO maPmMstrMstrCommonDTO, String equipId) 
	{
		QueryBuffer query = new QueryBuffer();
    	Object[] objects;
    	
    	query.append("UPDATE TAPMPOINT x 								");
    	query.append("      SET (x.check_point, x.check_method, 		");
    	query.append("           x.fit_basis, x.check_type, 			");
    	query.append("           x.check_min, x.check_basis_val, 		");
    	query.append("           x.check_max, x.uom,					");
    	query.append("           x.is_active, x.eqasmb_desc		");
		query.append("			,x.check_min_dp ,x.check_basis_val_dp	");
		query.append("			,x.check_max_dp	,x.last_result_value_dp	");
    	query.append("          )		");
    	query.append("      = (SELECT 		");
    	query.append("                y.check_point, y.check_method, 		");
    	query.append("                y.fit_basis, y.check_type, 		");
    	query.append("                y.check_min, y.check_basis_val, 		");
    	query.append("                y.check_max, y.uom,		");
    	query.append("                y.is_active, y.eqasmb_desc		");
		query.append("			     ,y.check_min_dp	,y.check_basis_val_dp	");
		query.append("				 ,y.check_max_dp	,y.last_result_value_dp	");
    	query.append("         FROM   TAPMPOINT y		");
    	query.append("         WHERE  y.pm_point_id = ?		");
    	query.append("         )		");
    	query.append("WHERE EXISTS  	");
    	query.append("            (		");
    	query.append("				SELECT		");
    	query.append("             		   1		");
    	query.append("              FROM   TAPMPOINT d INNER JOIN TAPMEQUIP c ON d.pmequip_id = c.pmequip_id		");
    	query.append("              WHERE  d.pm_point_no = ?		");
    	query.append("                AND  c.equip_id = ?		");
    	query.append("                AND  d.pm_point_id = x.pm_point_id		");
    	query.append("            )		");

    	
        	objects = new Object[] {
        			maPmMstrMstrCommonDTO.getPmPointId(),
        			workPmListFinfoDetailDTO.getPmPointNo(),
        			equipId
        	};

    	
    	return getJdbcTemplate().update(query.toString(), objects);
	}
	
	/**
     * Validation Arith Calculate
     * @author hankyul
     * @version $Id: MaPmMstrPointDetailDAO.java,v 1.0 2017/11/03 16:39:47 hankyul Exp $
     * @since   1.0
     * 
     * @param maPmMstrPointDetailDTO
	 * @param workPmListFinfoDetailDTO
     * @param user
     * @return
     */
    public String[][] validArith(MaPmMstrPointDetailDTO maPmMstrPointDetailDTO, WorkPmListFinfoDetailDTO workPmListFinfoDetailDTO, User user)
    {
    	String firstStdValue = maPmMstrPointDetailDTO.getFirstStdValue();
    	String checkBasisVal = maPmMstrPointDetailDTO.getCheckBasisVal();
		String stdValue = CommonUtil.isNullCheck(checkBasisVal) ? firstStdValue : checkBasisVal;
    	String minArith = workPmListFinfoDetailDTO.getMinArith();
    	String maxArith = workPmListFinfoDetailDTO.getMaxArith();
    	String minArithType = workPmListFinfoDetailDTO.getMinArithType();
    	String maxArithType = workPmListFinfoDetailDTO.getMaxArithType();
    	
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("SELECT 							");
    	query.append(" 		ROUND(   					");
    	query.append(" 			CASE ?   				");
    	query.append(" 				WHEN 'P' THEN ? + ?	");
    	query.append(" 				WHEN 'M' THEN ? - ?	");
    	query.append(" 				WHEN 'T' THEN ? * ?	");
    	query.append(" 				WHEN 'D' THEN ? / ?	");
    	query.append(" 			END   					");
    	query.append(" 		, 10) AS checkMin 			");
    	query.append(" 		,ROUND(   					");
    	query.append(" 			CASE ?   				");
    	query.append(" 				WHEN 'P' THEN ? + ?	");
    	query.append(" 				WHEN 'M' THEN ? - ?	");
    	query.append(" 				WHEN 'T' THEN ? * ?	");
    	query.append(" 				WHEN 'D' THEN ? / ?	");
    	query.append(" 			END 					");
    	query.append(" 		, 10) AS checkMax 			");
    	query.append("FROM dual							");
    	
    	Object[] objects = new Object[] {
    			minArithType
    			,stdValue
    			,minArith
    			,stdValue
    			,minArith
    			,stdValue
    			,minArith
    			,stdValue
    			,minArith
    			,maxArithType
    			,stdValue
    			,maxArith
    			,stdValue
    			,maxArith
    			,stdValue
    			,maxArith
    			,stdValue
    			,maxArith
    	};
    	
    	return QueryBuffer.toStringArray(getJdbcTemplate().queryForList(query.toString(), objects));
    }
}