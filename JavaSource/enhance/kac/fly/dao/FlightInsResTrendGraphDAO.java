package enhance.kac.fly.dao;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.fly.dto.FlightInsResTrendGraphDTO;

public interface FlightInsResTrendGraphDAO extends BaseJdbcDaoSupportIntf
{

    List findGraph(FlightInsResTrendGraphDTO flightInsResTrendGraphDTO, User user);

    List findAxis(FlightInsResTrendGraphDTO flightInsResTrendGraphDTO, User user);
    
}
