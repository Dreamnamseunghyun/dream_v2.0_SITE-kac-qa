package enhance.kac.rpt.rins.edit.insreseditins.dao;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.rpt.rins.edit.insreseditins.dto.InsResEditInsListDTO;


public interface KacInsResEditInsListDAO extends BaseJdbcDaoSupportIntf
{

    public List findList(InsResEditInsListDTO insResEditInsListDTO, User user);
    
    public String findTotalCount(InsResEditInsListDTO insResEditInsListDTO, User user);

    public InsResEditInsListDTO findDetail(InsResEditInsListDTO insResEditInsListDTO, User user);

    public int updateDetail(InsResEditInsListDTO insResEditInsListDTO, User user);
    
}