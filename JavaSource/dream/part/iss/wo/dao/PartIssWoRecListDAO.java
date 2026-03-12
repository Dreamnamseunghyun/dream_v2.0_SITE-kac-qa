package dream.part.iss.wo.dao;

import java.util.List;

import common.bean.User;
import dream.part.iss.wo.dto.PartIssWoRecListDTO;

/**
 * 자재출고확정 - 목록 dao
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface PartIssWoRecListDAO
{
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param partIssWoRecListDTO
     * @return List
     */
    public List findPtIssList(PartIssWoRecListDTO partIssWoRecListDTO, User user);
    
    /**
     * delete
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deletePtIss(String compNo, String wcodeId, String partId, String partGrade);
    
    public int deletePtIss(String ptisslistId);

	/**
	 * 재활용선택
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param recStockId
	 * @return
	 */
	public int insertList(String recStockId, String ptisslistId);

	public void updateStatus(String stockId, String status);

   
}