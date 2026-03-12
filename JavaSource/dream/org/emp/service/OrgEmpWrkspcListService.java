package dream.org.emp.service;

import java.util.List;

import common.bean.User;
import dream.invt.list.dto.InvtCommonDTO;
import dream.org.emp.dto.MaEmpCommonDTO;
import dream.org.emp.dto.OrgEmpWrkspcListDTO;

/**
 * 사원별전문분야item 목록
 * @author  hyosung
 * @version $Id: PartAdjStkTakeListService.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since   1.0
 */
public interface OrgEmpWrkspcListService
{     
    /**
     *  grid find
     * @author  hyosung
     * @version $Id: PartAdjStkTakeListService.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
     * @since   1.0
     * 
     * @param maEmpCommonDTO
     * @param orgEmpWrkspcListDTO
     * @throws Exception
     */
    public List findList(MaEmpCommonDTO maEmpCommonDTO, OrgEmpWrkspcListDTO orgEmpWrkspcListDTO,User user);
    /**
     *  delete
     * @author  hyosung
     * @version $Id: PartAdjStkTakeListService.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
     * @since   1.0
     * 
     * @param strings
     * @param d_id 
     * @throws Exception
     */
    public int deleteList(String[] m_id, String[] d_id) throws Exception;
    
    public String findTotalCount(MaEmpCommonDTO maEmpCommonDTO, OrgEmpWrkspcListDTO orgEmpWrkspcListDTO,User user);
}
