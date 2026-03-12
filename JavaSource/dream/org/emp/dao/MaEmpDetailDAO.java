package dream.org.emp.dao;

import common.bean.User;
import dream.org.emp.dto.MaEmpDetailDTO;

/**
 * 사원 - 상세 dao
 * 
 * @author 
 * @version $Id:  $
 * @since 1.0
 */
public interface MaEmpDetailDAO
{
    /**
     * detail find
     * @author 
     * @version $Id: $
     * @since   1.0 
     * 
     * @param empId
     * @return
     */
    public MaEmpDetailDTO findDetail(User user, String empId);

    /**
     * detail insert
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maEmpDetailDTO
     * @return
     */
    public int insertDetail(MaEmpDetailDTO maEmpDetailDTO);
    
    /**
     * detail Wrkspc insert
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maEmpDetailDTO
     * @return
     */
    public int insertWrkspcDetail(MaEmpDetailDTO maEmpDetailDTO);
    
    /**
     * detail update
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maEmpDetailDTO
     * @return
     */
    public int updateDetail(MaEmpDetailDTO maEmpDetailDTO);

    /**
     * valid empId
     * @author 
     * @version $Id:  $
     * @since   1.0
     * 
     * @param maEmpDetailDTO
     * @return
     */
    public String validEmpNo(MaEmpDetailDTO maEmpDetailDTO);
}