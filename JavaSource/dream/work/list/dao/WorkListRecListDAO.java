package dream.work.list.dao;

import java.util.List;

import common.bean.User;
import dream.work.list.dto.WorkListRecListDTO;

/**
 * 유지보수-투입부품-재활용 - 목록 dao
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface WorkListRecListDAO
{
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param workListRecListDTO
     * @return List
     */
    public List findPtIssList(WorkListRecListDTO workListRecListDTO, User user);
    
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
    public int deletePtIss(String compNo, String recwopartsId);
    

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
	
	public String findTotalCount(WorkListRecListDTO workListRecListDTO, User user);
}