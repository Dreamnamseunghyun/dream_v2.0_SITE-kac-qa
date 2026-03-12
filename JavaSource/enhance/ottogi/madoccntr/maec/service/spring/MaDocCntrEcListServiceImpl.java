package enhance.ottogi.madoccntr.maec.service.spring;

import java.util.List;

import common.bean.User;
import enhance.ottogi.madoccntr.maec.dao.MaDocCntrEcListDAO;
import enhance.ottogi.madoccntr.maec.dto.MaDocCntrEcCommonDTO;
import enhance.ottogi.madoccntr.maec.dto.MaDocCntrEcListDTO;
import enhance.ottogi.madoccntr.maec.service.MaDocCntrEcListService;

/**
 * 동종기계정보 - 목록 serviceimpl
 * @author ssong
 * @version
 * @since 1.0
 * 
 * @spring.bean id="maDocCntrEcListServiceTarget"
 * @spring.txbn id="maDocCntrEcListService"
 * @spring.property name="maDocCntrEcListDAO" ref="maDocCntrEcListDAO"
 */
public class MaDocCntrEcListServiceImpl implements MaDocCntrEcListService
{
    private MaDocCntrEcListDAO maDocCntrEcListDAO = null;

    public MaDocCntrEcListDAO getMaDocCntrEcListDAO() 
    {
		return maDocCntrEcListDAO;
	}

	public void setMaDocCntrEcListDAO(MaDocCntrEcListDAO maDocCntrEcListDAO) 
	{
		this.maDocCntrEcListDAO = maDocCntrEcListDAO;
	}

	public List findList(MaDocCntrEcCommonDTO maDocCntrEcCommonDTO, User loginUser)
    {      
        return maDocCntrEcListDAO.findList(maDocCntrEcCommonDTO, loginUser);
    }

	public int deleteList(String[] deleteRows, User loginUser) throws Exception
	{
        int result = 0;

        if(!deleteRows.equals(null))
        {
            MaDocCntrEcListDTO maDocCntrEcListDTO = null;
            for(String id : deleteRows)
            {
                maDocCntrEcListDTO = new MaDocCntrEcListDTO();
                maDocCntrEcListDTO.setDocCntrId(id);
                
                // 첨부파일 자재별 거래처 삭제후 자료 삭제 
                result = result + maDocCntrEcListDAO.deleteObjDoc(maDocCntrEcListDTO, loginUser);
                result = result + maDocCntrEcListDAO.deleteDocCntr(maDocCntrEcListDTO, loginUser);
            }
        }
        return result;
    }
}

