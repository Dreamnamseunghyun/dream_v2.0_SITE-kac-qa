package enhance.kac.edu.mng.cert.dto;

import common.bean.BaseDTO;

/**
 * 자격증관리 이력 상세 DTO
 * @author  jung7126
 * @version $Id: WorkPmListEquipDetailDTO.java,v 1.1 2015/12/04 09:10:45 jung7126 Exp $
 * @since   1.0
 */
public class EduMngCertHistListDTO extends BaseDTO
{
	/** 기능정의Id */
	private String eduUsrCertHistId    = "";
	/** 개인자격증 ID */
	private String eduUsrCertId        = "";
	
    public String getEduUsrCertHistId()
    {
        return eduUsrCertHistId;
    }
    public void setEduUsrCertHistId(String eduUsrCertHistId)
    {
        this.eduUsrCertHistId = eduUsrCertHistId;
    }
    public String getEduUsrCertId()
    {
        return eduUsrCertId;
    }
    public void setEduUsrCertId(String eduUsrCertId)
    {
        this.eduUsrCertId = eduUsrCertId;
    }
}