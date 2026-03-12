package enhance.kac.edu.mng.cert.service.spring;

import common.bean.User;
import common.util.CommonUtil;
import enhance.kac.edu.mng.cert.dao.EduMngCertDetailDAO;
import enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO;
import enhance.kac.edu.mng.cert.dto.EduMngCertDetailDTO;
import enhance.kac.edu.mng.cert.service.EduMngCertDetailService;

/**
 * 자격증관리 - 상세 serviceimpl 
 * @author  
 * @version $Id:  $
 * @since   1.0
 * @spring.bean id="eduMngCertDetailServiceTarget"
 * @spring.txbn id="eduMngCertDetailService"
 * @spring.property name="eduMngCertDetailDAO" ref="eduMngCertDetailDAO"
 */
public class EduMngCertDetailServiceImpl implements EduMngCertDetailService
{
    private EduMngCertDetailDAO eduMngCertDetailDAO = null;
    
    public EduMngCertDetailDAO getEduMngCertDetailDAO() 
    {
		return eduMngCertDetailDAO;
	}

	public void setEduMngCertDetailDAO(EduMngCertDetailDAO eduMngCertDetailDAO) 
	{
		this.eduMngCertDetailDAO = eduMngCertDetailDAO;
	}

	public EduMngCertDetailDTO findDetail(EduMngCertCommonDTO eduMngCertCommonDTO, User user)throws Exception
    {
        return eduMngCertDetailDAO.findDetail(eduMngCertCommonDTO, user);
    }
	
	public int insertDetail(EduMngCertCommonDTO eduMngCertCommonDTO, EduMngCertDetailDTO eduMngCertDetailDTO, User user) throws Exception 
	{
	    int rtnValue = 0; 
	    
	    eduMngCertDetailDAO.eduUsrcertHistInput(eduMngCertCommonDTO, eduMngCertDetailDTO, user);
	    eduMngCertDetailDAO.insertDetail(eduMngCertCommonDTO, eduMngCertDetailDTO, user);
//	    eduMngCertDetailDAO.updateSerialId(eduMngCertCommonDTO, eduMngCertDetailDTO, user);
	    
	    return rtnValue;
	}
	
	public int updateDetail(EduMngCertCommonDTO eduMngCertCommonDTO, EduMngCertDetailDTO eduMngCertDetailDTO, User user) throws Exception 
	{
	    int rtnValue = 0; 
	    
	    eduMngCertDetailDAO.updateDetail(eduMngCertCommonDTO, eduMngCertDetailDTO, user);
	    
	    return rtnValue;
	}
	
	//자격증상태 : EDUUSRCERT_STAUTS : A(유효), C(취소), S(정지), E(연장), W(발급대기)
    public int issueInput(EduMngCertCommonDTO eduMngCertCommonDTO, EduMngCertDetailDTO eduMngCertDetailDTO, User user) throws Exception 
    {
        int rtnValue = 0; 
        
        eduMngCertDetailDAO.eduUsrcertHistInput(eduMngCertCommonDTO, eduMngCertDetailDTO, user);
        eduMngCertDetailDAO.updateIssue(eduMngCertCommonDTO, eduMngCertDetailDTO, user);
        
        return rtnValue;
    }
    public int stopInput(EduMngCertCommonDTO eduMngCertCommonDTO, EduMngCertDetailDTO eduMngCertDetailDTO, User user)  throws Exception 
    {
        int rtnValue = 0; 
        
        eduMngCertDetailDAO.eduUsrcertHistInput(eduMngCertCommonDTO, eduMngCertDetailDTO, user);
        eduMngCertDetailDAO.updateStop(eduMngCertCommonDTO, eduMngCertDetailDTO, user);
        
        return rtnValue;
    }
    public int cancelInput(EduMngCertCommonDTO eduMngCertCommonDTO, EduMngCertDetailDTO eduMngCertDetailDTO, User user)    throws Exception 
    {
        int rtnValue = 0; 
        
        // 취소일 때 유효일자 delete, 일자 백업(취소해제버튼을 위해)
        if("C".equals(eduMngCertDetailDTO.getEduUsrCertStatus()))
        {
            eduMngCertDetailDTO.setExpDateBackup(CommonUtil.convertDate(eduMngCertDetailDTO.getExpDate()));
            eduMngCertDetailDTO.setExpDate("");
        }
        
        // 취소해제
        if("I".equals(eduMngCertDetailDTO.getEduUsrCertStatus()))
        {
            eduMngCertDetailDTO.setExpDate(CommonUtil.convertDate(eduMngCertDetailDTO.getExpDateBackup()));
            eduMngCertDetailDTO.setExpDateBackup("");
        }
        
        eduMngCertDetailDAO.eduUsrcertHistInput(eduMngCertCommonDTO, eduMngCertDetailDTO, user);
        eduMngCertDetailDAO.updateCancel(eduMngCertCommonDTO, eduMngCertDetailDTO, user);
        
        return rtnValue;
    }
    public int expiryInput(EduMngCertCommonDTO eduMngCertCommonDTO, EduMngCertDetailDTO eduMngCertDetailDTO, User user)    throws Exception 
    {
        int rtnValue = 0; 
        
        eduMngCertDetailDAO.eduUsrcertHistInput(eduMngCertCommonDTO, eduMngCertDetailDTO, user);
        eduMngCertDetailDAO.updateExpiry(eduMngCertCommonDTO, eduMngCertDetailDTO, user);
        
        return rtnValue;
    }
}
