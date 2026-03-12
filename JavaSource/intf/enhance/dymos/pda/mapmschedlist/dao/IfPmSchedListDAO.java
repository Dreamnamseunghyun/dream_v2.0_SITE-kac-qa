package intf.enhance.dymos.pda.mapmschedlist.dao;

import java.util.List;
import java.util.Map;

import intf.enhance.dymos.pda.mapmschedlist.dto.IfPmSchedCommonDTO;

/**
 * 월간예방일정 - 목록 dao
 * @author  kim21017
 * @version $Id: IfPmSchedListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface IfPmSchedListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: IfPmSchedListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param ifPmSchedCommonDTO
     * @return List
     */
    public List findSchedList(IfPmSchedCommonDTO ifPmSchedCommonDTO);
    
    public List findAllSchedList(IfPmSchedCommonDTO ifPmSchedCommonDTO);

    public int updatePoint(Map<String,String> map);
    
    public List findPointList(Map objMap, IfPmSchedCommonDTO ifPmSchedCommonDTO );

    public List findEquipList(Map map, IfPmSchedCommonDTO ifPmSchedCommonDTO);

    /**
     * PDA Point LOG
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param map
     * @return 
     */
    public int insertPdaWoPoint(Map map);

    public String getUserId(Map map);

    public int updateWorkOrder(Map map);
    
	public int updateWoCraft(Map map);

	public List findPointList(String wkorStr, IfPmSchedCommonDTO ifPmSchedCommonDTO);

	public List findEquipList(String wkorStr, IfPmSchedCommonDTO ifPmSchedCommonDTO);

	public void updatePmSched(Map map);

	public List findAll4WoSchedList(IfPmSchedCommonDTO ifPmSchedCommonDTO);

	public List find4WoSchedList(IfPmSchedCommonDTO ifPmSchedCommonDTO);

	public int mergeAbnormalRslt(Map map);

	public void deleteAbnormalRslt(Map map);
}