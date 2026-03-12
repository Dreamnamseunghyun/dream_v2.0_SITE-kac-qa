package dream.doc.ctg.service.spring;

import common.bean.User;
import dream.doc.ctg.dao.DocCtgDetailDAO;
import dream.doc.ctg.dto.DocCtgCommonDTO;
import dream.doc.ctg.dto.DocCtgDetailDTO;
import dream.doc.ctg.service.DocCtgDetailService;

/**
 * 문서분류체계 - 상세 serviceimpl 
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="docCtgDetailServiceTarget"
 * @spring.txbn id="docCtgDetailService"
 * @spring.property name="docCtgDetailDAO" ref="docCtgDetailDAO"
 */
public class DocCtgDetailServiceImpl implements DocCtgDetailService
{
    private DocCtgDetailDAO docCtgDetailDAO = null;
    
    public DocCtgDetailDAO getDocCtgDetailDAO() 
    {
		return docCtgDetailDAO;
	}

	public void setDocCtgDetailDAO(DocCtgDetailDAO docCtgDetailDAO) 
	{
		this.docCtgDetailDAO = docCtgDetailDAO;
	}

	public DocCtgDetailDTO findDetail(DocCtgCommonDTO docCtgCommonDTO,User user)throws Exception
    {
        DocCtgDetailDTO docCtgDetailDTO = docCtgDetailDAO.findDetail(docCtgCommonDTO, user);
        
        return docCtgDetailDTO;
    }
	
	public int insertDetail(DocCtgDetailDTO docCtgDetailDTO, User loginUser) throws Exception
    {   	
	    int result = 0;
	    
	    result  = docCtgDetailDAO.insertDetail(docCtgDetailDTO);

        return result;
    }
	
	public int updateDetail(DocCtgDetailDTO docCtgDetailDTO, User loginUser) throws Exception
    {        
		if("".equals(docCtgDetailDTO.getPaDocctgId())) docCtgDetailDTO.setPaDocctgId("0");
		
        return docCtgDetailDAO.updateDetail(docCtgDetailDTO);
    }
}
