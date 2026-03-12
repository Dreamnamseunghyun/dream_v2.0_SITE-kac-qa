package enhance.kac.fly.service;

import java.util.List;

import common.bean.User;
import enhance.kac.fly.dto.FlightInsResTrendGraphDTO;

public interface FlightInsResTrendGraphService
{

    List findGraph(FlightInsResTrendGraphDTO flightInsResTrendGraphDTO, User user);

    List findAxis(FlightInsResTrendGraphDTO flightInsResTrendGraphDTO,User user);
    
}
