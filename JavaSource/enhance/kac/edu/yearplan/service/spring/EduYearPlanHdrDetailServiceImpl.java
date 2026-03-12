package enhance.kac.edu.yearplan.service.spring;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import common.bean.User;
import dream.pers.appreq.dto.AppReqDetailDTO;
import enhance.kac.edu.yearplan.dao.EduYearPlanHdrDetailDAO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanHdrDetailDTO;
import enhance.kac.edu.yearplan.service.EduYearPlanHdrDetailService;

/**
 * 교육훈련계획 - 상세 serviceimpl 
 * @author  kim21017
 * @version $Id:  $
 * @since   1.0
 * @spring.bean id="eduYearPlanHdrDetailServiceTarget"
 * @spring.txbn id="eduYearPlanHdrDetailService"
 * @spring.property name="eduYearPlanHdrDetailDAO" ref="eduYearPlanHdrDetailDAO"
 */
public class EduYearPlanHdrDetailServiceImpl implements EduYearPlanHdrDetailService
{
    private EduYearPlanHdrDetailDAO eduYearPlanHdrDetailDAO = null;
    
    public EduYearPlanHdrDetailDAO getEduYearPlanHdrDetailDAO() 
    {
		return eduYearPlanHdrDetailDAO;
	}

	public void setEduYearPlanHdrDetailDAO(EduYearPlanHdrDetailDAO eduYearPlanHdrDetailDAO) 
	{
		this.eduYearPlanHdrDetailDAO = eduYearPlanHdrDetailDAO;
	}

	public EduYearPlanHdrDetailDTO findDetail(EduYearPlanCommonDTO eduYearPlanCommonDTO, User loginUser)throws Exception
    {
        return eduYearPlanHdrDetailDAO.findDetail(eduYearPlanCommonDTO, loginUser);
    }
    
	public int insertDetail(EduYearPlanHdrDetailDTO eduYearPlanHdrDetailDTO, User loginUser) throws Exception
    {        
        return eduYearPlanHdrDetailDAO.insertDetail(eduYearPlanHdrDetailDTO, loginUser);
    }
	
	public int updateDetail(EduYearPlanHdrDetailDTO eduYearPlanHdrDetailDTO, User loginUser) throws Exception
    {        
        return eduYearPlanHdrDetailDAO.updateDetail(eduYearPlanHdrDetailDTO, loginUser);
    }
	

	public int confirmDetail(EduYearPlanHdrDetailDTO eduYearPlanHdrDetailDTO) throws Exception
    {        
        return eduYearPlanHdrDetailDAO.confirmDetail(eduYearPlanHdrDetailDTO);
    }
	
    @Override
    public int appProcess(AppReqDetailDTO appReqDetailDTO)
    {
        
        /**
         * apprType : EDUMANUAL
         * apprStatus : C(결재완료), D(결재반려)
         * objectId : KEY ID
         */
        return eduYearPlanHdrDetailDAO.appProcess(appReqDetailDTO);
    }
}
