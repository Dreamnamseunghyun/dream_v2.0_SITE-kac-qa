package dream.org.emp.dao;

import java.util.List;

import common.bean.User;
import dream.org.emp.dto.MaEmpCommonDTO;
import dream.org.emp.dto.OrgEmpWrkspcListDTO;

/**
 * 사원별전문분야 item 목록 dao
 * @author  hyosung
 * @version $Id: PartAdjStkTakeListDAO.java,v 1.0 2015/12/02 09:14:12 hyosung Exp $
 * @since   1.0
 */
public interface OrgEmpWrkspcListDAO
{
    /**
     * grid find
     * @author  hyosung
     * @version $Id: PartAdjStkTakeListDAO.java,v 1.0 2015/12/02 09:14:12 hyosung Exp $
     * @since   1.0
     * 
     * @param maEmpCommonDTO
     * @param orgEmpWrkspcListDTO
     * @return List
     */
    public List findList(MaEmpCommonDTO maEmpCommonDTO, OrgEmpWrkspcListDTO orgEmpWrkspcListDTO,User user);
    
    /**
     * delete
     * @author hyosung
     * @version $Id: PartAdjStkTakeListDAO.java,v 1.0 20155/12/02 08:25:47 hyosung Exp $
     * @since   1.0
     * 
     * @param deleteRow
     * @param deleteRowsExt 
     * @return
     */
    public int deleteList(String deleteRow, String deleteRowsExt);
    
    public String findTotalCount(MaEmpCommonDTO maEmpCommonDTO,OrgEmpWrkspcListDTO orgEmpWrkspcListDTO,User user);
}