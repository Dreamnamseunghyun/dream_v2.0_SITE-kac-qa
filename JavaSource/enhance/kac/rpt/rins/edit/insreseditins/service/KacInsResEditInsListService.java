package enhance.kac.rpt.rins.edit.insreseditins.service;

import java.util.List;

import common.bean.User;
import enhance.kac.rpt.rins.edit.insreseditins.dto.InsResEditInsListDTO;


public interface KacInsResEditInsListService
{     

    public List findList(InsResEditInsListDTO insResEditInsListDTO, User user);
    
    public String findTotalCount(InsResEditInsListDTO insResEditInsListDTO,User user);

    public InsResEditInsListDTO findDetail(InsResEditInsListDTO insResEditInsListDTO, User user);

    public int updateDetail(InsResEditInsListDTO findDetailDTO, User user);

}
