package dream.work.pm.std.service.spring;

import java.util.List;

import common.bean.User;
import dream.work.pm.std.dao.MaStWrkInsPrcListDAO;
import dream.work.pm.std.dto.MaStWrkInsPrcListDTO;
import dream.work.pm.std.dto.MaStdPointListDTO;
import dream.work.pm.std.service.MaStWrkInsPrcListService;

/**
 * 표준항목 리스트 - 목록 serviceimpl
 * @author 
 * @version $Id: $
 * @since 1.0
 * 
 * @spring.bean id="maStWrkInsPrcListServiceTarget"
 * @spring.txbn id="maStWrkInsPrcListService"
 * @spring.property name="maStWrkInsPrcListDAO" ref="maStWrkInsPrcListDAO"
 */
public class MaStWrkInsPrcListServiceImpl implements MaStWrkInsPrcListService
{
    private MaStWrkInsPrcListDAO maStWrkInsPrcListDAO = null;

    public MaStWrkInsPrcListDAO getMaStWrkInsPrcListDAO() 
    {
		return maStWrkInsPrcListDAO;
	}

	public void setMaStWrkInsPrcListDAO(MaStWrkInsPrcListDAO maStWrkInsPrcListDAO) 
	{
		this.maStWrkInsPrcListDAO = maStWrkInsPrcListDAO;
	}

	public List findStdPointList(MaStdPointListDTO maStdPointListDTO,MaStWrkInsPrcListDTO maStWrkInsPrcListDTO, User loginUser)
    {      
        return maStWrkInsPrcListDAO.findStdPointList(maStdPointListDTO,maStWrkInsPrcListDTO, loginUser);
    }
	public String findTotalCount(MaStdPointListDTO maStdPointListDTO,MaStWrkInsPrcListDTO maStWrkInsPrcListDTO, User loginUser)
    {
        return maStWrkInsPrcListDAO.findTotalCount(maStdPointListDTO,maStWrkInsPrcListDTO, loginUser);
    }
	public int deleteList(String[] deleteRows, User loginUser) throws Exception
    {
        int result = 0;
        
        if(!deleteRows.equals(null))
        {
            for(String id : deleteRows)
            {
                result = result + maStWrkInsPrcListDAO.deleteList(id, loginUser);
            }
        }
        
        return result;
    }
}

