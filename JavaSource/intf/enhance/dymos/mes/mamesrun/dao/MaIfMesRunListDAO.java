package intf.enhance.dymos.mes.mamesrun.dao;

import java.util.List;

import intf.enhance.dymos.mes.mamesrun.dto.MaIfMesRunCommonDTO;

/**
 * MES가동시간 Interface - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface MaIfMesRunListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maIfMesRunCommonDTO
     * @return List
     */
    public List findList(MaIfMesRunCommonDTO maIfMesRunCommonDTO);
}