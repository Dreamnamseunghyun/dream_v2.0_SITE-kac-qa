package dream.mgr.user.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import dream.mgr.user.dao.MaUserDetailDAO;
import dream.mgr.user.dto.MaUserCommonDTO;
import dream.mgr.user.dto.MaUserDetailDTO;

/**
 * 사용자 - 상세 dao
 * 
 * @author 
 * @version $Id:  $
 * @since 1.0
 * @spring.bean id="maUserDetailDAOTarget"
 * @spring.txbn id="maUserDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaUserDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MaUserDetailDAO
{
    /**
     * detail find
     * @author 
     * @version $Id: $
     * @since   1.0 
     * 
     * @param userId
     * @return
     */
    public MaUserDetailDTO findDetail(MaUserCommonDTO maUserCommonDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT								                    ");
        query.append("       SFACODE_TO_DESC(x.menu_display, 'MENU_DISPLAY', 'SYS', x.comp_no,'"+loginUser.getLangId()+"')	  menuDisplayDesc,	");
        query.append("       x.menu_display                         menuDisplayId,	");
        query.append("       x.comp_no	                            compNo,	    ");
        query.append("       x.user_id	                            userId,	    ");
        query.append("       x.user_no	                            userNo,	    ");
        query.append("       x.user_name                            userName,   ");
        query.append("       x.usrgrp_id                            usrGrpId,   ");
        query.append("       SFAIDTODESC(x.usrgrp_id, '', 'USRGRP', x.comp_no)  usrGrpName,   ");
        query.append("       x.init_menu_id                         initMenuId,	");
        query.append("       (SELECT  (SELECT aa.key_name						");
        query.append("       			FROM TALANG aa							");
        query.append("       			WHERE aa.key_no = a.key_no				");
        query.getStringEqualQuery("aa.key_type", "MENU");
        query.getStringEqualQuery("aa.lang", loginUser.getLangId());
        query.append("       		)											");
        query.append("       FROM TAMENU a										");
        query.append("       WHERE a.menu_id=init_menu_id ) initMenuDesc,		");
        query.append("       x.emp_id                               empId,	    ");
        query.append("       SFAIDTOCODE(x.emp_id, '', 'EMP', x.comp_no)        empNo,	      ");
        query.append("       SFAIDTODESC(x.emp_id, '', 'EMP', x.comp_no)        empName,      ");
        query.append("       x.m_phone   	                        mphone,	    ");
        query.append("       x.e_mail  	                            email,      ");
        query.append("       x.is_use  	                            isUse,      ");
        query.append("       x.is_monitor  	                        isMonitor,  ");
        query.append("       x.is_func  	                        isFunc,		");
        query.append("       x.is_worpt  	                        isWoRpt,	");
        query.append("       x.is_fninsrpt  	                    isFnInsRpt,	");
        query.append("       x.facil_grade  	                    facilGradeId,	");
        query.append("       SFACODE_TO_DESC(x.facil_grade, 'FACIL_GRADE', 'SYS', x.comp_no,'"+loginUser.getLangId()+"') facilGradeDesc,   ");
        query.append("       SFACODE_TO_DESC(x.is_use, 'IS_USE', 'SYS', x.comp_no,'"+loginUser.getLangId()+"') isUseDesc,   ");
        query.append("       x.eqctg_type  	                        eqCtgTypeId,  ");
        query.append("       SFACODE_TO_DESC(x.eqctg_type, 'EQCTG_TYPE', 'SYS', x.comp_no,'"+loginUser.getLangId()+"') eqCtgTypeDesc,   ");
        query.append("       x.shift_type  	                        shiftTypeId,  ");
        query.append("       SFACODE_TO_DESC(x.shift_type, 'SHIFT_TYPE', 'SYS', x.comp_no,'"+loginUser.getLangId()+"') shiftTypeDesc,   ");
        query.append("       x.reg_date                             regDate,    ");
        query.append("       x.login_date 	                        loginDate,   ");
        query.append("       x.is_locked                            isLocked,   ");
        query.append("       (SELECT SFACODE_TO_DESC(x.is_locked, 'IS_USE', 'SYS', x.comp_no,'"+loginUser.getLangId()+"') FROM DUAL) isLockedDesc,   ");
        query.append("       x.secur_grade  	                    securGrade,	");
        query.append("       SFACODE_TO_DESC(x.secur_grade, 'SECUR_GRADE', 'SYS', x.comp_no,'"+loginUser.getLangId()+"') securGradeDesc   ");
        query.append("FROM   TAUSER x						                    ");
        query.append("WHERE  1=1	");
        query.getAndQuery("x.comp_no", maUserCommonDTO.getCompNo());
        query.getAndQuery("x.user_id", maUserCommonDTO.getUserId());
    
        MaUserDetailDTO maUserDetailDTO = 
        		(MaUserDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaUserDetailDTO()));
        
        return maUserDetailDTO;
    }
    /**
     * detail insert
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maUserDetailDTO
     * @return
     */
    public int insertDetail(MaUserDetailDTO maUserDetailDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAUSER(					                    ");
    	query.append("   comp_no,    user_id,   user_no,       user_name,       ");
    	query.append("	 password,   usrgrp_id, init_menu_id,  emp_id,          ");
    	query.append("	 m_phone,    e_mail,    is_use,        reg_date,        ");
    	query.append("	 is_monitor, shift_type, eqctg_type,   is_func,         ");
    	query.append("	 menu_display, is_worpt, is_fninsrpt,  facil_grade      ");
    	query.append("  ,vpn_user_no , is_locked, secur_grade                   ");
    	query.append(")VALUES(							                        ");
    	query.append("	 ?,			 ?,		    ?,	      ?,                    ");
    	query.append("	 ?,			 ?,		    ?,	      ?,                    ");
    	query.append("	 ?,			 ?,		    ?,        TO_CHAR(SYSDATE, 'YYYYMMDD'), ");
    	query.append("	 ?,			 ?,			?,		  ?,					");
    	query.append("	 ?,			 ?,			?,		  ?						");
    	query.append("  ,?,          ?,         ?                               ");
    	query.append(")													        ");
    	
    	
    	Object[] objects = new Object[] {
    			maUserDetailDTO.getCompNo(),
    			maUserDetailDTO.getUserId(),
    			maUserDetailDTO.getUserNo(),
    			maUserDetailDTO.getUserName(),
    			// 초기 password 세팅 
    			CommonUtil.aesEncodeString(maUserDetailDTO.getUserNo()),
    			maUserDetailDTO.getUsrGrpId(),
    			maUserDetailDTO.getInitMenuId(),
    			maUserDetailDTO.getEmpId(),
    			maUserDetailDTO.getMphone(),
    			maUserDetailDTO.getEmail(),
    			maUserDetailDTO.getIsUse(),
    			maUserDetailDTO.getIsMonitor(),
    			maUserDetailDTO.getShiftTypeId(),
    			maUserDetailDTO.getEqCtgTypeId(),
    			maUserDetailDTO.getIsFunc(),
    			maUserDetailDTO.getMenuDisplayId(),
    			maUserDetailDTO.getIsWoRpt(),
    			maUserDetailDTO.getIsFnInsRpt(),
    			maUserDetailDTO.getFacilGradeId()
    			,maUserDetailDTO.getUserNo()+"_CMMS"
    			,maUserDetailDTO.getIsLocked()
    			,maUserDetailDTO.getSecurGrade()
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail update
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maUserDetailDTO
     * @return
     */
    public int updateDetail(MaUserDetailDTO maUserDetailDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAUSER SET	            ");
    	query.append("	     user_no        = ?,	");
    	query.append("	     emp_id         = ?,	");
    	query.append("	     user_name	    = ?,	");
    	query.append("	     m_phone	    = ?,	");
    	query.append("	     usrgrp_id      = ?,	");
    	query.append("	     e_mail	        = ?,	");
    	query.append("	     init_menu_id	= ?,	");
    	query.append("	     is_monitor		= ?,	");
    	query.append("	     shift_type		= ?,	");
    	query.append("	     eqctg_type		= ?,	");
    	query.append("	     is_use         = ?, 	");
    	query.append("	     is_func        = ?, 	");
    	query.append("	     is_worpt       = ?, 	");
    	query.append("	     is_fninsrpt    = ?, 	");
    	query.append("	     facil_grade    = ?, 	");
    	query.append("	     menu_display   = ? 	");
    	query.append("      ,vpn_user_no    = ?     ");
    	query.append("      ,is_locked      = ?     ");
    	query.append("      ,secur_grade    = ?     ");
    	query.append("WHERE  comp_no        = ?	    ");
    	query.append("  AND  user_id        = ?     ");
    	
    	Object[] objects = new Object[] {
    			maUserDetailDTO.getUserNo(),
    			maUserDetailDTO.getEmpId(),
    			maUserDetailDTO.getUserName(),
    			maUserDetailDTO.getMphone(),
    			maUserDetailDTO.getUsrGrpId(),
    			maUserDetailDTO.getEmail(),
    			maUserDetailDTO.getInitMenuId(),
    			maUserDetailDTO.getIsMonitor(),
    			maUserDetailDTO.getShiftTypeId(),
    			maUserDetailDTO.getEqCtgTypeId(),
    			maUserDetailDTO.getIsUse(),
    			maUserDetailDTO.getIsFunc(),
    			maUserDetailDTO.getIsWoRpt(),
    			maUserDetailDTO.getIsFnInsRpt(),
    			maUserDetailDTO.getFacilGradeId(),
    			maUserDetailDTO.getMenuDisplayId(),
                maUserDetailDTO.getUserNo()+"_CMMS",
                maUserDetailDTO.getIsLocked(),
                maUserDetailDTO.getSecurGrade(),
    			maUserDetailDTO.getCompNo(),
    			maUserDetailDTO.getUserId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * valid userId
     * @author 
     * @version $Id:  $
     * @since   1.0
     * 
     * @param maUserDetailDTO
     * @return
     */
    public String validUserNo(MaUserDetailDTO maUserDetailDTO, User loginUser)
    {
        
    	QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT COUNT(*)                        ");
        query.append("FROM   TAUSER x                        ");
        query.append("WHERE  1=1                             ");
        query.getAndQuery("x.comp_no", maUserDetailDTO.getCompNo());
        query.getAndQuery("x.user_no", maUserDetailDTO.getUserNo());
     
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    
    }
}