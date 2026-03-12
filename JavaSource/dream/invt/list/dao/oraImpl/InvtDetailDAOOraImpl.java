package dream.invt.list.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.invt.list.dao.InvtDetailDAO;
import dream.invt.list.dto.InvtCommonDTO;
import dream.invt.list.dto.InvtDetailDTO;

/**
 * 상세 dao
 * 
 * @author kim21017
 * @version $Id: InvtDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 * @spring.bean id="invtDetailDAOTarget"
 * @spring.txbn id="invtDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class InvtDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements InvtDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: InvtDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtCommonDTO
     * @return
     */
    public InvtDetailDTO findDetail(InvtCommonDTO invtCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT													");
        query.append("       '' seqNo											");
        query.append("       ,'' isDelCheck										");
        query.append("       ,invtlist_no invtlistNo							");
        query.append("       ,x.description										");
        query.append("       ,invt_categ invtCateg								");
        query.append("       ,SFACODE_TO_DESC(invt_categ,'INVT_CATEG','SYS','','"+user.getLangId()+"') invtCategDesc	");
        query.append("       ,(SELECT full_desc                                 ");
        query.append("         FROM   TAEQCTG                                   ");
        query.append("         WHERE  comp_no = x.comp_no                       ");
        query.append("           AND  eqctg_id = x.eqctg_id) eqCtgDesc			");
        query.append("       ,(SELECT full_desc                                 ");
        query.append("          FROM  TAEQLOC                                   ");
        query.append("          WHERE comp_no = x.comp_no                       ");
        query.append("            AND eqloc_id = x.eqloc_id) eqLocDesc			");
        query.append("       ,x.eqloc_id eqlocId								");
        query.append("       ,x.eqctg_id eqctgId								");
        query.append("       ,x.equip_id equipId								");
        query.append("       ,y.description equipDesc							");
        query.append("       ,x.dept_id deptId									");
        query.append("       ,(SELECT a.description								");
        query.append("         FROM   TADEPT a									");
        query.append("         WHERE  a.dept_id = x.dept_id) deptDesc			");
        query.append("       ,emp_id empId										");
        query.append("       ,(SELECT a.emp_name								");
        query.append("         FROM   TAEMP a									");
        query.append("         WHERE  a.emp_id = x.emp_id) empDesc				");
        query.append("       ,plan_amt planAmt									");
        query.append("       ,plan_sdate planSdate								");
        query.append("       ,plan_edate planEdate								");
        query.append("       ,invtlist_status invtlistStatus					");
        query.append("       ,SFACODE_TO_DESC(invtlist_status,'INVTLIST_STATUS','SYS','','"+user.getLangId()+"') invtlistStatusDesc	");
        query.append("       ,invt_Type invtTypeId					");
        query.append("       ,SFACODE_TO_DESC(invt_Type,'INVT_TYPE','SYS','','"+user.getLangId()+"') invtTypeDesc	");
        query.append("       ,invtlist_id invtlistId							");
        query.append("       ,invtprctp_id invtprctpId							");
        query.append("       ,(SELECT a.description FROM TAINVTPRCTP a WHERE a.invtprctp_id = x.invtprctp_id) invtDesc		");
        query.append("       ,end_date endDate									");
        query.append("       ,x.remark            								");
        query.append("       ,BUSINESS_TYPE  businessType						");
        query.append("       ,SFACODE_TO_DESC(BUSINESS_TYPE,'BUSINESS_TYPE','SYS','','"+user.getLangId()+"') businessTypeDesc	");
        query.append("       ,ORDER_YEARMON orderYearmon						");
        query.append("       ,DEL_METHOD delMethod								");
        query.append("       ,SFACODE_TO_DESC(DEL_METHOD,'DEL_METHOD','SYS','','"+user.getLangId()+"') delMethodDesc	");
        query.append("       ,BUSINESS_OVERVIEW businessOverview				");
        query.append("       ,BUSINESS_INFO businessInfo						");
        query.append("       ,IS_AIRPORTDEV isAirportdev						");
        query.append("       ,IS_KACLOC isKacloc								");
        query.append("       ,CONT_TYPE contType								");
        query.append("       ,SFACODE_TO_DESC(CONT_TYPE,'CONT_TYPE','SYS','','"+user.getLangId()+"') contTypeDesc	");
        query.append("       ,CONTWORK_TYPE contworkType						");
        query.append("       ,SFACODE_TO_DESC(CONTWORK_TYPE,'CONTWORK_TYPE','SYS','','"+user.getLangId()+"') contworkTypeDesc	");
        query.append("       ,COWORK_TYPE coworkType							");
        query.append("       ,SFACODE_TO_DESC(COWORK_TYPE,'COWORK_TYPE','SYS','','"+user.getLangId()+"') coworkTypeDesc	");
        query.append("       ,EQDESC_DETAIL eqdescDetail						");
        query.append("       ,EQDESC 											");
        query.append("       ,MAIN_SPEC mainSpec								");
        query.append("       ,USAGE 											");
        query.append("       ,QTY 												");
        query.append("       ,UOM_TYPE uomType									");
        query.append("       ,SFACODE_TO_DESC(UOM_TYPE,'UOM_TYPE','SYS','','"+user.getLangId()+"') uomTypeDesc	");  
        query.append("       ,CONT_AMOUNT contAmount 							");
        query.append("       ,MONETARY_BASE monetaryBase						");
        query.append("       ,ETC 												");
        query.append("       ,EXEC_BALANCE execBalance							");
        query.append("       ,YEAR_AMOUNT yearAmount							");
        query.append("       ,TOT_BOOKAMOUNT totBookamount						");
        query.append("       ,CONTACT_NUM contactNum							");
        query.append("       ,AGREEMENT_TYPE agreementType						");
        query.append("       ,SFACODE_TO_DESC(AGREEMENT_TYPE,'AGREEMENT_TYPE','SYS','','"+user.getLangId()+"') agreementTypeDesc	");
        query.append("       ,PLANNED_PRICE plannedPrice						");
        query.append("       ,BUSINESS_AMOUNT businessAmount					");
        query.append("       ,cre_by creBy										");
        query.append("       ,CONT_COMPNAME contCompname						");
        query.append("       ,CONT_ADDR contAddr								");
        query.append("       ,CONT_CEONAME contCeoname 							");
        query.append("       ,CONT_CEOPHONE contCeophone						");
        query.append("       ,CONT_FA contFa									");
        query.append("       ,CONT_FAPHONE contFaphone							");
        query.append("       ,(SELECT sum(actual_amt)											");
        query.append("         FROM tainvtphase a												");
        query.append("         WHERE  1=1														");
        query.append("         AND a.invtlist_id = x.invtlist_id 								");
        query.append("         AND a.comp_no = x.comp_no										");
        query.getStringEqualQuery("a.invtphase_status", "C");
        query.append("         GROUP BY a.comp_no , a.invtlist_id) invtAmt		    			");
        query.append("       ,(SELECT round(sum((CASE WHEN a.invtphase_status='C' THEN 1 ELSE 0 END))/sum(1)*100,2)||'%'		");
        query.append("         FROM tainvtphase a												");
        query.append("         WHERE  1=1														");
        query.append("         AND a.invtlist_id = x.invtlist_id 								");
        query.append("         AND a.comp_no = x.comp_no										");
        query.append("         GROUP BY a.comp_no , a.invtlist_id) actualRate					");
        query.append("       ,x.business_content                AS businessContent              ");
        query.append("       ,x.order_end_yearmon               AS orderEndYearmon              ");
        query.append("FROM   TAINVTLIST x LEFT OUTER JOIN TAEQUIPMENT y 		");
        query.append("                  ON x.equip_id = y.equip_id				");
        query.append("WHERE  1=1               									");
        query.append("  AND  invtlist_id = ?  									");

        Object[] objects = new Object[] {
        		invtCommonDTO.getInvtlistId()
        };
        
        InvtDetailDTO invtDetailDTO = 
        		(InvtDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new InvtDetailDTO()));
        
        return invtDetailDTO;
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: InvtDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtDetailDTO
     * @return
     */
    public int insertDetail(InvtDetailDTO invtDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAINVTLIST                                			");
    	query.append("    (comp_no,        	invtlist_id,        invtlist_no,        	");
    	query.append("     description,    	invtlist_status,    invtprctp_id,        	");
    	query.append("     eqloc_id,    	eqctg_id,        	invt_categ,            	");
    	query.append("     equip_id,    	dept_id,        	emp_id,            		");
    	query.append("     plan_amt,    	plan_sdate,        	plan_edate,            	");
    	query.append("     end_date,    	remark,				invt_type				");
    	query.append("    ,BUSINESS_TYPE   ,ORDER_YEARMON      	,DEL_METHOD 			");
    	query.append("    ,BUSINESS_OVERVIEW  ,BUSINESS_INFO  	,IS_AIRPORTDEV 			");
    	query.append("    ,IS_KACLOC  		,CONT_TYPE  		,CONTWORK_TYPE 			");
    	query.append("    ,COWORK_TYPE ,EQDESC_DETAIL 			,EQDESC 				");
    	query.append("    ,MAIN_SPEC 		,USAGE 				,QTY 					");
    	query.append("    ,UOM_TYPE			,CONT_AMOUNT 		,MONETARY_BASE 			");
    	query.append("    ,ETC 				,EXEC_BALANCE		,YEAR_AMOUNT 			");
    	query.append("    ,TOT_BOOKAMOUNT 	,CONTACT_NUM 		,AGREEMENT_TYPE			");
    	query.append("    ,PLANNED_PRICE 	,BUSINESS_AMOUNT 	,cre_by					");
    	query.append("    ,CONT_COMPNAME 	,CONT_ADDR 			,CONT_CEONAME	    	");
    	query.append("    ,CONT_CEOPHONE 	,CONT_FA 			,CONT_FAPHONE			");
    	query.append("    ,business_content");
    	query.append("    ,order_end_yearmon");
    	query.append("    )    VALUES                                        			");
    	query.append("    (?,                ?,                ?,                		");
    	query.append("     ?,                ?,                ?,                		");
    	query.append("     ?,                ?,                ?,                		");
    	query.append("     ?,                ?,                ?,                		");
    	query.append("     ?,                ?,                ?,                		");
    	query.append("     ?,                ?,                ?,                		");
    	query.append("     ?,                ?,                ?,                		");
    	query.append("     ?,                ?,                ?,                		");
    	query.append("     ?,                ?,                ?,                		");
    	query.append("     ?,                ?,                ?,                		");
    	query.append("     ?,                ?,                ?,                		");
    	query.append("     ?,                ?,                ?,                		");
    	query.append("     ?,                ?,                ?,                		");
    	query.append("     ?,                ?,                ?,                		");
    	query.append("     ?,                ?,                ?,                		");
    	query.append("     ?,                ?,                ?,                		");
    	query.append("     ?,                ?,                ?   						");
    	query.append("    ,?");
    	query.append("    ,?");
    	query.append("    )                                                				");
    	
    	Object[] objects = new Object[] {
    			invtDetailDTO.getCompNo(),
    			invtDetailDTO.getInvtlistId(),
    			invtDetailDTO.getInvtlistNo(),
    			invtDetailDTO.getDescription(),
    			invtDetailDTO.getInvtlistStatus(),
    			invtDetailDTO.getInvtprctpId(),
    			invtDetailDTO.getEqlocId(),
    			invtDetailDTO.getEqctgId(),
    			invtDetailDTO.getInvtCateg(),
    			invtDetailDTO.getEquipId(),
    			invtDetailDTO.getDeptId(),
    			invtDetailDTO.getEmpId(),
    			invtDetailDTO.getPlanAmt(),
    			invtDetailDTO.getPlanSdate(),
    			invtDetailDTO.getPlanEdate(),
    			invtDetailDTO.getEndDate(),
    			invtDetailDTO.getRemark(),
    			invtDetailDTO.getInvtTypeId(),
    			invtDetailDTO.getBusinessType(),
                invtDetailDTO.getOrderYearmon(),
                invtDetailDTO.getDelMethod(),
                invtDetailDTO.getBusinessOverview(),
                invtDetailDTO.getBusinessInfo(),
                invtDetailDTO.getIsAirportdev(),
                invtDetailDTO.getIsKacloc(),
                invtDetailDTO.getContType(),
                invtDetailDTO.getContworkType(),
                invtDetailDTO.getCoworkType(),
                invtDetailDTO.getEqdescDetail(),
                invtDetailDTO.getEqdesc(),
                invtDetailDTO.getMainSpec(),
                invtDetailDTO.getUsage(),
                invtDetailDTO.getQty(),
                invtDetailDTO.getUomType(),
                invtDetailDTO.getContAmount(),
                invtDetailDTO.getMonetaryBase(),
                invtDetailDTO.getEtc(),
                invtDetailDTO.getExecBalance(),
                invtDetailDTO.getYearAmount(),
                invtDetailDTO.getTotBookamount(),
                invtDetailDTO.getContactNum(),
                invtDetailDTO.getAgreementType(),
                invtDetailDTO.getPlannedPrice(),
                invtDetailDTO.getBusinessAmount(),
                invtDetailDTO.getCreBy(),
                invtDetailDTO.getContCompname(),
                invtDetailDTO.getContAddr(),
                invtDetailDTO.getContCeoname(),
                invtDetailDTO.getContCeophone(),
                invtDetailDTO.getContFa(),
                invtDetailDTO.getContFaphone()
                ,invtDetailDTO.getBusinessContent()
                ,invtDetailDTO.getOrderEndYearmon()
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: InvtDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtDetailDTO
     * @return
     */
    public int updateDetail(InvtDetailDTO invtDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();

        query.append("UPDATE TAINVTLIST SET                     ");
        query.append("       description            = ?,        ");
        query.append("       invtlist_status        = ?,        ");
        query.append("       invtprctp_id           = ?,        ");
        query.append("       eqloc_id               = ?,        ");
        query.append("       eqctg_id               = ?,        ");
        query.append("       invt_categ             = ?,        ");
        query.append("       equip_id               = ?,        ");
        query.append("       dept_id                = ?,        ");
        query.append("       emp_id                 = ?,        ");
        query.append("       plan_amt               = ?,        ");
        query.append("       plan_sdate             = ?,        ");
        query.append("       plan_edate             = ?,        ");
        query.append("       end_date               = ?,        ");
        query.append("       remark                 = ?,        ");
        query.append("       invt_type              = ?         ");
        query.append("      ,BUSINESS_TYPE  		= ?         ");
        query.append("      ,ORDER_YEARMON 	 		= ?         ");
        query.append("      ,DEL_METHOD 			= ?         ");
        query.append("      ,BUSINESS_OVERVIEW 		= ?         ");
        query.append("      ,BUSINESS_INFO 			= ?         ");
        query.append("      ,IS_AIRPORTDEV 			= ?         ");
        query.append("      ,IS_KACLOC 				= ?         ");
        query.append("      ,CONT_TYPE 				= ?         ");
        query.append("      ,CONTWORK_TYPE 			= ?         ");
        query.append("      ,COWORK_TYPE 			= ?         ");
        query.append("      ,EQDESC_DETAIL 			= ?         ");
        query.append("      ,EQDESC 				= ?         ");
        query.append("      ,MAIN_SPEC 				= ?         ");
        query.append("      ,USAGE 					= ?         ");
        query.append("      ,QTY 					= ?         ");
        query.append("      ,UOM_TYPE				= ?         ");
        query.append("      ,CONT_AMOUNT  			= ?         ");
        query.append("      ,MONETARY_BASE 			= ?         ");
        query.append("      ,ETC 					= ?         ");
        query.append("      ,EXEC_BALANCE 			= ?         ");
        query.append("      ,YEAR_AMOUNT 			= ?         ");
        query.append("      ,TOT_BOOKAMOUNT 		= ?         ");
        query.append("      ,CONTACT_NUM 			= ?         ");
        query.append("      ,AGREEMENT_TYPE			= ?         ");
        query.append("      ,PLANNED_PRICE 			= ?         ");
        query.append("      ,BUSINESS_AMOUNT 		= ?         ");
        query.append("      ,CONT_COMPNAME 			= ?			");
        query.append("      ,CONT_ADDR 				= ?			");
        query.append("      ,CONT_CEONAME  			= ?			");
        query.append("      ,CONT_CEOPHONE 			= ?			");
        query.append("      ,CONT_FA 				= ?			");
        query.append("      ,CONT_FAPHONE 			= ?			");
        query.append("     ,business_content        = ?         ");
        query.append("     ,order_end_yearmon       = ?         ");
        query.append("WHERE  invtlist_id            = ?         ");
        query.append("  AND  comp_no                = ?         ");

        
        Object[] objects = new Object[] {
                invtDetailDTO.getDescription(),
                invtDetailDTO.getInvtlistStatus(),
                invtDetailDTO.getInvtprctpId(),
                invtDetailDTO.getEqlocId(),
                invtDetailDTO.getEqctgId(),
                invtDetailDTO.getInvtCateg(),
                invtDetailDTO.getEquipId(),
                invtDetailDTO.getDeptId(),
                invtDetailDTO.getEmpId(),
                invtDetailDTO.getPlanAmt(),
                invtDetailDTO.getPlanSdate(),
                invtDetailDTO.getPlanEdate(),
                invtDetailDTO.getEndDate(),
                invtDetailDTO.getRemark(),
                invtDetailDTO.getInvtTypeId(),
                invtDetailDTO.getBusinessType(),
                invtDetailDTO.getOrderYearmon(),
                invtDetailDTO.getDelMethod(),
                invtDetailDTO.getBusinessOverview(),
                invtDetailDTO.getBusinessInfo(),
                invtDetailDTO.getIsAirportdev(),
                invtDetailDTO.getIsKacloc(),
                invtDetailDTO.getContType(),
                invtDetailDTO.getContworkType(),
                invtDetailDTO.getCoworkType(),
                invtDetailDTO.getEqdescDetail(),
                invtDetailDTO.getEqdesc(),
                invtDetailDTO.getMainSpec(),
                invtDetailDTO.getUsage(),
                invtDetailDTO.getQty(),
                invtDetailDTO.getUomType(),
                invtDetailDTO.getContAmount(),
                invtDetailDTO.getMonetaryBase(),
                invtDetailDTO.getEtc(),
                invtDetailDTO.getExecBalance(),
                invtDetailDTO.getYearAmount(),
                invtDetailDTO.getTotBookamount(),
                invtDetailDTO.getContactNum(),
                invtDetailDTO.getAgreementType(),
                invtDetailDTO.getPlannedPrice(),
                invtDetailDTO.getBusinessAmount(),
                invtDetailDTO.getContCompname(),
                invtDetailDTO.getContAddr(),
                invtDetailDTO.getContCeoname(),
                invtDetailDTO.getContCeophone(),
                invtDetailDTO.getContFa(),
                invtDetailDTO.getContFaphone(),
                invtDetailDTO.getInvtlistId(),
                invtDetailDTO.getCompNo()
                ,invtDetailDTO.getBusinessContent()
                ,invtDetailDTO.getOrderEndYearmon()
                
        };
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }

	@Override
	public void insertPhase(InvtDetailDTO invtDetailDTO, User user) {
		QueryBuffer query = new QueryBuffer();

		query.append("  INSERT INTO TAINVTPHASE (comp_no, 		invtphase_id, 	invtlist_id,			");
		query.append("                      invtprcph_id, 	ord_no, 		invt_proc_ltype,		");
		query.append("                      invt_proc_stype,ref_depart, 	ref_doc,				");
		query.append("                      invtphase_status, invt_doc_no )										");
		query.append("  SELECT ?, 					SQAINVTPHASE_ID.nextval, 	?,					");
		query.append("         invtprcph_id, 		y.ord_no, 					y.invt_proc_ltype,	");
		query.append("         y.invt_proc_stype, 	y.ref_depart, 				y.ref_doc,			");
		query.append("         'W',						y.doc_prefix										");
		query.append("  FROM   TAINVTPRCPH y	");
		query.append("  WHERE  y.is_use = 'Y'	");
		query.append("    AND  invtprctp_id = ?	");


    	
    	Object[] objects = new Object[] {
    			user.getCompNo(),
    			invtDetailDTO.getInvtlistId(),
    			invtDetailDTO.getInvtprctpId()
    	};
    	
    	getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public void deletePhase(InvtDetailDTO invtDetailDTO, User user) {
		QueryBuffer query = new QueryBuffer();
        
        query.append("DELETE TAINVTPHASE                                              ");
        query.append("WHERE  comp_no  		= ?                                       ");
        query.append("  AND  invtlist_id  	= ?                                       ");      
        
        Object[] objects = new Object[] {   
        		user.getCompNo(),
        		invtDetailDTO.getInvtlistId()
                };
        
        this.getJdbcTemplate().update(query.toString(), objects);
	}
}